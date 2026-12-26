-- 0006: 我的克隆音色（阿里 DashScope 复刻）
-- 与线上 D1 既有 kzb_clone_voices 表结构保持一致；已存在时本 migration 为空操作。
CREATE TABLE IF NOT EXISTS kzb_clone_voices (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  member_id INTEGER NOT NULL,
  name TEXT NOT NULL,
  ali_voice_id TEXT DEFAULT '',
  ali_model TEXT DEFAULT 'cosyvoice-v3-flash',
  dialect TEXT DEFAULT '普通话',
  ref_url TEXT DEFAULT '',
  demo_url TEXT DEFAULT '',
  ref_text TEXT DEFAULT '',
  avatar TEXT DEFAULT '',
  status TEXT DEFAULT 'pending',
  is_active INTEGER DEFAULT 1,
  trial_token TEXT DEFAULT '',
  created_at TEXT DEFAULT (datetime('now')),
  updated_at TEXT DEFAULT (datetime('now'))
);
CREATE INDEX IF NOT EXISTS idx_kzb_clones_member ON kzb_clone_voices(member_id);
