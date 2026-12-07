package com.yunke.helper.ui.aitalk.repository;
public final class AITalkPagingSource extends androidx.paging.PagingSource {
    public static final int c = 8;
    private final com.yunke.helper.ui.aitalk.repository.AITalkRepository a;
    private final java.util.HashSet b;

    static AITalkPagingSource()
    {
        return;
    }

    public AITalkPagingSource(com.yunke.helper.ui.aitalk.repository.AITalkRepository p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "repository");
        this.a = p2;
        this.b = new java.util.HashSet();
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

    public Object load(androidx.paging.PagingSource$LoadParams p10, kotlin.coroutines.Continuation p11)
    {
        int v0_2;
        if (!(p11 instanceof com.yunke.helper.ui.aitalk.repository.AITalkPagingSource$load$1)) {
            v0_2 = new com.yunke.helper.ui.aitalk.repository.AITalkPagingSource$load$1(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.ui.aitalk.repository.AITalkPagingSource$load$1) p11);
            androidx.paging.PagingSource$LoadResult$Page v1_3 = ((com.yunke.helper.ui.aitalk.repository.AITalkPagingSource$load$1) p11).f;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.aitalk.repository.AITalkPagingSource$load$1) p11).f = (v1_3 - -2147483648);
            }
        }
        int v0_3;
        int v11_4;
        androidx.paging.PagingSource$LoadResult$Page v1_2;
        int v11_1 = v0_2.d;
        androidx.paging.PagingSource$LoadResult$Page v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.ArrayList v2_0 = v0_2.f;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v11_1);
                int v11_3 = ((Integer) p10.getKey());
                if (v11_3 == 0) {
                    v11_4 = 1;
                } else {
                    v11_4 = v11_3.intValue();
                }
                java.util.ArrayList v2_1 = this.a;
                Integer v4_0 = p10.getLoadSize();
                v0_2.a = this;
                v0_2.b = p10;
                v0_2.c = v11_4;
                v0_2.f = 1;
                v0_3 = v2_1.d(v11_4, v4_0, v0_2);
                if (v0_3 != v1_1) {
                    v1_2 = this;
                } else {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    int v10_3 = v0_2.c;
                    androidx.paging.PagingSource$LoadResult$Page v1_5 = ((androidx.paging.PagingSource$LoadParams) v0_2.b);
                    int v0_5 = ((com.yunke.helper.ui.aitalk.repository.AITalkPagingSource) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                    v11_4 = v10_3;
                    p10 = v1_5;
                    v1_2 = v0_5;
                    v0_3 = v11_1;
                }
            }
        } catch (int v10_6) {
            throw v10_6;
        } catch (int v10_5) {
            return new androidx.paging.PagingSource$LoadResult$Error(v10_5);
        }
        int v0_6 = ((java.util.List) v0_3);
        java.util.ArrayList v2_4 = new java.util.ArrayList();
        Integer v4_1 = v0_6.iterator();
        while (v4_1.hasNext()) {
            Integer v5_3 = v4_1.next();
            if (v1_2.b.add(((com.yunke.helper.ui.aitalk.model.AITalkItemUiModel) v5_3).h())) {
                v2_4.add(v5_3);
            }
        }
        Integer v5_2;
        Integer v4_2 = 0;
        if (v11_4 != 1) {
            v5_2 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v11_4 - 1));
        } else {
            v5_2 = 0;
        }
        if (v0_6.size() >= p10.getLoadSize()) {
            v4_2 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v11_4 + 1));
        } else {
        }
        return new androidx.paging.PagingSource$LoadResult$Page(v2_4, v5_2, v4_2);
    }
}
