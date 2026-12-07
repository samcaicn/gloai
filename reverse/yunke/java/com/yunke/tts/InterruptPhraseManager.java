package com.yunke.tts;
public final class InterruptPhraseManager {
    public static final com.yunke.tts.InterruptPhraseManager$Companion Companion;
    public final android.content.Context a;
    public final com.yunke.tts.TTSCacheManager b;
    public final kotlinx.coroutines.m0 c;
    public final java.util.List d;
    public final java.util.List e;
    public final com.yunke.tts.db.TTSPhraseDatabase f;
    public final com.yunke.tts.db.dao.TTSPhraseDao g;
    public boolean h;

    static InterruptPhraseManager()
    {
        com.yunke.tts.InterruptPhraseManager.Companion = new com.yunke.tts.InterruptPhraseManager$Companion(0);
        return;
    }

    public InterruptPhraseManager(android.content.Context p13, com.yunke.tts.TTSCacheManager p14, kotlinx.coroutines.m0 p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "cacheManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "scope");
        this.a = p13;
        this.b = p14;
        this.c = p15;
        com.yunke.tts.InterruptPhraseManager$a v1_1 = new com.yunke.tts.InterruptPhraseManager$a("感谢{userName}的提问，", "感谢提问", 200);
        new com.yunke.tts.InterruptPhraseManager$a("好的，我来回答一下这个问题，", "回答问题", 200);
        new com.yunke.tts.InterruptPhraseManager$a("稍等一下，", "稍等", 100);
        new com.yunke.tts.InterruptPhraseManager$a("欢迎{userName}来到直播间，", "欢迎用户", 200);
        new com.yunke.tts.InterruptPhraseManager$a("收到，", "收到", 100);
        new com.yunke.tts.InterruptPhraseManager$a("这个问题问得好，", "好问题", 200);
        new com.yunke.tts.InterruptPhraseManager$a("好的，", "好的", 100);
        this.d = kotlin.collections.o.m(new com.yunke.tts.InterruptPhraseManager$a[] {v1_1, new com.yunke.tts.InterruptPhraseManager$a("没问题，", "没问题", 100)}));
        com.yunke.tts.InterruptPhraseManager$a v0_9 = new com.yunke.tts.InterruptPhraseManager$a("好，我们继续。", "继续剧本", 300);
        new com.yunke.tts.InterruptPhraseManager$a("回到刚才的内容。", "回到内容", 300);
        new com.yunke.tts.InterruptPhraseManager$a("接下来我们继续说。", "继续说", 300);
        new com.yunke.tts.InterruptPhraseManager$a("谢谢大家的关注。", "感谢关注", 200);
        new com.yunke.tts.InterruptPhraseManager$a("希望对你有帮助。", "有帮助", 200);
        new com.yunke.tts.InterruptPhraseManager$a("好的，继续。", "继续", 200);
        this.e = kotlin.collections.o.m(new com.yunke.tts.InterruptPhraseManager$a[] {v0_9, new com.yunke.tts.InterruptPhraseManager$a("言归正传。", "言归正传", 300)}));
        com.yunke.tts.db.dao.TTSPhraseDao v13_1 = com.yunke.tts.db.TTSPhraseDatabase.Companion.get(p13);
        this.f = v13_1;
        this.g = v13_1.c();
        return;
    }

    public static synthetic Object E(com.yunke.tts.InterruptPhraseManager p6, String p7, String p8, com.yunke.tts.ITTSClient p9, com.yunke.tts.ITTSClient$TTSConfig p10, kotlin.coroutines.c p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        return p6.D(p7, p8, p9, p10, p11);
    }

    public static final synthetic com.yunke.tts.db.dao.TTSPhraseDao a(com.yunke.tts.InterruptPhraseManager p0)
    {
        return p0.g;
    }

    public static final synthetic java.util.List b(com.yunke.tts.InterruptPhraseManager p0)
    {
        return p0.d;
    }

    public static final synthetic java.util.List c(com.yunke.tts.InterruptPhraseManager p0)
    {
        return p0.e;
    }

    public static final synthetic void d(com.yunke.tts.InterruptPhraseManager p0, boolean p1)
    {
        p0.h = p1;
        return;
    }

    public static synthetic Object f(com.yunke.tts.InterruptPhraseManager p6, String p7, String p8, long p9, kotlin.coroutines.c p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        if ((p12 & 4) != 0) {
            p9 = 300;
        }
        return p6.e(p7, p8, p9, p11);
    }

    public static synthetic Object h(com.yunke.tts.InterruptPhraseManager p6, String p7, String p8, long p9, kotlin.coroutines.c p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        if ((p12 & 4) != 0) {
            p9 = 300;
        }
        return p6.g(p7, p8, p9, p11);
    }

    public static synthetic com.yunke.tts.e j(com.yunke.tts.InterruptPhraseManager p6, com.yunke.tts.PrefixType p7, String p8, java.util.Map p9, long p10, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        if ((p12 & 4) != 0) {
            p9 = kotlin.collections.e0.h();
        }
        if ((p12 & 8) != 0) {
            p10 = 300;
        }
        return p6.i(p7, p8, p9, p10);
    }

    public static synthetic com.yunke.tts.f m(com.yunke.tts.InterruptPhraseManager p6, com.yunke.tts.SuffixType p7, String p8, java.util.Map p9, long p10, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        if ((p12 & 4) != 0) {
            p9 = kotlin.collections.e0.h();
        }
        if ((p12 & 8) != 0) {
            p10 = 300;
        }
        return p6.l(p7, p8, p9, p10);
    }

    public final Object A(long p31, String p33, String p34, Long p35, kotlin.coroutines.c p36)
    {
        com.yunke.tts.InterruptPhraseManager$updatePrefix$1 v4_1;
        if (!(p36 instanceof com.yunke.tts.InterruptPhraseManager$updatePrefix$1)) {
            v4_1 = new com.yunke.tts.InterruptPhraseManager$updatePrefix$1(this, p36);
        } else {
            v4_1 = ((com.yunke.tts.InterruptPhraseManager$updatePrefix$1) p36);
            Object v5_2 = ((com.yunke.tts.InterruptPhraseManager$updatePrefix$1) p36).label;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$updatePrefix$1) p36).label = (v5_2 - -2147483648);
            }
        }
        String v9_1;
        long v10_1;
        Object v0_9;
        com.yunke.tts.db.table.TTSPhraseEntity v2_1;
        int v6_2;
        com.yunke.tts.db.dao.TTSPhraseDao v3_0 = v4_1.result;
        Object v5_1 = kotlin.coroutines.intrinsics.a.e();
        int v6_0 = v4_1.label;
        if (v6_0 == 0) {
            kotlin.e.b(v3_0);
            com.yunke.tts.db.dao.TTSPhraseDao v3_2 = this.g;
            v4_1.L$0 = this;
            v4_1.L$1 = p33;
            v4_1.L$2 = p34;
            v4_1.L$3 = p35;
            v4_1.J$0 = p31;
            v4_1.label = 1;
            v3_0 = v3_2.findById(p31, v4_1);
            if (v3_0 != v5_1) {
                v10_1 = this;
                v0_9 = p31;
                v2_1 = p35;
                v9_1 = p33;
                v6_2 = p34;
                com.yunke.tts.db.table.TTSPhraseEntity v11_1 = ((com.yunke.tts.db.table.TTSPhraseEntity) v3_0);
                if (v11_1 != null) {
                    if ((!v11_1.n()) || ((v9_1 == null) || (kotlin.jvm.internal.Intrinsics.areEqual(v9_1, v11_1.j())))) {
                        if (v9_1 == null) {
                            v9_1 = v11_1.j();
                        }
                        String v15 = v9_1;
                        if (v6_2 == 0) {
                            v6_2 = v11_1.d();
                        }
                        com.yunke.tts.db.table.TTSPhraseEntity v2_3;
                        String v16 = v6_2;
                        if (v2_1 == null) {
                            v2_3 = v11_1.g();
                        } else {
                            v2_3 = v2_1.longValue();
                        }
                        com.yunke.tts.db.table.TTSPhraseEntity v2_4 = com.yunke.tts.db.table.TTSPhraseEntity.b(v11_1, 0, 0, v15, v16, 0, 0, 0, 0, v2_3, 0, System.currentTimeMillis(), 755, 0);
                        com.yunke.tts.db.dao.TTSPhraseDao v3_4 = v10_1.g;
                        v4_1.L$0 = 0;
                        v4_1.L$1 = 0;
                        v4_1.L$2 = 0;
                        v4_1.L$3 = 0;
                        v4_1.J$0 = v0_9;
                        v4_1.label = 2;
                        if (v3_4.update(v2_4, v4_1) == v5_1) {
                            return v5_1;
                        }
                    } else {
                        com.yunke.tts.db.table.TTSPhraseEntity v2_0 = new Object[0];
                        timber.log.Timber.a.v("InterruptPhraseManager").r("Cannot modify preset phrase text", v2_0);
                        return d4.a.a(0);
                    }
                } else {
                    return d4.a.a(0);
                }
            }
        } else {
            if (v6_0 == 1) {
                v0_9 = v4_1.J$0;
                v2_1 = ((Long) v4_1.L$3);
                v6_2 = ((String) v4_1.L$2);
                v9_1 = ((String) v4_1.L$1);
                v10_1 = ((com.yunke.tts.InterruptPhraseManager) v4_1.L$0);
                kotlin.e.b(v3_0);
            } else {
                if (v6_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(v3_0);
                }
            }
        }
        return d4.a.a(1);
    }

    public final Object B(java.util.List p14, kotlin.coroutines.c p15)
    {
        int v0_2;
        if (!(p15 instanceof com.yunke.tts.InterruptPhraseManager$updateSortOrders$1)) {
            v0_2 = new com.yunke.tts.InterruptPhraseManager$updateSortOrders$1(this, p15);
        } else {
            v0_2 = ((com.yunke.tts.InterruptPhraseManager$updateSortOrders$1) p15);
            Object v1_2 = ((com.yunke.tts.InterruptPhraseManager$updateSortOrders$1) p15).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$updateSortOrders$1) p15).label = (v1_2 - -2147483648);
            }
        }
        String v14_1;
        com.yunke.tts.InterruptPhraseManager$updateSortOrders$1 v10;
        int v7;
        Object v15_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.InterruptPhraseManager v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v15_1);
            v14_1 = p14.iterator();
            v7 = 0;
            v10 = v0_2;
        } else {
            if (v2_0 != 1) {
                kotlin.l v13_1 = new IllegalStateException;
                v13_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v13_1;
            } else {
                kotlin.l v13_2 = v0_2.I$0;
                v14_1 = ((java.util.Iterator) v0_2.L$1);
                com.yunke.tts.InterruptPhraseManager v2_2 = ((com.yunke.tts.InterruptPhraseManager) v0_2.L$0);
                kotlin.e.b(v15_1);
                v7 = v13_2;
                v10 = v0_2;
                this = v2_2;
            }
        }
        while (v14_1.hasNext()) {
            Object v15_4 = v14_1.next();
            int v0_3 = (v7 + 1);
            if (v7 < 0) {
                kotlin.collections.o.s();
            }
            long v5 = ((Number) v15_4).longValue();
            com.yunke.tts.db.dao.TTSPhraseDao v4 = this.g;
            v10.L$0 = this;
            v10.L$1 = v14_1;
            v10.I$0 = v0_3;
            v10.label = 1;
            if (com.yunke.tts.db.dao.TTSPhraseDao$a.c(v4, v5, v7, 0, v10, 4, 0) != v1_1) {
                v7 = v0_3;
            } else {
                return v1_1;
            }
        }
        return kotlin.l.a;
    }

    public final Object C(long p33, String p35, String p36, Long p37, kotlin.coroutines.c p38)
    {
        String v4_1;
        if (!(p38 instanceof com.yunke.tts.InterruptPhraseManager$updateSuffix$1)) {
            v4_1 = new com.yunke.tts.InterruptPhraseManager$updateSuffix$1(this, p38);
        } else {
            v4_1 = ((com.yunke.tts.InterruptPhraseManager$updateSuffix$1) p38);
            Object v5_2 = ((com.yunke.tts.InterruptPhraseManager$updateSuffix$1) p38).label;
            if ((v5_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$updateSuffix$1) p38).label = (v5_2 - -2147483648);
            }
        }
        long v12_1;
        int v6_2;
        String v11_1;
        Boolean v0_7;
        Object v2_4;
        com.yunke.tts.db.dao.TTSPhraseDao v3_2 = v4_1.result;
        Object v5_1 = kotlin.coroutines.intrinsics.a.e();
        int v6_0 = v4_1.label;
        if (v6_0 == 0) {
            kotlin.e.b(v3_2);
            com.yunke.tts.db.dao.TTSPhraseDao v3_4 = this.g;
            v4_1.L$0 = this;
            v4_1.L$1 = p35;
            v4_1.L$2 = p36;
            v4_1.L$3 = p37;
            v4_1.J$0 = p33;
            v4_1.label = 1;
            v3_2 = v3_4.findById(p33, v4_1);
            if (v3_2 != v5_1) {
                v12_1 = this;
                v0_7 = p33;
                v2_4 = p37;
                v11_1 = p35;
                v6_2 = p36;
                com.yunke.tts.db.table.TTSPhraseEntity v13_1 = ((com.yunke.tts.db.table.TTSPhraseEntity) v3_2);
                if (v13_1 != null) {
                    if ((!v13_1.n()) || ((v11_1 == null) || (kotlin.jvm.internal.Intrinsics.areEqual(v11_1, v13_1.j())))) {
                        if (v11_1 == null) {
                            v11_1 = v13_1.j();
                        }
                        String v17 = v11_1;
                        if (v6_2 == 0) {
                            v6_2 = v13_1.d();
                        }
                        Object v2_6;
                        String v18 = v6_2;
                        if (v2_4 == null) {
                            v2_6 = v13_1.g();
                        } else {
                            v2_6 = v2_4.longValue();
                        }
                        Object v2_7 = com.yunke.tts.db.table.TTSPhraseEntity.b(v13_1, 0, 0, v17, v18, 0, 0, 0, 0, v2_6, 0, System.currentTimeMillis(), 755, 0);
                        com.yunke.tts.db.dao.TTSPhraseDao v3_8 = v12_1.g;
                        v4_1.L$0 = 0;
                        v4_1.L$1 = 0;
                        v4_1.L$2 = 0;
                        v4_1.L$3 = 0;
                        v4_1.J$0 = v0_7;
                        v4_1.label = 2;
                        if (v3_8.update(v2_7, v4_1) == v5_1) {
                            return v5_1;
                        }
                    } else {
                        Object v2_1 = new Object[0];
                        timber.log.Timber.a.v("InterruptPhraseManager").r("Cannot modify preset phrase text", v2_1);
                        return d4.a.a(0);
                    }
                } else {
                    return d4.a.a(0);
                }
            }
        } else {
            if (v6_0 == 1) {
                v0_7 = v4_1.J$0;
                v2_4 = ((Long) v4_1.L$3);
                v6_2 = ((String) v4_1.L$2);
                v11_1 = ((String) v4_1.L$1);
                v12_1 = ((com.yunke.tts.InterruptPhraseManager) v4_1.L$0);
                kotlin.e.b(v3_2);
            } else {
                if (v6_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_7 = v4_1.J$0;
                    kotlin.e.b(v3_2);
                }
            }
        }
        Object v2_3 = timber.log.Timber.a.v("InterruptPhraseManager");
        com.yunke.tts.db.dao.TTSPhraseDao v3_1 = new StringBuilder();
        v3_1.append("Updated suffix: id=");
        v3_1.append(v0_7);
        String v1_3 = new Object[0];
        v2_3.a(v3_1.toString(), v1_3);
        return d4.a.a(1);
    }

    public final Object D(String p18, String p19, com.yunke.tts.ITTSClient p20, com.yunke.tts.ITTSClient$TTSConfig p21, kotlin.coroutines.c p22)
    {
        Object[] v2_1;
        timber.log.Timber$b v0_0 = this;
        if (!(p22 instanceof com.yunke.tts.InterruptPhraseManager$warmupCommonPhrases$1)) {
            v2_1 = new com.yunke.tts.InterruptPhraseManager$warmupCommonPhrases$1(this, p22);
        } else {
            v2_1 = ((com.yunke.tts.InterruptPhraseManager$warmupCommonPhrases$1) p22);
            com.yunke.tts.TTSCacheManager v3_11 = ((com.yunke.tts.InterruptPhraseManager$warmupCommonPhrases$1) p22).label;
            if ((v3_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$warmupCommonPhrases$1) p22).label = (v3_11 - -2147483648);
            }
        }
        String v5_0;
        com.yunke.tts.TTSCacheManager v3_8;
        timber.log.Timber$b v1_9;
        int v8_4;
        timber.log.Timber$b v0_1;
        com.yunke.tts.ITTSClient v7_1;
        com.yunke.tts.InterruptPhraseManager v9_6;
        com.yunke.tts.TTSCacheManager v3_0;
        int v8_1;
        timber.log.Timber$b v0_7;
        timber.log.Timber$b v1_2;
        com.yunke.tts.InterruptPhraseManager v9_3;
        timber.log.Timber$b v0_17;
        String v6_1;
        com.yunke.tts.InterruptPhraseManager v9_0;
        com.yunke.tts.TTSCacheManager v3_12;
        com.yunke.tts.InterruptPhraseManager$warmupCommonPhrases$1 v10 = v2_1;
        timber.log.Timber$b v1_3 = v10.result;
        Object[] v2_2 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.TTSCacheManager v3_5 = v10.label;
        if (v3_5 == null) {
            kotlin.e.b(v1_3);
            int v8_3 = new Object[0];
            timber.log.Timber.a.v("InterruptPhraseManager").a("Warming up common phrases...", v8_3);
            v10.L$0 = this;
            v1_9 = p18;
            v10.L$1 = p18;
            v3_8 = p19;
            v10.L$2 = p19;
            v8_4 = p20;
            v10.L$3 = p20;
            v9_3 = p21;
            v10.L$4 = p21;
            v10.label = 1;
            if (this.x(v10) != v2_2) {
                com.yunke.tts.ITTSClient v7_8 = new java.util.ArrayList();
                int v11_11 = v0_0.g;
                v10.L$0 = v0_0;
                v10.L$1 = v1_9;
                v10.L$2 = v3_8;
                v10.L$3 = v8_4;
                v10.L$4 = v9_3;
                v10.L$5 = v7_8;
                v10.label = 2;
                String v6_4 = v11_11.getAllPrefixes(v10);
                if (v6_4 != v2_2) {
                    v9_6 = v0_0;
                    v0_17 = v7_8;
                    v7_1 = v3_8;
                    v3_12 = v9_3;
                    v8_1 = v1_9;
                    v1_3 = v6_4;
                    v6_1 = v8_4;
                    timber.log.Timber$b v1_1 = ((java.util.List) v1_3);
                    int v11_0 = v9_6.g;
                    v10.L$0 = v9_6;
                    v10.L$1 = v8_1;
                    v10.L$2 = v7_1;
                    v10.L$3 = v6_1;
                    v10.L$4 = v3_12;
                    v10.L$5 = v0_17;
                    v10.L$6 = v1_1;
                    v10.label = 3;
                    v5_0 = v11_0.getAllSuffixes(v10);
                    if (v5_0 != v2_2) {
                        v1_2 = v0_17;
                        v0_1 = v1_1;
                        v9_0 = v3_12;
                        v3_0 = v9_6;
                        com.yunke.tts.ITTSClient v7_2 = v6_1;
                        String v6_2 = v7_1;
                        String v5_3 = ((java.util.List) v5_0);
                        timber.log.Timber$b v0_3 = v0_1.iterator();
                        while (v0_3.hasNext()) {
                            int v11_10 = kotlin.text.StringsKt__StringsKt.T0(new kotlin.text.Regex("\\{\\w+\\}").replace(((com.yunke.tts.db.table.TTSPhraseEntity) v0_3.next()).j(), "")).toString();
                            if (!kotlin.text.StringsKt__StringsKt.W(v11_10)) {
                                v1_2.add(v11_10);
                            }
                        }
                        timber.log.Timber$b v0_4 = v5_3.iterator();
                        while (v0_4.hasNext()) {
                            String v5_8 = ((com.yunke.tts.db.table.TTSPhraseEntity) v0_4.next());
                            if (!kotlin.text.StringsKt__StringsKt.W(v5_8.j())) {
                                v1_2.add(v5_8.j());
                            }
                        }
                        com.yunke.tts.TTSCacheManager v3_4 = v3_0.b;
                        timber.log.Timber$b v0_5 = kotlin.collections.CollectionsKt___CollectionsKt.U(v1_2);
                        v10.L$0 = v1_2;
                        v10.L$1 = 0;
                        v10.L$2 = 0;
                        v10.L$3 = 0;
                        v10.L$4 = 0;
                        v10.L$5 = 0;
                        v10.L$6 = 0;
                        v10.label = 4;
                        if (com.yunke.tts.TTSCacheManager.x(v3_4, v0_5, v8_1, v6_2, v7_2, 0, v9_0, v10, 16, 0) != v2_2) {
                            v0_7 = v1_2;
                        } else {
                            return v2_2;
                        }
                    }
                }
            }
        } else {
            if (v3_5 == 1) {
                timber.log.Timber$b v0_16 = ((com.yunke.tts.ITTSClient$TTSConfig) v10.L$4);
                com.yunke.tts.TTSCacheManager v3_10 = ((com.yunke.tts.ITTSClient) v10.L$3);
                com.yunke.tts.ITTSClient v7_6 = ((String) v10.L$2);
                int v8_6 = ((String) v10.L$1);
                com.yunke.tts.InterruptPhraseManager v9_5 = ((com.yunke.tts.InterruptPhraseManager) v10.L$0);
                kotlin.e.b(v1_3);
                v9_3 = v0_16;
                v0_0 = v9_5;
                v1_9 = v8_6;
                v8_4 = v3_10;
                v3_8 = v7_6;
            } else {
                if (v3_5 == 2) {
                    v0_17 = ((java.util.List) v10.L$5);
                    v3_12 = ((com.yunke.tts.ITTSClient$TTSConfig) v10.L$4);
                    v6_1 = ((com.yunke.tts.ITTSClient) v10.L$3);
                    v7_1 = ((String) v10.L$2);
                    v8_1 = ((String) v10.L$1);
                    v9_6 = ((com.yunke.tts.InterruptPhraseManager) v10.L$0);
                    kotlin.e.b(v1_3);
                } else {
                    if (v3_5 == 3) {
                        v0_1 = ((java.util.List) v10.L$6);
                        com.yunke.tts.TTSCacheManager v3_3 = ((java.util.List) v10.L$5);
                        String v5_2 = ((com.yunke.tts.ITTSClient$TTSConfig) v10.L$4);
                        v6_1 = ((com.yunke.tts.ITTSClient) v10.L$3);
                        v7_1 = ((String) v10.L$2);
                        v8_1 = ((String) v10.L$1);
                        com.yunke.tts.InterruptPhraseManager v9_2 = ((com.yunke.tts.InterruptPhraseManager) v10.L$0);
                        kotlin.e.b(v1_3);
                        v5_0 = v1_3;
                        v1_2 = v3_3;
                        v3_0 = v9_2;
                        v9_0 = v5_2;
                    } else {
                        if (v3_5 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v0_7 = ((java.util.List) v10.L$0);
                            kotlin.e.b(v1_3);
                        }
                    }
                }
            }
        }
        timber.log.Timber$b v1_6 = timber.log.Timber.a.v("InterruptPhraseManager");
        timber.log.Timber$b v0_11 = v0_7.size();
        Object[] v2_5 = new StringBuilder();
        v2_5.append("Common phrases warmup completed: ");
        v2_5.append(v0_11);
        v2_5.append(" phrases");
        Object[] v2_6 = new Object[0];
        v1_6.a(v2_5.toString(), v2_6);
        return kotlin.l.a;
    }

    public final Object e(String p37, String p38, long p39, kotlin.coroutines.c p41)
    {
        timber.log.Timber$b v3_1;
        if (!(p41 instanceof com.yunke.tts.InterruptPhraseManager$addPrefix$1)) {
            v3_1 = new com.yunke.tts.InterruptPhraseManager$addPrefix$1(this, p41);
        } else {
            v3_1 = ((com.yunke.tts.InterruptPhraseManager$addPrefix$1) p41);
            Object[] v4_5 = ((com.yunke.tts.InterruptPhraseManager$addPrefix$1) p41).label;
            if ((v4_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$addPrefix$1) p41).label = (v4_5 - -2147483648);
            }
        }
        String v0_10;
        int v5_3;
        String v15_0;
        String v0_2;
        long v10_1;
        com.yunke.tts.db.table.TTSPhraseEntity v16_2;
        String v20;
        Object v2_2 = v3_1.result;
        Object[] v4_4 = kotlin.coroutines.intrinsics.a.e();
        int v5_2 = v3_1.label;
        if (v5_2 == 0) {
            v16_2 = -1;
            kotlin.e.b(v2_2);
            if (!kotlin.text.StringsKt__StringsKt.W(p37)) {
                Object v2_6 = this.g;
                v3_1.L$0 = this;
                v3_1.L$1 = p37;
                v5_3 = p38;
                v3_1.L$2 = p38;
                v3_1.J$0 = p39;
                v3_1.label = 1;
                v2_2 = v2_6.exists("prefix", p37, v3_1);
                if (v2_2 != v4_4) {
                    v15_0 = p37;
                    v10_1 = this;
                    v0_10 = p39;
                    if (!((Boolean) v2_2).booleanValue()) {
                        Object v2_9 = v10_1.g;
                        v3_1.L$0 = v10_1;
                        v3_1.L$1 = v15_0;
                        v3_1.L$2 = v5_3;
                        v3_1.J$0 = v0_10;
                        v3_1.label = 2;
                        v2_2 = v2_9.getMaxSortOrder("prefix", v3_1);
                        if (v2_2 != v4_4) {
                            v20 = v15_0;
                            com.yunke.tts.db.table.TTSPhraseEntity v1_1 = new com.yunke.tts.db.table.TTSPhraseEntity(0, "prefix", v20, v5_3, 0, 1, (((Number) v2_2).intValue() + 1), 0, v0_10, 0, 0, 1665, 0);
                            v0_2 = v20;
                            Object v2_1 = v10_1.g;
                            v3_1.L$0 = v0_2;
                            v3_1.L$1 = 0;
                            v3_1.L$2 = 0;
                            v3_1.label = 3;
                            v2_2 = v2_1.insert(v1_1, v3_1);
                            if (v2_2 == v4_4) {
                                return v4_4;
                            }
                        }
                    } else {
                        String v0_13 = timber.log.Timber.a.v("InterruptPhraseManager");
                        com.yunke.tts.db.table.TTSPhraseEntity v1_4 = kotlin.text.v.d1(v15_0, 20);
                        Object v2_11 = new StringBuilder();
                        v2_11.append("Prefix already exists: ");
                        v2_11.append(v1_4);
                        Object v2_12 = new Object[0];
                        v0_13.r(v2_11.toString(), v2_12);
                        return d4.a.d(v16_2);
                    }
                }
            } else {
                return d4.a.d(-1);
            }
        } else {
            if (v5_2 == 1) {
                v0_10 = v3_1.J$0;
                v5_3 = ((String) v3_1.L$2);
                v15_0 = ((String) v3_1.L$1);
                v16_2 = -1;
                v10_1 = ((com.yunke.tts.InterruptPhraseManager) v3_1.L$0);
                kotlin.e.b(v2_2);
            } else {
                if (v5_2 == 2) {
                    v0_10 = v3_1.J$0;
                    v5_3 = ((String) v3_1.L$2);
                    String v9_2 = ((String) v3_1.L$1);
                    v10_1 = ((com.yunke.tts.InterruptPhraseManager) v3_1.L$0);
                    kotlin.e.b(v2_2);
                    v20 = v9_2;
                } else {
                    if (v5_2 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_2 = ((String) v3_1.L$0);
                        kotlin.e.b(v2_2);
                    }
                }
            }
        }
        com.yunke.tts.db.table.TTSPhraseEntity v1_3 = ((Number) v2_2).longValue();
        timber.log.Timber$b v3_3 = timber.log.Timber.a.v("InterruptPhraseManager");
        String v0_6 = kotlin.text.v.d1(v0_2, 20);
        Object[] v4_2 = new StringBuilder();
        v4_2.append("Added prefix: ");
        v4_2.append(v0_6);
        v4_2.append(", id=");
        v4_2.append(v1_3);
        Object[] v4_3 = new Object[0];
        v3_3.a(v4_2.toString(), v4_3);
        return d4.a.d(v1_3);
    }

    public final Object g(String p37, String p38, long p39, kotlin.coroutines.c p41)
    {
        timber.log.Timber$b v3_1;
        if (!(p41 instanceof com.yunke.tts.InterruptPhraseManager$addSuffix$1)) {
            v3_1 = new com.yunke.tts.InterruptPhraseManager$addSuffix$1(this, p41);
        } else {
            v3_1 = ((com.yunke.tts.InterruptPhraseManager$addSuffix$1) p41);
            Object[] v4_5 = ((com.yunke.tts.InterruptPhraseManager$addSuffix$1) p41).label;
            if ((v4_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$addSuffix$1) p41).label = (v4_5 - -2147483648);
            }
        }
        String v0_2;
        String v20;
        com.yunke.tts.db.table.TTSPhraseEntity v16_2;
        String v15_0;
        long v10_1;
        int v5_3;
        String v0_10;
        Object v2_2 = v3_1.result;
        Object[] v4_4 = kotlin.coroutines.intrinsics.a.e();
        int v5_2 = v3_1.label;
        if (v5_2 == 0) {
            v16_2 = -1;
            kotlin.e.b(v2_2);
            if (!kotlin.text.StringsKt__StringsKt.W(p37)) {
                Object v2_6 = this.g;
                v3_1.L$0 = this;
                v3_1.L$1 = p37;
                v5_3 = p38;
                v3_1.L$2 = p38;
                v3_1.J$0 = p39;
                v3_1.label = 1;
                v2_2 = v2_6.exists("suffix", p37, v3_1);
                if (v2_2 != v4_4) {
                    v15_0 = p37;
                    v10_1 = this;
                    v0_10 = p39;
                    if (!((Boolean) v2_2).booleanValue()) {
                        Object v2_9 = v10_1.g;
                        v3_1.L$0 = v10_1;
                        v3_1.L$1 = v15_0;
                        v3_1.L$2 = v5_3;
                        v3_1.J$0 = v0_10;
                        v3_1.label = 2;
                        v2_2 = v2_9.getMaxSortOrder("suffix", v3_1);
                        if (v2_2 != v4_4) {
                            v20 = v15_0;
                            com.yunke.tts.db.table.TTSPhraseEntity v1_1 = new com.yunke.tts.db.table.TTSPhraseEntity(0, "suffix", v20, v5_3, 0, 1, (((Number) v2_2).intValue() + 1), 0, v0_10, 0, 0, 1665, 0);
                            v0_2 = v20;
                            Object v2_1 = v10_1.g;
                            v3_1.L$0 = v0_2;
                            v3_1.L$1 = 0;
                            v3_1.L$2 = 0;
                            v3_1.label = 3;
                            v2_2 = v2_1.insert(v1_1, v3_1);
                            if (v2_2 == v4_4) {
                                return v4_4;
                            }
                        }
                    } else {
                        String v0_13 = timber.log.Timber.a.v("InterruptPhraseManager");
                        com.yunke.tts.db.table.TTSPhraseEntity v1_4 = kotlin.text.v.d1(v15_0, 20);
                        Object v2_11 = new StringBuilder();
                        v2_11.append("Suffix already exists: ");
                        v2_11.append(v1_4);
                        Object v2_12 = new Object[0];
                        v0_13.r(v2_11.toString(), v2_12);
                        return d4.a.d(v16_2);
                    }
                }
            } else {
                return d4.a.d(-1);
            }
        } else {
            if (v5_2 == 1) {
                v0_10 = v3_1.J$0;
                v5_3 = ((String) v3_1.L$2);
                v15_0 = ((String) v3_1.L$1);
                v16_2 = -1;
                v10_1 = ((com.yunke.tts.InterruptPhraseManager) v3_1.L$0);
                kotlin.e.b(v2_2);
            } else {
                if (v5_2 == 2) {
                    v0_10 = v3_1.J$0;
                    v5_3 = ((String) v3_1.L$2);
                    String v9_2 = ((String) v3_1.L$1);
                    v10_1 = ((com.yunke.tts.InterruptPhraseManager) v3_1.L$0);
                    kotlin.e.b(v2_2);
                    v20 = v9_2;
                } else {
                    if (v5_2 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_2 = ((String) v3_1.L$0);
                        kotlin.e.b(v2_2);
                    }
                }
            }
        }
        com.yunke.tts.db.table.TTSPhraseEntity v1_3 = ((Number) v2_2).longValue();
        timber.log.Timber$b v3_3 = timber.log.Timber.a.v("InterruptPhraseManager");
        String v0_6 = kotlin.text.v.d1(v0_2, 20);
        Object[] v4_2 = new StringBuilder();
        v4_2.append("Added suffix: ");
        v4_2.append(v0_6);
        v4_2.append(", id=");
        v4_2.append(v1_3);
        Object[] v4_3 = new Object[0];
        v3_3.a(v4_2.toString(), v4_3);
        return d4.a.d(v1_3);
    }

    public final com.yunke.tts.e i(com.yunke.tts.PrefixType p2, String p3, java.util.Map p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "variables");
        if (p2 != com.yunke.tts.PrefixType.CUSTOM) {
            p3 = this.r(p2, p4);
        } else {
            if (p3 == null) {
                p3 = "";
            }
        }
        com.yunke.tts.e v1_1 = new com.yunke.tts.e;
        v1_1(p3, p2, p5);
        return v1_1;
    }

    public final Object k(long p10, java.util.Map p12, kotlin.coroutines.c p13)
    {
        long v0_3;
        if (!(p13 instanceof com.yunke.tts.InterruptPhraseManager$createPrefixConfigById$1)) {
            v0_3 = new com.yunke.tts.InterruptPhraseManager$createPrefixConfigById$1(this, p13);
        } else {
            v0_3 = ((com.yunke.tts.InterruptPhraseManager$createPrefixConfigById$1) p13);
            com.yunke.tts.db.dao.TTSPhraseDao v1_3 = ((com.yunke.tts.InterruptPhraseManager$createPrefixConfigById$1) p13).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$createPrefixConfigById$1) p13).label = (v1_3 - -2147483648);
            }
        }
        com.yunke.tts.PrefixType v10_2;
        IllegalStateException v11_0;
        com.yunke.tts.db.table.TTSPhraseEntity v9_3;
        com.yunke.tts.InterruptPhraseManager$createPrefixConfigById$1 v6 = v0_3;
        com.yunke.tts.db.table.TTSPhraseEntity v13_1 = v6.result;
        long v0_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.db.dao.TTSPhraseDao v1_1 = v6.label;
        if (v1_1 == null) {
            kotlin.e.b(v13_1);
            com.yunke.tts.db.table.TTSPhraseEntity v13_2 = this.g;
            v6.L$0 = this;
            v6.L$1 = p12;
            v6.J$0 = p10;
            v6.label = 1;
            v13_1 = v13_2.findById(p10, v6);
            if (v13_1 != v0_1) {
                com.yunke.tts.db.table.TTSPhraseEntity v13_3 = ((com.yunke.tts.db.table.TTSPhraseEntity) v13_1);
                if (v13_3 != null) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v13_3.h(), "prefix")) {
                        com.yunke.tts.db.dao.TTSPhraseDao v1_4 = this.g;
                        v6.L$0 = this;
                        v6.L$1 = p12;
                        v6.L$2 = v13_3;
                        v6.label = 2;
                        if (com.yunke.tts.db.dao.TTSPhraseDao$a.a(v1_4, p10, 0, v6, 2, 0) != v0_1) {
                            v11_0 = this;
                            v10_2 = p12;
                            v9_3 = v13_3;
                        } else {
                            return v0_1;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = v6.J$0;
                p12 = ((java.util.Map) v6.L$1);
                this = ((com.yunke.tts.InterruptPhraseManager) v6.L$0);
                kotlin.e.b(v13_1);
            } else {
                if (v1_1 != 2) {
                    com.yunke.tts.db.table.TTSPhraseEntity v9_4 = new IllegalStateException;
                    v9_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v9_4;
                } else {
                    v9_3 = ((com.yunke.tts.db.table.TTSPhraseEntity) v6.L$2);
                    v10_2 = ((java.util.Map) v6.L$1);
                    v11_0 = ((com.yunke.tts.InterruptPhraseManager) v6.L$0);
                    kotlin.e.b(v13_1);
                }
            }
        }
        return new com.yunke.tts.e(v11_0.y(v9_3.j(), v10_2), com.yunke.tts.PrefixType.CUSTOM, v9_3.g());
    }

    public final com.yunke.tts.f l(com.yunke.tts.SuffixType p4, String p5, java.util.Map p6, long p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "variables");
        int v0_3 = com.yunke.tts.InterruptPhraseManager$b.a[p4.ordinal()];
        if (v0_3 == 1) {
            if (p5 == null) {
                p5 = "";
            }
        } else {
            if (v0_3 == 2) {
            } else {
                p5 = this.s(p4, p6);
            }
        }
        com.yunke.tts.f v3_1 = new com.yunke.tts.f;
        v3_1(p5, p4, p7);
        return v3_1;
    }

    public final Object n(long p10, java.util.Map p12, kotlin.coroutines.c p13)
    {
        long v0_3;
        if (!(p13 instanceof com.yunke.tts.InterruptPhraseManager$createSuffixConfigById$1)) {
            v0_3 = new com.yunke.tts.InterruptPhraseManager$createSuffixConfigById$1(this, p13);
        } else {
            v0_3 = ((com.yunke.tts.InterruptPhraseManager$createSuffixConfigById$1) p13);
            com.yunke.tts.db.dao.TTSPhraseDao v1_3 = ((com.yunke.tts.InterruptPhraseManager$createSuffixConfigById$1) p13).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$createSuffixConfigById$1) p13).label = (v1_3 - -2147483648);
            }
        }
        IllegalStateException v11_0;
        com.yunke.tts.db.table.TTSPhraseEntity v9_3;
        com.yunke.tts.SuffixType v10_2;
        com.yunke.tts.InterruptPhraseManager$createSuffixConfigById$1 v6 = v0_3;
        com.yunke.tts.db.table.TTSPhraseEntity v13_1 = v6.result;
        long v0_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.db.dao.TTSPhraseDao v1_1 = v6.label;
        if (v1_1 == null) {
            kotlin.e.b(v13_1);
            com.yunke.tts.db.table.TTSPhraseEntity v13_2 = this.g;
            v6.L$0 = this;
            v6.L$1 = p12;
            v6.J$0 = p10;
            v6.label = 1;
            v13_1 = v13_2.findById(p10, v6);
            if (v13_1 != v0_1) {
                com.yunke.tts.db.table.TTSPhraseEntity v13_3 = ((com.yunke.tts.db.table.TTSPhraseEntity) v13_1);
                if (v13_3 != null) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v13_3.h(), "suffix")) {
                        com.yunke.tts.db.dao.TTSPhraseDao v1_4 = this.g;
                        v6.L$0 = this;
                        v6.L$1 = p12;
                        v6.L$2 = v13_3;
                        v6.label = 2;
                        if (com.yunke.tts.db.dao.TTSPhraseDao$a.a(v1_4, p10, 0, v6, 2, 0) != v0_1) {
                            v11_0 = this;
                            v10_2 = p12;
                            v9_3 = v13_3;
                        } else {
                            return v0_1;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = v6.J$0;
                p12 = ((java.util.Map) v6.L$1);
                this = ((com.yunke.tts.InterruptPhraseManager) v6.L$0);
                kotlin.e.b(v13_1);
            } else {
                if (v1_1 != 2) {
                    com.yunke.tts.db.table.TTSPhraseEntity v9_4 = new IllegalStateException;
                    v9_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v9_4;
                } else {
                    v9_3 = ((com.yunke.tts.db.table.TTSPhraseEntity) v6.L$2);
                    v10_2 = ((java.util.Map) v6.L$1);
                    v11_0 = ((com.yunke.tts.InterruptPhraseManager) v6.L$0);
                    kotlin.e.b(v13_1);
                }
            }
        }
        return new com.yunke.tts.f(v11_0.y(v9_3.j(), v10_2), com.yunke.tts.SuffixType.CUSTOM, v9_3.g());
    }

    public final Object o(kotlin.coroutines.c p5)
    {
        String v0_2;
        if (!(p5 instanceof com.yunke.tts.InterruptPhraseManager$deleteAllCustomPhrases$1)) {
            v0_2 = new com.yunke.tts.InterruptPhraseManager$deleteAllCustomPhrases$1(this, p5);
        } else {
            v0_2 = ((com.yunke.tts.InterruptPhraseManager$deleteAllCustomPhrases$1) p5);
            Object v1_2 = ((com.yunke.tts.InterruptPhraseManager$deleteAllCustomPhrases$1) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$deleteAllCustomPhrases$1) p5).label = (v1_2 - -2147483648);
            }
        }
        Object[] v5_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v5_1);
            kotlin.l v4_1 = this.g;
            v0_2.label = 1;
            if (v4_1.deleteAllCustom(v0_2) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v4_3 = new IllegalStateException;
                v4_3("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_3;
            } else {
                kotlin.e.b(v5_1);
            }
        }
        Object[] v5_5 = new Object[0];
        timber.log.Timber.a.v("InterruptPhraseManager").a("Deleted all custom phrases", v5_5);
        return kotlin.l.a;
    }

    public final Object p(long p12, kotlin.coroutines.c p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.tts.InterruptPhraseManager$deletePrefix$1)) {
            v0_3 = new com.yunke.tts.InterruptPhraseManager$deletePrefix$1(this, p14);
        } else {
            v0_3 = ((com.yunke.tts.InterruptPhraseManager$deletePrefix$1) p14);
            com.yunke.tts.db.dao.TTSPhraseDao v1_2 = ((com.yunke.tts.InterruptPhraseManager$deletePrefix$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$deletePrefix$1) p14).label = (v1_2 - -2147483648);
            }
        }
        Object[] v11_4;
        com.yunke.tts.InterruptPhraseManager$deletePrefix$1 v7 = v0_3;
        StringBuilder v14_1 = v7.result;
        String v0_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.db.dao.TTSPhraseDao v1_1 = v7.label;
        if (v1_1 == null) {
            kotlin.e.b(v14_1);
            StringBuilder v14_2 = this.g;
            v7.L$0 = this;
            v7.J$0 = p12;
            v7.label = 1;
            v14_1 = v14_2.findById(p12, v7);
            if (v14_1 != v0_1) {
                StringBuilder v14_3 = ((com.yunke.tts.db.table.TTSPhraseEntity) v14_1);
                if (v14_3 != null) {
                    if (!v14_3.n()) {
                        Object[] v11_2 = this.g;
                        v7.L$0 = 0;
                        v7.J$0 = p12;
                        v7.label = 3;
                        if (v11_2.deleteById(p12, v7) != v0_1) {
                            v11_4 = p12;
                        } else {
                            return v0_1;
                        }
                    } else {
                        Object[] v3_1 = new Object[0];
                        timber.log.Timber.a.v("InterruptPhraseManager").r("Cannot delete preset phrase, disabling instead", v3_1);
                        com.yunke.tts.db.dao.TTSPhraseDao v1_4 = this.g;
                        v7.L$0 = 0;
                        v7.label = 2;
                        if (com.yunke.tts.db.dao.TTSPhraseDao$a.b(v1_4, p12, 0, 0, v7, 4, 0) != v0_1) {
                            return d4.a.a(1);
                        }
                    }
                } else {
                    return d4.a.a(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                p12 = v7.J$0;
                this = ((com.yunke.tts.InterruptPhraseManager) v7.L$0);
                kotlin.e.b(v14_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.e.b(v14_1);
                    return d4.a.a(1);
                } else {
                    if (v1_1 != 3) {
                        Object[] v11_8 = new IllegalStateException;
                        v11_8("call to \'resume\' before \'invoke\' with coroutine");
                        throw v11_8;
                    } else {
                        v11_4 = v7.J$0;
                        kotlin.e.b(v14_1);
                    }
                }
            }
        }
        timber.log.Timber$b v13_1 = timber.log.Timber.a.v("InterruptPhraseManager");
        StringBuilder v14_10 = new StringBuilder();
        v14_10.append("Deleted prefix: id=");
        v14_10.append(v11_4);
        Object[] v12_2 = new Object[0];
        v13_1.a(v14_10.toString(), v12_2);
        return d4.a.a(1);
    }

    public final Object q(long p12, kotlin.coroutines.c p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.tts.InterruptPhraseManager$deleteSuffix$1)) {
            v0_3 = new com.yunke.tts.InterruptPhraseManager$deleteSuffix$1(this, p14);
        } else {
            v0_3 = ((com.yunke.tts.InterruptPhraseManager$deleteSuffix$1) p14);
            com.yunke.tts.db.dao.TTSPhraseDao v1_2 = ((com.yunke.tts.InterruptPhraseManager$deleteSuffix$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$deleteSuffix$1) p14).label = (v1_2 - -2147483648);
            }
        }
        Object[] v11_4;
        com.yunke.tts.InterruptPhraseManager$deleteSuffix$1 v7 = v0_3;
        StringBuilder v14_1 = v7.result;
        String v0_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.db.dao.TTSPhraseDao v1_1 = v7.label;
        if (v1_1 == null) {
            kotlin.e.b(v14_1);
            StringBuilder v14_2 = this.g;
            v7.L$0 = this;
            v7.J$0 = p12;
            v7.label = 1;
            v14_1 = v14_2.findById(p12, v7);
            if (v14_1 != v0_1) {
                StringBuilder v14_3 = ((com.yunke.tts.db.table.TTSPhraseEntity) v14_1);
                if (v14_3 != null) {
                    if (!v14_3.n()) {
                        Object[] v11_2 = this.g;
                        v7.L$0 = 0;
                        v7.J$0 = p12;
                        v7.label = 3;
                        if (v11_2.deleteById(p12, v7) != v0_1) {
                            v11_4 = p12;
                        } else {
                            return v0_1;
                        }
                    } else {
                        Object[] v3_1 = new Object[0];
                        timber.log.Timber.a.v("InterruptPhraseManager").r("Cannot delete preset phrase, disabling instead", v3_1);
                        com.yunke.tts.db.dao.TTSPhraseDao v1_4 = this.g;
                        v7.L$0 = 0;
                        v7.label = 2;
                        if (com.yunke.tts.db.dao.TTSPhraseDao$a.b(v1_4, p12, 0, 0, v7, 4, 0) != v0_1) {
                            return d4.a.a(1);
                        }
                    }
                } else {
                    return d4.a.a(0);
                }
            }
        } else {
            if (v1_1 == 1) {
                p12 = v7.J$0;
                this = ((com.yunke.tts.InterruptPhraseManager) v7.L$0);
                kotlin.e.b(v14_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.e.b(v14_1);
                    return d4.a.a(1);
                } else {
                    if (v1_1 != 3) {
                        Object[] v11_8 = new IllegalStateException;
                        v11_8("call to \'resume\' before \'invoke\' with coroutine");
                        throw v11_8;
                    } else {
                        v11_4 = v7.J$0;
                        kotlin.e.b(v14_1);
                    }
                }
            }
        }
        timber.log.Timber$b v13_1 = timber.log.Timber.a.v("InterruptPhraseManager");
        StringBuilder v14_10 = new StringBuilder();
        v14_10.append("Deleted suffix: id=");
        v14_10.append(v11_4);
        Object[] v12_2 = new Object[0];
        v13_1.a(v14_10.toString(), v12_2);
        return d4.a.a(1);
    }

    public final String r(com.yunke.tts.PrefixType p1, java.util.Map p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "variables");
        if (p1 != com.yunke.tts.PrefixType.CUSTOM) {
            return com.yunke.tts.a.a.c(p1, p2);
        } else {
            return "";
        }
    }

    public final String s(com.yunke.tts.SuffixType p2, java.util.Map p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "variables");
        String v1_6 = com.yunke.tts.InterruptPhraseManager$b.a[p2.ordinal()];
        if ((v1_6 == 1) || (v1_6 == 2)) {
            return "";
        } else {
            return com.yunke.tts.a.a.d(p2, p3);
        }
    }

    public final Object t(kotlin.coroutines.c p5)
    {
        com.yunke.tts.InterruptPhraseManager$PhraseItem v0_2;
        if (!(p5 instanceof com.yunke.tts.InterruptPhraseManager$getAllPrefixes$1)) {
            v0_2 = new com.yunke.tts.InterruptPhraseManager$getAllPrefixes$1(this, p5);
        } else {
            v0_2 = ((com.yunke.tts.InterruptPhraseManager$getAllPrefixes$1) p5);
            com.yunke.tts.InterruptPhraseManager$PhraseItem$Companion v1_2 = ((com.yunke.tts.InterruptPhraseManager$getAllPrefixes$1) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$getAllPrefixes$1) p5).label = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v5_1 = v0_2.result;
        com.yunke.tts.InterruptPhraseManager$PhraseItem$Companion v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v5_1);
            java.util.ArrayList v4_1 = this.g;
            v0_2.label = 1;
            v5_1 = v4_1.getAllPrefixes(v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                java.util.ArrayList v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(v5_1);
            }
        }
        java.util.Iterator v5_3 = ((Iterable) v5_1);
        java.util.ArrayList v4_3 = new java.util.ArrayList;
        v4_3(kotlin.collections.p.t(v5_3, 10));
        java.util.Iterator v5_4 = v5_3.iterator();
        while (v5_4.hasNext()) {
            v4_3.add(com.yunke.tts.InterruptPhraseManager$PhraseItem.Companion.fromEntity(((com.yunke.tts.db.table.TTSPhraseEntity) v5_4.next())));
        }
        return v4_3;
    }

    public final Object u(kotlin.coroutines.c p5)
    {
        com.yunke.tts.InterruptPhraseManager$PhraseItem v0_2;
        if (!(p5 instanceof com.yunke.tts.InterruptPhraseManager$getAllPrefixesIncludeDisabled$1)) {
            v0_2 = new com.yunke.tts.InterruptPhraseManager$getAllPrefixesIncludeDisabled$1(this, p5);
        } else {
            v0_2 = ((com.yunke.tts.InterruptPhraseManager$getAllPrefixesIncludeDisabled$1) p5);
            com.yunke.tts.InterruptPhraseManager$PhraseItem$Companion v1_2 = ((com.yunke.tts.InterruptPhraseManager$getAllPrefixesIncludeDisabled$1) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$getAllPrefixesIncludeDisabled$1) p5).label = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v5_1 = v0_2.result;
        com.yunke.tts.InterruptPhraseManager$PhraseItem$Companion v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v5_1);
            java.util.ArrayList v4_1 = this.g;
            v0_2.label = 1;
            v5_1 = v4_1.getAllPrefixesIncludeDisabled(v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                java.util.ArrayList v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(v5_1);
            }
        }
        java.util.Iterator v5_3 = ((Iterable) v5_1);
        java.util.ArrayList v4_3 = new java.util.ArrayList;
        v4_3(kotlin.collections.p.t(v5_3, 10));
        java.util.Iterator v5_4 = v5_3.iterator();
        while (v5_4.hasNext()) {
            v4_3.add(com.yunke.tts.InterruptPhraseManager$PhraseItem.Companion.fromEntity(((com.yunke.tts.db.table.TTSPhraseEntity) v5_4.next())));
        }
        return v4_3;
    }

    public final Object v(kotlin.coroutines.c p5)
    {
        com.yunke.tts.InterruptPhraseManager$PhraseItem v0_2;
        if (!(p5 instanceof com.yunke.tts.InterruptPhraseManager$getAllSuffixes$1)) {
            v0_2 = new com.yunke.tts.InterruptPhraseManager$getAllSuffixes$1(this, p5);
        } else {
            v0_2 = ((com.yunke.tts.InterruptPhraseManager$getAllSuffixes$1) p5);
            com.yunke.tts.InterruptPhraseManager$PhraseItem$Companion v1_2 = ((com.yunke.tts.InterruptPhraseManager$getAllSuffixes$1) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$getAllSuffixes$1) p5).label = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v5_1 = v0_2.result;
        com.yunke.tts.InterruptPhraseManager$PhraseItem$Companion v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v5_1);
            java.util.ArrayList v4_1 = this.g;
            v0_2.label = 1;
            v5_1 = v4_1.getAllSuffixes(v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                java.util.ArrayList v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(v5_1);
            }
        }
        java.util.Iterator v5_3 = ((Iterable) v5_1);
        java.util.ArrayList v4_3 = new java.util.ArrayList;
        v4_3(kotlin.collections.p.t(v5_3, 10));
        java.util.Iterator v5_4 = v5_3.iterator();
        while (v5_4.hasNext()) {
            v4_3.add(com.yunke.tts.InterruptPhraseManager$PhraseItem.Companion.fromEntity(((com.yunke.tts.db.table.TTSPhraseEntity) v5_4.next())));
        }
        return v4_3;
    }

    public final Object w(kotlin.coroutines.c p5)
    {
        com.yunke.tts.InterruptPhraseManager$PhraseItem v0_2;
        if (!(p5 instanceof com.yunke.tts.InterruptPhraseManager$getAllSuffixesIncludeDisabled$1)) {
            v0_2 = new com.yunke.tts.InterruptPhraseManager$getAllSuffixesIncludeDisabled$1(this, p5);
        } else {
            v0_2 = ((com.yunke.tts.InterruptPhraseManager$getAllSuffixesIncludeDisabled$1) p5);
            com.yunke.tts.InterruptPhraseManager$PhraseItem$Companion v1_2 = ((com.yunke.tts.InterruptPhraseManager$getAllSuffixesIncludeDisabled$1) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$getAllSuffixesIncludeDisabled$1) p5).label = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v5_1 = v0_2.result;
        com.yunke.tts.InterruptPhraseManager$PhraseItem$Companion v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v5_1);
            java.util.ArrayList v4_1 = this.g;
            v0_2.label = 1;
            v5_1 = v4_1.getAllSuffixesIncludeDisabled(v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                java.util.ArrayList v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(v5_1);
            }
        }
        java.util.Iterator v5_3 = ((Iterable) v5_1);
        java.util.ArrayList v4_3 = new java.util.ArrayList;
        v4_3(kotlin.collections.p.t(v5_3, 10));
        java.util.Iterator v5_4 = v5_3.iterator();
        while (v5_4.hasNext()) {
            v4_3.add(com.yunke.tts.InterruptPhraseManager$PhraseItem.Companion.fromEntity(((com.yunke.tts.db.table.TTSPhraseEntity) v5_4.next())));
        }
        return v4_3;
    }

    public final Object x(kotlin.coroutines.c p4)
    {
        if (!this.h) {
            kotlin.l v3_3 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.tts.InterruptPhraseManager$initialize$2(this, 0), p4);
            if (v3_3 != kotlin.coroutines.intrinsics.a.e()) {
                return kotlin.l.a;
            } else {
                return v3_3;
            }
        } else {
            return kotlin.l.a;
        }
    }

    public final String y(String p7, java.util.Map p8)
    {
        String v6_2 = p8.entrySet().iterator();
        String v0 = p7;
        while (v6_2.hasNext()) {
            String v7_3 = ((java.util.Map$Entry) v6_2.next());
            String v8_2 = ((String) v7_3.getKey());
            String v2_1 = ((String) v7_3.getValue());
            String v7_6 = new StringBuilder();
            v7_6.append("{");
            v7_6.append(v8_2);
            v7_6.append("}");
            v0 = kotlin.text.t.B(v0, v7_6.toString(), v2_1, 0, 4, 0);
        }
        String v6_3 = new kotlin.text.Regex;
        v6_3("\\{\\w+\\}");
        return v6_3.replace(v0, "");
    }

    public final Object z(kotlin.coroutines.c p14)
    {
        com.yunke.tts.InterruptPhraseManager$resetToDefault$1 v0_2;
        if (!(p14 instanceof com.yunke.tts.InterruptPhraseManager$resetToDefault$1)) {
            v0_2 = new com.yunke.tts.InterruptPhraseManager$resetToDefault$1(this, p14);
        } else {
            v0_2 = ((com.yunke.tts.InterruptPhraseManager$resetToDefault$1) p14);
            Object v1_2 = ((com.yunke.tts.InterruptPhraseManager$resetToDefault$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.InterruptPhraseManager$resetToDefault$1) p14).label = (v1_2 - -2147483648);
            }
        }
        kotlin.l v13_4;
        com.yunke.tts.InterruptPhraseManager v2_1;
        kotlin.l v13_8;
        Object v14_2 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.InterruptPhraseManager v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v14_2);
            Object v14_3 = this.g;
            v0_2.L$0 = this;
            v0_2.label = 1;
            if (v14_3.deleteAllCustom(v0_2) != v1_1) {
                Object v14_5 = this.g;
                v0_2.L$0 = this;
                v0_2.label = 2;
                v14_2 = v14_5.getAllPrefixesIncludeDisabled(v0_2);
                if (v14_2 != v1_1) {
                    v2_1 = this;
                    v13_4 = ((java.util.List) v14_2);
                    Object v14_6 = this.g;
                    v0_2.L$0 = this;
                    v0_2.L$1 = v13_4;
                    v0_2.label = 3;
                    v14_2 = v14_6.getAllSuffixesIncludeDisabled(v0_2);
                    if (v14_2 != v1_1) {
                        kotlin.l v13_6 = kotlin.collections.CollectionsKt___CollectionsKt.q0(v13_4, ((java.util.List) v14_2));
                        Object v14_9 = new java.util.ArrayList();
                        kotlin.l v13_7 = v13_6.iterator();
                        while (v13_7.hasNext()) {
                            com.yunke.tts.db.dao.TTSPhraseDao v4_3 = v13_7.next();
                            boolean v5_3 = ((com.yunke.tts.db.table.TTSPhraseEntity) v4_3);
                            if ((v5_3.n()) && (!v5_3.m())) {
                                v14_9.add(v4_3);
                            }
                        }
                        v13_8 = v14_9.iterator();
                        com.yunke.tts.InterruptPhraseManager$resetToDefault$1 v10 = v0_2;
                        while (v13_8.hasNext()) {
                            com.yunke.tts.db.dao.TTSPhraseDao v4_0 = v2_1.g;
                            boolean v5_0 = ((com.yunke.tts.db.table.TTSPhraseEntity) v13_8.next()).f();
                            v10.L$0 = v2_1;
                            v10.L$1 = v13_8;
                            v10.label = 4;
                            if (com.yunke.tts.db.dao.TTSPhraseDao$a.b(v4_0, v5_0, 1, 0, v10, 4, 0) == v1_1) {
                            }
                        }
                        return kotlin.l.a;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                this = ((com.yunke.tts.InterruptPhraseManager) v0_2.L$0);
                kotlin.e.b(v14_2);
            } else {
                if (v2_0 == 2) {
                    this = ((com.yunke.tts.InterruptPhraseManager) v0_2.L$0);
                    kotlin.e.b(v14_2);
                } else {
                    if (v2_0 == 3) {
                        v13_4 = ((java.util.List) v0_2.L$1);
                        v2_1 = ((com.yunke.tts.InterruptPhraseManager) v0_2.L$0);
                        kotlin.e.b(v14_2);
                    } else {
                        if (v2_0 != 4) {
                            kotlin.l v13_9 = new IllegalStateException;
                            v13_9("call to \'resume\' before \'invoke\' with coroutine");
                            throw v13_9;
                        } else {
                            v13_8 = ((java.util.Iterator) v0_2.L$1);
                            v2_1 = ((com.yunke.tts.InterruptPhraseManager) v0_2.L$0);
                            kotlin.e.b(v14_2);
                        }
                    }
                }
            }
        }
        return v1_1;
    }
}
