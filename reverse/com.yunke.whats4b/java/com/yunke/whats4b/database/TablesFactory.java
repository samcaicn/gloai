package com.yunke.whats4b.database;
public class TablesFactory {
    public static final String TABLE_POSITION = "Position";
    public static final String TABLE_POSITION_TMP = "Position_TMP";
    public static final String TABLE_POSITION_TMP_CACHE = "Position_TMP_CACHE";

    public TablesFactory()
    {
        return;
    }

    public static void createPositionTables(android.database.sqlite.SQLiteDatabase p10)
    {
        String v0_1 = new StringBuffer();
        v0_1.append("CREATE TABLE IF NOT EXISTS [Position] (");
        v0_1.append("[_id] INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, ");
        v0_1.append("[latitude] DOUBLE,");
        v0_1.append("[longitude] DOUBLE,");
        v0_1.append("[createTime] TEXT NOT NULL,");
        v0_1.append("[addr] TEXT,");
        v0_1.append("[locationdescribe] TEXT,");
        v0_1.append("[poi] TEXT,");
        v0_1.append("UNIQUE (createTime) ON CONFLICT REPLACE)");
        com.yunke.util.YunkeLog.v("Location", new StringBuilder().append("TablesFactory.createPositionTables: create Position sql=").append(v0_1.toString()).toString());
        p10.execSQL(v0_1.toString());
        String v0_4 = new StringBuffer();
        v0_4.append("CREATE TABLE IF NOT EXISTS [Position_TMP_CACHE] (");
        v0_4.append("[_id] INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT, ");
        v0_4.append("[latitude] DOUBLE,");
        v0_4.append("[longitude] DOUBLE,");
        v0_4.append("[coordinate_type] INTEGER,");
        v0_4.append("[createTime] LONG,");
        v0_4.append("[addr] TEXT,");
        v0_4.append("[locationdescribe] TEXT,");
        v0_4.append("[poi] TEXT,");
        v0_4.append("UNIQUE (createTime) ON CONFLICT REPLACE)");
        com.yunke.util.YunkeLog.v("Location", new StringBuilder().append("TablesFactory.createPositionTables: create Position_TMP_CACHE sql=").append(v0_4.toString()).toString());
        p10.execSQL(v0_4.toString());
        return;
    }
}
