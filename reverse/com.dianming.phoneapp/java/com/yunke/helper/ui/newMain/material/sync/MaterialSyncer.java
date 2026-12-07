package com.yunke.helper.ui.newMain.material.sync;
public final class MaterialSyncer {
    public static final com.yunke.helper.ui.newMain.material.sync.MaterialSyncer a = None;
    private static final String b = "MaterialSyncer";
    private static final int c = 100;
    private static final long d = 604800000;
    private static final long e = 60000;
    private static final java.util.concurrent.atomic.AtomicBoolean f;
    public static final int g;

    static MaterialSyncer()
    {
        com.yunke.helper.ui.newMain.material.sync.MaterialSyncer.a = new com.yunke.helper.ui.newMain.material.sync.MaterialSyncer();
        com.yunke.helper.ui.newMain.material.sync.MaterialSyncer.f = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.helper.ui.newMain.material.sync.MaterialSyncer.g = 8;
        return;
    }

    private MaterialSyncer()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.ui.newMain.material.sync.MaterialSyncer p0, boolean p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f(p1, p2);
    }

    private final String b(String p3)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("key_new_phrasery_last_full_at_");
        v0_1.append(p3);
        return v0_1.toString();
    }

    private final Object f(boolean p36, kotlin.coroutines.Continuation p37)
    {
        int v2_1;
        if (!(p37 instanceof com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$runSession$1)) {
            v2_1 = new com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$runSession$1(this, p37);
        } else {
            v2_1 = ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$runSession$1) p37);
            java.util.List v3_10 = ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$runSession$1) p37).q;
            if ((v3_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$runSession$1) p37).q = (v3_10 - -2147483648);
            }
        }
        java.util.List v14_0;
        java.util.List v3_9;
        Boolean v6_0;
        int v15_8;
        Throwable v4_12;
        int v1_11;
        int v0_64;
        java.util.List v23_2;
        int v12_0;
        int v10_2;
        Boolean v6_2;
        String v26_2;
        Throwable v4_14;
        int v12_1;
        java.util.List v29_2;
        int v7_0;
        int v10_10;
        String v21;
        java.util.List v29_4;
        int v0_65;
        int v27_1;
        int v0_8;
        int v2_3;
        java.util.List v3_15;
        int v7_3;
        int v1_23;
        java.util.List v29_6;
        int v27_3;
        int v10_14;
        int v27_4;
        Object v5_0;
        StringBuilder v24_2;
        Throwable v4_2;
        java.util.List v3_1;
        int v10_1;
        int v13_2;
        int v11_0;
        int v8_0;
        int v15_0;
        java.util.List v3_3;
        int v18_0;
        int v11_2;
        int v18_1;
        int v1_4;
        int v8_2;
        int v0_29;
        com.yunke.helper.ui.newMain.material.sync.MaterialSyncer v19_0;
        int v9_0;
        Throwable v4_7;
        int v9_1;
        kotlin.jvm.internal.Ref$IntRef v25_2;
        int v20_0;
        int v1_1;
        int v28_2;
        java.util.List v3_8;
        int v0_32;
        int v28_3;
        int v0_10 = v2_1.o;
        java.util.List v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Throwable v4_0 = v2_1.q;
        int v15_2 = "MaterialSyncer";
        try {
            if (v4_0 == null) {
                v18_0 = 1;
                kotlin.ResultKt.throwOnFailure(v0_10);
                int v0_42 = com.yunke.login.l0.C().userId;
                if ((v0_42 == 0) || (v0_42.length() <= 0)) {
                    v0_42 = 0;
                }
                if (v0_42 != 0) {
                    Throwable v4_11 = com.yunke.common.utils.b0.h(this.j(v0_42), 0);
                    if ((v4_11 == null) || (v4_11.length() <= 0)) {
                        v4_11 = 0;
                    }
                    if ((p36 == 0) && (v4_11 != null)) {
                        int v10_13 = 0;
                    } else {
                        v10_13 = 1;
                    }
                    v19_0 = "ms";
                    v5_0 = new java.util.LinkedHashSet();
                    v23_2 = " 耗时";
                    v6_0 = new kotlin.jvm.internal.Ref$IntRef();
                    v11_0 = com.yunke.common.utils.b0.e("key_new_phrasery_account_gen", 0);
                    v12_0 = System.currentTimeMillis();
                    v27_4 = v3_2;
                    v25_2 = " 条(写入";
                    v26_2 = "页 ";
                    v9_0 = v0_42;
                    v3_1 = this;
                    v8_2 = v4_11;
                    v1_11 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v4_7 = 0;
                    v24_2 = " 条 水位线=";
                    v7_0 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v14_0 = v10_13;
                    v10_2 = 0;
                    int v0_38 = (v6_0.element + 1);
                    v6_0.element = v0_38;
                    int v28_4 = v10_2;
                    if (v0_38 <= 100) {
                        v29_2 = v15_2;
                        int v0_40 = new com.yunke.common.net.request.phrasery.UpdateTimeListBody(0, 0, 3, 0);
                        if ((v7_0.element == null) && (v14_0 == null)) {
                            v0_40.setUpdateTimeGt(v8_2);
                        }
                        v0_40.setCursor(((String) v7_0.element));
                        try {
                            int v10_9 = new com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$runSession$data$1$1(v0_40, 0);
                            v2_1.a = v3_1;
                            v2_1.b = v9_0;
                            v2_1.c = v8_2;
                            v2_1.d = v7_0;
                            v2_1.e = v6_0;
                            v2_1.f = v5_0;
                            v2_1.g = v1_11;
                            v2_1.h = 0;
                            v2_1.i = 0;
                            v2_1.j = v14_0;
                            v2_1.n = v12_0;
                            v2_1.k = v11_0;
                            v2_1.l = v4_7;
                            int v15_6 = v28_4;
                            try {
                                v2_1.m = v15_6;
                                v28_2 = v1_11;
                                v1_11 = v18_0;
                                try {
                                    v2_1.q = v1_11;
                                    v0_8 = kotlinx.coroutines.TimeoutKt.withTimeout(60000, v10_9, v2_1);
                                    v1_1 = v27_4;
                                } catch (int v0_11) {
                                    v1_1 = v27_4;
                                    v10_10 = v4_7;
                                    v27_1 = v8_2;
                                    v4_2 = v15_6;
                                    int v0_45 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_11));
                                    int v36_4 = v0_45;
                                    v8_0 = v3_1;
                                    int v15_7 = v14_0;
                                    v3_3 = v28_2;
                                    v13_2 = v12_0;
                                    v12_1 = v11_0;
                                    int v11_4 = v10_10;
                                    v10_1 = v9_0;
                                    v9_1 = v6_0;
                                    v6_2 = v2_1;
                                    int v2_5 = v27_1;
                                    int v0_49 = kotlin.Result.exceptionOrNull-impl(v36_4);
                                    if (v0_49 != 0) {
                                        int v2_7 = v29_2;
                                        int v1_12 = v9_1.element;
                                        java.util.List v3_6 = new StringBuilder();
                                        v3_6.append("同步会话请求失败 page=");
                                        v3_6.append(v1_12);
                                        v3_6.append("：");
                                        v3_6.append(v0_49);
                                        com.yunke.util.j.c(v2_7, v3_6.toString());
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    } else {
                                        int v0_53 = ((com.yunke.common.net.entity.phrasery.NewPhraserySyncEntity) v36_4);
                                        if (v0_53 != 0) {
                                            int v36_5 = v11_4;
                                            int v11_5 = v29_2;
                                            if (v8_0.g(v10_1, v12_1)) {
                                                int v27_6 = v0_53.getList();
                                                if (v27_6 == 0) {
                                                    v27_6 = kotlin.collections.CollectionsKt.emptyList();
                                                }
                                                int v28_5 = v27_6;
                                                v29_4 = v11_5;
                                                v11_2 = (v36_5 + v28_5.size());
                                                int v27_8 = v1_1;
                                                v6_2.a = v8_0;
                                                v6_2.b = v10_1;
                                                v6_2.c = v2_5;
                                                v6_2.d = v7_0;
                                                v6_2.e = v9_1;
                                                v6_2.f = v5_0;
                                                v6_2.g = v3_3;
                                                v6_2.h = v0_53;
                                                int v36_6 = v0_53;
                                                int v0_54 = v28_5;
                                                v6_2.i = v0_54;
                                                v6_2.j = v15_7;
                                                v6_2.n = v13_2;
                                                v6_2.k = v12_1;
                                                v6_2.l = v11_2;
                                                v6_2.m = v4_2;
                                                v28_3 = v2_5;
                                                v6_2.q = 2;
                                                int v1_15 = com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a.d(v10_1, v0_54, v6_2);
                                                v2_3 = v27_8;
                                                if (v1_15 != v2_3) {
                                                    v27_3 = v15_7;
                                                    v15_0 = v0_54;
                                                    v0_29 = v1_15;
                                                    v1_4 = v36_6;
                                                    v0_32 = (((Number) v0_29).intValue() + v4_2);
                                                    Throwable v4_3 = v15_0.iterator();
                                                    while (v4_3.hasNext()) {
                                                        java.util.List v30_3 = ((com.yunke.common.net.entity.phrasery.NewPhraseryEntity) v4_3.next());
                                                        int v36_8 = v1_4;
                                                        if (v30_3.getId().length() > 0) {
                                                            v5_0.add(v30_3.getId());
                                                        }
                                                        v1_4 = v36_8;
                                                    }
                                                    int v36_2 = v1_4;
                                                    int v1_5 = v36_2.getPullTime();
                                                    if (v1_5 != 0) {
                                                        if (v1_5.length() <= 0) {
                                                            v1_5 = 0;
                                                        }
                                                        if (v1_5 != 0) {
                                                            v3_3.element = v1_5;
                                                        }
                                                    }
                                                    int v1_6 = v36_2.getNextCursor();
                                                    if ((v1_6 == 0) || (v1_6.length() <= 0)) {
                                                        v1_6 = 0;
                                                    }
                                                    if (v1_6 != 0) {
                                                        int v36_3 = v0_32;
                                                        int v0_33 = v7_0;
                                                        Throwable v4_6 = v23_2;
                                                        int v7_2 = v25_2;
                                                        v18_0 = 1;
                                                        int v22 = 3;
                                                        java.util.List v23_4 = v2_3;
                                                        int v2_4 = v29_4;
                                                        v0_33.element = v1_6;
                                                        int v1_7 = v9_1.element;
                                                        int v15_1 = v15_0.size();
                                                        java.util.List v29_5 = v0_33;
                                                        int v0_35 = new StringBuilder();
                                                        java.util.List v30_1 = v3_3;
                                                        v0_35.append("同步续页 page=");
                                                        v0_35.append(v1_7);
                                                        v0_35.append(" 本页");
                                                        v0_35.append(v15_1);
                                                        v0_35.append("条，nextCursor 已取得");
                                                        com.yunke.util.j.c(v2_4, v0_35.toString());
                                                        v23_2 = v4_6;
                                                        v4_7 = v11_2;
                                                        v11_0 = v12_1;
                                                        v12_0 = v13_2;
                                                        v14_0 = v27_3;
                                                        v27_4 = v23_4;
                                                        v15_2 = v2_4;
                                                        v2_1 = v6_2;
                                                        v25_2 = v7_2;
                                                        v3_1 = v8_0;
                                                        v6_0 = v9_1;
                                                        v9_0 = v10_1;
                                                        v8_2 = v28_3;
                                                        v7_0 = v29_5;
                                                        v1_11 = v30_1;
                                                        v10_2 = v36_3;
                                                    } else {
                                                        if (v8_0.g(v10_1, v12_1)) {
                                                            v4_12 = v29_4;
                                                            v1_23 = ((String) v3_3.element);
                                                            if ((v1_23 == 0) || (v1_23.length() <= 0)) {
                                                                v1_23 = 0;
                                                            }
                                                            if (v1_23 != 0) {
                                                                if (v27_3 != 0) {
                                                                    v29_6 = v4_12;
                                                                    v3_8 = v24_2;
                                                                    v7_3 = v25_2;
                                                                    v15_8 = v26_2;
                                                                    v6_2.a = v8_0;
                                                                    v6_2.b = v10_1;
                                                                    v6_2.c = v9_1;
                                                                    v6_2.d = v1_23;
                                                                    int v36_7 = v1_23;
                                                                    v6_2.e = 0;
                                                                    v6_2.f = 0;
                                                                    v6_2.g = 0;
                                                                    v6_2.h = 0;
                                                                    v6_2.i = 0;
                                                                    v6_2.n = v13_2;
                                                                    v6_2.j = v12_1;
                                                                    v6_2.k = v11_2;
                                                                    v6_2.l = v0_32;
                                                                    v6_2.q = 4;
                                                                    int v1_26 = com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a.p(v10_1, v5_0, v6_2);
                                                                    if (v1_26 != v2_3) {
                                                                        v4_14 = v0_32;
                                                                        v0_64 = v1_26;
                                                                        v1_23 = v36_7;
                                                                        int v0_85 = ((Number) v0_64).intValue();
                                                                        int v36_11 = v12_1;
                                                                        int v20_3 = v13_2;
                                                                        com.yunke.common.utils.b0.r(v8_0.b(v10_1), System.currentTimeMillis());
                                                                        Object v5_8 = v9_1.element;
                                                                        int v12_5 = (System.currentTimeMillis() - v20_3);
                                                                        int v9_5 = new StringBuilder();
                                                                        v9_5.append("全量会话完成：");
                                                                        v9_5.append(v5_8);
                                                                        v9_5.append(v15_8);
                                                                        v9_5.append(v11_2);
                                                                        v9_5.append(v7_3);
                                                                        v9_5.append(v4_14);
                                                                        v9_5.append(") diff清脏 ");
                                                                        v9_5.append(v0_85);
                                                                        v9_5.append(v3_8);
                                                                        v9_5.append(v1_23);
                                                                        v9_5.append(v23_2);
                                                                        v9_5.append(v12_5);
                                                                        v9_5.append(v19_0);
                                                                        v3_15 = v29_6;
                                                                        com.yunke.util.j.c(v3_15, v9_5.toString());
                                                                        v12_1 = v36_11;
                                                                        if (v8_0.g(v10_1, v12_1)) {
                                                                            com.yunke.common.utils.b0.s(v8_0.j(v10_1), v1_23);
                                                                            v6_2.a = 0;
                                                                            v6_2.b = 0;
                                                                            v6_2.c = 0;
                                                                            v6_2.d = 0;
                                                                            v6_2.e = 0;
                                                                            v6_2.f = 0;
                                                                            v6_2.g = 0;
                                                                            v6_2.h = 0;
                                                                            v6_2.i = 0;
                                                                            v6_2.q = 5;
                                                                            if (com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a.o(v6_2) != v2_3) {
                                                                                v18_1 = 1;
                                                                            } else {
                                                                                return v2_3;
                                                                            }
                                                                        } else {
                                                                            com.yunke.util.j.c(v3_15, "同步会话期间账号切换，整轮作废（水位线写入前拦截）");
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    }
                                                                } else {
                                                                    v3_9 = v36_2.getDeletedIds();
                                                                    if (v3_9 == null) {
                                                                        v3_9 = kotlin.collections.CollectionsKt.emptyList();
                                                                    }
                                                                    if (v3_9.isEmpty()) {
                                                                        Object v5_5 = v9_1.element;
                                                                        java.util.List v3_11 = v3_9.size();
                                                                        int v13_8 = (System.currentTimeMillis() - v13_2);
                                                                        int v7_6 = new StringBuilder();
                                                                        v7_6.append("增量会话完成：");
                                                                        v7_6.append(v5_5);
                                                                        v7_6.append(v26_2);
                                                                        v7_6.append(v11_2);
                                                                        v7_6.append(v25_2);
                                                                        v7_6.append(v0_32);
                                                                        v7_6.append(") 删除");
                                                                        v7_6.append(v3_11);
                                                                        v7_6.append(v24_2);
                                                                        v7_6.append(v1_23);
                                                                        v7_6.append(v23_2);
                                                                        v7_6.append(v13_8);
                                                                        v7_6.append(v19_0);
                                                                        com.yunke.util.j.c(v4_12, v7_6.toString());
                                                                        v3_15 = v4_12;
                                                                    } else {
                                                                        v6_2.a = v8_0;
                                                                        v6_2.b = v10_1;
                                                                        v6_2.c = v9_1;
                                                                        v6_2.d = v1_23;
                                                                        v6_2.e = v3_9;
                                                                        v6_2.f = 0;
                                                                        v6_2.g = 0;
                                                                        v6_2.h = 0;
                                                                        v6_2.i = 0;
                                                                        v6_2.n = v13_2;
                                                                        v6_2.j = v12_1;
                                                                        v6_2.k = v11_2;
                                                                        v6_2.l = v0_32;
                                                                        v6_2.q = 3;
                                                                        if (com.yunke.helper.ui.newMain.material.repository.MaterialLocalStore.a.r(v10_1, v3_9, v6_2) != v2_3) {
                                                                            v20_0 = v0_32;
                                                                            v0_65 = v8_0;
                                                                            v21 = v10_1;
                                                                            v10_14 = v12_1;
                                                                            v8_0 = v0_65;
                                                                            v12_1 = v10_14;
                                                                            v0_32 = v20_0;
                                                                            v10_1 = v21;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                com.yunke.util.j.c(v4_12, "末页 pullTime 缺失，会话按失败处理不落水位线");
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                            }
                                                        } else {
                                                            com.yunke.util.j.c(v29_4, "同步会话期间账号切换，整轮作废（末页收尾拦截）");
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    }
                                                }
                                            } else {
                                                int v0_55 = v9_1.element;
                                                int v1_17 = new StringBuilder();
                                                v1_17.append("同步会话期间账号切换，整轮作废（页落库前拦截 page=");
                                                v1_17.append(v0_55);
                                                v1_17.append("）");
                                                com.yunke.util.j.c(v11_5, v1_17.toString());
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                            int v0_59 = v9_1.element;
                                            int v1_19 = new StringBuilder();
                                            v1_19.append("同步会话响应缺 data page=");
                                            v1_19.append(v0_59);
                                            com.yunke.util.j.c(v29_2, v1_19.toString());
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    }
                                } catch (int v0_9) {
                                    v1_1 = v27_4;
                                    v10_10 = v4_7;
                                    v27_1 = v8_2;
                                    v4_2 = v15_6;
                                    v0_45 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_9));
                                }
                                if (v0_8 != v1_1) {
                                    v10_10 = v4_7;
                                    v27_1 = v8_2;
                                    v4_2 = v15_6;
                                    try {
                                        v0_45 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.phrasery.NewPhraserySyncEntity) v0_8));
                                    } catch (int v0_11) {
                                    } catch (int v0_9) {
                                    }
                                } else {
                                    v2_3 = v1_1;
                                    return v2_3;
                                }
                            } catch (int v0_11) {
                                v28_2 = v1_11;
                            } catch (int v0_9) {
                                v28_2 = v1_11;
                            }
                        } catch (int v0_11) {
                            v15_6 = v28_4;
                        } catch (int v0_9) {
                            v15_6 = v28_4;
                        }
                    } else {
                        com.yunke.util.j.c(v15_2, "同步会话超页数安全阀(100)中断，下轮重试");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    com.yunke.util.j.c("MaterialSyncer", "userId 为空，跳过同步会话");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                if (v4_0 == 1) {
                    com.yunke.helper.ui.newMain.material.sync.MaterialSyncer v19_7 = v0_10;
                    v4_2 = v2_1.m;
                    v10_10 = v2_1.l;
                    v11_0 = v2_1.k;
                    v12_0 = v2_1.n;
                    v14_0 = v2_1.j;
                    java.util.List v23_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_1.g);
                    StringBuilder v24_1 = ((java.util.Set) v2_1.f);
                    kotlin.jvm.internal.Ref$IntRef v25_1 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.e);
                    String v26_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_1.d);
                    v27_1 = ((String) v2_1.c);
                    int v28_1 = ((String) v2_1.b);
                    java.util.List v29_1 = ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncer) v2_1.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v19_7);
                        v1_1 = v3_2;
                        v0_8 = v19_7;
                        v3_1 = v29_1;
                        v19_0 = "ms";
                        v29_2 = "MaterialSyncer";
                        v5_0 = v24_1;
                        v24_2 = " 条 水位线=";
                        v7_0 = v26_1;
                        v26_2 = "页 ";
                        v9_0 = v28_1;
                        v28_2 = v23_1;
                        v23_2 = " 耗时";
                        v6_0 = v25_1;
                        v25_2 = " 条(写入";
                    } catch (int v0_11) {
                        v1_1 = v3_1;
                        v19_0 = v5_0;
                        v5_0 = " 条 水位线=";
                        v3_1 = "MaterialSyncer";
                        v24_2 = v7_0;
                        v29_2 = "MaterialSyncer";
                        v7_0 = "页 ";
                        v26_2 = v9_0;
                        v9_0 = v28_2;
                        v28_2 = " 耗时";
                        v23_2 = v6_0;
                        v6_0 = " 条(写入";
                        v25_2 = " 条(写入";
                    } catch (int v0_9) {
                        v1_1 = v3_1;
                        v19_0 = v5_0;
                        v5_0 = " 条 水位线=";
                        v3_1 = "MaterialSyncer";
                        v24_2 = v7_0;
                        v29_2 = "MaterialSyncer";
                        v7_0 = "页 ";
                        v26_2 = v9_0;
                        v9_0 = v28_2;
                        v28_2 = " 耗时";
                        v23_2 = v6_0;
                        v6_0 = " 条(写入";
                        v25_2 = " 条(写入";
                    }
                } else {
                    if (v4_0 == 2) {
                        com.yunke.helper.ui.newMain.material.sync.MaterialSyncer v19_1 = v0_10;
                        Throwable v4_1 = v2_1.l;
                        int v10_0 = v2_1.k;
                        int v11_1 = v2_1.n;
                        java.util.List v14_1 = v2_1.j;
                        int v13_1 = ((java.util.List) v2_1.i);
                        int v36_1 = v2_1.m;
                        java.util.List v23_3 = ((com.yunke.common.net.entity.phrasery.NewPhraserySyncEntity) v2_1.h);
                        StringBuilder v24_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_1.g);
                        kotlin.jvm.internal.Ref$IntRef v25_3 = ((java.util.Set) v2_1.f);
                        String v26_3 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.e);
                        int v27_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_1.d);
                        v28_3 = ((String) v2_1.c);
                        java.util.List v29_3 = ((String) v2_1.b);
                        int v0_28 = ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncer) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v19_1);
                        v8_0 = v0_28;
                        v0_29 = v19_1;
                        v19_0 = "ms";
                        v5_0 = v25_3;
                        v25_2 = " 条(写入";
                        v26_2 = "页 ";
                        v9_1 = v26_3;
                        v1_4 = v23_3;
                        v23_2 = " 耗时";
                        v6_2 = v2_1;
                        v2_3 = v3_2;
                        v3_3 = v24_3;
                        v24_2 = " 条 水位线=";
                        v7_0 = v27_2;
                        v27_3 = v14_1;
                        v4_2 = v36_1;
                        v11_2 = v4_1;
                        v12_1 = v10_0;
                        v10_1 = v29_3;
                        v29_4 = "MaterialSyncer";
                        v15_0 = v13_1;
                        v13_2 = v11_1;
                    } else {
                        if (v4_0 == 3) {
                            Throwable v4_16 = v2_1.k;
                            v10_14 = v2_1.j;
                            int v11_7 = v2_1.n;
                            int v13_6 = ((java.util.List) v2_1.e);
                            java.util.List v14_5 = ((String) v2_1.d);
                            v20_0 = v2_1.l;
                            int v36_9 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.c);
                            v21 = ((String) v2_1.b);
                            v0_65 = ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncer) v2_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_10);
                            v19_0 = "ms";
                            v23_2 = " 耗时";
                            v24_2 = " 条 水位线=";
                            v25_2 = " 条(写入";
                            v26_2 = "页 ";
                            v1_23 = v14_5;
                            v9_1 = v36_9;
                            v6_2 = v2_1;
                            v2_3 = v3_2;
                            v3_9 = v13_6;
                            v13_2 = v11_7;
                            v11_2 = v4_16;
                            v4_12 = "MaterialSyncer";
                        } else {
                            if (v4_0 == 4) {
                                v4_14 = v2_1.l;
                                v12_1 = v2_1.j;
                                int v13_9 = v2_1.k;
                                int v10_15 = v2_1.n;
                                java.util.List v14_9 = ((String) v2_1.d);
                                com.yunke.helper.ui.newMain.material.sync.MaterialSyncer v19_6 = v0_10;
                                int v36_10 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.c);
                                int v20_2 = ((String) v2_1.b);
                                int v0_83 = ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncer) v2_1.a);
                                kotlin.ResultKt.throwOnFailure(v19_6);
                                v23_2 = " 耗时";
                                v1_23 = v14_9;
                                v29_6 = "MaterialSyncer";
                                v6_2 = v2_1;
                                v2_3 = v3_2;
                                v3_8 = " 条 水位线=";
                                v7_3 = " 条(写入";
                                v15_8 = "页 ";
                                v9_1 = v36_10;
                                v8_0 = v0_83;
                                v0_64 = v19_6;
                                v19_0 = "ms";
                                v11_2 = v13_9;
                                v13_2 = v10_15;
                                v10_1 = v20_2;
                            } else {
                                if (v4_0 != 5) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                } else {
                                    kotlin.ResultKt.throwOnFailure(v0_10);
                                    v18_1 = 1;
                                }
                            }
                        }
                    }
                }
            }
        } catch (int v0_47) {
            throw v0_47;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v18_1);
    }

    private final boolean g(String p3, int p4)
    {
        if ((com.yunke.common.utils.b0.e("key_new_phrasery_account_gen", 0) != p4) || (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.login.l0.C().userId, p3))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic Object i(com.yunke.helper.ui.newMain.material.sync.MaterialSyncer p0, boolean p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.h(p1, p2);
    }

    private final String j(String p3)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("key_new_phrasery_pull_time_");
        v0_1.append(p3);
        return v0_1.toString();
    }

    public final void c(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        com.yunke.common.utils.b0.q("key_new_phrasery_account_gen", (com.yunke.common.utils.b0.e("key_new_phrasery_account_gen", 0) + 1));
        com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker.a.a(p3);
        String v3_2 = new StringBuilder();
        v3_2.append("账号切换：代数自增+同步任务已取消（本地行与水位线按账号保留）oldUserId=");
        v3_2.append(p4);
        com.yunke.util.j.c("MaterialSyncer", v3_2.toString());
        return;
    }

    public final void d(android.content.Context p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        String v0_1 = com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker.a;
        v0_1.d(p6);
        int v1_0 = com.yunke.login.l0.C().userId;
        if (v1_0 != 0) {
            if (v1_0.length() <= 0) {
                v1_0 = 0;
            }
            if (v1_0 != 0) {
                int v1_6;
                String v2_1 = com.yunke.common.utils.b0.h(this.j(v1_0), 0);
                long v3_2 = com.yunke.common.utils.b0.f(this.b(v1_0), 0);
                if ((v2_1 != null) && ((v2_1.length() != 0) && ((System.currentTimeMillis() - v3_2) <= 604800000))) {
                    v1_6 = 0;
                } else {
                    v1_6 = 1;
                }
                v0_1.c(p6, v1_6);
                return;
            }
        }
        com.yunke.util.j.c("MaterialSyncer", "onLogin userId 为空，仅注册周期任务");
        return;
    }

    public final void e(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        com.yunke.helper.ui.newMain.material.sync.MaterialSyncWorker.a.c(p3, 0);
        return;
    }

    public final Object h(boolean p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$syncOnce$1 v0_2;
        if (!(p8 instanceof com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$syncOnce$1)) {
            v0_2 = new com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$syncOnce$1(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$syncOnce$1) p8);
            Object v1_2 = ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$syncOnce$1) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$syncOnce$1) p8).c = (v1_2 - -2147483648);
            }
        }
        java.util.concurrent.atomic.AtomicBoolean v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$syncOnce$2 v2_0 = v0_2.c;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v8_1);
                if (com.yunke.helper.ui.newMain.material.sync.MaterialSyncer.f.compareAndSet(0, 1)) {
                    java.util.concurrent.atomic.AtomicBoolean v8_4 = kotlinx.coroutines.Dispatchers.getIO();
                    com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$syncOnce$2 v2_2 = new com.yunke.helper.ui.newMain.material.sync.MaterialSyncer$syncOnce$2(p7, 0);
                    v0_2.c = 1;
                    v8_1 = kotlinx.coroutines.BuildersKt.withContext(v8_4, v2_2, v0_2);
                    if (v8_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    com.yunke.util.j.c("MaterialSyncer", "同步会话已在执行，跳过本次触发");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        } catch (java.util.concurrent.atomic.AtomicBoolean v7_5) {
            com.yunke.helper.ui.newMain.material.sync.MaterialSyncer.f.set(0);
            throw v7_5;
        }
        com.yunke.helper.ui.newMain.material.sync.MaterialSyncer.f.set(0);
        return v8_1;
    }
}
