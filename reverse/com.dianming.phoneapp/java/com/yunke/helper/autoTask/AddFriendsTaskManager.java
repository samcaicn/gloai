package com.yunke.helper.autoTask;
public final class AddFriendsTaskManager {
    public static final int b = 8;
    private final android.content.Context a;

    static AddFriendsTaskManager()
    {
        return;
    }

    public AddFriendsTaskManager(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        return;
    }

    public static synthetic boolean b(com.yunke.helper.autoTask.AddFriendsTaskManager p9, String p10, com.yunke.common.net.entity.TaskEntity p11, com.yunke.repository.db.table.AppInstanceModel p12, kotlin.jvm.functions.Function2 p13, kotlin.jvm.functions.Function4 p14, kotlin.jvm.functions.Function1 p15, kotlin.jvm.functions.Function2 p16, kotlin.jvm.functions.Function3 p17, int p18, Object p19)
    {
        if ((p18 & 4) != 0) {
            p12 = 0;
        }
        return p9.a(p10, p11, p12, p13, p14, p15, p16, p17);
    }

    public final boolean a(String p19, com.yunke.common.net.entity.TaskEntity p20, com.yunke.repository.db.table.AppInstanceModel p21, kotlin.jvm.functions.Function2 p22, kotlin.jvm.functions.Function4 p23, kotlin.jvm.functions.Function1 p24, kotlin.jvm.functions.Function2 p25, kotlin.jvm.functions.Function3 p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "taskEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "onStartWeChatTasks");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "onStartWeChatTasksWithTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "onStartTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onScheduleAutoStartActivity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "onRecursiveCall");
        com.yunke.util.j.c("AutoTaskQueueService", "startAddFriends--执行自动加好友---");
        boolean v1_16 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        v1_16.x0(1);
        com.yunke.helper.task.TaskId v2_4 = p20.getTaskKey();
        long v4_3 = new StringBuilder();
        v4_3.append(v2_4);
        v4_3.append("auto_add_wechat_add_friend");
        int v5_19 = v4_3.toString();
        com.yunke.helper.task.TaskId v2_7 = v1_16.n(this.a, p19, 0, v5_19, p20);
        com.yunke.util.TaskAutoManager.a.u(1);
        if (p20.getWechatIndex() == null) {
            long v4_9 = ((Number) v2_7.getFirst()).intValue();
            String v14_0 = "";
            if (v4_9 == 0) {
                com.yunke.helper.task.TaskId v2_9 = v1_16.i1(p19, this.a, v5_19);
                if (v2_9 == null) {
                    p22.invoke(p19, Boolean.TRUE);
                    return 0;
                } else {
                    if ((((long) v1_16.T()) - v2_9.getTotalExecutionsTodayNumber()) > 0) {
                        if (v1_16.y1(p20, v2_9, this.a, "")) {
                            com.yunke.helper.task.TaskId.get().openIndex = "";
                            com.yunke.util.j.c("AutoTaskQueueService", "startAddFriends--执行自动加好友---00000000000000000000000");
                            p24.invoke(p20);
                            return 1;
                        } else {
                            p23.invoke(p19, Boolean.TRUE, Boolean.TRUE, p20);
                            return 0;
                        }
                    } else {
                        p22.invoke(p19, Boolean.TRUE);
                        return 0;
                    }
                }
            } else {
                if (v4_9 == 1) {
                    com.yunke.util.j.c("AutoTaskQueueService", "startAddFriends--去执行微信任务吧---");
                    p22.invoke(p19, Boolean.TRUE);
                } else {
                    if (v4_9 == 2) {
                        long v4_0;
                        long v4_16 = ((com.yunke.repository.db.table.AppInstanceModel) v2_7.getSecond());
                        if (v4_16 == 0) {
                            v4_0 = 0;
                        } else {
                            v4_0 = v4_16.getAccount();
                        }
                        int v5_1 = new StringBuilder();
                        v5_1.append("startAddFriends--执行自动加好友---2222222222222222222---");
                        v5_1.append(v4_0);
                        com.yunke.util.j.c("AutoTaskQueueService", v5_1.toString());
                        if (v1_16.y1(p20, ((com.yunke.repository.db.table.OpenMoreHostingSettingModel) v2_7.getThird()), this.a, v4_0)) {
                            if ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.TaskId.get().openIndex)) && (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.task.TaskId.get().openIndex, v4_0))) {
                                int v5_15 = com.yunke.repository.db.AppDB.Companion.get(this.a).getAppInstanceDao().getAccountsByCategorySelect("微信");
                                if ((v5_15 != 0) && (v5_15.size() > 1)) {
                                    com.yunke.helper.task.TaskId.get().openIndex = "";
                                    v1_16.R1(0);
                                    com.yunke.util.j.c("AutoTaskQueueService", "startAddFriends--执行自动加好友--33333333333333333333333333");
                                    return ((Boolean) p26.invoke(p19, p20, p21)).booleanValue();
                                }
                            }
                            String v3_1 = com.yunke.helper.task.TaskId.get();
                            if ((v4_0 != 0) && (!android.text.TextUtils.isEmpty(v4_0.toString()))) {
                                v14_0 = v4_0.toString();
                            }
                            v3_1.openIndex = v14_0;
                            com.yunke.util.j.c("AutoTaskQueueService", "startAddFriends--当前多开还没执行完---");
                            v1_16.p();
                            boolean v1_3 = com.yunke.util.GsonUtils.a;
                            p25.invoke(v1_3.d(v2_7.getSecond()), v1_3.d(p20));
                            return 1;
                        } else {
                            p23.invoke(p19, Boolean.TRUE, Boolean.TRUE, p20);
                            return 0;
                        }
                    }
                }
                return 0;
            }
        } else {
            com.yunke.util.j.c("AutoTaskQueueService", "startAddFriends--启动指定微信执行，直接执行---");
            v1_16.p();
            com.yunke.helper.script.Script.a.y(0);
            p24.invoke(p20);
            return 1;
        }
    }
}
