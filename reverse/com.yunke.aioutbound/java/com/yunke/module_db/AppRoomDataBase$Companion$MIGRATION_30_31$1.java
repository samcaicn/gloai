package com.yunke.module_db;
public final class AppRoomDataBase$Companion$MIGRATION_30_31$1 extends androidx.room.migration.Migration {

    public AppRoomDataBase$Companion$MIGRATION_30_31$1()
    {
        super(30, 31);
        return;
    }

    public void migrate(androidx.sqlite.db.SupportSQLiteDatabase p6)
    {
        p6.getClass();
        String v5_0 = com.yunke.module_db.AppRoomDataBase.Companion;
        String v1 = "call_type";
        String v2_1 = com.yunke.module_db.AppRoomDataBase$Companion.access$hasColumn(v5_0, p6, "call_config", "call_type");
        boolean v3_1 = com.yunke.module_db.AppRoomDataBase$Companion.access$hasColumn(v5_0, p6, "call_config", "type");
        if ((v2_1 == null) || (v3_1)) {
            String v4 = "setting_config_new";
            String v5_1 = com.yunke.module_db.AppRoomDataBase$Companion.access$hasColumn(v5_0, p6, "call_config", "setting_config_new");
            p6.execSQL("DROP TABLE IF EXISTS call_config_tmp");
            p6.execSQL("\n                    CREATE TABLE call_config_tmp (\n                        _id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n                        setting_config TEXT NOT NULL DEFAULT \'\',\n                        call_type INTEGER NOT NULL DEFAULT 0,\n                        setting_config_new TEXT NOT NULL DEFAULT \'\',\n                        create_time INTEGER NOT NULL,\n                        remark TEXT NOT NULL DEFAULT \'\',\n                        end_time INTEGER NOT NULL DEFAULT 0\n                    )\n                ");
            if (!v3_1) {
                if (v2_1 == null) {
                    v1 = "0";
                }
            } else {
                v1 = "IFNULL(type, 0)";
            }
            if (v5_1 == null) {
                v4 = "\'\'";
            }
            p6.execSQL(s12.k("\n                    INSERT INTO call_config_tmp (\n                        _id,\n                        setting_config,\n                        call_type,\n                        setting_config_new,\n                        create_time,\n                        remark,\n                        end_time\n                    )\n                    SELECT\n                        _id,\n                        setting_config,\n                        ", v1, ",\n                        ", v4, ",\n                        create_time,\n                        remark,\n                        end_time\n                    FROM call_config\n                "));
            p6.execSQL("DROP TABLE call_config");
            p6.execSQL("ALTER TABLE call_config_tmp RENAME TO call_config");
            return;
        } else {
            return;
        }
    }
}
