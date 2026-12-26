-- 0002: 音色库 + TTS 用量 + 兑换码档位
-- 音色库：原App音色 → 阿里 CosyVoice 复刻 voice_id 映射，APK 经 /api/voices、/api/tts 调用
CREATE TABLE IF NOT EXISTS kzb_voices (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  src_id INTEGER DEFAULT 0,
  name TEXT NOT NULL,
  engine_voice TEXT DEFAULT '',
  ali_voice_id TEXT DEFAULT '',
  ali_model TEXT DEFAULT 'cosyvoice-v3-flash',
  dialect TEXT DEFAULT '',
  gender TEXT DEFAULT '',
  ref_url TEXT DEFAULT '',
  demo_url TEXT DEFAULT '',
  ref_text TEXT DEFAULT '',
  is_active INTEGER DEFAULT 1,
  status TEXT DEFAULT '',
  created_at TEXT DEFAULT (datetime('now'))
);
CREATE INDEX IF NOT EXISTS idx_kzb_voices_src ON kzb_voices(src_id);

-- TTS 用量流水（score = 剩余可合成字符数，1 字符 = 1 积分）
CREATE TABLE IF NOT EXISTS kzb_tts_usage (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  member_id INTEGER NOT NULL,
  voice_id TEXT DEFAULT '',
  chars INTEGER DEFAULT 0,
  memo TEXT DEFAULT '',
  created_at TEXT DEFAULT (datetime('now'))
);
CREATE INDEX IF NOT EXISTS idx_kzb_usage_member ON kzb_tts_usage(member_id);

-- 兑换码：增加档位与字符额度
ALTER TABLE kzb_activation_codes ADD COLUMN tier TEXT DEFAULT '';
ALTER TABLE kzb_activation_codes ADD COLUMN chars INTEGER DEFAULT 0;
