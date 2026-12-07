package com.yunke.whats4b.database;
 class DBManager$DBManagerHolder {
    private static com.yunke.whats4b.database.DBManager mDBManager;
    private static Object mDBManagerLock;

    static DBManager$DBManagerHolder()
    {
        com.yunke.whats4b.database.DBManager$DBManagerHolder.mDBManagerLock = new Object();
        return;
    }

    private DBManager$DBManagerHolder()
    {
        return;
    }

    static synthetic Object access$000()
    {
        return com.yunke.whats4b.database.DBManager$DBManagerHolder.mDBManagerLock;
    }

    static synthetic com.yunke.whats4b.database.DBManager access$100()
    {
        return com.yunke.whats4b.database.DBManager$DBManagerHolder.mDBManager;
    }

    static synthetic com.yunke.whats4b.database.DBManager access$102(com.yunke.whats4b.database.DBManager p0)
    {
        com.yunke.whats4b.database.DBManager$DBManagerHolder.mDBManager = p0;
        return p0;
    }
}
