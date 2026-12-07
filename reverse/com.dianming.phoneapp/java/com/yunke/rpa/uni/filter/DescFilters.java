package com.yunke.rpa.uni.filter;
public final class DescFilters {
    public static final com.yunke.rpa.uni.filter.DescFilters a;
    private static final com.yunke.rpa.uni.filter.DescFilters$DESC_GETTER$1 b;

    static DescFilters()
    {
        com.yunke.rpa.uni.filter.DescFilters.a = new com.yunke.rpa.uni.filter.DescFilters();
        com.yunke.rpa.uni.filter.DescFilters.b = new com.yunke.rpa.uni.filter.DescFilters$DESC_GETTER$1();
        return;
    }

    private DescFilters()
    {
        return;
    }

    public final com.yunke.rpa.uni.filter.Filter a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "str");
        return new com.yunke.rpa.uni.filter.StringContainsFilter(p3, com.yunke.rpa.uni.filter.DescFilters.b);
    }

    public final com.yunke.rpa.uni.filter.Filter b(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "suffix");
        return new com.yunke.rpa.uni.filter.StringEndsWithFilter(p3, com.yunke.rpa.uni.filter.DescFilters.b);
    }

    public final com.yunke.rpa.uni.filter.Filter c(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        return new com.yunke.rpa.uni.filter.StringEqualsFilter(p3, com.yunke.rpa.uni.filter.DescFilters.b);
    }

    public final com.yunke.rpa.uni.filter.Filter d(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "regex");
        return new com.yunke.rpa.uni.filter.StringMatchesFilter(p3, com.yunke.rpa.uni.filter.DescFilters.b);
    }

    public final com.yunke.rpa.uni.filter.Filter e(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "prefix");
        return new com.yunke.rpa.uni.filter.StringStartsWithFilter(p3, com.yunke.rpa.uni.filter.DescFilters.b);
    }
}
