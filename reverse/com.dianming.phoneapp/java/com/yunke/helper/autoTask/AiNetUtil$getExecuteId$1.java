package com.yunke.helper.autoTask;
public final class AiNetUtil$getExecuteId$1 extends com.yunke.net.a {
    final synthetic String a;
    final synthetic com.yunke.repository.model.TiktokTaskConfigModel b;
    final synthetic String c;
    final synthetic com.yunke.repository.db.table.AppInstanceModel d;
    final synthetic com.yunke.helper.autoTask.AiNetUtil$TaskCallback e;

    AiNetUtil$getExecuteId$1(String p1, com.yunke.repository.model.TiktokTaskConfigModel p2, String p3, com.yunke.repository.db.table.AppInstanceModel p4, com.yunke.helper.autoTask.AiNetUtil$TaskCallback p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p3)
    {
        super.onError(p3);
        com.yunke.helper.autoTask.AiNetUtil$TaskCallback v3_3 = com.yunke.util.GsonUtils.a.d(p3);
        String v0_4 = new StringBuilder();
        v0_4.append("getExecuteId--onError-");
        v0_4.append(v3_3);
        com.yunke.util.j.c("AutoTaskQueueService", v0_4.toString());
        this.e.a("", "", "handleTaskOther");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.c("AutoTaskQueueService", "getExecuteId网络异常");
        this.e.a("", "", "handleTaskOther");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p8)
    {
        com.yunke.helper.autoTask.AiNetUtil$getExecuteId$1$b v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "body");
        com.yunke.helper.autoTask.AiNetUtil$getExecuteId$1$b v0_3 = this.a;
        if ((v0_3 == null) || ((v0_3.length() <= 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.a, "5")))) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        com.yunke.helper.script.Script v8_2 = ((com.yunke.repository.model.TiktokTaskIdModel) p8.getData());
        if (v8_2 != null) {
            com.yunke.helper.script.Script v8_5;
            String v1_0 = this.b;
            String v2 = this.c;
            com.yunke.repository.db.table.AppInstanceModel v3 = this.d;
            v1_0.setId(v8_2.getExecuteId());
            v1_0.setTodayFollowMax((v8_2.getMaxNum() - v8_2.getTodayNum()));
            v1_0.setSource(2);
            v1_0.setTaskId(v2);
            if (v0_2 == null) {
                v8_5 = "1";
            } else {
                v8_5 = "4";
            }
            v1_0.setType(v8_5);
            String v4_4 = com.yunke.util.GsonUtils.a.d(v1_0);
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("---model--");
            v5_1.append(v4_4);
            com.yunke.util.LogUtils.a.c(v5_1.toString());
            com.yunke.helper.autoTask.AiRestUtil.a.e();
            com.yunke.util.TaskAutoManager.a.s();
            com.yunke.helper.autoTask.AutoTaskQueueService.m.g(v0_2);
            com.yunke.helper.task.TaskId.get().mTaskKey = v2;
            if (v0_2 == null) {
                com.yunke.helper.script.Script.a.B(new com.yunke.helper.autoTask.AiNetUtil$getExecuteId$1$b(v1_0, v2, v3), "抖音运营");
            } else {
                com.yunke.helper.script.Script.a.B(new com.yunke.helper.autoTask.AiNetUtil$getExecuteId$1$a(v1_0, v2, v3), "小红书运营");
                return;
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
