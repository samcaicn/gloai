package com.yunke.rpa.uni.filter;
public final class BooleanFilter implements com.yunke.rpa.uni.filter.Filter {
    public static final com.yunke.rpa.uni.filter.BooleanFilter$Companion c;
    private static final java.util.HashMap d;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier e;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier f;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier g;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier h;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier i;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier j;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier k;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier l;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier m;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier n;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier o;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier p;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier q;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier r;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier s;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier t;
    private static final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier u;
    private final com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier a;
    private final boolean b;

    static BooleanFilter()
    {
        com.yunke.rpa.uni.filter.BooleanFilter.c = new com.yunke.rpa.uni.filter.BooleanFilter$Companion(0);
        com.yunke.rpa.uni.filter.BooleanFilter.d = new java.util.HashMap();
        com.yunke.rpa.uni.filter.BooleanFilter.e = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$CHECKABLE$1();
        com.yunke.rpa.uni.filter.BooleanFilter.f = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$CHECKED$1();
        com.yunke.rpa.uni.filter.BooleanFilter.g = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$FOCUSABLE$1();
        com.yunke.rpa.uni.filter.BooleanFilter.h = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$FOCUSED$1();
        com.yunke.rpa.uni.filter.BooleanFilter.i = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$VISIBLE_TO_USER$1();
        com.yunke.rpa.uni.filter.BooleanFilter.j = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$ACCESSIBILITY_FOCUSED$1();
        com.yunke.rpa.uni.filter.BooleanFilter.k = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$SELECTED$1();
        com.yunke.rpa.uni.filter.BooleanFilter.l = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$CLICKABLE$1();
        com.yunke.rpa.uni.filter.BooleanFilter.m = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$LONG_CLICKABLE$1();
        com.yunke.rpa.uni.filter.BooleanFilter.n = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$ENABLED$1();
        com.yunke.rpa.uni.filter.BooleanFilter.o = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$PASSWORD$1();
        com.yunke.rpa.uni.filter.BooleanFilter.p = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$SCROLLABLE$1();
        com.yunke.rpa.uni.filter.BooleanFilter.q = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$EDITABLE$1();
        com.yunke.rpa.uni.filter.BooleanFilter.r = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$CONTENT_INVALID$1();
        com.yunke.rpa.uni.filter.BooleanFilter.s = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$CONTEXT_CLICKABLE$1();
        com.yunke.rpa.uni.filter.BooleanFilter.t = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$MULTI_LINE$1();
        com.yunke.rpa.uni.filter.BooleanFilter.u = new com.yunke.rpa.uni.filter.BooleanFilter$Companion$DISMISSABLE$1();
        return;
    }

    public BooleanFilter(com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mBooleanSupplier");
        this.a = p2;
        this.b = p3;
        return;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier b()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.j;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier c()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.e;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier d()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.f;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier e()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.l;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier f()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.r;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier g()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.s;
    }

    public static final synthetic java.util.HashMap h()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.d;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier i()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.u;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier j()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.q;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier k()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.n;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier l()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.g;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier m()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.h;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier n()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.m;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier o()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.t;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier p()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.o;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier q()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.p;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier r()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.k;
    }

    public static final synthetic com.yunke.rpa.uni.filter.BooleanFilter$BooleanSupplier s()
    {
        return com.yunke.rpa.uni.filter.BooleanFilter.i;
    }

    public boolean a(com.yunke.rpa.uni.UiObject p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "node");
        if (this.a.a(p2) != this.b) {
            return 0;
        } else {
            return 1;
        }
    }

    public String toString()
    {
        String v0_0 = this.a;
        boolean v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(v0_0);
        v2_1.append("(");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
