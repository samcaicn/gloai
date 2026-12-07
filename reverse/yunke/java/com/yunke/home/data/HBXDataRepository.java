package com.yunke.home.data;
public final class HBXDataRepository {
    public final kotlin.c a;

    public HBXDataRepository()
    {
        this.a = kotlin.d.a(com.yunke.home.data.HBXDataRepository$hbxApi$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.data.d a(com.yunke.home.data.HBXDataRepository p0)
    {
        return p0.b();
    }

    public static synthetic Object i(com.yunke.home.data.HBXDataRepository p0, int p1, int p2, kotlin.coroutines.c p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        return p0.h(p1, p2, p3);
    }

    public static synthetic Object k(com.yunke.home.data.HBXDataRepository p0, int p1, int p2, kotlin.coroutines.c p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        return p0.j(p1, p2, p3);
    }

    public final com.yunke.home.data.d b()
    {
        return ((com.yunke.home.data.d) this.a.getValue());
    }

    public final Object c(kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HBXDataRepository$getRoomInfo$2(this, 0), p4);
    }

    public final Object d(long p4, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HBXDataRepository$getScriptDetail$2(this, p4, 0), p6);
    }

    public final Object e(java.util.List p8, int p9, int p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HBXDataRepository$getScriptList$2(this, p8, p9, p10, 0), p11);
    }

    public final Object f(int p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HBXDataRepository$getStreamInfoByRoom$2(this, p4, 0), p5);
    }

    public final Object g(int p4, int p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HBXDataRepository$listOpenGoods$2(this, p4, p5, 0), p6);
    }

    public final Object h(int p4, int p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.HBXDataRepository$startCloudBroadcast$2(this, p4, p5, 0), p6);
    }

    public final Object j(int p1, int p2, kotlin.coroutines.c p3)
    {
        return com.yunke.home.data.e.d(this.b(), p1, p2, p3);
    }

    public final Object l(int p1, kotlin.coroutines.c p2)
    {
        return com.yunke.home.data.e.e(this.b(), p1, p2);
    }
}
