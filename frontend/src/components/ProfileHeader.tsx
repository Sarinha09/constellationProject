import { Share2, Pencil, Sparkles, BookOpen, Lock } from 'lucide-react';
import type { UserProfile } from '../types';

interface ProfileHeaderProps {
  profile: UserProfile;
  stats: { total: number; completed: number; active: number };
  activeTab: 'showcase' | 'library';
  isOwnerMode: boolean;
  onTabChange: (tab: 'showcase' | 'library') => void;
}

export function ProfileHeader({
  profile,
  stats,
  activeTab,
  isOwnerMode,
  onTabChange,
}: ProfileHeaderProps) {
  return (
    <>
      <section className="hero-section">
        {/* Fundo customizado (se tiver bannerUrl) OU padrão celestial */}
        {profile.bannerUrl ? (
          <div
            className="hero-bg-image"
            style={{ backgroundImage: `url(${profile.bannerUrl})` }}
          />
        ) : (
          <div className="hero-default-pattern" aria-hidden="true">
            <svg
              className="hero-svg"
              preserveAspectRatio="xMidYMid slice"
              viewBox="0 0 1440 420"
              fill="none"
            >
              <circle cx="240" cy="120" r="260" fill="url(#nebulaGlow1)" />
              <circle cx="1180" cy="240" r="300" fill="url(#nebulaGlow2)" />

              <g opacity="0.22" stroke="#93c5fd" strokeWidth="1">
                <circle cx="1050" cy="210" r="230" strokeDasharray="4 6" />
                <circle cx="1050" cy="210" r="185" />
                <circle cx="1050" cy="210" r="130" strokeDasharray="2 8" />
                <line x1="1050" y1="-20" x2="1050" y2="440" strokeOpacity="0.3" />
                <line x1="820" y1="210" x2="1280" y2="210" strokeOpacity="0.3" />
                <polygon points="1050,60 1180,285 920,285" strokeOpacity="0.35" />
                <polygon points="1050,360 1180,135 920,135" strokeOpacity="0.35" />
              </g>

              <g opacity="0.3" stroke="#93c5fd" strokeWidth="1">
                <polyline points="80,90 190,150 310,110 420,210 560,170" />
                <circle cx="80" cy="90" r="3" fill="#e0e7ff" />
                <circle cx="190" cy="150" r="2.5" fill="#e0e7ff" />
                <circle cx="310" cy="110" r="4" fill="#38bdf8" />
                <circle cx="420" cy="210" r="2.5" fill="#e0e7ff" />
                <circle cx="560" cy="170" r="3.5" fill="#818cf8" />
              </g>

              <g fill="#ffffff">
                <circle className="star-twinkle" cx="150" cy="60" r="1.5" />
                <circle className="star-twinkle-delay" cx="480" cy="80" r="2" />
                <circle className="star-twinkle" cx="720" cy="140" r="1.5" />
                <circle className="star-twinkle-delay" cx="890" cy="60" r="2" />
                <circle className="star-twinkle" cx="1290" cy="95" r="1.8" />
                <circle className="star-twinkle-delay" cx="640" cy="310" r="1.5" />
                <circle className="star-twinkle" cx="350" cy="320" r="2" />
              </g>

              <defs>
                <radialGradient id="nebulaGlow1" cx="0" cy="0" r="1" gradientUnits="userSpaceOnUse" gradientTransform="translate(240 120) rotate(90) scale(260)">
                  <stop stopColor="#6366f1" stopOpacity="0.32" />
                  <stop offset="1" stopColor="#6366f1" stopOpacity="0" />
                </radialGradient>
                <radialGradient id="nebulaGlow2" cx="0" cy="0" r="1" gradientUnits="userSpaceOnUse" gradientTransform="translate(1180 240) rotate(90) scale(300)">
                  <stop stopColor="#0284c7" stopOpacity="0.32" />
                  <stop offset="1" stopColor="#0284c7" stopOpacity="0" />
                </radialGradient>
              </defs>
            </svg>
          </div>
        )}

        {/* Degradê subindo na base para fundir com o resto da página */}
        <div className="hero-bottom-fade" />

        <div className="container hero-content">
          <div className="hero-left">
            <div className="avatar-ring">
              {profile.avatarUrl ? (
                <img src={profile.avatarUrl} alt={profile.displayName || profile.username} />
              ) : (
                <div className="avatar-fallback">
                  {(profile.displayName || profile.username).charAt(0).toUpperCase()}
                </div>
              )}
            </div>

            <div className="hero-info">
              {profile.modifier && (
                <div className="modifier-pill">
                  <span className="modifier-dot" />
                  <span>{profile.modifier}</span>
                </div>
              )}

              <div className="hero-name-row">
                <h1>{profile.displayName || profile.username}</h1>
                <span className="hero-username">@{profile.username}</span>
              </div>

              {profile.bio && <p className="hero-bio">{profile.bio}</p>}

              <div className="hero-actions">
                <button className="btn-ghost">
                  <Share2 size={15} />
                  Partilhar
                </button>
                {isOwnerMode && (
                  <button className="btn-accent">
                    <Pencil size={15} />
                    Editar Perfil
                  </button>
                )}
              </div>
            </div>
          </div>

          <div className="hero-stats">
            <div className="stat-card">
              <div className="stat-value">{stats.total}</div>
              <div className="stat-label">Obras</div>
            </div>
            <div className="stat-card completed">
              <div className="stat-value">{stats.completed}</div>
              <div className="stat-label">Concluídas</div>
            </div>
            <div className="stat-card active">
              <div className="stat-value">{stats.active}</div>
              <div className="stat-label">Lendo</div>
            </div>
          </div>
        </div>
      </section>

      <div className="tabs-bar">
        <div className="container tabs-inner">
          <nav className="tabs-nav">
            <button
              className={activeTab === 'showcase' ? 'tab-btn active' : 'tab-btn'}
              onClick={() => onTabChange('showcase')}
            >
              <Sparkles size={16} />
              Apresentação
            </button>
            <button
              className={activeTab === 'library' ? 'tab-btn active' : 'tab-btn'}
              onClick={() => onTabChange('library')}
            >
              <BookOpen size={16} />
              Biblioteca
              {profile.isLibraryPrivate && <Lock size={14} className="tab-lock" />}
            </button>
          </nav>
        </div>
      </div>
    </>
  );
}