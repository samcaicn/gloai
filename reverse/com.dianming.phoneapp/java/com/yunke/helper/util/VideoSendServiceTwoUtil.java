package com.yunke.helper.util;
public final class VideoSendServiceTwoUtil {
    public static final com.yunke.helper.util.VideoSendServiceTwoUtil a;

    static VideoSendServiceTwoUtil()
    {
        com.yunke.helper.util.VideoSendServiceTwoUtil.a = new com.yunke.helper.util.VideoSendServiceTwoUtil();
        return;
    }

    private VideoSendServiceTwoUtil()
    {
        return;
    }

    public final boolean a(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userId");
        if (com.yunke.helper.a0.n().p().a() != null) {
            int v2_2 = com.yunke.helper.a0.n().p().a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getInstance().taskListener.provideContext()");
            if (com.yunke.repository.db.AppDB.Companion.get(v2_2).getTiktokVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModel(p5, Integer.valueOf(1)) == null) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final boolean b(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userId");
        if (com.yunke.helper.a0.n().p().a() != null) {
            int v2_2 = com.yunke.helper.a0.n().p().a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getInstance().taskListener.provideContext()");
            if (com.yunke.repository.db.AppDB.Companion.get(v2_2).getWechatVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModel(p5, Integer.valueOf(1)) == null) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final boolean c(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userId");
        if (com.yunke.helper.a0.n().p().a() != null) {
            int v2_2 = com.yunke.helper.a0.n().p().a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getInstance().taskListener.provideContext()");
            if (com.yunke.repository.db.AppDB.Companion.get(v2_2).getXhsVideoCommentAggregateChatDao().selectPrivateSendMessageInteractionOnlyAllModel(p5, Integer.valueOf(1)) == null) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final boolean d(String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userId");
        try {
            boolean v1_5 = com.yunke.util.TaskGlobalTimesManager.a;
        } catch (Exception) {
            return 0;
        }
        if (com.yunke.util.TaskGlobalTimesManager.p(v1_5, "key_video_send_service", 20, 0, 4, 0)) {
            if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
                com.yunke.util.j.c("VideoSendServiceUtil", "----检查通过，开始检查内容---");
                if ((!this.b(p10)) && ((!this.a(p10)) && (!this.c(p10)))) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                com.yunke.util.j.c("VideoSendServiceUtil", "当前有脚本在执行，跳过本次执行---");
                return 0;
            }
        } else {
            boolean v1_6 = v1_5.f("key_video_send_service");
            boolean v10_6 = new StringBuilder();
            v10_6.append("----20秒内禁止再次进入，已过去");
            v10_6.append(v1_6);
            v10_6.append("秒---");
            com.yunke.util.j.c("VideoSendServiceUtil", v10_6.toString());
            return 0;
        }
    }

    public final void e()
    {
        if (com.yunke.helper.a0.n().p().a() != null) {
            android.content.Intent v0_4 = new android.content.Intent();
            v0_4.setClassName(com.yunke.helper.a0.n().p().a(), "com.yunke.helper.service.VideoSendLocalityTaskQueueService");
            v0_4.putExtra("type", "startTask");
            com.yunke.helper.a0.n().p().a().startService(v0_4);
            return;
        } else {
            return;
        }
    }
}
