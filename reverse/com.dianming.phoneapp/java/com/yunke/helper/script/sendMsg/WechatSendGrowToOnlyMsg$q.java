package com.yunke.helper.script.sendMsg;
final class WechatSendGrowToOnlyMsg$q extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic com.yunke.common.net.entity.TaskEntity c;

    WechatSendGrowToOnlyMsg$q(String p1, com.yunke.common.net.entity.TaskEntity p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$q(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$q) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_4 = this.a;
        if (v1_4 == null) {
            kotlin.ResultKt.throwOnFailure(p9);
            this.a = 1;
            p9 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a, this);
            if (p9 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_4 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p9);
            }
        }
        if (!((Boolean) p9).booleanValue()) {
            if ((android.text.TextUtils.isEmpty(this.b)) && (!android.text.TextUtils.isEmpty(this.c.getTaskKey()))) {
                try {
                    String v6_3 = this.c.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "model.taskKey");
                    com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.b(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a, v6_3);
                    String v9_18 = com.yunke.helper.script.Script.a.n();
                    String v6_5 = this.c.getTaskKey();
                    StringBuilder v7_4 = new StringBuilder();
                    v7_4.append("任务执行成功，已清理taskKey=");
                    v7_4.append(v6_5);
                    v7_4.append("的缓存数据");
                    com.yunke.util.j.a(v9_18, v7_4.toString());
                    android.app.Application v3_4 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "mContext");
                    StringBuilder v2_7 = com.yunke.login.l0.C().userId;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "getNotNullAPPUser().userId");
                    String v1_7 = this.c.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "model.taskKey");
                    com.yunke.helper.autoTask.TaskWindowsManager.a.m(v3_4, v2_7, v1_7);
                } catch (String v9_21) {
                    String v1_9 = com.yunke.helper.script.Script.a.n();
                    String v9_22 = v9_21.getMessage();
                    StringBuilder v2_9 = new StringBuilder();
                    v2_9.append("清理缓存异常: ");
                    v2_9.append(v9_22);
                    com.yunke.util.j.c(v1_9, v2_9.toString());
                }
            }
        } else {
            String v9_24 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v9_24.n(), "任务结束，主动中断");
            if ((android.text.TextUtils.isEmpty(this.b)) && (!android.text.TextUtils.isEmpty(this.c.getTaskKey()))) {
                try {
                    StringBuilder v7_0 = this.c.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "model.taskKey");
                    com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.b(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a, v7_0);
                    String v9_1 = v9_24.n();
                    String v6_1 = this.c.getTaskKey();
                    StringBuilder v7_2 = new StringBuilder();
                    v7_2.append("任务执行成功，已清理taskKey=");
                    v7_2.append(v6_1);
                    v7_2.append("的缓存数据");
                    com.yunke.util.j.a(v9_1, v7_2.toString());
                    android.app.Application v3_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "mContext");
                    StringBuilder v2_1 = com.yunke.login.l0.C().userId;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getNotNullAPPUser().userId");
                    String v1_1 = this.c.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "model.taskKey");
                    com.yunke.helper.autoTask.TaskWindowsManager.a.m(v3_1, v2_1, v1_1);
                } catch (String v9_3) {
                    String v1_3 = com.yunke.helper.script.Script.a.n();
                    String v9_5 = v9_3.getMessage();
                    StringBuilder v2_3 = new StringBuilder();
                    v2_3.append("清理缓存异常: ");
                    v2_3.append(v9_5);
                    com.yunke.util.j.c(v1_3, v2_3.toString());
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
