package com.yunke.module_db;
 class YunkePushMsgDatabase_Impl$1 extends androidx.room.RoomOpenHelper$Delegate {
    final synthetic com.yunke.module_db.YunkePushMsgDatabase_Impl this$0;

    public YunkePushMsgDatabase_Impl$1(com.yunke.module_db.YunkePushMsgDatabase_Impl p1, int p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void createAllTables(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `yunke_push_executed_msg` (`user_id` TEXT NOT NULL, `msg_id` TEXT NOT NULL, `executed_at` INTEGER NOT NULL, PRIMARY KEY(`user_id`, `msg_id`))");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_yunke_push_executed_msg_user_id_executed_at` ON `yunke_push_executed_msg` (`user_id`, `executed_at`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        p1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'a1e5ba33a7e267b032b5891ae38a5701\')");
        return;
    }

    public void dropAllTables(androidx.sqlite.db.SupportSQLiteDatabase p4)
    {
        p4.execSQL("DROP TABLE IF EXISTS `yunke_push_executed_msg`");
        if (com.yunke.module_db.YunkePushMsgDatabase_Impl.access$000(this.this$0) != null) {
            int v0_1 = com.yunke.module_db.YunkePushMsgDatabase_Impl.access$100(this.this$0).size();
            int v1 = 0;
            while (v1 < v0_1) {
                ((androidx.room.RoomDatabase$Callback) com.yunke.module_db.YunkePushMsgDatabase_Impl.access$200(this.this$0).get(v1)).onDestructiveMigration(p4);
                v1++;
            }
        }
        return;
    }

    public void onCreate(androidx.sqlite.db.SupportSQLiteDatabase p4)
    {
        if (com.yunke.module_db.YunkePushMsgDatabase_Impl.access$300(this.this$0) != null) {
            int v0_4 = com.yunke.module_db.YunkePushMsgDatabase_Impl.access$400(this.this$0).size();
            int v1 = 0;
            while (v1 < v0_4) {
                ((androidx.room.RoomDatabase$Callback) com.yunke.module_db.YunkePushMsgDatabase_Impl.access$500(this.this$0).get(v1)).onCreate(p4);
                v1++;
            }
        }
        return;
    }

    public void onOpen(androidx.sqlite.db.SupportSQLiteDatabase p4)
    {
        com.yunke.module_db.YunkePushMsgDatabase_Impl.access$602(this.this$0, p4);
        com.yunke.module_db.YunkePushMsgDatabase_Impl.access$700(this.this$0, p4);
        if (com.yunke.module_db.YunkePushMsgDatabase_Impl.access$800(this.this$0) != null) {
            int v0_2 = com.yunke.module_db.YunkePushMsgDatabase_Impl.access$900(this.this$0).size();
            int v1 = 0;
            while (v1 < v0_2) {
                ((androidx.room.RoomDatabase$Callback) com.yunke.module_db.YunkePushMsgDatabase_Impl.access$1000(this.this$0).get(v1)).onOpen(p4);
                v1++;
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

    public androidx.room.RoomOpenHelper$ValidationResult onValidateSchema(androidx.sqlite.db.SupportSQLiteDatabase p11)
    {
        androidx.room.RoomOpenHelper$ValidationResult v10_0 = new java.util.HashMap;
        v10_0(3);
        v10_0.put("user_id", new androidx.room.util.TableInfo$Column("user_id", "TEXT", 1, 1, 0, 1));
        v10_0.put("msg_id", new androidx.room.util.TableInfo$Column("msg_id", "TEXT", 1, 2, 0, 1));
        String v3_3 = ax3.w(v10_0, "executed_at", new androidx.room.util.TableInfo$Column("executed_at", "INTEGER", 1, 0, 0, 1), 0);
        java.util.HashSet v4_3 = new java.util.HashSet(1);
        v4_3.add(new androidx.room.util.TableInfo$Index("index_yunke_push_executed_msg_user_id_executed_at", 0, java.util.Arrays.asList(new String[] {"user_id", "executed_at"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
        androidx.room.util.TableInfo v0_5 = new androidx.room.util.TableInfo("yunke_push_executed_msg", v10_0, v3_3, v4_3);
        androidx.room.RoomOpenHelper$ValidationResult v10_1 = androidx.room.util.TableInfo.read(p11, "yunke_push_executed_msg");
        if (v0_5.equals(v10_1)) {
            androidx.room.RoomOpenHelper$ValidationResult v10_2 = new androidx.room.RoomOpenHelper$ValidationResult;
            v10_2(1, 0);
            return v10_2;
        } else {
            return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("yunke_push_executed_msg(com.yunke.module_db.bean.YunkePushExecutedMsgRecord).\n Expected:\n", v0_5, "\n Found:\n", v10_1));
        }
    }
}
