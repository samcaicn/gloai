-- 主播/话术模型（壳内「保存模型」= api/ealive.talent/create|edit）
CREATE TABLE IF NOT EXISTS kzb_talents (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  member_id INTEGER DEFAULT 0,
  title TEXT DEFAULT '',
  content TEXT DEFAULT '',
  raw_content TEXT DEFAULT '',
  voice_character_id INTEGER DEFAULT 0,
  faq TEXT DEFAULT '',
  guide TEXT DEFAULT '',
  popup TEXT DEFAULT '',
  reference_material TEXT DEFAULT '',
  local_audio TEXT DEFAULT '',
  train_prompt TEXT DEFAULT '',
  live_prompt TEXT DEFAULT '',
  writer_status INTEGER DEFAULT 0,
  training_submission_time TEXT DEFAULT '',
  is_active INTEGER DEFAULT 1,
  created_at TEXT DEFAULT (datetime('now')),
  updated_at TEXT DEFAULT (datetime('now'))
);
CREATE INDEX IF NOT EXISTS idx_kzb_talents_member ON kzb_talents(member_id);
