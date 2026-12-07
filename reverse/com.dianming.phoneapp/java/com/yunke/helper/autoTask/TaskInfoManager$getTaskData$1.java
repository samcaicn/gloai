package com.yunke.helper.autoTask;
public final class TaskInfoManager$getTaskData$1 extends com.yunke.net.a {
    final synthetic com.yunke.repository.db.table.AppInstanceModel a;
    final synthetic com.yunke.repository.db.table.PendingTasksModel b;
    final synthetic String c;
    final synthetic kotlin.jvm.functions.Function3 d;
    final synthetic kotlin.jvm.functions.Function2 e;
    final synthetic kotlin.jvm.functions.Function0 f;
    final synthetic kotlin.jvm.functions.Function4 g;
    final synthetic kotlin.jvm.functions.Function4 h;
    final synthetic kotlin.jvm.functions.Function4 i;
    final synthetic com.yunke.helper.autoTask.TaskInfoManager j;
    final synthetic kotlin.jvm.functions.Function3 k;
    final synthetic kotlin.jvm.functions.Function3 l;
    final synthetic kotlin.jvm.functions.Function1 m;
    final synthetic kotlin.jvm.functions.Function3 n;
    final synthetic kotlin.jvm.functions.Function2 o;
    final synthetic kotlin.jvm.functions.Function4 p;

    TaskInfoManager$getTaskData$1(com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.repository.db.table.PendingTasksModel p2, String p3, kotlin.jvm.functions.Function3 p4, kotlin.jvm.functions.Function2 p5, kotlin.jvm.functions.Function0 p6, kotlin.jvm.functions.Function4 p7, kotlin.jvm.functions.Function4 p8, kotlin.jvm.functions.Function4 p9, com.yunke.helper.autoTask.TaskInfoManager p10, kotlin.jvm.functions.Function3 p11, kotlin.jvm.functions.Function3 p12, kotlin.jvm.functions.Function1 p13, kotlin.jvm.functions.Function3 p14, kotlin.jvm.functions.Function2 p15, kotlin.jvm.functions.Function4 p16)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        this.i = p9;
        this.j = p10;
        this.k = p11;
        this.l = p12;
        this.m = p13;
        this.n = p14;
        this.o = p15;
        this.p = p16;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p7)
    {
        StringBuilder v0_1;
        super.onError(p7);
        if (p7 == null) {
            v0_1 = "未知错误";
        } else {
            StringBuilder v0_2 = p7.getCode();
            String v1_1 = p7.getMsg();
            String v2_2 = new StringBuilder();
            v2_2.append("code: ");
            v2_2.append(v0_2);
            v2_2.append(", msg: ");
            v2_2.append(v1_1);
            v0_1 = v2_2.toString();
            if (v0_1 == null) {
            }
        }
        if ((p7 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(p7.getCode(), "10000"))) {
            com.yunke.helper.autoTask.FailedTaskCacheManager.q(this.c, this.b, this.a, "onError", v0_1);
        } else {
            String v3_4 = new StringBuilder();
            v3_4.append("任务删除，不处理");
            v3_4.append(v0_1);
            com.yunke.util.j.c("AutoTaskQueueService", v3_4.toString());
        }
        this.j.d(p7, this.c, this.b, this.o);
        String v7_1 = com.yunke.util.GsonUtils.a.d(p7);
        StringBuilder v0_7 = new StringBuilder();
        v0_7.append("onError");
        v0_7.append(v7_1);
        com.yunke.util.j.c("AutoTaskQueueService", v0_7.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p6, Throwable p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "t");
        super.onFailure(p6, p7);
        kotlin.jvm.functions.Function4 v0_3 = this.c;
        String v1_1 = this.b;
        com.yunke.repository.db.table.PendingTasksModel v2_1 = this.a;
        String v3 = p7.getMessage();
        if (v3 == null) {
            v3 = "网络请求失败";
        }
        com.yunke.helper.autoTask.FailedTaskCacheManager.q(v0_3, v1_1, v2_1, "onFailure", v3);
        this.p.invoke(p6, p7, this.c, this.b);
        com.yunke.util.j.c("AutoTaskQueueService", "onFailure");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "body");
        String v2_30 = com.yunke.util.GsonUtils.a;
        String v3_9 = v2_30.d(p32);
        StringBuilder v4_12 = v2_30.d(this.a);
        String v5_1 = new StringBuilder();
        v5_1.append("onSuccess---");
        v5_1.append(v3_9);
        v5_1.append("---appModel=");
        v5_1.append(v4_12);
        com.yunke.util.j.c("AutoTaskQueueService", v5_1.toString());
        com.yunke.helper.autoTask.FailedTaskCacheManager.p(this.b.getTaskKey(), this.c);
        java.util.List v1_2 = ((com.yunke.common.net.entity.TaskEntity) p32.getData());
        if (v1_2 == null) {
            this.d.invoke(this.c, this.b.getTaskKey(), "SERVICE_获取任务详情444");
            return;
        } else {
            String v3_8 = this.d;
            String v5_3 = this.c;
            com.yunke.repository.db.table.AppInstanceModel v7 = this.a;
            String v9_2 = this.g;
            com.yunke.repository.db.table.PendingTasksModel v10 = this.b;
            String v11_1 = this.h;
            String v12_1 = this.i;
            kotlin.jvm.functions.Function0 v32_1 = this.f;
            com.yunke.helper.autoTask.TaskInfoManager v16 = this.j;
            com.yunke.helper.autoTask.AiTaskAutoUtil v17_1 = this.m;
            String v19_1 = this.n;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskStatus(), "3")) {
                android.content.Context v18_2 = this.l;
                String v20_1 = this.k;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskStatus(), "6")) {
                    int v21_1 = v2_30;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskType(), "17")) {
                        String v6_0;
                        int v24_0;
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getDoStatus(), "3")) {
                            v24_0 = "AutoTaskQueueService";
                            v6_0 = 0;
                        } else {
                            if (v7 != null) {
                                String v2_42 = com.yunke.helper.UiApp.mContext;
                                v24_0 = "AutoTaskQueueService";
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_42, "mContext");
                                String v2_0 = com.yunke.repository.db.AppDB.Companion.get(v2_42).getAppInstanceDao().getAccountsByCategorySelect(v7.getCategoryName());
                                if ((v2_0 == null) || (v2_0.size() != 1)) {
                                } else {
                                    v6_0 = 1;
                                }
                            } else {
                                v24_0 = "AutoTaskQueueService";
                                v6_0 = 1;
                            }
                        }
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskType(), "15")) || ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskStatus(), "3")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskStatus(), "6")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskStatus(), "1")) && (v6_0 == null))))) {
                            String v0_1 = v1_2.getTaskKey();
                            String v6_3 = new StringBuilder();
                            v6_3.append(v0_1);
                            v6_3.append("========");
                            v6_3.append(com.yunke.helper.task.TaskId.get().mTaskKey);
                            com.yunke.util.j.a("AutoTaskQueueService====taskKey", v6_3.toString());
                            String v0_4 = v1_2.getTaskType();
                            if (v0_4 != null) {
                                String v2_13 = v0_4.hashCode();
                                if (v2_13 == 1573) {
                                    if (v0_4.equals("16")) {
                                        v32_1.invoke();
                                        v9_2.invoke(v5_3, v1_2, v10, v7);
                                        return;
                                    }
                                } else {
                                    if (v2_13 == 1634) {
                                        if (v0_4.equals("35")) {
                                            v32_1.invoke();
                                            v11_1.invoke(v5_3, v1_2, v10, v7);
                                            return;
                                        }
                                    } else {
                                        switch (v2_13) {
                                            case 1600:
                                                if (v0_4.equals("22")) {
                                                }
                                            case 1601:
                                                if (v0_4.equals("23")) {
                                                }
                                                break;
                                            case 1602:
                                                if (v0_4.equals("24")) {
                                                }
                                                break;
                                            default:
                                        }
                                        v32_1.invoke();
                                        v12_1.invoke(v5_3, v1_2, v10, v7);
                                        return;
                                    }
                                }
                            }
                            String v2_19 = v24_0;
                            com.yunke.util.j.c(v2_19, "--当前正常，直接去执行任务---");
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskType(), "3")) {
                                String v0_13 = v1_2.getAddFriendInfo();
                                if ((v0_13 == null) || (v0_13.isEmpty())) {
                                    String v0_86 = v1_2.getTaskKey();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_86, "it.taskKey");
                                    v3_8.invoke(v5_3, v0_86, "SERVICE_获取任务详情222");
                                    return;
                                }
                            }
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskType(), "4")) {
                                String v0_17 = v10.getSendPeople();
                                if ((v0_17 == null) || (v0_17.isEmpty())) {
                                    v32_1.invoke();
                                    com.yunke.helper.task.TaskId.get().mTaskKey = v1_2.getTaskKey();
                                    if (v7 == null) {
                                        com.yunke.helper.autoTask.AiRestUtil.a.f(v1_2);
                                        return;
                                    } else {
                                        String v0_85 = v21_1;
                                        com.yunke.helper.autoTask.AiTaskAutoUtil.I1(com.yunke.helper.autoTask.AiTaskAutoUtil.a, com.yunke.helper.autoTask.TaskInfoManager.a(v16), v0_85.d(v7), v0_85.d(v1_2), 0, 0, 0, 56, 0);
                                        return;
                                    }
                                }
                            }
                            String v0_19 = v21_1;
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskType(), "15")) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskType(), "29")) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskType(), "3")) {
                                        String v0_20 = v1_2.getAddFriendInfo();
                                        if ((v0_20 != null) && (!v0_20.isEmpty())) {
                                            if (((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskTypeQ(), "6")) || (com.yunke.helper.util.g.G("com.whatsapp"))) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskTypeQ(), "2")) || (com.yunke.helper.util.g.G("com.tencent.wework")))) {
                                                String v0_30 = v1_2.getTaskTypeQ();
                                                if (((v0_30 != null) && (v0_30.length() != 0)) || (com.yunke.helper.util.g.G("com.tencent.mm"))) {
                                                    com.yunke.helper.task.TaskId.get().mTaskKey = v1_2.getTaskKey();
                                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskTypeQ(), "6")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskTypeQ(), "2"))) {
                                                        v19_1.invoke(v5_3, v1_2, v7);
                                                        return;
                                                    } else {
                                                        v17_1.invoke(v1_2);
                                                        return;
                                                    }
                                                    java.util.List v1_10 = v1_2.getTaskKey();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "it.taskKey");
                                                    v3_8.invoke(v5_3, v1_10, "SERVICE_获取任务详情");
                                                    return;
                                                }
                                            }
                                            v3_8.invoke(v5_3, v10.getTaskKey(), "SERVICE_获取任务详情5555");
                                            return;
                                        } else {
                                            v3_8.invoke(v5_3, v10.getTaskKey(), "SERVICE_获取任务详情555-444");
                                            return;
                                        }
                                    } else {
                                        v32_1.invoke();
                                        com.yunke.helper.task.TaskId.get().mTaskKey = v1_2.getTaskKey();
                                        if (v7 == null) {
                                            com.yunke.helper.autoTask.AiRestUtil.a.f(v1_2);
                                        } else {
                                            com.yunke.helper.autoTask.AiTaskAutoUtil.I1(com.yunke.helper.autoTask.AiTaskAutoUtil.a, com.yunke.helper.autoTask.TaskInfoManager.a(v16), v0_19.d(v7), v0_19.d(v1_2), 0, 0, 0, 56, 0);
                                        }
                                        com.yunke.helper.task.data.w.c.clear();
                                        com.yunke.helper.task.data.w.b = "";
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskType(), "4")) {
                                            com.yunke.helper.task.data.w.b = v1_2.getTaskKey();
                                            String v0_49 = v10.getSendPeople();
                                            if ((v0_49 != null) && (!v0_49.isEmpty())) {
                                                java.util.List v1_6 = v10.getSendPeople();
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_6);
                                                com.yunke.helper.task.data.w.c.addAll(v1_6);
                                            }
                                        }
                                        return;
                                    }
                                } else {
                                    String v0_52 = v0_19.d(v1_2);
                                    StringBuilder v4_7 = new StringBuilder();
                                    v4_7.append("社媒互动任务---");
                                    v4_7.append(v0_52);
                                    com.yunke.util.j.c(v2_19, v4_7.toString());
                                    if (((v1_2.getWaterArmyConfig() != null) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getWaterArmyConfig().getPlatform(), "xhs")) || (com.yunke.helper.util.g.G("com.xingin.xhs")))) && (((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getWaterArmyConfig().getPlatform(), "tiktok")) || (com.yunke.helper.util.g.G("com.ss.android.ugc.aweme"))) && (((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getWaterArmyConfig().getPlatform(), "bilibili")) || (com.yunke.helper.util.g.G("tv.danmaku.bili"))) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getWaterArmyConfig().getPlatform(), "dazhong")) || (com.yunke.helper.util.g.G("com.dianping.v1")))))) {
                                        v32_1.invoke();
                                        v18_2.invoke(v5_3, v1_2, v10);
                                        return;
                                    } else {
                                        v3_8.invoke(v5_3, v10.getTaskKey(), "SERVICE_获取任务详情5555--未安装");
                                        return;
                                    }
                                }
                            } else {
                                String v0_76 = v0_19.d(v1_2);
                                StringBuilder v4_10 = new StringBuilder();
                                v4_10.append("视频号发布任务---");
                                v4_10.append(v0_76);
                                com.yunke.util.j.c(v2_19, v4_10.toString());
                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getIsCondition(), "1")) || (com.yunke.helper.util.g.G("com.xingin.xhs"))) {
                                    v32_1.invoke();
                                    v20_1.invoke(v5_3, v1_2, v10);
                                    return;
                                } else {
                                    v3_8.invoke(v5_3, v10.getTaskKey(), "SERVICE_获取任务详情5555--未安装");
                                    return;
                                }
                            }
                        } else {
                            java.util.List v1_8 = v1_2.getTaskKey();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "it.taskKey");
                            v3_8.invoke(v5_3, v1_8, "SERVICE_获取任务详情");
                            return;
                        }
                    } else {
                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskStatus(), "3")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskStatus(), "6")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getTaskStatus(), "1")))) {
                            this.e.invoke(v5_3, v1_2);
                            return;
                        } else {
                            java.util.List v1_9 = v1_2.getTaskKey();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "it.taskKey");
                            v3_8.invoke(v5_3, v1_9, "SERVICE_获取任务详情");
                            return;
                        }
                    }
                }
            }
            v1_10 = v1_2.getTaskKey();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "it.taskKey");
            v3_8.invoke(v5_3, v1_10, "SERVICE_获取任务详情");
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
