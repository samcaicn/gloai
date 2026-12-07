package com.yunke.home.model.db.livetask;
 class LiveTaskDatabase_Impl$1 extends androidx.room.RoomOpenHelper$Delegate {
    final synthetic com.yunke.home.model.db.livetask.LiveTaskDatabase_Impl this$0;

    public LiveTaskDatabase_Impl$1(com.yunke.home.model.db.livetask.LiveTaskDatabase_Impl p1, int p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void createAllTables(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_task` (`taskId` INTEGER NOT NULL, `name` TEXT, `roomCode` TEXT NOT NULL, `roomNumber` TEXT NOT NULL, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `liveRadio` INTEGER NOT NULL, `autoStart` INTEGER NOT NULL, `date` TEXT NOT NULL, `isCreateByUser` INTEGER NOT NULL, `stopByUser` INTEGER NOT NULL, `livePlatform` INTEGER NOT NULL DEFAULT 1, `liveTitle` TEXT, `liveUrl` TEXT, `type` INTEGER NOT NULL DEFAULT 1, PRIMARY KEY(`taskId`))");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_task_detail` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `sourceUrl` TEXT NOT NULL, `transcodeUrl` TEXT, `width` INTEGER NOT NULL, `height` INTEGER NOT NULL, `isAudio` INTEGER NOT NULL DEFAULT 0, `aspect` TEXT, `portrait` INTEGER NOT NULL, `taskId` INTEGER NOT NULL, `isDownloadCompleted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_live_task_detail_taskId` ON `live_task_detail` (`taskId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_info` (`taskId` INTEGER NOT NULL, `liveTaskId` TEXT NOT NULL DEFAULT \'\', `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `status` INTEGER NOT NULL, `livePlatform` INTEGER NOT NULL, `content` TEXT NOT NULL, PRIMARY KEY(`taskId`))");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `task_content` (`taskId` INTEGER NOT NULL, `liveTaskId` TEXT NOT NULL DEFAULT \'\', `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `status` INTEGER NOT NULL, `livePlatform` INTEGER NOT NULL, `content` TEXT NOT NULL, PRIMARY KEY(`taskId`))");
        p1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        p1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'e97be9ee3d24cc304dd96f333cd00019\')");
        return;
    }

    public void dropAllTables(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("DROP TABLE IF EXISTS `live_task`");
        p2.execSQL("DROP TABLE IF EXISTS `live_task_detail`");
        p2.execSQL("DROP TABLE IF EXISTS `live_info`");
        p2.execSQL("DROP TABLE IF EXISTS `task_content`");
        java.util.Iterator v1_1 = com.yunke.home.model.db.livetask.LiveTaskDatabase_Impl.access$000(this.this$0);
        if (v1_1 != null) {
            java.util.Iterator v1_2 = v1_1.iterator();
            while (v1_2.hasNext()) {
                ((androidx.room.RoomDatabase$Callback) v1_2.next()).onDestructiveMigration(p2);
            }
        }
        return;
    }

    public void onCreate(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        java.util.Iterator v1_2 = com.yunke.home.model.db.livetask.LiveTaskDatabase_Impl.access$100(this.this$0);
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
        com.yunke.home.model.db.livetask.LiveTaskDatabase_Impl.access$202(this.this$0, p2);
        com.yunke.home.model.db.livetask.LiveTaskDatabase_Impl.access$300(this.this$0, p2);
        java.util.Iterator v1_2 = com.yunke.home.model.db.livetask.LiveTaskDatabase_Impl.access$400(this.this$0);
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

    public androidx.room.RoomOpenHelper$ValidationResult onValidateSchema(androidx.sqlite.db.SupportSQLiteDatabase p24)
    {
        int v1_4 = new java.util.HashMap(16);
        v1_4.put("taskId", new androidx.room.util.TableInfo$Column("taskId", "INTEGER", 1, 1, 0, 1));
        v1_4.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 0, 0, 0, 1));
        v1_4.put("roomCode", new androidx.room.util.TableInfo$Column("roomCode", "TEXT", 1, 0, 0, 1));
        v1_4.put("roomNumber", new androidx.room.util.TableInfo$Column("roomNumber", "TEXT", 1, 0, 0, 1));
        v1_4.put("startTime", new androidx.room.util.TableInfo$Column("startTime", "INTEGER", 1, 0, 0, 1));
        v1_4.put("endTime", new androidx.room.util.TableInfo$Column("endTime", "INTEGER", 1, 0, 0, 1));
        v1_4.put("duration", new androidx.room.util.TableInfo$Column("duration", "INTEGER", 1, 0, 0, 1));
        v1_4.put("liveRadio", new androidx.room.util.TableInfo$Column("liveRadio", "INTEGER", 1, 0, 0, 1));
        v1_4.put("autoStart", new androidx.room.util.TableInfo$Column("autoStart", "INTEGER", 1, 0, 0, 1));
        v1_4.put("date", new androidx.room.util.TableInfo$Column("date", "TEXT", 1, 0, 0, 1));
        v1_4.put("isCreateByUser", new androidx.room.util.TableInfo$Column("isCreateByUser", "INTEGER", 1, 0, 0, 1));
        v1_4.put("stopByUser", new androidx.room.util.TableInfo$Column("stopByUser", "INTEGER", 1, 0, 0, 1));
        v1_4.put("livePlatform", new androidx.room.util.TableInfo$Column("livePlatform", "INTEGER", 1, 0, "1", 1));
        v1_4.put("liveTitle", new androidx.room.util.TableInfo$Column("liveTitle", "TEXT", 0, 0, 0, 1));
        v1_4.put("liveUrl", new androidx.room.util.TableInfo$Column("liveUrl", "TEXT", 0, 0, 0, 1));
        v1_4.put("type", new androidx.room.util.TableInfo$Column("type", "INTEGER", 1, 0, "1", 1));
        int v9_3 = 0;
        String v11_5 = new androidx.room.util.TableInfo("live_task", v1_4, new java.util.HashSet(v9_3), new java.util.HashSet(v9_3));
        int v1_1 = androidx.room.util.TableInfo.read(p24, "live_task");
        if (v11_5.equals(v1_1)) {
            int v1_3 = new java.util.HashMap(14);
            v1_3.put("id", new androidx.room.util.TableInfo$Column("id", "TEXT", 1, 1, 0, 1));
            v1_3.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
            v1_3.put("startTime", new androidx.room.util.TableInfo$Column("startTime", "INTEGER", 1, 0, 0, 1));
            v1_3.put("endTime", new androidx.room.util.TableInfo$Column("endTime", "INTEGER", 1, 0, 0, 1));
            v1_3.put("duration", new androidx.room.util.TableInfo$Column("duration", "INTEGER", 1, 0, 0, 1));
            v1_3.put("sourceUrl", new androidx.room.util.TableInfo$Column("sourceUrl", "TEXT", 1, 0, 0, 1));
            v1_3.put("transcodeUrl", new androidx.room.util.TableInfo$Column("transcodeUrl", "TEXT", 0, 0, 0, 1));
            v1_3.put("width", new androidx.room.util.TableInfo$Column("width", "INTEGER", 1, 0, 0, 1));
            v1_3.put("height", new androidx.room.util.TableInfo$Column("height", "INTEGER", 1, 0, 0, 1));
            v1_3.put("isAudio", new androidx.room.util.TableInfo$Column("isAudio", "INTEGER", 1, 0, "0", 1));
            v1_3.put("aspect", new androidx.room.util.TableInfo$Column("aspect", "TEXT", 0, 0, 0, 1));
            v1_3.put("portrait", new androidx.room.util.TableInfo$Column("portrait", "INTEGER", 1, 0, 0, 1));
            v1_3.put("taskId", new androidx.room.util.TableInfo$Column("taskId", "INTEGER", 1, 0, 0, 1));
            v1_3.put("isDownloadCompleted", new androidx.room.util.TableInfo$Column("isDownloadCompleted", "INTEGER", 1, 0, 0, 1));
            String v3_11 = new java.util.HashSet(0);
            String v8_14 = new java.util.HashSet(1);
            v8_14.add(new androidx.room.util.TableInfo$Index("index_live_task_detail_taskId", 0, java.util.Arrays.asList(new String[] {"taskId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
            String v11_17 = new androidx.room.util.TableInfo("live_task_detail", v1_3, v3_11, v8_14);
            int v1_5 = androidx.room.util.TableInfo.read(p24, "live_task_detail");
            if (v11_17.equals(v1_5)) {
                int v1_7 = new java.util.HashMap(8);
                v1_7.put("taskId", new androidx.room.util.TableInfo$Column("taskId", "INTEGER", 1, 1, 0, 1));
                v1_7.put("liveTaskId", new androidx.room.util.TableInfo$Column("liveTaskId", "TEXT", 1, 0, "\'\'", 1));
                v1_7.put("startTime", new androidx.room.util.TableInfo$Column("startTime", "INTEGER", 1, 0, 0, 1));
                v1_7.put("endTime", new androidx.room.util.TableInfo$Column("endTime", "INTEGER", 1, 0, 0, 1));
                v1_7.put("duration", new androidx.room.util.TableInfo$Column("duration", "INTEGER", 1, 0, 0, 1));
                v1_7.put("status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1));
                v1_7.put("livePlatform", new androidx.room.util.TableInfo$Column("livePlatform", "INTEGER", 1, 0, 0, 1));
                v1_7.put("content", new androidx.room.util.TableInfo$Column("content", "TEXT", 1, 0, 0, 1));
                androidx.room.util.TableInfo$Column v15_27 = new androidx.room.util.TableInfo("live_info", v1_7, new java.util.HashSet(0), new java.util.HashSet(0));
                int v1_8 = androidx.room.util.TableInfo.read(p24, "live_info");
                if (v15_27.equals(v1_8)) {
                    int v1_10 = new java.util.HashMap(8);
                    v1_10.put("taskId", new androidx.room.util.TableInfo$Column("taskId", "INTEGER", 1, 1, 0, 1));
                    v1_10.put("liveTaskId", new androidx.room.util.TableInfo$Column("liveTaskId", "TEXT", 1, 0, "\'\'", 1));
                    v1_10.put("startTime", new androidx.room.util.TableInfo$Column("startTime", "INTEGER", 1, 0, 0, 1));
                    v1_10.put("endTime", new androidx.room.util.TableInfo$Column("endTime", "INTEGER", 1, 0, 0, 1));
                    v1_10.put("duration", new androidx.room.util.TableInfo$Column("duration", "INTEGER", 1, 0, 0, 1));
                    v1_10.put("status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1));
                    v1_10.put("livePlatform", new androidx.room.util.TableInfo$Column("livePlatform", "INTEGER", 1, 0, 0, 1));
                    v1_10.put("content", new androidx.room.util.TableInfo$Column("content", "TEXT", 1, 0, 0, 1));
                    androidx.room.util.TableInfo v4_5 = new androidx.room.util.TableInfo("task_content", v1_10, new java.util.HashSet(v9_3), new java.util.HashSet(v9_3));
                    androidx.room.RoomOpenHelper$ValidationResult v0_1 = androidx.room.util.TableInfo.read(p24, "task_content");
                    if (v4_5.equals(v0_1)) {
                        return new androidx.room.RoomOpenHelper$ValidationResult(1, 0);
                    } else {
                        int v2_8 = new StringBuilder();
                        v2_8.append("task_content(com.yunke.home.model.db.livetask.TaskContent).\n Expected:\n");
                        v2_8.append(v4_5);
                        v2_8.append("\n Found:\n");
                        v2_8.append(v0_1);
                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_8.toString());
                    }
                } else {
                    int v2_10 = new StringBuilder();
                    v2_10.append("live_info(com.yunke.home.model.db.livetask.LiveInfoEntity).\n Expected:\n");
                    v2_10.append(v15_27);
                    v2_10.append("\n Found:\n");
                    v2_10.append(v1_8);
                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_10.toString());
                }
            } else {
                int v2_12 = new StringBuilder();
                v2_12.append("live_task_detail(com.yunke.home.model.db.livetask.LiveTaskDetailEntity).\n Expected:\n");
                v2_12.append(v11_17);
                v2_12.append("\n Found:\n");
                v2_12.append(v1_5);
                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_12.toString());
            }
        } else {
            int v2_14 = new StringBuilder();
            v2_14.append("live_task(com.yunke.home.model.db.livetask.LiveTaskEntity).\n Expected:\n");
            v2_14.append(v11_5);
            v2_14.append("\n Found:\n");
            v2_14.append(v1_1);
            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_14.toString());
        }
    }
}
