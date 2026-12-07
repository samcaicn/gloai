package com.yunke.helper.ui.notificationAuto;
public final class WindowReplyJobRunner {
    public static final com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner a;
    public static final int b;

    static WindowReplyJobRunner()
    {
        com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner.a = new com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner();
        return;
    }

    private WindowReplyJobRunner()
    {
        return;
    }

    public final Object a(kotlin.coroutines.Continuation p12)
    {
        String v0_4;
        if (!(p12 instanceof com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner$runWindowReply$1)) {
            v0_4 = new com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner$runWindowReply$1(this, p12);
        } else {
            v0_4 = ((com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner$runWindowReply$1) p12);
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v1_12 = ((com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner$runWindowReply$1) p12).c;
            if ((v1_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner$runWindowReply$1) p12).c = (v1_12 - -2147483648);
            }
        }
        com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner$runWindowReply$1 v7 = v0_4;
        Object v12_7 = v7.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v1_6 = v7.c;
        String v2_0 = 1;
        if (v1_6 == null) {
            kotlin.ResultKt.throwOnFailure(v12_7);
            com.yunke.util.j.d("----WindowReplyJobRunner----");
            Object v12_14 = com.yunke.helper.script.Script.a;
            if (!v12_14.v()) {
                com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v1_8 = com.yunke.util.TaskAutoManager.a;
                if ((!v1_8.k()) && ((!v1_8.l()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0))) {
                    Object v12_16 = com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.getWindowsReplyEntity();
                    if (v12_16 != null) {
                        Object v12_18;
                        Object v12_17;
                        if (v12_16.getCustomReply() == null) {
                            if (v12_16.getDefaultReply() == null) {
                                v12_17 = 5;
                            } else {
                                v12_18 = v12_16.getDefaultReply();
                                v12_17 = v12_18.getIntervalTime();
                            }
                        } else {
                            v12_18 = v12_16.getCustomReply();
                        }
                        com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v1_16 = new StringBuilder();
                        v1_16.append("---intervalTime---");
                        v1_16.append(v12_17);
                        com.yunke.util.j.d(v1_16.toString());
                        long v3_5 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "mContext");
                        com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v1_20 = com.yunke.repository.db.AppDB.Companion.get(v3_5).getNotificationMessagePendingReplyDao();
                        long v3_7 = com.yunke.login.l0.C().userId;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "getNotNullAPPUser().userId");
                        long v5 = ((long) v12_17);
                        v7.c = 1;
                        v12_7 = com.yunke.repository.db.dao.NotificationMessagePendingReplyDao$DefaultImpls.findOlderThanCount$default(v1_20, v3_7, 0, v5, v7, 2, 0);
                        if (v12_7 != v0_2) {
                            Object v12_6 = ((Number) v12_7).intValue();
                            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v1_2 = new StringBuilder();
                            v1_2.append("----当前满足回复条件的数据----");
                            v1_2.append(v12_6);
                            com.yunke.util.j.d(v1_2.toString());
                            if (v12_6 > null) {
                                Object v12_8 = kotlinx.coroutines.Dispatchers.getMain();
                                com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v1_5 = new com.yunke.helper.ui.notificationAuto.WindowReplyJobRunner$runWindowReply$2$1(0);
                                v7.c = 2;
                                if (kotlinx.coroutines.BuildersKt.withContext(v12_8, v1_5, v7) == v0_2) {
                                    return v0_2;
                                }
                            }
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        com.yunke.util.j.d("回复对象为空---不去执行");
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
            Object v12_21 = v12_14.v();
            String v0_6 = com.yunke.util.TaskAutoManager.a;
            com.yunke.repository.db.dao.NotificationMessagePendingReplyDao v1_21 = v0_6.k();
            String v0_7 = v0_6.l();
            if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
                v2_0 = 0;
            }
            long v3_1 = new StringBuilder();
            v3_1.append("当前正在执行任务，放弃操作--");
            v3_1.append(v12_21);
            v3_1.append("----");
            v3_1.append(v1_21);
            v3_1.append("---");
            v3_1.append(v0_7);
            v3_1.append("---");
            v3_1.append(v2_0);
            com.yunke.util.j.d(v3_1.toString());
            return kotlin.Unit.INSTANCE;
        } else {
            if (v1_6 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_7);
            } else {
                if (v1_6 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v12_7);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
