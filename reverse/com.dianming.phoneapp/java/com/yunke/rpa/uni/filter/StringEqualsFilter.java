package com.yunke.rpa.uni.filter;
public class StringEqualsFilter implements com.yunke.rpa.uni.filter.Filter {
    private final String a;
    private final com.yunke.rpa.uni.filter.KeyGetter b;

    public StringEqualsFilter(String p2, com.yunke.rpa.uni.filter.KeyGetter p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mValue");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mKeyGetter");
        this.a = p2;
        this.b = p3;
        return;
    }

    public boolean a(com.yunke.rpa.uni.UiObject p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "node");
        int v2_2 = this.b.a(p2);
        if (v2_2 == 0) {
            return 0;
        } else {
            return kotlin.jvm.internal.Intrinsics.areEqual(v2_2, this.a);
        }
    }

    public String toString()
    {
        String v0_0 = this.b;
        String v1 = this.a;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(v0_0);
        v2_1.append("(\"");
        v2_1.append(v1);
        v2_1.append("\")");
        return v2_1.toString();
    }
}
