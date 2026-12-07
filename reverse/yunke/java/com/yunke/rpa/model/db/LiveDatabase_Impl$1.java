package com.yunke.rpa.model.db;
 class LiveDatabase_Impl$1 extends androidx.room.RoomOpenHelper$Delegate {
    final synthetic com.yunke.rpa.model.db.LiveDatabase_Impl this$0;

    public LiveDatabase_Impl$1(com.yunke.rpa.model.db.LiveDatabase_Impl p1, int p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void createAllTables(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_audience_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `taskId` INTEGER NOT NULL, `nickname` TEXT NOT NULL, `total` INTEGER NOT NULL, `recordTime` INTEGER NOT NULL, `isUpload` INTEGER NOT NULL)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_live_audience_table_taskId` ON `live_audience_table` (`taskId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_barrage_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `taskId` INTEGER NOT NULL, `nickname` TEXT NOT NULL, `uid` TEXT, `hideNickName` INTEGER NOT NULL, `msg` TEXT NOT NULL, `recordTime` INTEGER NOT NULL, `isUpload` INTEGER NOT NULL, `msgKey` TEXT, `msgType` INTEGER, `cloudUuid` TEXT)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_live_barrage_table_taskId` ON `live_barrage_table` (`taskId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_follow_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `taskId` INTEGER NOT NULL, `nickname` TEXT NOT NULL, `total` INTEGER NOT NULL, `recordTime` INTEGER NOT NULL, `isUpload` INTEGER NOT NULL)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_live_follow_table_taskId` ON `live_follow_table` (`taskId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_like_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `taskId` INTEGER NOT NULL, `nickname` TEXT NOT NULL, `count` INTEGER NOT NULL, `total` INTEGER NOT NULL, `recordTime` INTEGER NOT NULL, `isUpload` INTEGER NOT NULL)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_live_like_table_taskId` ON `live_like_table` (`taskId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_share_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `taskId` INTEGER NOT NULL, `nickname` TEXT NOT NULL, `recordTime` INTEGER NOT NULL, `isUpload` INTEGER NOT NULL)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_live_share_table_taskId` ON `live_share_table` (`taskId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_matching_rules_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `taskId` INTEGER NOT NULL, `action` TEXT NOT NULL, `actionType` TEXT NOT NULL, `nickname` TEXT, `msg` TEXT, `uid` TEXT, `match_rule_result_id` TEXT, `match_rule_reply_id` TEXT, `match_rule_reply_url` TEXT NOT NULL, `match_rule_replay_duration` INTEGER NOT NULL, `playState` INTEGER NOT NULL, `replayInterval` INTEGER NOT NULL, `replayContent` TEXT, `record_time` INTEGER NOT NULL)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_live_matching_rules_table_taskId` ON `live_matching_rules_table` (`taskId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_end_table` (`taskId` INTEGER NOT NULL, `liveTaskId` TEXT NOT NULL DEFAULT \'\', `followCount` TEXT, `viewDuration` TEXT, `giftGivers` TEXT, `virtualGifts` TEXT, `audienceCount` TEXT, `likeCount` TEXT, `dealOrderCount` TEXT, `transactionAmount` TEXT, `productExposure` TEXT, `conversionRate` TEXT, `isUpload` INTEGER NOT NULL, `recordTime` INTEGER NOT NULL, PRIMARY KEY(`taskId`))");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_live_end_table_taskId` ON `live_end_table` (`taskId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `live_single_data_table` (`taskId` INTEGER NOT NULL, `anchorName` TEXT, `startTime` TEXT, `liveDuration` TEXT, `virtualGifts` TEXT, `giftGivers` TEXT, `estimatedIncome` TEXT, `exposureCount` TEXT, `audienceCount` TEXT, `enterRoomRate` TEXT, `commentCount` TEXT, `commentRate` TEXT, `likeCount` TEXT, `likeRate` TEXT, `averageStayTime` TEXT, `followCount` TEXT, `isUpload` INTEGER NOT NULL, `recordTime` INTEGER NOT NULL, PRIMARY KEY(`taskId`))");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_live_single_data_table_taskId` ON `live_single_data_table` (`taskId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        p1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'e4dec4a18cea89087d97a81619244dd7\')");
        return;
    }

    public void dropAllTables(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("DROP TABLE IF EXISTS `live_audience_table`");
        p2.execSQL("DROP TABLE IF EXISTS `live_barrage_table`");
        p2.execSQL("DROP TABLE IF EXISTS `live_follow_table`");
        p2.execSQL("DROP TABLE IF EXISTS `live_like_table`");
        p2.execSQL("DROP TABLE IF EXISTS `live_share_table`");
        p2.execSQL("DROP TABLE IF EXISTS `live_matching_rules_table`");
        p2.execSQL("DROP TABLE IF EXISTS `live_end_table`");
        p2.execSQL("DROP TABLE IF EXISTS `live_single_data_table`");
        java.util.Iterator v1_2 = com.yunke.rpa.model.db.LiveDatabase_Impl.access$000(this.this$0);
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
        java.util.Iterator v1_2 = com.yunke.rpa.model.db.LiveDatabase_Impl.access$100(this.this$0);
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
        com.yunke.rpa.model.db.LiveDatabase_Impl.access$202(this.this$0, p2);
        com.yunke.rpa.model.db.LiveDatabase_Impl.access$300(this.this$0, p2);
        java.util.Iterator v1_2 = com.yunke.rpa.model.db.LiveDatabase_Impl.access$400(this.this$0);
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

    public androidx.room.RoomOpenHelper$ValidationResult onValidateSchema(androidx.sqlite.db.SupportSQLiteDatabase p29)
    {
        int v1_7 = new java.util.HashMap(6);
        v1_7.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
        v1_7.put("taskId", new androidx.room.util.TableInfo$Column("taskId", "INTEGER", 1, 0, 0, 1));
        v1_7.put("nickname", new androidx.room.util.TableInfo$Column("nickname", "TEXT", 1, 0, 0, 1));
        v1_7.put("total", new androidx.room.util.TableInfo$Column("total", "INTEGER", 1, 0, 0, 1));
        v1_7.put("recordTime", new androidx.room.util.TableInfo$Column("recordTime", "INTEGER", 1, 0, 0, 1));
        v1_7.put("isUpload", new androidx.room.util.TableInfo$Column("isUpload", "INTEGER", 1, 0, 0, 1));
        String v9_31 = new java.util.HashSet(0);
        String v11_6 = new java.util.HashSet(1);
        v11_6.add(new androidx.room.util.TableInfo$Index("index_live_audience_table_taskId", 0, java.util.Arrays.asList(new String[] {"taskId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
        StringBuilder v2_105 = new androidx.room.util.TableInfo("live_audience_table", v1_7, v9_31, v11_6);
        int v1_25 = androidx.room.util.TableInfo.read(p29, "live_audience_table");
        if (v2_105.equals(v1_25)) {
            int v1_33 = new java.util.HashMap(11);
            v1_33.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
            v1_33.put("taskId", new androidx.room.util.TableInfo$Column("taskId", "INTEGER", 1, 0, 0, 1));
            v1_33.put("nickname", new androidx.room.util.TableInfo$Column("nickname", "TEXT", 1, 0, 0, 1));
            v1_33.put("uid", new androidx.room.util.TableInfo$Column("uid", "TEXT", 0, 0, 0, 1));
            v1_33.put("hideNickName", new androidx.room.util.TableInfo$Column("hideNickName", "INTEGER", 1, 0, 0, 1));
            v1_33.put("msg", new androidx.room.util.TableInfo$Column("msg", "TEXT", 1, 0, 0, 1));
            v1_33.put("recordTime", new androidx.room.util.TableInfo$Column("recordTime", "INTEGER", 1, 0, 0, 1));
            v1_33.put("isUpload", new androidx.room.util.TableInfo$Column("isUpload", "INTEGER", 1, 0, 0, 1));
            v1_33.put("msgKey", new androidx.room.util.TableInfo$Column("msgKey", "TEXT", 0, 0, 0, 1));
            v1_33.put("msgType", new androidx.room.util.TableInfo$Column("msgType", "INTEGER", 0, 0, 0, 1));
            v1_33.put("cloudUuid", new androidx.room.util.TableInfo$Column("cloudUuid", "TEXT", 0, 0, 0, 1));
            StringBuilder v2_12 = new java.util.HashSet(0);
            java.util.List v13_4 = new java.util.HashSet(1);
            v13_4.add(new androidx.room.util.TableInfo$Index("index_live_barrage_table_taskId", 0, java.util.Arrays.asList(new String[] {"taskId"})), java.util.Arrays.asList(new String[] {"ASC"}))));
            String v9_3 = new androidx.room.util.TableInfo("live_barrage_table", v1_33, v2_12, v13_4);
            int v1_1 = androidx.room.util.TableInfo.read(p29, "live_barrage_table");
            if (v9_3.equals(v1_1)) {
                int v1_3 = new java.util.HashMap(6);
                v1_3.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                v1_3.put("taskId", new androidx.room.util.TableInfo$Column("taskId", "INTEGER", 1, 0, 0, 1));
                v1_3.put("nickname", new androidx.room.util.TableInfo$Column("nickname", "TEXT", 1, 0, 0, 1));
                v1_3.put("total", new androidx.room.util.TableInfo$Column("total", "INTEGER", 1, 0, 0, 1));
                v1_3.put("recordTime", new androidx.room.util.TableInfo$Column("recordTime", "INTEGER", 1, 0, 0, 1));
                v1_3.put("isUpload", new androidx.room.util.TableInfo$Column("isUpload", "INTEGER", 1, 0, 0, 1));
                StringBuilder v2_23 = new java.util.HashSet(0);
                String v9_6 = new java.util.HashSet(1);
                v9_6.add(new androidx.room.util.TableInfo$Index("index_live_follow_table_taskId", 0, java.util.Arrays.asList(new String[] {"taskId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                androidx.room.util.TableInfo v10_6 = new androidx.room.util.TableInfo("live_follow_table", v1_3, v2_23, v9_6);
                int v1_4 = androidx.room.util.TableInfo.read(p29, "live_follow_table");
                if (v10_6.equals(v1_4)) {
                    int v1_6 = new java.util.HashMap(7);
                    v1_6.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                    v1_6.put("taskId", new androidx.room.util.TableInfo$Column("taskId", "INTEGER", 1, 0, 0, 1));
                    v1_6.put("nickname", new androidx.room.util.TableInfo$Column("nickname", "TEXT", 1, 0, 0, 1));
                    v1_6.put("count", new androidx.room.util.TableInfo$Column("count", "INTEGER", 1, 0, 0, 1));
                    v1_6.put("total", new androidx.room.util.TableInfo$Column("total", "INTEGER", 1, 0, 0, 1));
                    v1_6.put("recordTime", new androidx.room.util.TableInfo$Column("recordTime", "INTEGER", 1, 0, 0, 1));
                    v1_6.put("isUpload", new androidx.room.util.TableInfo$Column("isUpload", "INTEGER", 1, 0, 0, 1));
                    StringBuilder v2_34 = new java.util.HashSet(0);
                    java.util.List v6_4 = new java.util.HashSet(1);
                    v6_4.add(new androidx.room.util.TableInfo$Index("index_live_like_table_taskId", 0, java.util.Arrays.asList(new String[] {"taskId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                    String v9_12 = new androidx.room.util.TableInfo("live_like_table", v1_6, v2_34, v6_4);
                    int v1_8 = androidx.room.util.TableInfo.read(p29, "live_like_table");
                    if (v9_12.equals(v1_8)) {
                        int v1_10 = new java.util.HashMap(5);
                        v1_10.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                        v1_10.put("taskId", new androidx.room.util.TableInfo$Column("taskId", "INTEGER", 1, 0, 0, 1));
                        v1_10.put("nickname", new androidx.room.util.TableInfo$Column("nickname", "TEXT", 1, 0, 0, 1));
                        v1_10.put("recordTime", new androidx.room.util.TableInfo$Column("recordTime", "INTEGER", 1, 0, 0, 1));
                        v1_10.put("isUpload", new androidx.room.util.TableInfo$Column("isUpload", "INTEGER", 1, 0, 0, 1));
                        StringBuilder v2_43 = new java.util.HashSet(0);
                        java.util.List v6_6 = new java.util.HashSet(1);
                        v6_6.add(new androidx.room.util.TableInfo$Index("index_live_share_table_taskId", 0, java.util.Arrays.asList(new String[] {"taskId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                        String v9_17 = new androidx.room.util.TableInfo("live_share_table", v1_10, v2_43, v6_6);
                        int v1_11 = androidx.room.util.TableInfo.read(p29, "live_share_table");
                        if (v9_17.equals(v1_11)) {
                            int v1_13 = new java.util.HashMap(15);
                            v1_13.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                            v1_13.put("taskId", new androidx.room.util.TableInfo$Column("taskId", "INTEGER", 1, 0, 0, 1));
                            v1_13.put("action", new androidx.room.util.TableInfo$Column("action", "TEXT", 1, 0, 0, 1));
                            v1_13.put("actionType", new androidx.room.util.TableInfo$Column("actionType", "TEXT", 1, 0, 0, 1));
                            v1_13.put("nickname", new androidx.room.util.TableInfo$Column("nickname", "TEXT", 0, 0, 0, 1));
                            v1_13.put("msg", new androidx.room.util.TableInfo$Column("msg", "TEXT", 0, 0, 0, 1));
                            v1_13.put("uid", new androidx.room.util.TableInfo$Column("uid", "TEXT", 0, 0, 0, 1));
                            v1_13.put("match_rule_result_id", new androidx.room.util.TableInfo$Column("match_rule_result_id", "TEXT", 0, 0, 0, 1));
                            v1_13.put("match_rule_reply_id", new androidx.room.util.TableInfo$Column("match_rule_reply_id", "TEXT", 0, 0, 0, 1));
                            v1_13.put("match_rule_reply_url", new androidx.room.util.TableInfo$Column("match_rule_reply_url", "TEXT", 1, 0, 0, 1));
                            v1_13.put("match_rule_replay_duration", new androidx.room.util.TableInfo$Column("match_rule_replay_duration", "INTEGER", 1, 0, 0, 1));
                            v1_13.put("playState", new androidx.room.util.TableInfo$Column("playState", "INTEGER", 1, 0, 0, 1));
                            v1_13.put("replayInterval", new androidx.room.util.TableInfo$Column("replayInterval", "INTEGER", 1, 0, 0, 1));
                            v1_13.put("replayContent", new androidx.room.util.TableInfo$Column("replayContent", "TEXT", 0, 0, 0, 1));
                            v1_13.put("record_time", new androidx.room.util.TableInfo$Column("record_time", "INTEGER", 1, 0, 0, 1));
                            StringBuilder v2_62 = new java.util.HashSet(0);
                            String v4_14 = new java.util.HashSet(1);
                            v4_14.add(new androidx.room.util.TableInfo$Index("index_live_matching_rules_table_taskId", 0, java.util.Arrays.asList(new String[] {"taskId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                            String v5_6 = new androidx.room.util.TableInfo("live_matching_rules_table", v1_13, v2_62, v4_14);
                            int v1_14 = androidx.room.util.TableInfo.read(p29, "live_matching_rules_table");
                            if (v5_6.equals(v1_14)) {
                                int v1_16 = new java.util.HashMap(14);
                                v1_16.put("taskId", new androidx.room.util.TableInfo$Column("taskId", "INTEGER", 1, 1, 0, 1));
                                v1_16.put("liveTaskId", new androidx.room.util.TableInfo$Column("liveTaskId", "TEXT", 1, 0, "\'\'", 1));
                                v1_16.put("followCount", new androidx.room.util.TableInfo$Column("followCount", "TEXT", 0, 0, 0, 1));
                                v1_16.put("viewDuration", new androidx.room.util.TableInfo$Column("viewDuration", "TEXT", 0, 0, 0, 1));
                                v1_16.put("giftGivers", new androidx.room.util.TableInfo$Column("giftGivers", "TEXT", 0, 0, 0, 1));
                                v1_16.put("virtualGifts", new androidx.room.util.TableInfo$Column("virtualGifts", "TEXT", 0, 0, 0, 1));
                                v1_16.put("audienceCount", new androidx.room.util.TableInfo$Column("audienceCount", "TEXT", 0, 0, 0, 1));
                                v1_16.put("likeCount", new androidx.room.util.TableInfo$Column("likeCount", "TEXT", 0, 0, 0, 1));
                                v1_16.put("dealOrderCount", new androidx.room.util.TableInfo$Column("dealOrderCount", "TEXT", 0, 0, 0, 1));
                                v1_16.put("transactionAmount", new androidx.room.util.TableInfo$Column("transactionAmount", "TEXT", 0, 0, 0, 1));
                                v1_16.put("productExposure", new androidx.room.util.TableInfo$Column("productExposure", "TEXT", 0, 0, 0, 1));
                                v1_16.put("conversionRate", new androidx.room.util.TableInfo$Column("conversionRate", "TEXT", 0, 0, 0, 1));
                                v1_16.put("isUpload", new androidx.room.util.TableInfo$Column("isUpload", "INTEGER", 1, 0, 0, 1));
                                v1_16.put("recordTime", new androidx.room.util.TableInfo$Column("recordTime", "INTEGER", 1, 0, 0, 1));
                                StringBuilder v2_80 = new java.util.HashSet(0);
                                String v9_33 = new java.util.HashSet(1);
                                v9_33.add(new androidx.room.util.TableInfo$Index("index_live_end_table_taskId", 0, java.util.Arrays.asList(new String[] {"taskId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                androidx.room.util.TableInfo v10_22 = new androidx.room.util.TableInfo("live_end_table", v1_16, v2_80, v9_33);
                                int v1_18 = androidx.room.util.TableInfo.read(p29, "live_end_table");
                                if (v10_22.equals(v1_18)) {
                                    int v1_20 = new java.util.HashMap(18);
                                    v1_20.put("taskId", new androidx.room.util.TableInfo$Column("taskId", "INTEGER", 1, 1, 0, 1));
                                    v1_20.put("anchorName", new androidx.room.util.TableInfo$Column("anchorName", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("startTime", new androidx.room.util.TableInfo$Column("startTime", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("liveDuration", new androidx.room.util.TableInfo$Column("liveDuration", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("virtualGifts", new androidx.room.util.TableInfo$Column("virtualGifts", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("giftGivers", new androidx.room.util.TableInfo$Column("giftGivers", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("estimatedIncome", new androidx.room.util.TableInfo$Column("estimatedIncome", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("exposureCount", new androidx.room.util.TableInfo$Column("exposureCount", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("audienceCount", new androidx.room.util.TableInfo$Column("audienceCount", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("enterRoomRate", new androidx.room.util.TableInfo$Column("enterRoomRate", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("commentCount", new androidx.room.util.TableInfo$Column("commentCount", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("commentRate", new androidx.room.util.TableInfo$Column("commentRate", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("likeCount", new androidx.room.util.TableInfo$Column("likeCount", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("likeRate", new androidx.room.util.TableInfo$Column("likeRate", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("averageStayTime", new androidx.room.util.TableInfo$Column("averageStayTime", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("followCount", new androidx.room.util.TableInfo$Column("followCount", "TEXT", 0, 0, 0, 1));
                                    v1_20.put("isUpload", new androidx.room.util.TableInfo$Column("isUpload", "INTEGER", 1, 0, 0, 1));
                                    v1_20.put("recordTime", new androidx.room.util.TableInfo$Column("recordTime", "INTEGER", 1, 0, 0, 1));
                                    StringBuilder v2_104 = new java.util.HashSet(0);
                                    String v4_19 = new java.util.HashSet(1);
                                    v4_19.add(new androidx.room.util.TableInfo$Index("index_live_single_data_table_taskId", 0, java.util.Arrays.asList(new String[] {"taskId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                    androidx.room.util.TableInfo v3_6 = new androidx.room.util.TableInfo("live_single_data_table", v1_20, v2_104, v4_19);
                                    androidx.room.RoomOpenHelper$ValidationResult v0_1 = androidx.room.util.TableInfo.read(p29, "live_single_data_table");
                                    if (v3_6.equals(v0_1)) {
                                        return new androidx.room.RoomOpenHelper$ValidationResult(1, 0);
                                    } else {
                                        StringBuilder v2_107 = new StringBuilder("live_single_data_table(com.yunke.rpa.model.db.LiveSingleDataEntity).\n Expected:\n");
                                        v2_107.append(v3_6);
                                        v2_107.append("\n Found:\n");
                                        v2_107.append(v0_1);
                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_107.toString());
                                    }
                                } else {
                                    StringBuilder v2_109 = new StringBuilder("live_end_table(com.yunke.rpa.model.db.EndLiveEntity).\n Expected:\n");
                                    v2_109.append(v10_22);
                                    v2_109.append("\n Found:\n");
                                    v2_109.append(v1_18);
                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_109.toString());
                                }
                            } else {
                                StringBuilder v2_111 = new StringBuilder("live_matching_rules_table(com.yunke.rpa.model.db.MatchingRuleRecordEntity).\n Expected:\n");
                                v2_111.append(v5_6);
                                v2_111.append("\n Found:\n");
                                v2_111.append(v1_14);
                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_111.toString());
                            }
                        } else {
                            StringBuilder v2_113 = new StringBuilder("live_share_table(com.yunke.rpa.model.db.ShareEntity).\n Expected:\n");
                            v2_113.append(v9_17);
                            v2_113.append("\n Found:\n");
                            v2_113.append(v1_11);
                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_113.toString());
                        }
                    } else {
                        StringBuilder v2_115 = new StringBuilder("live_like_table(com.yunke.rpa.model.db.LikeEntity).\n Expected:\n");
                        v2_115.append(v9_12);
                        v2_115.append("\n Found:\n");
                        v2_115.append(v1_8);
                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_115.toString());
                    }
                } else {
                    StringBuilder v2_117 = new StringBuilder("live_follow_table(com.yunke.rpa.model.db.FollowEntity).\n Expected:\n");
                    v2_117.append(v10_6);
                    v2_117.append("\n Found:\n");
                    v2_117.append(v1_4);
                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_117.toString());
                }
            } else {
                StringBuilder v2_120 = new StringBuilder("live_barrage_table(com.yunke.rpa.model.db.BarrageEntity).\n Expected:\n");
                v2_120.append(v9_3);
                v2_120.append("\n Found:\n");
                v2_120.append(v1_1);
                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_120.toString());
            }
        } else {
            androidx.room.util.TableInfo v3_14 = new StringBuilder("live_audience_table(com.yunke.rpa.model.db.AudienceEntity).\n Expected:\n");
            v3_14.append(v2_105);
            v3_14.append("\n Found:\n");
            v3_14.append(v1_25);
            return new androidx.room.RoomOpenHelper$ValidationResult(0, v3_14.toString());
        }
    }
}
