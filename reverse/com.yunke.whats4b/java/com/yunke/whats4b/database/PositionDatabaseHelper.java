package com.yunke.whats4b.database;
public class PositionDatabaseHelper extends android.database.sqlite.SQLiteOpenHelper {
    private static final String DATABASE_NAME = "positionDB.db";
    private static final int DATABASE_VERSION = 1;

    private PositionDatabaseHelper(android.content.Context p4)
    {
        super(p4, "positionDB.db", 0, 1);
        return;
    }

    private PositionDatabaseHelper(android.content.Context p1, String p2, android.database.sqlite.SQLiteDatabase$CursorFactory p3, int p4)
    {
        super(p1, p2, p3, p4);
        return;
    }

    private PositionDatabaseHelper(android.content.Context p1, String p2, android.database.sqlite.SQLiteDatabase$CursorFactory p3, int p4, android.database.DatabaseErrorHandler p5)
    {
        super(p1, p2, p3, p4, p5);
        return;
    }

    public static com.yunke.whats4b.database.PositionDatabaseHelper getInstance(android.content.Context p2)
    {
        com.yunke.whats4b.database.PositionDatabaseHelper$PositionDatabaseHelperHolder.access$000();
        try {
            if (com.yunke.whats4b.database.PositionDatabaseHelper$PositionDatabaseHelperHolder.access$100() == null) {
                if (p2 != 0) {
                    com.yunke.whats4b.database.PositionDatabaseHelper$PositionDatabaseHelperHolder.access$102(new com.yunke.whats4b.database.PositionDatabaseHelper(p2));
                } else {
                    com.yunke.util.YunkeLog.v("Location", "PositionDatabaseHelper.getInstance: invalid context.");
                    return 0;
                }
            }
        } catch (int v2_4) {
            throw v2_4;
        }
        return com.yunke.whats4b.database.PositionDatabaseHelper$PositionDatabaseHelperHolder.access$100();
    }

    public void onCreate(android.database.sqlite.SQLiteDatabase p3)
    {
        com.yunke.util.YunkeLog.v("Location", "Y.onCreate: ");
        com.yunke.whats4b.database.TablesFactory.createPositionTables(p3);
        return;
    }

    public void onUpgrade(android.database.sqlite.SQLiteDatabase p2, int p3, int p4)
    {
        com.yunke.util.YunkeLog.v("Location", new StringBuilder().append("PositionDatabaseHelper.onUpgrade: oldVersion=").append(p3).append(" newVersion=").append(p4).toString());
        return;
    }
}
