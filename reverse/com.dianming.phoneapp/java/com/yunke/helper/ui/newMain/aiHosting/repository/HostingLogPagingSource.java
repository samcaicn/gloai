package com.yunke.helper.ui.newMain.aiHosting.repository;
public final class HostingLogPagingSource extends androidx.paging.PagingSource {
    private static final com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource$Companion c = None;
    public static final int d = 0;
    private static final String e = "HostingLogPaging";
    private final com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository a;
    private final java.util.Set b;

    static HostingLogPagingSource()
    {
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource.c = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource$Companion(0);
        com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource.d = 8;
        return;
    }

    public HostingLogPagingSource(com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "repository");
        this.a = p2;
        this.b = new java.util.LinkedHashSet();
        return;
    }

    public static final synthetic java.util.Set a(com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource p0)
    {
        return p0.b;
    }

    public Integer b(androidx.paging.PagingState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        return 0;
    }

    public bridge synthetic Object getRefreshKey(androidx.paging.PagingState p1)
    {
        return this.b(p1);
    }

    public Object load(androidx.paging.PagingSource$LoadParams p11, kotlin.coroutines.Continuation p12)
    {
        androidx.paging.PagingSource$LoadResult$Error v0_11;
        if (!(p12 instanceof com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource$load$1)) {
            v0_11 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource$load$1(this, p12);
        } else {
            v0_11 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource$load$1) p12);
            Integer v1_4 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource$load$1) p12).g;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource$load$1) p12).g = (v1_4 - -2147483648);
            }
        }
        int v11_6;
        androidx.paging.PagingSource$LoadResult$Error v0_13;
        StringBuilder v6_1;
        Integer v1_3;
        Integer v2_6;
        Object v12_1 = v0_11.e;
        Integer v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Integer v2_3 = v0_11.g;
        Integer v4_0 = 0;
        try {
            if (v2_3 == null) {
                Object v12_7;
                kotlin.ResultKt.throwOnFailure(v12_1);
                Object v12_6 = ((Integer) p11.getKey());
                if (v12_6 == null) {
                    v12_7 = 1;
                } else {
                    v12_7 = v12_6.intValue();
                }
                try {
                    Integer v2_4 = this.a;
                    v0_11.a = this;
                    v0_11.b = p11;
                    v0_11.c = v12_7;
                    v0_11.g = 1;
                    Integer v2_5 = v2_4.o(v12_7, v0_11);
                } catch (int v11_2) {
                    v1_3 = v12_7;
                }
                if (v2_5 != v1_2) {
                    v2_6 = v12_7;
                    v12_1 = v2_5;
                    v6_1 = this;
                    try {
                        Object v12_9 = ((java.util.List) v12_1);
                    } catch (int v11_2) {
                        v1_3 = v2_6;
                    }
                    if (v12_9.size() >= p11.getLoadSize()) {
                        v11_6 = 0;
                    } else {
                        v11_6 = 1;
                    }
                    kotlinx.coroutines.CoroutineDispatcher v7_3 = kotlinx.coroutines.Dispatchers.getDefault();
                    com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource$load$rows$1 v8_1 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource$load$rows$1(v12_9, v2_6, v6_1, 0);
                    v0_11.a = v12_9;
                    v0_11.b = 0;
                    v0_11.c = v2_6;
                    v0_11.d = v11_6;
                    v0_11.g = 2;
                    androidx.paging.PagingSource$LoadResult$Error v0_12 = kotlinx.coroutines.BuildersKt.withContext(v7_3, v8_1, v0_11);
                    if (v0_12 != v1_2) {
                        v0_13 = v12_9;
                        v12_1 = v0_12;
                        v1_3 = v2_6;
                        Integer v2_1;
                        Object v12_11 = ((java.util.List) v12_1);
                        androidx.paging.PagingSource$LoadResult$Error v0_16 = v0_13.size();
                        StringBuilder v3_4 = v12_11.size();
                        StringBuilder v6_4 = new StringBuilder();
                        v6_4.append("HostingLogRepo--日志分页加载成功 page=");
                        v6_4.append(v1_3);
                        v6_4.append(" raw=");
                        v6_4.append(v0_16);
                        v6_4.append(" rows=");
                        v6_4.append(v3_4);
                        com.yunke.util.LogUtils.a.c(v6_4.toString());
                        if (v1_3 != 1) {
                            v2_1 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v1_3 - 1));
                        } else {
                            v2_1 = 0;
                        }
                        if (v11_6 == 0) {
                            v4_0 = kotlin.coroutines.jvm.internal.Boxing.boxInt((v1_3 + 1));
                        } else {
                        }
                        return new androidx.paging.PagingSource$LoadResult$Page(v12_11, v2_1, v4_0);
                    } else {
                        return v1_2;
                    }
                }
            } else {
                if (v2_3 == 1) {
                    int v11_4 = v0_11.c;
                    Integer v2_8 = ((androidx.paging.PagingSource$LoadParams) v0_11.b);
                    v6_1 = ((com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource) v0_11.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v12_1);
                        v2_6 = v11_4;
                        p11 = v2_8;
                    } catch (Object v12_8) {
                        v1_3 = p11;
                        v11_2 = v12_8;
                    }
                } else {
                    if (v2_3 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v11_6 = v0_11.d;
                        v1_3 = v0_11.c;
                        v0_13 = ((java.util.List) v0_11.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    }
                }
            }
        } catch (int v11_3) {
            throw v11_3;
        } catch (int v11_2) {
        }
        Object v12_2 = com.yunke.util.LogUtils.a;
        androidx.paging.PagingSource$LoadResult$Error v0_5 = v11_2.getClass().getName();
        Integer v2_2 = v11_2.getMessage();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("HostingLogRepo--日志分页加载失败 page=");
        v3_1.append(v1_3);
        v3_1.append("：");
        v3_1.append(v0_5);
        v3_1.append(": ");
        v3_1.append(v2_2);
        v12_2.c(v3_1.toString());
        v12_2.c(android.util.Log.getStackTraceString(v11_2));
        return new androidx.paging.PagingSource$LoadResult$Error(v11_2);
    }
}
