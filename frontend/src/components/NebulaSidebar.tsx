import { LayoutGrid, Folder, Lock } from 'lucide-react';
import type { Nebula } from '../types';

interface NebulaSidebarProps {
  nebulas: Nebula[];
  selectedNebulaId: number | null;
  totalWorksCount: number;
  onSelectNebula: (id: number | null) => void;
}

export function NebulaSidebar({
  nebulas,
  selectedNebulaId,
  totalWorksCount,
  onSelectNebula,
}: NebulaSidebarProps) {
  return (
    <aside className="nebula-sidebar">
      <div className="sidebar-section-title">Nebulosas</div>

      <div className="nebula-list">
        <button
          className={selectedNebulaId === null ? 'nebula-item active' : 'nebula-item'}
          onClick={() => onSelectNebula(null)}
        >
          <span className="nebula-item-left">
            <LayoutGrid size={16} className="sidebar-icon-accent" />
            <span className="nebula-name">Todas as obras</span>
          </span>
          <span className="nebula-count">{totalWorksCount}</span>
        </button>

        {nebulas.map((nebula) => (
          <button
            key={nebula.id}
            className={selectedNebulaId === nebula.id ? 'nebula-item active' : 'nebula-item'}
            onClick={() => onSelectNebula(nebula.id)}
          >
            <span className="nebula-item-left">
              <Folder
                size={16}
                className="folder-icon"
                style={{ color: nebula.color || 'var(--accent)' }}
              />
              <span className="nebula-name">{nebula.name}</span>
              {nebula.isPrivate && <Lock size={13} className="muted-icon" />}
            </span>
            <span className="nebula-count">{nebula.worksCount}</span>
          </button>
        ))}

        {nebulas.length === 0 && (
          <p className="empty-hint">Nenhuma nebulosa criada.</p>
        )}
      </div>
    </aside>
  );
}