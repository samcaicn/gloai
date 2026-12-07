package com.yunke.home.data;
final class DouyinWssRepository$api$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.data.DouyinWssRepository$api$2 INSTANCE;

    static DouyinWssRepository$api$2()
    {
        com.yunke.home.data.DouyinWssRepository$api$2.INSTANCE = new com.yunke.home.data.DouyinWssRepository$api$2();
        return;
    }

    public DouyinWssRepository$api$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.data.c invoke()
    {
        return ((com.yunke.home.data.c) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.home.data.c));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
