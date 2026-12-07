package com.yunke.helper.ui.wxMessageReceiver.pipeline;
public final class WxMessageQueue {
    private final String a;
    private final int b;
    private final int c;
    private final int d;
    private final long e;
    private volatile java.util.concurrent.ConcurrentHashMap f;
    private final Object g;
    private final Object h;
    private final java.util.Set i;
    private final java.util.Set j;
    private final java.util.concurrent.ConcurrentHashMap k;

    public WxMessageQueue(String p2, int p3, int p4, int p5, long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = new java.util.concurrent.ConcurrentHashMap();
        this.g = new Object();
        this.h = new Object();
        this.i = java.util.Collections.newSetFromMap(new java.util.concurrent.ConcurrentHashMap());
        this.j = java.util.Collections.newSetFromMap(new java.util.concurrent.ConcurrentHashMap());
        this.k = new java.util.concurrent.ConcurrentHashMap();
        return;
    }

    public final void a(long p8)
    {
        java.util.Iterator v1_2 = this.k.entrySet().iterator();
        while (v1_2.hasNext()) {
            Object v2_0 = v1_2.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "iterator.next()");
            Object v2_1 = ((java.util.Map$Entry) v2_0);
            java.util.Set v3_1 = v2_1.getValue();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "entry.value");
            if ((p8 - ((Number) v3_1).longValue()) > this.e) {
                v1_2.remove();
                this.i.remove(v2_1.getKey());
            }
        }
        return;
    }

    public final java.util.Map b()
    {
        try {
            Throwable v1_0 = this.f;
            this.f = new java.util.concurrent.ConcurrentHashMap();
            return v1_0;
        } catch (Throwable v1_1) {
            throw v1_1;
        }
    }

    public final boolean c(com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "msg");
        String v0_2 = p9.O();
        Object v1 = p9.M();
        String v2_11 = new StringBuilder();
        v2_11.append(v0_2);
        v2_11.append(v1);
        String v0_1 = v2_11.toString();
        String v2_3 = this.f.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "conversationMap.values");
        String v2_4 = v2_3.iterator();
        int v3_1 = 0;
        int v4_2 = 0;
        while (v2_4.hasNext()) {
            v4_2 += ((java.util.List) v2_4.next()).size();
        }
        if (v4_2 < this.c) {
            String v2_6 = this.f;
            int v4_3 = v2_6.get(v0_1);
            if (v4_3 == 0) {
                v4_3 = new java.util.ArrayList();
                String v2_7 = v2_6.putIfAbsent(v0_1, v4_3);
                if (v2_7 != null) {
                    v4_3 = v2_7;
                } else {
                }
            }
            int v4_5 = ((java.util.List) v4_3);
            v4_5.add(p9);
            while (v4_5.size() > this.b) {
                this.i(((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) v4_5.remove(0)).z());
            }
            String v2_9 = this.a;
            String v5_6 = p9.L();
            int v9_4 = p9.N();
            int v4_6 = v4_5.size();
            StringBuilder v6_1 = this.f.values();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "conversationMap.values");
            StringBuilder v6_2 = v6_1.iterator();
            while (v6_2.hasNext()) {
                v3_1 += ((java.util.List) v6_2.next()).size();
            }
            StringBuilder v6_4 = new StringBuilder();
            v6_4.append("消息入池: key=");
            v6_4.append(v0_1);
            v6_4.append(", svrid=");
            v6_4.append(v5_6);
            v6_4.append(", type=");
            v6_4.append(v9_4);
            v6_4.append(", 当前会话=");
            v6_4.append(v4_6);
            v6_4.append("条, 总计=");
            v6_4.append(v3_1);
            v6_4.append("条");
            com.yunke.util.j.a(v2_9, v6_4.toString());
            return 1;
        } else {
            this.i(p9.z());
            String v0_6 = this.a;
            String v2_0 = this.c;
            int v9_1 = p9.L();
            int v4_1 = new StringBuilder();
            v4_1.append("会话池已满(");
            v4_1.append(v2_0);
            v4_1.append(")，丢弃消息: svrid=");
            v4_1.append(v9_1);
            com.yunke.util.j.c(v0_6, v4_1.toString());
            return 0;
        }
    }

    public final boolean d(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "svrid");
        int v1 = 0;
        if (p4.length() != 0) {
            try {
                if ((this.i.contains(p4)) || (this.j.contains(p4))) {
                    v1 = 1;
                }
            } catch (boolean v4_1) {
                throw v4_1;
            }
            return v1;
        } else {
            return 0;
        }
    }

    public final boolean e()
    {
        return (this.f.isEmpty() ^ 1);
    }

    public final boolean f(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "svrid");
        if (p4.length() != 0) {
            try {
                if (!this.i.contains(p4)) {
                    if (!this.j.contains(p4)) {
                        this.j.add(p4);
                        return 1;
                    } else {
                    }
                }
            } catch (int v4_1) {
                throw v4_1;
            }
            return 0;
        } else {
            return 1;
        }
    }

    public final void g(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "svrid");
        if (p9.length() != 0) {
            this.j.remove(p9);
            this.i.add(p9);
            this.k.put(p9, Long.valueOf(System.currentTimeMillis()));
            while (this.i.size() > this.d) {
                String v9_6;
                String v9_4 = this.k.entrySet();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "svridTimestamps.entries");
                String v9_5 = v9_4.iterator();
                if (v9_5.hasNext()) {
                    Object v1_4 = v9_5.next();
                    if (v9_5.hasNext()) {
                        long v2_5 = ((java.util.Map$Entry) v1_4).getValue();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "it.value");
                        long v2_7 = ((Number) v2_5).longValue();
                        do {
                            boolean v4_0 = v9_5.next();
                            long v5_2 = ((java.util.Map$Entry) v4_0).getValue();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "it.value");
                            long v5_4 = ((Number) v5_2).longValue();
                            if (v2_7 > v5_4) {
                                v1_4 = v4_0;
                                v2_7 = v5_4;
                            }
                        } while(v9_5.hasNext());
                    }
                    v9_6 = v1_4;
                } else {
                    v9_6 = 0;
                }
                String v9_7 = ((java.util.Map$Entry) v9_6);
                if (v9_7 == null) {
                    break;
                }
                String v9_9 = ((String) v9_7.getKey());
                if (v9_9 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_9, "svridTimestamps.entries.… it.value }?.key ?: break");
                    this.i.remove(v9_9);
                    this.k.remove(v9_9);
                } else {
                    break;
                }
            }
            return;
        } else {
            return;
        }
    }

    public final void h(java.util.Map p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "conversations");
        int v1_4 = this.f.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "conversationMap.values");
        int v1_5 = v1_4.iterator();
        int v2_0 = 0;
        StringBuilder v3_0 = 0;
        while (v1_5.hasNext()) {
            v3_0 += ((java.util.List) v1_5.next()).size();
        }
        kotlin.Unit v13_3 = p13.entrySet().iterator();
        int v1_0 = 0;
        while (v13_3.hasNext()) {
            String v4_12 = ((java.util.Map$Entry) v13_3.next());
            String v5_1 = ((String) v4_12.getKey());
            String v4_14 = ((java.util.List) v4_12.getValue());
            String v6_3 = this.f;
            Object v7_0 = v6_3.get(v5_1);
            if (v7_0 == null) {
                v7_0 = new java.util.ArrayList();
                String v6_4 = v6_3.putIfAbsent(v5_1, v7_0);
                if (v6_4 != null) {
                    v7_0 = v6_4;
                } else {
                }
            }
            Object v7_2 = ((java.util.List) v7_0);
            String v4_15 = v4_14.iterator();
            while (v4_15.hasNext()) {
                String v6_7 = ((com.yunke.helper.ui.wxMessageReceiver.pipeline.QueueMessage) v4_15.next());
                if (v7_2.size() < this.b) {
                    if ((v3_0 + v1_0) < this.c) {
                        v7_2.add(v6_7);
                        v1_0++;
                    } else {
                        this.i(v6_7.z());
                        String v8_5 = this.a;
                        String v9_6 = this.c;
                        String v6_8 = v6_7.L();
                        StringBuilder v10_3 = new StringBuilder();
                        v10_3.append("合并回池时总量已满(");
                        v10_3.append(v9_6);
                        v10_3.append(")，丢弃: svrid=");
                        v10_3.append(v6_8);
                        com.yunke.util.j.c(v8_5, v10_3.toString());
                    }
                } else {
                    this.i(v6_7.z());
                    String v8_1 = this.a;
                    String v9_1 = this.b;
                    String v6_1 = v6_7.L();
                    StringBuilder v10_1 = new StringBuilder();
                    v10_1.append("合并回池时单会话已满(");
                    v10_1.append(v9_1);
                    v10_1.append(")，丢弃: key=");
                    v10_1.append(v5_1);
                    v10_1.append(", svrid=");
                    v10_1.append(v6_1);
                    com.yunke.util.j.c(v8_1, v10_1.toString());
                }
            }
        }
        kotlin.Unit v13_4 = this.a;
        StringBuilder v3_2 = this.f.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "conversationMap.values");
        StringBuilder v3_3 = v3_2.iterator();
        while (v3_3.hasNext()) {
            v2_0 += ((java.util.List) v3_3.next()).size();
        }
        StringBuilder v3_5 = new StringBuilder();
        v3_5.append("合并回池完成: 合并 ");
        v3_5.append(v1_0);
        v3_5.append(" 条消息, 当前总量=");
        v3_5.append(v2_0);
        com.yunke.util.j.a(v13_4, v3_5.toString());
        return;
    }

    public final void i(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "svrid");
        if (p3.length() != 0) {
            try {
                this.j.remove(p3);
                return;
            } catch (Throwable v3_1) {
                throw v3_1;
            }
        } else {
            return;
        }
    }

    public final int j()
    {
        return this.i.size();
    }
}
