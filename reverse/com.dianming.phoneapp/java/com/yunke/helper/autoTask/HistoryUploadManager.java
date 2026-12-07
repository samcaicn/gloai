package com.yunke.helper.autoTask;
public final class HistoryUploadManager {
    public static final com.yunke.helper.autoTask.HistoryUploadManager a;
    private static final java.util.Set b;
    private static final java.util.concurrent.ConcurrentHashMap c;
    public static final int d;

    static HistoryUploadManager()
    {
        com.yunke.helper.autoTask.HistoryUploadManager.a = new com.yunke.helper.autoTask.HistoryUploadManager();
        com.yunke.helper.autoTask.HistoryUploadManager.b = java.util.Collections.synchronizedSet(new java.util.LinkedHashSet());
        com.yunke.helper.autoTask.HistoryUploadManager.c = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.helper.autoTask.HistoryUploadManager.d = 8;
        return;
    }

    private HistoryUploadManager()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.autoTask.HistoryUploadManager p0, String p1, String p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.c(p1, p2, p3, p4);
    }

    public static final synthetic Object b(com.yunke.helper.autoTask.HistoryUploadManager p0, com.yunke.repository.model.AiAnalysisHistoryBody p1, kotlin.coroutines.Continuation p2)
    {
        return p0.h(p1, p2);
    }

    private final Object c(String p19, String p20, String p21, kotlin.coroutines.Continuation p22)
    {
        String v2_1;
        com.yunke.helper.autoTask.HistoryUploadManager v3_0;
        if (!(p22 instanceof com.yunke.helper.autoTask.HistoryUploadManager$a)) {
            v3_0 = this;
            v2_1 = new com.yunke.helper.autoTask.HistoryUploadManager$a(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.autoTask.HistoryUploadManager$a) p22);
            com.yunke.helper.autoTask.HistoryUploadManager v3_2 = ((com.yunke.helper.autoTask.HistoryUploadManager$a) p22).k;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.autoTask.HistoryUploadManager$a) p22).k = (v3_2 - -2147483648);
                v3_0 = this;
            }
        }
        int v13_5;
        int v1_9;
        Object v7_0;
        int v10_0;
        Object v15_5;
        String v9_2;
        String v14_3;
        Throwable v0_10;
        String v9_3;
        Object v15_1;
        Object v12_3;
        int v13_4;
        String v6_2;
        Object v12_1;
        int v1_10;
        String v2_2;
        StringBuilder v5_1;
        String v6_3;
        int v13_3;
        Throwable v0_1;
        StringBuilder v5_3;
        int v13_1;
        int v1_8;
        String v14_1;
        Object v15_3;
        Throwable v0_7 = v2_1.i;
        String v4_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v5_4 = v2_1.k;
        int v8_2 = 2;
        int v10_1 = 1;
        int v11_0 = 0;
        try {
            if (v5_4 == null) {
                kotlin.ResultKt.throwOnFailure(v0_7);
                StringBuilder v5_5 = com.yunke.helper.autoTask.HistoryUploadManager.b;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "uploadingTypes");
                try {
                    if (!v5_5.contains(p21)) {
                        v5_5.add(p21);
                        try {
                            StringBuilder v5_7 = new StringBuilder();
                            v5_7.append("开始上传历史记录: ");
                            v5_7.append(p21);
                            com.yunke.util.j.c("HistoryUploadManager", v5_7.toString());
                            v0_10 = p19;
                            v5_3 = v2_1;
                            v13_4 = v3_0;
                            v6_3 = 0;
                            v9_2 = 0;
                            v2_2 = p21;
                            v1_9 = p20;
                        } catch (Throwable v0_19) {
                            v2_2 = p20;
                            Throwable v0_27 = v0_19.getMessage();
                            String v4_10 = new StringBuilder();
                            v4_10.append("上传异常: ");
                            v4_10.append(v2_2);
                            v4_10.append("----");
                            v4_10.append(v0_27);
                            com.yunke.util.j.c("HistoryUploadManager", v4_10.toString());
                            int v1_24 = com.yunke.helper.autoTask.HistoryUploadManager.b;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_24, "uploadingTypes");
                            try {
                                v1_24.remove(v2_2);
                                com.yunke.helper.autoTask.HistoryUploadManager.c.remove(v2_2);
                                Throwable v0_25 = "HistoryUploadManager";
                                int v1_22 = new StringBuilder();
                            } catch (Throwable v0_32) {
                                throw v0_32;
                            }
                            v1_22.append("上传任务完成: ");
                            v1_22.append(v2_2);
                            com.yunke.util.j.c(v0_25, v1_22.toString());
                            return kotlin.Unit.INSTANCE;
                        } catch (Throwable v0_18) {
                            v2_2 = p20;
                            int v1_25 = com.yunke.helper.autoTask.HistoryUploadManager.b;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_25, "uploadingTypes");
                            try {
                                v1_25.remove(v2_2);
                                com.yunke.helper.autoTask.HistoryUploadManager.c.remove(v2_2);
                                String v4_13 = new StringBuilder();
                                v4_13.append("上传任务完成: ");
                                v4_13.append(v2_2);
                                com.yunke.util.j.c("HistoryUploadManager", v4_13.toString());
                                throw v0_18;
                            } catch (Throwable v0_30) {
                                throw v0_30;
                            }
                        }
                        String v6_4 = (v6_3 + v10_1);
                        Object v12_5 = kotlinx.coroutines.Dispatchers.getIO();
                        String v14_5 = new com.yunke.helper.autoTask.HistoryUploadManager$c(v0_10, v1_9, v11_0);
                        v5_3.a = v13_4;
                        v5_3.b = v0_10;
                        v5_3.c = v1_9;
                        v5_3.d = v2_2;
                        v5_3.f = v9_2;
                        v5_3.g = v6_4;
                        v5_3.k = v10_1;
                        Object v12_6 = kotlinx.coroutines.BuildersKt.withContext(v12_5, v14_5, v5_3);
                        if (v12_6 != v4_3) {
                            v6_2 = v0_10;
                            v0_7 = v12_6;
                            v12_3 = v9_2;
                            v9_3 = v1_9;
                            v1_8 = v6_4;
                            Throwable v0_11 = ((java.util.List) v0_7);
                            if (!v0_11.isEmpty()) {
                                String v14_7 = v0_11.iterator();
                                Object v15_4 = 0;
                                while (v14_7.hasNext()) {
                                    v15_4 += ((com.yunke.repository.model.AiAnalysisChatsBody) v14_7.next()).getHistory().size();
                                }
                                int v10_3 = new StringBuilder();
                                v10_3.append("第 ");
                                v10_3.append(v1_8);
                                v10_3.append(" 批次上传，共 ");
                                v10_3.append(v15_4);
                                v10_3.append(" 条记录");
                                com.yunke.util.j.c("HistoryUploadManager", v10_3.toString());
                                Object v7_8 = new com.yunke.repository.model.AiAnalysisHistoryBody(13, v9_3, v0_11);
                                v5_3.a = v13_4;
                                v5_3.b = v6_2;
                                v5_3.c = v9_3;
                                v5_3.d = v2_2;
                                v5_3.e = v0_11;
                                v5_3.f = v12_3;
                                v5_3.g = v1_8;
                                v5_3.h = v15_4;
                                v5_3.k = v8_2;
                                Object v7_9 = v13_4.h(v7_8, v5_3);
                                if (v7_9 != v4_3) {
                                    v13_5 = v0_11;
                                    v0_7 = v7_9;
                                    v7_0 = v13_4;
                                    v14_1 = v2_2;
                                    v2_1 = v5_3;
                                    v5_1 = v1_8;
                                    v1_10 = v15_4;
                                    v15_5 = v9_3;
                                    if (!((Boolean) v0_7).booleanValue()) {
                                        int v1_12 = new StringBuilder();
                                        v1_12.append("第 ");
                                        v1_12.append(v5_1);
                                        v1_12.append(" 批次上传失败: ");
                                        v1_12.append(v14_1);
                                        v1_12.append("，暂停上传，等待下次进入");
                                        com.yunke.util.j.c("HistoryUploadManager", v1_12.toString());
                                        v1_8 = v5_1;
                                        v2_2 = v14_1;
                                        if (v12_3 > null) {
                                            String v4_8 = new StringBuilder();
                                            v4_8.append("上传任务完成: ");
                                            v4_8.append(v2_2);
                                            v4_8.append("，总计上传 ");
                                            v4_8.append(v12_3);
                                            v4_8.append(" 条记录，共 ");
                                            v4_8.append(v1_8);
                                            v4_8.append(" 个批次");
                                            com.yunke.util.j.c("HistoryUploadManager", v4_8.toString());
                                        }
                                        int v1_20 = com.yunke.helper.autoTask.HistoryUploadManager.b;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_20, "uploadingTypes");
                                        try {
                                            v1_20.remove(v2_2);
                                            com.yunke.helper.autoTask.HistoryUploadManager.c.remove(v2_2);
                                            v0_25 = "HistoryUploadManager";
                                            v1_22 = new StringBuilder();
                                        } catch (Throwable v0_26) {
                                            throw v0_26;
                                        }
                                    } else {
                                        v0_1 = (v12_3 + v1_10);
                                        int v10_6 = new StringBuilder();
                                        v10_6.append("第 ");
                                        v10_6.append(v5_1);
                                        v10_6.append(" 批次上传成功: ");
                                        v10_6.append(v14_1);
                                        v10_6.append("，本批次 ");
                                        v10_6.append(v1_10);
                                        v10_6.append(" 条记录");
                                        com.yunke.util.j.c("HistoryUploadManager", v10_6.toString());
                                        int v1_17 = new java.util.ArrayList();
                                        String v9_5 = v13_5.iterator();
                                        while (v9_5.hasNext()) {
                                            int v10_11 = ((com.yunke.repository.model.AiAnalysisChatsBody) v9_5.next()).getHistory();
                                            Object v12_11 = new java.util.ArrayList();
                                            int v10_12 = v10_11.iterator();
                                            while (v10_12.hasNext()) {
                                                int v8_10;
                                                int v13_8 = ((com.yunke.repository.model.AiAnalysisChatsHistoryBody) v10_12.next());
                                                if (v13_8.getMsgId() == -1) {
                                                    v8_10 = 0;
                                                } else {
                                                    v8_10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v13_8.getMsgId());
                                                }
                                                if (v8_10 != 0) {
                                                    v12_11.add(v8_10);
                                                }
                                                int v11 = 0;
                                            }
                                            kotlin.collections.CollectionsKt.addAll(v1_17, v12_11);
                                            v11 = 0;
                                        }
                                        if (v1_17.isEmpty()) {
                                            com.yunke.util.j.c("HistoryUploadManager", "警告：没有找到有效的记录ID");
                                            v12_1 = v14_1;
                                            int v8_7 = kotlinx.coroutines.Dispatchers.getIO();
                                            v10_0 = 0;
                                            String v9_10 = new com.yunke.helper.autoTask.HistoryUploadManager$d(v6_2, v15_5, 0);
                                            v2_1.a = v7_0;
                                            v2_1.b = v6_2;
                                            v2_1.c = v15_5;
                                            v2_1.d = v12_1;
                                            v2_1.e = 0;
                                            v2_1.f = v0_1;
                                            v2_1.g = v5_1;
                                            v2_1.k = 4;
                                            int v8_8 = kotlinx.coroutines.BuildersKt.withContext(v8_7, v9_10, v2_1);
                                            if (v8_8 != v4_3) {
                                                v9_2 = v0_1;
                                                v14_3 = v6_2;
                                                v0_7 = v8_8;
                                                v13_3 = v15_5;
                                                v6_3 = v5_1;
                                                v15_3 = v7_0;
                                                v5_3 = v2_1;
                                                v2_2 = v12_1;
                                                Throwable v0_5 = ((Number) v0_7).intValue();
                                                if (v0_5 <= null) {
                                                    int v1_6 = new StringBuilder();
                                                    v1_6.append("所有历史记录上传完成: ");
                                                    v1_6.append(v2_2);
                                                    v1_6.append("，总计上传 ");
                                                    v1_6.append(v9_2);
                                                    v1_6.append(" 条记录");
                                                    com.yunke.util.j.c("HistoryUploadManager", v1_6.toString());
                                                    v1_8 = v6_3;
                                                    v12_3 = v9_2;
                                                } else {
                                                    int v8_1 = new StringBuilder();
                                                    v8_1.append("还有 ");
                                                    v8_1.append(v0_5);
                                                    v8_1.append(" 条记录待上传，准备下一批次...");
                                                    com.yunke.util.j.c("HistoryUploadManager", v8_1.toString());
                                                    v11_0 = v10_0;
                                                    v1_9 = v13_3;
                                                    v0_10 = v14_3;
                                                    v13_4 = v15_3;
                                                    v8_2 = 2;
                                                    v10_1 = 1;
                                                }
                                            }
                                        } else {
                                            int v8_5 = kotlinx.coroutines.Dispatchers.getIO();
                                            String v9_8 = new com.yunke.helper.autoTask.HistoryUploadManager$b(v1_17, 0);
                                            v2_1.a = v7_0;
                                            v2_1.b = v6_2;
                                            v2_1.c = v15_5;
                                            v2_1.d = v14_1;
                                            v2_1.e = 0;
                                            v2_1.f = v0_1;
                                            v2_1.g = v5_1;
                                            v2_1.k = 3;
                                            if (kotlinx.coroutines.BuildersKt.withContext(v8_5, v9_8, v2_1) != v4_3) {
                                                v12_1 = v14_1;
                                                v13_1 = v15_5;
                                                v14_1 = v6_2;
                                                v15_1 = v7_0;
                                                v6_2 = v14_1;
                                                v7_0 = v15_1;
                                                v15_5 = v13_1;
                                            } else {
                                            }
                                        }
                                    }
                                }
                            } else {
                                String v4_5 = new StringBuilder();
                                v4_5.append("没有更多待上传的历史记录: ");
                                v4_5.append(v2_2);
                                com.yunke.util.j.c("HistoryUploadManager", v4_5.toString());
                            }
                        } else {
                        }
                    } else {
                        String v2_10 = new StringBuilder();
                        v2_10.append("上传任务 ");
                        v2_10.append(p21);
                        v2_10.append(" 已在执行中");
                        com.yunke.util.j.c("HistoryUploadManager", v2_10.toString());
                        return kotlin.Unit.INSTANCE;
                    }
                } catch (Throwable v0_17) {
                    throw v0_17;
                }
            } else {
                if (v5_4 == 1) {
                    v1_8 = v2_1.g;
                    StringBuilder v5_16 = v2_1.f;
                    String v6_8 = ((String) v2_1.d);
                    v9_3 = ((String) v2_1.c);
                    Object v12_13 = ((String) v2_1.b);
                    v13_4 = ((com.yunke.helper.autoTask.HistoryUploadManager) v2_1.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_7);
                        v5_3 = v2_1;
                        v2_2 = v6_8;
                        v6_2 = v12_13;
                        v12_3 = v5_16;
                    } catch (Throwable v0_19) {
                        v2_2 = v6_2;
                    } catch (Throwable v0_18) {
                        v2_2 = v6_2;
                    }
                } else {
                    if (v5_4 == 2) {
                        v1_10 = v2_1.h;
                        v5_1 = v2_1.g;
                        v12_3 = v2_1.f;
                        v13_5 = ((java.util.List) v2_1.e);
                        v14_1 = ((String) v2_1.d);
                        v15_5 = ((String) v2_1.c);
                        String v9_1 = ((String) v2_1.b);
                        String v6_1 = ((com.yunke.helper.autoTask.HistoryUploadManager) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_7);
                        v7_0 = v6_1;
                        v6_2 = v9_1;
                    } else {
                        if (v5_4 == 3) {
                            int v1_1 = v2_1.g;
                            StringBuilder v5_0 = v2_1.f;
                            v12_1 = ((String) v2_1.d);
                            v13_1 = ((String) v2_1.c);
                            v14_1 = ((String) v2_1.b);
                            v15_1 = ((com.yunke.helper.autoTask.HistoryUploadManager) v2_1.a);
                            kotlin.ResultKt.throwOnFailure(v0_7);
                            v0_1 = v5_0;
                            v5_1 = v1_1;
                        } else {
                            if (v5_4 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                int v1_4 = v2_1.g;
                                StringBuilder v5_2 = v2_1.f;
                                v12_1 = ((String) v2_1.d);
                                v13_3 = ((String) v2_1.c);
                                v14_3 = ((String) v2_1.b);
                                v15_3 = ((com.yunke.helper.autoTask.HistoryUploadManager) v2_1.a);
                                kotlin.ResultKt.throwOnFailure(v0_7);
                                v9_2 = v5_2;
                                v10_0 = 0;
                                v6_3 = v1_4;
                            }
                        }
                    }
                }
            }
        } catch (Throwable v0_19) {
            v2_2 = v14_1;
        } catch (Throwable v0_18) {
            v2_2 = v14_1;
        } catch (Throwable v0_19) {
            v2_2 = v12_1;
        } catch (Throwable v0_18) {
            v2_2 = v12_1;
        }
        return v4_3;
    }

    public static synthetic void f(com.yunke.helper.autoTask.HistoryUploadManager p0, String p1, String p2, long p3, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 3000;
        }
        p0.e(p1, p2, p3);
        return;
    }

    private final Object h(com.yunke.repository.model.AiAnalysisHistoryBody p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.autoTask.HistoryUploadManager$g v0_2;
        if (!(p6 instanceof com.yunke.helper.autoTask.HistoryUploadManager$g)) {
            v0_2 = new com.yunke.helper.autoTask.HistoryUploadManager$g(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.autoTask.HistoryUploadManager$g) p6);
            Object v1_2 = ((com.yunke.helper.autoTask.HistoryUploadManager$g) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.autoTask.HistoryUploadManager$g) p6).c = (v1_2 - -2147483648);
            }
        }
        Boolean v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            Boolean v6_3 = new com.yunke.helper.autoTask.HistoryUploadManager$uploadToServer$2(p5, 0);
            v0_2.c = 1;
            v6_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(30000, v6_3, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        Boolean v5_3;
        Boolean v6_5 = ((Boolean) v6_1);
        if (v6_5 == null) {
            v5_3 = 0;
        } else {
            v5_3 = v6_5.booleanValue();
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v5_3);
    }

    public final boolean d(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        String v0_4 = new StringBuilder();
        v0_4.append(p2);
        v0_4.append("_");
        v0_4.append(p3);
        Throwable v2_1 = v0_4.toString();
        java.util.Set v3_1 = com.yunke.helper.autoTask.HistoryUploadManager.b;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "uploadingTypes");
        try {
            return v3_1.contains(v2_1);
        } catch (Throwable v2_3) {
            throw v2_3;
        }
    }

    public final void e(String p15, String p16, long p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "type");
        String v0_12 = new StringBuilder();
        v0_12.append(p15);
        v0_12.append("_");
        v0_12.append(p16);
        String v5 = v0_12.toString();
        try {
            if (!com.yunke.helper.autoTask.HistoryUploadManager.b.contains(v5)) {
                java.util.concurrent.ConcurrentHashMap v7 = com.yunke.helper.autoTask.HistoryUploadManager.c;
                String v0_4 = ((kotlinx.coroutines.Job) v7.get(v5));
                if (v0_4 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "uploadJobs[key]");
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_4, 0, 1, 0);
                }
                kotlinx.coroutines.CoroutineScope v8 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO());
                com.yunke.helper.autoTask.HistoryUploadManager$e v11 = new com.yunke.helper.autoTask.HistoryUploadManager$e;
                v11(p17, p15, p16, v5, 0);
                v7.put(v5, kotlinx.coroutines.BuildersKt.launch$default(v8, 0, 0, v11, 3, 0));
                String v0_11 = new StringBuilder();
                v0_11.append("已安排上传任务: ");
                v0_11.append(v5);
                v0_11.append("，延迟 ");
                v0_11.append(p17);
                v0_11.append("ms");
                com.yunke.util.j.c("HistoryUploadManager", v0_11.toString());
                return;
            } else {
                String v0_15 = new StringBuilder();
                v0_15.append("类型 ");
                v0_15.append(v5);
                v0_15.append(" 正在上传中，跳过");
                com.yunke.util.j.c("HistoryUploadManager", v0_15.toString());
                return;
            }
        } catch (String v0_5) {
            throw v0_5;
        }
    }

    public final void g(String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "type");
        String v0_4 = new StringBuilder();
        v0_4.append(p10);
        v0_4.append("_");
        v0_4.append(p11);
        String v0_1 = v0_4.toString();
        kotlinx.coroutines.CoroutineDispatcher v1_2 = ((kotlinx.coroutines.Job) com.yunke.helper.autoTask.HistoryUploadManager.c.get(v0_1));
        if (v1_2 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v1_2, 0, 1, 0);
        }
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.autoTask.HistoryUploadManager$f(p10, p11, v0_1, 0), 3, 0);
        return;
    }
}
