package com.yunke.module_db.bean;
public final class PendingKind {
    public static final int GIVE_UP = 1;
    public static final com.yunke.module_db.bean.PendingKind INSTANCE = None;
    public static final int POST_CALL = 2;
    public static final int UNKNOWN;

    static PendingKind()
    {
        com.yunke.module_db.bean.PendingKind.INSTANCE = new com.yunke.module_db.bean.PendingKind();
        return;
    }

    private PendingKind()
    {
        return;
    }
}
