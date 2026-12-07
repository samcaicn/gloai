package com.yunke.module_db;
public abstract class YunkePushMsgDatabase extends androidx.room.RoomDatabase {
    public static final com.yunke.module_db.YunkePushMsgDatabase$Companion Companion = None;
    private static final String DATA_BASE_NAME = "aiOutbound_yunke_push_msg.db";
    private static volatile com.yunke.module_db.YunkePushMsgDatabase INSTANCE;

    static YunkePushMsgDatabase()
    {
        com.yunke.module_db.YunkePushMsgDatabase.Companion = new com.yunke.module_db.YunkePushMsgDatabase$Companion(0);
        return;
    }

    public YunkePushMsgDatabase()
    {
        return;
    }

    public static final synthetic com.yunke.module_db.YunkePushMsgDatabase access$getINSTANCE$cp()
    {
        return com.yunke.module_db.YunkePushMsgDatabase.INSTANCE;
    }

    public static final synthetic void access$setINSTANCE$cp(com.yunke.module_db.YunkePushMsgDatabase p0)
    {
        com.yunke.module_db.YunkePushMsgDatabase.INSTANCE = p0;
        return;
    }

    public abstract com.yunke.module_db.dao.YunkePushExecutedMsgDao executedMsgDao();
}
