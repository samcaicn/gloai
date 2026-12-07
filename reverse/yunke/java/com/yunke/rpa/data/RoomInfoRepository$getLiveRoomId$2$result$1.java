package com.yunke.rpa.data;
final class RoomInfoRepository$getLiveRoomId$2$result$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.rpa.data.RoomInfoRepository$getLiveRoomId$2$result$1 INSTANCE;

    static RoomInfoRepository$getLiveRoomId$2$result$1()
    {
        com.yunke.rpa.data.RoomInfoRepository$getLiveRoomId$2$result$1.INSTANCE = new com.yunke.rpa.data.RoomInfoRepository$getLiveRoomId$2$result$1();
        return;
    }

    public RoomInfoRepository$getLiveRoomId$2$result$1()
    {
        super(1);
        return;
    }

    public final Boolean invoke(Throwable p1)
    {
        boolean v0_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "throwable");
        if ((!com.android.sdk.net.NetContext.Companion.get().isConnected()) || ((!(p1 instanceof java.io.IOException)) && ((!(p1 instanceof com.android.sdk.net.core.exception.ApiErrorException)) && ((!(p1 instanceof com.android.sdk.net.core.exception.ServerErrorException)) && (!(p1 instanceof com.android.sdk.net.core.exception.NetworkErrorException)))))) {
            v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        return Boolean.valueOf(v0_4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((Throwable) p1));
    }
}
