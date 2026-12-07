package com.yunke.helper.ui.newMain.material.repository;
public final class MaterialLibraryPagingSource extends androidx.paging.PagingSource {
    public static final int h = 8;
    private final com.yunke.helper.ui.newMain.material.repository.MaterialRepository a;
    private final Integer b;
    private final boolean c;
    private final String d;
    private final kotlin.jvm.functions.Function0 e;
    private final kotlin.jvm.functions.Function1 f;
    private final java.util.HashSet g;

    static MaterialLibraryPagingSource()
    {
        return;
    }

    public MaterialLibraryPagingSource(com.yunke.helper.ui.newMain.material.repository.MaterialRepository p2, Integer p3, boolean p4, String p5, kotlin.jvm.functions.Function0 p6, kotlin.jvm.functions.Function1 p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "repository");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onFirstPageLoaded");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = new java.util.HashSet();
        return;
    }

    public synthetic MaterialLibraryPagingSource(com.yunke.helper.ui.newMain.material.repository.MaterialRepository p8, Integer p9, boolean p10, String p11, kotlin.jvm.functions.Function0 p12, kotlin.jvm.functions.Function1 p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 4) != 0) {
            p10 = 0;
        }
        String v4;
        if ((p14 & 8) == 0) {
            v4 = p11;
        } else {
            v4 = 0;
        }
        if ((p14 & 16) != 0) {
            p12 = com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource$1.a;
        }
        kotlin.jvm.functions.Function1 v6;
        if ((p14 & 32) == 0) {
            v6 = p13;
        } else {
            v6 = 0;
        }
        this(p8, p9, p10, v4, p12, v6);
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

    public Object load(androidx.paging.PagingSource$LoadParams p12, kotlin.coroutines.Continuation p13)
    {
        Exception v0_6;
        if (!(p13 instanceof com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource$load$1)) {
            v0_6 = new com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource$load$1(this, p13);
        } else {
            v0_6 = ((com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource$load$1) p13);
            com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource v1_4 = ((com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource$load$1) p13).f;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource$load$1) p13).f = (v1_4 - -2147483648);
            }
        }
        IllegalStateException v2_0;
        com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource v1_1;
        com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource$load$1 v8 = v0_6;
        int v13_2 = v8.d;
        Exception v0_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource v1_2 = v8.f;
        Integer v9 = 0;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(v13_2);
                int v13_4 = ((Integer) p12.getKey());
                if (v13_4 == 0) {
                    v2_0 = 1;
                } else {
                    v2_0 = v13_4.intValue();
                }
                int v7;
                com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource v1_3 = this.a;
                androidx.paging.PagingSource$LoadResult$Page v3_0 = p12.getLoadSize();
                Integer v4_0 = this.b;
                boolean v5_0 = this.c;
                java.util.HashSet v6_0 = this.d;
                if (v2_0 != 1) {
                    v7 = 0;
                } else {
                    v7 = this.f;
                }
                v8.a = this;
                v8.b = p12;
                v8.c = v2_0;
                v8.f = 1;
                v13_2 = v1_3.g(v2_0, v3_0, v4_0, v5_0, v6_0, v7, v8);
                if (v13_2 != v0_4) {
                    v1_1 = this;
                    int v13_8 = ((java.util.List) v13_2);
                    Exception v0_11 = new java.util.ArrayList();
                    androidx.paging.PagingSource$LoadResult$Page v3_2 = v13_8.iterator();
                    while (v3_2.hasNext()) {
                        Integer v4_4 = v3_2.next();
                        if (v1_1.g.add(((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) v4_4).m())) {
                            v0_11.add(v4_4);
                        }
                    }
                    if (v2_0 == 1) {
                        v1_1.e.invoke();
                    }
                    Integer v4_3;
                    if (v2_0 != 1) {
                        v4_3 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v2_0 - 1));
                    } else {
                        v4_3 = 0;
                    }
                    if (v13_8.size() >= p12.getLoadSize()) {
                        v9 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v2_0 + 1));
                    } else {
                    }
                    return new androidx.paging.PagingSource$LoadResult$Page(v0_11, v4_3, v9);
                } else {
                    return v0_4;
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    int v12_7 = v8.c;
                    Exception v0_8 = ((androidx.paging.PagingSource$LoadParams) v8.b);
                    v1_1 = ((com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource) v8.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v13_2);
                        v2_0 = v12_7;
                        p12 = v0_8;
                    } catch (Exception v0_9) {
                        int v13_1 = v0_9;
                    }
                }
            }
        } catch (Exception v0_3) {
            throw v0_3;
        }
        if (p12 == 1) {
            v1_1.e.invoke();
        }
        return new androidx.paging.PagingSource$LoadResult$Error(v13_1);
    }
}
