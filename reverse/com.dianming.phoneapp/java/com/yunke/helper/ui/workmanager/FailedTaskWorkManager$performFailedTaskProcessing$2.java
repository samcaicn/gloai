package com.yunke.helper.ui.workmanager;
final class FailedTaskWorkManager$performFailedTaskProcessing$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;

    FailedTaskWorkManager$performFailedTaskProcessing$2(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.ui.workmanager.FailedTaskWorkManager$performFailedTaskProcessing$2(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.workmanager.FailedTaskWorkManager$performFailedTaskProcessing$2) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        boolean v1_10;
        StringBuilder v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v1_5 = this.b;
        try {
            if (!v1_5) {
                kotlin.ResultKt.throwOnFailure(p10);
                String v10_6 = com.yunke.helper.autoTask.FailedTaskCacheManager.k();
                if (v10_6 > null) {
                    boolean v1_4 = new StringBuilder();
                    v1_4.append("已删除 ");
                    v1_4.append(v10_6);
                    v1_4.append(" 个非今天的失败任务缓存");
                    com.yunke.util.j.a("FailedTaskWorkManager", v1_4.toString());
                }
                this.b = 1;
                p10 = com.yunke.helper.autoTask.FailedTaskCacheManager.g(0, this, 1, 0);
                if (p10 != v0_0) {
                    String v10_14 = ((Number) p10).intValue();
                    if (v10_14 <= null) {
                        com.yunke.util.j.a("FailedTaskWorkManager", "没有需要回填的今天失败任务");
                    } else {
                        boolean v1_7 = new StringBuilder();
                        v1_7.append("已回填 ");
                        v1_7.append(v10_14);
                        v1_7.append(" 个今天的失败任务到数据库");
                        com.yunke.util.j.a("FailedTaskWorkManager", v1_7.toString());
                    }
                    this.b = 2;
                    p10 = com.yunke.helper.autoTask.AiAutoDBUtil.a.z("1", this);
                    if (p10 != v0_0) {
                        v1_10 = ((java.util.List) p10);
                        this.a = ((java.util.List) p10);
                        this.b = 3;
                        p10 = com.yunke.helper.autoTask.AiAutoDBUtil.a.z("2", this);
                        if (p10 != v0_0) {
                            java.util.LinkedHashSet v3_2 = new java.util.LinkedHashSet();
                            if (v1_10) {
                                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_2.addAll(v1_10));
                            }
                            if (((java.util.List) p10) != null) {
                                kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_2.addAll(((java.util.List) p10)));
                            }
                            if (v3_2.isEmpty()) {
                                com.yunke.util.j.a("FailedTaskWorkManager", "没有需要处理的服务器任务");
                            } else {
                                String v10_24 = kotlin.collections.CollectionsKt.toList(v3_2);
                                this.a = 0;
                                this.b = 4;
                                p10 = com.yunke.helper.autoTask.FailedTaskCacheManager.o(v10_24, this);
                                if (p10 != v0_0) {
                                    String v10_28 = ((Number) p10).intValue();
                                    StringBuilder v0_2 = new StringBuilder();
                                    v0_2.append("已处理 ");
                                    v0_2.append(v10_28);
                                    v0_2.append(" 个服务器任务（重置失败任务或新增任务）");
                                    com.yunke.util.j.a("FailedTaskWorkManager", v0_2.toString());
                                } else {
                                    return v0_0;
                                }
                            }
                        } else {
                            return v0_0;
                        }
                    } else {
                        return v0_0;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_5 == 1) {
                    kotlin.ResultKt.throwOnFailure(p10);
                } else {
                    if (v1_5 == 2) {
                        kotlin.ResultKt.throwOnFailure(p10);
                    } else {
                        if (v1_5 == 3) {
                            v1_10 = ((java.util.List) this.a);
                            kotlin.ResultKt.throwOnFailure(p10);
                        } else {
                            if (v1_5 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(p10);
                            }
                        }
                    }
                }
            }
        } catch (String v10_7) {
            String v10_8 = v10_7.getMessage();
            StringBuilder v0_6 = new StringBuilder();
            v0_6.append("失败任务处理异常: ");
            v0_6.append(v10_8);
            com.yunke.util.j.c("FailedTaskWorkManager", v0_6.toString());
        } catch (String v10_3) {
            String v10_4 = v10_3.getMessage();
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append("获取或处理服务器任务列表异常: ");
            v0_4.append(v10_4);
            com.yunke.util.j.c("FailedTaskWorkManager", v0_4.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
