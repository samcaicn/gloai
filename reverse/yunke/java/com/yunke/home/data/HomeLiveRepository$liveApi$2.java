package com.yunke.home.data;
final class HomeLiveRepository$liveApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.data.HomeLiveRepository$liveApi$2 INSTANCE;

    static HomeLiveRepository$liveApi$2()
    {
        com.yunke.home.data.HomeLiveRepository$liveApi$2.INSTANCE = new com.yunke.home.data.HomeLiveRepository$liveApi$2();
        return;
    }

    public HomeLiveRepository$liveApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.data.i invoke()
    {
        return ((com.yunke.home.data.i) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.home.data.i));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
