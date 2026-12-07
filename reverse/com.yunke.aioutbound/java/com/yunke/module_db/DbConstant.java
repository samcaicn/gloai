package com.yunke.module_db;
public final class DbConstant {
    public static final com.yunke.module_db.DbConstant INSTANCE = None;
    public static final int PAGE_SIZE = 50;
    public static final String ROOM_NAME = "aiOutbound.db";
    public static final int SCRIPT_START_SIZE = 6;

    static DbConstant()
    {
        com.yunke.module_db.DbConstant.INSTANCE = new com.yunke.module_db.DbConstant();
        return;
    }

    private DbConstant()
    {
        return;
    }
}
