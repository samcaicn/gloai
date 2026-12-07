package com.yunke.base.data;
final class AppRepository$appApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.base.data.AppRepository$appApi$2 INSTANCE;

    static AppRepository$appApi$2()
    {
        com.yunke.base.data.AppRepository$appApi$2.INSTANCE = new com.yunke.base.data.AppRepository$appApi$2();
        return;
    }

    public AppRepository$appApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.base.data.a invoke()
    {
        return ((com.yunke.base.data.a) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.base.data.a));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
