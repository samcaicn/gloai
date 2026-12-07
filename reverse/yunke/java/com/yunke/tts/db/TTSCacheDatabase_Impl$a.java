package com.yunke.tts.db;
public class TTSCacheDatabase_Impl$a extends androidx.room.RoomOpenHelper$Delegate {
    public final synthetic com.yunke.tts.db.TTSCacheDatabase_Impl a;

    public TTSCacheDatabase_Impl$a(com.yunke.tts.db.TTSCacheDatabase_Impl p1, int p2)
    {
        this.a = p1;
        super(p2);
        return;
    }

    public void createAllTables(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `tts_cache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `task_id` TEXT NOT NULL, `cache_key` TEXT NOT NULL, `text` TEXT NOT NULL, `speaker_id` TEXT NOT NULL, `speaker_version` TEXT, `audio_params` TEXT NOT NULL, `audio_file_path` TEXT NOT NULL, `audio_format` TEXT NOT NULL, `duration_ms` INTEGER NOT NULL, `file_size_bytes` INTEGER NOT NULL, `timestamp_json` TEXT, `created_at` INTEGER NOT NULL, `last_accessed_at` INTEGER NOT NULL, `access_count` INTEGER NOT NULL)");
        p1.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_tts_cache_cache_key` ON `tts_cache` (`cache_key`)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_tts_cache_last_accessed_at` ON `tts_cache` (`last_accessed_at`)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_tts_cache_speaker_id` ON `tts_cache` (`speaker_id`)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_tts_cache_task_id` ON `tts_cache` (`task_id`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        p1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'b6d77fa6eb773ff268678d5b0862f4ad\')");
        return;
    }

    public void dropAllTables(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("DROP TABLE IF EXISTS `tts_cache`");
        java.util.Iterator v1_2 = com.yunke.tts.db.TTSCacheDatabase_Impl.f(this.a);
        if (v1_2 != null) {
            java.util.Iterator v1_3 = v1_2.iterator();
            while (v1_3.hasNext()) {
                ((androidx.room.RoomDatabase$Callback) v1_3.next()).onDestructiveMigration(p2);
            }
        }
        return;
    }

    public void onCreate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        java.util.Iterator v1_2 = com.yunke.tts.db.TTSCacheDatabase_Impl.g(this.a);
        if (v1_2 != null) {
            java.util.Iterator v1_3 = v1_2.iterator();
            while (v1_3.hasNext()) {
                ((androidx.room.RoomDatabase$Callback) v1_3.next()).onCreate(p2);
            }
        }
        return;
    }

    public void onOpen(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        com.yunke.tts.db.TTSCacheDatabase_Impl.h(this.a, p2);
        com.yunke.tts.db.TTSCacheDatabase_Impl.i(this.a, p2);
        java.util.Iterator v1_2 = com.yunke.tts.db.TTSCacheDatabase_Impl.j(this.a);
        if (v1_2 != null) {
            java.util.Iterator v1_3 = v1_2.iterator();
            while (v1_3.hasNext()) {
                ((androidx.room.RoomDatabase$Callback) v1_3.next()).onOpen(p2);
            }
        }
        return;
    }

    public void onPostMigrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        return;
    }

    public void onPreMigrate(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        androidx.room.util.DBUtil.dropFtsSyncTriggers(p1);
        return;
    }

    public androidx.room.RoomOpenHelper$ValidationResult onValidateSchema(androidx.sqlite.db.SupportSQLiteDatabase p20)
    {
        androidx.room.RoomOpenHelper$ValidationResult v0_1 = new java.util.HashMap(15);
        v0_1.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
        v0_1.put("task_id", new androidx.room.util.TableInfo$Column("task_id", "TEXT", 1, 0, 0, 1));
        v0_1.put("cache_key", new androidx.room.util.TableInfo$Column("cache_key", "TEXT", 1, 0, 0, 1));
        v0_1.put("text", new androidx.room.util.TableInfo$Column("text", "TEXT", 1, 0, 0, 1));
        v0_1.put("speaker_id", new androidx.room.util.TableInfo$Column("speaker_id", "TEXT", 1, 0, 0, 1));
        v0_1.put("speaker_version", new androidx.room.util.TableInfo$Column("speaker_version", "TEXT", 0, 0, 0, 1));
        v0_1.put("audio_params", new androidx.room.util.TableInfo$Column("audio_params", "TEXT", 1, 0, 0, 1));
        v0_1.put("audio_file_path", new androidx.room.util.TableInfo$Column("audio_file_path", "TEXT", 1, 0, 0, 1));
        v0_1.put("audio_format", new androidx.room.util.TableInfo$Column("audio_format", "TEXT", 1, 0, 0, 1));
        v0_1.put("duration_ms", new androidx.room.util.TableInfo$Column("duration_ms", "INTEGER", 1, 0, 0, 1));
        v0_1.put("file_size_bytes", new androidx.room.util.TableInfo$Column("file_size_bytes", "INTEGER", 1, 0, 0, 1));
        v0_1.put("timestamp_json", new androidx.room.util.TableInfo$Column("timestamp_json", "TEXT", 0, 0, 0, 1));
        v0_1.put("created_at", new androidx.room.util.TableInfo$Column("created_at", "INTEGER", 1, 0, 0, 1));
        v0_1.put("last_accessed_at", new androidx.room.util.TableInfo$Column("last_accessed_at", "INTEGER", 1, 0, 0, 1));
        v0_1.put("access_count", new androidx.room.util.TableInfo$Column("access_count", "INTEGER", 1, 0, 0, 1));
        java.util.HashSet v5_4 = new java.util.HashSet(0);
        java.util.HashSet v7_5 = new java.util.HashSet(4);
        v7_5.add(new androidx.room.util.TableInfo$Index("index_tts_cache_cache_key", 1, java.util.Arrays.asList(new String[] {"cache_key"})), java.util.Arrays.asList(new String[] {"ASC"}))));
        v7_5.add(new androidx.room.util.TableInfo$Index("index_tts_cache_last_accessed_at", 0, java.util.Arrays.asList(new String[] {"last_accessed_at"})), java.util.Arrays.asList(new String[] {"ASC"}))));
        v7_5.add(new androidx.room.util.TableInfo$Index("index_tts_cache_speaker_id", 0, java.util.Arrays.asList(new String[] {"speaker_id"})), java.util.Arrays.asList(new String[] {"ASC"}))));
        v7_5.add(new androidx.room.util.TableInfo$Index("index_tts_cache_task_id", 0, java.util.Arrays.asList(new String[] {"task_id"})), java.util.Arrays.asList(new String[] {"ASC"}))));
        int v1_6 = new androidx.room.util.TableInfo("tts_cache", v0_1, v5_4, v7_5);
        androidx.room.RoomOpenHelper$ValidationResult v0_3 = androidx.room.util.TableInfo.read(p20, "tts_cache");
        if (v1_6.equals(v0_3)) {
            return new androidx.room.RoomOpenHelper$ValidationResult(1, 0);
        } else {
            StringBuilder v3_7 = new StringBuilder();
            v3_7.append("tts_cache(com.yunke.tts.db.table.TTSCacheEntity).\n Expected:\n");
            v3_7.append(v1_6);
            v3_7.append("\n Found:\n");
            v3_7.append(v0_3);
            return new androidx.room.RoomOpenHelper$ValidationResult(0, v3_7.toString());
        }
    }
}
