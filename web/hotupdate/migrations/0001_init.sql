-- LvMuZhibo会员系统（复用 bbt-zb-db，全部 kzb_ 前缀隔离，不碰原有业务表）
CREATE TABLE IF NOT EXISTS kzb_admins (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  username TEXT NOT NULL UNIQUE,
  password_hash TEXT NOT NULL,
  created_at TEXT DEFAULT (datetime('now')),
  last_login_at TEXT
);

CREATE TABLE IF NOT EXISTS kzb_members (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  username TEXT NOT NULL UNIQUE,
  password_hash TEXT NOT NULL,
  nickname TEXT DEFAULT '',
  mobile TEXT DEFAULT '',
  status TEXT DEFAULT 'active',
  role TEXT DEFAULT 'member',
  score INTEGER DEFAULT 0,
  expires_at TEXT,
  created_at TEXT DEFAULT (datetime('now')),
  last_login_at TEXT
);

CREATE TABLE IF NOT EXISTS kzb_activation_codes (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  code TEXT NOT NULL UNIQUE,
  score INTEGER DEFAULT 0,
  days INTEGER DEFAULT 0,
  status TEXT DEFAULT 'unused',
  used_by INTEGER,
  used_at TEXT,
  created_at TEXT DEFAULT (datetime('now'))
);

CREATE TABLE IF NOT EXISTS kzb_score_logs (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  member_id INTEGER NOT NULL,
  delta INTEGER NOT NULL,
  memo TEXT DEFAULT '',
  created_at TEXT DEFAULT (datetime('now'))
);

CREATE INDEX IF NOT EXISTS idx_kzb_logs_member ON kzb_score_logs(member_id);
