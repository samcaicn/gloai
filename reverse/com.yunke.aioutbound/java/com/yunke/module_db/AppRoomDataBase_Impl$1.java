package com.yunke.module_db;
 class AppRoomDataBase_Impl$1 extends androidx.room.RoomOpenHelper$Delegate {
    final synthetic com.yunke.module_db.AppRoomDataBase_Impl this$0;

    public AppRoomDataBase_Impl$1(com.yunke.module_db.AppRoomDataBase_Impl p1, int p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void createAllTables(androidx.sqlite.db.SupportSQLiteDatabase p1)
    {
        p1.execSQL("CREATE TABLE IF NOT EXISTS `script` (`parent_id` INTEGER NOT NULL, `type` TEXT NOT NULL, `name` TEXT NOT NULL, `path` TEXT NOT NULL, `text_content` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `status` INTEGER NOT NULL, `remark` TEXT NOT NULL, `position` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `customer` (`customer_id` TEXT, `customer_name` TEXT, `company` TEXT, `position` TEXT, `cell_phone` TEXT NOT NULL, `group_id` TEXT, `group_name` TEXT, `user_id` TEXT, `editor_id` TEXT, `create_time` TEXT, `update_time` TEXT, `follow_time` TEXT, `last_action_time` TEXT, `last_to_sea_time` TEXT, `last_connect_time` TEXT, `version_time` TEXT, `first_char` TEXT NOT NULL, `wechat_id` TEXT DEFAULT \'\', `task_id` TEXT, `plan_id` TEXT, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `remark` TEXT)");
        p1.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_customer_customer_id` ON `customer` (`customer_id`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `script_tag` (`script_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `call_type` INTEGER NOT NULL, `data_source` INTEGER NOT NULL, `status` INTEGER NOT NULL)");
        p1.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_script_tag_name_call_type` ON `script_tag` (`name`, `call_type`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `script_record` (`script_id` INTEGER NOT NULL, `server_id` INTEGER NOT NULL, `type` INTEGER NOT NULL, `path` TEXT NOT NULL, `text_content` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `call_type` INTEGER NOT NULL, `data_source` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `status` INTEGER NOT NULL, `remark` TEXT NOT NULL, `position` INTEGER NOT NULL, `clone_path` TEXT NOT NULL, `clone_duration` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `script_group` (`name` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `call_type` INTEGER NOT NULL, `server_id` INTEGER NOT NULL, `data_source` INTEGER NOT NULL, `status` INTEGER NOT NULL, `remark` TEXT NOT NULL, `position` INTEGER NOT NULL)");
        p1.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_script_group_name_call_type` ON `script_group` (`name`, `call_type`)");
        p1.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_script_group_server_id` ON `script_group` (`server_id`)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `script_list` (`group_id` INTEGER NOT NULL, `create_time` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `call_type` INTEGER NOT NULL, `server_id` INTEGER NOT NULL, `data_source` INTEGER NOT NULL, `status` INTEGER NOT NULL, `remark` TEXT NOT NULL, `position` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `call_record` (`call_id` TEXT NOT NULL, `task_id` TEXT NOT NULL, `phone` TEXT NOT NULL, `customer_id` TEXT NOT NULL, `customer_name` TEXT NOT NULL, `company` TEXT NOT NULL, `content` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `intention` TEXT NOT NULL, `summary` TEXT NOT NULL, `next_contact_time` TEXT NOT NULL, `tip_type` INTEGER NOT NULL, `progress` INTEGER NOT NULL, `phone_call_id` TEXT NOT NULL, `call_type` INTEGER NOT NULL, `hang_up_type` INTEGER NOT NULL, `remark` TEXT NOT NULL, `path` TEXT NOT NULL, `upload_status` INTEGER NOT NULL, `call_start_time` INTEGER NOT NULL, `call_seconds` INTEGER NOT NULL, `action_id` TEXT NOT NULL, `usage_input_text` INTEGER NOT NULL, `usage_input_audio` INTEGER NOT NULL, `usage_cached_text` INTEGER NOT NULL, `usage_cached_audio` INTEGER NOT NULL, `usage_output_text` INTEGER NOT NULL, `usage_output_audio` INTEGER NOT NULL, `submit_status` INTEGER NOT NULL, `ordinary_telephone` INTEGER NOT NULL, `normal_tag` TEXT NOT NULL, `task_sub_id` TEXT NOT NULL, `received_status` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `call_task_customer` (`customer_id` TEXT NOT NULL, `customer_name` TEXT NOT NULL, `company` TEXT NOT NULL, `position` TEXT NOT NULL, `cell_phone` TEXT NOT NULL, `remark` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `initiate_remark` TEXT NOT NULL, `receive_remark` TEXT NOT NULL, `additional_notes` TEXT NOT NULL, `task_id` TEXT NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `prompt` (`name` TEXT NOT NULL, `content` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `remark` TEXT NOT NULL, `data_source` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `wx_queue_item` (`task_id` TEXT NOT NULL, `task_sub_id` TEXT NOT NULL, `phone` TEXT NOT NULL, `customer_name` TEXT NOT NULL, `wechat_number` TEXT NOT NULL, `action_type` TEXT NOT NULL, `group_id` TEXT NOT NULL, `script_id_list_json` TEXT NOT NULL, `call_action_id` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `status` INTEGER NOT NULL, `execute_type` INTEGER NOT NULL, `remark` TEXT NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `call_config` (`setting_config` TEXT NOT NULL, `call_type` INTEGER NOT NULL, `setting_config_new` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `remark` TEXT NOT NULL, `end_time` INTEGER NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS `no_ai_call` (`phone` TEXT NOT NULL, `start_time` INTEGER NOT NULL, `end_time` INTEGER NOT NULL, `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
        p1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        p1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'195049b800ad0ad9c1a4ab9ac656dfb1\')");
        return;
    }

    public void dropAllTables(androidx.sqlite.db.SupportSQLiteDatabase p4)
    {
        p4.execSQL("DROP TABLE IF EXISTS `script`");
        p4.execSQL("DROP TABLE IF EXISTS `customer`");
        p4.execSQL("DROP TABLE IF EXISTS `script_tag`");
        p4.execSQL("DROP TABLE IF EXISTS `script_record`");
        p4.execSQL("DROP TABLE IF EXISTS `script_group`");
        p4.execSQL("DROP TABLE IF EXISTS `script_list`");
        p4.execSQL("DROP TABLE IF EXISTS `call_record`");
        p4.execSQL("DROP TABLE IF EXISTS `call_task_customer`");
        p4.execSQL("DROP TABLE IF EXISTS `prompt`");
        p4.execSQL("DROP TABLE IF EXISTS `wx_queue_item`");
        p4.execSQL("DROP TABLE IF EXISTS `call_config`");
        p4.execSQL("DROP TABLE IF EXISTS `no_ai_call`");
        if (com.yunke.module_db.AppRoomDataBase_Impl.access$000(this.this$0) != null) {
            int v0_13 = com.yunke.module_db.AppRoomDataBase_Impl.access$100(this.this$0).size();
            int v1 = 0;
            while (v1 < v0_13) {
                ((androidx.room.RoomDatabase$Callback) com.yunke.module_db.AppRoomDataBase_Impl.access$200(this.this$0).get(v1)).onDestructiveMigration(p4);
                v1++;
            }
        }
        return;
    }

    public void onCreate(androidx.sqlite.db.SupportSQLiteDatabase p4)
    {
        if (com.yunke.module_db.AppRoomDataBase_Impl.access$300(this.this$0) != null) {
            int v0_4 = com.yunke.module_db.AppRoomDataBase_Impl.access$400(this.this$0).size();
            int v1 = 0;
            while (v1 < v0_4) {
                ((androidx.room.RoomDatabase$Callback) com.yunke.module_db.AppRoomDataBase_Impl.access$500(this.this$0).get(v1)).onCreate(p4);
                v1++;
            }
        }
        return;
    }

    public void onOpen(androidx.sqlite.db.SupportSQLiteDatabase p4)
    {
        com.yunke.module_db.AppRoomDataBase_Impl.access$602(this.this$0, p4);
        com.yunke.module_db.AppRoomDataBase_Impl.access$700(this.this$0, p4);
        if (com.yunke.module_db.AppRoomDataBase_Impl.access$800(this.this$0) != null) {
            int v0_2 = com.yunke.module_db.AppRoomDataBase_Impl.access$900(this.this$0).size();
            int v1 = 0;
            while (v1 < v0_2) {
                ((androidx.room.RoomDatabase$Callback) com.yunke.module_db.AppRoomDataBase_Impl.access$1000(this.this$0).get(v1)).onOpen(p4);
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

    public androidx.room.RoomOpenHelper$ValidationResult onValidateSchema(androidx.sqlite.db.SupportSQLiteDatabase p35)
    {
        int v1_37 = new java.util.HashMap(10);
        v1_37.put("parent_id", new androidx.room.util.TableInfo$Column("parent_id", "INTEGER", 1, 0, 0, 1));
        v1_37.put("type", new androidx.room.util.TableInfo$Column("type", "TEXT", 1, 0, 0, 1));
        v1_37.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
        v1_37.put("path", new androidx.room.util.TableInfo$Column("path", "TEXT", 1, 0, 0, 1));
        v1_37.put("text_content", new androidx.room.util.TableInfo$Column("text_content", "TEXT", 1, 0, 0, 1));
        v1_37.put("create_time", new androidx.room.util.TableInfo$Column("create_time", "INTEGER", 1, 0, 0, 1));
        v1_37.put("_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1));
        v1_37.put("status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1));
        v1_37.put("remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 1, 0, 0, 1));
        androidx.room.util.TableInfo$Column v14_1 = new androidx.room.util.TableInfo("script", v1_37, ax3.w(v1_37, "position", new androidx.room.util.TableInfo$Column("position", "INTEGER", 1, 0, 0, 1), 0), new java.util.HashSet(0));
        int v1_6 = androidx.room.util.TableInfo.read(p35, "script");
        if (v14_1.equals(v1_6)) {
            int v1_12 = new java.util.HashMap(22);
            v1_12.put("customer_id", new androidx.room.util.TableInfo$Column("customer_id", "TEXT", 0, 0, 0, 1));
            v1_12.put("customer_name", new androidx.room.util.TableInfo$Column("customer_name", "TEXT", 0, 0, 0, 1));
            v1_12.put("company", new androidx.room.util.TableInfo$Column("company", "TEXT", 0, 0, 0, 1));
            v1_12.put("position", new androidx.room.util.TableInfo$Column("position", "TEXT", 0, 0, 0, 1));
            v1_12.put("cell_phone", new androidx.room.util.TableInfo$Column("cell_phone", "TEXT", 1, 0, 0, 1));
            v1_12.put("group_id", new androidx.room.util.TableInfo$Column("group_id", "TEXT", 0, 0, 0, 1));
            v1_12.put("group_name", new androidx.room.util.TableInfo$Column("group_name", "TEXT", 0, 0, 0, 1));
            v1_12.put("user_id", new androidx.room.util.TableInfo$Column("user_id", "TEXT", 0, 0, 0, 1));
            v1_12.put("editor_id", new androidx.room.util.TableInfo$Column("editor_id", "TEXT", 0, 0, 0, 1));
            v1_12.put("create_time", new androidx.room.util.TableInfo$Column("create_time", "TEXT", 0, 0, 0, 1));
            v1_12.put("update_time", new androidx.room.util.TableInfo$Column("update_time", "TEXT", 0, 0, 0, 1));
            v1_12.put("follow_time", new androidx.room.util.TableInfo$Column("follow_time", "TEXT", 0, 0, 0, 1));
            v1_12.put("last_action_time", new androidx.room.util.TableInfo$Column("last_action_time", "TEXT", 0, 0, 0, 1));
            v1_12.put("last_to_sea_time", new androidx.room.util.TableInfo$Column("last_to_sea_time", "TEXT", 0, 0, 0, 1));
            v1_12.put("last_connect_time", new androidx.room.util.TableInfo$Column("last_connect_time", "TEXT", 0, 0, 0, 1));
            v1_12.put("version_time", new androidx.room.util.TableInfo$Column("version_time", "TEXT", 0, 0, 0, 1));
            v1_12.put("first_char", new androidx.room.util.TableInfo$Column("first_char", "TEXT", 1, 0, 0, 1));
            v1_12.put("wechat_id", new androidx.room.util.TableInfo$Column("wechat_id", "TEXT", 0, 0, "\'\'", 1));
            v1_12.put("task_id", new androidx.room.util.TableInfo$Column("task_id", "TEXT", 0, 0, 0, 1));
            v1_12.put("plan_id", new androidx.room.util.TableInfo$Column("plan_id", "TEXT", 0, 0, 0, 1));
            v1_12.put("_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1));
            String v11_21 = ax3.w(v1_12, "remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 0, 0, 0, 1), 0);
            int v12_19 = new java.util.HashSet(1);
            v12_19.add(new androidx.room.util.TableInfo$Index("index_customer_customer_id", 1, java.util.Arrays.asList(new String[] {"customer_id", "customer_id"})), java.util.Arrays.asList(new String[] {"ASC"}))));
            androidx.room.util.TableInfo v4_19 = new androidx.room.util.TableInfo("customer", v1_12, v11_21, v12_19);
            int v1_39 = androidx.room.util.TableInfo.read(p35, "customer");
            if (v4_19.equals(v1_39)) {
                int v1_41 = new java.util.HashMap(7);
                v1_41.put("script_id", new androidx.room.util.TableInfo$Column("script_id", "INTEGER", 1, 0, 0, 1));
                v1_41.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
                v1_41.put("create_time", new androidx.room.util.TableInfo$Column("create_time", "INTEGER", 1, 0, 0, 1));
                v1_41.put("_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1));
                v1_41.put("call_type", new androidx.room.util.TableInfo$Column("call_type", "INTEGER", 1, 0, 0, 1));
                v1_41.put("data_source", new androidx.room.util.TableInfo$Column("data_source", "INTEGER", 1, 0, 0, 1));
                androidx.room.util.TableInfo v4_28 = ax3.w(v1_41, "status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1), 0);
                String v11_24 = new java.util.HashSet(1);
                v11_24.add(new androidx.room.util.TableInfo$Index("index_script_tag_name_call_type", 1, java.util.Arrays.asList(new String[] {"name", "call_type"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                java.util.HashSet v3_19 = new androidx.room.util.TableInfo("script_tag", v1_41, v4_28, v11_24);
                int v1_43 = androidx.room.util.TableInfo.read(p35, "script_tag");
                if (v3_19.equals(v1_43)) {
                    int v1_45 = new java.util.HashMap(15);
                    v1_45.put("script_id", new androidx.room.util.TableInfo$Column("script_id", "INTEGER", 1, 0, 0, 1));
                    v1_45.put("server_id", new androidx.room.util.TableInfo$Column("server_id", "INTEGER", 1, 0, 0, 1));
                    v1_45.put("type", new androidx.room.util.TableInfo$Column("type", "INTEGER", 1, 0, 0, 1));
                    v1_45.put("path", new androidx.room.util.TableInfo$Column("path", "TEXT", 1, 0, 0, 1));
                    v1_45.put("text_content", new androidx.room.util.TableInfo$Column("text_content", "TEXT", 1, 0, 0, 1));
                    v1_45.put("create_time", new androidx.room.util.TableInfo$Column("create_time", "INTEGER", 1, 0, 0, 1));
                    v1_45.put("_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1));
                    v1_45.put("call_type", new androidx.room.util.TableInfo$Column("call_type", "INTEGER", 1, 0, 0, 1));
                    v1_45.put("data_source", new androidx.room.util.TableInfo$Column("data_source", "INTEGER", 1, 0, 0, 1));
                    v1_45.put("duration", new androidx.room.util.TableInfo$Column("duration", "INTEGER", 1, 0, 0, 1));
                    v1_45.put("status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1));
                    v1_45.put("remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 1, 0, 0, 1));
                    v1_45.put("position", new androidx.room.util.TableInfo$Column("position", "INTEGER", 1, 0, 0, 1));
                    v1_45.put("clone_path", new androidx.room.util.TableInfo$Column("clone_path", "TEXT", 1, 0, 0, 1));
                    String v15_22 = new androidx.room.util.TableInfo("script_record", v1_45, ax3.w(v1_45, "clone_duration", new androidx.room.util.TableInfo$Column("clone_duration", "INTEGER", 1, 0, 0, 1), 0), new java.util.HashSet(0));
                    int v1_47 = androidx.room.util.TableInfo.read(p35, "script_record");
                    if (v15_22.equals(v1_47)) {
                        int v1_49 = new java.util.HashMap(9);
                        v1_49.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
                        v1_49.put("create_time", new androidx.room.util.TableInfo$Column("create_time", "INTEGER", 1, 0, 0, 1));
                        v1_49.put("_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1));
                        v1_49.put("call_type", new androidx.room.util.TableInfo$Column("call_type", "INTEGER", 1, 0, 0, 1));
                        v1_49.put("server_id", new androidx.room.util.TableInfo$Column("server_id", "INTEGER", 1, 0, 0, 1));
                        v1_49.put("data_source", new androidx.room.util.TableInfo$Column("data_source", "INTEGER", 1, 0, 0, 1));
                        v1_49.put("status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1));
                        v1_49.put("remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 1, 0, 0, 1));
                        int v2_91 = ax3.w(v1_49, "position", new androidx.room.util.TableInfo$Column("position", "INTEGER", 1, 0, 0, 1), 0);
                        androidx.room.util.TableInfo$Column v14_35 = new java.util.HashSet(2);
                        v14_35.add(new androidx.room.util.TableInfo$Index("index_script_group_name_call_type", 1, java.util.Arrays.asList(new String[] {"name", "call_type"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                        v14_35.add(new androidx.room.util.TableInfo$Index("index_script_group_server_id", 1, java.util.Arrays.asList(new String[] {"server_id"})), java.util.Arrays.asList(new String[] {"ASC", "ASC"}))));
                        java.util.HashSet v3_30 = new androidx.room.util.TableInfo("script_group", v1_49, v2_91, v14_35);
                        int v1_51 = androidx.room.util.TableInfo.read(p35, "script_group");
                        if (v3_30.equals(v1_51)) {
                            int v1_53 = new java.util.HashMap(9);
                            v1_53.put("group_id", new androidx.room.util.TableInfo$Column("group_id", "INTEGER", 1, 0, 0, 1));
                            v1_53.put("create_time", new androidx.room.util.TableInfo$Column("create_time", "INTEGER", 1, 0, 0, 1));
                            v1_53.put("_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1));
                            v1_53.put("call_type", new androidx.room.util.TableInfo$Column("call_type", "INTEGER", 1, 0, 0, 1));
                            v1_53.put("server_id", new androidx.room.util.TableInfo$Column("server_id", "INTEGER", 1, 0, 0, 1));
                            v1_53.put("data_source", new androidx.room.util.TableInfo$Column("data_source", "INTEGER", 1, 0, 0, 1));
                            v1_53.put("status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1));
                            v1_53.put("remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 1, 0, 0, 1));
                            androidx.room.util.TableInfo$Column v14_38 = new androidx.room.util.TableInfo("script_list", v1_53, ax3.w(v1_53, "position", new androidx.room.util.TableInfo$Column("position", "INTEGER", 1, 0, 0, 1), 0), new java.util.HashSet(0));
                            int v1_55 = androidx.room.util.TableInfo.read(p35, "script_list");
                            if (v14_38.equals(v1_55)) {
                                int v1_57 = new java.util.HashMap(34);
                                v1_57.put("call_id", new androidx.room.util.TableInfo$Column("call_id", "TEXT", 1, 0, 0, 1));
                                v1_57.put("task_id", new androidx.room.util.TableInfo$Column("task_id", "TEXT", 1, 0, 0, 1));
                                v1_57.put("phone", new androidx.room.util.TableInfo$Column("phone", "TEXT", 1, 0, 0, 1));
                                v1_57.put("customer_id", new androidx.room.util.TableInfo$Column("customer_id", "TEXT", 1, 0, 0, 1));
                                v1_57.put("customer_name", new androidx.room.util.TableInfo$Column("customer_name", "TEXT", 1, 0, 0, 1));
                                v1_57.put("company", new androidx.room.util.TableInfo$Column("company", "TEXT", 1, 0, 0, 1));
                                v1_57.put("content", new androidx.room.util.TableInfo$Column("content", "TEXT", 1, 0, 0, 1));
                                v1_57.put("create_time", new androidx.room.util.TableInfo$Column("create_time", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1));
                                v1_57.put("intention", new androidx.room.util.TableInfo$Column("intention", "TEXT", 1, 0, 0, 1));
                                v1_57.put("summary", new androidx.room.util.TableInfo$Column("summary", "TEXT", 1, 0, 0, 1));
                                v1_57.put("next_contact_time", new androidx.room.util.TableInfo$Column("next_contact_time", "TEXT", 1, 0, 0, 1));
                                v1_57.put("tip_type", new androidx.room.util.TableInfo$Column("tip_type", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("progress", new androidx.room.util.TableInfo$Column("progress", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("phone_call_id", new androidx.room.util.TableInfo$Column("phone_call_id", "TEXT", 1, 0, 0, 1));
                                v1_57.put("call_type", new androidx.room.util.TableInfo$Column("call_type", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("hang_up_type", new androidx.room.util.TableInfo$Column("hang_up_type", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 1, 0, 0, 1));
                                v1_57.put("path", new androidx.room.util.TableInfo$Column("path", "TEXT", 1, 0, 0, 1));
                                v1_57.put("upload_status", new androidx.room.util.TableInfo$Column("upload_status", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("call_start_time", new androidx.room.util.TableInfo$Column("call_start_time", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("call_seconds", new androidx.room.util.TableInfo$Column("call_seconds", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("action_id", new androidx.room.util.TableInfo$Column("action_id", "TEXT", 1, 0, 0, 1));
                                v1_57.put("usage_input_text", new androidx.room.util.TableInfo$Column("usage_input_text", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("usage_input_audio", new androidx.room.util.TableInfo$Column("usage_input_audio", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("usage_cached_text", new androidx.room.util.TableInfo$Column("usage_cached_text", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("usage_cached_audio", new androidx.room.util.TableInfo$Column("usage_cached_audio", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("usage_output_text", new androidx.room.util.TableInfo$Column("usage_output_text", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("usage_output_audio", new androidx.room.util.TableInfo$Column("usage_output_audio", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("submit_status", new androidx.room.util.TableInfo$Column("submit_status", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("ordinary_telephone", new androidx.room.util.TableInfo$Column("ordinary_telephone", "INTEGER", 1, 0, 0, 1));
                                v1_57.put("normal_tag", new androidx.room.util.TableInfo$Column("normal_tag", "TEXT", 1, 0, 0, 1));
                                v1_57.put("task_sub_id", new androidx.room.util.TableInfo$Column("task_sub_id", "TEXT", 1, 0, 0, 1));
                                String v5_21 = new androidx.room.util.TableInfo("call_record", v1_57, ax3.w(v1_57, "received_status", new androidx.room.util.TableInfo$Column("received_status", "INTEGER", 1, 0, 0, 1), 0), new java.util.HashSet(0));
                                int v1_59 = androidx.room.util.TableInfo.read(p35, "call_record");
                                if (v5_21.equals(v1_59)) {
                                    int v1_61 = new java.util.HashMap(11);
                                    v1_61.put("customer_id", new androidx.room.util.TableInfo$Column("customer_id", "TEXT", 1, 0, 0, 1));
                                    v1_61.put("customer_name", new androidx.room.util.TableInfo$Column("customer_name", "TEXT", 1, 0, 0, 1));
                                    v1_61.put("company", new androidx.room.util.TableInfo$Column("company", "TEXT", 1, 0, 0, 1));
                                    v1_61.put("position", new androidx.room.util.TableInfo$Column("position", "TEXT", 1, 0, 0, 1));
                                    v1_61.put("cell_phone", new androidx.room.util.TableInfo$Column("cell_phone", "TEXT", 1, 0, 0, 1));
                                    v1_61.put("remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 1, 0, 0, 1));
                                    v1_61.put("_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1));
                                    v1_61.put("initiate_remark", new androidx.room.util.TableInfo$Column("initiate_remark", "TEXT", 1, 0, 0, 1));
                                    v1_61.put("receive_remark", new androidx.room.util.TableInfo$Column("receive_remark", "TEXT", 1, 0, 0, 1));
                                    v1_61.put("additional_notes", new androidx.room.util.TableInfo$Column("additional_notes", "TEXT", 1, 0, 0, 1));
                                    String v5_1 = new androidx.room.util.TableInfo("call_task_customer", v1_61, ax3.w(v1_61, "task_id", new androidx.room.util.TableInfo$Column("task_id", "TEXT", 1, 0, 0, 1), 0), new java.util.HashSet(0));
                                    int v1_2 = androidx.room.util.TableInfo.read(p35, "call_task_customer");
                                    if (v5_1.equals(v1_2)) {
                                        int v1_4 = new java.util.HashMap(6);
                                        v1_4.put("name", new androidx.room.util.TableInfo$Column("name", "TEXT", 1, 0, 0, 1));
                                        v1_4.put("content", new androidx.room.util.TableInfo$Column("content", "TEXT", 1, 0, 0, 1));
                                        v1_4.put("create_time", new androidx.room.util.TableInfo$Column("create_time", "INTEGER", 1, 0, 0, 1));
                                        v1_4.put("_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1));
                                        v1_4.put("remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 1, 0, 0, 1));
                                        String v5_3 = new androidx.room.util.TableInfo("prompt", v1_4, ax3.w(v1_4, "data_source", new androidx.room.util.TableInfo$Column("data_source", "INTEGER", 1, 0, 0, 1), 0), new java.util.HashSet(0));
                                        int v1_8 = androidx.room.util.TableInfo.read(p35, "prompt");
                                        if (v5_3.equals(v1_8)) {
                                            int v1_10 = new java.util.HashMap(14);
                                            v1_10.put("task_id", new androidx.room.util.TableInfo$Column("task_id", "TEXT", 1, 0, 0, 1));
                                            v1_10.put("task_sub_id", new androidx.room.util.TableInfo$Column("task_sub_id", "TEXT", 1, 0, 0, 1));
                                            v1_10.put("phone", new androidx.room.util.TableInfo$Column("phone", "TEXT", 1, 0, 0, 1));
                                            v1_10.put("customer_name", new androidx.room.util.TableInfo$Column("customer_name", "TEXT", 1, 0, 0, 1));
                                            v1_10.put("wechat_number", new androidx.room.util.TableInfo$Column("wechat_number", "TEXT", 1, 0, 0, 1));
                                            v1_10.put("action_type", new androidx.room.util.TableInfo$Column("action_type", "TEXT", 1, 0, 0, 1));
                                            v1_10.put("group_id", new androidx.room.util.TableInfo$Column("group_id", "TEXT", 1, 0, 0, 1));
                                            v1_10.put("script_id_list_json", new androidx.room.util.TableInfo$Column("script_id_list_json", "TEXT", 1, 0, 0, 1));
                                            v1_10.put("call_action_id", new androidx.room.util.TableInfo$Column("call_action_id", "TEXT", 1, 0, 0, 1));
                                            v1_10.put("create_time", new androidx.room.util.TableInfo$Column("create_time", "INTEGER", 1, 0, 0, 1));
                                            v1_10.put("status", new androidx.room.util.TableInfo$Column("status", "INTEGER", 1, 0, 0, 1));
                                            v1_10.put("execute_type", new androidx.room.util.TableInfo$Column("execute_type", "INTEGER", 1, 0, 0, 1));
                                            v1_10.put("remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 1, 0, 0, 1));
                                            String v5_5 = new androidx.room.util.TableInfo("wx_queue_item", v1_10, ax3.w(v1_10, "_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1), 0), new java.util.HashSet(0));
                                            int v1_14 = androidx.room.util.TableInfo.read(p35, "wx_queue_item");
                                            if (v5_5.equals(v1_14)) {
                                                int v1_16 = new java.util.HashMap(7);
                                                v1_16.put("setting_config", new androidx.room.util.TableInfo$Column("setting_config", "TEXT", 1, 0, 0, 1));
                                                v1_16.put("call_type", new androidx.room.util.TableInfo$Column("call_type", "INTEGER", 1, 0, 0, 1));
                                                v1_16.put("setting_config_new", new androidx.room.util.TableInfo$Column("setting_config_new", "TEXT", 1, 0, 0, 1));
                                                v1_16.put("create_time", new androidx.room.util.TableInfo$Column("create_time", "INTEGER", 1, 0, 0, 1));
                                                v1_16.put("_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1));
                                                v1_16.put("remark", new androidx.room.util.TableInfo$Column("remark", "TEXT", 1, 0, 0, 1));
                                                String v5_7 = new androidx.room.util.TableInfo("call_config", v1_16, ax3.w(v1_16, "end_time", new androidx.room.util.TableInfo$Column("end_time", "INTEGER", 1, 0, 0, 1), 0), new java.util.HashSet(0));
                                                int v1_18 = androidx.room.util.TableInfo.read(p35, "call_config");
                                                if (v5_7.equals(v1_18)) {
                                                    int v1_20 = new java.util.HashMap(4);
                                                    v1_20.put("phone", new androidx.room.util.TableInfo$Column("phone", "TEXT", 1, 0, 0, 1));
                                                    v1_20.put("start_time", new androidx.room.util.TableInfo$Column("start_time", "INTEGER", 1, 0, 0, 1));
                                                    v1_20.put("end_time", new androidx.room.util.TableInfo$Column("end_time", "INTEGER", 1, 0, 0, 1));
                                                    androidx.room.util.TableInfo v4_14 = new androidx.room.util.TableInfo("no_ai_call", v1_20, ax3.w(v1_20, "_id", new androidx.room.util.TableInfo$Column("_id", "INTEGER", 1, 1, 0, 1), 0), new java.util.HashSet(0));
                                                    androidx.room.RoomOpenHelper$ValidationResult v0_1 = androidx.room.util.TableInfo.read(p35, "no_ai_call");
                                                    if (v4_14.equals(v0_1)) {
                                                        return new androidx.room.RoomOpenHelper$ValidationResult(1, 0);
                                                    } else {
                                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("no_ai_call(com.yunke.module_db.bean.NoAICallDbBean).\n Expected:\n", v4_14, "\n Found:\n", v0_1));
                                                    }
                                                } else {
                                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("call_config(com.yunke.module_db.bean.CallConfigDbBean).\n Expected:\n", v5_7, "\n Found:\n", v1_18));
                                                }
                                            } else {
                                                return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("wx_queue_item(com.yunke.module_db.bean.WxQueueItemDbBean).\n Expected:\n", v5_5, "\n Found:\n", v1_14));
                                            }
                                        } else {
                                            return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("prompt(com.yunke.module_db.bean.PromptDbBean).\n Expected:\n", v5_3, "\n Found:\n", v1_8));
                                        }
                                    } else {
                                        return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("call_task_customer(com.yunke.module_db.bean.CallTaskCustomerDbBean).\n Expected:\n", v5_1, "\n Found:\n", v1_2));
                                    }
                                } else {
                                    return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("call_record(com.yunke.module_db.bean.CallRecordDbBean).\n Expected:\n", v5_21, "\n Found:\n", v1_59));
                                }
                            } else {
                                return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("script_list(com.yunke.module_db.bean.ScriptListDbBean).\n Expected:\n", v14_38, "\n Found:\n", v1_55));
                            }
                        } else {
                            return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("script_group(com.yunke.module_db.bean.ScriptGroupDbBean).\n Expected:\n", v3_30, "\n Found:\n", v1_51));
                        }
                    } else {
                        return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("script_record(com.yunke.module_db.bean.ScriptRecordDbBean).\n Expected:\n", v15_22, "\n Found:\n", v1_47));
                    }
                } else {
                    return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("script_tag(com.yunke.module_db.bean.ScriptTagDbBean).\n Expected:\n", v3_19, "\n Found:\n", v1_43));
                }
            } else {
                return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("customer(com.yunke.module_db.bean.CustomerDbBean).\n Expected:\n", v4_19, "\n Found:\n", v1_39));
            }
        } else {
            return new androidx.room.RoomOpenHelper$ValidationResult(0, ax3.o("script(com.yunke.module_db.bean.ScriptDbBean).\n Expected:\n", v14_1, "\n Found:\n", v1_6));
        }
    }
}
