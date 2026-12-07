package com.yunke.rpa.uni.filter;
public final class ClassNameFilters {
    public static final com.yunke.rpa.uni.filter.ClassNameFilters a;
    private static final com.yunke.rpa.uni.filter.ClassNameFilters$CLASS_NAME_GETTER$1 b;

    static ClassNameFilters()
    {
        com.yunke.rpa.uni.filter.ClassNameFilters.a = new com.yunke.rpa.uni.filter.ClassNameFilters();
        com.yunke.rpa.uni.filter.ClassNameFilters.b = new com.yunke.rpa.uni.filter.ClassNameFilters$CLASS_NAME_GETTER$1();
        return;
    }

    private ClassNameFilters()
    {
        return;
    }

    public final com.yunke.rpa.uni.filter.Filter a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "str");
        return new com.yunke.rpa.uni.filter.StringContainsFilter(p3, com.yunke.rpa.uni.filter.ClassNameFilters.b);
    }

    public final com.yunke.rpa.uni.filter.Filter b(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "suffix");
        return new com.yunke.rpa.uni.filter.StringEndsWithFilter(p3, com.yunke.rpa.uni.filter.ClassNameFilters.b);
    }

    public final com.yunke.rpa.uni.filter.Filter c(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "text");
        if (!kotlin.text.StringsKt.contains$default(p5, ".", 0, 2, 0)) {
            com.yunke.rpa.uni.filter.StringEqualsFilter v0_1 = new StringBuilder();
            v0_1.append("android.widget.");
            v0_1.append(p5);
            p5 = v0_1.toString();
        }
        return new com.yunke.rpa.uni.filter.StringEqualsFilter(p5, com.yunke.rpa.uni.filter.ClassNameFilters.b);
    }

    public final com.yunke.rpa.uni.filter.Filter d(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "regex");
        return new com.yunke.rpa.uni.filter.StringMatchesFilter(p3, com.yunke.rpa.uni.filter.ClassNameFilters.b);
    }

    public final com.yunke.rpa.uni.filter.Filter e(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "prefix");
        return new com.yunke.rpa.uni.filter.StringStartsWithFilter(p3, com.yunke.rpa.uni.filter.ClassNameFilters.b);
    }
}
