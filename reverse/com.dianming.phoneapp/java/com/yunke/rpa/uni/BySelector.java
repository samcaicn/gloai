package com.yunke.rpa.uni;
public final class BySelector {
    private final com.yunke.rpa.uni.filter.Selector a;
    private com.yunke.rpa.uni.search.SearchAlgorithm b;
    private boolean c;

    public BySelector()
    {
        this.a = new com.yunke.rpa.uni.filter.Selector();
        this.b = com.yunke.rpa.uni.search.BFS.a;
        return;
    }

    private final void D()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            throw new IllegalThreadStateException("不能在ui线程执行阻塞操作, 请在子线程或子脚本执行findOne()或untilFind()");
        } else {
            return;
        }
    }

    public static synthetic java.util.List G(com.yunke.rpa.uni.BySelector p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 2147483647;
        }
        return p0.F(p1);
    }

    public static synthetic java.util.List J(com.yunke.rpa.uni.BySelector p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 2147483647;
        }
        return p0.I(p1);
    }

    private final java.util.List L(com.yunke.rpa.uni.UiObject p3, int p4)
    {
        if (p3 != null) {
            return this.b.a(p3, this.a, p4);
        } else {
            com.yunke.util.LogUtils.a.j("传入的节点为空");
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public static synthetic com.yunke.rpa.uni.UiObject O(com.yunke.rpa.uni.BySelector p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.N(p1);
    }

    public static synthetic com.yunke.rpa.uni.UiObject Q(com.yunke.rpa.uni.BySelector p0, long p1, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 500;
        }
        return p0.P(p1);
    }

    public static synthetic Object m0(com.yunke.rpa.uni.BySelector p0, long p1, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 500;
        }
        return p0.l0(p1, p3);
    }

    public static synthetic com.yunke.rpa.uni.BySelector v0(com.yunke.rpa.uni.BySelector p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        return p0.u0(p1);
    }

    public final com.yunke.rpa.uni.BySelector A(boolean p4)
    {
        this.a.b(new com.yunke.rpa.uni.filter.BooleanFilter(com.yunke.rpa.uni.filter.BooleanFilter.c.h(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector B(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.i(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector C(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.j(), p4));
        return this;
    }

    public final java.util.List E()
    {
        return com.yunke.rpa.uni.BySelector.G(this, 0, 1, 0);
    }

    public final java.util.List F(int p8)
    {
        java.util.ArrayList v2_4;
        java.util.Iterator v1_1 = m3.b.b();
        if (v1_1 == null) {
            v2_4 = 0;
        } else {
            v2_4 = v1_1.a();
        }
        if (v2_4 != null) {
            java.util.Iterator v1_0 = v1_1.a().c();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "device.bridge.windowRoot()");
            if (!v1_0.isEmpty()) {
                java.util.ArrayList v2_3 = new java.util.ArrayList();
                java.util.Iterator v1_2 = v1_0.iterator();
                while (v1_2.hasNext()) {
                    int v3_2 = ((android.view.accessibility.AccessibilityNodeInfo) v1_2.next());
                    if (v3_2 != 0) {
                        try {
                            v2_3.addAll(this.b.a(com.yunke.rpa.uni.UiObject.c.a(v3_2), this.a, (p8 - v2_3.size())));
                        } catch (int v3_5) {
                            int v3_6 = v3_5.getMessage();
                            StringBuilder v5_3 = new StringBuilder();
                            v5_3.append("搜索根节点时发生异常: ");
                            v5_3.append(v3_6);
                            com.yunke.util.LogUtils.a.c(v5_3.toString());
                        }
                        if (v2_3.size() >= p8) {
                            break;
                        }
                    }
                }
                return v2_3;
            } else {
                return 0;
            }
        } else {
            com.yunke.util.LogUtils.a.j("AccessibilityDevice或bridge为空");
            return 0;
        }
    }

    public final java.util.List H()
    {
        return com.yunke.rpa.uni.BySelector.J(this, 0, 1, 0);
    }

    public final java.util.List I(int p8)
    {
        java.util.ArrayList v2_4;
        java.util.Iterator v1_1 = m3.b.b();
        if (v1_1 == null) {
            v2_4 = 0;
        } else {
            v2_4 = v1_1.a();
        }
        if (v2_4 != null) {
            java.util.Iterator v1_0 = v1_1.a().e();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "device.bridge.windowRoots()");
            if (!v1_0.isEmpty()) {
                java.util.ArrayList v2_3 = new java.util.ArrayList();
                java.util.Iterator v1_2 = v1_0.iterator();
                while (v1_2.hasNext()) {
                    int v3_2 = ((android.view.accessibility.AccessibilityNodeInfo) v1_2.next());
                    if (v3_2 != 0) {
                        try {
                            v2_3.addAll(this.b.a(com.yunke.rpa.uni.UiObject.c.a(v3_2), this.a, (p8 - v2_3.size())));
                        } catch (int v3_5) {
                            int v3_6 = v3_5.getMessage();
                            StringBuilder v5_3 = new StringBuilder();
                            v5_3.append("搜索根节点时发生异常: ");
                            v5_3.append(v3_6);
                            com.yunke.util.LogUtils.a.c(v5_3.toString());
                        }
                        if (v2_3.size() >= p8) {
                            break;
                        }
                    }
                }
                return v2_3;
            } else {
                return 0;
            }
        } else {
            com.yunke.util.LogUtils.a.j("AccessibilityDevice或bridge为空");
            return 0;
        }
    }

    public final java.util.List K(com.yunke.rpa.uni.UiObject p4)
    {
        if (p4 != null) {
            return this.b.a(p4, this.a, 2147483647);
        } else {
            com.yunke.util.LogUtils.a.j("传入的节点为空");
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final com.yunke.rpa.uni.UiObject M()
    {
        return com.yunke.rpa.uni.BySelector.O(this, 0, 1, 0);
    }

    public final com.yunke.rpa.uni.UiObject N(int p3)
    {
        java.util.List v0_1 = this.F((p3 + 1));
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
        if (p3 < v0_1.size()) {
            return ((com.yunke.rpa.uni.UiObject) v0_1.get(p3));
        } else {
            return 0;
        }
    }

    public final com.yunke.rpa.uni.UiObject P(long p8)
    {
        java.util.List v0_5;
        if (!this.c) {
            v0_5 = this.F(1);
        } else {
            v0_5 = this.I(1);
        }
        long v2 = android.os.SystemClock.uptimeMillis();
        while ((v0_5 == null) || (v0_5.isEmpty())) {
            Thread.currentThread().isInterrupted();
            java.util.List v0_2 = p8 cmp 0;
            if (v0_2 >= null) {
                if ((v0_2 <= null) || ((android.os.SystemClock.uptimeMillis() - v2) <= p8)) {
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException) {
                    }
                    if (!this.c) {
                        v0_5 = this.F(1);
                    } else {
                        v0_5 = this.I(1);
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return ((com.yunke.rpa.uni.UiObject) v0_5.get(0));
    }

    public final com.yunke.rpa.uni.UiObject R(com.yunke.rpa.uni.UiObject p2)
    {
        com.yunke.rpa.uni.UiObject v2_2 = this.L(p2, 1);
        if (!v2_2.isEmpty()) {
            return ((com.yunke.rpa.uni.UiObject) v2_2.get(0));
        } else {
            return 0;
        }
    }

    public final com.yunke.rpa.uni.UiObject S()
    {
        java.util.List v1_1 = this.F(1);
        long v2 = android.os.SystemClock.uptimeMillis();
        while ((v1_1 == null) || (v1_1.isEmpty())) {
            Thread.currentThread().isInterrupted();
            if ((android.os.SystemClock.uptimeMillis() - v2) <= ((long) 2500)) {
                try {
                    Thread.sleep(50);
                } catch (InterruptedException) {
                }
                v1_1 = this.F(1);
            } else {
                return 0;
            }
        }
        return ((com.yunke.rpa.uni.UiObject) v1_1.get(0));
    }

    public final com.yunke.rpa.uni.BySelector T(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.k(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector U(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.l(), p4));
        return this;
    }

    public com.yunke.rpa.uni.BySelector V(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.a.b(com.yunke.rpa.uni.filter.IdFilter.a.c(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector W(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.a.b(com.yunke.rpa.uni.filter.IdFilter.a.a(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector X(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.a.b(com.yunke.rpa.uni.filter.IdFilter.a.b(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector Y(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.a.b(com.yunke.rpa.uni.filter.IdFilter.a.d(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector Z(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.a.b(com.yunke.rpa.uni.filter.IdFilter.a.e(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector a(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.b(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector a0(int p4)
    {
        this.a.b(new com.yunke.rpa.uni.filter.IntFilter(com.yunke.rpa.uni.filter.IntFilter.c.b(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector b(String p2)
    {
        com.yunke.rpa.uni.search.BFS v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "algorithm");
        if (!android.text.TextUtils.equals(p2, "DFS")) {
            v2_2 = com.yunke.rpa.uni.search.BFS.a;
        } else {
            v2_2 = com.yunke.rpa.uni.search.DFS.a;
        }
        this.b = v2_2;
        return this;
    }

    public final com.yunke.rpa.uni.BySelector b0(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.m(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector c(int p4, int p5, int p6, int p7)
    {
        this.a.b(new com.yunke.rpa.uni.filter.BoundsFilter(new android.graphics.Rect(p4, p5, p6, p7), 0));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector c0(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.n(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector d(android.graphics.Rect p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rect");
        this.a.b(new com.yunke.rpa.uni.filter.BoundsFilter(p4, 0));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector d0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "packageName");
        this.a.b(com.yunke.rpa.uni.filter.PackageNameFilter.a.c(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector e(int p4, int p5, int p6, int p7)
    {
        this.a.b(new com.yunke.rpa.uni.filter.BoundsFilter(new android.graphics.Rect(p4, p5, p6, p7), 4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector e0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "str");
        this.a.b(com.yunke.rpa.uni.filter.PackageNameFilter.a.a(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector f(android.graphics.Rect p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rect");
        this.a.b(new com.yunke.rpa.uni.filter.BoundsFilter(p4, 4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector f0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "suffix");
        this.a.b(com.yunke.rpa.uni.filter.PackageNameFilter.a.b(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector g(android.graphics.Rect p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rect");
        this.a.b(new com.yunke.rpa.uni.filter.BoundsFilter(p4, 2));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector g0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "regex");
        this.a.b(com.yunke.rpa.uni.filter.PackageNameFilter.a.d(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector h(int p4, int p5, int p6, int p7)
    {
        this.a.b(new com.yunke.rpa.uni.filter.BoundsFilter(new android.graphics.Rect(p4, p5, p6, p7), 3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector h0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "prefix");
        this.a.b(com.yunke.rpa.uni.filter.PackageNameFilter.a.e(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector i(android.graphics.Rect p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rect");
        this.a.b(new com.yunke.rpa.uni.filter.BoundsFilter(p4, 3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector i0(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.o(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector j(android.graphics.Rect p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rect");
        this.a.b(new com.yunke.rpa.uni.filter.BoundsFilter(p4, 1));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector j0(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.p(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector k(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.c(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector k0(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.q(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector l(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.d(), p4));
        return this;
    }

    public final Object l0(long p12, kotlin.coroutines.Continuation p14)
    {
        String v0_2;
        if (!(p14 instanceof com.yunke.rpa.uni.BySelector$a)) {
            v0_2 = new com.yunke.rpa.uni.BySelector$a(this, p14);
        } else {
            v0_2 = ((com.yunke.rpa.uni.BySelector$a) p14);
            Object v1_2 = ((com.yunke.rpa.uni.BySelector$a) p14).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.uni.BySelector$a) p14).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.BySelector v2_1;
        Object v12_1;
        Object v14_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.BySelector v2_0 = v0_2.e;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v14_1);
                if (p12 > 0) {
                    v2_1 = this;
                    v12_1 = (android.os.SystemClock.uptimeMillis() + p12);
                } else {
                    Object v12_3;
                    if (!this.c) {
                        v12_3 = this.F(1);
                    } else {
                        v12_3 = this.I(1);
                    }
                    if (v12_3 == null) {
                        return 0;
                    } else {
                        return ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.firstOrNull(v12_3));
                    }
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v12_1 = v0_2.b;
                    v2_1 = ((com.yunke.rpa.uni.BySelector) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v14_1);
                }
            }
        } catch (Object v12_9) {
            Object v12_10 = v12_9.getMessage();
            Object v14_8 = new StringBuilder();
            v14_8.append("查找UI对象时发生错误: ");
            v14_8.append(v12_10);
            com.yunke.util.LogUtils.a.c(v14_8.toString());
            return 0;
        }
        do {
            Object v14_4;
            if (!v2_1.c) {
                v14_4 = v2_1.F(1);
            } else {
                v14_4 = v2_1.I(1);
            }
            if (v14_4 != null) {
                if (!v14_4.isEmpty()) {
                    return kotlin.collections.CollectionsKt.first(v14_4);
                } else {
                }
            }
            long v7_4 = (v12_1 - android.os.SystemClock.uptimeMillis());
            if (v7_4 > 0) {
                long v7_5 = Math.min(16, v7_4);
                v0_2.a = v2_1;
                v0_2.b = v12_1;
                v0_2.e = 1;
            } else {
                return 0;
            }
        } while(kotlinx.coroutines.DelayKt.delay(v7_5, v0_2) != v1_1);
        return v1_1;
    }

    public final com.yunke.rpa.uni.BySelector m(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "clazz");
        this.a.b(com.yunke.rpa.uni.filter.ClassNameFilters.a.c(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector n(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "clazz");
        this.a.b(com.yunke.rpa.uni.filter.ClassNameFilters.a.a(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector n0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        this.a.b(com.yunke.rpa.uni.filter.TextFilters.a.c(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector o(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "clazz");
        this.a.b(com.yunke.rpa.uni.filter.ClassNameFilters.a.b(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector o0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "str");
        this.a.b(com.yunke.rpa.uni.filter.TextFilters.a.a(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector p(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "clazz");
        this.a.b(com.yunke.rpa.uni.filter.ClassNameFilters.a.d(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector p0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "suffix");
        this.a.b(com.yunke.rpa.uni.filter.TextFilters.a.b(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector q(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "clazz");
        this.a.b(com.yunke.rpa.uni.filter.ClassNameFilters.a.e(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector q0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "regex");
        this.a.b(com.yunke.rpa.uni.filter.TextFilters.a.d(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector r(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.e(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector r0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "prefix");
        this.a.b(com.yunke.rpa.uni.filter.TextFilters.a.e(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector s(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.f(), p4));
        return this;
    }

    public final java.util.List s0()
    {
        java.util.List v3_2 = com.yunke.rpa.uni.BySelector.G(this, 0, 1, 0);
        while ((v3_2 == null) || (v3_2.isEmpty())) {
            Thread.currentThread().isInterrupted();
            try {
                Thread.sleep(50);
            } catch (InterruptedException) {
            }
            v3_2 = com.yunke.rpa.uni.BySelector.G(this, 0, 1, 0);
        }
        return v3_2;
    }

    public final com.yunke.rpa.uni.BySelector t(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.g(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.UiObject t0()
    {
        return this.P(-1);
    }

    public final com.yunke.rpa.uni.BySelector u(int p4)
    {
        this.a.b(new com.yunke.rpa.uni.filter.IntFilter(com.yunke.rpa.uni.filter.IntFilter.c.a(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector u0(boolean p1)
    {
        this.c = p1;
        return this;
    }

    public final com.yunke.rpa.uni.BySelector v(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "desc");
        this.a.b(com.yunke.rpa.uni.filter.DescFilters.a.c(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector w(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "str");
        this.a.b(com.yunke.rpa.uni.filter.DescFilters.a.a(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector w0(boolean p4)
    {
        com.yunke.rpa.uni.filter.BooleanFilter$Companion v1 = com.yunke.rpa.uni.filter.BooleanFilter.c;
        this.a.b(v1.a(v1.r(), p4));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector x(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "suffix");
        this.a.b(com.yunke.rpa.uni.filter.DescFilters.a.b(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector y(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "regex");
        this.a.b(com.yunke.rpa.uni.filter.DescFilters.a.d(p3));
        return this;
    }

    public final com.yunke.rpa.uni.BySelector z(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "prefix");
        this.a.b(com.yunke.rpa.uni.filter.DescFilters.a.e(p3));
        return this;
    }
}
