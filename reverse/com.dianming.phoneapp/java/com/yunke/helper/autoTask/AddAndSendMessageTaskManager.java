package com.yunke.helper.autoTask;
public final class AddAndSendMessageTaskManager {
    public static final int b = 8;
    private final android.content.Context a;

    static AddAndSendMessageTaskManager()
    {
        return;
    }

    public AddAndSendMessageTaskManager(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        return;
    }

    public final void a(String p15, kotlin.jvm.functions.Function2 p16, kotlin.jvm.functions.Function1 p17, kotlin.jvm.functions.Function0 p18, kotlin.jvm.functions.Function2 p19)
    {
        Object v1_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "onStartAddToSendMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "onStartWechatVideoCommentBase");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "onStartAutomaticFriendVerification");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "onScheduleAutoStartActivity");
        com.yunke.helper.autoTask.NotifyFriendRequestSession v11 = com.yunke.helper.autoTask.NotifyFriendRequestSession.a;
        if (!v11.h()) {
            v1_4 = com.yunke.helper.autoTask.AiAutoDBUtil.a.n();
        } else {
            com.yunke.util.j.c("AutoTaskQueueService", "通知启动轮：跳过主动打招呼分支，直接走被动好友验证");
            v1_4 = 0;
        }
        if (v1_4 == null) {
            if (com.yunke.helper.autoTask.AiAutoDBUtil.a.F(0)) {
                com.yunke.util.j.c("AutoTaskQueueService", "--执行打招呼---");
                com.yunke.util.TaskAutoManager.a.u(1);
                String v0_5 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                Object v1_9 = com.yunke.helper.autoTask.AiTaskAutoUtil.o(v0_5, this.a, p15, 0, "auto_add_send_message", 0, 16, 0);
                int v3_3 = ((Number) v1_9.getFirst()).intValue();
                if (v3_3 == 0) {
                    com.yunke.util.j.c("AutoTaskQueueService", "--当前没有设置多开，直接启动---");
                    if (v0_5.i1(p15, this.a, "auto_add_send_message") == null) {
                        v11.o();
                        p17.invoke(p15);
                        return;
                    } else {
                        v0_5.p();
                        p18.invoke();
                        return;
                    }
                } else {
                    if (v3_3 == 1) {
                        com.yunke.util.j.c("AutoTaskQueueService", "--去执行微信任务吧---");
                        v11.o();
                        p17.invoke(p15);
                        return;
                    } else {
                        if (v3_3 == 2) {
                            com.yunke.util.j.c("AutoTaskQueueService", "--当前多开还没执行完---");
                            v0_5.p();
                            String v0_7 = com.yunke.util.GsonUtils.a;
                            p19.invoke(v0_7.d(v1_9.getSecond()), v0_7.d(v1_9.getThird()));
                            return;
                        } else {
                            return;
                        }
                    }
                }
            } else {
                com.yunke.util.j.c("AutoTaskQueueService", "--没开客户主动添加员工---");
                p17.invoke(p15);
                return;
            }
        } else {
            p16.invoke(p15, v1_4);
            return;
        }
    }
}
