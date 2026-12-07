package com.yunke.whats4b.database;
final class WhatsAppDatabaseHelper$WhatsAppDatabaseHelperHolder {
    private static com.yunke.whats4b.database.WhatsAppDatabaseHelper mInstance;
    private static Object mInstanceLock;

    static WhatsAppDatabaseHelper$WhatsAppDatabaseHelperHolder()
    {
        com.yunke.whats4b.database.WhatsAppDatabaseHelper$WhatsAppDatabaseHelperHolder.mInstanceLock = new Object();
        return;
    }

    private WhatsAppDatabaseHelper$WhatsAppDatabaseHelperHolder()
    {
        return;
    }

    static synthetic Object access$000()
    {
        return com.yunke.whats4b.database.WhatsAppDatabaseHelper$WhatsAppDatabaseHelperHolder.mInstanceLock;
    }

    static synthetic com.yunke.whats4b.database.WhatsAppDatabaseHelper access$100()
    {
        return com.yunke.whats4b.database.WhatsAppDatabaseHelper$WhatsAppDatabaseHelperHolder.mInstance;
    }

    static synthetic com.yunke.whats4b.database.WhatsAppDatabaseHelper access$102(com.yunke.whats4b.database.WhatsAppDatabaseHelper p0)
    {
        com.yunke.whats4b.database.WhatsAppDatabaseHelper$WhatsAppDatabaseHelperHolder.mInstance = p0;
        return p0;
    }
}
