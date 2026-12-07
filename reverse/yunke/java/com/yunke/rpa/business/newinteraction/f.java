package com.yunke.rpa.business.newinteraction;
public final class f implements kotlinx.coroutines.flow.c {
    public final synthetic kotlinx.coroutines.flow.c a;
    public final synthetic com.yunke.rpa.business.newinteraction.g b;

    public f(kotlinx.coroutines.flow.c p1, com.yunke.rpa.business.newinteraction.g p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final Object collect(kotlinx.coroutines.flow.d p3, kotlin.coroutines.c p4)
    {
        kotlin.l v2_2 = this.a.collect(new com.yunke.rpa.business.newinteraction.e(p3, this.b), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }
}
