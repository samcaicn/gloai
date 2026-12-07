package com.yunke.module_db;
 class ReportRetryDatabase_Impl$1 extends androidx.room.RoomOpenHelper$Delegate {
    final synthetic com.yunke.module_db.ReportRetryDatabase_Impl this$0;

    public ReportRetryDatabase_Impl$1(com.yunke.module_db.ReportRetryDatabase_Impl p1, int p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void createAllTables(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `report_step_retry` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `report_id` TEXT NOT NULL, `call_action_id` TEXT NOT NULL, `step` TEXT NOT NULL, `status` INTEGER NOT NULL, `retry_count` INTEGER NOT NULL, `payload` TEXT NOT NULL, `last_error` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `pending_task_sub_status` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `task_sub_id` TEXT NOT NULL, `cellphone` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `kind` INTEGER NOT NULL DEFAULT 0, `connected` INTEGER NOT NULL DEFAULT 0, `unconnected_times` INTEGER NOT NULL DEFAULT 0, `last_call_time` INTEGER NOT NULL DEFAULT 0)");
        p1.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_pending_task_sub_status_task_sub_id_cellphone` ON `pending_task_sub_status` (`task_sub_id`, `cellphone`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        p1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'da85bed33d411354d24e8f558513eeb0\')");
        return;
    }

    public void dropAllTables(androidx.sqlite.db.SupportSQLiteDatabase p4)
    {
        p4.execSQL("DROP TABLE IF EXISTS `report_step_retry`");
        p4.execSQL("DROP TABLE IF EXISTS `pending_task_sub_status`");
        if (com.yunke.module_db.ReportRetryDatabase_Impl.access$000(this.this$0) != null) {
            int v0_2 = com.yunke.module_db.ReportRetryDatabase_Impl.access$100(this.this$0).size();
            int v1 = 0;
            while (v1 < v0_2) {
                ((androidx.room.RoomDatabase$Callback) com.yunke.module_db.ReportRetryDatabase_Impl.access$200(this.this$0).get(v1)).onDestructiveMigration(p4);
                v1++;
            }
        }
        return;
    }

    public void onCreate(androidx.sqlite.db.SupportSQLiteDatabase p4)
    {
        if (com.yunke.module_db.ReportRetryDatabase_Impl.access$300(this.this$0) != null) {
            int v0_4 = com.yunke.module_db.ReportRetryDatabase_Impl.access$400(this.this$0).size();
            int v1 = 0;
            while (v1 < v0_4) {
                ((androidx.room.RoomDatabase$Callback) com.yunke.module_db.ReportRetryDatabase_Impl.access$500(this.this$0).get(v1)).onCreate(p4);
                v1++;
            }
        }
        return;
    }

    public void onOpen(androidx.sqlite.db.SupportSQLiteDatabase p4)
    {
        com.yunke.module_db.ReportRetryDatabase_Impl.access$602(this.this$0, p4);
        com.yunke.module_db.ReportRetryDatabase_Impl.access$700(this.this$0, p4);
        if (com.yunke.module_db.ReportRetryDatabase_Impl.access$800(this.this$0) != null) {
            int v0_2 = com.yunke.module_db.ReportRetryDatabase_Impl.access$900(this.this$0).size();
            int v1 = 0;
            while (v1 < v0_2) {
                ((androidx.room.RoomDatabase$Callback) com.yunke.module_db.ReportRetryDatabase_Impl.access$1000(this.this$0).get(v1)).onOpen(p4);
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

    public androidx.room.RoomOpenHelper$ValidationResult onValidateSchema(androidx.sqlite.db.SupportSQLiteDatabase p23)
    {
        int v1_9 = new java.util.HashMap(10);
        v1_9.put("_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1));
        v1_9.put("report_id", new androidx.room.util.TableInfo$Column("report_id", "TEXT", 1, 0, 0, 1));
        v1_9.put("call_action_id", new androidx.room.util.TableInfo$Column("call_action_id", "TEXT", 1, 0, 0, 1));
        v1_9.put("step", new androidx.room.util.TableInfo$Column("step", "TEXT", 1, 0, 0, 1));
        v1_9.put("status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1));
        v1_9.put("retry_count", new androidx.room.util.TableInfo$Column("retry_count", "INTEGER", 1, 0, 0, 1));
        v1_9.put("payload", new androidx.room.util.TableInfo$Column("payload", "TEXT", 1, 0, 0, 1));
        v1_9.put("last_error", new androidx.room.util.TableInfo$Column("last_error", "TEXT", 1, 0, 0, 1));
        v1_9.put("create_time", new androidx.room.util.TableInfo$Column("create_time", "INTEGER", 1, 0, 0, 1));
        int v8_1 = new androidx.room.util.TableInfo("report_step_retry", v1_9, ax3.w(v1_9, "update_time", new androidx.room.util.TableInfo$Column("update_time", "INTEGER", 1, 0, 0, 1), 0), new java.util.HashSet(0));
        int v1_1 = androidx.room.util.TableInfo.read(p23, "report_step_retry");
        if (v8_1.equals(v1_1)) {
            int v1_3 = new java.util.HashMap(9);
            v1_3.put("_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1));
            v1_3.put("task_sub_id", new androidx.room.util.TableInfo$Column("task_sub_id", "TEXT", 1, 0, 0, 1));
            v1_3.put("cellphone", new androidx.room.util.TableInfo$Column("cellphone", "TEXT", 1, 0, 0, 1));
            v1_3.put("create_time", new androidx.room.util.TableInfo$Column("create_time", "INTEGER", 1, 0, 0, 1));
            v1_3.put("update_time", new androidx.room.util.TableInfo$Column("update_time", "INTEGER", 1, 0, 0, 1));
            v1_3.put("kind", new androidx.room.util.TableInfo$Column("kind", "INTEGER", 1, 0, "0", 1));
            v1_3.put("connected", new androidx.room.util.TableInfo$Column("connected", "INTEGER", 1, 0, "0", 1));
            v1_3.put("unconnected_times", new androidx.room.util.TableInfo$Column("unconnected_times", "INTEGER", 1, 0, "0", 1));
            String v3_5 = ax3.w(v1_3, "last_call_time", new androidx.room.util.TableInfo$Column("last_call_time", "INTEGER", 1, 0, "0", 1), 0);
            java.util.HashSet v5_3 = new java.util.HashSet(1);
            v5_3.add(new androidx.room.util.TableInfo$Index("index_pending_task_sub_status_task_sub_id_cellphone", 1, java.util.Arrays.asList(new String[] {"task_sub_id", "cellphone"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
            androidx.room.util.TableInfo v2_6 = new androidx.room.util.TableInfo("pending_task_sub_status", v1_3, v3_5, v5_3);
            androidx.room.RoomOpenHelper$ValidationResult v0_1 = androidx.room.util.TableInfo.read(p23, "pending_task_sub_status");
            if (v2_6.equals(v0_1)) {
                return new androidx.room.RoomOpenHelper$ValidationResult(1, 0);
            } else {
                return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("pending_task_sub_status(com.yunke.module_db.bean.PendingTaskSubStatusRecord).\n Expected:\n", v2_6, "\n Found:\n", v0_1));
            }
        } else {
            return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("report_step_retry(com.yunke.module_db.bean.ReportStepRetryRecord).\n Expected:\n", v8_1, "\n Found:\n", v1_1));
        }
    }
}
