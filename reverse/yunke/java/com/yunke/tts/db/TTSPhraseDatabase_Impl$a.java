package com.yunke.tts.db;
public class TTSPhraseDatabase_Impl$a extends androidx.room.RoomOpenHelper$Delegate {
    public final synthetic com.yunke.tts.db.TTSPhraseDatabase_Impl a;

    public TTSPhraseDatabase_Impl$a(com.yunke.tts.db.TTSPhraseDatabase_Impl p1, int p2)
    {
        this.a = p1;
        super(p2);
        return;
    }

    public void createAllTables(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `tts_phrase` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `phrase_type` TEXT NOT NULL, `text` TEXT NOT NULL, `display_name` TEXT, `is_preset` INTEGER NOT NULL, `is_enabled` INTEGER NOT NULL, `sort_order` INTEGER NOT NULL, `use_count` INTEGER NOT NULL, `pause_duration_ms` INTEGER NOT NULL, `created_at` INTEGER NOT NULL, `updated_at` INTEGER NOT NULL)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_tts_phrase_phrase_type` ON `tts_phrase` (`phrase_type`)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_tts_phrase_sort_order` ON `tts_phrase` (`sort_order`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        p1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'72d0d70fff0cc2cc86c1d62016a31077\')");
        return;
    }

    public void dropAllTables(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("DROP TABLE IF EXISTS `tts_phrase`");
        java.util.Iterator v1_2 = com.yunke.tts.db.TTSPhraseDatabase_Impl.d(this.a);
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
        java.util.Iterator v1_2 = com.yunke.tts.db.TTSPhraseDatabase_Impl.e(this.a);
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
        com.yunke.tts.db.TTSPhraseDatabase_Impl.f(this.a, p2);
        com.yunke.tts.db.TTSPhraseDatabase_Impl.g(this.a, p2);
        java.util.Iterator v1_2 = com.yunke.tts.db.TTSPhraseDatabase_Impl.h(this.a);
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

    public androidx.room.RoomOpenHelper$ValidationResult onValidateSchema(androidx.sqlite.db.SupportSQLiteDatabase p19)
    {
        androidx.room.RoomOpenHelper$ValidationResult v0_6 = new java.util.HashMap(11);
        v0_6.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
        v0_6.put("phrase_type", new androidx.room.util.TableInfo$Column("phrase_type", "TEXT", 1, 0, 0, 1));
        v0_6.put("text", new androidx.room.util.TableInfo$Column("text", "TEXT", 1, 0, 0, 1));
        v0_6.put("display_name", new androidx.room.util.TableInfo$Column("display_name", "TEXT", 0, 0, 0, 1));
        v0_6.put("is_preset", new androidx.room.util.TableInfo$Column("is_preset", "INTEGER", 1, 0, 0, 1));
        v0_6.put("is_enabled", new androidx.room.util.TableInfo$Column("is_enabled", "INTEGER", 1, 0, 0, 1));
        v0_6.put("sort_order", new androidx.room.util.TableInfo$Column("sort_order", "INTEGER", 1, 0, 0, 1));
        v0_6.put("use_count", new androidx.room.util.TableInfo$Column("use_count", "INTEGER", 1, 0, 0, 1));
        v0_6.put("pause_duration_ms", new androidx.room.util.TableInfo$Column("pause_duration_ms", "INTEGER", 1, 0, 0, 1));
        v0_6.put("created_at", new androidx.room.util.TableInfo$Column("created_at", "INTEGER", 1, 0, 0, 1));
        v0_6.put("updated_at", new androidx.room.util.TableInfo$Column("updated_at", "INTEGER", 1, 0, 0, 1));
        StringBuilder v3_2 = new java.util.HashSet(0);
        String v5_2 = new java.util.HashSet(2);
        v5_2.add(new androidx.room.util.TableInfo$Index("index_tts_phrase_phrase_type", 0, java.util.Arrays.asList(new String[] {"phrase_type"})), java.util.Arrays.asList(new String[] {"ASC"}))));
        v5_2.add(new androidx.room.util.TableInfo$Index("index_tts_phrase_sort_order", 0, java.util.Arrays.asList(new String[] {"sort_order"})), java.util.Arrays.asList(new String[] {"ASC"}))));
        int v1_7 = new androidx.room.util.TableInfo("tts_phrase", v0_6, v3_2, v5_2);
        androidx.room.RoomOpenHelper$ValidationResult v0_2 = androidx.room.util.TableInfo.read(p19, "tts_phrase");
        if (v1_7.equals(v0_2)) {
            return new androidx.room.RoomOpenHelper$ValidationResult(1, 0);
        } else {
            StringBuilder v3_5 = new StringBuilder();
            v3_5.append("tts_phrase(com.yunke.tts.db.table.TTSPhraseEntity).\n Expected:\n");
            v3_5.append(v1_7);
            v3_5.append("\n Found:\n");
            v3_5.append(v0_2);
            return new androidx.room.RoomOpenHelper$ValidationResult(0, v3_5.toString());
        }
    }
}
