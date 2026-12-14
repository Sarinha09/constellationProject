export interface UserProfile {
  id: number;
  username: string;
  displayName: string | null;
  modifier: string | null;
  bio: string | null;
  avatarUrl: string | null;
  bannerUrl: string | null;
  themeColor: string;
  isLibraryPrivate: boolean;
  createdAt: string;
}

export interface TypeWork {
  id: number;
  name: string;
}

export interface Work {
  id: number;
  userId: number;
  typeWorkId: number;
  typeWorkName: string;
  title: string;
  description?: string | null;
  coverUrl?: string | null;
  note?: string | null;
  currentProgress: number;
  totalProgress?: number | null;
  status: string;
  workStatus?: string | null;
  rating?: number | null;
  favorite: boolean;
  isPrivate: boolean;
  startedAt?: string | null;
  finishedAt?: string | null;
  createdAt: string;
  updatedAt: string;
}

export interface Nebula {
  id: number;
  userId: number;
  name: string;
  description: string | null;
  color: string | null;
  coverUrl: string | null;
  isPrivate: boolean;
  showOnProfile: boolean;
  worksCount: number;
  createdAt: string;
  updatedAt: string;
}