package com.yunke.helper.ui.materialHome;
public final class MsgPagingSource extends androidx.paging.PagingSource {
    public static final int c = 8;
    private final java.util.Set a;
    private kotlin.jvm.functions.Function0 b;

    static MsgPagingSource()
    {
        return;
    }

    public MsgPagingSource(java.util.Set p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "seenIds");
        this.a = p2;
        return;
    }

    public final kotlin.jvm.functions.Function0 a()
    {
        return this.b;
    }

    public Integer b(androidx.paging.PagingState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        return 0;
    }

    public final void c(kotlin.jvm.functions.Function0 p1)
    {
        this.b = p1;
        return;
    }

    public bridge synthetic Object getRefreshKey(androidx.paging.PagingState p1)
    {
        return this.b(p1);
    }

    public Object load(androidx.paging.PagingSource$LoadParams p10, kotlin.coroutines.Continuation p11)
    {
        kotlin.jvm.functions.Function0 v0_5;
        if (!(p11 instanceof com.yunke.helper.ui.materialHome.MsgPagingSource$load$1)) {
            v0_5 = new com.yunke.helper.ui.materialHome.MsgPagingSource$load$1(this, p11);
        } else {
            v0_5 = ((com.yunke.helper.ui.materialHome.MsgPagingSource$load$1) p11);
            int v1_4 = ((com.yunke.helper.ui.materialHome.MsgPagingSource$load$1) p11).f;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.materialHome.MsgPagingSource$load$1) p11).f = (v1_4 - -2147483648);
            }
        }
        kotlin.jvm.functions.Function0 v0_7;
        int v10_4;
        int v1_3;
        int v11_2 = v0_5.d;
        int v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Integer v2_1 = v0_5.f;
        try {
            if (v2_1 == null) {
                int v11_7;
                kotlin.ResultKt.throwOnFailure(v11_2);
                int v11_6 = ((Integer) p10.getKey());
                if (v11_6 == 0) {
                    v11_7 = 1;
                } else {
                    v11_7 = v11_6.intValue();
                }
                Integer v4_4 = p10.getLoadSize();
                v0_5.a = this;
                v0_5.b = p10;
                v0_5.c = v11_7;
                v0_5.f = 1;
                kotlin.jvm.functions.Function0 v0_6 = com.yunke.helper.ui.materialHome.MsgApi.a.c(v11_7, v4_4, v0_5);
                if (v0_6 != v1_2) {
                    v1_3 = p10;
                    v10_4 = v11_7;
                    v11_2 = v0_6;
                    v0_7 = this;
                } else {
                    return v1_2;
                }
            } else {
                if (v2_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v10_4 = v0_5.c;
                    v1_3 = ((androidx.paging.PagingSource$LoadParams) v0_5.b);
                    v0_7 = ((com.yunke.helper.ui.materialHome.MsgPagingSource) v0_5.a);
                    kotlin.ResultKt.throwOnFailure(v11_2);
                }
            }
        } catch (int v10_3) {
            throw v10_3;
        } catch (int v10_2) {
            return new androidx.paging.PagingSource$LoadResult$Error(v10_2);
        }
        Integer v4_5;
        int v11_9 = ((com.yunke.entity.YunkeDataEntity) v11_2);
        Integer v2_0 = 0;
        if (v11_9 == 0) {
            v4_5 = 0;
        } else {
            v4_5 = v11_9.getCode();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_5, "10000")) {
            if (v11_9 != 0) {
                v2_0 = v11_9.getCode();
            }
            int v11_11 = new StringBuilder();
            v11_11.append("业务码非OK: ");
            v11_11.append(v2_0);
            return new androidx.paging.PagingSource$LoadResult$Error(new IllegalStateException(v11_11.toString()));
        } else {
            int v11_15;
            int v11_14 = ((com.yunke.entity.YunKeNewPageListEntity) v11_9.getData());
            if (v11_14 == 0) {
                v11_15 = 0;
            } else {
                v11_15 = v11_14.getPageList();
            }
            if (v11_15 == 0) {
                v11_15 = kotlin.collections.CollectionsKt.emptyList();
            }
            Integer v4_8 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v11_15, 10));
            java.util.ArrayList v5_3 = v11_15.iterator();
            while (v5_3.hasNext()) {
                Object v6_3 = ((com.yunke.common.net.entity.TaskSystemMsgEntity) v5_3.next());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "it");
                v4_8.add(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel.i.b(v6_3));
            }
            java.util.ArrayList v5_5 = new java.util.ArrayList();
            Integer v4_0 = v4_8.iterator();
            while (v4_0.hasNext()) {
                Object v6_1 = v4_0.next();
                if (v0_7.a.add(((com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$MsgItemUiModel) v6_1).l())) {
                    v5_5.add(v6_1);
                }
            }
            if ((v10_4 == 1) && (!v5_5.isEmpty())) {
                kotlin.jvm.functions.Function0 v0_1 = v0_7.b;
                if (v0_1 != null) {
                    v0_1.invoke();
                }
            }
            Integer v4_3;
            if (v10_4 != 1) {
                v4_3 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v10_4 - 1));
            } else {
                v4_3 = 0;
            }
            if (v11_15.size() >= v1_3.getLoadSize()) {
                v2_0 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v10_4 + 1));
            } else {
            }
            return new androidx.paging.PagingSource$LoadResult$Page(v5_5, v4_3, v2_0);
        }
    }
}
