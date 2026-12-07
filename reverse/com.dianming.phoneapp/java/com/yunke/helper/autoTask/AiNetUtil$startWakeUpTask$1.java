package com.yunke.helper.autoTask;
public final class AiNetUtil$startWakeUpTask$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.autoTask.AiNetUtil$TaskCallback a;
    final synthetic String b;
    final synthetic com.yunke.common.net.entity.TaskEntity c;

    AiNetUtil$startWakeUpTask$1(com.yunke.helper.autoTask.AiNetUtil$TaskCallback p1, String p2, com.yunke.common.net.entity.TaskEntity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p1)
    {
        super.onError(p1);
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p15)
    {
        if ((p15 != null) && (p15.getData() != null)) {
            com.yunke.util.GsonUtils v0_8 = com.yunke.util.GsonUtils.a.d(p15.getData());
            kotlin.Unit v1_0 = new StringBuilder();
            v1_0.append("----客户唤醒数量数据---");
            v1_0.append(v0_8);
            com.yunke.util.j.c("AutoTaskQueueService", v1_0.toString());
            String v15_1 = p15.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_1, "body.data");
            com.yunke.util.GsonUtils v0_5 = new java.util.ArrayList();
            String v15_2 = v15_1.iterator();
            while (v15_2.hasNext()) {
                String v2_1 = v15_2.next();
                if (((com.yunke.common.net.entity.WakeupInfoEntity) v2_1).getNum() > 0) {
                    v0_5.add(v2_1);
                }
            }
            String v15_3 = this.c;
            if (v0_5.isEmpty()) {
                com.yunke.util.j.c("AutoTaskQueueService", "唤醒没有回复数据");
            } else {
                kotlin.Unit v1_3;
                com.yunke.util.GsonUtils v3_3 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "mContext");
                String v2_7 = com.yunke.repository.db.AppDB.Companion.get(v3_3).getAppInstanceDao().getAccountsByCategorySelect("微信");
                if (v2_7 == null) {
                    v1_3 = 0;
                } else {
                    com.yunke.util.GsonUtils v3_6 = com.yunke.util.GsonUtils.a.d(v2_7);
                    com.yunke.helper.autoTask.AiTaskAutoUtil v5_2 = new StringBuilder();
                    v5_2.append("--所有的多开账号--");
                    v5_2.append(v3_6);
                    com.yunke.util.j.c("AutoTaskQueueService", v5_2.toString());
                    com.yunke.util.GsonUtils v3_9 = new java.util.ArrayList();
                    String v2_8 = v2_7.iterator();
                    while (v2_8.hasNext()) {
                        com.yunke.helper.autoTask.AiTaskAutoUtil v5_0 = v2_8.next();
                        android.app.Application v6_1 = ((com.yunke.repository.db.table.AppInstanceModel) v5_0);
                        if (!v0_5.isEmpty()) {
                            String v7_2 = v0_5.iterator();
                            while (v7_2.hasNext()) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.WakeupInfoEntity) v7_2.next()).getUserWxAlias(), v6_1.getAccount())) {
                                    v3_9.add(v5_0);
                                    break;
                                }
                            }
                        }
                    }
                    if (v3_9.isEmpty()) {
                        com.yunke.util.j.c("AutoTaskQueueService", "唤醒没有正确的微信号");
                        v1_3 = kotlin.Unit.INSTANCE;
                    } else {
                        com.yunke.helper.autoTask.AiRestUtil.a.e();
                        android.app.Application v6_3 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "mContext");
                        com.yunke.util.GsonUtils v0_0 = com.yunke.util.GsonUtils.a;
                        com.yunke.helper.autoTask.AiTaskAutoUtil.I1(com.yunke.helper.autoTask.AiTaskAutoUtil.a, v6_3, v0_0.d(kotlin.collections.CollectionsKt.first(v3_9)), v0_0.d(v15_3), 0, 0, 0, 56, 0);
                        return;
                    }
                }
                if (v1_3 == null) {
                    com.yunke.helper.autoTask.AiRestUtil.a.e();
                    String v2_13 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_13, "mContext");
                    com.yunke.util.GsonUtils v3_10 = com.yunke.util.GsonUtils.a;
                    com.yunke.helper.autoTask.AiTaskAutoUtil.a.m2(v2_13, v3_10.d(v15_3), v3_10.d(v0_5));
                    return;
                }
            }
        }
        String v15_5 = this.a;
        com.yunke.util.GsonUtils v0_7 = this.b;
        kotlin.Unit v1_6 = this.c.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "taskEntity.taskKey");
        v15_5.a(v0_7, v1_6, "updateTaskStatus");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
