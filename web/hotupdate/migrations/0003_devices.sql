-- 0003: 设备表（硬件指纹 → 会员账号映射，卸载重装后 seed 指纹不变即自动找回账号）
CREATE TABLE IF NOT EXISTS kzb_devices (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  device_id TEXT NOT NULL UNIQUE,
  member_id INTEGER NOT NULL,
  fp_seed TEXT DEFAULT '',
  fp_machine TEXT DEFAULT '',
  fp_cpu TEXT DEFAULT '',
  platform TEXT DEFAULT 'android',
  status TEXT DEFAULT 'active',
  created_at TEXT DEFAULT (datetime('now')),
  last_seen_at TEXT
);
CREATE INDEX IF NOT EXISTS idx_kzb_devices_seed ON kzb_devices(fp_seed);
CREATE INDEX IF NOT EXISTS idx_kzb_devices_machine ON kzb_devices(fp_machine);
CREATE INDEX IF NOT EXISTS idx_kzb_devices_member ON kzb_devices(member_id);
