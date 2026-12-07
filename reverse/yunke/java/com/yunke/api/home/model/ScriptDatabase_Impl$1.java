package com.yunke.api.home.model;
 class ScriptDatabase_Impl$1 extends androidx.room.RoomOpenHelper$Delegate {
    final synthetic com.yunke.api.home.model.ScriptDatabase_Impl this$0;

    public ScriptDatabase_Impl$1(com.yunke.api.home.model.ScriptDatabase_Impl p1, int p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void createAllTables(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `script_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `goodsId` INTEGER NOT NULL, `roomScriptId` INTEGER NOT NULL, `content` TEXT NOT NULL, `createTime` INTEGER NOT NULL)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_script_table_goodsId` ON `script_table` (`goodsId`)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_script_table_roomScriptId` ON `script_table` (`roomScriptId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_script_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `speakerId` TEXT NOT NULL, `speakerName` TEXT NOT NULL, `speakerVersion` TEXT NOT NULL, `speakerResourceId` TEXT NOT NULL, `createTime` INTEGER NOT NULL, `updateTime` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `room_script_goods_table` (`roomScriptId` INTEGER NOT NULL, `goodsId` INTEGER NOT NULL, `sortOrder` INTEGER NOT NULL, PRIMARY KEY(`roomScriptId`, `goodsId`))");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_room_script_goods_table_roomScriptId` ON `room_script_goods_table` (`roomScriptId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `remote_script_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `taskId` TEXT NOT NULL, `roomId` TEXT NOT NULL, `content` TEXT NOT NULL, `goodsId` INTEGER NOT NULL, `goodsName` TEXT, `goodsPrice` INTEGER NOT NULL, `originPrice` INTEGER NOT NULL, `firstCategory` TEXT, `secondCategory` TEXT, `saleTips` TEXT, `discounts` TEXT, `salesGuarantee` TEXT, `order` INTEGER NOT NULL, `createTime` INTEGER NOT NULL)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_remote_script_table_taskId` ON `remote_script_table` (`taskId`)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_remote_script_table_taskId_order` ON `remote_script_table` (`taskId`, `order`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        p1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'0125ae2672d9ec1c24aa1c846501b769\')");
        return;
    }

    public void dropAllTables(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("DROP TABLE IF EXISTS `script_table`");
        p2.execSQL("DROP TABLE IF EXISTS `live_script_table`");
        p2.execSQL("DROP TABLE IF EXISTS `room_script_goods_table`");
        p2.execSQL("DROP TABLE IF EXISTS `remote_script_table`");
        java.util.Iterator v1_1 = com.yunke.api.home.model.ScriptDatabase_Impl.access$000(this.this$0);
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
        java.util.Iterator v1_2 = com.yunke.api.home.model.ScriptDatabase_Impl.access$100(this.this$0);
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
        com.yunke.api.home.model.ScriptDatabase_Impl.access$202(this.this$0, p2);
        com.yunke.api.home.model.ScriptDatabase_Impl.access$300(this.this$0, p2);
        java.util.Iterator v1_2 = com.yunke.api.home.model.ScriptDatabase_Impl.access$400(this.this$0);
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
        int v1_7 = new java.util.HashMap(5);
        v1_7.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
        v1_7.put("goodsId", new androidx.room.util.TableInfo$Column("goodsId", "INTEGER", 1, 0, 0, 1));
        v1_7.put("roomScriptId", new androidx.room.util.TableInfo$Column("roomScriptId", "INTEGER", 1, 0, 0, 1));
        v1_7.put("content", new androidx.room.util.TableInfo$Column("content", "TEXT", 1, 0, 0, 1));
        v1_7.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
        int v8_5 = 0;
        String v7_24 = new java.util.HashSet(0);
        String v9_5 = new java.util.HashSet(2);
        v9_5.add(new androidx.room.util.TableInfo$Index("index_script_table_goodsId", 0, java.util.Arrays.asList(new String[] {"goodsId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
        v9_5.add(new androidx.room.util.TableInfo$Index("index_script_table_roomScriptId", 0, java.util.Arrays.asList(new String[] {"roomScriptId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
        String v11_16 = new androidx.room.util.TableInfo("script_table", v1_7, v7_24, v9_5);
        int v1_15 = androidx.room.util.TableInfo.read(p24, "script_table");
        if (v11_16.equals(v1_15)) {
            int v1_17 = new java.util.HashMap(8);
            v1_17.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
            v1_17.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
            v1_17.put("speakerId", new androidx.room.util.TableInfo$Column("speakerId", "TEXT", 1, 0, 0, 1));
            v1_17.put("speakerName", new androidx.room.util.TableInfo$Column("speakerName", "TEXT", 1, 0, 0, 1));
            v1_17.put("speakerVersion", new androidx.room.util.TableInfo$Column("speakerVersion", "TEXT", 1, 0, 0, 1));
            v1_17.put("speakerResourceId", new androidx.room.util.TableInfo$Column("speakerResourceId", "TEXT", 1, 0, 0, 1));
            v1_17.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
            v1_17.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 1, 0, 0, 1));
            String v12_1 = new androidx.room.util.TableInfo("live_script_table", v1_17, new java.util.HashSet(v8_5), new java.util.HashSet(v8_5));
            int v1_1 = androidx.room.util.TableInfo.read(p24, "live_script_table");
            if (v12_1.equals(v1_1)) {
                int v1_3 = new java.util.HashMap(3);
                v1_3.put("roomScriptId", new androidx.room.util.TableInfo$Column("roomScriptId", "INTEGER", 1, 1, 0, 1));
                v1_3.put("goodsId", new androidx.room.util.TableInfo$Column("goodsId", "INTEGER", 1, 2, 0, 1));
                v1_3.put("sortOrder", new androidx.room.util.TableInfo$Column("sortOrder", "INTEGER", 1, 0, 0, 1));
                String v7_13 = new java.util.HashSet(0);
                String v11_6 = new java.util.HashSet(1);
                v11_6.add(new androidx.room.util.TableInfo$Index("index_room_script_goods_table_roomScriptId", 0, java.util.Arrays.asList(new String[] {"roomScriptId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
                String v4_5 = new androidx.room.util.TableInfo("room_script_goods_table", v1_3, v7_13, v11_6);
                int v1_4 = androidx.room.util.TableInfo.read(p24, "room_script_goods_table");
                if (v4_5.equals(v1_4)) {
                    int v1_6 = new java.util.HashMap(15);
                    v1_6.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                    v1_6.put("taskId", new androidx.room.util.TableInfo$Column("taskId", "TEXT", 1, 0, 0, 1));
                    v1_6.put("roomId", new androidx.room.util.TableInfo$Column("roomId", "TEXT", 1, 0, 0, 1));
                    v1_6.put("content", new androidx.room.util.TableInfo$Column("content", "TEXT", 1, 0, 0, 1));
                    v1_6.put("goodsId", new androidx.room.util.TableInfo$Column("goodsId", "INTEGER", 1, 0, 0, 1));
                    v1_6.put("goodsName", new androidx.room.util.TableInfo$Column("goodsName", "TEXT", 0, 0, 0, 1));
                    v1_6.put("goodsPrice", new androidx.room.util.TableInfo$Column("goodsPrice", "INTEGER", 1, 0, 0, 1));
                    v1_6.put("originPrice", new androidx.room.util.TableInfo$Column("originPrice", "INTEGER", 1, 0, 0, 1));
                    v1_6.put("firstCategory", new androidx.room.util.TableInfo$Column("firstCategory", "TEXT", 0, 0, 0, 1));
                    v1_6.put("secondCategory", new androidx.room.util.TableInfo$Column("secondCategory", "TEXT", 0, 0, 0, 1));
                    v1_6.put("saleTips", new androidx.room.util.TableInfo$Column("saleTips", "TEXT", 0, 0, 0, 1));
                    v1_6.put("discounts", new androidx.room.util.TableInfo$Column("discounts", "TEXT", 0, 0, 0, 1));
                    v1_6.put("salesGuarantee", new androidx.room.util.TableInfo$Column("salesGuarantee", "TEXT", 0, 0, 0, 1));
                    v1_6.put("order", new androidx.room.util.TableInfo$Column("order", "INTEGER", 1, 0, 0, 1));
                    v1_6.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 1, 0, 0, 1));
                    String v4_14 = new java.util.HashSet(0);
                    java.util.HashSet v5_4 = new java.util.HashSet(2);
                    v5_4.add(new androidx.room.util.TableInfo$Index("index_remote_script_table_taskId", 0, java.util.Arrays.asList(new String[] {"taskId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
                    v5_4.add(new androidx.room.util.TableInfo$Index("index_remote_script_table_taskId_order", 0, java.util.Arrays.asList(new String[] {"taskId", "order"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                    int v2_6 = new androidx.room.util.TableInfo("remote_script_table", v1_6, v4_14, v5_4);
                    androidx.room.RoomOpenHelper$ValidationResult v0_1 = androidx.room.util.TableInfo.read(p24, "remote_script_table");
                    if (v2_6.equals(v0_1)) {
                        return new androidx.room.RoomOpenHelper$ValidationResult(1, 0);
                    } else {
                        StringBuilder v3_16 = new StringBuilder();
                        v3_16.append("remote_script_table(com.yunke.api.home.model.RemoteScriptEntity).\n Expected:\n");
                        v3_16.append(v2_6);
                        v3_16.append("\n Found:\n");
                        v3_16.append(v0_1);
                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v3_16.toString());
                    }
                } else {
                    int v2_9 = new StringBuilder();
                    v2_9.append("room_script_goods_table(com.yunke.api.home.model.RoomScriptGoodsEntity).\n Expected:\n");
                    v2_9.append(v4_5);
                    v2_9.append("\n Found:\n");
                    v2_9.append(v1_4);
                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_9.toString());
                }
            } else {
                int v2_11 = new StringBuilder();
                v2_11.append("live_script_table(com.yunke.api.home.model.LiveScriptEntity).\n Expected:\n");
                v2_11.append(v12_1);
                v2_11.append("\n Found:\n");
                v2_11.append(v1_1);
                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_11.toString());
            }
        } else {
            int v2_13 = new StringBuilder();
            v2_13.append("script_table(com.yunke.api.home.model.ScriptEntity).\n Expected:\n");
            v2_13.append(v11_16);
            v2_13.append("\n Found:\n");
            v2_13.append(v1_15);
            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_13.toString());
        }
    }
}
