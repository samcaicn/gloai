package com.yunke.rpa.data;
final class HBXDataRepository$hbxApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.rpa.data.HBXDataRepository$hbxApi$2 INSTANCE;

    static HBXDataRepository$hbxApi$2()
    {
        com.yunke.rpa.data.HBXDataRepository$hbxApi$2.INSTANCE = new com.yunke.rpa.data.HBXDataRepository$hbxApi$2();
        return;
    }

    public HBXDataRepository$hbxApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.rpa.data.a invoke()
    {
        return ((com.yunke.rpa.data.a) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.rpa.data.a));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
