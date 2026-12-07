package com.yunke.home.data;
public abstract class e {

    public static final Object a(com.yunke.home.data.d p3, int p4, kotlin.coroutines.c p5)
    {
        return p3.e(new com.yunke.home.model.request.HBStreamInfoRequest(0, d4.a.c(p4), 1, 0), p5);
    }

    public static final Object b(com.yunke.home.data.d p11, int p12, int p13, int p14, kotlin.coroutines.c p15)
    {
        return p11.f(new com.yunke.home.model.request.HBRoomManageRequest(p12, d4.a.c(5), p13, 0, p14, 0, 0, 1, 104, 0), p15);
    }

    public static synthetic Object c(com.yunke.home.data.d p0, int p1, int p2, int p3, kotlin.coroutines.c p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 1;
        }
        if ((p5 & 4) != 0) {
            p3 = 99;
        }
        return com.yunke.home.data.e.b(p0, p1, p2, p3, p4);
    }

    public static final Object d(com.yunke.home.data.d p11, int p12, int p13, kotlin.coroutines.c p14)
    {
        return p11.f(new com.yunke.home.model.request.HBRoomManageRequest(p12, 0, p13, 0, 99, 0, 0, 0, 106, 0), p14);
    }

    public static final Object e(com.yunke.home.data.d p11, int p12, kotlin.coroutines.c p13)
    {
        return p11.f(new com.yunke.home.model.request.HBRoomManageRequest(p12, 0, 0, 0, 99, 0, 0, -1, 106, 0), p13);
    }
}
