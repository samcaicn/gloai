-- 0004: ealive 兼容层（ealive API）
-- 上传兜底存储（克隆参考音频等，≤700KB，base64 存 data）
CREATE TABLE IF NOT EXISTS kzb_uploads (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  filename TEXT NOT NULL DEFAULT '',
  mime TEXT NOT NULL DEFAULT 'application/octet-stream',
  size INTEGER NOT NULL DEFAULT 0,
  data TEXT NOT NULL,
  created_at TEXT NOT NULL DEFAULT (datetime('now'))
);
-- 意见反馈
CREATE TABLE IF NOT EXISTS kzb_feedback (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  member_id INTEGER,
  content TEXT NOT NULL DEFAULT '',
  created_at TEXT NOT NULL DEFAULT (datetime('now'))
);
