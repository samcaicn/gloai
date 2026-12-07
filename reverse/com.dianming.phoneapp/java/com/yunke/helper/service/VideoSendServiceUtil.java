package com.yunke.helper.service;
public final class VideoSendServiceUtil {
    public static final com.yunke.helper.service.VideoSendServiceUtil a;
    public static final int b;

    static VideoSendServiceUtil()
    {
        com.yunke.helper.service.VideoSendServiceUtil.a = new com.yunke.helper.service.VideoSendServiceUtil();
        return;
    }

    private VideoSendServiceUtil()
    {
        return;
    }

    public static synthetic void b(com.yunke.helper.service.VideoSendServiceUtil p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.a(p1);
        return;
    }

    public final void a(boolean p11)
    {
        try {
            if (com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.e(0) <= 0) {
                if (!com.yunke.helper.script.Script.a.o()) {
                    if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
                        if (!p11) {
                            String v4_0;
                            String v2_0 = com.yunke.util.TaskGlobalTimesManager.a;
                            if (!p11) {
                                v4_0 = 10;
                            } else {
                                v4_0 = 0;
                            }
                            if (!com.yunke.util.TaskGlobalTimesManager.p(v2_0, "key_video_send_service", v4_0, 0, 4, 0)) {
                                String v2_2 = v2_0.f("key_video_send_service");
                                StringBuilder v0_11 = new StringBuilder();
                                v0_11.append("----15秒内禁止再次进入，已过去");
                                v0_11.append(v2_2);
                                v0_11.append("秒---");
                                v0_11.append(p11);
                                com.yunke.util.j.c("VideoSendServiceUtil", v0_11.toString());
                                return;
                            }
                        }
                        StringBuilder v0_5 = new StringBuilder();
                        v0_5.append("----检查通过，开始检查内容---");
                        v0_5.append(p11);
                        com.yunke.util.j.c("VideoSendServiceUtil", v0_5.toString());
                        if (p11) {
                            this.c();
                            return;
                        } else {
                            boolean v11_1 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                            if ((!v11_1.s0(1)) && ((!v11_1.q0(1)) && (!v11_1.u0(1)))) {
                            } else {
                                this.c();
                                return;
                            }
                        }
                    } else {
                    }
                }
                com.yunke.util.j.c("VideoSendServiceUtil", "当前有脚本在执行，跳过本次执行---");
            } else {
                com.yunke.util.j.c("VideoSendServiceUtil", "当前在时间范围，不去执行本地发送服务---1");
                return;
            }
        } catch (Exception) {
        }
        return;
    }

    public final void c()
    {
        if (com.yunke.helper.UiApp.mContext != null) {
            com.yunke.util.j.c("VideoSendServiceUtil", "----启动服务开始发送---");
            android.content.Intent v1_2 = new android.content.Intent();
            v1_2.putExtra("type", "startTask");
            v1_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.VideoSendLocalityTaskQueueService);
            com.yunke.helper.UiApp.mContext.startService(v1_2);
            return;
        } else {
            return;
        }
    }
}
