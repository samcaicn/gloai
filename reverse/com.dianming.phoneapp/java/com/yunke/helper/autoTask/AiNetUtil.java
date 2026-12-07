package com.yunke.helper.autoTask;
public final class AiNetUtil {
    public static final com.yunke.helper.autoTask.AiNetUtil a;
    public static final int b;

    static AiNetUtil()
    {
        com.yunke.helper.autoTask.AiNetUtil.a = new com.yunke.helper.autoTask.AiNetUtil();
        return;
    }

    private AiNetUtil()
    {
        return;
    }

    public static synthetic void b(com.yunke.helper.autoTask.AiNetUtil p6, com.yunke.repository.model.TiktokTaskConfigModel p7, String p8, String p9, com.yunke.repository.db.table.AppInstanceModel p10, com.yunke.helper.autoTask.AiNetUtil$TaskCallback p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        p6.a(p7, p8, p9, p10, p11);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokTaskConfigModel p8, String p9, String p10, com.yunke.repository.db.table.AppInstanceModel p11, com.yunke.helper.autoTask.AiNetUtil$TaskCallback p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "taskTypeQ");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "completion");
        p8.setGenerateReply(0);
        if ((p8.getCommentSwitch() != 1) || (p8.getCommentAiSwitch() != 1)) {
            if ((p8.getDirectMsgSwitch() == 1) && (p8.getDirectMsgAiSwitch() == 1)) {
                p8.setGenerateReply(1);
            }
        } else {
            p8.setGenerateReply(1);
        }
        com.yunke.common.net.d.witchNewWxz().v2(p8).enqueue(new com.yunke.helper.autoTask.AiNetUtil$getExecuteId$1(p10, p8, p9, p11, p12));
        return;
    }

    public final void c(String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "taskKey");
        com.yunke.helper.autoTask.AiNetUtil$postAutoLog$1$1 v1_6 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.u1(p18);
        if (v1_6 != null) {
            com.yunke.common.net.entity.PostAutoTaskLogModel v2_0 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v2_0.setType("publish_wx_moments");
            v2_0.setDuration(0);
            v2_0.setTarget("");
            v2_0.setContent(com.yunke.util.GsonUtils.a.d(v1_6));
            v2_0.setAssId(p18);
            retrofit2.Call v0_2 = com.yunke.helper.task.TaskId.get().autoTerraceId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "get().autoTerraceId");
            v2_0.setThirdUserId(v0_2);
            retrofit2.Call v0_4 = com.yunke.helper.task.TaskId.get().autoTerraceName;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "get().autoTerraceName");
            v2_0.setThirdUserName(v0_4);
            com.yunke.common.net.d.witchNewWxz().X0(v2_0).enqueue(new com.yunke.helper.autoTask.AiNetUtil$postAutoLog$1$1());
        }
        return;
    }

    public final void d(String p4, com.yunke.common.net.entity.TaskEntity p5, com.yunke.helper.autoTask.AiNetUtil$TaskCallback p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "taskEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "completion");
        com.yunke.common.net.d.with().S0(new com.yunke.common.net.request.TaskKeyBody().taskKey(p5.getTaskKey())).enqueue(new com.yunke.helper.autoTask.AiNetUtil$startWakeUpTask$1(p6, p4, p5));
        return;
    }

    public final void e(String p4, String p5, com.yunke.helper.autoTask.AiNetUtil$TaskCallback p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "completion");
        retrofit2.Call v0_6 = com.yunke.helper.script.Script.a.n();
        com.yunke.helper.autoTask.AiNetUtil$updateTaskStatus$1 v1_0 = new StringBuilder();
        v1_0.append("AutoTaskQueueService---key:");
        v1_0.append(p5);
        com.yunke.util.j.c(v0_6, v1_0.toString());
        com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().userId(p4).taskKey(p5).setHosting(com.yunke.util.TaskAutoManager.a.k()).remark("托管完成").doStatus(3)).enqueue(new com.yunke.helper.autoTask.AiNetUtil$updateTaskStatus$1(p6, p4, p5));
        return;
    }
}
