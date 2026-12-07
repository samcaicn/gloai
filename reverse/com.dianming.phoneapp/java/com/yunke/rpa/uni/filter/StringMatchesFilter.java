package com.yunke.rpa.uni.filter;
public final class StringMatchesFilter implements com.yunke.rpa.uni.filter.Filter {
    private final String a;
    private final com.yunke.rpa.uni.filter.KeyGetter b;

    public StringMatchesFilter(String p2, com.yunke.rpa.uni.filter.KeyGetter p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mRegex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "mKeyGetter");
        this.a = p2;
        this.b = p3;
        return;
    }

    public boolean a(com.yunke.rpa.uni.UiObject p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "node");
        int v3_4 = this.b.a(p3);
        if ((v3_4 == 0) || (!new kotlin.text.Regex(this.a).matches(v3_4))) {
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
        v2_1.append("Matches(\"");
        v2_1.append(v1);
        v2_1.append("\")");
        return v2_1.toString();
    }
}
