package com.yunke.live.business;
public final class c {
    public static final com.yunke.live.business.c a;
    public static final kotlinx.coroutines.flow.q b;

    static c()
    {
        com.yunke.live.business.c.a = new com.yunke.live.business.c();
        com.yunke.live.business.c.b = kotlinx.coroutines.flow.z.a(0);
        return;
    }

    private c()
    {
        return;
    }

    public final void a(String p11, long p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "url");
        String v2 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2);
        com.yunke.api.live.model.AudioInfo v1_0 = new com.yunke.api.live.model.AudioInfo(v2, 0, "", p11, p12, 2, 0);
        v1_0.setTag("interaction");
        com.yunke.live.business.c.b.setValue(v1_0);
        return;
    }

    public final kotlinx.coroutines.flow.y b()
    {
        return com.yunke.live.business.c.b;
    }
}
