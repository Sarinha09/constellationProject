import { Star, Lock } from 'lucide-react';
import type { Work } from '../types';

interface WorkCardProps {
  work: Work;
}

const STATUS_LABELS: Record<string, { label: string; className: string }> = {
  IN_PROGRESS: { label: 'Em andamento', className: 'badge-sky' },
  CAUGHT_UP: { label: 'Em dia', className: 'badge-amber' },
  COMPLETED: { label: 'Concluída', className: 'badge-emerald' },
  PLAN_TO_START: { label: 'Planejo começar', className: 'badge-purple' },
  ON_HOLD: { label: 'Pausada', className: 'badge-slate' },
  DROPPED: { label: 'Dropada', className: 'badge-red' },
};

export function WorkCard({ work }: WorkCardProps) {
  const statusInfo = STATUS_LABELS[work.status] || { label: work.status, className: 'badge-slate' };

  const progressText = work.totalProgress
    ? `${work.currentProgress} / ${work.totalProgress}`
    : `Cap. ${work.currentProgress}`;

  const percent = work.totalProgress
    ? Math.min(100, Math.round((work.currentProgress / work.totalProgress) * 100))
    : work.currentProgress > 0
      ? 60
      : 0;

  return (
    <article className="work-card">
      <div className="work-cover">
        {work.coverUrl ? (
          <img src={work.coverUrl} alt={work.title} />
        ) : (
          <div className="work-cover-placeholder">{work.title.charAt(0)}</div>
        )}

        <div className="work-cover-gradient" />

        <span className="work-type-tag">{work.typeWorkName || 'Obra'}</span>
        <div className="work-top-icons">
          {work.isPrivate && (
            <span className="circle-badge private" title="Obra privada">
              <Lock size={12} />
            </span>
          )}
          {work.favorite && (
            <span className="circle-badge favorite" title="Favorito">
              <Star size={12} fill="currentColor" />
            </span>
          )}
        </div>

        <div className="work-bottom-overlay">
          <span className={`status-badge ${statusInfo.className}`}>{statusInfo.label}</span>
          {work.rating != null && (
            <span className="rating-badge">
              <Star size={11} fill="currentColor" />
              {work.rating.toFixed(1)}
            </span>
          )}
        </div>
      </div>

      <div className="work-body">
        <h3 className="work-title" title={work.title}>
          {work.title}
        </h3>

        <div className="work-progress-area">
          <span className="work-progress-text">{progressText}</span>
          <div className="progress-track">
            <div className="progress-fill" style={{ width: `${percent}%` }} />
          </div>
        </div>
      </div>
    </article>
  );
}