package com.yunke.helper.assistreply.context;
public final class SessionContext {
    public static final com.yunke.helper.assistreply.context.SessionContext$Companion c;
    public static final int d;
    private final java.util.LinkedHashMap a;
    private long b;

    static SessionContext()
    {
        com.yunke.helper.assistreply.context.SessionContext.c = new com.yunke.helper.assistreply.context.SessionContext$Companion(0);
        com.yunke.helper.assistreply.context.SessionContext.d = 8;
        return;
    }

    public SessionContext()
    {
        this.a = new java.util.LinkedHashMap();
        return;
    }

    public final void a(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "messages");
        java.util.Iterator v5_1 = p5.iterator();
        int v0_2 = 0;
        while (v5_1.hasNext()) {
            Object v1_1 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v5_1.next());
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_1.n(), Boolean.TRUE)) && (this.a.put(v1_1.k(), v1_1) == null)) {
                v0_2 = 1;
            }
        }
        if (v0_2 != 0) {
            this.b = (this.b + 1);
        }
        return;
    }

    public final void b()
    {
        this.a.clear();
        this.b = 0;
        return;
    }

    public final long c()
    {
        return this.b;
    }

    public final int d()
    {
        return this.a.size();
    }

    public final void e(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "messages");
        this.b();
        this.a(com.yunke.helper.assistreply.context.SessionContext.c.a(p2));
        return;
    }

    public final java.util.List f()
    {
        return new java.util.ArrayList(this.a.values());
    }
}
