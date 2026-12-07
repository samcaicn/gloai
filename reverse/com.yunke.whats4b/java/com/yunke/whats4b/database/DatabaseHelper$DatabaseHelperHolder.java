package com.yunke.whats4b.database;
final class DatabaseHelper$DatabaseHelperHolder {
    private static com.yunke.whats4b.database.DatabaseHelper mInstance;
    private static Object mInstanceLock;

    static DatabaseHelper$DatabaseHelperHolder()
    {
        com.yunke.whats4b.database.DatabaseHelper$DatabaseHelperHolder.mInstanceLock = new Object();
        return;
    }

    private DatabaseHelper$DatabaseHelperHolder()
    {
        return;
    }

    static synthetic Object access$000()
    {
        return com.yunke.whats4b.database.DatabaseHelper$DatabaseHelperHolder.mInstanceLock;
    }

    static synthetic com.yunke.whats4b.database.DatabaseHelper access$100()
    {
        return com.yunke.whats4b.database.DatabaseHelper$DatabaseHelperHolder.mInstance;
    }

    static synthetic com.yunke.whats4b.database.DatabaseHelper access$102(com.yunke.whats4b.database.DatabaseHelper p0)
    {
        com.yunke.whats4b.database.DatabaseHelper$DatabaseHelperHolder.mInstance = p0;
        return p0;
    }
}
