package com.yunke.helper.autoTask;
public final class AiTaskManager$checkAiQuota$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.autoTask.AiTaskManager a;
    final synthetic String b;
    final synthetic kotlin.jvm.functions.Function0 c;

    AiTaskManager$checkAiQuota$1(com.yunke.helper.autoTask.AiTaskManager p1, String p2, kotlin.jvm.functions.Function0 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeBooleanDataEntity p3)
    {
        kotlin.jvm.functions.Function0 v3_3;
        super.onError(p3);
        if (p3 == null) {
            v3_3 = 0;
        } else {
            v3_3 = p3.getMessage();
        }
        String v0_2 = new StringBuilder();
        v0_2.append("checkAiQuota获取失败");
        v0_2.append(v3_3);
        com.yunke.util.j.c("AutoTaskQueueService", v0_2.toString());
        this.c.invoke();
        return;
    }

    public void b(com.yunke.entity.YunkeBooleanDataEntity p4)
    {
        kotlin.jvm.functions.Function0 v1_1;
        if (p4 == null) {
            v1_1 = 0;
        } else {
            v1_1 = p4.getData();
        }
        kotlin.jvm.functions.Function0 v4_1;
        String v0_4 = com.yunke.util.GsonUtils.a.d(v1_1);
        kotlin.jvm.functions.Function0 v1_4 = new StringBuilder();
        v1_4.append("checkAiQuota接口获取成功，");
        v1_4.append(v0_4);
        com.yunke.util.j.c("AutoTaskQueueService", v1_4.toString());
        if (p4 == null) {
            v4_1 = 0;
        } else {
            v4_1 = kotlin.jvm.internal.Intrinsics.areEqual(p4.getData(), Boolean.FALSE);
        }
        if (v4_1 == null) {
            com.yunke.util.j.c("AutoTaskQueueService", "当前限额或任务不符合条件，不执行AI任务");
            this.c.invoke();
            return;
        } else {
            com.yunke.helper.autoTask.AiTaskManager.b(this.a, this.b, this.c);
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeBooleanDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.c("AutoTaskQueueService", "checkAiQuota网络异常");
        this.c.invoke();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeBooleanDataEntity) p1));
        return;
    }
}
