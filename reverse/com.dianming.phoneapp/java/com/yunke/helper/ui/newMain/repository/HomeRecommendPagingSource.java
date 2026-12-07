package com.yunke.helper.ui.newMain.repository;
public final class HomeRecommendPagingSource extends androidx.paging.PagingSource {
    public static final int d;
    private final com.yunke.helper.ui.newMain.repository.HomeRecommendRepository a;
    private final com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter b;
    private final kotlin.jvm.functions.Function0 c;

    static HomeRecommendPagingSource()
    {
        return;
    }

    public HomeRecommendPagingSource(com.yunke.helper.ui.newMain.repository.HomeRecommendRepository p2, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p3, kotlin.jvm.functions.Function0 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "repository");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "filter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onFirstPageLoaded");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public synthetic HomeRecommendPagingSource(com.yunke.helper.ui.newMain.repository.HomeRecommendRepository p1, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p2, kotlin.jvm.functions.Function0 p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = com.yunke.helper.ui.newMain.repository.HomeRecommendPagingSource$1.a;
        }
        this(p1, p2, p3);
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

    public Object load(androidx.paging.PagingSource$LoadParams p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.ui.newMain.repository.HomeRecommendPagingSource v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.newMain.repository.HomeRecommendPagingSource$load$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.HomeRecommendPagingSource$load$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.HomeRecommendPagingSource$load$1) p7);
            androidx.paging.PagingSource$LoadResult$Page v1_2 = ((com.yunke.helper.ui.newMain.repository.HomeRecommendPagingSource$load$1) p7).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.HomeRecommendPagingSource$load$1) p7).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.ui.newMain.repository.HomeRecommendPagingSource v0_4;
        androidx.paging.PagingSource$LoadResult$Error v6_4;
        java.util.List v7_1 = v0_2.c;
        androidx.paging.PagingSource$LoadResult$Page v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        try {
            if (v2_0 == 0) {
                java.util.List v7_4;
                kotlin.ResultKt.throwOnFailure(v7_1);
                java.util.List v7_3 = ((Integer) p6.getKey());
                if (v7_3 == null) {
                    v7_4 = 1;
                } else {
                    v7_4 = v7_3.intValue();
                }
                try {
                    int v2_1 = this.a;
                    androidx.paging.PagingSource$LoadResult$Error v6_1 = p6.getLoadSize();
                    Integer v4_1 = this.b.b();
                    v0_2.a = this;
                    v0_2.b = v7_4;
                    v0_2.e = 1;
                    androidx.paging.PagingSource$LoadResult$Error v6_2 = v2_1.a(v7_4, v6_1, v4_1, v0_2);
                } catch (androidx.paging.PagingSource$LoadResult$Error v6_3) {
                    java.util.List v7_5 = v6_3;
                    v6_4 = v7_4;
                    v0_4 = this;
                }
                if (v6_2 != v1_1) {
                    v7_1 = v6_2;
                    v6_4 = v7_4;
                    v0_4 = this;
                    java.util.List v7_7 = ((java.util.List) v7_1);
                    if (v6_4 == 1) {
                        v0_4.c.invoke();
                    }
                    Integer v4_3;
                    if (v6_4 != 1) {
                        v4_3 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v6_4 - 1));
                    } else {
                        v4_3 = 0;
                    }
                    return new androidx.paging.PagingSource$LoadResult$Page(v7_7, v4_3, 0);
                } else {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v6_4 = v0_2.b;
                    v0_4 = ((com.yunke.helper.ui.newMain.repository.HomeRecommendPagingSource) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (androidx.paging.PagingSource$LoadResult$Error v6_10) {
            throw v6_10;
        } catch (java.util.List v7_5) {
        }
        if (v6_4 == 1) {
            v0_4.c.invoke();
        }
        return new androidx.paging.PagingSource$LoadResult$Error(v7_5);
    }
}
