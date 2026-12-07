package com.yunke.rpa.uni.filter;
public final class Selector implements com.yunke.rpa.uni.filter.Filter {
    private final java.util.LinkedList a;

    public Selector()
    {
        this.a = new java.util.LinkedList();
        return;
    }

    public boolean a(com.yunke.rpa.uni.UiObject p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "node");
        java.util.Iterator v0_2 = this.a.iterator();
        while (v0_2.hasNext()) {
            if (!((com.yunke.rpa.uni.filter.Filter) v0_2.next()).a(p3)) {
                return 0;
            }
        }
        return 1;
    }

    public final void b(com.yunke.rpa.uni.filter.Filter p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "filter");
        this.a.add(p2);
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        String v1_4 = this.a.iterator();
        while (v1_4.hasNext()) {
            v0_1.append(((com.yunke.rpa.uni.filter.Filter) v1_4.next()).toString());
            v0_1.append(".");
        }
        if (v0_1.length() > 0) {
            v0_1.deleteCharAt((v0_1.length() - 1));
        }
        String v0_2 = v0_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "str.toString()");
        return v0_2;
    }
}
