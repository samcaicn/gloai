package com.yunke.helper.autoTask;
public final class AiTaskManager$getAiReminder$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.autoTask.AiTaskManager a;
    final synthetic String b;
    final synthetic kotlin.jvm.functions.Function0 c;

    AiTaskManager$getAiReminder$1(com.yunke.helper.autoTask.AiTaskManager p1, String p2, kotlin.jvm.functions.Function0 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        kotlin.jvm.functions.Function0 v3_3;
        super.onError(p3);
        if (p3 == null) {
            v3_3 = 0;
        } else {
            v3_3 = p3.getMessage();
        }
        String v0_2 = new StringBuilder();
        v0_2.append("getAiReminder点数获取失败");
        v0_2.append(v3_3);
        com.yunke.util.j.c("AutoTaskQueueService", v0_2.toString());
        this.c.invoke();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.c("AutoTaskQueueService", "getAiRemind网络异常");
        this.c.invoke();
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p8)
    {
        kotlin.Unit v8_5;
        if (p8 == null) {
            v8_5 = 0;
        } else {
            kotlin.Unit v8_7 = ((com.yunke.common.net.entity.AiReminderEntity) p8.getData());
            if (v8_7 == null) {
            } else {
                kotlin.jvm.functions.Function0 v2 = this.c;
                if (v8_7.getRemainingTimes() < ((double) v8_7.getRechargePointsMust())) {
                    com.yunke.util.j.c("AutoTaskQueueService", "AI点数不足，无法执行任务");
                    v2.invoke();
                } else {
                    com.yunke.helper.autoTask.AiTaskManager.a(this.a, this.b, v2);
                }
                v8_5 = kotlin.Unit.INSTANCE;
            }
        }
        if (v8_5 == null) {
            this.c.invoke();
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
