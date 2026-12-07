package com.yunke.rpa.filter;
public final class IntFilter implements o3.c {
    public static final com.yunke.rpa.filter.IntFilter$Companion Companion;
    public static final com.yunke.rpa.filter.IntFilter$c c;
    public static final com.yunke.rpa.filter.IntFilter$c d;
    public final com.yunke.rpa.filter.IntFilter$c a;
    public final int b;

    static IntFilter()
    {
        com.yunke.rpa.filter.IntFilter.Companion = new com.yunke.rpa.filter.IntFilter$Companion(0);
        com.yunke.rpa.filter.IntFilter.c = new com.yunke.rpa.filter.IntFilter$a();
        com.yunke.rpa.filter.IntFilter.d = new com.yunke.rpa.filter.IntFilter$b();
        return;
    }

    public IntFilter(com.yunke.rpa.filter.IntFilter$c p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mIntProperty");
        this.a = p2;
        this.b = p3;
        return;
    }

    public static final synthetic com.yunke.rpa.filter.IntFilter$c b()
    {
        return com.yunke.rpa.filter.IntFilter.c;
    }

    public static final synthetic com.yunke.rpa.filter.IntFilter$c c()
    {
        return com.yunke.rpa.filter.IntFilter.d;
    }

    public boolean a(com.yunke.rpa.model.UiObject p2)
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
        String v2_1 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_0);
        v1_1.append("(");
        v1_1.append(v2_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
