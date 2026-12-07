package com.yunke.helper.ui.newMain.repository;
public final class TaskTimelinePagingSource extends androidx.paging.PagingSource {
    public static final int d = 8;
    private final java.time.LocalDate a;
    private final com.yunke.helper.ui.newMain.repository.TaskStatRepository b;
    private final java.util.HashSet c;

    static TaskTimelinePagingSource()
    {
        return;
    }

    public TaskTimelinePagingSource(java.time.LocalDate p2, com.yunke.helper.ui.newMain.repository.TaskStatRepository p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "date");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "repository");
        this.a = p2;
        this.b = p3;
        this.c = new java.util.HashSet();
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

    public Object load(androidx.paging.PagingSource$LoadParams p9, kotlin.coroutines.Continuation p10)
    {
        java.util.ArrayList v0_2;
        if (!(p10 instanceof com.yunke.helper.ui.newMain.repository.TaskTimelinePagingSource$load$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.repository.TaskTimelinePagingSource$load$1(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.repository.TaskTimelinePagingSource$load$1) p10);
            int v1_3 = ((com.yunke.helper.ui.newMain.repository.TaskTimelinePagingSource$load$1) p10).f;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.repository.TaskTimelinePagingSource$load$1) p10).f = (v1_3 - -2147483648);
            }
        }
        int v1_2;
        int v9_3;
        java.util.ArrayList v0_4;
        int v10_1 = v0_2.d;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        androidx.paging.PagingSource$LoadResult$Page v2_0 = v0_2.f;
        try {
            if (v2_0 == null) {
                int v10_6;
                kotlin.ResultKt.throwOnFailure(v10_1);
                int v10_5 = ((Integer) p9.getKey());
                if (v10_5 == 0) {
                    v10_6 = 1;
                } else {
                    v10_6 = v10_5.intValue();
                }
                androidx.paging.PagingSource$LoadResult$Page v2_1 = this.b;
                Integer v4_0 = this.a;
                Integer v5_2 = p9.getLoadSize();
                v0_2.a = this;
                v0_2.b = p9;
                v0_2.c = v10_6;
                v0_2.f = 1;
                java.util.ArrayList v0_3 = v2_1.a(v4_0, v10_6, v5_2, v0_2);
                if (v0_3 != v1_1) {
                    v1_2 = p9;
                    v9_3 = v10_6;
                    v10_1 = v0_3;
                    v0_4 = this;
                } else {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v9_3 = v0_2.c;
                    v1_2 = ((androidx.paging.PagingSource$LoadParams) v0_2.b);
                    v0_4 = ((com.yunke.helper.ui.newMain.repository.TaskTimelinePagingSource) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        } catch (int v9_2) {
            throw v9_2;
        } catch (int v9_1) {
            return new androidx.paging.PagingSource$LoadResult$Error(v9_1);
        }
        int v10_8 = ((java.util.List) v10_1);
        androidx.paging.PagingSource$LoadResult$Page v2_4 = new java.util.ArrayList();
        Integer v4_1 = v10_8.iterator();
        while (v4_1.hasNext()) {
            Integer v5_1 = v4_1.next();
            boolean v6_6 = ((com.yunke.common.net.entity.TaskEntity) v5_1).getTaskKey();
            if (v6_6) {
                if (v6_6.length() != 0) {
                    v2_4.add(v5_1);
                } else {
                }
            }
        }
        Integer v4_3 = new java.util.ArrayList();
        androidx.paging.PagingSource$LoadResult$Page v2_5 = v2_4.iterator();
        while (v2_5.hasNext()) {
            Integer v5_0 = v2_5.next();
            if (v0_4.c.add(((com.yunke.common.net.entity.TaskEntity) v5_0).getTaskKey())) {
                v4_3.add(v5_0);
            }
        }
        java.util.ArrayList v0_7 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_3, 10));
        androidx.paging.PagingSource$LoadResult$Page v2_8 = v4_3.iterator();
        while (v2_8.hasNext()) {
            v0_7.add(com.yunke.helper.ui.newMain.model.TaskTimelineUiModelKt.toTimelineUiModel(((com.yunke.common.net.entity.TaskEntity) v2_8.next())));
        }
        Integer v5_6;
        Integer v4_5 = 0;
        if (v9_3 != 1) {
            v5_6 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v9_3 - 1));
        } else {
            v5_6 = 0;
        }
        if (v10_8.size() >= v1_2.getLoadSize()) {
            v4_5 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v9_3 + 1));
        } else {
        }
        return new androidx.paging.PagingSource$LoadResult$Page(v0_7, v5_6, v4_5);
    }
}
