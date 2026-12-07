package com.yunke.helper.autoTask;
public final class VideoCommentTaskManager {
    public static final int b = 8;
    private final android.content.Context a;

    static VideoCommentTaskManager()
    {
        return;
    }

    public VideoCommentTaskManager(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        return;
    }

    public static final synthetic android.content.Context a(com.yunke.helper.autoTask.VideoCommentTaskManager p0)
    {
        return p0.a;
    }

    private final void k(kotlin.Triple p11, String p12, String p13, int p14, int p15, kotlin.jvm.functions.Function0 p16, kotlin.jvm.functions.Function0 p17, kotlin.jvm.functions.Function0 p18)
    {
        android.content.Context v14_3 = ((Number) p11.getFirst()).intValue();
        if (v14_3 == null) {
            com.yunke.util.j.c("AutoTaskQueueService", "--当前没有设置多开，直接启动---");
            if (com.yunke.helper.autoTask.AiTaskAutoUtil.a.i1(p12, this.a, p13) == null) {
                p17.invoke();
                return;
            } else {
                p16.invoke();
                return;
            }
        } else {
            if (v14_3 == 1) {
                com.yunke.util.j.c("AutoTaskQueueService", "--已执行完毕，执行下一个任务---");
                p17.invoke();
                return;
            } else {
                if (v14_3 == 2) {
                    com.yunke.util.j.c("AutoTaskQueueService", "--当前多开还没执行完---");
                    com.yunke.helper.autoTask.AiTaskAutoUtil v1 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
                    v1.p();
                    if (p15 <= 0) {
                        com.yunke.util.GsonUtils v12_4 = com.yunke.util.GsonUtils.a;
                        com.yunke.helper.autoTask.AiTaskAutoUtil.I1(v1, this.a, v12_4.d(p11.getSecond()), v12_4.d(p11.getThird()), 0, 0, 0, 56, 0);
                        return;
                    } else {
                        com.yunke.util.GsonUtils v12_5 = com.yunke.util.GsonUtils.a;
                        com.yunke.helper.autoTask.AiTaskAutoUtil.I1(v1, this.a, v12_5.d(p11.getSecond()), v12_5.d(p11.getThird()), 0, Integer.valueOf(p15), 0, 40, 0);
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }

    public static synthetic void m(com.yunke.helper.autoTask.VideoCommentTaskManager p8, String p9, com.yunke.common.net.entity.TaskEntity p10, com.yunke.repository.db.table.PendingTasksModel p11, com.yunke.repository.db.table.AppInstanceModel p12, kotlin.jvm.functions.Function3 p13, kotlin.jvm.functions.Function0 p14, kotlin.jvm.functions.Function1 p15, int p16, Object p17)
    {
        if ((p16 & 8) != 0) {
            p12 = 0;
        }
        p8.l(p9, p10, p11, p12, p13, p14, p15);
        return;
    }

    private final void n(String p17, com.yunke.common.net.entity.TaskEntity p18, com.yunke.repository.db.table.PendingTasksModel p19, kotlin.Triple p20, kotlin.jvm.functions.Function1 p21)
    {
        boolean v7_0 = 0;
        if (((Number) p20.getFirst()).intValue() != 0) {
            android.content.Context v2_1 = p20.getSecond();
            if ((v2_1 != null) && ((v2_1 instanceof com.yunke.repository.db.table.AppInstanceModel))) {
                String v4_7 = kotlin.text.StringsKt.split$default(p19.getWechatId(), new String[] {","}), 0, 0, 6, 0);
                int v8_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_7, 10));
                String v3_16 = v4_7.iterator();
                while (v3_16.hasNext()) {
                    v8_4.add(kotlin.text.StringsKt.trim(((String) v3_16.next())).toString());
                }
                android.content.Context v2_5 = ((com.yunke.repository.db.table.AppInstanceModel) v2_1);
                if ((v2_5.getAccount().length() > 0) && (!v8_4.contains(v2_5.getAccount()))) {
                    v2_5.getAccount();
                    v7_0 = 1;
                }
            }
        } else {
            android.content.Context v2_9;
            android.content.Context v2_7 = p20.getSecond();
            if (v2_7 == null) {
                v2_9 = 0;
            } else {
                if ((v2_7 instanceof com.yunke.repository.db.table.AppInstanceModel)) {
                    String v4_13 = kotlin.text.StringsKt.split$default(p19.getWechatId(), new String[] {","}), 0, 0, 6, 0);
                    int v8_7 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_13, 10));
                    String v3_23 = v4_13.iterator();
                    while (v3_23.hasNext()) {
                        v8_7.add(kotlin.text.StringsKt.trim(((String) v3_23.next())).toString());
                    }
                    android.content.Context v2_10 = ((com.yunke.repository.db.table.AppInstanceModel) v2_7);
                    if ((v2_10.getAccount().length() > 0) && (!v8_7.contains(v2_10.getAccount()))) {
                        v2_10.getAccount();
                        v7_0 = 1;
                    }
                }
                v2_9 = kotlin.Unit.INSTANCE;
            }
            if (v2_9 == null) {
            }
        }
        if (v7_0) {
            android.content.Context v2_11 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            v2_11.p();
            com.yunke.util.TaskAutoManager.a.u(1);
            if (((Number) p20.getFirst()).intValue() != 0) {
                String v3_6;
                String v3_4 = p18.getTaskType();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_4, "24")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_4, "23")) {
                        v3_6 = "auto_get_wechat_video_comment";
                    } else {
                        v3_6 = "auto_get_tiktok_video_comment";
                    }
                } else {
                    v3_6 = "auto_get_xhs_video_comment";
                }
                String v4_1 = com.yunke.util.GsonUtils.a;
                com.yunke.helper.autoTask.AiTaskAutoUtil.I1(v2_11, this.a, v4_1.d(p20.getSecond()), v4_1.d(p18), 0, 0, v3_6, 24, 0);
                return;
            } else {
                String v3_9 = p18.getTaskType();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_9, "24")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_9, "23")) {
                        v2_11.b2(this.a, 0, p18);
                        return;
                    } else {
                        v2_11.Z1(this.a, 0, p18);
                        return;
                    }
                } else {
                    v2_11.e2(this.a, 0, p18);
                    return;
                }
            }
        } else {
            int v9_1 = this.a;
            String v11_0 = p19.getTaskKey();
            String v1_2 = p18.getTaskType();
            android.content.Context v2_3 = new StringBuilder();
            v2_3.append("视频号互动任务");
            v2_3.append(v1_2);
            com.yunke.util.TaskAutoManager.d(com.yunke.util.TaskAutoManager.a, v9_1, p17, v11_0, v2_3.toString(), 0, 16, 0);
            p21.invoke(p17);
            return;
        }
    }

    public final void b(String p3, kotlin.jvm.functions.Function0 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onNext");
        boolean v0_2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if ((v0_2.X0()) && (v0_2.Q0())) {
            this.d(p3, p4);
            return;
        } else {
            p4.invoke();
            return;
        }
    }

    public final void c(String p11, kotlin.jvm.functions.Function0 p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "onNext");
        com.yunke.util.j.c("AutoTaskQueueService", "--执行抖音评论互动获取---");
        com.yunke.util.TaskAutoManager.a.u(1);
        this.k(com.yunke.helper.autoTask.AiTaskAutoUtil.o(com.yunke.helper.autoTask.AiTaskAutoUtil.a, this.a, p11, 1, "auto_get_tiktok_video_comment", 0, 16, 0), p11, "auto_get_tiktok_video_comment", 1, 0, new com.yunke.helper.autoTask.VideoCommentTaskManager$a(this), p12, p12);
        return;
    }

    public final void d(String p10, kotlin.jvm.functions.Function0 p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onNext");
        kotlin.Triple v1_3 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if (com.yunke.helper.autoTask.AiTaskAutoUtil.r0(v1_3, 0, 1, 0)) {
            com.yunke.util.j.c("AutoTaskQueueService", "--执行抖音评论互动发送---");
            com.yunke.util.TaskAutoManager.a.u(1);
            this.k(com.yunke.helper.autoTask.AiTaskAutoUtil.o(v1_3, this.a, p10, 1, "auto_send_tiktok_video_comment", 0, 16, 0), p10, "auto_send_tiktok_video_comment", 1, 2, new com.yunke.helper.autoTask.VideoCommentTaskManager$b(this), new com.yunke.helper.autoTask.VideoCommentTaskManager$c(this, p10, p11), p11);
            return;
        } else {
            this.c(p10, p11);
            return;
        }
    }

    public final void e(String p3, kotlin.jvm.functions.Function0 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onNext");
        boolean v0_2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if ((v0_2.Z0()) && (v0_2.R0())) {
            this.g(p3, p4);
            return;
        } else {
            p4.invoke();
            return;
        }
    }

    public final void f(String p11, kotlin.jvm.functions.Function0 p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "onNext");
        com.yunke.util.j.c("AutoTaskQueueService", "--执行视频号互动---获取");
        com.yunke.util.TaskAutoManager.a.u(1);
        this.k(com.yunke.helper.autoTask.AiTaskAutoUtil.o(com.yunke.helper.autoTask.AiTaskAutoUtil.a, this.a, p11, 0, "auto_get_wechat_video_comment", 0, 16, 0), p11, "auto_get_wechat_video_comment", 0, 0, new com.yunke.helper.autoTask.VideoCommentTaskManager$d(this), p12, p12);
        return;
    }

    public final void g(String p10, kotlin.jvm.functions.Function0 p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onNext");
        kotlin.Triple v1_3 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if (com.yunke.helper.autoTask.AiTaskAutoUtil.t0(v1_3, 0, 1, 0)) {
            com.yunke.util.j.c("AutoTaskQueueService", "--执行视频号互动发送---");
            com.yunke.util.TaskAutoManager.a.u(1);
            this.k(com.yunke.helper.autoTask.AiTaskAutoUtil.o(v1_3, this.a, p10, 0, "auto_send_wechat_video_comment", 0, 16, 0), p10, "auto_send_wechat_video_comment", 0, 1, new com.yunke.helper.autoTask.VideoCommentTaskManager$e(this), new com.yunke.helper.autoTask.VideoCommentTaskManager$f(this, p10, p11), p11);
            return;
        } else {
            this.f(p10, p11);
            return;
        }
    }

    public final void h(String p3, kotlin.jvm.functions.Function0 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onNext");
        boolean v0_2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if ((v0_2.a1()) && (v0_2.S0())) {
            this.j(p3, p4);
            return;
        } else {
            p4.invoke();
            return;
        }
    }

    public final void i(String p11, kotlin.jvm.functions.Function0 p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "onNext");
        com.yunke.util.j.c("AutoTaskQueueService", "--执行小红书评论互动获取---");
        com.yunke.util.TaskAutoManager.a.u(1);
        this.k(com.yunke.helper.autoTask.AiTaskAutoUtil.o(com.yunke.helper.autoTask.AiTaskAutoUtil.a, this.a, p11, 2, "auto_get_xhs_video_comment", 0, 16, 0), p11, "auto_get_xhs_video_comment", 2, 0, new com.yunke.helper.autoTask.VideoCommentTaskManager$g(this), p12, p12);
        return;
    }

    public final void j(String p10, kotlin.jvm.functions.Function0 p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onNext");
        kotlin.Triple v1_3 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if (com.yunke.helper.autoTask.AiTaskAutoUtil.v0(v1_3, 0, 1, 0)) {
            com.yunke.util.j.c("AutoTaskQueueService", "--执行小红书评论互动发送---");
            com.yunke.util.TaskAutoManager.a.u(1);
            this.k(com.yunke.helper.autoTask.AiTaskAutoUtil.o(v1_3, this.a, p10, 2, "auto_send_xhs_video_comment", 0, 16, 0), p10, "auto_send_xhs_video_comment", 2, 3, new com.yunke.helper.autoTask.VideoCommentTaskManager$h(this), new com.yunke.helper.autoTask.VideoCommentTaskManager$i(this, p10, p11), p11);
            return;
        } else {
            this.i(p10, p11);
            return;
        }
    }

    public final void l(String p18, com.yunke.common.net.entity.TaskEntity p19, com.yunke.repository.db.table.PendingTasksModel p20, com.yunke.repository.db.table.AppInstanceModel p21, kotlin.jvm.functions.Function3 p22, kotlin.jvm.functions.Function0 p23, kotlin.jvm.functions.Function1 p24)
    {
        String v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "task");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "onDeleteTaskAndGetNew");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "onRestTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "onStartWeChatTasks");
        com.yunke.common.net.entity.TaskEntity v2_6 = p19.getTaskType();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_6, "24")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_6, "23")) {
                v4_2 = 0;
            } else {
                v4_2 = 1;
            }
        } else {
            v4_2 = 2;
        }
        com.yunke.common.net.entity.TaskEntity v2_9 = this.a;
        kotlin.jvm.functions.Function1 v5_5 = p19.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "task.taskKey");
        String v4_3 = com.yunke.helper.autoTask.AiTaskAutoUtil.o(com.yunke.helper.autoTask.AiTaskAutoUtil.a, v2_9, p18, v4_2, v5_5, 0, 16, 0);
        String v1_6 = v4_3.getFirst();
        com.yunke.common.net.entity.TaskEntity v2_12 = new StringBuilder();
        v2_12.append("triple---");
        v2_12.append(v1_6);
        com.yunke.util.j.c("triple", v2_12.toString());
        String v1_10 = ((Number) v4_3.getFirst()).intValue();
        if (v1_10 == null) {
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p19.getTaskStatus(), "3")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p19.getTaskStatus(), "6")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p19.getTaskStatus(), "1")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p19.getDoStatus(), "3"))))) {
                p23.invoke();
                com.yunke.helper.task.TaskId.get().mTaskKey = p19.getTaskKey();
                this.n(p18, p19, p20, v4_3, p24);
                return;
            } else {
                void v0_1 = p19.getTaskKey();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "task.taskKey");
                p22.invoke(p18, v0_1, "视频号互动任务");
                return;
            }
        } else {
            if (v1_10 == 1) {
                String v1_1 = this.a;
                com.yunke.repository.db.table.PendingTasksModel v3_1 = p20.getTaskKey();
                String v4_0 = p19.getTaskType();
                kotlin.jvm.functions.Function1 v5_2 = new StringBuilder();
                v5_2.append("视频号互动任务");
                v5_2.append(v4_0);
                com.yunke.util.TaskAutoManager.d(com.yunke.util.TaskAutoManager.a, v1_1, p18, v3_1, v5_2.toString(), 0, 16, 0);
                p24.invoke(p18);
                return;
            } else {
                if (v1_10 == 2) {
                    p23.invoke();
                    com.yunke.helper.task.TaskId.get().mTaskKey = p19.getTaskKey();
                    this.n(p18, p19, p20, v4_3, p24);
                    return;
                } else {
                    return;
                }
            }
        }
    }
}
