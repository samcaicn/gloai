package com.yunke.helper.ui.workmanager;
final class FunctionClickStatisticsUploadWorker$doWork$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    long g;
    int h;
    int i;
    int j;
    final synthetic com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker k;

    FunctionClickStatisticsUploadWorker$doWork$2(com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker p1, kotlin.coroutines.Continuation p2)
    {
        this.k = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$doWork$2(this.k, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$doWork$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p25)
    {
        String v3_1;
        Exception v8_2;
        Object v1_3;
        Object v0_3;
        int v12_1;
        String v3_4;
        int v11_1;
        int v12_4;
        Exception v19;
        Object v0_25;
        int v6_1;
        String v3_8;
        Object v0_8;
        int v12_6;
        int v11_4;
        Exception v2_0;
        Object v1_9;
        int v11_5;
        int v15_3;
        int v6_4;
        String v4_0;
        int v6_5;
        String v4_1;
        Exception v8_1;
        java.util.List v5_0;
        Object v1_14;
        java.util.List v5_1;
        java.util.List v5_4;
        Object v0_18;
        int v13_2;
        com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker$doWork$2 v7_0 = this;
        Exception v8_0 = " 条";
        Object v9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v0_28 = this.j;
        v13_2 = 2;
        v2_0 = "FunctionClickStatisticsUploadWorker";
        try {
            if (v0_28 == null) {
                kotlin.ResultKt.throwOnFailure(p25);
                com.yunke.util.j.a("FunctionClickStatisticsUploadWorker", "---doWork--");
                if (com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker.a(this.k)) {
                    Object v1_16 = this.k.getApplicationContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "applicationContext");
                    v4_1 = com.yunke.repository.db.AppDB.Companion.get(v1_16).getFunctionClickStatisticsDao();
                    v3_8 = com.yunke.login.l0.C().userId;
                    v0_25 = (System.currentTimeMillis() - 300000);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "userId");
                    this.a = v4_1;
                    this.b = v3_8;
                    this.g = v0_25;
                    this.j = 1;
                    v5_4 = v4_1.getPendingUploadCount(v0_25, v3_8, this);
                    if (v5_4 != v9) {
                        java.util.List v5_6 = ((Number) v5_4).intValue();
                        if (v5_6 != null) {
                            int v6_7 = new StringBuilder();
                            v6_7.append("开始上传统计数据，待上传数量: ");
                            v6_7.append(v5_6);
                            com.yunke.util.j.a("FunctionClickStatisticsUploadWorker", v6_7.toString());
                            v6_5 = v4_1;
                            v5_1 = v3_8;
                            v3_4 = v0_25;
                            v0_8 = 0;
                            v1_14 = 0;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "userId");
                            v7_0.a = v6_5;
                            v7_0.b = v5_1;
                            v7_0.c = 0;
                            v7_0.d = 0;
                            v7_0.e = 0;
                            v7_0.f = 0;
                            v7_0.g = v3_4;
                            v7_0.h = v1_14;
                            v7_0.i = v0_8;
                            v7_0.j = 2;
                            v12_6 = v6_5.getRecordsBeforeTime(v3_4, v5_1, v7_0);
                            if (v12_6 != v9) {
                                int v12_7 = ((java.util.List) v12_6);
                                if (!v12_7.isEmpty()) {
                                    int v13_4 = v12_7.size();
                                    int v15_6 = new StringBuilder();
                                    v15_6.append("本次查询到 ");
                                    v15_6.append(v13_4);
                                    v15_6.append(" 条记录，开始分批上传");
                                    com.yunke.util.j.a(v2_0, v15_6.toString());
                                    int v11_12 = kotlin.collections.CollectionsKt.chunked(v12_7, 50);
                                    int v12_8 = v11_12.size();
                                    v13_2 = new StringBuilder();
                                    v13_2.append("分成 ");
                                    v13_2.append(v12_8);
                                    v13_2.append(" 个批次，每批最多 50 条");
                                    com.yunke.util.j.a(v2_0, v13_2.toString());
                                    v11_5 = v6_5;
                                    v6_1 = v11_12.iterator();
                                    if (!v6_1.hasNext()) {
                                        int v18 = 1;
                                        v7_0 = this;
                                        v6_5 = v11_5;
                                    } else {
                                        int v12_12 = ((java.util.List) v6_1.next());
                                        v0_18 = (v0_8 + 1);
                                        int v13_6 = v12_12.size();
                                        int v15_9 = new StringBuilder();
                                        v19 = v8_0;
                                        v15_9.append("上传第 ");
                                        v15_9.append(v0_18);
                                        v15_9.append(" 批，数量: ");
                                        v15_9.append(v13_6);
                                        com.yunke.util.j.a(v2_0, v15_9.toString());
                                        Exception v8_6 = v7_0.k;
                                        v7_0.a = v11_5;
                                        v7_0.b = v5_1;
                                        v7_0.c = v6_1;
                                        v7_0.d = v12_12;
                                        v13_2 = 0;
                                        v7_0.e = 0;
                                        v7_0.f = 0;
                                        v7_0.g = v3_4;
                                        v7_0.h = v1_14;
                                        v7_0.i = v0_18;
                                        v7_0.j = 3;
                                        v8_1 = com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker.b(v8_6, v12_12, v7_0);
                                        if (v8_1 != v9) {
                                            v11_1 = v5_1;
                                            v5_0 = v12_12;
                                            v12_1 = v11_5;
                                            if (!((Boolean) v8_1).booleanValue()) {
                                                int v13_7 = v2_0;
                                                Object v1_18 = new StringBuilder();
                                                v1_18.append("第 ");
                                                v1_18.append(v0_18);
                                                v1_18.append(" 批上传失败，保留数据等待下次重试");
                                                com.yunke.util.j.c(v13_7, v1_18.toString());
                                                return androidx.work.ListenableWorker$Result.success();
                                            } else {
                                                v8_2 = v0_18;
                                                v0_3 = v6_1;
                                                v6_4 = v11_1;
                                                v11_4 = (v1_14 + v5_0.size());
                                                v1_9 = new kotlin.jvm.internal.Ref$IntRef();
                                                v3_1 = v5_0;
                                                v4_0 = v3_4;
                                                v13_2 = v12_1;
                                                v12_4 = v5_0.iterator();
                                                if (!v12_4.hasNext()) {
                                                    Object v20_0 = v0_3;
                                                    Object v0_6 = v13_2;
                                                    v18 = 1;
                                                    v13_2 = v2_0;
                                                    Object v1_10 = v1_9.element;
                                                    Exception v2_1 = v3_1.size();
                                                    String v3_3 = new StringBuilder();
                                                    v3_3.append("第 ");
                                                    v3_3.append(v8_2);
                                                    v3_3.append(" 批上传成功，已删除 ");
                                                    v3_3.append(v1_10);
                                                    v3_3.append("/");
                                                    v3_3.append(v2_1);
                                                    v3_3.append(" 条记录");
                                                    com.yunke.util.j.a(v13_2, v3_3.toString());
                                                    v7_0 = this;
                                                    v3_4 = v4_0;
                                                    v5_1 = v6_4;
                                                    v1_14 = v11_4;
                                                    v2_0 = v13_2;
                                                    v6_1 = v20_0;
                                                    v11_5 = v0_6;
                                                    v0_8 = v8_2;
                                                    v8_0 = v19;
                                                } else {
                                                    String v16_4 = ((com.yunke.repository.db.table.FunctionClickStatisticsModel) v12_4.next());
                                                    Object v20_1 = v16_4.getClickType();
                                                    int v21 = v2_0;
                                                    Exception v2_2 = v16_4.getFunctionKey();
                                                    String v16_5 = v16_4.getRecordDate();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "userId");
                                                    v7_0.a = v13_2;
                                                    v7_0.b = v6_4;
                                                    v7_0.c = v0_3;
                                                    v7_0.d = v3_1;
                                                    v7_0.e = v1_9;
                                                    v7_0.f = v12_4;
                                                    v7_0.g = v4_0;
                                                    v7_0.h = v11_4;
                                                    v7_0.i = v8_2;
                                                    v7_0.j = 4;
                                                    String v16_6 = v3_1;
                                                    v15_3 = v1_9;
                                                    Object v20_2 = v0_3;
                                                    Object v0_26 = v13_2;
                                                    v13_2 = v21;
                                                    v1_3 = v0_26.deleteIfBeforeTime(v20_1, v2_2, v16_5, v4_0, v6_4, v7_0);
                                                    if (v1_3 != v9) {
                                                        v2_0 = v0_26;
                                                        v3_1 = v16_6;
                                                        v0_3 = v20_2;
                                                        if (((Number) v1_3).intValue() <= 0) {
                                                        } else {
                                                            v15_3.element = (v15_3.element + 1);
                                                        }
                                                        Object v1_8 = v13_2;
                                                        v13_2 = v2_0;
                                                        v2_0 = v1_8;
                                                        v7_0 = this;
                                                        v1_9 = v15_3;
                                                    } else {
                                                        return v9;
                                                    }
                                                }
                                            }
                                        } else {
                                            return v9;
                                        }
                                    }
                                } else {
                                    Object v0_11 = new StringBuilder();
                                    v0_11.append("所有数据上传完成，总计上传: ");
                                    v0_11.append(v1_14);
                                    v0_11.append(v8_0);
                                    com.yunke.util.j.a(v2_0, v0_11.toString());
                                    Object v0_14 = new StringBuilder();
                                    v0_14.append("统计数据上传完成，总计上传: ");
                                    v0_14.append(v1_14);
                                    v0_14.append(v8_0);
                                    com.yunke.util.j.a(v2_0, v0_14.toString());
                                    return androidx.work.ListenableWorker$Result.success();
                                }
                            } else {
                                return v9;
                            }
                        } else {
                            com.yunke.util.j.a("FunctionClickStatisticsUploadWorker", "没有待上传的数据");
                            return androidx.work.ListenableWorker$Result.success();
                        }
                    } else {
                        return v9;
                    }
                } else {
                    com.yunke.util.j.a("FunctionClickStatisticsUploadWorker", "依赖未就绪，跳过本次上传");
                    return androidx.work.ListenableWorker$Result.success();
                }
            } else {
                if (v0_28 == 1) {
                    v0_25 = this.g;
                    v3_8 = ((String) this.b);
                    v4_1 = ((com.yunke.repository.db.dao.FunctionClickStatisticsDao) this.a);
                    kotlin.ResultKt.throwOnFailure(p25);
                    v5_4 = p25;
                } else {
                    if (v0_28 == 2) {
                        v0_8 = this.i;
                        v1_14 = this.h;
                        v3_4 = this.g;
                        v5_1 = ((String) this.b);
                        v6_5 = ((com.yunke.repository.db.dao.FunctionClickStatisticsDao) this.a);
                        kotlin.ResultKt.throwOnFailure(p25);
                        v12_6 = p25;
                    } else {
                        if (v0_28 == 3) {
                            v0_18 = this.i;
                            v1_14 = this.h;
                            v3_4 = this.g;
                            v5_0 = ((java.util.List) this.d);
                            v6_1 = ((java.util.Iterator) this.c);
                            v11_1 = ((String) this.b);
                            v12_1 = ((com.yunke.repository.db.dao.FunctionClickStatisticsDao) this.a);
                            kotlin.ResultKt.throwOnFailure(p25);
                            v19 = " 条";
                            int v15 = 3;
                            v8_1 = p25;
                        } else {
                            if (v0_28 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                Object v0_2 = this.i;
                                String v3_0 = this.h;
                                v4_0 = this.g;
                                int v6_3 = ((java.util.Iterator) this.f);
                                int v11_3 = ((kotlin.jvm.internal.Ref$IntRef) this.e);
                                int v12_3 = ((java.util.List) this.d);
                                int v13_1 = ((java.util.Iterator) this.c);
                                Object v1_2 = ((String) this.b);
                                int v15_2 = ((com.yunke.repository.db.dao.FunctionClickStatisticsDao) this.a);
                                kotlin.ResultKt.throwOnFailure(p25);
                                v19 = " 条";
                                v8_2 = v0_2;
                                v0_3 = v13_1;
                                v13_2 = "FunctionClickStatisticsUploadWorker";
                                v2_0 = v15_2;
                                v15_3 = v11_3;
                                v11_4 = v3_0;
                                v3_1 = v12_3;
                                v12_4 = v6_3;
                                v6_4 = v1_2;
                                v1_3 = p25;
                            }
                        }
                    }
                }
            }
        } catch (Object v0_24) {
            v13_2 = v2_0;
        }
        Object v0_27 = v0_24.getMessage();
        Object v1_22 = new StringBuilder();
        v1_22.append("上传统计数据异常: ");
        v1_22.append(v0_27);
        com.yunke.util.j.c(v13_2, v1_22.toString());
        return androidx.work.ListenableWorker$Result.success();
    }
}
