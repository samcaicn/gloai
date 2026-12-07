package com.yunke.rpa.uni.filter;
public final class IdFilter {
    public static final com.yunke.rpa.uni.filter.IdFilter a;
    private static final com.yunke.rpa.uni.filter.IdFilter$ID_GETTER$1 b;

    static IdFilter()
    {
        com.yunke.rpa.uni.filter.IdFilter.a = new com.yunke.rpa.uni.filter.IdFilter();
        com.yunke.rpa.uni.filter.IdFilter.b = new com.yunke.rpa.uni.filter.IdFilter$ID_GETTER$1();
        return;
    }

    private IdFilter()
    {
        return;
    }

    public final com.yunke.rpa.uni.filter.StringContainsFilter a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "contains");
        return new com.yunke.rpa.uni.filter.StringContainsFilter(p3, com.yunke.rpa.uni.filter.IdFilter.b);
    }

    public final com.yunke.rpa.uni.filter.StringEndsWithFilter b(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "suffix");
        return new com.yunke.rpa.uni.filter.StringEndsWithFilter(p3, com.yunke.rpa.uni.filter.IdFilter.b);
    }

    public final com.yunke.rpa.uni.filter.StringEqualsFilter c(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        return new com.yunke.rpa.uni.filter.StringEqualsFilter(p3, com.yunke.rpa.uni.filter.IdFilter.b);
    }

    public final com.yunke.rpa.uni.filter.StringMatchesFilter d(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "regex");
        return new com.yunke.rpa.uni.filter.StringMatchesFilter(p3, com.yunke.rpa.uni.filter.IdFilter.b);
    }

    public final com.yunke.rpa.uni.filter.StringStartsWithFilter e(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "prefix");
        return new com.yunke.rpa.uni.filter.StringStartsWithFilter(p3, com.yunke.rpa.uni.filter.IdFilter.b);
    }
}
