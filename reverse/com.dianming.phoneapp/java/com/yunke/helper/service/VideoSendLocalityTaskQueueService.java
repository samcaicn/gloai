package com.yunke.helper.service;
public final class VideoSendLocalityTaskQueueService extends android.app.IntentService {
    public static final int a;

    static VideoSendLocalityTaskQueueService()
    {
        return;
    }

    public VideoSendLocalityTaskQueueService()
    {
        super(com.yunke.helper.service.VideoSendLocalityTaskQueueService.getName());
        return;
    }

    public static final synthetic void a(com.yunke.helper.service.VideoSendLocalityTaskQueueService p0)
    {
        p0.d();
        return;
    }

    private final boolean b()
    {
        android.content.Intent v0_1;
        com.yunke.util.j.c("VideoSendLocalityTaskQueueService", "---启动VideoSendLocalityTaskQueueService--");
        if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("---TaskId:");
        v4_1.append(v0_1);
        com.yunke.util.j.c("VideoSendLocalityTaskQueueService", v4_1.toString());
        com.yunke.helper.script.Script.a.Q();
        StringBuilder v4_3 = new StringBuilder();
        v4_3.append("--Script.setCancel()");
        v4_3.append(kotlin.Unit.INSTANCE);
        com.yunke.util.j.c("VideoSendLocalityTaskQueueService", v4_3.toString());
        if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            if (com.yunke.helper.UiApp.mContext != null) {
                return 1;
            } else {
                com.yunke.util.j.c("VideoSendLocalityTaskQueueService", "UiApp.mContext == null");
                this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.newMain.NewMainActivity));
                return 0;
            }
        } else {
            com.yunke.util.j.c("VideoSendLocalityTaskQueueService", "权限异常，直接提醒");
            com.yunke.common.utils.x.c(this, "【自动托管失败】无障碍权限缺失。");
            return 0;
        }
    }

    private final void c(String p8, android.content.Intent p9)
    {
        int v9_1 = new StringBuilder();
        v9_1.append("handleTaskType，");
        v9_1.append(p8);
        com.yunke.util.j.c("VideoSendLocalityTaskQueueService", v9_1.toString());
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getMain(), 0, new com.yunke.helper.service.VideoSendLocalityTaskQueueService$a(p8, this, 0), 2, 0);
        return;
    }

    private final void d()
    {
        if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
            com.yunke.helper.autoTask.AiTaskAutoUtil v0_5 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            v0_5.p();
            if (!v0_5.s0(1)) {
                if (!v0_5.q0(1)) {
                    if (v0_5.u0(1)) {
                        v0_5.f2(this, 0);
                    }
                    return;
                } else {
                    v0_5.a2(this, 0);
                    return;
                }
            } else {
                v0_5.d2(this, 0);
                return;
            }
        } else {
            com.yunke.util.j.c("VideoSendLocalityTaskQueueService", "当前有脚本在执行，跳过本次执行1---");
            return;
        }
    }

    protected void onHandleIntent(android.content.Intent p9)
    {
        String v0_0 = com.yunke.util.TaskGlobalTimesManager.a;
        if (com.yunke.util.TaskGlobalTimesManager.p(v0_0, "key_video_send_start_time", 20, 0, 4, 0)) {
            if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                String v2_0 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
                com.yunke.helper.autoTask.AiOpenUtil.a.b(v2_0);
                if (com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.e(1) <= 0) {
                    if (!com.yunke.helper.task.TaskId.get().isDBTLive) {
                        String v0_12;
                        if (!com.hjq.permissions.g0.j(this, new String[] {"android.permission.READ_PHONE_STATE"}))) {
                            v0_12 = 0;
                            if (this.b()) {
                                if (v0_12 == null) {
                                    if (p9 != null) {
                                        String v0_16 = p9.getStringExtra("type");
                                        if (v0_16 != null) {
                                            com.yunke.util.j.c("VideoSendLocalityTaskQueueService", "isFromMqtt---");
                                            this.c(v0_16, p9);
                                            return;
                                        }
                                    }
                                } else {
                                    com.yunke.util.j.a("VideoSendLocalityTaskQueueService", "电话进行中，忽略");
                                    return;
                                }
                            } else {
                            }
                        } else {
                            com.yunke.util.j.a("VideoSendLocalityTaskQueueService", "电话状态--有权限");
                            v0_12 = com.yunke.common.utils.y.f().t();
                        }
                        return;
                    } else {
                        com.yunke.util.j.c("VideoSendLocalityTaskQueueService", "导播台在执行任务");
                        return;
                    }
                } else {
                    com.yunke.util.j.c("AutoTaskQueueService", "当前在时间范围，不去执行本地发送服务---");
                    return;
                }
            } else {
                com.yunke.util.j.c("VideoSendLocalityTaskQueueService", "当前有脚本在执行，跳过本次执行---");
                return;
            }
        } else {
            String v0_20 = v0_0.f("key_video_send_start_time");
            String v9_10 = new StringBuilder();
            v9_10.append("----20秒内禁止再次进入，已过去");
            v9_10.append(v0_20);
            v9_10.append("秒---");
            com.yunke.util.j.c("VideoSendServiceUtil", v9_10.toString());
            return;
        }
    }
}
