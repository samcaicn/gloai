package com.yunke.helper.autoTask;
final class AutoTaskQueueService$m0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    Object b;
    Object c;
    int d;
    final synthetic String e;
    final synthetic com.yunke.helper.autoTask.AutoTaskQueueService f;
    final synthetic android.content.Intent g;
    final synthetic boolean h;

    AutoTaskQueueService$m0(String p1, com.yunke.helper.autoTask.AutoTaskQueueService p2, android.content.Intent p3, boolean p4, kotlin.coroutines.Continuation p5)
    {
        this.e = p1;
        this.f = p2;
        this.g = p3;
        this.h = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.autoTask.AutoTaskQueueService$m0(this.e, this.f, this.g, this.h, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AutoTaskQueueService$m0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p17)
    {
        boolean v3_9;
        kotlin.Unit v1_34;
        boolean v2_11;
        kotlin.Unit v1_30 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_18 = this.d;
        java.util.List v7_0 = 1;
        if (!v2_18) {
            kotlin.ResultKt.throwOnFailure(p17);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.e, "startTask")) {
                com.yunke.helper.autoTask.AutoTaskQueueService v11;
                com.yunke.util.TaskAutoManager v8_1 = com.yunke.util.TaskAutoManager.a;
                v8_1.v(0);
                String v5_10 = this.g.getStringExtra("taskKey");
                if (v5_10 != null) {
                    v11 = v5_10;
                } else {
                    v11 = "";
                }
                String v10_1;
                String v5_12 = com.yunke.login.l0.C().userId;
                if (v5_12 != null) {
                    v10_1 = v5_12;
                } else {
                    v10_1 = "";
                }
                String v5_13 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                v5_13.C1(0);
                if ((v5_13.U0()) || (!v5_13.N0(v5_13.L0()))) {
                    java.util.List v6_9 = v5_13.p0();
                    com.yunke.helper.autoTask.AutoTaskQueueService v9_3 = v5_13.o0(v10_1, v6_9, this.f);
                    String v12_4 = new StringBuilder();
                    v12_4.append(v9_3);
                    v12_4.append("---");
                    v12_4.append(v6_9);
                    com.yunke.util.j.a("AutoTaskQueueService--", v12_4.toString());
                    if (!v5_13.J0()) {
                        String v5_1 = this.e;
                        switch (v5_1.hashCode()) {
                            case -2129302265:
                                boolean v2_9 = v9_3;
                                if (v5_1.equals("startTask")) {
                                    java.util.List v7_2 = com.yunke.common.utils.b0.f("key_auto_task_queue_hours", 0);
                                    boolean v3_5 = this.h;
                                    String v5_3 = new StringBuilder();
                                    v5_3.append(v7_2);
                                    v5_3.append("-------");
                                    v5_3.append(v3_5);
                                    com.yunke.util.j.a("AutoTaskQueueService-------time", v5_3.toString());
                                    this.a = v10_1;
                                    this.b = v6_9;
                                    this.c = v2_9;
                                    this.d = 4;
                                    if (com.yunke.helper.autoTask.AiAutoDBUtil.a.k(this) != v1_30) {
                                        v1_34 = v2_9;
                                        v2_11 = v6_9;
                                        v3_9 = v10_1;
                                        boolean v4_0 = com.yunke.helper.autoTask.AiAutoDBUtil.a;
                                        v4_0.u();
                                        v4_0.t();
                                        v4_0.v();
                                        if (v1_34 == null) {
                                            if ((v2_11) && (!v2_11.isEmpty())) {
                                                com.yunke.helper.autoTask.AutoTaskQueueService.w(this.f, v2_11, v3_9, this.h);
                                                return kotlin.Unit.INSTANCE;
                                            } else {
                                                com.yunke.helper.autoTask.AutoTaskQueueService.o(this.f, v3_9, this.h);
                                            }
                                        } else {
                                            com.yunke.helper.autoTask.AutoTaskQueueService.x(this.f, v1_34, v3_9, this.h);
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    } else {
                                        return v1_30;
                                    }
                                }
                            case -1367724422:
                                if (v5_1.equals("cancel")) {
                                    com.yunke.common.utils.b0.r("key_play_last_time", System.currentTimeMillis());
                                    com.yunke.helper.autoTask.AiTaskStartActivity.d.a();
                                    com.yunke.helper.autoTask.AutoTaskQueueService.B(this.f, 1);
                                    com.yunke.helper.autoTask.AutoTaskQueueService.p(this.f);
                                }
                                break;
                            case -1335458389:
                                if (v5_1.equals("delete")) {
                                    boolean v2_6 = v9_3;
                                    com.yunke.util.TaskAutoManager.d(v8_1, this.f, v10_1, v11, "SERVICE_DELETE", 0, 16, 0);
                                    if (!v2_6) {
                                        if ((v6_9 != null) && (!v6_9.isEmpty())) {
                                            com.yunke.helper.autoTask.AutoTaskQueueService.w(this.f, v6_9, v10_1, this.h);
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    } else {
                                        com.yunke.helper.autoTask.AutoTaskQueueService.x(this.f, v2_6, v10_1, this.h);
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                            case -934610812:
                                if (v5_1.equals("remove")) {
                                    com.yunke.helper.autoTask.AiNetUtil.a.c(v11);
                                    com.yunke.helper.autoTask.AiTaskStartActivity.d.a();
                                    if ((v9_3 != null) || ((v6_9 != null) && (!v6_9.isEmpty()))) {
                                        v7_0 = 0;
                                    }
                                    com.yunke.helper.autoTask.AutoTaskQueueService.d(this.f, v11, v10_1, v7_0);
                                    if (v9_3 == null) {
                                        if ((v6_9 != null) && (!v6_9.isEmpty())) {
                                            com.yunke.helper.autoTask.AutoTaskQueueService.w(this.f, v6_9, v10_1, this.h);
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    } else {
                                        com.yunke.helper.autoTask.AutoTaskQueueService.x(this.f, v9_3, v10_1, this.h);
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                            case 96784904:
                                if (v5_1.equals("error")) {
                                    com.yunke.helper.autoTask.AiTaskStartActivity.d.a();
                                    if ((v9_3 != null) || ((v6_9 != null) && (!v6_9.isEmpty()))) {
                                        v7_0 = 0;
                                    }
                                    com.yunke.helper.autoTask.AutoTaskQueueService.e(this.f, v10_1, v11, v7_0);
                                    if (v9_3 == null) {
                                        if ((v6_9 != null) && (!v6_9.isEmpty())) {
                                            com.yunke.helper.autoTask.AutoTaskQueueService.w(this.f, v6_9, v10_1, this.h);
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    } else {
                                        com.yunke.helper.autoTask.AutoTaskQueueService.x(this.f, v9_3, v10_1, this.h);
                                        return kotlin.Unit.INSTANCE;
                                    }
                                }
                            default:
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    v5_13.J1(this.f);
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (!com.yunke.util.TaskGlobalTimesManager.p(com.yunke.util.TaskGlobalTimesManager.a, "key_wakeup_time", 25, 0, 4, 0)) {
                    com.yunke.util.j.c("AutoTaskQueueService", "解锁时间过近----");
                    java.util.List v6_1 = this.f;
                    this.d = 3;
                    if (com.yunke.helper.autoTask.AiOpenUtil.a.h(v6_1, 1, this) != v1_30) {
                    }
                } else {
                    com.yunke.helper.autoTask.AiTaskAutoUtil.a.r();
                    com.yunke.helper.ui.automaticHosting.AutomaticHostingHelper.a.k(this.f);
                    String v5_6 = this.f;
                    this.d = 1;
                    if (com.yunke.helper.autoTask.AiOpenUtil.a.l(v5_6, this) != v1_30) {
                        this.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, this) != v1_30) {
                            com.yunke.helper.autoTask.AiTaskAutoUtil.a.p();
                        }
                    }
                }
            }
        } else {
            if (v2_18 == 1) {
                kotlin.ResultKt.throwOnFailure(p17);
            } else {
                if (v2_18 == 2) {
                    kotlin.ResultKt.throwOnFailure(p17);
                } else {
                    if (v2_18 == 3) {
                        kotlin.ResultKt.throwOnFailure(p17);
                    } else {
                        if (v2_18 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v1_34 = ((com.yunke.repository.db.table.AggregateChatModel) this.c);
                            v2_11 = ((java.util.List) this.b);
                            v3_9 = ((String) this.a);
                            kotlin.ResultKt.throwOnFailure(p17);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
