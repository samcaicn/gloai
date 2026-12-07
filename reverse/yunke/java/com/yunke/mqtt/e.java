package com.yunke.mqtt;
public final class e implements kotlinx.coroutines.flow.c {
    public final synthetic kotlinx.coroutines.flow.c a;

    public e(kotlinx.coroutines.flow.c p1)
    {
        this.a = p1;
        return;
    }

    public final Object collect(kotlinx.coroutines.flow.d p2, kotlin.coroutines.c p3)
    {
        kotlin.l v1_2 = this.a.collect(new com.yunke.mqtt.d(p2), p3);
        if (v1_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v1_2;
        }
    }
}
