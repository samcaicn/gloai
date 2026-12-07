package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingLogStaticPagingSource extends androidx.paging.PagingSource {
    private final java.util.List a;

    public HostingLogStaticPagingSource(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "rows");
        this.a = p2;
        return;
    }

    public Integer a(androidx.paging.PagingState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        return 0;
    }

    public bridge synthetic Object getRefreshKey(androidx.paging.PagingState p1)
    {
        return this.a(p1);
    }

    public Object load(androidx.paging.PagingSource$LoadParams p2, kotlin.coroutines.Continuation p3)
    {
        return new androidx.paging.PagingSource$LoadResult$Page(this.a, 0, 0);
    }
}
