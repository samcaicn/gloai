package com.yunke.helper.ui.notificationAuto;
public final class NotificationHelper {
    public static final com.yunke.helper.ui.notificationAuto.NotificationHelper a;
    private static java.util.HashMap b;
    private static java.util.HashMap c;
    private static String d;
    public static final int e;

    static NotificationHelper()
    {
        com.yunke.helper.ui.notificationAuto.NotificationHelper.a = new com.yunke.helper.ui.notificationAuto.NotificationHelper();
        com.yunke.helper.ui.notificationAuto.NotificationHelper.b = new java.util.HashMap();
        com.yunke.helper.ui.notificationAuto.NotificationHelper.c = new java.util.HashMap();
        com.yunke.helper.ui.notificationAuto.NotificationHelper.e = 8;
        return;
    }

    private NotificationHelper()
    {
        return;
    }

    private final boolean c()
    {
        int v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        String v1_2 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            int v0_1 = com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            v1_2 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v0_1);
        }
        int v0_2 = v1_2.h();
        int v2_1 = v1_2.g();
        Boolean v3_1 = new StringBuilder();
        v3_1.append("isWorking--");
        v3_1.append(v0_2);
        v3_1.append("-----entity.start-");
        v3_1.append(v2_1);
        com.yunke.util.j.d(v3_1.toString());
        int v0_6 = v1_2.f();
        if ((v0_6 == 0) || (com.yunke.common.utils.e.u(v0_6.getWorkStart(), v0_6.getWorkEnd()))) {
            Boolean v3_3 = Boolean.TRUE;
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.h(), v3_3)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v1_2.g(), v3_3))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            com.yunke.util.j.a("MqttHelper", "超出执行时间范围");
            return 0;
        }
    }

    public final android.service.notification.StatusBarNotification a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        return ((android.service.notification.StatusBarNotification) com.yunke.helper.ui.notificationAuto.NotificationHelper.c.get(p2));
    }

    public final android.service.notification.StatusBarNotification b(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "note");
        java.util.HashMap v0_3 = new StringBuilder();
        v0_3.append("getSbn--:");
        v0_3.append(p3);
        com.yunke.util.j.d(v0_3.toString());
        return ((android.service.notification.StatusBarNotification) com.yunke.helper.ui.notificationAuto.NotificationHelper.b.get(p3));
    }

    public final void d(android.content.Context p6, android.service.notification.StatusBarNotification p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "sbn");
        String v0_3 = com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.getMessageType(p7);
        String v1_13 = com.yunke.util.GsonUtils.a.d(v0_3);
        String v2_1 = new StringBuilder();
        v2_1.append("当前收到的消息--entity--");
        v2_1.append(v1_13);
        com.yunke.util.j.d(v2_1.toString());
        String v1_1 = v0_3.getType();
        if ((v1_1 == null) || (v1_1.intValue() != 1)) {
            android.content.Intent v7_1 = v0_3.getType();
            if ((v7_1 != null) && (v7_1.intValue() == 2)) {
                return;
            }
        } else {
            int v3_2 = v0_3.getTitle();
            if (v3_2 == 0) {
                v3_2 = "";
            }
            com.yunke.helper.ui.notificationAuto.NotificationHelper.b.put(v3_2, p7);
        }
        if ((!android.text.TextUtils.isEmpty(v0_3.getMessage())) && (!kotlin.text.StringsKt.equals$default(v0_3.getMessage(), "[图片]", 0, 2, 0))) {
            android.content.Intent v7_8 = new android.content.Intent(p6, com.yunke.helper.ui.notificationAuto.NotificationSendAutoService);
            v7_8.putExtra("note", v0_3.getTitle());
            v7_8.putExtra("message", v0_3.getMessage());
            v7_8.putExtra("type", v0_3.getType());
            v7_8.putExtra("time", v0_3.getSendTime());
            v7_8.putExtra("gorupName", v0_3.getGorupName());
            if (!this.c()) {
                v7_8.putExtra("popType", "sendMsg");
            } else {
                v7_8.putExtra("popType", "autoSendMessage");
            }
            p6.startService(v7_8);
            return;
        } else {
            com.yunke.util.j.d("当前收到的消息--是图片，过滤");
            return;
        }
    }

    public final void e(android.content.Context p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "body");
        if (!android.text.TextUtils.isEmpty(p13)) {
            StringBuilder v0_10 = com.yunke.util.GsonUtils.a;
            String v1_9 = v0_10.d(p13);
            int v2_1 = new StringBuilder();
            v2_1.append("---推送回复--内容：");
            v2_1.append(v1_9);
            com.yunke.util.j.d(v2_1.toString());
            String v1_8 = com.yunke.util.LogUtils.a;
            int v2_3 = v0_10.d(p13);
            String v4_4 = new StringBuilder();
            v4_4.append("---推送回复--内容：");
            v4_4.append(v2_3);
            v1_8.c(v4_4.toString());
            android.content.Intent v13_4 = ((com.yunke.common.net.entity.PushReceiverMsgEntity) v0_10.a(p13, com.yunke.common.net.entity.PushReceiverMsgEntity));
            if ((v13_4 == null) || (v13_4.getCustom() == null)) {
                v1_8.c("---ff------");
                return;
            } else {
                android.content.Intent v13_6 = v13_4.getCustom().getMsgs();
                if ((v13_6 != null) && (v13_6.size() > 0)) {
                    v1_8.c("---f---22222");
                    com.yunke.util.j.d("---f---22222");
                    int v2_2 = 0;
                    com.yunke.common.net.entity.PopMsgEntity$msgs v3_2 = ((com.yunke.common.net.entity.PopMsgEntity$msgs) v13_6.get(0));
                    if (v3_2 == null) {
                        v1_8.c("---f---4444");
                        com.yunke.util.j.d("---f---4444");
                    } else {
                        String v4_0;
                        android.service.notification.StatusBarNotification v9_1;
                        v1_8.c("---f---33333");
                        com.yunke.util.j.d("---f---33333");
                        v1_8.c("-----msgs != null");
                        String v8 = "";
                        if (v3_2.getMsgType() != 1) {
                            if (v3_2.getMsgType() != 2) {
                                v9_1 = 0;
                            } else {
                                String v4_9 = v3_2.getFriendNickName();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_9, "msgs.friendNickName");
                                v9_1 = this.b(v4_9);
                                v4_0 = v3_2.getFriendNickName();
                                if (v4_0 != null) {
                                    v8 = v4_0;
                                }
                            }
                        } else {
                            v4_0 = v3_2.getFriendRemark();
                            if (v4_0 == null) {
                                v4_0 = "";
                            }
                            android.service.notification.StatusBarNotification v9_2 = v3_2.getFriendRemark();
                            if (v9_2 == null) {
                                v9_2 = "";
                            }
                            v9_1 = this.b(v9_2);
                            if (v9_1 != null) {
                            } else {
                                String v4_10 = v3_2.getFriendNickName();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "msgs.friendNickName");
                                v9_1 = this.b(v4_10);
                                v4_0 = v3_2.getFriendNickName();
                                if (v4_0 != null) {
                                }
                            }
                        }
                        String v4_1;
                        if (v9_1 == null) {
                            v4_1 = 0;
                        } else {
                            v4_1 = 1;
                        }
                        StringBuilder v5_1 = new StringBuilder();
                        v5_1.append("sbn != null");
                        v5_1.append(v4_1);
                        v1_8.c(v5_1.toString());
                        if (v9_1 != null) {
                            v2_2 = 1;
                        }
                        String v1_1 = new StringBuilder();
                        v1_1.append("sbn != null");
                        v1_1.append(v2_2);
                        com.yunke.util.j.d(v1_1.toString());
                        if (v9_1 == null) {
                            String v12_1 = v0_10.d(v13_6);
                            StringBuilder v0_2 = new StringBuilder();
                            v0_2.append("--启动脚本去执行-------");
                            v0_2.append(v12_1);
                            com.yunke.util.j.d(v0_2.toString());
                            if (!com.yunke.helper.task.m4.z4(0, v13_6)) {
                                com.yunke.util.j.d("---启动失败");
                                return;
                            }
                        } else {
                            android.content.Intent v13_2 = new android.content.Intent(p12, com.yunke.helper.ui.notificationAuto.NotificationSendAutoService);
                            v13_2.putExtra("note", v8);
                            v13_2.putExtra("message", v3_2.getMsgContent());
                            v13_2.putExtra("type", v3_2.getMsgType());
                            v13_2.putExtra("popType", "sendPopMsg");
                            p12.startService(v13_2);
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    public final void f(android.content.Context p5, android.service.notification.StatusBarNotification p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "sbn");
        String v0_3 = com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.getMessageType(p6);
        String v1_14 = com.yunke.util.GsonUtils.a.d(v0_3);
        String v2_1 = new StringBuilder();
        v2_1.append("当前收到的消息--entity--");
        v2_1.append(v1_14);
        com.yunke.util.j.d(v2_1.toString());
        String v1_1 = v0_3.getType();
        if ((v1_1 == null) || (v1_1.intValue() != 1)) {
            android.content.Intent v6_1 = v0_3.getType();
            if ((v6_1 != null) && (v6_1.intValue() == 2)) {
                return;
            }
        } else {
            String v2_3 = v0_3.getTitle();
            if (v2_3 == null) {
                v2_3 = "";
            }
            com.yunke.helper.ui.notificationAuto.NotificationHelper.b.put(v2_3, p6);
        }
        if (!android.text.TextUtils.isEmpty(v0_3.getMessage())) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(v0_3.getMessage(), "我通过了你的朋友验证请求，现在我们可以开始聊天了")) {
                android.content.Intent v6_8 = new android.content.Intent(p5, com.yunke.helper.ui.notificationAuto.NotificationSendAutoService);
                v6_8.putExtra("note", v0_3.getTitle());
                v6_8.putExtra("message", v0_3.getMessage());
                v6_8.putExtra("type", v0_3.getType());
                v6_8.putExtra("time", v0_3.getSendTime());
                v6_8.putExtra("gorupName", v0_3.getGorupName());
                v6_8.putExtra("popType", "notification_welcome_send_msg");
                p5.startService(v6_8);
                return;
            } else {
                com.yunke.util.j.d("当前收到的消息--不是通过好友的，过滤");
                return;
            }
        } else {
            com.yunke.util.j.d("当前收到的消息--消息为空，过滤");
            return;
        }
    }

    public final void g(android.content.Context p5, android.service.notification.StatusBarNotification p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "sbn");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "message");
        StringBuilder v6_2 = new androidx.core.app.NotificationCompat$CarExtender(p6.getNotification()).getUnreadConversation();
        if (v6_2 == null) {
            com.yunke.util.j.d("conversation=====null");
            return;
        } else {
            StringBuilder v0_1 = v6_2.getReplyPendingIntent();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            StringBuilder v6_3 = v6_2.getRemoteInput();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v6_3);
            android.os.Bundle v1_0 = v6_3.getResultKey();
            String v2_1 = new StringBuilder();
            v2_1.append("m1751 resultKey=");
            v2_1.append(v1_0);
            com.blankj.utilcode.util.p0.a0(new Object[] {v2_1.toString()}));
            if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.notificationAuto.NotificationHelper.d, v6_3.getResultKey())) {
                com.yunke.helper.ui.notificationAuto.NotificationHelper.d = v6_3.getResultKey();
            } else {
                android.os.Bundle v1_6 = new StringBuilder();
                v1_6.append("m1751 key=");
                v1_6.append(com.yunke.helper.ui.notificationAuto.NotificationHelper.d);
                com.blankj.utilcode.util.p0.l(new Object[] {v1_6.toString()}));
            }
            StringBuilder v6_9 = new android.content.Intent();
            android.os.Bundle v1_8 = new android.os.Bundle();
            v1_8.putString(com.yunke.helper.ui.notificationAuto.NotificationHelper.d, p7);
            String v2_5 = com.yunke.helper.ui.notificationAuto.NotificationHelper.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_5);
            androidx.core.app.RemoteInput.addResultsToIntent(new androidx.core.app.RemoteInput[] {new androidx.core.app.RemoteInput$Builder(v2_5).build()}), v6_9, v1_8);
            try {
                v0_1.send(p5, 0, v6_9);
                com.yunke.util.j.d("正常回复---");
                return;
            } catch (String v5_4) {
                String v5_5 = v5_4.getMessage();
                StringBuilder v6_11 = new StringBuilder();
                v6_11.append("回复异常111：");
                v6_11.append(v5_5);
                com.yunke.util.j.d(v6_11.toString());
                return;
            }
        }
    }

    public final void h(String p2, android.service.notification.StatusBarNotification p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "value");
        com.yunke.helper.ui.notificationAuto.NotificationHelper.c.put(p2, p3);
        return;
    }
}
