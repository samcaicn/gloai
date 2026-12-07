package com.yunke.api.home;
final class UserConfigSyncManager$api$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.api.home.UserConfigSyncManager$api$2 INSTANCE;

    static UserConfigSyncManager$api$2()
    {
        com.yunke.api.home.UserConfigSyncManager$api$2.INSTANCE = new com.yunke.api.home.UserConfigSyncManager$api$2();
        return;
    }

    public UserConfigSyncManager$api$2()
    {
        super(0);
        return;
    }

    public final com.yunke.base.data.c invoke()
    {
        return ((com.yunke.base.data.c) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.base.data.c));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
