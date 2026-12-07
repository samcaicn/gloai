package com.yunke.api.live;
public final class YKDanmakuHookManager {
    public static final com.yunke.api.live.YKDanmakuHookManager$Companion Companion;
    public static final com.yunke.api.live.YKDanmakuHookManager g;
    public final kotlinx.coroutines.flow.q a;
    public final kotlinx.coroutines.flow.q b;
    public final kotlin.collections.ArrayDeque c;
    public final kotlin.collections.ArrayDeque d;
    public final kotlin.collections.ArrayDeque e;
    public final kotlin.collections.ArrayDeque f;

    static YKDanmakuHookManager()
    {
        com.yunke.api.live.YKDanmakuHookManager.Companion = new com.yunke.api.live.YKDanmakuHookManager$Companion(0);
        com.yunke.api.live.YKDanmakuHookManager.g = com.yunke.api.live.YKDanmakuHookManager$a.a.a();
        return;
    }

    private YKDanmakuHookManager()
    {
        this.a = kotlinx.coroutines.flow.z.a(0);
        this.b = kotlinx.coroutines.flow.z.a(0);
        this.c = new kotlin.collections.ArrayDeque();
        this.d = new kotlin.collections.ArrayDeque();
        this.e = new kotlin.collections.ArrayDeque();
        this.f = new kotlin.collections.ArrayDeque();
        return;
    }

    public synthetic YKDanmakuHookManager(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic com.yunke.api.live.YKDanmakuHookManager a()
    {
        return com.yunke.api.live.YKDanmakuHookManager.g;
    }

    public final void b()
    {
        this.a.setValue(0);
        this.b.setValue(0);
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        return;
    }

    public final String c(com.yunke.api.live.model.BaseMessageNano p4)
    {
        if (!(p4 instanceof com.yunke.api.live.model.YKDanmakuMessage)) {
            String v3_4 = p4.getLivePlatform();
            String v1_1 = p4.getUserName();
            String v4_3 = p4.getUserId();
            StringBuilder v2_0 = new StringBuilder();
            v2_0.append(v3_4);
            v2_0.append("+");
            v2_0.append(v1_1);
            v2_0.append("+");
            v2_0.append(v4_3);
            return v2_0.toString();
        } else {
            String v3_2 = p4.getLivePlatform();
            String v1_0 = p4.getUserName();
            String v4_2 = ((com.yunke.api.live.model.YKDanmakuMessage) p4).getText();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append(v3_2);
            v2_2.append("+");
            v2_2.append(v1_0);
            v2_2.append("+");
            v2_2.append(v4_2);
            return v2_2.toString();
        }
    }

    public final kotlinx.coroutines.flow.y d()
    {
        return this.b;
    }

    public final kotlinx.coroutines.flow.y e()
    {
        return this.a;
    }

    public final void f(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "data");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        boolean v6_3 = p6.iterator();
        while (v6_3.hasNext()) {
            int v1_1 = v6_3.next();
            if (!this.c.contains(this.c(((com.yunke.api.live.model.YKDanmakuMessage) v1_1)))) {
                v0_2.add(v1_1);
            }
        }
        boolean v6_1 = v0_2.size();
        int v1_0 = 0;
        while (v1_0 < v6_1) {
            String v2_0 = v0_2.get(v1_0);
            v1_0++;
            String v2_2 = this.c(((com.yunke.api.live.model.YKDanmakuMessage) v2_0));
            if (this.c.size() >= 50) {
                this.c.removeFirst();
            }
            this.c.addLast(v2_2);
        }
        if (!v0_2.isEmpty()) {
            this.a.setValue(v0_2);
        }
        return;
    }

    public final void g(java.util.List p3)
    {
        this.k(p3, this.d, this.b);
        return;
    }

    public final void h(java.util.List p3)
    {
        this.k(p3, this.f, this.b);
        return;
    }

    public final void i(java.util.List p3)
    {
        this.k(p3, this.e, this.b);
        return;
    }

    public final void j(java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "data");
        if (!p6.isEmpty()) {
            java.util.ArrayList v0_3 = new java.util.ArrayList();
            java.util.ArrayList v1_1 = new java.util.ArrayList();
            java.util.ArrayList v2_0 = new java.util.ArrayList();
            boolean v6_1 = p6.iterator();
            while (v6_1.hasNext()) {
                com.yunke.api.live.model.BaseMessageNano v3_2 = ((com.yunke.api.live.model.BaseMessageNano) v6_1.next());
                if (!(v3_2 instanceof com.yunke.api.live.model.YKEnterRoomMessage)) {
                    if (!(v3_2 instanceof com.yunke.api.live.model.YKLikeMessage)) {
                        if ((v3_2 instanceof com.yunke.api.live.model.YKFollowMessage)) {
                            v2_0.add(v3_2);
                        }
                    } else {
                        v1_1.add(v3_2);
                    }
                } else {
                    v0_3.add(v3_2);
                }
            }
            if (!v0_3.isEmpty()) {
                this.g(v0_3);
            }
            if (!v1_1.isEmpty()) {
                this.i(v1_1);
            }
            if (!v2_0.isEmpty()) {
                this.h(v2_0);
            }
        }
        return;
    }

    public final void k(java.util.List p6, kotlin.collections.ArrayDeque p7, kotlinx.coroutines.flow.q p8)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            int v1_1 = v6_1.next();
            if (!p7.contains(this.c(((com.yunke.api.live.model.BaseMessageNano) v1_1)))) {
                v0_1.add(v1_1);
            }
        }
        int v6_2 = v0_1.size();
        int v1_0 = 0;
        while (v1_0 < v6_2) {
            String v2_0 = v0_1.get(v1_0);
            v1_0++;
            String v2_2 = this.c(((com.yunke.api.live.model.BaseMessageNano) v2_0));
            if (p7.size() >= 50) {
                p7.removeFirst();
            }
            p7.addLast(v2_2);
        }
        if (!v0_1.isEmpty()) {
            p8.setValue(v0_1);
        }
        return;
    }
}
