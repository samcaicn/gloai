package com.yunke.helper.ui.newMain.repository;
public final class TaskStatPagingSource extends androidx.paging.PagingSource {
    public static final int e = 8;
    private final com.yunke.helper.ui.newMain.repository.TaskStatRepository a;
    private final com.yunke.helper.ui.newMain.model.TaskStatSection b;
    private final kotlin.jvm.functions.Function0 c;
    private final java.util.HashSet d;

    static TaskStatPagingSource()
    {
        return;
    }

    public TaskStatPagingSource(com.yunke.helper.ui.newMain.repository.TaskStatRepository p2, com.yunke.helper.ui.newMain.model.TaskStatSection p3, kotlin.jvm.functions.Function0 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "repository");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "section");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onFirstPageLoaded");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = new java.util.HashSet();
        return;
    }

    public synthetic TaskStatPagingSource(com.yunke.helper.ui.newMain.repository.TaskStatRepository p1, com.yunke.helper.ui.newMain.model.TaskStatSection p2, kotlin.jvm.functions.Function0 p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = com.yunke.helper.ui.newMain.repository.TaskStatPagingSource$1.a;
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

    public Object load(androidx.paging.PagingSource$LoadParams p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.ui.newMain.repository.TaskStatPagingSource v0_2;
        if (!(p11 instanceof com.yunke.helper.ui.newMain.repository.TaskStatPagingSource$load$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.TaskStatPagingSource$load$1(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.TaskStatPagingSource$load$1) p11);
            int v1_3 = ((com.yunke.helper.ui.newMain.repository.TaskStatPagingSource$load$1) p11).f;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.TaskStatPagingSource$load$1) p11).f = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.ui.newMain.repository.TaskStatPagingSource v0_5;
        int v1_4;
        androidx.paging.PagingSource$LoadResult$Error v10_6;
        int v11_3 = v0_2.d;
        int v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Integer v2_1 = v0_2.f;
        try {
            if (v2_1 == null) {
                int v11_7;
                kotlin.ResultKt.throwOnFailure(v11_3);
                int v11_6 = ((Integer) p10.getKey());
                if (v11_6 == 0) {
                    v11_7 = 1;
                } else {
                    v11_7 = v11_6.intValue();
                }
                try {
                    Integer v2_2 = this.a;
                    java.util.ArrayList v4_1 = this.b.b();
                    androidx.paging.PagingSource$LoadResult$Page v5_1 = p10.getLoadSize();
                    v0_2.a = this;
                    v0_2.b = p10;
                    v0_2.c = v11_7;
                    v0_2.f = 1;
                    com.yunke.helper.ui.newMain.repository.TaskStatPagingSource v0_3 = v2_2.c(v4_1, v11_7, v5_1, v0_2);
                } catch (androidx.paging.PagingSource$LoadResult$Error v10_5) {
                    int v11_4 = v10_5;
                    v10_6 = v11_7;
                    v0_5 = this;
                }
                if (v0_3 != v1_2) {
                    v1_4 = p10;
                    v10_6 = v11_7;
                    v11_3 = v0_3;
                    v0_5 = this;
                    int v11_11;
                    int v11_10 = com.yunke.helper.ui.newMain.model.TaskCardUiModelKt.listOfSection(((com.yunke.common.net.entity.TaskStatListEntity) v11_3), v0_5.b);
                    Integer v2_0 = 0;
                    if (v11_10 == 0) {
                        v11_11 = 0;
                    } else {
                        v11_11 = v11_10.getList();
                    }
                    if (v11_11 == 0) {
                        v11_11 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    java.util.ArrayList v4_3 = new java.util.ArrayList();
                    androidx.paging.PagingSource$LoadResult$Page v5_2 = v11_11.iterator();
                    while (v5_2.hasNext()) {
                        Integer v6_6 = v5_2.next();
                        boolean v7_6 = ((com.yunke.common.net.entity.TaskStatItemEntity) v6_6).getTaskKey();
                        if (v7_6) {
                            if (v7_6.length() != 0) {
                                v4_3.add(v6_6);
                            } else {
                            }
                        }
                    }
                    androidx.paging.PagingSource$LoadResult$Page v5_4 = new java.util.ArrayList();
                    java.util.ArrayList v4_4 = v4_3.iterator();
                    while (v4_4.hasNext()) {
                        Integer v6_5 = v4_4.next();
                        if (v0_5.d.add(((com.yunke.common.net.entity.TaskStatItemEntity) v6_5).getTaskKey())) {
                            v5_4.add(v6_5);
                        }
                    }
                    java.util.ArrayList v4_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_4, 10));
                    androidx.paging.PagingSource$LoadResult$Page v5_5 = v5_4.iterator();
                    while (v5_5.hasNext()) {
                        v4_6.add(com.yunke.helper.ui.newMain.model.TaskCardUiModelKt.toCardUiModel(((com.yunke.common.net.entity.TaskStatItemEntity) v5_5.next())));
                    }
                    if (v10_6 == 1) {
                        v0_5.c.invoke();
                    }
                    Integer v6_1;
                    if (v10_6 != 1) {
                        v6_1 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v10_6 - 1));
                    } else {
                        v6_1 = 0;
                    }
                    if (v11_11.size() >= v1_4.getLoadSize()) {
                        v2_0 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v10_6 + 1));
                    } else {
                    }
                    return new androidx.paging.PagingSource$LoadResult$Page(v4_6, v6_1, v2_0);
                } else {
                    return v1_2;
                }
            } else {
                if (v2_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v10_6 = v0_2.c;
                    v1_4 = ((androidx.paging.PagingSource$LoadParams) v0_2.b);
                    v0_5 = ((com.yunke.helper.ui.newMain.repository.TaskStatPagingSource) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_3);
                }
            }
        } catch (androidx.paging.PagingSource$LoadResult$Error v10_4) {
            throw v10_4;
        } catch (int v11_4) {
        }
        if (v10_6 == 1) {
            v0_5.c.invoke();
        }
        return new androidx.paging.PagingSource$LoadResult$Error(v11_4);
    }
}
