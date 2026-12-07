package com.yunke.rpa.uni.filter;
public final class IntFilter implements com.yunke.rpa.uni.filter.Filter {
    public static final com.yunke.rpa.uni.filter.IntFilter$Companion c;
    private static final com.yunke.rpa.uni.filter.IntFilter$IntProperty d;
    private static final com.yunke.rpa.uni.filter.IntFilter$IntProperty e;
    private final com.yunke.rpa.uni.filter.IntFilter$IntProperty a;
    private final int b;

    static IntFilter()
    {
        com.yunke.rpa.uni.filter.IntFilter.c = new com.yunke.rpa.uni.filter.IntFilter$Companion(0);
        com.yunke.rpa.uni.filter.IntFilter.d = new com.yunke.rpa.uni.filter.IntFilter$Companion$DEPTH$1();
        com.yunke.rpa.uni.filter.IntFilter.e = new com.yunke.rpa.uni.filter.IntFilter$Companion$INDEX_IN_PARENT$1();
        return;
    }

    public IntFilter(com.yunke.rpa.uni.filter.IntFilter$IntProperty p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mIntProperty");
        this.a = p2;
        this.b = p3;
        return;
    }

    public static final synthetic com.yunke.rpa.uni.filter.IntFilter$IntProperty b()
    {
        return com.yunke.rpa.uni.filter.IntFilter.d;
    }

    public static final synthetic com.yunke.rpa.uni.filter.IntFilter$IntProperty c()
    {
        return com.yunke.rpa.uni.filter.IntFilter.e;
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
        int v1 = this.b;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(v0_0);
        v2_1.append("(");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
