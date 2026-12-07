package com.yunke.rpa.uni.filter;
public final class StringStartsWithFilter implements com.yunke.rpa.uni.filter.Filter {
    private final String a;
    private final com.yunke.rpa.uni.filter.KeyGetter b;

    public StringStartsWithFilter(String p2, com.yunke.rpa.uni.filter.KeyGetter p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mPrefix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mKeyGetter");
        this.a = p2;
        this.b = p3;
        return;
    }

    public boolean a(com.yunke.rpa.uni.UiObject p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "node");
        int v5_3 = this.b.a(p5);
        if ((v5_3 == 0) || (!kotlin.text.StringsKt.startsWith$default(v5_3, this.a, 0, 2, 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    public String toString()
    {
        String v0_0 = this.b;
        String v1 = this.a;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(v0_0);
        v2_1.append("StartsWith(\"");
        v2_1.append(v1);
        v2_1.append("\")");
        return v2_1.toString();
    }
}
