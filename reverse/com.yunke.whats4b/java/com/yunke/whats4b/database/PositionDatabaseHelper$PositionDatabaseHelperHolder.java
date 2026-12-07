package com.yunke.whats4b.database;
 class PositionDatabaseHelper$PositionDatabaseHelperHolder {
    private static com.yunke.whats4b.database.PositionDatabaseHelper mInstance;
    private static Object mInstanceLock;

    static PositionDatabaseHelper$PositionDatabaseHelperHolder()
    {
        com.yunke.whats4b.database.PositionDatabaseHelper$PositionDatabaseHelperHolder.mInstanceLock = new Object();
        return;
    }

    private PositionDatabaseHelper$PositionDatabaseHelperHolder()
    {
        return;
    }

    static synthetic Object access$000()
    {
        return com.yunke.whats4b.database.PositionDatabaseHelper$PositionDatabaseHelperHolder.mInstanceLock;
    }

    static synthetic com.yunke.whats4b.database.PositionDatabaseHelper access$100()
    {
        return com.yunke.whats4b.database.PositionDatabaseHelper$PositionDatabaseHelperHolder.mInstance;
    }

    static synthetic com.yunke.whats4b.database.PositionDatabaseHelper access$102(com.yunke.whats4b.database.PositionDatabaseHelper p0)
    {
        com.yunke.whats4b.database.PositionDatabaseHelper$PositionDatabaseHelperHolder.mInstance = p0;
        return p0;
    }
}
