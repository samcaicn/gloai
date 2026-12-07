package com.yunke.helper.script;
final class CoroutineScriptExecutor$t extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic Boolean e;
    final synthetic kotlin.jvm.functions.Function2 f;
    final synthetic kotlin.jvm.functions.Function1 g;

    CoroutineScriptExecutor$t(String p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function1 p3, Boolean p4, kotlin.jvm.functions.Function2 p5, kotlin.jvm.functions.Function1 p6, kotlin.coroutines.Continuation p7)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        this.g = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p9, kotlin.coroutines.Continuation p10)
    {
        return new com.yunke.helper.script.CoroutineScriptExecutor$t(this.b, this.c, this.d, this.e, this.f, this.g, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.CoroutineScriptExecutor$t) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p18)
    {
        Throwable v12_4;
        java.util.concurrent.ExecutorService v0_0;
        kotlin.jvm.functions.Function1 v2_12 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.concurrent.ExecutorService v0_11 = this.a;
        try {
            if (v0_11 == null) {
                kotlin.ResultKt.throwOnFailure(p18);
                com.yunke.helper.task.TaskId.autoChangeNumber = 0;
                com.yunke.helper.script.CoroutineScriptExecutor$t$b v11_0 = com.yunke.helper.script.Script.a;
                v11_0.S(this.b);
                v11_0.u().set(0);
                com.yunke.helper.task.TaskId.get().mCurrentId = 0;
                java.util.concurrent.ExecutorService v0_10 = v11_0.n();
                com.yunke.helper.script.CoroutineScriptExecutor$t$b v11_1 = v11_0.n();
                Throwable v12_3 = this.b;
                String v13_1 = new StringBuilder();
                v13_1.append("CoroutineScriptExecutor 开始执行 scriptTag=");
                v13_1.append(v11_1);
                v13_1.append(" tag=");
                v13_1.append(v12_3);
                com.yunke.util.j.a(v0_10, v13_1.toString());
                java.util.concurrent.ExecutorService v0_12 = this.c;
                this.a = 1;
                java.util.concurrent.ExecutorService v0_13 = v0_12.invoke(this);
                if (v0_13 != v2_12) {
                    v12_4 = v0_13;
                    java.util.concurrent.ExecutorService v0_14 = kotlinx.coroutines.Dispatchers.getMain();
                    com.yunke.helper.script.CoroutineScriptExecutor$t$b v11_5 = new com.yunke.helper.script.CoroutineScriptExecutor$t$a(v12_4, this.b, this.e, this.f, 0);
                    this.a = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v0_14, v11_5, this) != v2_12) {
                        java.util.concurrent.ExecutorService v0_1 = com.yunke.helper.script.Script.a;
                        kotlin.jvm.functions.Function1 v2_0 = v0_1.h();
                        kotlin.jvm.functions.Function1 v3_1 = new StringBuilder();
                        v3_1.append("任务完成，正在清理资源，中断状态：");
                        v3_1.append(v2_0);
                        com.yunke.util.j.a("AutoTaskQueueService", v3_1.toString());
                        if (v0_1.h()) {
                            this.d.invoke("主动中断");
                            com.yunke.util.j.a(v0_1.n(), "任务被中断，执行取消处理");
                        }
                        com.yunke.helper.script.CoroutineScriptExecutor.b(0);
                        v0_0 = com.yunke.helper.script.CoroutineScriptExecutor.a();
                        if (v0_0 != null) {
                            v0_0.shutdown();
                        }
                    } else {
                        return v2_12;
                    }
                } else {
                    return v2_12;
                }
            } else {
                if (v0_11 == 1) {
                    kotlin.ResultKt.throwOnFailure(p18);
                    v12_4 = p18;
                } else {
                    if (v0_11 == 2) {
                        kotlin.ResultKt.throwOnFailure(p18);
                    } else {
                        if (v0_11 != 3) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(p18);
                            java.util.concurrent.ExecutorService v0_7 = com.yunke.helper.script.Script.a;
                            kotlin.jvm.functions.Function1 v2_8 = v0_7.h();
                            kotlin.jvm.functions.Function1 v3_7 = new StringBuilder();
                            v3_7.append("任务完成，正在清理资源，中断状态：");
                            v3_7.append(v2_8);
                            com.yunke.util.j.a("AutoTaskQueueService", v3_7.toString());
                            if (v0_7.h()) {
                                this.d.invoke("主动中断");
                                com.yunke.util.j.a(v0_7.n(), "任务被中断，执行取消处理");
                            }
                            com.yunke.helper.script.CoroutineScriptExecutor.b(0);
                            v0_0 = com.yunke.helper.script.CoroutineScriptExecutor.a();
                            if (v0_0 != null) {
                            }
                        }
                    }
                }
            }
        } catch (java.util.concurrent.ExecutorService v0_5) {
            kotlin.jvm.functions.Function1 v2_5 = com.yunke.helper.script.Script.a;
            kotlin.jvm.functions.Function1 v3_2 = v2_5.h();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("任务完成，正在清理资源，中断状态：");
            v4_1.append(v3_2);
            com.yunke.util.j.a("AutoTaskQueueService", v4_1.toString());
            if (v2_5.h()) {
                this.d.invoke("主动中断");
                com.yunke.util.j.a(v2_5.n(), "任务被中断，执行取消处理");
            }
            com.yunke.helper.script.CoroutineScriptExecutor.b(0);
            kotlin.jvm.functions.Function1 v2_7 = com.yunke.helper.script.CoroutineScriptExecutor.a();
            if (v2_7 != null) {
                v2_7.shutdown();
            }
            throw v0_5;
        }
        return kotlin.Unit.INSTANCE;
    }
}
