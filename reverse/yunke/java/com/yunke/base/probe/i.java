package com.yunke.base.probe;
public final class i {
    public static final com.yunke.base.probe.i a;

    static i()
    {
        com.yunke.base.probe.i.a = new com.yunke.base.probe.i();
        return;
    }

    private i()
    {
        return;
    }

    public static synthetic void d(com.yunke.base.probe.i p0, long p1, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = System.currentTimeMillis();
        }
        p0.c(p1);
        return;
    }

    public final void a()
    {
        y.d v1_3 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
        v1_3.remove("probe_active_session_id");
        v1_3.remove("probe_active_started_ms");
        v1_3.remove("probe_last_heartbeat_ms");
        return;
    }

    public final void b(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sessionId");
        y.d v2_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
        if (kotlin.jvm.internal.Intrinsics.areEqual(v2_4.b("probe_pending_session_id"), p3)) {
            v2_4.remove("probe_pending_session_id");
            v2_4.remove("probe_pending_created_ms");
            v2_4.remove("probe_pending_state");
        }
        return;
    }

    public final void c(long p2)
    {
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().putLong("probe_last_heartbeat_ms", p2);
        return;
    }

    public final void e()
    {
        y.d v2_3 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
        String v0_3 = v2_3.b("probe_pending_session_id");
        if ((v0_3 != null) && (v0_3.length() != 0)) {
            v2_3.putString("probe_pending_state", "CLOSED");
        }
        return;
    }

    public final com.yunke.base.probe.i$a f(android.content.Context p8, long p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        com.yunke.base.probe.i$a v7_9 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
        String v0_0 = v7_9.b("probe_pending_session_id");
        if (v0_0 != null) {
            if (v0_0.length() != 0) {
                long v5 = v7_9.getLong("probe_pending_created_ms", 0);
                if ((v5 > 0) && ((p9 - v5) <= 1800000)) {
                    com.yunke.base.probe.i$a v7_4 = new java.io.File;
                    v7_4(com.yunke.base.probe.j.a.f(p8, v0_0), "session.json");
                    if (v7_4.exists()) {
                        com.yunke.base.probe.i$a v7_6 = new com.yunke.base.probe.i$a;
                        v7_6(v0_0, v5);
                        return v7_6;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void g(String p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sessionId");
        y.d v1_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
        v1_4.putString("probe_pending_session_id", p2);
        v1_4.putLong("probe_pending_created_ms", p3);
        v1_4.putString("probe_pending_state", "OPEN");
        return;
    }

    public final void h(String p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sessionId");
        y.d v1_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
        v1_4.putString("probe_active_session_id", p2);
        v1_4.putLong("probe_active_started_ms", p3);
        v1_4.putLong("probe_last_heartbeat_ms", p3);
        return;
    }
}
