package com.yunke.rpa.util;
public final class BySelector {
    public final o3.g a;
    public com.yunke.rpa.search.SearchAlgorithm b;
    public String c;

    public BySelector()
    {
        this.a = new o3.g();
        this.b = com.yunke.rpa.search.a.a;
        return;
    }

    public static synthetic java.util.List o(com.yunke.rpa.util.BySelector p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 2147483647;
        }
        return p0.n(p1);
    }

    public static synthetic com.yunke.rpa.model.UiObject t(com.yunke.rpa.util.BySelector p0, long p1, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 500;
        }
        return p0.s(p1);
    }

    public static synthetic Object w(com.yunke.rpa.util.BySelector p0, long p1, kotlin.coroutines.c p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 500;
        }
        return p0.v(p1, p3);
    }

    public final com.yunke.rpa.util.BySelector A(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.a.b(o3.d.a.b(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector B(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.a.b(o3.d.a.d(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector C(int p4)
    {
        this.a.b(new com.yunke.rpa.filter.IntFilter(com.yunke.rpa.filter.IntFilter.Companion.getINDEX_IN_PARENT(), p4));
        return this;
    }

    public final com.yunke.rpa.util.BySelector D(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "packageName");
        this.a.b(o3.f.a.a(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector E(boolean p4)
    {
        com.yunke.rpa.filter.BooleanFilter$Companion v1 = com.yunke.rpa.filter.BooleanFilter.Companion;
        this.a.b(v1.get(v1.getSCROLLABLE(), p4));
        return this;
    }

    public final com.yunke.rpa.util.BySelector F(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        this.a.b(o3.n.a.c(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector G(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "str");
        this.a.b(o3.n.a.a(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector H(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "suffix");
        this.a.b(o3.n.a.b(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector I(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "list");
        this.a.b(o3.n.a.d(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector J(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "regex");
        this.a.b(o3.n.a.e(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector K(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "prefix");
        this.a.b(o3.n.a.f(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector L(boolean p4)
    {
        com.yunke.rpa.filter.BooleanFilter$Companion v1 = com.yunke.rpa.filter.BooleanFilter.Companion;
        this.a.b(v1.get(v1.getVISIBLE_TO_USER(), p4));
        return this;
    }

    public final com.yunke.rpa.util.BySelector a(String p2)
    {
        com.yunke.rpa.search.a v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "algorithm");
        if (!android.text.TextUtils.equals(p2, "DFS")) {
            v2_2 = com.yunke.rpa.search.a.a;
        } else {
            v2_2 = com.yunke.rpa.search.b.a;
        }
        this.b = v2_2;
        return this;
    }

    public final com.yunke.rpa.util.BySelector b(android.graphics.Rect p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rect");
        this.a.b(new com.yunke.rpa.filter.BoundsFilter(p4, 4));
        return this;
    }

    public final com.yunke.rpa.util.BySelector c(int p4, int p5, int p6, int p7)
    {
        this.a.b(new com.yunke.rpa.filter.BoundsFilter(new android.graphics.Rect(p4, p5, p6, p7), 3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector d(android.graphics.Rect p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rect");
        this.a.b(new com.yunke.rpa.filter.BoundsFilter(p4, 3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector e(android.graphics.Rect p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rect");
        this.a.b(new com.yunke.rpa.filter.BoundsFilter(p4, 1));
        return this;
    }

    public final com.yunke.rpa.util.BySelector f(boolean p4)
    {
        com.yunke.rpa.filter.BooleanFilter$Companion v1 = com.yunke.rpa.filter.BooleanFilter.Companion;
        this.a.b(v1.get(v1.getCHECKED(), p4));
        return this;
    }

    public final com.yunke.rpa.util.BySelector g(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "clazz");
        this.a.b(o3.a.a.a(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector h(boolean p4)
    {
        com.yunke.rpa.filter.BooleanFilter$Companion v1 = com.yunke.rpa.filter.BooleanFilter.Companion;
        this.a.b(v1.get(v1.getCLICKABLE(), p4));
        return this;
    }

    public final com.yunke.rpa.util.BySelector i(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "desc");
        this.a.b(o3.b.a.c(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector j(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "str");
        this.a.b(o3.b.a.a(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector k(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "suffix");
        this.a.b(o3.b.a.b(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector l(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "regex");
        this.a.b(o3.b.a.d(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector m(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "prefix");
        this.a.b(o3.b.a.e(p3));
        return this;
    }

    public final java.util.List n(int p11)
    {
        java.util.Iterator v0_2;
        if (this.c == null) {
            v0_2 = n3.d.c().b().f();
        } else {
            v0_2 = n3.d.c().b().g(this.c);
        }
        java.util.ArrayList v1_1 = 0;
        this.c = 0;
        if ((v0_2 != null) && (!v0_2.isEmpty())) {
            v1_1 = new java.util.ArrayList();
            java.util.Iterator v0_3 = v0_2.iterator();
            while (v0_3.hasNext()) {
                int v2_3 = ((android.view.accessibility.AccessibilityNodeInfo) v0_3.next());
                if (v2_3 != 0) {
                    v1_1.addAll(com.yunke.rpa.search.SearchAlgorithm$a.a(this.b, com.yunke.rpa.model.UiObject.Companion.createRoot(v2_3), this.a, (p11 - v1_1.size()), 0, 8, 0));
                    if (v1_1.size() >= p11) {
                        break;
                    }
                }
            }
        }
        return v1_1;
    }

    public final java.util.List p(int p11)
    {
        java.util.Iterator v0_3 = n3.d.c().b().b();
        java.util.ArrayList v1_1 = 0;
        this.c = 0;
        if ((v0_3 != null) && (!v0_3.isEmpty())) {
            v1_1 = new java.util.ArrayList();
            java.util.Iterator v0_1 = v0_3.iterator();
            while (v0_1.hasNext()) {
                int v2_3 = ((android.view.accessibility.AccessibilityNodeInfo) v0_1.next());
                if (v2_3 != 0) {
                    v1_1.addAll(com.yunke.rpa.search.SearchAlgorithm$a.a(this.b, com.yunke.rpa.model.UiObject.Companion.createRoot(v2_3), this.a, (p11 - v1_1.size()), 0, 8, 0));
                    if (v1_1.size() >= p11) {
                        break;
                    }
                }
            }
        }
        return v1_1;
    }

    public final java.util.List q(com.yunke.rpa.model.UiObject p8)
    {
        com.yunke.rpa.search.SearchAlgorithm v0 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p8);
        return com.yunke.rpa.search.SearchAlgorithm$a.a(v0, p8, this.a, 2147483647, 0, 8, 0);
    }

    public final java.util.List r(com.yunke.rpa.model.UiObject p8, int p9)
    {
        com.yunke.rpa.search.SearchAlgorithm v0 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p8);
        return com.yunke.rpa.search.SearchAlgorithm$a.a(v0, p8, this.a, p9, 0, 8, 0);
    }

    public final com.yunke.rpa.model.UiObject s(long p10)
    {
        java.util.List v1_2 = this.n(1);
        long v2 = System.currentTimeMillis();
        while ((v1_2 == null) || (v1_2.isEmpty())) {
            if (!Thread.currentThread().isInterrupted()) {
                java.util.List v1_3 = p10 cmp 0;
                if ((v1_3 <= null) || ((System.currentTimeMillis() - v2) <= p10)) {
                    if ((v1_3 > null) || ((System.currentTimeMillis() - v2) <= 30000)) {
                        try {
                            Thread.sleep(400);
                            v1_2 = this.n(1);
                        } catch (InterruptedException) {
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
        return ((com.yunke.rpa.model.UiObject) kotlin.collections.CollectionsKt___CollectionsKt.d0(v1_2));
    }

    public final com.yunke.rpa.model.UiObject u(long p8)
    {
        java.util.List v1_2 = this.p(1);
        long v2 = System.currentTimeMillis();
        while ((v1_2 == null) || (v1_2.isEmpty())) {
            if (!Thread.currentThread().isInterrupted()) {
                if ((p8 <= 0) || ((System.currentTimeMillis() - v2) <= p8)) {
                    try {
                        Thread.sleep(500);
                        v1_2 = this.p(1);
                    } catch (InterruptedException) {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return ((com.yunke.rpa.model.UiObject) kotlin.collections.CollectionsKt___CollectionsKt.d0(v1_2));
    }

    public final Object v(long p13, kotlin.coroutines.c p15)
    {
        com.yunke.rpa.util.BySelector$findOneKt$1 v0_2;
        if (!(p15 instanceof com.yunke.rpa.util.BySelector$findOneKt$1)) {
            v0_2 = new com.yunke.rpa.util.BySelector$findOneKt$1(this, p15);
        } else {
            v0_2 = ((com.yunke.rpa.util.BySelector$findOneKt$1) p15);
            Object v1_2 = ((com.yunke.rpa.util.BySelector$findOneKt$1) p15).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.util.BySelector$findOneKt$1) p15).label = (v1_2 - -2147483648);
            }
        }
        Object v12_1;
        Object v15_2;
        long v4_1;
        com.yunke.rpa.util.BySelector v14_0;
        Object v15_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v15_1);
            v15_2 = this.n(1);
            v14_0 = this;
            v12_1 = System.currentTimeMillis();
            v4_1 = p13;
        } else {
            if (v2_0 != 1) {
                Object v12_2 = new IllegalStateException;
                v12_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v12_2;
            } else {
                v12_1 = v0_2.J$1;
                v4_1 = v0_2.J$0;
                v14_0 = ((com.yunke.rpa.util.BySelector) v0_2.L$0);
                kotlin.e.b(v15_1);
                v15_2 = v14_0.n(1);
            }
        }
        if ((v15_2 != null) && (!v15_2.isEmpty())) {
            return kotlin.collections.CollectionsKt___CollectionsKt.d0(v15_2);
        } else {
            Object v15_3 = v4_1 cmp 0;
            if ((v15_3 <= null) || ((System.currentTimeMillis() - v12_1) <= v4_1)) {
                if ((v15_3 > null) || ((System.currentTimeMillis() - v12_1) <= 30000)) {
                    v0_2.L$0 = v14_0;
                    v0_2.J$0 = v4_1;
                    v0_2.J$1 = v12_1;
                    v0_2.label = 1;
                    if (kotlinx.coroutines.DelayKt.b(500, v0_2) != v1_1) {
                    } else {
                        return v1_1;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
    }

    public final com.yunke.rpa.model.UiObject x(com.yunke.rpa.model.UiObject p2)
    {
        com.yunke.rpa.model.UiObject v1_2 = this.r(p2, 1);
        if (!v1_2.isEmpty()) {
            return ((com.yunke.rpa.model.UiObject) v1_2.get(0));
        } else {
            return 0;
        }
    }

    public final com.yunke.rpa.util.BySelector y(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.a.b(o3.d.a.c(p3));
        return this;
    }

    public final com.yunke.rpa.util.BySelector z(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.a.b(o3.d.a.a(p3));
        return this;
    }
}
