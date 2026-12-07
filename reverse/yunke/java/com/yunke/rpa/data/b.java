package com.yunke.rpa.data;
public final class b {
    public final kotlin.c a;

    public b()
    {
        this.a = kotlin.d.a(com.yunke.rpa.data.HBXDataRepository$hbxApi$2.INSTANCE);
        return;
    }

    public final Object a(int p8, String p9, int p10, kotlin.coroutines.jvm.internal.SuspendLambda p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.HBXDataRepository$pushOtherInteract$2(this, p9, p10, p8, 0), p11);
    }

    public final Object b(int p8, String p9, String p10, kotlin.coroutines.c p11)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.HBXDataRepository$pushDanmuInteract$2(this, p9, p10, p8, 0), p11);
    }

    public final Object c(int p4, String p5, kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.HBXDataRepository$pushPlayContent$2(this, p5, p4, 0), p6);
    }

    public final Object d(int p4, kotlin.coroutines.c p5)
    {
        if (com.yunke.api.home.e.a.k()) {
            kotlin.l v3_1 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.HBXDataRepository$stopLiveStream$2(p4, this, 0), p5);
            if (v3_1 != kotlin.coroutines.intrinsics.a.e()) {
                return kotlin.l.a;
            } else {
                return v3_1;
            }
        } else {
            return kotlin.l.a;
        }
    }
}
