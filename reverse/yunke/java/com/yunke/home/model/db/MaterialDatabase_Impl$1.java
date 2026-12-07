package com.yunke.home.model.db;
 class MaterialDatabase_Impl$1 extends androidx.room.RoomOpenHelper$Delegate {
    final synthetic com.yunke.home.model.db.MaterialDatabase_Impl this$0;

    public MaterialDatabase_Impl$1(com.yunke.home.model.db.MaterialDatabase_Impl p1, int p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void createAllTables(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `video_material_group_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupName` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `allVideoDuration` INTEGER NOT NULL, `fileCount` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `video_material_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupId` INTEGER NOT NULL, `fileName` TEXT NOT NULL, `filePath` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `videoDuration` INTEGER NOT NULL, `fileAliasing` TEXT NOT NULL, `order` INTEGER NOT NULL)");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_video_material_table_groupId` ON `video_material_table` (`groupId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `voice_material_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupId` INTEGER NOT NULL, `fileName` TEXT NOT NULL, `filePath` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `voiceDuration` INTEGER NOT NULL, `order` INTEGER NOT NULL, FOREIGN KEY(`groupId`) REFERENCES `voice_material_group_table`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_voice_material_table_groupId` ON `voice_material_table` (`groupId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `voice_material_group_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupName` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `materialCount` INTEGER NOT NULL, `voiceDuration` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `interaction_material_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupId` INTEGER NOT NULL DEFAULT 0, `type` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `name` TEXT NOT NULL, `url` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `size` INTEGER NOT NULL DEFAULT 0, `keyword` TEXT, `fileName` TEXT, `order` INTEGER NOT NULL DEFAULT 0, `reply` TEXT)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `interaction_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupId` INTEGER NOT NULL DEFAULT 0, `type` INTEGER NOT NULL, `name` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `keyword` TEXT, `order` INTEGER NOT NULL DEFAULT 0, `reply` TEXT, `livePlatform` INTEGER NOT NULL DEFAULT 1)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `comment_material_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `fileName` TEXT NOT NULL, `url` TEXT NOT NULL, `keyword` TEXT NOT NULL, `duration` INTEGER NOT NULL, `size` INTEGER NOT NULL, `createTime` INTEGER, `updateTime` INTEGER)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `paster_material_group_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupName` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `materialSceneCount` INTEGER NOT NULL, `materialPasterCount` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `paster_material_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupId` INTEGER NOT NULL, `pasterName` TEXT NOT NULL, `endShowFilePath` TEXT NOT NULL, `endShowFileName` TEXT NOT NULL, `fileName` TEXT NOT NULL, `filePath` TEXT NOT NULL, `fileContentName` TEXT NOT NULL, `fileContentPath` TEXT NOT NULL, `fileContentJson` TEXT NOT NULL, `fileBgName` TEXT NOT NULL, `fileBgPath` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `materialPasterCount` INTEGER NOT NULL, `materialJson` TEXT NOT NULL, `order` INTEGER NOT NULL, `changeId` INTEGER NOT NULL, FOREIGN KEY(`groupId`) REFERENCES `paster_material_group_table`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_paster_material_table_groupId` ON `paster_material_table` (`groupId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `paster_layer_group_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupName` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `paster_layer_config_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `pasterName` TEXT NOT NULL, `groupId` INTEGER NOT NULL, `configJson` TEXT NOT NULL, `layerCount` INTEGER NOT NULL, `canvasWidth` INTEGER NOT NULL, `canvasHeight` INTEGER NOT NULL, `ratioType` INTEGER NOT NULL, `thumbnailPath` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `interaction_material_group_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupName` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `keyword_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `createTime` INTEGER)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `bgmusic_material_group_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupName` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `materialCount` INTEGER NOT NULL, `voiceDuration` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `bgmusic_material_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupId` INTEGER NOT NULL, `fileName` TEXT NOT NULL, `filePath` TEXT NOT NULL, `createTime` INTEGER, `updateTime` INTEGER, `voiceDuration` INTEGER NOT NULL, `order` INTEGER NOT NULL, FOREIGN KEY(`groupId`) REFERENCES `bgmusic_material_group_table`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        p1.execSQL("CREATE INDEX IF NOT EXISTS `index_bgmusic_material_table_groupId` ON `bgmusic_material_table` (`groupId`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `interaction_material_voice_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `groupId` INTEGER NOT NULL DEFAULT 0, `interactionMid` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `url` TEXT NOT NULL, `size` INTEGER NOT NULL DEFAULT 0, `fileName` TEXT, `createTime` INTEGER, `type` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        p1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'4f6d62b4f211cbe118e8441020c2b2fd\')");
        return;
    }

    public void dropAllTables(androidx.sqlite.db.SupportSQLiteDatabase p2)
    {
        p2.execSQL("DROP TABLE IF EXISTS `video_material_group_table`");
        p2.execSQL("DROP TABLE IF EXISTS `video_material_table`");
        p2.execSQL("DROP TABLE IF EXISTS `voice_material_table`");
        p2.execSQL("DROP TABLE IF EXISTS `voice_material_group_table`");
        p2.execSQL("DROP TABLE IF EXISTS `interaction_material_table`");
        p2.execSQL("DROP TABLE IF EXISTS `interaction_table`");
        p2.execSQL("DROP TABLE IF EXISTS `comment_material_table`");
        p2.execSQL("DROP TABLE IF EXISTS `paster_material_group_table`");
        p2.execSQL("DROP TABLE IF EXISTS `paster_material_table`");
        p2.execSQL("DROP TABLE IF EXISTS `paster_layer_group_table`");
        p2.execSQL("DROP TABLE IF EXISTS `paster_layer_config_table`");
        p2.execSQL("DROP TABLE IF EXISTS `interaction_material_group_table`");
        p2.execSQL("DROP TABLE IF EXISTS `keyword_table`");
        p2.execSQL("DROP TABLE IF EXISTS `bgmusic_material_group_table`");
        p2.execSQL("DROP TABLE IF EXISTS `bgmusic_material_table`");
        p2.execSQL("DROP TABLE IF EXISTS `interaction_material_voice_table`");
        java.util.Iterator v1_2 = com.yunke.home.model.db.MaterialDatabase_Impl.access$000(this.this$0);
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
        java.util.Iterator v1_2 = com.yunke.home.model.db.MaterialDatabase_Impl.access$100(this.this$0);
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
        com.yunke.home.model.db.MaterialDatabase_Impl.access$202(this.this$0, p2);
        p2.execSQL("PRAGMA foreign_keys = ON");
        com.yunke.home.model.db.MaterialDatabase_Impl.access$300(this.this$0, p2);
        java.util.Iterator v1_3 = com.yunke.home.model.db.MaterialDatabase_Impl.access$400(this.this$0);
        if (v1_3 != null) {
            java.util.Iterator v1_1 = v1_3.iterator();
            while (v1_1.hasNext()) {
                ((androidx.room.RoomDatabase$Callback) v1_1.next()).onOpen(p2);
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

    public androidx.room.RoomOpenHelper$ValidationResult onValidateSchema(androidx.sqlite.db.SupportSQLiteDatabase p36)
    {
        int v1_49 = new java.util.HashMap(6);
        v1_49.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
        v1_49.put("groupName", new androidx.room.util.TableInfo$Column("groupName", "TEXT", 1, 0, 0, 1));
        v1_49.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
        v1_49.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
        v1_49.put("allVideoDuration", new androidx.room.util.TableInfo$Column("allVideoDuration", "INTEGER", 1, 0, 0, 1));
        v1_49.put("fileCount", new androidx.room.util.TableInfo$Column("fileCount", "INTEGER", 1, 0, 0, 1));
        int v8_44 = 0;
        androidx.room.util.TableInfo$Column v10_9 = new androidx.room.util.TableInfo("video_material_group_table", v1_49, new java.util.HashSet(v8_44), new java.util.HashSet(v8_44));
        int v1_66 = androidx.room.util.TableInfo.read(p36, "video_material_group_table");
        if (v10_9.equals(v1_66)) {
            int v1_72 = new java.util.HashMap(9);
            v1_72.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
            v1_72.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "INTEGER", 1, 0, 0, 1));
            v1_72.put("fileName", new androidx.room.util.TableInfo$Column("fileName", "TEXT", 1, 0, 0, 1));
            v1_72.put("filePath", new androidx.room.util.TableInfo$Column("filePath", "TEXT", 1, 0, 0, 1));
            v1_72.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
            v1_72.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
            v1_72.put("videoDuration", new androidx.room.util.TableInfo$Column("videoDuration", "INTEGER", 1, 0, 0, 1));
            v1_72.put("fileAliasing", new androidx.room.util.TableInfo$Column("fileAliasing", "TEXT", 1, 0, 0, 1));
            v1_72.put("order", new androidx.room.util.TableInfo$Column("order", "INTEGER", 1, 0, 0, 1));
            int v13_17 = new java.util.HashSet(0);
            int v15_15 = new java.util.HashSet(1);
            v15_15.add(new androidx.room.util.TableInfo$Index("index_video_material_table_groupId", 0, java.util.Arrays.asList(new String[] {"groupId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
            StringBuilder v2_87 = new androidx.room.util.TableInfo("video_material_table", v1_72, v13_17, v15_15);
            int v1_42 = androidx.room.util.TableInfo.read(p36, "video_material_table");
            if (v2_87.equals(v1_42)) {
                int v1_44 = new java.util.HashMap(8);
                v1_44.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                v1_44.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "INTEGER", 1, 0, 0, 1));
                v1_44.put("fileName", new androidx.room.util.TableInfo$Column("fileName", "TEXT", 1, 0, 0, 1));
                v1_44.put("filePath", new androidx.room.util.TableInfo$Column("filePath", "TEXT", 1, 0, 0, 1));
                v1_44.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                v1_44.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                v1_44.put("voiceDuration", new androidx.room.util.TableInfo$Column("voiceDuration", "INTEGER", 1, 0, 0, 1));
                v1_44.put("order", new androidx.room.util.TableInfo$Column("order", "INTEGER", 1, 0, 0, 1));
                StringBuilder v2_99 = new java.util.HashSet(1);
                v2_99.add(new androidx.room.util.TableInfo$ForeignKey("voice_material_group_table", "CASCADE", "NO ACTION", java.util.Arrays.asList(new String[] {"groupId"})), java.util.Arrays.asList(new String[] {"id"}))));
                int v13_23 = new java.util.HashSet(1);
                v13_23.add(new androidx.room.util.TableInfo$Index("index_voice_material_table_groupId", 0, java.util.Arrays.asList(new String[] {"groupId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                String v7_17 = new androidx.room.util.TableInfo("voice_material_table", v1_44, v2_99, v13_23);
                int v1_46 = androidx.room.util.TableInfo.read(p36, "voice_material_table");
                if (v7_17.equals(v1_46)) {
                    int v1_48 = new java.util.HashMap(6);
                    v1_48.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                    v1_48.put("groupName", new androidx.room.util.TableInfo$Column("groupName", "TEXT", 1, 0, 0, 1));
                    v1_48.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                    v1_48.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                    v1_48.put("materialCount", new androidx.room.util.TableInfo$Column("materialCount", "INTEGER", 1, 0, 0, 1));
                    v1_48.put("voiceDuration", new androidx.room.util.TableInfo$Column("voiceDuration", "INTEGER", 1, 0, 0, 1));
                    int v13_26 = new androidx.room.util.TableInfo("voice_material_group_table", v1_48, new java.util.HashSet(v8_44), new java.util.HashSet(v8_44));
                    int v1_51 = androidx.room.util.TableInfo.read(p36, "voice_material_group_table");
                    if (v13_26.equals(v1_51)) {
                        int v1_53 = new java.util.HashMap(13);
                        v1_53.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                        v1_53.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "INTEGER", 1, 0, "0", 1));
                        v1_53.put("type", new androidx.room.util.TableInfo$Column("type", "INTEGER", 1, 0, 0, 1));
                        v1_53.put("duration", new androidx.room.util.TableInfo$Column("duration", "INTEGER", 1, 0, 0, 1));
                        v1_53.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
                        v1_53.put("url", new androidx.room.util.TableInfo$Column("url", "TEXT", 1, 0, 0, 1));
                        v1_53.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                        v1_53.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                        v1_53.put("size", new androidx.room.util.TableInfo$Column("size", "INTEGER", 1, 0, "0", 1));
                        v1_53.put("keyword", new androidx.room.util.TableInfo$Column("keyword", "TEXT", 0, 0, 0, 1));
                        v1_53.put("fileName", new androidx.room.util.TableInfo$Column("fileName", "TEXT", 0, 0, 0, 1));
                        v1_53.put("order", new androidx.room.util.TableInfo$Column("order", "INTEGER", 1, 0, "0", 1));
                        v1_53.put("reply", new androidx.room.util.TableInfo$Column("reply", "TEXT", 0, 0, 0, 1));
                        int v8_35 = new androidx.room.util.TableInfo("interaction_material_table", v1_53, new java.util.HashSet(0), new java.util.HashSet(0));
                        int v1_55 = androidx.room.util.TableInfo.read(p36, "interaction_material_table");
                        if (v8_35.equals(v1_55)) {
                            int v1_57 = new java.util.HashMap(10);
                            v1_57.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                            v1_57.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "INTEGER", 1, 0, "0", 1));
                            v1_57.put("type", new androidx.room.util.TableInfo$Column("type", "INTEGER", 1, 0, 0, 1));
                            v1_57.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
                            v1_57.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                            v1_57.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                            v1_57.put("keyword", new androidx.room.util.TableInfo$Column("keyword", "TEXT", 0, 0, 0, 1));
                            v1_57.put("order", new androidx.room.util.TableInfo$Column("order", "INTEGER", 1, 0, "0", 1));
                            v1_57.put("reply", new androidx.room.util.TableInfo$Column("reply", "TEXT", 0, 0, 0, 1));
                            v1_57.put("livePlatform", new androidx.room.util.TableInfo$Column("livePlatform", "INTEGER", 1, 0, "1", 1));
                            int v8_42 = new androidx.room.util.TableInfo("interaction_table", v1_57, new java.util.HashSet(0), new java.util.HashSet(0));
                            int v1_59 = androidx.room.util.TableInfo.read(p36, "interaction_table");
                            if (v8_42.equals(v1_59)) {
                                int v1_61 = new java.util.HashMap(9);
                                v1_61.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                v1_61.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
                                v1_61.put("fileName", new androidx.room.util.TableInfo$Column("fileName", "TEXT", 1, 0, 0, 1));
                                v1_61.put("url", new androidx.room.util.TableInfo$Column("url", "TEXT", 1, 0, 0, 1));
                                v1_61.put("keyword", new androidx.room.util.TableInfo$Column("keyword", "TEXT", 1, 0, 0, 1));
                                v1_61.put("duration", new androidx.room.util.TableInfo$Column("duration", "INTEGER", 1, 0, 0, 1));
                                v1_61.put("size", new androidx.room.util.TableInfo$Column("size", "INTEGER", 1, 0, 0, 1));
                                v1_61.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                v1_61.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                int v15_24 = new androidx.room.util.TableInfo("comment_material_table", v1_61, new java.util.HashSet(0), new java.util.HashSet(0));
                                int v1_63 = androidx.room.util.TableInfo.read(p36, "comment_material_table");
                                if (v15_24.equals(v1_63)) {
                                    int v1_65 = new java.util.HashMap(6);
                                    v1_65.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                    v1_65.put("groupName", new androidx.room.util.TableInfo$Column("groupName", "TEXT", 1, 0, 0, 1));
                                    v1_65.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                    v1_65.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                    v1_65.put("materialSceneCount", new androidx.room.util.TableInfo$Column("materialSceneCount", "INTEGER", 1, 0, 0, 1));
                                    v1_65.put("materialPasterCount", new androidx.room.util.TableInfo$Column("materialPasterCount", "INTEGER", 1, 0, 0, 1));
                                    int v15_27 = new androidx.room.util.TableInfo("paster_material_group_table", v1_65, new java.util.HashSet(0), new java.util.HashSet(0));
                                    int v1_68 = androidx.room.util.TableInfo.read(p36, "paster_material_group_table");
                                    if (v15_27.equals(v1_68)) {
                                        int v1_70 = new java.util.HashMap(18);
                                        v1_70.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                        v1_70.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "INTEGER", 1, 0, 0, 1));
                                        v1_70.put("pasterName", new androidx.room.util.TableInfo$Column("pasterName", "TEXT", 1, 0, 0, 1));
                                        v1_70.put("endShowFilePath", new androidx.room.util.TableInfo$Column("endShowFilePath", "TEXT", 1, 0, 0, 1));
                                        v1_70.put("endShowFileName", new androidx.room.util.TableInfo$Column("endShowFileName", "TEXT", 1, 0, 0, 1));
                                        v1_70.put("fileName", new androidx.room.util.TableInfo$Column("fileName", "TEXT", 1, 0, 0, 1));
                                        v1_70.put("filePath", new androidx.room.util.TableInfo$Column("filePath", "TEXT", 1, 0, 0, 1));
                                        v1_70.put("fileContentName", new androidx.room.util.TableInfo$Column("fileContentName", "TEXT", 1, 0, 0, 1));
                                        v1_70.put("fileContentPath", new androidx.room.util.TableInfo$Column("fileContentPath", "TEXT", 1, 0, 0, 1));
                                        v1_70.put("fileContentJson", new androidx.room.util.TableInfo$Column("fileContentJson", "TEXT", 1, 0, 0, 1));
                                        v1_70.put("fileBgName", new androidx.room.util.TableInfo$Column("fileBgName", "TEXT", 1, 0, 0, 1));
                                        v1_70.put("fileBgPath", new androidx.room.util.TableInfo$Column("fileBgPath", "TEXT", 1, 0, 0, 1));
                                        v1_70.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                        v1_70.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                        v1_70.put("materialPasterCount", new androidx.room.util.TableInfo$Column("materialPasterCount", "INTEGER", 1, 0, 0, 1));
                                        v1_70.put("materialJson", new androidx.room.util.TableInfo$Column("materialJson", "TEXT", 1, 0, 0, 1));
                                        v1_70.put("order", new androidx.room.util.TableInfo$Column("order", "INTEGER", 1, 0, 0, 1));
                                        v1_70.put("changeId", new androidx.room.util.TableInfo$Column("changeId", "INTEGER", 1, 0, 0, 1));
                                        StringBuilder v2_186 = new java.util.HashSet(1);
                                        v2_186.add(new androidx.room.util.TableInfo$ForeignKey("paster_material_group_table", "CASCADE", "NO ACTION", java.util.Arrays.asList(new String[] {"groupId"})), java.util.Arrays.asList(new String[] {"id"}))));
                                        int v13_54 = new java.util.HashSet(1);
                                        v13_54.add(new androidx.room.util.TableInfo$Index("index_paster_material_table_groupId", 0, java.util.Arrays.asList(new String[] {"groupId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                        String v3_48 = new androidx.room.util.TableInfo("paster_material_table", v1_70, v2_186, v13_54);
                                        int v1_74 = androidx.room.util.TableInfo.read(p36, "paster_material_table");
                                        if (v3_48.equals(v1_74)) {
                                            int v1_76 = new java.util.HashMap(4);
                                            v1_76.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                            v1_76.put("groupName", new androidx.room.util.TableInfo$Column("groupName", "TEXT", 1, 0, 0, 1));
                                            v1_76.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                            v1_76.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                            int v8_51 = 0;
                                            String v7_31 = new androidx.room.util.TableInfo("paster_layer_group_table", v1_76, new java.util.HashSet(v8_51), new java.util.HashSet(v8_51));
                                            int v1_78 = androidx.room.util.TableInfo.read(p36, "paster_layer_group_table");
                                            if (v7_31.equals(v1_78)) {
                                                int v1_80 = new java.util.HashMap(11);
                                                v1_80.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                v1_80.put("pasterName", new androidx.room.util.TableInfo$Column("pasterName", "TEXT", 1, 0, 0, 1));
                                                v1_80.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "INTEGER", 1, 0, 0, 1));
                                                v1_80.put("configJson", new androidx.room.util.TableInfo$Column("configJson", "TEXT", 1, 0, 0, 1));
                                                v1_80.put("layerCount", new androidx.room.util.TableInfo$Column("layerCount", "INTEGER", 1, 0, 0, 1));
                                                v1_80.put("canvasWidth", new androidx.room.util.TableInfo$Column("canvasWidth", "INTEGER", 1, 0, 0, 1));
                                                v1_80.put("canvasHeight", new androidx.room.util.TableInfo$Column("canvasHeight", "INTEGER", 1, 0, 0, 1));
                                                v1_80.put("ratioType", new androidx.room.util.TableInfo$Column("ratioType", "INTEGER", 1, 0, 0, 1));
                                                v1_80.put("thumbnailPath", new androidx.room.util.TableInfo$Column("thumbnailPath", "TEXT", 1, 0, 0, 1));
                                                v1_80.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                v1_80.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                String v7_2 = new androidx.room.util.TableInfo("paster_layer_config_table", v1_80, new java.util.HashSet(0), new java.util.HashSet(0));
                                                int v1_2 = androidx.room.util.TableInfo.read(p36, "paster_layer_config_table");
                                                if (v7_2.equals(v1_2)) {
                                                    int v1_4 = new java.util.HashMap(4);
                                                    v1_4.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                    v1_4.put("groupName", new androidx.room.util.TableInfo$Column("groupName", "TEXT", 1, 0, 0, 1));
                                                    v1_4.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                    v1_4.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                    String v7_4 = new androidx.room.util.TableInfo("interaction_material_group_table", v1_4, new java.util.HashSet(0), new java.util.HashSet(0));
                                                    int v1_6 = androidx.room.util.TableInfo.read(p36, "interaction_material_group_table");
                                                    if (v7_4.equals(v1_6)) {
                                                        int v1_8 = new java.util.HashMap(3);
                                                        v1_8.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                        v1_8.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
                                                        v1_8.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                        String v7_6 = new androidx.room.util.TableInfo("keyword_table", v1_8, new java.util.HashSet(0), new java.util.HashSet(0));
                                                        int v1_10 = androidx.room.util.TableInfo.read(p36, "keyword_table");
                                                        if (v7_6.equals(v1_10)) {
                                                            int v1_12 = new java.util.HashMap(6);
                                                            v1_12.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                            v1_12.put("groupName", new androidx.room.util.TableInfo$Column("groupName", "TEXT", 1, 0, 0, 1));
                                                            v1_12.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                            v1_12.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                            v1_12.put("materialCount", new androidx.room.util.TableInfo$Column("materialCount", "INTEGER", 1, 0, 0, 1));
                                                            v1_12.put("voiceDuration", new androidx.room.util.TableInfo$Column("voiceDuration", "INTEGER", 1, 0, 0, 1));
                                                            int v8_8 = new androidx.room.util.TableInfo("bgmusic_material_group_table", v1_12, new java.util.HashSet(0), new java.util.HashSet(0));
                                                            int v1_14 = androidx.room.util.TableInfo.read(p36, "bgmusic_material_group_table");
                                                            if (v8_8.equals(v1_14)) {
                                                                int v1_16 = new java.util.HashMap(8);
                                                                v1_16.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                v1_16.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "INTEGER", 1, 0, 0, 1));
                                                                v1_16.put("fileName", new androidx.room.util.TableInfo$Column("fileName", "TEXT", 1, 0, 0, 1));
                                                                v1_16.put("filePath", new androidx.room.util.TableInfo$Column("filePath", "TEXT", 1, 0, 0, 1));
                                                                v1_16.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                                v1_16.put("updateTime", new androidx.room.util.TableInfo$Column("updateTime", "INTEGER", 0, 0, 0, 1));
                                                                v1_16.put("voiceDuration", new androidx.room.util.TableInfo$Column("voiceDuration", "INTEGER", 1, 0, 0, 1));
                                                                v1_16.put("order", new androidx.room.util.TableInfo$Column("order", "INTEGER", 1, 0, 0, 1));
                                                                StringBuilder v2_44 = new java.util.HashSet(1);
                                                                v2_44.add(new androidx.room.util.TableInfo$ForeignKey("bgmusic_material_group_table", "CASCADE", "NO ACTION", java.util.Arrays.asList(new String[] {"groupId"})), java.util.Arrays.asList(new String[] {"id"}))));
                                                                String v3_18 = new java.util.HashSet(1);
                                                                v3_18.add(new androidx.room.util.TableInfo$Index("index_bgmusic_material_table_groupId", 0, java.util.Arrays.asList(new String[] {"groupId"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                                                                androidx.room.util.TableInfo v6_3 = new androidx.room.util.TableInfo("bgmusic_material_table", v1_16, v2_44, v3_18);
                                                                int v1_18 = androidx.room.util.TableInfo.read(p36, "bgmusic_material_table");
                                                                if (v6_3.equals(v1_18)) {
                                                                    int v1_20 = new java.util.HashMap(9);
                                                                    v1_20.put("id", new androidx.room.util.TableInfo$Column("id", "INTEGER", 1, 1, 0, 1));
                                                                    v1_20.put("groupId", new androidx.room.util.TableInfo$Column("groupId", "INTEGER", 1, 0, "0", 1));
                                                                    v1_20.put("interactionMid", new androidx.room.util.TableInfo$Column("interactionMid", "INTEGER", 1, 0, 0, 1));
                                                                    v1_20.put("duration", new androidx.room.util.TableInfo$Column("duration", "INTEGER", 1, 0, 0, 1));
                                                                    v1_20.put("url", new androidx.room.util.TableInfo$Column("url", "TEXT", 1, 0, 0, 1));
                                                                    v1_20.put("size", new androidx.room.util.TableInfo$Column("size", "INTEGER", 1, 0, "0", 1));
                                                                    v1_20.put("fileName", new androidx.room.util.TableInfo$Column("fileName", "TEXT", 0, 0, 0, 1));
                                                                    v1_20.put("createTime", new androidx.room.util.TableInfo$Column("createTime", "INTEGER", 0, 0, 0, 1));
                                                                    v1_20.put("type", new androidx.room.util.TableInfo$Column("type", "INTEGER", 1, 0, 0, 1));
                                                                    androidx.room.util.TableInfo v4_2 = new androidx.room.util.TableInfo("interaction_material_voice_table", v1_20, new java.util.HashSet(0), new java.util.HashSet(0));
                                                                    androidx.room.RoomOpenHelper$ValidationResult v0_1 = androidx.room.util.TableInfo.read(p36, "interaction_material_voice_table");
                                                                    if (v4_2.equals(v0_1)) {
                                                                        return new androidx.room.RoomOpenHelper$ValidationResult(1, 0);
                                                                    } else {
                                                                        StringBuilder v2_55 = new StringBuilder();
                                                                        v2_55.append("interaction_material_voice_table(com.yunke.home.model.db.table.InteractionMaterialVoiceEntity).\n Expected:\n");
                                                                        v2_55.append(v4_2);
                                                                        v2_55.append("\n Found:\n");
                                                                        v2_55.append(v0_1);
                                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_55.toString());
                                                                    }
                                                                } else {
                                                                    StringBuilder v2_57 = new StringBuilder();
                                                                    v2_57.append("bgmusic_material_table(com.yunke.home.model.db.table.BGMusicMaterialEntity).\n Expected:\n");
                                                                    v2_57.append(v6_3);
                                                                    v2_57.append("\n Found:\n");
                                                                    v2_57.append(v1_18);
                                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_57.toString());
                                                                }
                                                            } else {
                                                                StringBuilder v2_59 = new StringBuilder();
                                                                v2_59.append("bgmusic_material_group_table(com.yunke.home.model.db.table.BGMusicMaterialGroupEntity).\n Expected:\n");
                                                                v2_59.append(v8_8);
                                                                v2_59.append("\n Found:\n");
                                                                v2_59.append(v1_14);
                                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_59.toString());
                                                            }
                                                        } else {
                                                            StringBuilder v2_61 = new StringBuilder();
                                                            v2_61.append("keyword_table(com.yunke.home.model.db.table.KeywordEntity).\n Expected:\n");
                                                            v2_61.append(v7_6);
                                                            v2_61.append("\n Found:\n");
                                                            v2_61.append(v1_10);
                                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_61.toString());
                                                        }
                                                    } else {
                                                        StringBuilder v2_63 = new StringBuilder();
                                                        v2_63.append("interaction_material_group_table(com.yunke.home.model.db.table.InteractionMaterialGroupEntity).\n Expected:\n");
                                                        v2_63.append(v7_4);
                                                        v2_63.append("\n Found:\n");
                                                        v2_63.append(v1_6);
                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_63.toString());
                                                    }
                                                } else {
                                                    StringBuilder v2_65 = new StringBuilder();
                                                    v2_65.append("paster_layer_config_table(com.yunke.home.model.db.table.PasterLayerConfigEntity).\n Expected:\n");
                                                    v2_65.append(v7_2);
                                                    v2_65.append("\n Found:\n");
                                                    v2_65.append(v1_2);
                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_65.toString());
                                                }
                                            } else {
                                                StringBuilder v2_67 = new StringBuilder();
                                                v2_67.append("paster_layer_group_table(com.yunke.home.model.db.table.PasterLayerGroupEntity).\n Expected:\n");
                                                v2_67.append(v7_31);
                                                v2_67.append("\n Found:\n");
                                                v2_67.append(v1_78);
                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_67.toString());
                                            }
                                        } else {
                                            StringBuilder v2_69 = new StringBuilder();
                                            v2_69.append("paster_material_table(com.yunke.home.model.db.table.PasterMaterialEntity).\n Expected:\n");
                                            v2_69.append(v3_48);
                                            v2_69.append("\n Found:\n");
                                            v2_69.append(v1_74);
                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_69.toString());
                                        }
                                    } else {
                                        StringBuilder v2_71 = new StringBuilder();
                                        v2_71.append("paster_material_group_table(com.yunke.home.model.db.table.PasterMaterialGroupEntity).\n Expected:\n");
                                        v2_71.append(v15_27);
                                        v2_71.append("\n Found:\n");
                                        v2_71.append(v1_68);
                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_71.toString());
                                    }
                                } else {
                                    StringBuilder v2_73 = new StringBuilder();
                                    v2_73.append("comment_material_table(com.yunke.home.model.db.table.CommentMaterialEntity).\n Expected:\n");
                                    v2_73.append(v15_24);
                                    v2_73.append("\n Found:\n");
                                    v2_73.append(v1_63);
                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_73.toString());
                                }
                            } else {
                                StringBuilder v2_75 = new StringBuilder();
                                v2_75.append("interaction_table(com.yunke.home.model.db.table.InteractionMaterialEntity).\n Expected:\n");
                                v2_75.append(v8_42);
                                v2_75.append("\n Found:\n");
                                v2_75.append(v1_59);
                                return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_75.toString());
                            }
                        } else {
                            StringBuilder v2_77 = new StringBuilder();
                            v2_77.append("interaction_material_table(com.yunke.home.model.db.table.InteractionMaterialOldEntity).\n Expected:\n");
                            v2_77.append(v8_35);
                            v2_77.append("\n Found:\n");
                            v2_77.append(v1_55);
                            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_77.toString());
                        }
                    } else {
                        StringBuilder v2_79 = new StringBuilder();
                        v2_79.append("voice_material_group_table(com.yunke.home.model.db.table.VoiceMaterialGroupEntity).\n Expected:\n");
                        v2_79.append(v13_26);
                        v2_79.append("\n Found:\n");
                        v2_79.append(v1_51);
                        return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_79.toString());
                    }
                } else {
                    StringBuilder v2_81 = new StringBuilder();
                    v2_81.append("voice_material_table(com.yunke.home.model.db.table.VoiceMaterialEntity).\n Expected:\n");
                    v2_81.append(v7_17);
                    v2_81.append("\n Found:\n");
                    v2_81.append(v1_46);
                    return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_81.toString());
                }
            } else {
                String v3_36 = new StringBuilder();
                v3_36.append("video_material_table(com.yunke.home.model.db.table.VideoMaterialEntity).\n Expected:\n");
                v3_36.append(v2_87);
                v3_36.append("\n Found:\n");
                v3_36.append(v1_42);
                return new androidx.room.RoomOpenHelper$ValidationResult(0, v3_36.toString());
            }
        } else {
            StringBuilder v2_83 = new StringBuilder();
            v2_83.append("video_material_group_table(com.yunke.home.model.db.table.VideoMaterialGroupEntity).\n Expected:\n");
            v2_83.append(v10_9);
            v2_83.append("\n Found:\n");
            v2_83.append(v1_66);
            return new androidx.room.RoomOpenHelper$ValidationResult(0, v2_83.toString());
        }
    }
}
