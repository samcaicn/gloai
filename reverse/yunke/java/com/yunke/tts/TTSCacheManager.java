package com.yunke.tts;
public final class TTSCacheManager {
    public static final com.yunke.tts.TTSCacheManager$Companion Companion;
    public final android.content.Context a;
    public final com.yunke.tts.db.TTSCacheDatabase b;
    public final kotlinx.coroutines.m0 c;
    public final com.yunke.tts.db.dao.TTSCacheDao d;
    public String e;
    public final com.yunke.tts.TTSCacheManager$memoryCache$1 f;
    public final kotlinx.coroutines.sync.a g;
    public long h;
    public long i;

    static TTSCacheManager()
    {
        com.yunke.tts.TTSCacheManager.Companion = new com.yunke.tts.TTSCacheManager$Companion(0);
        return;
    }

    public TTSCacheManager(android.content.Context p2, com.yunke.tts.db.TTSCacheDatabase p3, kotlinx.coroutines.m0 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "database");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "scope");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p3.e();
        this.e = "default";
        this.f = new com.yunke.tts.TTSCacheManager$memoryCache$1();
        this.g = kotlinx.coroutines.sync.MutexKt.b(0, 1, 0);
        return;
    }

    public synthetic TTSCacheManager(android.content.Context p1, com.yunke.tts.db.TTSCacheDatabase p2, kotlinx.coroutines.m0 p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = com.yunke.tts.db.TTSCacheDatabase.Companion.get(p1);
        }
        if ((p4 & 4) != 0) {
            p3 = kotlinx.coroutines.n0.a(kotlinx.coroutines.x0.b());
        }
        this(p1, p2, p3);
        return;
    }

    public static final synthetic Object a(com.yunke.tts.TTSCacheManager p0, kotlin.coroutines.c p1)
    {
        return p0.e(p1);
    }

    public static synthetic Object d(com.yunke.tts.TTSCacheManager p6, long p7, long p9, kotlin.coroutines.c p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p7 = 500;
        }
        if ((p12 & 2) != 0) {
            p9 = 604800000;
        }
        return p6.c(p7, p9, p11);
    }

    public static synthetic Object u(com.yunke.tts.TTSCacheManager p1, String p2, String p3, String p4, String p5, String p6, byte[] p7, String p8, long p9, String p11, String p12, kotlin.coroutines.c p13, int p14, Object p15)
    {
        if ((p14 & 256) != 0) {
            p11 = 0;
        }
        if ((p14 & 512) != 0) {
            p12 = 0;
        }
        return p1.t(p2, p3, p4, p5, p6, p7, p8, p9, p11, p12, p13);
    }

    public static synthetic Object x(com.yunke.tts.TTSCacheManager p1, java.util.List p2, String p3, String p4, com.yunke.tts.ITTSClient p5, String p6, com.yunke.tts.ITTSClient$TTSConfig p7, kotlin.coroutines.c p8, int p9, Object p10)
    {
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        return p1.w(p2, p3, p4, p5, p6, p7, p8);
    }

    public final Object b(java.util.List p9, kotlin.coroutines.c p10)
    {
        com.yunke.tts.TTSCacheManager$checkExistingKeys$1 v0_2;
        if (!(p10 instanceof com.yunke.tts.TTSCacheManager$checkExistingKeys$1)) {
            v0_2 = new com.yunke.tts.TTSCacheManager$checkExistingKeys$1(this, p10);
        } else {
            v0_2 = ((com.yunke.tts.TTSCacheManager$checkExistingKeys$1) p10);
            Object v1_2 = ((com.yunke.tts.TTSCacheManager$checkExistingKeys$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSCacheManager$checkExistingKeys$1) p10).label = (v1_2 - -2147483648);
            }
        }
        Throwable v8_3;
        IllegalStateException v4_2;
        Throwable v9_2;
        Throwable v8_4;
        Object v2_2;
        Object v10_2 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        Object v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v10_2);
            if (!p9.isEmpty()) {
                Object v10_5 = new java.util.LinkedHashSet();
                Object v2_1 = this.g;
                v0_2.L$0 = this;
                v0_2.L$1 = p9;
                v0_2.L$2 = v10_5;
                v0_2.L$3 = v2_1;
                v0_2.label = 1;
                if (v2_1.lock(0, v0_2) != v1_1) {
                    v4_2 = this;
                    v8_4 = v2_1;
                    v2_2 = p9;
                    v9_2 = v10_5;
                    Object v10_6 = v2_2.iterator();
                    while (v10_6.hasNext()) {
                        boolean v6_5 = ((String) v10_6.next());
                        if (v4_2.f.containsKey(v6_5)) {
                            v9_2.add(v6_5);
                        }
                    }
                    v8_4.unlock(0);
                    Throwable v8_7 = new java.util.ArrayList;
                    v8_7();
                    Object v10_7 = v2_2.iterator();
                    while (v10_7.hasNext()) {
                        Object v2_6 = v10_7.next();
                        if (!v9_2.contains(((String) v2_6))) {
                            v8_7.add(v2_6);
                        }
                    }
                    if (v8_7.isEmpty()) {
                        return v9_2;
                    } else {
                        Object v10_9 = v4_2.d;
                        v0_2.L$0 = v9_2;
                        v0_2.L$1 = 0;
                        v0_2.L$2 = 0;
                        v0_2.L$3 = 0;
                        v0_2.label = 2;
                        v10_2 = v10_9.findExistingKeys(v8_7, v0_2);
                        if (v10_2 != v1_1) {
                            v8_3 = v9_2;
                        } else {
                            return v1_1;
                        }
                    }
                }
            } else {
                return kotlin.collections.k0.e();
            }
        } else {
            if (v2_0 == 1) {
                v8_4 = ((kotlinx.coroutines.sync.a) v0_2.L$3);
                v9_2 = ((java.util.Set) v0_2.L$2);
                v2_2 = ((java.util.List) v0_2.L$1);
                v4_2 = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                kotlin.e.b(v10_2);
            } else {
                if (v2_0 != 2) {
                    Throwable v8_1 = new IllegalStateException;
                    v8_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_1;
                } else {
                    v8_3 = ((java.util.Set) v0_2.L$0);
                    kotlin.e.b(v10_2);
                }
            }
        }
        v8_3.addAll(((java.util.List) v10_2));
        return v8_3;
    }

    public final Object c(long p9, long p11, kotlin.coroutines.c p13)
    {
        com.yunke.tts.TTSCacheManager$cleanupCache$1 v0_2;
        if (!(p13 instanceof com.yunke.tts.TTSCacheManager$cleanupCache$1)) {
            v0_2 = new com.yunke.tts.TTSCacheManager$cleanupCache$1(this, p13);
        } else {
            v0_2 = ((com.yunke.tts.TTSCacheManager$cleanupCache$1) p13);
            Object v1_2 = ((com.yunke.tts.TTSCacheManager$cleanupCache$1) p13).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSCacheManager$cleanupCache$1) p13).label = (v1_2 - -2147483648);
            }
        }
        Object v11_1;
        com.yunke.tts.TTSCacheManager v2_3;
        long v9_2;
        Object v10_9;
        Object v10_0;
        Object v8_6;
        Object v11_2;
        Object v10_1;
        Object v11_8;
        Object v12_10;
        Object v12_1;
        Object v10_3;
        Object v13_2 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        switch (v0_2.label) {
            case 0:
                kotlin.e.b(v13_2);
                v9_2 = ((p9 * int v4_4) * ((long) 1024));
                int v4_6 = (System.currentTimeMillis() - p11);
                Object v11_9 = this.d;
                v0_2.L$0 = this;
                v0_2.J$0 = v9_2;
                v0_2.label = 1;
                if (v11_9.deleteExpired(v4_6, v0_2) != v1_1) {
                    v11_8 = new kotlin.jvm.internal.Ref$LongRef();
                    Object v12_12 = this.d;
                    v0_2.L$0 = this;
                    v0_2.L$1 = v11_8;
                    v0_2.L$2 = v11_8;
                    v0_2.J$0 = v9_2;
                    v0_2.label = 2;
                    v13_2 = v12_12.getTotalSize(v0_2);
                    if (v13_2 != v1_1) {
                        v12_10 = this;
                        v8_6 = v9_2;
                        v10_9 = v11_8;
                        v10_9.element = ((Number) v13_2).longValue();
                        v10_3 = v11_8;
                        v11_2 = v12_10;
                        if (v10_3.element <= v8_6) {
                            v0_2.L$0 = 0;
                            v0_2.L$1 = 0;
                            v0_2.L$2 = 0;
                            v0_2.L$3 = 0;
                            v0_2.label = 6;
                            if (v11_2.e(v0_2) != v1_1) {
                                return kotlin.l.a;
                            } else {
                            }
                        } else {
                            Object v12_0 = v11_2.d;
                            v0_2.L$0 = v11_2;
                            v0_2.L$1 = v10_3;
                            v0_2.L$2 = 0;
                            v0_2.L$3 = 0;
                            v0_2.J$0 = v8_6;
                            v0_2.label = 3;
                            v13_2 = v12_0.findLeastRecentlyUsed(v0_2);
                            if (v13_2 != v1_1) {
                                Object v13_3 = ((com.yunke.tts.db.table.TTSCacheEntity) v13_2);
                                if (v13_3 == null) {
                                    v12_1 = v10_3;
                                    v10_0 = 0;
                                    if (v10_0 != null) {
                                        v10_3 = v12_1;
                                    } else {
                                    }
                                } else {
                                    Object v12_3 = new java.io.File(v13_3.b());
                                    if (v12_3.exists()) {
                                        v12_3.delete();
                                    }
                                    Object v12_4 = v11_2.d;
                                    com.yunke.tts.TTSCacheManager v2_2 = v13_3.e();
                                    v0_2.L$0 = v11_2;
                                    v0_2.L$1 = v10_3;
                                    v0_2.L$2 = v13_3;
                                    v0_2.J$0 = v8_6;
                                    v0_2.label = 4;
                                    if (v12_4.delete(v2_2, v0_2) != v1_1) {
                                        v12_1 = v10_3;
                                        v2_3 = v11_2;
                                        v11_1 = v13_3;
                                        v10_1 = v2_3.g;
                                        v0_2.L$0 = v2_3;
                                        v0_2.L$1 = v12_1;
                                        v0_2.L$2 = v11_1;
                                        v0_2.L$3 = v10_1;
                                        v0_2.J$0 = v8_6;
                                        v0_2.label = 5;
                                        if (v10_1.lock(0, v0_2) != v1_1) {
                                            try {
                                                v2_3.f.remove(v11_1.e());
                                                v10_1.unlock(0);
                                                v12_1.element = (v12_1.element - v11_1.h());
                                                v10_0 = kotlin.l.a;
                                                v11_2 = v2_3;
                                            } catch (Object v8_1) {
                                                v10_0.unlock(0);
                                                throw v8_1;
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                Object v8_7 = v0_2.J$0;
                Object v10_11 = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                kotlin.e.b(v13_2);
                this = v10_11;
                v9_2 = v8_7;
                break;
            case 2:
                v8_6 = v0_2.J$0;
                v10_9 = ((kotlin.jvm.internal.Ref$LongRef) v0_2.L$2);
                v11_8 = ((kotlin.jvm.internal.Ref$LongRef) v0_2.L$1);
                v12_10 = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                kotlin.e.b(v13_2);
                break;
            case 3:
                v8_6 = v0_2.J$0;
                v10_3 = ((kotlin.jvm.internal.Ref$LongRef) v0_2.L$1);
                v11_2 = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                kotlin.e.b(v13_2);
                break;
            case 4:
                v8_6 = v0_2.J$0;
                Object v10_6 = ((com.yunke.tts.db.table.TTSCacheEntity) v0_2.L$2);
                Object v11_5 = ((kotlin.jvm.internal.Ref$LongRef) v0_2.L$1);
                Object v12_8 = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                kotlin.e.b(v13_2);
                v2_3 = v12_8;
                v12_1 = v11_5;
                v11_1 = v10_6;
                break;
            case 5:
                v8_6 = v0_2.J$0;
                v10_1 = ((kotlinx.coroutines.sync.a) v0_2.L$3);
                v11_1 = ((com.yunke.tts.db.table.TTSCacheEntity) v0_2.L$2);
                v12_1 = ((kotlin.jvm.internal.Ref$LongRef) v0_2.L$1);
                v2_3 = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                kotlin.e.b(v13_2);
                break;
            case 6:
                kotlin.e.b(v13_2);
                return kotlin.l.a;
            default:
                Object v8_5 = new IllegalStateException;
                v8_5("call to \'resume\' before \'invoke\' with coroutine");
                throw v8_5;
        }
        return v1_1;
    }

    public final Object e(kotlin.coroutines.c p12)
    {
        java.util.ArrayList v0_2;
        if (!(p12 instanceof com.yunke.tts.TTSCacheManager$cleanupOrphanFiles$1)) {
            v0_2 = new com.yunke.tts.TTSCacheManager$cleanupOrphanFiles$1(this, p12);
        } else {
            v0_2 = ((com.yunke.tts.TTSCacheManager$cleanupOrphanFiles$1) p12);
            int v1_5 = ((com.yunke.tts.TTSCacheManager$cleanupOrphanFiles$1) p12).label;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSCacheManager$cleanupOrphanFiles$1) p12).label = (v1_5 - -2147483648);
            }
        }
        int v11_3;
        java.util.Set v12_1 = v0_2.result;
        int v1_4 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v12_1);
            java.util.Set v12_2 = this.o();
            int v11_1 = this.d;
            v0_2.L$0 = v12_2;
            v0_2.label = 1;
            int v11_2 = v11_1.getAll(v0_2);
            if (v11_2 != v1_4) {
                v12_1 = v11_2;
                v11_3 = v12_2;
            } else {
                return v1_4;
            }
        } else {
            if (v2_0 != 1) {
                int v11_4 = new IllegalStateException;
                v11_4("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_4;
            } else {
                v11_3 = ((java.io.File) v0_2.L$0);
                kotlin.e.b(v12_1);
            }
        }
        java.util.Set v12_4 = ((Iterable) v12_1);
        java.util.ArrayList v0_4 = new java.util.ArrayList(kotlin.collections.p.t(v12_4, 10));
        java.util.Set v12_5 = v12_4.iterator();
        while (v12_5.hasNext()) {
            v0_4.add(((com.yunke.tts.db.table.TTSCacheEntity) v12_5.next()).b());
        }
        java.util.Set v12_6 = kotlin.collections.CollectionsKt___CollectionsKt.J0(v0_4);
        int v11_6 = v11_3.listFiles();
        if (v11_6 != 0) {
            java.util.ArrayList v0_6 = new java.util.ArrayList();
            int v1_9 = v11_6.length;
            java.io.File v3_0 = 0;
            while (v3_0 < v1_9) {
                int v4_0 = v11_6[v3_0];
                if (v4_0.isDirectory()) {
                    v0_6.add(v4_0);
                }
                v3_0++;
            }
            int v11_7 = v0_6.size();
            int v1_10 = 0;
            while (v1_10 < v11_7) {
                java.io.File v3_3 = v0_6.get(v1_10);
                v1_10++;
                java.io.File v3_4 = ((java.io.File) v3_3);
                int v4_1 = v3_4.listFiles();
                if (v4_1 != 0) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
                    java.util.ArrayList v5_2 = new java.util.ArrayList();
                    int v6_0 = v4_1.length;
                    java.io.File v7_0 = 0;
                    while (v7_0 < v6_0) {
                        boolean v8_0 = v4_1[v7_0];
                        if (v8_0.isFile()) {
                            v5_2.add(v8_0);
                        }
                        v7_0++;
                    }
                    int v4_2 = v5_2.size();
                    int v6_1 = 0;
                    while (v6_1 < v4_2) {
                        java.io.File v7_1 = v5_2.get(v6_1);
                        v6_1++;
                        java.io.File v7_2 = ((java.io.File) v7_1);
                        if (!v12_6.contains(v7_2.getAbsolutePath())) {
                            v7_2.delete();
                        }
                    }
                }
                int v4_3 = v3_4.listFiles();
                if (v4_3 != 0) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_3);
                    if (v4_3.length == 0) {
                        v3_4.delete();
                    }
                }
            }
        }
        return kotlin.l.a;
    }

    public final Object f(kotlin.coroutines.c p12)
    {
        com.yunke.tts.TTSCacheManager$cleanupOrphanTaskDirs$1 v0_2;
        if (!(p12 instanceof com.yunke.tts.TTSCacheManager$cleanupOrphanTaskDirs$1)) {
            v0_2 = new com.yunke.tts.TTSCacheManager$cleanupOrphanTaskDirs$1(this, p12);
        } else {
            v0_2 = ((com.yunke.tts.TTSCacheManager$cleanupOrphanTaskDirs$1) p12);
            Object v1_2 = ((com.yunke.tts.TTSCacheManager$cleanupOrphanTaskDirs$1) p12).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSCacheManager$cleanupOrphanTaskDirs$1) p12).label = (v1_2 - -2147483648);
            }
        }
        java.io.File v2_2;
        int v11_1;
        java.util.Set v12_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        java.io.File v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v12_1);
            java.util.Set v12_2 = this.o();
            v0_2.L$0 = this;
            v0_2.L$1 = v12_2;
            v0_2.label = 1;
            java.io.File v2_1 = this.k(v0_2);
            if (v2_1 != v1_1) {
                v2_2 = this;
                v11_1 = v12_2;
                v12_1 = v2_1;
                java.util.Set v12_5 = kotlin.collections.l0.k(kotlin.collections.CollectionsKt___CollectionsKt.J0(((Iterable) v12_1)), "default");
                int v11_3 = v11_1.listFiles();
                if (v11_3 != 0) {
                    java.util.ArrayList v4_3 = new java.util.ArrayList();
                    java.io.File v5_0 = v11_3.length;
                    int v6 = 0;
                    boolean v7_0 = 0;
                    while (v7_0 < v5_0) {
                        Object v8 = v11_3[v7_0];
                        if (v8.isDirectory()) {
                            v4_3.add(v8);
                        }
                        v7_0++;
                    }
                    int v11_4 = v4_3.size();
                    while (v6 < v11_4) {
                        java.io.File v5_1 = v4_3.get(v6);
                        v6++;
                        java.io.File v5_2 = ((java.io.File) v5_1);
                        if (!v12_5.contains(v5_2.getName())) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_2);
                            kotlin.io.i.h(v5_2);
                        }
                    }
                }
                v0_2.L$0 = 0;
                v0_2.L$1 = 0;
                v0_2.label = 2;
                if (v2_2.e(v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                v11_1 = ((java.io.File) v0_2.L$1);
                v2_2 = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                kotlin.e.b(v12_1);
            } else {
                if (v2_0 != 2) {
                    int v11_7 = new IllegalStateException;
                    v11_7("call to \'resume\' before \'invoke\' with coroutine");
                    throw v11_7;
                } else {
                    kotlin.e.b(v12_1);
                }
            }
        }
        return kotlin.l.a;
    }

    public final Object g(kotlin.coroutines.c p8)
    {
        long v0_2;
        if (!(p8 instanceof com.yunke.tts.TTSCacheManager$clearAll$1)) {
            v0_2 = new com.yunke.tts.TTSCacheManager$clearAll$1(this, p8);
        } else {
            v0_2 = ((com.yunke.tts.TTSCacheManager$clearAll$1) p8);
            Object v1_2 = ((com.yunke.tts.TTSCacheManager$clearAll$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSCacheManager$clearAll$1) p8).label = (v1_2 - -2147483648);
            }
        }
        Object v8_2;
        Object v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v8_1);
            v8_2 = this.g;
            v0_2.L$0 = this;
            v0_2.L$1 = v8_2;
            v0_2.label = 1;
            if (v8_2.lock(0, v0_2) != v1_1) {
                try {
                    this.f.clear();
                    v8_2.unlock(0);
                    Object v8_4 = this.m().listFiles();
                } catch (kotlin.l v7_3) {
                    v8_4.unlock(0);
                    throw v7_3;
                }
                if (v8_4 != null) {
                    int v2_5 = v8_4.length;
                    int v4_1 = 0;
                    while (v4_1 < v2_5) {
                        v8_4[v4_1].delete();
                        v4_1++;
                    }
                }
                Object v8_5 = this.d;
                v0_2.L$0 = this;
                v0_2.L$1 = 0;
                v0_2.label = 2;
                if (v8_5.deleteAll(v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.l v7_2 = ((kotlinx.coroutines.sync.a) v0_2.L$1);
                int v2_3 = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                kotlin.e.b(v8_1);
                v8_2 = v7_2;
                this = v2_3;
            } else {
                if (v2_0 != 2) {
                    kotlin.l v7_4 = new IllegalStateException;
                    v7_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_4;
                } else {
                    this = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                    kotlin.e.b(v8_1);
                }
            }
        }
        this.h = 0;
        this.i = 0;
        return kotlin.l.a;
    }

    public final Object h(String p9, kotlin.coroutines.c p10)
    {
        com.yunke.tts.TTSCacheManager$clearTaskCache$1 v0_2;
        if (!(p10 instanceof com.yunke.tts.TTSCacheManager$clearTaskCache$1)) {
            v0_2 = new com.yunke.tts.TTSCacheManager$clearTaskCache$1(this, p10);
        } else {
            v0_2 = ((com.yunke.tts.TTSCacheManager$clearTaskCache$1) p10);
            Object v1_2 = ((com.yunke.tts.TTSCacheManager$clearTaskCache$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSCacheManager$clearTaskCache$1) p10).label = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.sync.a v4_2;
        Object v8_5;
        int v9_4;
        java.util.List v2_2;
        int v10_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        java.util.List v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v10_1);
            int v10_2 = this.d;
            v0_2.L$0 = this;
            v0_2.L$1 = p9;
            v0_2.label = 1;
            v10_1 = v10_2.getByTaskId(p9, v0_2);
            if (v10_1 != v1_1) {
                int v10_3 = ((java.util.List) v10_1);
                java.util.List v2_1 = this.g;
                v0_2.L$0 = this;
                v0_2.L$1 = p9;
                v0_2.L$2 = v10_3;
                v0_2.L$3 = v2_1;
                v0_2.label = 2;
                if (v2_1.lock(0, v0_2) != v1_1) {
                    v4_2 = this;
                    v8_5 = v2_1;
                    v2_2 = p9;
                    v9_4 = v10_3;
                    int v9_6 = v9_4.iterator();
                    while (v9_6.hasNext()) {
                        v4_2.f.remove(((com.yunke.tts.db.table.TTSCacheEntity) v9_6.next()).e());
                    }
                    v8_5.unlock(0);
                    Object v8_7 = v4_2.q(v2_2);
                    int v9_7 = v8_7.listFiles();
                    if (v9_7 != 0) {
                        int v10_5 = v9_7.length;
                        int v5_1 = 0;
                        while (v5_1 < v10_5) {
                            v9_7[v5_1].delete();
                            v5_1++;
                        }
                    }
                    int v9_8 = v8_7.listFiles();
                    if ((v9_8 != 0) && (v9_8.length == 0)) {
                        v8_7.delete();
                    }
                    Object v8_8 = v4_2.d;
                    v0_2.L$0 = 0;
                    v0_2.L$1 = 0;
                    v0_2.L$2 = 0;
                    v0_2.L$3 = 0;
                    v0_2.label = 3;
                    if (v8_8.deleteByTaskId(v2_2, v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                p9 = ((String) v0_2.L$1);
                this = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                kotlin.e.b(v10_1);
            } else {
                if (v2_0 == 2) {
                    v8_5 = ((kotlinx.coroutines.sync.a) v0_2.L$3);
                    v9_4 = ((java.util.List) v0_2.L$2);
                    v2_2 = ((String) v0_2.L$1);
                    v4_2 = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                    kotlin.e.b(v10_1);
                } else {
                    if (v2_0 != 3) {
                        Object v8_1 = new IllegalStateException;
                        v8_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v8_1;
                    } else {
                        kotlin.e.b(v10_1);
                    }
                }
            }
        }
        return kotlin.l.a;
    }

    public final String i(String p10, String p11, String p12, int p13, int p14, String p15, Integer p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "speakerVersion");
        if (kotlin.text.StringsKt__StringsKt.W(p12)) {
            String v9_9 = new IllegalArgumentException;
            v9_9("speakerVersion must not be blank");
            throw v9_9;
        } else {
            String v12_1;
            String v9_1 = new StringBuilder;
            v9_1();
            v9_1.append(p10);
            v9_1.append(124);
            v9_1.append(p11);
            v9_1.append(124);
            v9_1.append(p12);
            v9_1.append(124);
            v9_1.append(p13);
            v9_1.append(124);
            v9_1.append(p14);
            v9_1.append(124);
            String v11_1 = "";
            if (p15 != null) {
                v12_1 = p15;
            } else {
                v12_1 = "";
            }
            v9_1.append(v12_1);
            v9_1.append(124);
            if (p16 != null) {
                v11_1 = p16;
            }
            v9_1.append(v11_1);
            String v9_3 = v9_1.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "toString(...)");
            java.security.MessageDigest v10_5 = java.security.MessageDigest.getInstance("MD5");
            String v9_5 = v9_3.getBytes(kotlin.text.c.b);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "getBytes(...)");
            byte[] v0 = v10_5.digest(v9_5);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "digest(...)");
            return kotlin.collections.i.N(v0, "", 0, 0, 0, 0, com.yunke.tts.TTSCacheManager$generateCacheKey$2.INSTANCE, 30, 0);
        }
    }

    public final String j(String p10, String p11, String p12, com.yunke.tts.ITTSClient$TTSConfig p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "speakerVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "config");
        return this.i(p10, p11, p12, p13.getSampleRate(), p13.getSpeechRate(), p13.getEmotion(), p13.getEmotionScale());
    }

    public final Object k(kotlin.coroutines.c p1)
    {
        return this.d.getAllTaskIds(p1);
    }

    public final Object l(String p17, kotlin.coroutines.c p18)
    {
        kotlin.l v2_1;
        if (!(p18 instanceof com.yunke.tts.TTSCacheManager$getCache$1)) {
            v2_1 = new com.yunke.tts.TTSCacheManager$getCache$1(this, p18);
        } else {
            v2_1 = ((com.yunke.tts.TTSCacheManager$getCache$1) p18);
            String v3_9 = ((com.yunke.tts.TTSCacheManager$getCache$1) p18).label;
            if ((v3_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSCacheManager$getCache$1) p18).label = (v3_9 - -2147483648);
            }
        }
        Throwable v4_0;
        Object v0_10;
        Object v0_1;
        long v13_3;
        kotlin.l v2_2;
        String v3_10;
        Object v1_4;
        String v3_7;
        Object v1_9;
        String v3_3;
        Throwable v4_4;
        com.yunke.tts.TTSCacheManager$getCache$1 v8 = v2_1;
        Object v1_5 = v8.result;
        kotlin.l v2_4 = kotlin.coroutines.intrinsics.a.e();
        String v3_6 = v8.label;
        if (v3_6 == null) {
            kotlin.e.b(v1_5);
            v1_9 = this.g;
            v8.L$0 = this;
            v3_7 = p17;
            v8.L$1 = p17;
            v8.L$2 = v1_9;
            v8.label = 1;
            if (v1_9.lock(0, v8) != v2_4) {
                v13_3 = this;
                try {
                    Object v0_15 = ((com.yunke.tts.db.table.TTSCacheEntity) v13_3.f.get(v3_7));
                } catch (Object v0_16) {
                    v1_9.unlock(0);
                    throw v0_16;
                }
                if (v0_15 == null) {
                    v1_9.unlock(0);
                    Object v0_17 = v13_3.d;
                    v8.L$0 = v13_3;
                    v8.L$1 = v3_7;
                    v8.L$2 = 0;
                    v8.label = 2;
                    v1_5 = v0_17.findByKey(v3_7, v8);
                    if (v1_5 != v2_4) {
                        v4_4 = v3_7;
                        v3_10 = 5;
                        v0_10 = v13_3;
                        Object v1_10 = ((com.yunke.tts.db.table.TTSCacheEntity) v1_5);
                        if (v1_10 != null) {
                            if (!new java.io.File(v1_10.b()).exists()) {
                                Object v1_11 = v1_10.b();
                                Object[] v6_8 = new StringBuilder();
                                v6_8.append("缓存文件不存在，删除记录: ");
                                v6_8.append(v1_11);
                                Object[] v6_1 = new Object[0];
                                timber.log.Timber.a.r(v6_8.toString(), v6_1);
                                Object v1_2 = v0_10.d;
                                v8.L$0 = v0_10;
                                v8.L$1 = 0;
                                v8.label = v3_10;
                                if (v1_2.delete(v4_4, v8) == v2_4) {
                                    return v2_4;
                                }
                            } else {
                                v0_10.h = (v0_10.h + 1);
                                String v3_0 = v0_10.d;
                                long v10_0 = System.currentTimeMillis();
                                String v7_0 = (1 + v1_10.a());
                                v8.L$0 = v0_10;
                                v8.L$1 = v4_4;
                                v8.L$2 = v1_10;
                                v8.label = 3;
                                if (v3_0.updateAccess(v4_4, v10_0, v7_0, v8) != v2_4) {
                                    v3_3 = v4_4;
                                    v4_0 = v0_10;
                                    v0_1 = v1_10;
                                    v1_4 = v4_0.g;
                                    v8.L$0 = v4_0;
                                    v8.L$1 = v3_3;
                                    v8.L$2 = v0_1;
                                    v8.L$3 = v1_4;
                                    v8.label = 4;
                                    if (v1_4.lock(0, v8) != v2_4) {
                                        v2_2 = v0_1;
                                        try {
                                            v4_0.f.put(v3_3, v2_2);
                                            v1_4.unlock(0);
                                            return v2_2;
                                        } catch (Object v0_6) {
                                            v1_4.unlock(0);
                                            throw v0_6;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    v13_3.h = (v13_3.h + 1);
                    v1_9.unlock(0);
                    return v0_15;
                }
            }
        } else {
            if (v3_6 == 1) {
                Object v0_12 = ((kotlinx.coroutines.sync.a) v8.L$2);
                v3_7 = ((String) v8.L$1);
                v13_3 = ((com.yunke.tts.TTSCacheManager) v8.L$0);
                kotlin.e.b(v1_5);
                v1_9 = v0_12;
            } else {
                if (v3_6 == 2) {
                    Object v0_20 = ((String) v8.L$1);
                    String v3_12 = ((com.yunke.tts.TTSCacheManager) v8.L$0);
                    kotlin.e.b(v1_5);
                    v4_4 = v0_20;
                    v0_10 = v3_12;
                    v3_10 = 5;
                } else {
                    if (v3_6 == 3) {
                        v0_1 = ((com.yunke.tts.db.table.TTSCacheEntity) v8.L$2);
                        v3_3 = ((String) v8.L$1);
                        v4_0 = ((com.yunke.tts.TTSCacheManager) v8.L$0);
                        kotlin.e.b(v1_5);
                    } else {
                        if (v3_6 == 4) {
                            Object v0_4 = ((kotlinx.coroutines.sync.a) v8.L$3);
                            v2_2 = ((com.yunke.tts.db.table.TTSCacheEntity) v8.L$2);
                            v3_3 = ((String) v8.L$1);
                            v4_0 = ((com.yunke.tts.TTSCacheManager) v8.L$0);
                            kotlin.e.b(v1_5);
                            v1_4 = v0_4;
                        } else {
                            if (v3_6 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                v0_10 = ((com.yunke.tts.TTSCacheManager) v8.L$0);
                                kotlin.e.b(v1_5);
                            }
                        }
                    }
                }
            }
        }
        v0_10.i = (v0_10.i + 1);
        return 0;
    }

    public final java.io.File m()
    {
        return this.q(this.e);
    }

    public final Object n(String p5, kotlin.coroutines.c p6)
    {
        com.yunke.tts.TTSCacheManager$getCachedAudioData$1 v0_2;
        if (!(p6 instanceof com.yunke.tts.TTSCacheManager$getCachedAudioData$1)) {
            v0_2 = new com.yunke.tts.TTSCacheManager$getCachedAudioData$1(this, p6);
        } else {
            v0_2 = ((com.yunke.tts.TTSCacheManager$getCachedAudioData$1) p6);
            Object v1_2 = ((com.yunke.tts.TTSCacheManager$getCachedAudioData$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSCacheManager$getCachedAudioData$1) p6).label = (v1_2 - -2147483648);
            }
        }
        boolean v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v6_1);
            v0_2.label = 1;
            v6_1 = this.l(p5, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                byte[] v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                kotlin.e.b(v6_1);
            }
        }
        boolean v6_2 = ((com.yunke.tts.db.table.TTSCacheEntity) v6_1);
        byte[] v4_2 = 0;
        if (v6_2) {
            java.io.File v5_3 = new java.io.File(v6_2.b());
            if (v5_3.exists()) {
                v4_2 = kotlin.io.g.c(v5_3);
            }
            return v4_2;
        } else {
            return 0;
        }
    }

    public final java.io.File o()
    {
        java.io.File v0_1 = new java.io.File(this.a.getCacheDir(), "tts_cache");
        if (!v0_1.exists()) {
            v0_1.mkdirs();
        }
        return v0_1;
    }

    public final Object p(kotlin.coroutines.c p15)
    {
        double v0_2;
        if (!(p15 instanceof com.yunke.tts.TTSCacheManager$getStats$1)) {
            v0_2 = new com.yunke.tts.TTSCacheManager$getStats$1(this, p15);
        } else {
            v0_2 = ((com.yunke.tts.TTSCacheManager$getStats$1) p15);
            int v1_2 = ((com.yunke.tts.TTSCacheManager$getStats$1) p15).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSCacheManager$getStats$1) p15).label = (v1_2 - -2147483648);
            }
        }
        double v0_4;
        String v3_1;
        Number v15_1 = v0_2.result;
        int v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.TTSCacheManager$a v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v15_1);
            Number v15_2 = this.d;
            v0_2.L$0 = this;
            v0_2.label = 1;
            v15_1 = v15_2.getCount(v0_2);
            if (v15_1 != v1_1) {
                Number v15_4 = ((Number) v15_1).intValue();
                com.yunke.tts.TTSCacheManager$a v2_1 = this.d;
                v0_2.L$0 = this;
                v0_2.I$0 = v15_4;
                v0_2.label = 2;
                double v0_3 = v2_1.getTotalSize(v0_2);
                if (v0_3 != v1_1) {
                    v3_1 = v15_4;
                    v15_1 = v0_3;
                    v0_4 = this;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                this = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                kotlin.e.b(v15_1);
            } else {
                if (v2_0 != 2) {
                    long v14_2 = new IllegalStateException;
                    v14_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v14_2;
                } else {
                    long v14_3 = v0_2.I$0;
                    v0_4 = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                    kotlin.e.b(v15_1);
                    v3_1 = v14_3;
                }
            }
        }
        long v14_8;
        long v4_1 = ((Number) v15_1).longValue();
        double v6_0 = ((double) 1024);
        long v8 = v0_4.h;
        long v10 = v0_4.i;
        if ((v8 + v10) <= 0) {
            v14_8 = 0;
        } else {
            v14_8 = (((double) v8) / ((double) (v8 + v10)));
        }
        return new com.yunke.tts.TTSCacheManager$a(v3_1, v4_1, ((((double) v4_1) / v6_0) / v6_0), v8, v10, v14_8);
    }

    public final java.io.File q(String p2)
    {
        if (kotlin.text.StringsKt__StringsKt.W(p2)) {
            p2 = "default";
        }
        java.io.File v0_2 = new java.io.File(this.o(), p2);
        if (!v0_2.exists()) {
            v0_2.mkdirs();
        }
        return v0_2;
    }

    public final Object r(String p19, kotlin.coroutines.c p20)
    {
        com.yunke.tts.TTSCacheManager$getTaskStats$1 v3_1;
        long v0_0 = this;
        IllegalStateException v1_0 = p19;
        if (!(p20 instanceof com.yunke.tts.TTSCacheManager$getTaskStats$1)) {
            v3_1 = new com.yunke.tts.TTSCacheManager$getTaskStats$1(this, p20);
        } else {
            v3_1 = ((com.yunke.tts.TTSCacheManager$getTaskStats$1) p20);
            Object v4_2 = ((com.yunke.tts.TTSCacheManager$getTaskStats$1) p20).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSCacheManager$getTaskStats$1) p20).label = (v4_2 - -2147483648);
            }
        }
        IllegalStateException v1_4;
        int v6_1;
        double v2_0 = v3_1.result;
        Object v4_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.tts.TTSCacheManager$a v5_0 = v3_1.label;
        if (v5_0 == null) {
            kotlin.e.b(v2_0);
            double v2_2 = this.d;
            v3_1.L$0 = this;
            v3_1.L$1 = p19;
            v3_1.label = 1;
            v2_0 = v2_2.getTaskCount(p19, v3_1);
            if (v2_0 != v4_1) {
                double v2_4 = ((Number) v2_0).intValue();
                com.yunke.tts.TTSCacheManager$a v5_1 = v0_0.d;
                v3_1.L$0 = v0_0;
                v3_1.L$1 = 0;
                v3_1.I$0 = v2_4;
                v3_1.label = 2;
                IllegalStateException v1_3 = v5_1.getTaskTotalSize(v1_0, v3_1);
                if (v1_3 != v4_1) {
                    v6_1 = v2_4;
                    v2_0 = v1_3;
                    v1_4 = v0_0;
                } else {
                    return v4_1;
                }
            }
        } else {
            if (v5_0 == 1) {
                long v0_2 = ((String) v3_1.L$1);
                IllegalStateException v1_2 = ((com.yunke.tts.TTSCacheManager) v3_1.L$0);
                kotlin.e.b(v2_0);
                v1_0 = v0_2;
                v0_0 = v1_2;
            } else {
                if (v5_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    long v0_5 = v3_1.I$0;
                    v1_4 = ((com.yunke.tts.TTSCacheManager) v3_1.L$0);
                    kotlin.e.b(v2_0);
                    v6_1 = v0_5;
                }
            }
        }
        long v0_9;
        long v7_2 = ((Number) v2_0).longValue();
        long v11 = v1_4.h;
        long v13 = v1_4.i;
        if ((v11 + v13) <= 0) {
            v0_9 = 0;
        } else {
            v0_9 = (((double) v11) / ((double) (v11 + v13)));
        }
        return new com.yunke.tts.TTSCacheManager$a(v6_1, v7_2, ((((double) v7_2) / double v9_0) / ((double) 1024)), v11, v13, v0_9);
    }

    public final Object s(String p9, kotlin.coroutines.c p10)
    {
        com.yunke.tts.TTSCacheManager$removeCache$1 v0_2;
        if (!(p10 instanceof com.yunke.tts.TTSCacheManager$removeCache$1)) {
            v0_2 = new com.yunke.tts.TTSCacheManager$removeCache$1(this, p10);
        } else {
            v0_2 = ((com.yunke.tts.TTSCacheManager$removeCache$1) p10);
            Object v1_2 = ((com.yunke.tts.TTSCacheManager$removeCache$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSCacheManager$removeCache$1) p10).label = (v1_2 - -2147483648);
            }
        }
        Object v8_4;
        com.yunke.tts.db.dao.TTSCacheDao v9_2;
        boolean v10_2;
        boolean v10_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        java.io.File v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v10_1);
            v10_2 = this.g;
            v0_2.L$0 = this;
            v0_2.L$1 = p9;
            v0_2.L$2 = v10_2;
            v0_2.label = 1;
            if (v10_2.lock(0, v0_2) != v1_1) {
                try {
                    this.f.remove(p9);
                    v10_2.unlock(0);
                    boolean v10_3 = this.d;
                    v0_2.L$0 = this;
                    v0_2.L$1 = p9;
                    v0_2.L$2 = 0;
                    v0_2.label = 2;
                    v10_1 = v10_3.findByKey(p9, v0_2);
                } catch (Object v8_3) {
                    v10_1.unlock(0);
                    throw v8_3;
                }
                if (v10_1 != v1_1) {
                    v9_2 = this;
                    v8_4 = p9;
                    boolean v10_4 = ((com.yunke.tts.db.table.TTSCacheEntity) v10_1);
                    if (!v10_4) {
                        return kotlin.l.a;
                    } else {
                        java.io.File v2_8 = new java.io.File(v10_4.b());
                        if (v2_8.exists()) {
                            v2_8.delete();
                        }
                        com.yunke.tts.db.dao.TTSCacheDao v9_4 = v9_2.d;
                        v0_2.L$0 = 0;
                        v0_2.L$1 = 0;
                        v0_2.label = 3;
                        if (v9_4.delete(v8_4, v0_2) == v1_1) {
                            return v1_1;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                Object v8_2 = ((kotlinx.coroutines.sync.a) v0_2.L$2);
                p9 = ((String) v0_2.L$1);
                java.io.File v2_3 = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                kotlin.e.b(v10_1);
                v10_2 = v8_2;
                this = v2_3;
            } else {
                if (v2_0 == 2) {
                    v8_4 = ((String) v0_2.L$1);
                    v9_2 = ((com.yunke.tts.TTSCacheManager) v0_2.L$0);
                    kotlin.e.b(v10_1);
                } else {
                    if (v2_0 != 3) {
                        Object v8_8 = new IllegalStateException;
                        v8_8("call to \'resume\' before \'invoke\' with coroutine");
                        throw v8_8;
                    } else {
                        kotlin.e.b(v10_1);
                    }
                }
            }
        }
        return kotlin.l.a;
    }

    public final Object t(String p28, String p29, String p30, String p31, String p32, byte[] p33, String p34, long p35, String p37, String p38, kotlin.coroutines.c p39)
    {
        kotlinx.coroutines.sync.a v3_2;
        if (!(p39 instanceof com.yunke.tts.TTSCacheManager$saveCache$1)) {
            v3_2 = new com.yunke.tts.TTSCacheManager$saveCache$1(this, p39);
        } else {
            v3_2 = ((com.yunke.tts.TTSCacheManager$saveCache$1) p39);
            int v4_7 = ((com.yunke.tts.TTSCacheManager$saveCache$1) p39).label;
            if ((v4_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSCacheManager$saveCache$1) p39).label = (v4_7 - -2147483648);
            }
        }
        com.yunke.tts.TTSCacheManager v1_8;
        int v11_0;
        kotlinx.coroutines.sync.a v3_9;
        com.yunke.tts.TTSCacheManager v1_0;
        Object v2_0;
        com.yunke.tts.db.table.TTSCacheEntity v0_1;
        Throwable v5_1;
        int v4_1;
        com.yunke.tts.db.table.TTSCacheEntity v0_7;
        Object v2_3 = v3_2;
        kotlinx.coroutines.sync.a v3_4 = v2_3.result;
        int v4_5 = kotlin.coroutines.intrinsics.a.e();
        String v6_0 = v2_3.label;
        if (v6_0 == null) {
            kotlin.e.b(v3_4);
            if (p33.length != 0) {
                kotlinx.coroutines.sync.a v3_6;
                if (p38 != null) {
                    v3_6 = p38;
                } else {
                    v3_6 = this.e;
                }
                String v10_0 = this.q(v3_6);
                int v11_2 = new StringBuilder();
                v11_2.append(p28);
                v11_2.append(".");
                v11_2.append(p34);
                String v6_2 = new java.io.File(v10_0, v11_2.toString());
                kotlin.io.g.d(v6_2, p33);
                String v6_3 = v6_2.getAbsolutePath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "getAbsolutePath(...)");
                kotlinx.coroutines.sync.a v24 = v2_3;
                int v25 = v4_5;
                com.yunke.tts.TTSCacheManager v1_7 = new com.yunke.tts.db.table.TTSCacheEntity(0, v3_6, p28, p29, p30, p31, p32, v6_3, p34, p35, ((long) p33.length), p37, System.currentTimeMillis(), System.currentTimeMillis(), 1, 1, 0);
                Object v2_6 = this.d;
                v3_9 = v24;
                v3_9.L$0 = this;
                v3_9.L$1 = p28;
                v3_9.L$2 = v1_7;
                v3_9.label = 1;
                v11_0 = v25;
                if (v2_6.insert(v1_7, v3_9) != v11_0) {
                    v5_1 = this;
                    v0_7 = v1_7;
                    v1_8 = p28;
                    v2_0 = v5_1.g;
                    v3_9.L$0 = v5_1;
                    v3_9.L$1 = v1_8;
                    v3_9.L$2 = v0_7;
                    v3_9.L$3 = v2_0;
                    v3_9.label = 2;
                    v4_1 = 0;
                    if (v2_0.lock(0, v3_9) != v11_0) {
                        v1_0 = v0_7;
                        v0_1 = v1_8;
                    } else {
                        return v11_0;
                    }
                }
            } else {
                return 0;
            }
        } else {
            if (v6_0 == 1) {
                v0_7 = ((com.yunke.tts.db.table.TTSCacheEntity) v2_3.L$2);
                v1_8 = ((String) v2_3.L$1);
                v5_1 = ((com.yunke.tts.TTSCacheManager) v2_3.L$0);
                kotlin.e.b(v3_4);
                v3_9 = v2_3;
                v11_0 = v4_5;
            } else {
                if (v6_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    com.yunke.tts.db.table.TTSCacheEntity v0_5 = ((kotlinx.coroutines.sync.a) v2_3.L$3);
                    v1_0 = ((com.yunke.tts.db.table.TTSCacheEntity) v2_3.L$2);
                    int v4_3 = ((String) v2_3.L$1);
                    Object v2_2 = ((com.yunke.tts.TTSCacheManager) v2_3.L$0);
                    kotlin.e.b(v3_4);
                    v5_1 = v2_2;
                    v2_0 = v0_5;
                    v0_1 = v4_3;
                    v4_1 = 0;
                }
            }
        }
        try {
            v5_1.f.put(v0_1, v1_0);
            v2_0.unlock(v4_1);
            return v1_0;
        } catch (com.yunke.tts.db.table.TTSCacheEntity v0_6) {
            v2_0.unlock(v4_1);
            throw v0_6;
        }
    }

    public final void v(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        if (kotlin.text.StringsKt__StringsKt.W(p2)) {
            p2 = "default";
        }
        this.e = p2;
        return;
    }

    public final Object w(java.util.List p30, String p31, String p32, com.yunke.tts.ITTSClient p33, String p34, com.yunke.tts.ITTSClient$TTSConfig p35, kotlin.coroutines.c p36)
    {
        String v2_1;
        String v0_0 = this;
        if (!(p36 instanceof com.yunke.tts.TTSCacheManager$warmupCache$1)) {
            v2_1 = new com.yunke.tts.TTSCacheManager$warmupCache$1(this, p36);
        } else {
            v2_1 = ((com.yunke.tts.TTSCacheManager$warmupCache$1) p36);
            Object v3_2 = ((com.yunke.tts.TTSCacheManager$warmupCache$1) p36).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.tts.TTSCacheManager$warmupCache$1) p36).label = (v3_2 - -2147483648);
            }
        }
        timber.log.Timber$a v13_1;
        Object v1_2;
        java.util.Iterator v8_2;
        String v4_1;
        String v11_2;
        String v0_14;
        String v12_5;
        String v9_2;
        int v14_1;
        String v12_1;
        java.util.Iterator v10_2;
        Object v1_3 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.a.e();
        String v4_2 = v2_1.label;
        int v5_0 = 3;
        if (v4_2 == null) {
            Object v1_8;
            kotlin.e.b(v1_3);
            if (p34 != null) {
                v1_8 = p34;
            } else {
                v1_8 = this.e;
            }
            java.util.Iterator v8_3;
            if (p35 != null) {
                v8_3 = p35;
            } else {
                v8_3 = new com.yunke.tts.ITTSClient$TTSConfig(p31, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2046, 0);
            }
            v9_2 = v2_1;
            v10_2 = p30.iterator();
            v11_2 = v8_3;
            v2_1 = p32;
            v4_1 = p33;
            v8_2 = v1_8;
            v1_2 = p31;
            while (v10_2.hasNext()) {
                v12_5 = ((String) v10_2.next());
                if (!kotlin.text.StringsKt__StringsKt.W(v12_5)) {
                    timber.log.Timber$a v13_3 = v0_0.j(v12_5, v1_2, v2_1, v11_2);
                    v9_2.L$0 = v0_0;
                    v9_2.L$1 = v1_2;
                    v9_2.L$2 = v2_1;
                    v9_2.L$3 = v4_1;
                    v9_2.L$4 = v8_2;
                    v9_2.L$5 = v11_2;
                    v9_2.L$6 = v10_2;
                    v9_2.L$7 = v12_5;
                    v9_2.L$8 = v13_3;
                    v9_2.label = 1;
                    int v14_2 = v0_0.l(v13_3, v9_2);
                    if (v14_2 != v3_1) {
                        v14_1 = v0_0;
                        v0_14 = v13_3;
                        v13_1 = v1_2;
                        v1_3 = v14_2;
                        if (v1_3 == null) {
                            try {
                                v9_2.L$0 = v14_1;
                                v9_2.L$1 = v13_1;
                                v9_2.L$2 = v2_1;
                                v9_2.L$3 = v4_1;
                                v9_2.L$4 = v8_2;
                                v9_2.L$5 = v11_2;
                                v9_2.L$6 = v10_2;
                                v9_2.L$7 = v12_5;
                                v9_2.L$8 = v0_14;
                                v9_2.label = 2;
                                v1_3 = v4_1.a(v12_5, v11_2, v9_2);
                            } catch (String v0_12) {
                                Object v1_6 = v11_2;
                                v11_2 = v4_1;
                                v4_1 = v12_5;
                                String v12_2 = v1_6;
                                v1_2 = v13_1;
                                int v15_0 = v14_1;
                                String v4_3 = kotlin.text.v.d1(v4_1, 20);
                                int v14_5 = new StringBuilder();
                                v14_5.append("缓存预热失败: ");
                                v14_5.append(v4_3);
                                int v5_3 = new Object[0];
                                timber.log.Timber.a.f(v0_12, v14_5.toString(), v5_3);
                                v4_1 = v11_2;
                                v11_2 = v12_2;
                                v0_0 = v15_0;
                                v5_0 = 3;
                            }
                            if (v1_3 != v3_1) {
                                v12_1 = v2_1;
                                v2_1 = v9_2;
                                v9_2 = v11_2;
                                v11_2 = v4_1;
                                v4_1 = v12_5;
                                int v15_2 = v10_2;
                                v10_2 = v8_2;
                                v8_2 = v15_2;
                                Exception v16_0 = v0_14;
                                v15_0 = v14_1;
                                try {
                                    Object v1_7 = ((com.yunke.tts.ITTSClient$a) v1_3);
                                    String v20_0 = v1_7.b();
                                    byte[] v21_0 = v1_7.a();
                                    long v23 = v1_7.c();
                                    String v25 = v1_7.d();
                                    v2_1.L$0 = v15_0;
                                    v2_1.L$1 = v13_1;
                                    v2_1.L$2 = v12_1;
                                    v2_1.L$3 = v11_2;
                                    v2_1.L$4 = v10_2;
                                    v2_1.L$5 = v9_2;
                                    v2_1.L$6 = v8_2;
                                    v2_1.L$7 = v4_1;
                                    v2_1.L$8 = 0;
                                    v2_1.label = v5_0;
                                    String v27 = v2_1;
                                    int v17_0 = v4_1;
                                    java.util.Iterator v26 = v10_2;
                                    String v19_0 = v12_1;
                                    timber.log.Timber$a v18_0 = v13_1;
                                    try {
                                        if (v15_0.t(v16_0, v17_0, v18_0, v19_0, v20_0, v21_0, "mp3", v23, v25, v26, v27) != v3_1) {
                                            v10_2 = v8_2;
                                            v4_1 = v11_2;
                                            v0_0 = v15_0;
                                            v1_2 = v18_0;
                                            v2_1 = v19_0;
                                            v8_2 = v26;
                                            v11_2 = v9_2;
                                            v9_2 = v27;
                                        }
                                    } catch (String v0_12) {
                                        v10_2 = v8_2;
                                        v12_2 = v9_2;
                                        v4_1 = v17_0;
                                        v1_2 = v18_0;
                                        v2_1 = v19_0;
                                        v8_2 = v26;
                                        v9_2 = v27;
                                    }
                                } catch (String v0_12) {
                                    v27 = v2_1;
                                    v26 = v10_2;
                                    v19_0 = v12_1;
                                    v18_0 = v13_1;
                                    v10_2 = v8_2;
                                    v12_2 = v9_2;
                                }
                            }
                        } else {
                            v1_2 = v13_1;
                            v0_0 = v14_1;
                        }
                    }
                }
            }
            return kotlin.l.a;
        } else {
            if (v4_2 == 1) {
                v0_14 = ((String) v2_1.L$8);
                String v4_7 = ((String) v2_1.L$7);
                java.util.Iterator v8_6 = ((java.util.Iterator) v2_1.L$6);
                String v9_5 = ((com.yunke.tts.ITTSClient$TTSConfig) v2_1.L$5);
                java.util.Iterator v10_5 = ((String) v2_1.L$4);
                String v11_5 = ((com.yunke.tts.ITTSClient) v2_1.L$3);
                String v12_8 = ((String) v2_1.L$2);
                v13_1 = ((String) v2_1.L$1);
                v14_1 = ((com.yunke.tts.TTSCacheManager) v2_1.L$0);
                kotlin.e.b(v1_3);
                v9_2 = v2_1;
                v2_1 = v12_8;
                v12_5 = v4_7;
                v4_1 = v11_5;
                v11_2 = v9_5;
                v10_2 = v8_6;
                v8_2 = v10_5;
            } else {
                try {
                    if (v4_2 == 2) {
                        v0_14 = ((String) v2_1.L$8);
                        v4_1 = ((String) v2_1.L$7);
                        v8_2 = ((java.util.Iterator) v2_1.L$6);
                        v9_2 = ((com.yunke.tts.ITTSClient$TTSConfig) v2_1.L$5);
                        v10_2 = ((String) v2_1.L$4);
                        v11_2 = ((com.yunke.tts.ITTSClient) v2_1.L$3);
                        v12_1 = ((String) v2_1.L$2);
                        v13_1 = ((String) v2_1.L$1);
                        v14_1 = ((com.yunke.tts.TTSCacheManager) v2_1.L$0);
                        kotlin.e.b(v1_3);
                    } else {
                        if (v4_2 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            java.util.Iterator v8_1 = ((java.util.Iterator) v2_1.L$6);
                            String v9_1 = ((com.yunke.tts.ITTSClient$TTSConfig) v2_1.L$5);
                            java.util.Iterator v10_1 = ((String) v2_1.L$4);
                            String v11_1 = ((com.yunke.tts.ITTSClient) v2_1.L$3);
                            v12_1 = ((String) v2_1.L$2);
                            v13_1 = ((String) v2_1.L$1);
                            v14_1 = ((com.yunke.tts.TTSCacheManager) v2_1.L$0);
                            kotlin.e.b(v1_3);
                            v10_2 = v8_1;
                            v8_2 = v10_1;
                            v4_1 = v11_1;
                            v1_2 = v13_1;
                            v0_0 = v14_1;
                            v11_2 = v9_1;
                            v9_2 = v2_1;
                            v2_1 = v12_1;
                        }
                    }
                } catch (String v0_12) {
                    Object v1_4 = v9_2;
                    v9_2 = v2_1;
                    v2_1 = v12_1;
                    v12_2 = v1_4;
                    Object v1_5 = v10_2;
                    v10_2 = v8_2;
                    v8_2 = v1_5;
                }
            }
        }
        return v3_1;
    }
}
