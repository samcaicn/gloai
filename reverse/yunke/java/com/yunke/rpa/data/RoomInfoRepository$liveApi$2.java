package com.yunke.rpa.data;
final class RoomInfoRepository$liveApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.rpa.data.RoomInfoRepository$liveApi$2 INSTANCE;

    static RoomInfoRepository$liveApi$2()
    {
        com.yunke.rpa.data.RoomInfoRepository$liveApi$2.INSTANCE = new com.yunke.rpa.data.RoomInfoRepository$liveApi$2();
        return;
    }

    public RoomInfoRepository$liveApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.rpa.data.c invoke()
    {
        return ((com.yunke.rpa.data.c) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.rpa.data.c));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
