package com.yunke.helper.ui.newMain.repository;
public final class CusListPagingSource extends androidx.paging.PagingSource {
    public static final int g = 8;
    private final com.yunke.helper.ui.newMain.repository.CusListRepository a;
    private final com.yunke.helper.ui.newMain.model.CusListType b;
    private final com.yunke.helper.ui.newMain.model.NoReplyType c;
    private final String d;
    private final kotlin.jvm.functions.Function0 e;
    private final java.util.HashSet f;

    static CusListPagingSource()
    {
        return;
    }

    public CusListPagingSource(com.yunke.helper.ui.newMain.repository.CusListRepository p2, com.yunke.helper.ui.newMain.model.CusListType p3, com.yunke.helper.ui.newMain.model.NoReplyType p4, String p5, kotlin.jvm.functions.Function0 p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "repository");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tabType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onFirstPageLoaded");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = new java.util.HashSet();
        return;
    }

    public synthetic CusListPagingSource(com.yunke.helper.ui.newMain.repository.CusListRepository p7, com.yunke.helper.ui.newMain.model.CusListType p8, com.yunke.helper.ui.newMain.model.NoReplyType p9, String p10, kotlin.jvm.functions.Function0 p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 16) != 0) {
            p11 = com.yunke.helper.ui.newMain.repository.CusListPagingSource$1.a;
        }
        this(p7, p8, p9, p10, p11);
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
        androidx.paging.PagingSource$LoadResult$Page v0_5;
        if (!(p11 instanceof com.yunke.helper.ui.newMain.repository.CusListPagingSource$load$1)) {
            v0_5 = new com.yunke.helper.ui.newMain.repository.CusListPagingSource$load$1(this, p11);
        } else {
            v0_5 = ((com.yunke.helper.ui.newMain.repository.CusListPagingSource$load$1) p11);
            com.yunke.helper.ui.newMain.repository.CusListPagingSource v1_3 = ((com.yunke.helper.ui.newMain.repository.CusListPagingSource$load$1) p11).f;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.CusListPagingSource$load$1) p11).f = (v1_3 - -2147483648);
            }
        }
        IllegalStateException v5;
        com.yunke.helper.ui.newMain.repository.CusListPagingSource v1_4;
        com.yunke.helper.ui.newMain.repository.CusListPagingSource$load$1 v7 = v0_5;
        int v11_2 = v7.d;
        androidx.paging.PagingSource$LoadResult$Page v0_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.repository.CusListPagingSource v1_1 = v7.f;
        try {
            if (v1_1 == null) {
                kotlin.ResultKt.throwOnFailure(v11_2);
                int v11_4 = ((Integer) p10.getKey());
                if (v11_4 == 0) {
                    v5 = 1;
                } else {
                    v5 = v11_4.intValue();
                }
                try {
                    com.yunke.helper.ui.newMain.repository.CusListPagingSource v1_2 = this.a;
                    java.util.ArrayList v2_0 = this.b;
                    Integer v3_1 = this.c;
                    Integer v4_6 = this.d;
                    java.util.HashSet v6_1 = p10.getLoadSize();
                    v7.a = this;
                    v7.b = p10;
                    v7.c = v5;
                    v7.f = 1;
                    v11_2 = com.yunke.helper.ui.newMain.repository.CusListRepositoryKt.getCusPage(v1_2, v2_0, v3_1, v4_6, v5, v6_1, v7);
                } catch (androidx.paging.PagingSource$LoadResult$Page v0_6) {
                    int v11_1 = v0_6;
                    v1_4 = this;
                    p10 = v5;
                }
                if (v11_2 != v0_3) {
                    v1_4 = this;
                    int v11_7 = ((java.util.List) v11_2);
                    androidx.paging.PagingSource$LoadResult$Page v0_11 = new java.util.ArrayList();
                    java.util.ArrayList v2_2 = v11_7.iterator();
                    while (v2_2.hasNext()) {
                        Integer v3_0 = v2_2.next();
                        if (((com.yunke.helper.ui.newMain.model.CusUiModel) v3_0).m().length() != 0) {
                            v0_11.add(v3_0);
                        } else {
                        }
                    }
                    java.util.ArrayList v2_4 = new java.util.ArrayList();
                    androidx.paging.PagingSource$LoadResult$Page v0_12 = v0_11.iterator();
                    while (v0_12.hasNext()) {
                        Integer v3_6 = v0_12.next();
                        if (v1_4.f.add(((com.yunke.helper.ui.newMain.model.CusUiModel) v3_6).m())) {
                            v2_4.add(v3_6);
                        }
                    }
                    if (v5 == 1) {
                        v1_4.e.invoke();
                    }
                    Integer v4_8;
                    Integer v3_5 = 0;
                    if (v5 != 1) {
                        v4_8 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v5 - 1));
                    } else {
                        v4_8 = 0;
                    }
                    if (v11_7.size() >= p10.getLoadSize()) {
                        v3_5 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v5 + 1));
                    } else {
                    }
                    return new androidx.paging.PagingSource$LoadResult$Page(v2_4, v4_8, v3_5);
                } else {
                    return v0_3;
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    int v10_7 = v7.c;
                    androidx.paging.PagingSource$LoadResult$Page v0_8 = ((androidx.paging.PagingSource$LoadParams) v7.b);
                    v1_4 = ((com.yunke.helper.ui.newMain.repository.CusListPagingSource) v7.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v11_2);
                        v5 = v10_7;
                        p10 = v0_8;
                    } catch (androidx.paging.PagingSource$LoadResult$Page v0_9) {
                        v11_1 = v0_9;
                    }
                }
            }
        } catch (androidx.paging.PagingSource$LoadResult$Page v0_2) {
            throw v0_2;
        }
        if (p10 == 1) {
            v1_4.e.invoke();
        }
        return new androidx.paging.PagingSource$LoadResult$Error(v11_1);
    }
}
