package com.yunke.rpa.windows;
public final class y implements kotlinx.coroutines.flow.d {
    public static final com.yunke.rpa.windows.y a;

    static y()
    {
        com.yunke.rpa.windows.y.a = new com.yunke.rpa.windows.y();
        return;
    }

    public y()
    {
        return;
    }

    public final Object emit(Object p3, kotlin.coroutines.c p4)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.c(), new com.yunke.rpa.windows.LiveFloatWindow$startLiveStateObserve$1$1$1(((Boolean) p3).booleanValue(), 0), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }
}
