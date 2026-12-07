package com.yunke.helper.autoTask;
final class AiTaskStartActivity$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.repository.db.table.AppInstanceModel b;
    final synthetic com.yunke.helper.autoTask.AiTaskStartActivity c;
    final synthetic com.yunke.common.net.entity.TaskEntity d;
    final synthetic com.yunke.repository.db.table.AggregateChatModel e;

    AiTaskStartActivity$c(com.yunke.repository.db.table.AppInstanceModel p1, com.yunke.helper.autoTask.AiTaskStartActivity p2, com.yunke.common.net.entity.TaskEntity p3, com.yunke.repository.db.table.AggregateChatModel p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.autoTask.AiTaskStartActivity$c(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiTaskStartActivity$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p13)
    {
        kotlin.Unit v13_11;
        com.yunke.helper.autoTask.AiTaskStartActivity v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.entity.TaskEntity v1_6 = this.a;
        if (v1_6 == null) {
            kotlin.ResultKt.throwOnFailure(p13);
            com.yunke.util.TaskAutoManager.a.w(1);
            com.yunke.common.net.entity.TaskEntity v1_5 = this.b;
            com.yunke.helper.autoTask.AiTaskStartActivity v11_0 = this.c;
            this.a = 1;
            p13 = com.yunke.helper.script.CheckAppInfoScriptSuspend.a.d(v1_5, 1, v11_0, this);
            if (p13 != v0_0) {
                v13_11 = ((String) p13);
                com.yunke.common.net.entity.TaskEntity v1_8 = new StringBuilder();
                v1_8.append("CheckAppInfoScript====result====");
                v1_8.append(((String) p13));
                com.yunke.util.j.a("AutoTaskQueueService", v1_8.toString());
                com.yunke.common.net.entity.TaskEntity v1_10 = com.yunke.util.TaskAutoManager.a;
                v1_10.w(0);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((String) p13), "主动中断")) {
                    if (android.text.TextUtils.isEmpty(((String) p13))) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("----当前异常，重启一次");
                        com.yunke.util.j.c("AutoTaskQueueService", "----当前异常，重启一次");
                        v1_10.w(1);
                        com.yunke.common.net.entity.TaskEntity v1_11 = this.b;
                        com.yunke.helper.autoTask.AiTaskStartActivity v11_5 = this.c;
                        this.a = 2;
                        p13 = com.yunke.helper.script.CheckAppInfoScriptSuspend.a.d(v1_11, 1, v11_5, this);
                        if (p13 != v0_0) {
                            v13_11 = ((String) p13);
                            com.yunke.util.TaskAutoManager.a.w(0);
                        } else {
                            return v0_0;
                        }
                    }
                } else {
                    kotlin.Unit v13_15 = this.c;
                    com.yunke.helper.autoTask.AiTaskStartActivity v0_12 = new android.content.Intent();
                    com.yunke.common.net.entity.TaskEntity v1_12 = this.c;
                    v0_12.putExtra("type", "cancel");
                    v0_12.setClass(v1_12, com.yunke.helper.autoTask.AutoTaskQueueService);
                    v13_15.startService(v0_12);
                    this.c.finish();
                    com.yunke.util.j.c("AutoTaskQueueService", "----主动中断");
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v1_6 == 1) {
                kotlin.ResultKt.throwOnFailure(p13);
            } else {
                if (v1_6 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p13);
                }
            }
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v13_11, "主动中断")) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(v13_11, "未登录")) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("当前未登录");
            }
            this.c.P();
            com.yunke.helper.autoTask.AiTaskStartActivity v0_22 = new StringBuilder();
            v0_22.append("result---");
            v0_22.append(v13_11);
            com.yunke.util.j.c("AutoTaskQueueService", v0_22.toString());
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v13_11, "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v13_11, "重新获取"))) {
                com.yunke.util.TaskAutoManager.a.w(0);
                com.yunke.helper.autoTask.AiTaskStartActivity.N(this.c, this.d, v13_11, this.b, this.e);
                return kotlin.Unit.INSTANCE;
            } else {
                com.yunke.util.j.c("AutoTaskQueueService", "----信息不一致，重新获取账号信息");
                kotlin.Unit v13_3 = this.c;
                com.yunke.helper.autoTask.AiTaskStartActivity v0_8 = new android.content.Intent();
                com.yunke.repository.db.table.AppInstanceModel v2_1 = this.c;
                v0_8.putExtra("ids", this.b.getCategoryName());
                v0_8.setClass(v2_1, com.yunke.helper.autoTask.AiMoreAppInfoActivity);
                v13_3.startActivity(v0_8);
                this.c.finish();
                return kotlin.Unit.INSTANCE;
            }
        } else {
            kotlin.Unit v13_6 = this.c;
            com.yunke.helper.autoTask.AiTaskStartActivity v0_10 = new android.content.Intent();
            com.yunke.common.net.entity.TaskEntity v1_4 = this.c;
            v0_10.putExtra("type", "cancel");
            v0_10.setClass(v1_4, com.yunke.helper.autoTask.AutoTaskQueueService);
            v13_6.startService(v0_10);
            this.c.finish();
            com.yunke.util.j.c("AutoTaskQueueService", "----主动中断");
            return kotlin.Unit.INSTANCE;
        }
    }
}
