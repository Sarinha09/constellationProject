import { useEffect, useState } from 'react';
import { Sparkles, Plus, Search, Lock, Folder } from 'lucide-react';
import { api } from '../services/api';
import type { Nebula, UserProfile, Work } from '../types';
import { ProfileHeader } from '../components/ProfileHeader';
import { NebulaSidebar } from '../components/NebulaSidebar';

import { WorkCard } from '../components/WorkCard';
import './ProfilePage.css';

const USER_ID = 1;

const STATUS_FILTERS = [
  { key: 'ALL', label: 'Todas' },
  { key: 'IN_PROGRESS', label: 'Em andamento' },
  { key: 'CAUGHT_UP', label: 'Em dia' },
  { key: 'COMPLETED', label: 'Concluídas' },
  { key: 'PLAN_TO_START', label: 'Planejo começar' },
  { key: 'ON_HOLD', label: 'Pausadas' },
];

export function ProfilePage() {
  const [profile, setProfile] = useState<UserProfile | null>(null);
  const [nebulas, setNebulas] = useState<Nebula[]>([]);
  const [allWorks, setAllWorks] = useState<Work[]>([]);
  const [nebulaWorks, setNebulaWorks] = useState<Work[] | null>(null);

  const [isOwnerMode, setIsOwnerMode] = useState(true);
  const [activeTab, setActiveTab] = useState<'showcase' | 'library'>('showcase');
  const [selectedNebulaId, setSelectedNebulaId] = useState<number | null>(null);
  const [statusFilter, setStatusFilter] = useState('ALL');
  const [search, setSearch] = useState('');
  const [sortBy, setSortBy] = useState<'recent' | 'rating' | 'title'>('recent');

  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    async function loadData() {
      try {
        setLoading(true);
        const [profileRes, nebulasRes, worksRes] = await Promise.all([
          api.get<UserProfile>(`/users/${USER_ID}`),
          api.get<Nebula[]>(`/nebulas/user/${USER_ID}`),
          api.get<Work[]>(`/works/user/${USER_ID}`),
        ]);

        setProfile(profileRes.data);
        setNebulas(nebulasRes.data);
        setAllWorks(worksRes.data);

        if (profileRes.data.themeColor) {
          document.documentElement.style.setProperty('--accent', profileRes.data.themeColor);
        }
      } catch (err) {
        console.error(err);
        setError('Não foi possível conectar ao servidor.');
      } finally {
        setLoading(false);
      }
    }

    loadData();
  }, []);

  async function handleSelectNebula(nebulaId: number | null) {
    setSelectedNebulaId(nebulaId);
    if (nebulaId === null) {
      setNebulaWorks(null);
      return;
    }
    try {
      const res = await api.get<Work[]>(
        `/nebulas/${nebulaId}/works?onlyPublic=${!isOwnerMode}`
      );
      setNebulaWorks(res.data);
    } catch (err) {
      console.error(err);
      setNebulaWorks([]);
    }
  }

  if (loading) return <div className="state-message">Carregando constelação...</div>;
  if (error || !profile) return <div className="state-message">{error || 'Perfil não encontrado.'}</div>;

  const visibleWorks = allWorks.filter((w) => isOwnerMode || !w.isPrivate);
  const visibleNebulas = nebulas.filter((n) => isOwnerMode || !n.isPrivate);

  const stats = {
    total: visibleWorks.length,
    completed: visibleWorks.filter((w) => w.status === 'COMPLETED').length,
    active: visibleWorks.filter((w) => w.status === 'IN_PROGRESS' || w.status === 'CAUGHT_UP').length,
  };

  // Base de obras na aba Biblioteca (todas ou da nebulosa selecionada)
  const baseLibraryWorks = (nebulaWorks ?? visibleWorks).filter((w) => isOwnerMode || !w.isPrivate);

  const filteredWorks = baseLibraryWorks
    .filter((w) => statusFilter === 'ALL' || w.status === statusFilter)
    .filter((w) => !search.trim() || w.title.toLowerCase().includes(search.toLowerCase()))
    .sort((a, b) => {
      if (sortBy === 'rating') return (b.rating ?? 0) - (a.rating ?? 0);
      if (sortBy === 'title') return a.title.localeCompare(b.title);
      return b.id - a.id;
    });

  const showcaseNebulas = visibleNebulas.filter((n) => n.showOnProfile);
  const favoriteWorks = visibleWorks.filter((w) => w.favorite);

  return (
    <div className="app-shell">
      {/* Navbar superior */}
      <header className="top-navbar">
        <div className="container navbar-inner">
          <div className="brand">
            <div className="brand-icon">
              <Sparkles size={16} />
            </div>
            <span>Constellation</span>
          </div>

          <div className="navbar-right">
            <div className="mode-switch">
              <button
                className={!isOwnerMode ? 'mode-label active' : 'mode-label'}
                onClick={() => setIsOwnerMode(false)}
              >
                Visitante
              </button>
              <button
                className={isOwnerMode ? 'switch-track on' : 'switch-track'}
                onClick={() => setIsOwnerMode(!isOwnerMode)}
                aria-label="Alternar modo de visualização"
              >
                <span className="switch-knob" />
              </button>
              <button
                className={isOwnerMode ? 'mode-label active' : 'mode-label'}
                onClick={() => setIsOwnerMode(true)}
              >
                Meu Perfil
              </button>
            </div>

            {isOwnerMode && (
              <button className="btn-accent btn-sm">
                <Plus size={15} />
                Nova Obra
              </button>
            )}
          </div>
        </div>
      </header>

      <ProfileHeader
        profile={profile}
        stats={stats}
        activeTab={activeTab}
        isOwnerMode={isOwnerMode}
        onTabChange={setActiveTab}
      />

      <main className="container main-content">
        {activeTab === 'showcase' ? (
          <div className="showcase-stack">
            <section>
              <div className="block-header">
                <div>
                  <h2>Nebulosas em Destaque</h2>
                  <p>Coleções escolhidas para apresentar o perfil.</p>
                </div>
              </div>

              {showcaseNebulas.length > 0 ? (
                <div className="showcase-nebulas-grid">
                    {showcaseNebulas.map((neb) => (
                        <div
                        key={neb.id}
                        className="nebula-square-card"
                        onClick={() => {
                            setActiveTab('library');
                            handleSelectNebula(neb.id);
                        }}
                        >
                        <div
                            className="nebula-square-frame"
                            style={{ borderColor: neb.color || 'var(--accent)' }}
                        >
                            {neb.coverUrl ? (
                            <img src={neb.coverUrl} alt={neb.name} />
                            ) : (
                            <div className="nebula-square-placeholder">
                                <Folder size={34} style={{ color: neb.color || 'var(--accent)' }} />
                            </div>
                            )}

                            <div className="nebula-square-gradient" />

                            {neb.isPrivate && (
                            <span className="nebula-lock-tag" title="Nebulosa privada">
                                <Lock size={13} />
                            </span>
                            )}

                            <span className="nebula-count-badge">
                            {neb.worksCount} {neb.worksCount === 1 ? 'obra' : 'obras'}
                            </span>
                        </div>

                        <div className="nebula-square-meta">
                            <h3>{neb.name}</h3>
                            {neb.description && <p>{neb.description}</p>}
                        </div>
                        </div>
                    ))}
                    </div>
              ) : (
                <div className="empty-box">Nenhuma nebulosa marcada para aparecer no perfil.</div>
              )}
            </section>

            <section>
              <div className="block-header">
                <div>
                  <h2>Obras Favoritas</h2>
                  <p>As histórias que mais brilham nesta constelação.</p>
                </div>
                <button className="link-btn" onClick={() => setActiveTab('library')}>
                  Ver biblioteca completa
                </button>
              </div>

              {favoriteWorks.length > 0 ? (
                <div className="works-grid">
                  {favoriteWorks.map((work) => (
                    <WorkCard key={work.id} work={work} />
                  ))}
                </div>
              ) : (
                <div className="empty-box">Nenhuma obra marcada como favorita ainda.</div>
              )}
            </section>
          </div>
        ) : !isOwnerMode && profile.isLibraryPrivate ? (
          <div className="private-wall">
            <Lock size={32} />
            <h3>Esta biblioteca é privada</h3>
            <p>Você ainda pode conferir os destaques na aba Apresentação.</p>
          </div>
        ) : (
          <div className="library-stack">
            {/* Pílulas de status */}
            <div className="status-pills">
              {STATUS_FILTERS.map((st) => {
                const count =
                  st.key === 'ALL'
                    ? baseLibraryWorks.length
                    : baseLibraryWorks.filter((w) => w.status === st.key).length;
                return (
                  <button
                    key={st.key}
                    className={statusFilter === st.key ? 'status-pill active' : 'status-pill'}
                    onClick={() => setStatusFilter(st.key)}
                  >
                    <span>{st.label}</span>
                    <span className="pill-count">{count}</span>
                  </button>
                );
              })}
            </div>

            <div className="library-layout">
              <NebulaSidebar
                nebulas={visibleNebulas}
                selectedNebulaId={selectedNebulaId}
                totalWorksCount={visibleWorks.length}
                onSelectNebula={handleSelectNebula}
              />

              <section className="library-works-area">
                <div className="toolbar">
                  <div className="search-box">
                    <Search size={15} className="search-icon" />
                    <input
                      type="text"
                      placeholder="Procurar na biblioteca..."
                      value={search}
                      onChange={(e) => setSearch(e.target.value)}
                    />
                  </div>

                  <select
                    className="sort-select"
                    value={sortBy}
                    onChange={(e) => setSortBy(e.target.value as 'recent' | 'rating' | 'title')}
                  >
                    <option value="recent">Mais recentes</option>
                    <option value="rating">Maior nota</option>
                    <option value="title">A - Z</option>
                  </select>
                </div>

                {filteredWorks.length > 0 ? (
                  <div className="works-grid">
                    {filteredWorks.map((work) => (
                      <WorkCard key={work.id} work={work} />
                    ))}
                  </div>
                ) : (
                  <div className="empty-box">Nenhuma obra encontrada com esses filtros.</div>
                )}
              </section>
            </div>
          </div>
        )}
      </main>
    </div>
  );
}