package com.yunke.helper.service;
public final class PrivateSendMessageTaskQueueService extends android.app.IntentService {
    public static final int b = 8;
    private boolean a;

    static PrivateSendMessageTaskQueueService()
    {
        return;
    }

    public PrivateSendMessageTaskQueueService()
    {
        super(com.yunke.helper.service.PrivateSendMessageTaskQueueService.getName());
        return;
    }

    public static final synthetic void a(com.yunke.helper.service.PrivateSendMessageTaskQueueService p0)
    {
        p0.h();
        return;
    }

    public static final synthetic void b(com.yunke.helper.service.PrivateSendMessageTaskQueueService p0)
    {
        p0.i();
        return;
    }

    public static final synthetic Object c(com.yunke.helper.service.PrivateSendMessageTaskQueueService p0, android.content.Context p1, kotlin.coroutines.Continuation p2)
    {
        return p0.l(p1, p2);
    }

    public static final synthetic void d(com.yunke.helper.service.PrivateSendMessageTaskQueueService p0, com.yunke.repository.db.table.AggregateChatModel p1)
    {
        p0.m(p1);
        return;
    }

    public static final synthetic void e(com.yunke.helper.service.PrivateSendMessageTaskQueueService p0, String p1)
    {
        p0.n(p1);
        return;
    }

    private final boolean f()
    {
        android.content.Intent v0_1;
        com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "---启动PrivateSendMessageTaskQueueService--");
        if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("---TaskId:");
        v4_1.append(v0_1);
        com.yunke.util.j.c("PrivateSendMessageTaskQueueService", v4_1.toString());
        com.yunke.helper.script.Script.a.Q();
        StringBuilder v4_3 = new StringBuilder();
        v4_3.append("--Script.setCancel()");
        v4_3.append(kotlin.Unit.INSTANCE);
        com.yunke.util.j.c("PrivateSendMessageTaskQueueService", v4_3.toString());
        if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            if (com.yunke.helper.UiApp.mContext != null) {
                return 1;
            } else {
                com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "UiApp.mContext == null");
                this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.newMain.NewMainActivity));
                this.i();
                return 0;
            }
        } else {
            com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "权限异常，直接提醒");
            com.yunke.common.utils.x.c(this, "【自动托管失败】无障碍权限缺失。");
            return 0;
        }
    }

    private final void g(com.yunke.repository.db.table.AggregateChatModel p6)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("----downloadStartTask--");
        v0_1.append(p6);
        com.yunke.util.j.c("PrivateSendMessageTaskQueueService", v0_1.toString());
        String v0_2 = com.yunke.helper.service.PrivateSendMessageUtil.a.e(p6);
        if ((v0_2 == null) || ((v0_2.isEmpty()) || (v0_2.size() <= 0))) {
            com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "----不需要下载---");
            this.m(p6);
            return;
        } else {
            android.app.Application v2_2 = com.blankj.utilcode.util.k0.v(v0_2);
            com.yunke.helper.service.PrivateSendMessageTaskQueueService$downloadStartTask$1 v3_1 = new StringBuilder();
            v3_1.append("----任务执行素材下载 ");
            v3_1.append(v2_2);
            com.yunke.util.j.c("PrivateSendMessageTaskQueueService", v3_1.toString());
            android.app.Application v2_4 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "mContext");
            com.yunke.service.DownloadResourcesService.e.e(v2_4, v0_2, new com.yunke.helper.service.PrivateSendMessageTaskQueueService$downloadStartTask$1(this, p6));
            return;
        }
    }

    private final void h()
    {
        this.a = 1;
        com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "---任务执行完毕----任务手动中断，暂时不接着执行了-");
        this.i();
        return;
    }

    private final void i()
    {
        com.yunke.helper.autoTask.AiTaskAutoUtil v0_3 = com.yunke.login.l0.C().userId;
        if (v0_3 == null) {
            v0_3 = "";
        }
        if (com.yunke.helper.service.PrivateSendMessageUtil.a.g(this, v0_3) == null) {
            com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "---没有任务，关闭-");
            com.yunke.helper.autoTask.AiTaskAutoUtil.a.p();
            this.k();
            return;
        } else {
            com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "---还有任务，继续执行-");
            this.n(v0_3);
            return;
        }
    }

    private final void j(String p8, android.content.Intent p9)
    {
        int v0_1 = new StringBuilder();
        v0_1.append("handleTaskType，");
        v0_1.append(p8);
        com.yunke.util.j.c("PrivateSendMessageTaskQueueService", v0_1.toString());
        this.a = 0;
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getMain(), 0, new com.yunke.helper.service.PrivateSendMessageTaskQueueService$a(p8, this, p9, 0), 2, 0);
        return;
    }

    private final boolean k()
    {
        if (!com.yunke.helper.script.Script.a.o()) {
            int v0_10 = com.yunke.common.utils.b0.h("key_custody_time", "");
            if (!android.text.TextUtils.isEmpty(v0_10)) {
                int v0_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_10, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
                if ((v0_2 != 0) && ((v0_2.g() != null) && (com.yunke.helper.UiApp.mContext != null))) {
                    int v0_4 = v0_2.g();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
                    if (v0_4.booleanValue()) {
                        com.yunke.util.j.a("MqttHelper", "启动托管");
                        android.content.Intent v2_6 = new android.content.Intent();
                        v2_6.putExtra("type", "startTask");
                        v2_6.putExtra("isFromMqtt", 0);
                        v2_6.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.autoTask.AutoTaskQueueService);
                        com.yunke.helper.UiApp.mContext.startService(v2_6);
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object l(android.content.Context p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.service.PrivateSendMessageTaskQueueService$b v3_1;
        if (!(p14 instanceof com.yunke.helper.service.PrivateSendMessageTaskQueueService$b)) {
            v3_1 = new com.yunke.helper.service.PrivateSendMessageTaskQueueService$b(this, p14);
        } else {
            v3_1 = ((com.yunke.helper.service.PrivateSendMessageTaskQueueService$b) p14);
            Object v4_2 = ((com.yunke.helper.service.PrivateSendMessageTaskQueueService$b) p14).d;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.service.PrivateSendMessageTaskQueueService$b) p14).d = (v4_2 - -2147483648);
            }
        }
        kotlin.Unit v13_8;
        String v14_4 = v3_1.b;
        Object v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_0 = v3_1.d;
        try {
            if (v5_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v14_4);
                com.yunke.util.j.d("---ssssssssss---scrollUnlockDevice");
                String v14_7 = new com.yunke.rpa.api.Device(p13);
                com.yunke.util.LogUtils.a.c("---ssssssssss111111");
                v3_1.a = v14_7;
                v3_1.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                    v13_8 = v14_7;
                    v13_8.l();
                    v3_1.a = 0;
                    v3_1.d = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v3_1) != v4_1) {
                        kotlin.Unit v13_14 = (com.blankj.utilcode.util.g1.g() / 10);
                        String v14_9 = (com.blankj.utilcode.util.g1.i() / 2);
                        int v5_2 = (v13_14 * 7);
                        kotlin.Unit v13_15 = (v13_14 * 3);
                        com.yunke.util.LogUtils v7_2 = new StringBuilder();
                        v7_2.append("x: ");
                        v7_2.append(v14_9);
                        v7_2.append("--y: ");
                        v7_2.append(v5_2);
                        v7_2.append("---y1: ");
                        v7_2.append(v13_15);
                        com.yunke.util.j.d(v7_2.toString());
                        StringBuilder v11_2 = new StringBuilder();
                        v11_2.append("x: ");
                        v11_2.append(v14_9);
                        v11_2.append("--y: ");
                        v11_2.append(v5_2);
                        v11_2.append("---y1: ");
                        v11_2.append(v13_15);
                        com.yunke.util.LogUtils.a.c(v11_2.toString());
                        com.yunke.helper.accessibility.n.j1(v14_9, v5_2, v13_15, 400);
                        v3_1.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                            com.yunke.helper.accessibility.n.L0();
                            v3_1.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                com.yunke.helper.accessibility.n.L0();
                            } else {
                                return v4_1;
                            }
                        } else {
                            return v4_1;
                        }
                    } else {
                        return v4_1;
                    }
                } else {
                    return v4_1;
                }
            } else {
                if (v5_0 == 1) {
                    v13_8 = ((com.yunke.rpa.api.Device) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v14_4);
                } else {
                    if (v5_0 == 2) {
                        kotlin.ResultKt.throwOnFailure(v14_4);
                    } else {
                        if (v5_0 == 3) {
                            kotlin.ResultKt.throwOnFailure(v14_4);
                        } else {
                            if (v5_0 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v14_4);
                            }
                        }
                    }
                }
            }
        } catch (kotlin.Unit v13_2) {
            kotlin.Unit v13_3 = v13_2.getMessage();
            String v14_3 = new StringBuilder();
            v14_3.append("---解锁异常--");
            v14_3.append(v13_3);
            com.yunke.util.j.d(v14_3.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void m(com.yunke.repository.db.table.AggregateChatModel p5)
    {
        com.yunke.helper.script.Script v0_0 = com.yunke.helper.task.TaskId.get();
        com.yunke.helper.service.PrivateSendMessageTaskQueueService$c v1_6 = p5.getId();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("private_send_msg:");
        v2_1.append(v1_6);
        v0_0.mTaskKey = v2_1.toString();
        com.yunke.helper.script.Script v0_2 = new StringBuilder();
        v0_2.append("----再次启动");
        v0_2.append(p5);
        v0_2.append("---");
        com.yunke.util.j.c("PrivateSendMessageTaskQueueService", v0_2.toString());
        com.yunke.helper.script.Script.a.D(new com.yunke.helper.service.PrivateSendMessageTaskQueueService$c(p5), "抖音发私信");
        return;
    }

    private final void n(String p3)
    {
        int v3_1;
        int v3_2 = com.yunke.helper.service.PrivateSendMessageUtil.a.f(this, p3, kotlin.collections.CollectionsKt.mutableListOf(new String[] {"message_reply_tiktok"})));
        if (v3_2 == 0) {
            v3_1 = 0;
        } else {
            this.g(v3_2);
            v3_1 = kotlin.Unit.INSTANCE;
        }
        if (v3_1 == 0) {
            this.i();
        }
        return;
    }

    protected void onHandleIntent(android.content.Intent p2)
    {
        com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "11");
        if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
            return;
        } else {
            com.yunke.util.j.c("PrivateSendMessageTaskQueueService", "当前有脚本在执行，跳过本次执行---");
            return;
        }
    }
}
