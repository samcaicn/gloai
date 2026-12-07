package com.yunke.tts;
public final class TTSSynthesisScheduler {
    public static final com.yunke.tts.TTSSynthesisScheduler$Companion Companion;
    public com.yunke.tts.ITTSClient a;
    public final com.yunke.tts.TTSCacheManager b;
    public final kotlinx.coroutines.m0 c;
    public int d;
    public final java.util.concurrent.ConcurrentHashMap e;
    public final java.util.concurrent.ConcurrentHashMap f;
    public final java.util.concurrent.ConcurrentLinkedQueue g;
    public final kotlinx.coroutines.flow.q h;
    public final kotlinx.coroutines.flow.y i;
    public j4.p j;
    public j4.p k;

    static TTSSynthesisScheduler()
    {
        com.yunke.tts.TTSSynthesisScheduler.Companion = new com.yunke.tts.TTSSynthesisScheduler$Companion(0);
        return;
    }

    public TTSSynthesisScheduler(com.yunke.tts.ITTSClient p2, com.yunke.tts.TTSCacheManager p3, kotlinx.coroutines.m0 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "ttsClient");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "cacheManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "scope");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = 3;
        this.e = new java.util.concurrent.ConcurrentHashMap();
        this.f = new java.util.concurrent.ConcurrentHashMap();
        this.g = new java.util.concurrent.ConcurrentLinkedQueue();
        kotlinx.coroutines.flow.y v2_9 = kotlinx.coroutines.flow.z.a(com.yunke.tts.TTSSynthesisScheduler$a$c.a);
        this.h = v2_9;
        this.i = kotlinx.coroutines.flow.e.b(v2_9);
        return;
    }

    public static final synthetic java.util.concurrent.ConcurrentHashMap a(com.yunke.tts.TTSSynthesisScheduler p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.tts.TTSCacheManager b(com.yunke.tts.TTSSynthesisScheduler p0)
    {
        return p0.b;
    }

    public static final synthetic j4.p c(com.yunke.tts.TTSSynthesisScheduler p0)
    {
        return p0.j;
    }

    public static final synthetic j4.p d(com.yunke.tts.TTSSynthesisScheduler p0)
    {
        return p0.k;
    }

    public static final synthetic java.util.concurrent.ConcurrentHashMap e(com.yunke.tts.TTSSynthesisScheduler p0)
    {
        return p0.f;
    }

    public static final synthetic kotlinx.coroutines.flow.q f(com.yunke.tts.TTSSynthesisScheduler p0)
    {
        return p0.h;
    }

    public static final synthetic Object g(com.yunke.tts.TTSSynthesisScheduler p0, com.yunke.tts.TTSSynthesisScheduler$b p1, kotlin.coroutines.c p2)
    {
        return p0.q(p1, p2);
    }

    public static synthetic Object t(com.yunke.tts.TTSSynthesisScheduler p6, String p7, String p8, String p9, com.yunke.tts.ITTSClient$TTSConfig p10, kotlin.coroutines.c p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.s(p7, p8, p9, p10, p11);
    }

    public final Object h(String p5, kotlin.coroutines.c p6)
    {
        com.yunke.tts.TTSSynthesisScheduler$awaitPreloadResult$1 v0_2;
        if (!(p6 instanceof com.yunke.tts.TTSSynthesisScheduler$awaitPreloadResult$1)) {
            v0_2 = new com.yunke.tts.TTSSynthesisScheduler$awaitPreloadResult$1(this, p6);
        } else {
            v0_2 = ((com.yunke.tts.TTSSynthesisScheduler$awaitPreloadResult$1) p6);
            Object v1_2 = ((com.yunke.tts.TTSSynthesisScheduler$awaitPreloadResult$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSSynthesisScheduler$awaitPreloadResult$1) p6).label = (v1_2 - -2147483648);
            }
        }
        Object v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v6_1);
            Object v6_4 = ((com.yunke.tts.TTSSynthesisScheduler$c) this.f.get(p5));
            if (v6_4 == null) {
                Object v6_7 = ((kotlinx.coroutines.u1) this.e.get(p5));
                if (v6_7 != null) {
                    v0_2.L$0 = this;
                    v0_2.L$1 = p5;
                    v0_2.label = 1;
                    if (v6_7.join(v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            } else {
                return v6_4;
            }
        } else {
            if (v2_0 != 1) {
                Object v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                p5 = ((String) v0_2.L$1);
                this = ((com.yunke.tts.TTSSynthesisScheduler) v0_2.L$0);
                kotlin.e.b(v6_1);
            }
        }
        return this.f.get(p5);
    }

    public final void i()
    {
        com.yunke.tts.TTSSynthesisScheduler$a$c v0_4 = this.e.values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "<get-values>(...)");
        com.yunke.tts.TTSSynthesisScheduler$a$c v0_5 = v0_4.iterator();
        while (v0_5.hasNext()) {
            kotlinx.coroutines.u1 v1_1 = ((kotlinx.coroutines.u1) v0_5.next());
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            kotlinx.coroutines.u1$a.b(v1_1, 0, 1, 0);
        }
        this.e.clear();
        this.f.clear();
        this.h.setValue(com.yunke.tts.TTSSynthesisScheduler$a$c.a);
        return;
    }

    public final com.yunke.tts.TTSSynthesisScheduler$c j(String p10, com.yunke.tts.db.table.TTSCacheEntity p11, String p12)
    {
        String v0_1;
        String v0_2 = new java.io.File(p11.b());
        if (!v0_2.exists()) {
            com.yunke.tts.TTSSynthesisScheduler$c v1_0 = p11.b();
            byte[] v3_1 = new StringBuilder();
            v3_1.append("缓存文件不存在: ");
            v3_1.append(v1_0);
            byte[] v3_2 = new Object[0];
            timber.log.Timber.a.d(v3_1.toString(), v3_2);
            v0_1 = new byte[0];
        } else {
            v0_1 = kotlin.io.g.c(v0_2);
            if (v0_1.length == 0) {
                byte[] v3_3 = p11.b();
                long v4_2 = new StringBuilder();
                v4_2.append("缓存文件为空: ");
                v4_2.append(v3_3);
                String v2_0 = new Object[0];
                timber.log.Timber.a.d(v4_2.toString(), v2_0);
            }
        }
        return new com.yunke.tts.TTSSynthesisScheduler$c(p10, v0_1, p11.g(), this.l(p11.o()), 1, p12);
    }

    public final com.yunke.tts.TTSSynthesisScheduler$c k(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "segmentId");
        return ((com.yunke.tts.TTSSynthesisScheduler$c) this.f.get(p2));
    }

    public final java.util.List l(String p18)
    {
        if ((p18 != null) && (!kotlin.text.StringsKt__StringsKt.W(p18))) {
            java.util.List v0_1 = new org.json.JSONObject(p18).optJSONArray("words");
            if (v0_1 != null) {
                timber.log.Timber$a v2_1 = new java.util.ArrayList();
                String v3_0 = v0_1.length();
                int v4 = 0;
                while (v4 < v3_0) {
                    float v5_0 = v0_1.getJSONObject(v4);
                    String v7_1 = v5_0.optString("word", "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "optString(...)");
                    v2_1.add(new com.yunke.tts.TextSegmenter$d(v7_1, ((long) (v5_0.optDouble("startTime", 0) * ((double) 1000))), ((long) (v5_0.optDouble("endTime", 0) * ((double) 1000))), ((float) v5_0.optDouble("confidence", 4607182418800017408))));
                    v4++;
                }
                return v2_1;
            } else {
                return kotlin.collections.o.j();
            }
        } else {
            return kotlin.collections.o.j();
        }
    }

    public final void m()
    {
        this.i();
        this.a.release();
        return;
    }

    public final void n(com.yunke.tts.TTSSynthesisScheduler$b p9)
    {
        String v0_1 = p9.b().d();
        if (!this.e.containsKey(v0_1)) {
            this.e.put(v0_1, kotlinx.coroutines.g.b(this.c, 0, 0, new com.yunke.tts.TTSSynthesisScheduler$schedulePreload$job$1(this, v0_1, p9, 0), 3, 0));
            return;
        } else {
            return;
        }
    }

    public final void o(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        this.b.v(p2);
        return;
    }

    public final void p(java.util.List p8, int p9, String p10, String p11, com.yunke.tts.ITTSClient$TTSConfig p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "segments");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "speakerVersion");
        this.i();
        this.g.clear();
        java.util.Iterator v8_3 = kotlin.collections.CollectionsKt___CollectionsKt.z0(kotlin.collections.CollectionsKt___CollectionsKt.V(p8, p9), this.d).iterator();
        int v2 = 0;
        while (v8_3.hasNext()) {
            java.util.concurrent.ConcurrentLinkedQueue v9_4 = v8_3.next();
            int v6 = (v2 + 1);
            if (v2 < 0) {
                kotlin.collections.o.s();
            }
            com.yunke.tts.TTSSynthesisScheduler$b v0_3 = new com.yunke.tts.TTSSynthesisScheduler$b(((com.yunke.tts.TextSegmenter$b) v9_4), v2, p10, p11, p12);
            this.g.offer(v0_3);
            this.n(v0_3);
            v2 = v6;
        }
        return;
    }

    public final Object q(com.yunke.tts.TTSSynthesisScheduler$b p32, kotlin.coroutines.c p33)
    {
        String v2_1;
        String v0_0 = this;
        if (!(p33 instanceof com.yunke.tts.TTSSynthesisScheduler$synthesizeSegment$1)) {
            v2_1 = new com.yunke.tts.TTSSynthesisScheduler$synthesizeSegment$1(this, p33);
        } else {
            v2_1 = ((com.yunke.tts.TTSSynthesisScheduler$synthesizeSegment$1) p33);
            long v3_13 = ((com.yunke.tts.TTSSynthesisScheduler$synthesizeSegment$1) p33).label;
            if ((v3_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSSynthesisScheduler$synthesizeSegment$1) p33).label = (v3_13 - -2147483648);
            }
        }
        long v3_9;
        String v7_6;
        com.yunke.tts.TTSSynthesisScheduler$c v9_5;
        String v0_5;
        long v3_3;
        String v0_1;
        long v8_8;
        long v8_2;
        String v7_4;
        long v3_2;
        String v10_3;
        com.yunke.tts.TextSegmenter$b v5_1;
        long v8_0;
        long v8_6;
        long v6_0;
        long v6_2;
        long v11_0;
        com.yunke.tts.TTSSynthesisScheduler$c v9_0;
        com.yunke.tts.TTSSynthesisScheduler$synthesizeSegment$1 v15 = v2_1;
        Object v1_4 = v15.result;
        String v2_2 = kotlin.coroutines.intrinsics.a.e();
        long v3_6 = v15.label;
        String v7_0 = 1;
        if (v3_6 == 0) {
            kotlin.e.b(v1_4);
            Object v1_10 = p32.b();
            int v17_1 = p32.c();
            long v3_12 = p32.d();
            long v8_7 = p32.a();
            if (v8_7 == 0) {
                v8_7 = new com.yunke.tts.ITTSClient$TTSConfig(v17_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2046, 0);
            }
            v9_5 = v17_1;
            v10_3 = this.b.j(v1_10.e(), v9_5, v3_12, v8_7);
            long v11_5 = this.b;
            v15.L$0 = this;
            v15.L$1 = v1_10;
            v15.L$2 = v9_5;
            v15.L$3 = v3_12;
            v15.L$4 = v8_7;
            v15.L$5 = v10_3;
            v15.label = 1;
            long v11_6 = v11_5.l(v10_3, v15);
            if (v11_6 != v2_2) {
                v11_0 = v1_10;
                v1_4 = v11_6;
                v8_8 = v3_12;
                v3_2 = v8_7;
                Object v1_11 = ((com.yunke.tts.db.table.TTSCacheEntity) v1_4);
                if (v1_11 == null) {
                    v6_0 = v8_8;
                    v7_4 = v9_5;
                    v8_2 = v0_0;
                    v0_1 = v10_3;
                    Object v1_5 = v8_2.a;
                    com.yunke.tts.TTSSynthesisScheduler$c v9_2 = v11_0.e();
                    v15.L$0 = v8_2;
                    v15.L$1 = v11_0;
                    v15.L$2 = v7_4;
                    v15.L$3 = v6_0;
                    v15.L$4 = v3_2;
                    v15.L$5 = v0_1;
                    v15.label = 3;
                    v1_4 = v1_5.a(v9_2, v3_2, v15);
                    if (v1_4 != v2_2) {
                        v7_6 = v6_0;
                        v6_2 = v7_4;
                        v5_1 = v3_2;
                        v3_3 = v11_0;
                        Object v1_6 = ((com.yunke.tts.ITTSClient$a) v1_4);
                        long v8_4 = v8_2.b;
                        com.yunke.tts.TTSSynthesisScheduler$c v9_3 = v5_1;
                        com.yunke.tts.TextSegmenter$b v5_4 = v3_3.e();
                        String v10_0 = v8_4;
                        long v8_5 = v1_6.b();
                        long v11_1 = v9_3;
                        com.yunke.tts.TTSSynthesisScheduler$c v9_4 = v1_6.a();
                        String v13_1 = v10_0;
                        String v10_1 = v11_1.getFormat();
                        long v11_3 = v1_6.c();
                        int v14_0 = v13_1;
                        String v13_2 = v1_6.d();
                        v15.L$0 = v3_3;
                        v15.L$1 = v0_1;
                        v15.L$2 = v1_6;
                        v15.L$3 = 0;
                        v15.L$4 = 0;
                        v15.L$5 = 0;
                        v15.label = 4;
                        long v4_4 = v0_1;
                        if (com.yunke.tts.TTSCacheManager.u(v14_0, v4_4, v5_4, v6_2, v7_6, v8_5, v9_4, v10_1, v11_3, v13_2, 0, v15, 512, 0) != v2_2) {
                            v3_9 = v3_3;
                            v0_5 = v1_6;
                            v8_6 = v4_4;
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    Object v1_12 = v0_0.j(v11_0.d(), v1_11, v10_3);
                    if (v1_12.a().length != 0) {
                        v7_0 = 0;
                    }
                    if (v7_0 != null) {
                        String v7_2 = new StringBuilder();
                        v7_2.append("缓存音频数据为空，重新合成: ");
                        v7_2.append(v10_3);
                        Object[] v12_3 = new Object[0];
                        timber.log.Timber.a.r(v7_2.toString(), v12_3);
                        Object v1_2 = v0_0.b;
                        v15.L$0 = v0_0;
                        v15.L$1 = v11_0;
                        v15.L$2 = v9_5;
                        v15.L$3 = v8_8;
                        v15.L$4 = v3_2;
                        v15.L$5 = v10_3;
                        v15.label = 2;
                        if (v1_2.s(v10_3, v15) != v2_2) {
                            v6_0 = v8_8;
                            v7_4 = v9_5;
                            v8_0 = v11_0;
                            v9_0 = v0_0;
                            v0_1 = v10_3;
                            v11_0 = v8_0;
                            v8_2 = v9_0;
                        }
                    } else {
                        return v1_12;
                    }
                }
            }
        } else {
            if (v3_6 == 1) {
                String v0_10 = ((String) v15.L$5);
                v3_2 = ((com.yunke.tts.ITTSClient$TTSConfig) v15.L$4);
                v8_8 = ((String) v15.L$3);
                v9_5 = ((String) v15.L$2);
                String v10_5 = ((com.yunke.tts.TextSegmenter$b) v15.L$1);
                long v11_8 = ((com.yunke.tts.TTSSynthesisScheduler) v15.L$0);
                kotlin.e.b(v1_4);
                v10_3 = v0_10;
                v0_0 = v11_8;
                v11_0 = v10_5;
            } else {
                if (v3_6 == 2) {
                    v0_1 = ((String) v15.L$5);
                    v3_2 = ((com.yunke.tts.ITTSClient$TTSConfig) v15.L$4);
                    v6_0 = ((String) v15.L$3);
                    v7_4 = ((String) v15.L$2);
                    v8_0 = ((com.yunke.tts.TextSegmenter$b) v15.L$1);
                    v9_0 = ((com.yunke.tts.TTSSynthesisScheduler) v15.L$0);
                    kotlin.e.b(v1_4);
                } else {
                    if (v3_6 == 3) {
                        v0_1 = ((String) v15.L$5);
                        long v3_5 = ((com.yunke.tts.ITTSClient$TTSConfig) v15.L$4);
                        com.yunke.tts.TextSegmenter$b v5_3 = ((String) v15.L$3);
                        v6_2 = ((String) v15.L$2);
                        String v7_8 = ((com.yunke.tts.TextSegmenter$b) v15.L$1);
                        v8_2 = ((com.yunke.tts.TTSSynthesisScheduler) v15.L$0);
                        kotlin.e.b(v1_4);
                        v5_1 = v3_5;
                        v3_3 = v7_8;
                        v7_6 = v5_3;
                    } else {
                        if (v3_6 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_5 = ((com.yunke.tts.ITTSClient$a) v15.L$2);
                            String v2_5 = ((String) v15.L$1);
                            v3_9 = ((com.yunke.tts.TextSegmenter$b) v15.L$0);
                            kotlin.e.b(v1_4);
                            v8_6 = v2_5;
                        }
                    }
                }
            }
        }
        return new com.yunke.tts.TTSSynthesisScheduler$c(v3_9.d(), v0_5.a(), v0_5.c(), v0_5.e(), 0, v8_6);
    }

    public final void r(java.util.List p10, int p11, String p12, String p13, com.yunke.tts.ITTSClient$TTSConfig p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "segments");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "speakerVersion");
        int v0_1 = kotlin.ranges.a.h((this.d + p11), p10.size());
        int v1_0 = p11;
        while (v1_0 < v0_1) {
            java.util.ArrayList v7;
            boolean v8;
            java.util.Iterator v6;
            com.yunke.tts.TextSegmenter$b v4_1 = ((com.yunke.tts.TextSegmenter$b) p10.get(v1_0));
            if ((!this.f.containsKey(v4_1.d())) && (!this.e.containsKey(v4_1.d()))) {
                v6 = p12;
                v7 = p13;
                v8 = p14;
                this.n(new com.yunke.tts.TTSSynthesisScheduler$b(v4_1, (v1_0 - p11), p12, p13, p14));
            } else {
                v6 = p12;
                v7 = p13;
                v8 = p14;
            }
            v1_0++;
            p12 = v6;
            p13 = v7;
            p14 = v8;
        }
        java.util.concurrent.ConcurrentHashMap v12_2 = this.f.keySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_2, "<get-keys>(...)");
        java.util.ArrayList v13_3 = new java.util.ArrayList();
        java.util.concurrent.ConcurrentHashMap v12_3 = v12_2.iterator();
        while(true) {
            int v0_3 = 0;
            if (!v12_3.hasNext()) {
                break;
            }
            Object v14_2 = v12_3.next();
            int v1_2 = ((String) v14_2);
            java.util.Iterator v2_0 = p10.iterator();
            while (v2_0.hasNext()) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.tts.TextSegmenter$b) v2_0.next()).d(), v1_2)) {
                    v0_3++;
                }
                if (v0_3 < (p11 - 1)) {
                    v13_3.add(v14_2);
                }
                int v10_1 = v13_3.size();
                while (v0_3 < v10_1) {
                    String v11_1 = v13_3.get(v0_3);
                    v0_3++;
                    this.f.remove(((String) v11_1));
                }
                return;
            }
            v0_3 = -1;
        }
    }

    public final Object s(String p24, String p25, String p26, com.yunke.tts.ITTSClient$TTSConfig p27, kotlin.coroutines.c p28)
    {
        Object v3_1;
        int v1_0 = p24;
        if (!(p28 instanceof com.yunke.tts.TTSSynthesisScheduler$urgentSynthesize$1)) {
            v3_1 = new com.yunke.tts.TTSSynthesisScheduler$urgentSynthesize$1(this, p28);
        } else {
            v3_1 = ((com.yunke.tts.TTSSynthesisScheduler$urgentSynthesize$1) p28);
            int v4_9 = ((com.yunke.tts.TTSSynthesisScheduler$urgentSynthesize$1) p28).label;
            if ((v4_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSSynthesisScheduler$urgentSynthesize$1) p28).label = (v4_9 - -2147483648);
            }
        }
        StringBuilder v21_0;
        com.yunke.tts.TTSSynthesisScheduler$c v10_2;
        int v19_0;
        Object v6_6;
        int v5_6;
        com.yunke.tts.ITTSClient$TTSConfig v13_2;
        int v18;
        int v4_0;
        int v7_4;
        Object v3_6;
        com.yunke.tts.TTSSynthesisScheduler$c v15_0;
        int v7_0;
        int v22_1;
        StringBuilder v2_10;
        long v0_5;
        StringBuilder v2_0 = v3_1;
        Object v3_2 = v2_0.result;
        int v4_5 = kotlin.coroutines.intrinsics.a.e();
        int v5_3 = v2_0.label;
        if (v5_3 == 0) {
            int v20_3;
            StringBuilder v21_2;
            kotlin.e.b(v3_2);
            if (p27 != 0) {
                v3_6 = p25;
                v20_3 = v2_0;
                v21_2 = v4_5;
                v22_1 = "urgent_";
                v2_10 = p27;
            } else {
                v18 = 1;
                v20_3 = v2_0;
                v22_1 = "urgent_";
                v21_2 = v4_5;
                v3_6 = p25;
                v2_10 = new com.yunke.tts.ITTSClient$TTSConfig(p25, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2046, 0);
            }
            v5_6 = p26;
            int v4_8 = this.b.j(p24, v3_6, p26, v2_10);
            Object v6_5 = this.b;
            v7_4 = v20_3;
            v7_4.L$0 = this;
            v7_4.L$1 = p24;
            v7_4.L$2 = v3_6;
            v7_4.L$3 = p26;
            v7_4.L$4 = v2_10;
            v7_4.L$5 = v4_8;
            v7_4.label = 1;
            v6_6 = v6_5.l(v4_8, v7_4);
            v13_2 = v21_2;
            if (v6_6 != v13_2) {
                v10_2 = this;
                v0_5 = v4_8;
                Object v6_0 = ((com.yunke.tts.db.table.TTSCacheEntity) v6_6);
                if (v6_0 == null) {
                    v4_0 = v22_1;
                    Object v6_1 = v10_2.a;
                    v7_4.L$0 = v10_2;
                    v7_4.L$1 = v1_0;
                    v7_4.L$2 = v3_6;
                    v7_4.L$3 = v5_6;
                    v7_4.L$4 = v2_10;
                    v7_4.L$5 = v0_5;
                    v7_4.label = 2;
                    Object v6_2 = v6_1.a(v1_0, v2_10, v7_4);
                    if (v6_2 != v13_2) {
                        v7_0 = v1_0;
                        v21_0 = v2_10;
                        v18 = v3_6;
                        v19_0 = v5_6;
                        v3_2 = v6_2;
                        v15_0 = v10_2;
                    } else {
                        return v13_2;
                    }
                } else {
                    int v1_1 = System.currentTimeMillis();
                    Object v3_4 = new StringBuilder();
                    v3_4.append(v22_1);
                    v3_4.append(v1_1);
                    return v10_2.j(v3_4.toString(), v6_0, v0_5);
                }
            }
        } else {
            if (v5_3 == 1) {
                v0_5 = ((String) v2_0.L$5);
                int v1_11 = ((com.yunke.tts.ITTSClient$TTSConfig) v2_0.L$4);
                v5_6 = ((String) v2_0.L$3);
                int v8_3 = ((String) v2_0.L$2);
                int v9_3 = ((String) v2_0.L$1);
                v10_2 = ((com.yunke.tts.TTSSynthesisScheduler) v2_0.L$0);
                kotlin.e.b(v3_2);
                v7_4 = v2_0;
                v13_2 = v4_5;
                v22_1 = "urgent_";
                v2_10 = v1_11;
                v6_6 = v3_2;
                v3_6 = v8_3;
                v1_0 = v9_3;
            } else {
                if (v5_3 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_5 = ((String) v2_0.L$5);
                    int v1_5 = ((com.yunke.tts.ITTSClient$TTSConfig) v2_0.L$4);
                    int v4_4 = ((String) v2_0.L$3);
                    int v5_1 = ((String) v2_0.L$2);
                    v7_0 = ((String) v2_0.L$1);
                    StringBuilder v2_2 = ((com.yunke.tts.TTSSynthesisScheduler) v2_0.L$0);
                    kotlin.e.b(v3_2);
                    v21_0 = v1_5;
                    v15_0 = v2_2;
                    v19_0 = v4_4;
                    v18 = v5_1;
                    v4_0 = "urgent_";
                }
            }
        }
        byte[] v16_0 = v0_5;
        int v20_1 = ((com.yunke.tts.ITTSClient$a) v3_2);
        int v1_7 = new StringBuilder();
        v1_7.append("插播合成：");
        v1_7.append(v7_0);
        StringBuilder v2_5 = new Object[0];
        timber.log.Timber.a.a(v1_7.toString(), v2_5);
        kotlinx.coroutines.g.b(v15_0.c, 0, 0, new com.yunke.tts.TTSSynthesisScheduler$urgentSynthesize$2(v15_0, v16_0, v7_0, v18, v19_0, v20_1, v21_0, 0), 3, 0);
        long v0_8 = System.currentTimeMillis();
        StringBuilder v2_8 = new StringBuilder();
        v2_8.append(v4_0);
        v2_8.append(v0_8);
        return new com.yunke.tts.TTSSynthesisScheduler$c(v2_8.toString(), v20_1.a(), v20_1.c(), v20_1.e(), 0, v16_0);
    }
}
