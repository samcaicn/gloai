package com.yunke.live.interaction.filter;
public final class BarragePreFilter {
    public static final com.yunke.live.interaction.filter.BarragePreFilter$Companion Companion;
    public final long a;
    public final int b;
    public final int c;
    public final com.yunke.live.interaction.LiveContentType d;
    public final java.util.Set e;
    public final java.util.Set f;
    public final java.util.Map g;
    public final java.util.ArrayDeque h;
    public final Object i;
    public final java.util.concurrent.ConcurrentHashMap j;
    public final Object k;
    public final java.util.concurrent.ConcurrentHashMap l;

    static BarragePreFilter()
    {
        com.yunke.live.interaction.filter.BarragePreFilter.Companion = new com.yunke.live.interaction.filter.BarragePreFilter$Companion(0);
        return;
    }

    public BarragePreFilter()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public BarragePreFilter(long p2, int p4, int p5, com.yunke.live.interaction.LiveContentType p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "liveContentType");
        this.a = p2;
        this.b = p4;
        this.c = p5;
        this.d = p6;
        java.util.concurrent.ConcurrentHashMap v2_12 = com.yunke.live.interaction.a.a;
        this.e = v2_12.b(p6);
        this.f = com.yunke.live.interaction.filter.BarrageFilterWords.a.a();
        this.g = v2_12.a();
        this.h = new java.util.ArrayDeque(p5);
        this.i = new Object();
        this.j = new java.util.concurrent.ConcurrentHashMap();
        this.k = new Object();
        java.util.concurrent.ConcurrentHashMap v2_11 = new java.util.concurrent.ConcurrentHashMap();
        Integer v3_3 = Integer.valueOf(0);
        v2_11.put("forbidden_word", v3_3);
        v2_11.put("ad_keyword", v3_3);
        v2_11.put("regex_pattern", v3_3);
        v2_11.put("spam", v3_3);
        v2_11.put("duplicate", v3_3);
        v2_11.put("empty", v3_3);
        this.l = v2_11;
        return;
    }

    public synthetic BarragePreFilter(long p7, int p9, int p10, com.yunke.live.interaction.LiveContentType p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p7 = 10000;
        }
        if ((p12 & 2) != 0) {
            p9 = 3;
        }
        if ((p12 & 4) != 0) {
            p10 = 10;
        }
        if ((p12 & 8) != 0) {
            p11 = com.yunke.live.interaction.LiveContentType.E_COMMERCE;
        }
        this(p7, p9, p10, p11);
        return;
    }

    public final boolean a(com.yunke.rpa.model.db.BarrageEntity p10)
    {
        int v0_0 = p10.getNickname();
        if (kotlin.text.StringsKt__StringsKt.W(v0_0)) {
            v0_0 = 0;
        }
        if (v0_0 == 0) {
            v0_0 = p10.getUid();
            if (v0_0 == 0) {
                v0_0 = "";
            }
        }
        long v1_0 = System.currentTimeMillis();
        String v3_0 = this.j;
        Object v4_0 = v3_0.get(v0_0);
        if (v4_0 == null) {
            v4_0 = new java.util.ArrayDeque();
            int v0_1 = v3_0.putIfAbsent(v0_0, v4_0);
            if (v0_1 != 0) {
                v4_0 = v0_1;
            } else {
            }
        }
        Object v4_2 = ((java.util.ArrayDeque) v4_0);
        while(true) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
            if (v4_2.isEmpty()) {
                break;
            }
            int v0_3 = kotlin.collections.CollectionsKt___CollectionsKt.b0(v4_2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "first(...)");
            if ((v1_0 - ((Number) v0_3).longValue()) <= this.a) {
                break;
            }
            v4_2.removeFirst();
        }
        if (v4_2.size() < this.b) {
            v4_2.addLast(Long.valueOf(v1_0));
            return 1;
        } else {
            return 0;
        }
    }

    public final void b()
    {
        try {
            this.h.clear();
            Object v0 = this.k;
            try {
                this.j.clear();
                return;
            } catch (Throwable v2_1) {
                throw v2_1;
            }
        } catch (Throwable v2_2) {
            throw v2_2;
        }
        this.j.clear();
        return;
    }

    public final com.yunke.live.interaction.LiveContentType c()
    {
        return this.d;
    }

    public final void d(String p2)
    {
        java.util.concurrent.ConcurrentHashMap v1_1 = this.l;
        v1_1.put(p2, Integer.valueOf((((Number) v1_1.getOrDefault(p2, Integer.valueOf(0))).intValue() + 1)));
        return;
    }

    public final boolean e(com.yunke.rpa.model.db.BarrageEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "barrage");
        Object[] v0_12 = kotlin.text.StringsKt__StringsKt.T0(p8.getMsg()).toString();
        if (v0_12.length() != 0) {
            Object v1_5 = this.e.iterator();
            do {
                StringBuilder v3_7;
                String v4_1 = 0;
                if (!v1_5.hasNext()) {
                    v3_7 = 0;
                    break;
                } else {
                    v3_7 = v1_5.next();
                }
            } while(!kotlin.text.StringsKt__StringsKt.I(v0_12, ((String) v3_7), 1));
            StringBuilder v3_8 = ((String) v3_7);
            if (v3_8 == null) {
                Object v1_15 = this.f.iterator();
                while (v1_15.hasNext()) {
                    StringBuilder v3_10 = v1_15.next();
                    if (kotlin.text.StringsKt__StringsKt.I(v0_12, ((String) v3_10), 1)) {
                        v4_1 = v3_10;
                        break;
                    }
                }
                String v4_3 = ((String) v4_1);
                if (v4_3 == null) {
                    Object v1_17 = com.yunke.live.interaction.a.a.c(v0_12);
                    if (v1_17 == null) {
                        if (this.a(p8)) {
                            try {
                                if (!this.h.contains(v0_12)) {
                                    if (this.h.size() >= this.c) {
                                        this.h.removeFirst();
                                    }
                                    this.h.addLast(v0_12);
                                    return 1;
                                } else {
                                    this.d("duplicate");
                                    kotlin.l v7_12 = timber.log.Timber.a.v("BarragePreFilter");
                                    java.util.ArrayDeque v8_20 = p8.getNickname();
                                    StringBuilder v3_16 = new StringBuilder();
                                    v3_16.append("前置拦截(重复): ");
                                    v3_16.append(v8_20);
                                    v3_16.append(" msg=");
                                    v3_16.append(v0_12);
                                    Object[] v0_13 = new Object[0];
                                    v7_12.a(v3_16.toString(), v0_13);
                                    return 0;
                                }
                            } catch (kotlin.l v7_9) {
                                throw v7_9;
                            }
                        } else {
                            this.d("spam");
                            kotlin.l v7_14 = timber.log.Timber.a.v("BarragePreFilter");
                            java.util.ArrayDeque v8_23 = p8.getNickname();
                            Object v1_1 = new StringBuilder();
                            v1_1.append("前置拦截(刷屏): ");
                            v1_1.append(v8_23);
                            v1_1.append(" msg=");
                            v1_1.append(v0_12);
                            Object[] v0_1 = new Object[0];
                            v7_14.a(v1_1.toString(), v0_1);
                            return 0;
                        }
                    } else {
                        this.d("regex_pattern");
                        kotlin.l v7_2 = timber.log.Timber.a.v("BarragePreFilter");
                        java.util.ArrayDeque v8_3 = p8.getNickname();
                        Object v1_3 = v1_17.getFirst();
                        StringBuilder v3_4 = new StringBuilder();
                        v3_4.append("前置拦截(正则模式): ");
                        v3_4.append(v8_3);
                        v3_4.append(" msg=");
                        v3_4.append(v0_12);
                        v3_4.append(", 命中模式: ");
                        v3_4.append(v1_3);
                        Object[] v0_2 = new Object[0];
                        v7_2.a(v3_4.toString(), v0_2);
                        return 0;
                    }
                } else {
                    this.d("ad_keyword");
                    kotlin.l v7_4 = timber.log.Timber.a.v("BarragePreFilter");
                    java.util.ArrayDeque v8_7 = p8.getNickname();
                    Object v1_8 = new StringBuilder();
                    v1_8.append("前置拦截(广告): ");
                    v1_8.append(v8_7);
                    v1_8.append(" msg=");
                    v1_8.append(v0_12);
                    v1_8.append(", 命中词: ");
                    v1_8.append(v4_3);
                    Object[] v0_3 = new Object[0];
                    v7_4.a(v1_8.toString(), v0_3);
                    return 0;
                }
            } else {
                this.d("forbidden_word");
                kotlin.l v7_6 = timber.log.Timber.a.v("BarragePreFilter");
                java.util.ArrayDeque v8_11 = p8.getNickname();
                Object v1_12 = new StringBuilder();
                v1_12.append("前置拦截(违禁词): ");
                v1_12.append(v8_11);
                v1_12.append(" msg=");
                v1_12.append(v0_12);
                v1_12.append(", 命中词: ");
                v1_12.append(v3_8);
                Object[] v0_4 = new Object[0];
                v7_6.a(v1_12.toString(), v0_4);
                return 0;
            }
        } else {
            this.d("empty");
            kotlin.l v7_8 = timber.log.Timber.a.v("BarragePreFilter");
            java.util.ArrayDeque v8_15 = p8.getNickname();
            Object[] v0_8 = new StringBuilder();
            v0_8.append("前置拦截(空内容): ");
            v0_8.append(v8_15);
            Object[] v0_9 = new Object[0];
            v7_8.p(v0_8.toString(), v0_9);
            return 0;
        }
    }
}
