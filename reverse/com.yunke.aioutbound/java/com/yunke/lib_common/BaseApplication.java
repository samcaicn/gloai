package com.yunke.lib_common;
public final class BaseApplication {
    public static final com.yunke.lib_common.BaseApplication INSTANCE;
    private static android.content.Context mContext;

    static BaseApplication()
    {
        com.yunke.lib_common.BaseApplication.INSTANCE = new com.yunke.lib_common.BaseApplication();
        return;
    }

    private BaseApplication()
    {
        return;
    }

    public static final android.content.Context getContext()
    {
        int v0_0 = com.yunke.lib_common.BaseApplication.mContext;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mContext");
            v0_0 = 0;
        }
        return v0_0;
    }

    private static synthetic void getMContext$annotations()
    {
        return;
    }

    public final void init(android.content.Context p1)
    {
        p1.getClass();
        com.yunke.lib_common.BaseApplication.mContext = p1;
        return;
    }
}
