package com.yunke.helper.receiver;
public final class LiveStateReceiver extends android.content.BroadcastReceiver {
    public static final int a;

    static LiveStateReceiver()
    {
        return;
    }

    public LiveStateReceiver()
    {
        return;
    }

    public static final synthetic void a(com.yunke.helper.receiver.LiveStateReceiver p0)
    {
        p0.c();
        return;
    }

    public static final synthetic Object b(com.yunke.helper.receiver.LiveStateReceiver p0, boolean p1, android.content.Context p2, kotlin.coroutines.Continuation p3)
    {
        return p0.d(p1, p2, p3);
    }

    private final void c()
    {
        try {
            com.yunke.helper.autoTask.AiTaskAutoUtil.a.p();
            com.hjq.window.n.m("task_execute_log");
            com.hjq.window.n.J("task_execute_log");
            com.hjq.window.n.m("task_execute_suspend");
            com.hjq.window.n.J("task_execute_suspend");
            com.hjq.window.n.m("script_task_cancel");
            com.hjq.window.n.J("script_task_cancel");
            com.hjq.window.n.m("msg_deposit_ai");
            com.hjq.window.n.J("msg_deposit_ai");
            com.yunke.helper.script.Script.a.y(0);
        } catch (Exception) {
        }
        return;
    }

    private final Object d(boolean p7, android.content.Context p8, kotlin.coroutines.Continuation p9)
    {
        kotlinx.coroutines.CoroutineScope v0_2;
        if (!(p9 instanceof com.yunke.helper.receiver.LiveStateReceiver$a)) {
            v0_2 = new com.yunke.helper.receiver.LiveStateReceiver$a(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.receiver.LiveStateReceiver$a) p9);
            int v1_2 = ((com.yunke.helper.receiver.LiveStateReceiver$a) p9).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.receiver.LiveStateReceiver$a) p9).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.task.TaskId v7_3;
        Object v9_1 = v0_2.b;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.d;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            if (p7 == null) {
                com.yunke.helper.task.TaskId.get().isDBTLive = 0;
            } else {
                v0_2.a = this;
                v0_2.d = 1;
                v9_1 = com.yunke.helper.autoTask.AiOpenUtil.a.e(p8, v0_2);
                if (v9_1 != v1_1) {
                    v7_3 = this;
                    if (((Boolean) v9_1).booleanValue()) {
                        v0_2.a = v7_3;
                        v0_2.d = 2;
                        v9_1 = com.yunke.helper.autoTask.AiOpenUtil.a.g(v0_2);
                        if (v9_1 != v1_1) {
                            if (!((Boolean) v9_1).booleanValue()) {
                                com.yunke.helper.task.TaskId.get().isDBTLive = 0;
                            } else {
                                kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.receiver.LiveStateReceiver$b(v7_3, 0), 3, 0);
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        com.yunke.helper.task.TaskId.get().isDBTLive = 0;
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v7_3 = ((com.yunke.helper.receiver.LiveStateReceiver) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v7_3 = ((com.yunke.helper.receiver.LiveStateReceiver) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public void onReceive(android.content.Context p8, android.content.Intent p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "intent");
        boolean v9_1 = p9.getBooleanExtra("liveState", 0);
        int v0_7 = new StringBuilder();
        v0_7.append("liveState===");
        v0_7.append(v9_1);
        com.yunke.util.j.a("RPA状态变化", v0_7.toString());
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.receiver.LiveStateReceiver$c(this, v9_1, p8, 0), 3, 0);
        return;
    }
}
