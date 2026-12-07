package com.yunke.home.data;
final class ALRepository$alApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.data.ALRepository$alApi$2 INSTANCE;

    static ALRepository$alApi$2()
    {
        com.yunke.home.data.ALRepository$alApi$2.INSTANCE = new com.yunke.home.data.ALRepository$alApi$2();
        return;
    }

    public ALRepository$alApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.data.a invoke()
    {
        return ((com.yunke.home.data.a) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.home.data.a));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
