package com.yunke.helper.accessibility.chatdetect;
public final class MessageDetector {
    public static final int e = 8;
    private com.yunke.helper.accessibility.chatdetect.MessageSnapshot a;
    private final java.util.Set b;
    private int c;
    private boolean d;

    static MessageDetector()
    {
        return;
    }

    public MessageDetector()
    {
        this.b = new java.util.LinkedHashSet();
        return;
    }

    private final com.yunke.helper.accessibility.chatdetect.MessageDetectResult f(com.yunke.helper.accessibility.chatdetect.MessageSnapshot p3)
    {
        kotlin.NoWhenBranchMatchedException v3_8 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) kotlin.collections.CollectionsKt.last(p3.f()));
        com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewOutgoing v0_4 = v3_8.n();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_4, Boolean.TRUE)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_4, Boolean.FALSE)) {
                if (v0_4 != null) {
                    throw new kotlin.NoWhenBranchMatchedException();
                } else {
                    return com.yunke.helper.accessibility.chatdetect.MessageDetectResult$Changed.a;
                }
            } else {
                return new com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewOutgoing(kotlin.collections.CollectionsKt.listOf(v3_8));
            }
        } else {
            return new com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewIncoming(kotlin.collections.CollectionsKt.listOf(v3_8));
        }
    }

    public final com.yunke.helper.accessibility.chatdetect.MessageDetectResult a(com.yunke.helper.accessibility.chatdetect.MessageSnapshot p9, com.yunke.helper.accessibility.chatdetect.ViewportState p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "snapshot");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "viewport");
        if (!p9.f().isEmpty()) {
            boolean v0_23 = this.a;
            if (v0_23) {
                boolean v0_6 = v0_23.e();
                Object v1_0 = p9.f();
                boolean v2_7 = new java.util.ArrayList();
                Object v1_3 = v1_0.iterator();
                while (v1_3.hasNext()) {
                    Boolean v3_4 = v1_3.next();
                    if (!v0_6.contains(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v3_4).k())) {
                        v2_7.add(v3_4);
                    }
                }
                boolean v0_15 = new java.util.ArrayList();
                Object v1_11 = v2_7.iterator();
                while (v1_11.hasNext()) {
                    Boolean v3_3 = v1_11.next();
                    if (this.b.contains(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v3_3).k())) {
                        v0_15.add(v3_3);
                    }
                }
                Object v1_13 = new java.util.ArrayList();
                Boolean v3_6 = v2_7.iterator();
                while (v3_6.hasNext()) {
                    java.util.Set v4_0 = v3_6.next();
                    if (!this.b.contains(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v4_0).k())) {
                        v1_13.add(v4_0);
                    }
                }
                Boolean v3_8;
                java.util.Set v4_10 = this.c;
                int v5_5 = 1;
                int v6_1 = 0;
                if ((p10.i() <= v4_10) || (v4_10 <= null)) {
                    v3_8 = 0;
                } else {
                    v3_8 = 1;
                }
                int v7 = this.c;
                if ((p10.i() - v7) <= 1) {
                    v5_5 = 0;
                }
                if (!this.d) {
                    v6_1 = v3_8;
                } else {
                    this.d = 0;
                }
                this.c = Math.max(v7, p10.i());
                this.b.addAll(p9.e());
                this.a = p9;
                if (!v2_7.isEmpty()) {
                    if (!v1_13.isEmpty()) {
                        if (p10.j() != com.yunke.helper.accessibility.chatdetect.ViewportMode.a) {
                            if ((p10.j() == com.yunke.helper.accessibility.chatdetect.ViewportMode.c) && ((v6_1 != 0) && (!v1_13.isEmpty()))) {
                                com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewIncoming v10_17 = v1_13.iterator();
                                while (v10_17.hasNext()) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v10_17.next()).k(), ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) kotlin.collections.CollectionsKt.last(p9.f())).k())) {
                                    }
                                    if (v6_1 != 0) {
                                        if (v5_5 != 0) {
                                            if (!v1_13.isEmpty()) {
                                                com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewIncoming v10_2 = v1_13.iterator();
                                                while (v10_2.hasNext()) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v10_2.next()).k(), ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) kotlin.collections.CollectionsKt.last(p9.f())).k())) {
                                                    }
                                                }
                                                return new com.yunke.helper.accessibility.chatdetect.MessageDetectResult$History(v1_13);
                                            }
                                        }
                                        com.yunke.helper.accessibility.chatdetect.MessageDetectResult$Changed v9_2 = new java.util.ArrayList();
                                        com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewIncoming v10_3 = v1_13.iterator();
                                        while (v10_3.hasNext()) {
                                            boolean v0_11 = v10_3.next();
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v0_11).n(), Boolean.TRUE)) {
                                                v9_2.add(v0_11);
                                            }
                                        }
                                        com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewIncoming v10_5 = new java.util.ArrayList();
                                        boolean v0_9 = v1_13.iterator();
                                        while (v0_9.hasNext()) {
                                            Object v1_2 = v0_9.next();
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v1_2).n(), Boolean.FALSE)) {
                                                v10_5.add(v1_2);
                                            }
                                        }
                                        if (v9_2.isEmpty()) {
                                            if (v10_5.isEmpty()) {
                                                return com.yunke.helper.accessibility.chatdetect.MessageDetectResult$Changed.a;
                                            } else {
                                                return new com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewOutgoing(v10_5);
                                            }
                                        } else {
                                            return new com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewIncoming(v9_2);
                                        }
                                    }
                                    return new com.yunke.helper.accessibility.chatdetect.MessageDetectResult$History(v1_13);
                                }
                            }
                            return new com.yunke.helper.accessibility.chatdetect.MessageDetectResult$History(v1_13);
                        }
                    } else {
                        if ((v6_1 != 0) && ((p10.j() == com.yunke.helper.accessibility.chatdetect.ViewportMode.a) && (!v0_15.isEmpty()))) {
                            com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NewIncoming v10_10 = v0_15.iterator();
                            while (v10_10.hasNext()) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v10_10.next()).k(), ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) kotlin.collections.CollectionsKt.last(p9.f())).k())) {
                                    return this.f(p9);
                                }
                            }
                        }
                        return new com.yunke.helper.accessibility.chatdetect.MessageDetectResult$History(v0_15);
                    }
                } else {
                    if ((v6_1 == 0) || (p10.j() != com.yunke.helper.accessibility.chatdetect.ViewportMode.a)) {
                        if (p10.j() != com.yunke.helper.accessibility.chatdetect.ViewportMode.b) {
                            return com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NoChange.a;
                        } else {
                            return new com.yunke.helper.accessibility.chatdetect.MessageDetectResult$History(kotlin.collections.CollectionsKt.emptyList());
                        }
                    } else {
                        return this.f(p9);
                    }
                }
            } else {
                this.a = p9;
                this.b.addAll(p9.e());
                this.c = p10.i();
                return com.yunke.helper.accessibility.chatdetect.MessageDetectResult$Baseline.a;
            }
        } else {
            if (p10.j() != com.yunke.helper.accessibility.chatdetect.ViewportMode.b) {
                return com.yunke.helper.accessibility.chatdetect.MessageDetectResult$NoChange.a;
            } else {
                return new com.yunke.helper.accessibility.chatdetect.MessageDetectResult$History(kotlin.collections.CollectionsKt.emptyList());
            }
        }
    }

    public final int b()
    {
        return this.c;
    }

    public final boolean c()
    {
        if (this.a == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void d(int p2)
    {
        this.c = Math.max(this.c, p2);
        return;
    }

    public final void e(java.util.List p10, int p11, boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "messages");
        this.b.clear();
        java.util.Iterator v0_2 = p10.iterator();
        while (v0_2.hasNext()) {
            this.b.add(((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v0_2.next()).k());
        }
        this.a = new com.yunke.helper.accessibility.chatdetect.MessageSnapshot(p10, 0, 2, 0);
        this.c = p11;
        this.d = (p12 ^ 1);
        return;
    }

    public final void g()
    {
        this.a = 0;
        this.b.clear();
        this.c = 0;
        this.d = 0;
        return;
    }
}
