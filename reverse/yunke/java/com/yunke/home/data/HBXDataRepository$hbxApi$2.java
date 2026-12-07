package com.yunke.home.data;
final class HBXDataRepository$hbxApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.data.HBXDataRepository$hbxApi$2 INSTANCE;

    static HBXDataRepository$hbxApi$2()
    {
        com.yunke.home.data.HBXDataRepository$hbxApi$2.INSTANCE = new com.yunke.home.data.HBXDataRepository$hbxApi$2();
        return;
    }

    public HBXDataRepository$hbxApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.data.d invoke()
    {
        return ((com.yunke.home.data.d) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.home.data.d));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
