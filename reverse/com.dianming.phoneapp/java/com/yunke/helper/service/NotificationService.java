package com.yunke.helper.service;
public final class NotificationService extends android.service.notification.NotificationListenerService {
    public static final int $stable = 0;
    public static final com.yunke.helper.service.NotificationService$Companion Companion = None;
    private static final String FRIEND_REQUEST_KEYWORD = "请求添加你为朋友";
    private static volatile boolean isServiceConnected;
    private String key;
    private android.app.PendingIntent pendingIntent;
    private android.service.notification.StatusBarNotification statusBarNotification;

    static NotificationService()
    {
        com.yunke.helper.service.NotificationService.Companion = new com.yunke.helper.service.NotificationService$Companion(0);
        com.yunke.helper.service.NotificationService.$stable = 8;
        return;
    }

    public NotificationService()
    {
        return;
    }

    public static final synthetic boolean access$isServiceConnected$cp()
    {
        return com.yunke.helper.service.NotificationService.isServiceConnected;
    }

    private final void getNotifyData(android.service.notification.StatusBarNotification p14)
    {
        android.os.Bundle v2 = 0;
        int v5_18;
        boolean v3_17 = p14.getPackageName();
        kotlinx.coroutines.CoroutineScope v4_7 = p14.getNotification();
        if (v4_7 == null) {
            v5_18 = 0;
        } else {
            v5_18 = v4_7.extras;
        }
        int v6_2;
        if (v4_7 == null) {
            v6_2 = 0;
        } else {
            v6_2 = v4_7.getLargeIcon();
        }
        kotlinx.coroutines.CoroutineScope v4_2;
        if (v4_7 == null) {
            v4_2 = 0;
        } else {
            v4_2 = v4_7.tickerText;
        }
        int v8_3;
        com.yunke.helper.service.NotificationService$a v7_6 = "";
        if (v5_18 == 0) {
            v8_3 = 0;
        } else {
            v8_3 = v5_18.getString("android.title", "");
        }
        int v5_17;
        if (v5_18 == 0) {
            v5_17 = 0;
        } else {
            v5_17 = v5_18.getString("android.text", "");
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_17, "com.tencent.mm")) {
            return;
        } else {
            boolean v3_16 = new StringBuilder();
            v3_16.append("getNotifyData---content=");
            v3_16.append(v5_17);
            v3_16.append(", tickerText=");
            v3_16.append(v4_2);
            v3_16.append(", qqIcon=");
            v3_16.append(v6_2);
            v3_16.append(", title=");
            v3_16.append(v8_3);
            com.yunke.util.j.a("通知栏内容", v3_16.toString());
            if (v4_2 != null) {
                boolean v3_19 = v4_2.toString();
                if (v3_19) {
                    v7_6 = v3_19;
                }
            }
            int v12_4;
            int v11 = 0;
            if (v5_17 == 0) {
                v12_4 = 0;
            } else {
                if (v5_17.length() != 0) {
                    if ((!kotlin.text.StringsKt.endsWith$default(v5_17, "请求添加你为朋友", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v5_17, "：", 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v5_17, ":", 0, 2, 0)))) {
                    } else {
                        v12_4 = 1;
                    }
                } else {
                }
            }
            if ((kotlin.text.StringsKt.endsWith$default(v7_6, "请求添加你为朋友", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v7_6, "：", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v7_6, ":", 0, 2, 0)))) {
                v11 = 1;
            }
            if (((v12_4 != 0) || (v11 != 0)) && (com.yunke.common.net.PrivateDomainAddress.a.l())) {
                boolean v3_24 = com.yunke.helper.service.NotificationMessageManager.INSTANCE;
                if (v3_24.isPassiveFriendRequestGatePassed()) {
                    if (v11 == 0) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_17);
                    } else {
                        v5_17 = v7_6;
                    }
                    kotlinx.coroutines.CoroutineScope v4_0 = com.yunke.helper.autoTask.NotifyFriendRequestSession.a.f(v5_17);
                    int v6_1 = new StringBuilder();
                    v6_1.append("命中好友请求通知，提取人名=");
                    v6_1.append(v4_0);
                    v6_1.append(", source=");
                    v6_1.append(v5_17);
                    com.yunke.util.j.a("通知栏内容", v6_1.toString());
                    if (v3_24.handlePassiveFriendRequest(v4_0)) {
                        return;
                    }
                }
            }
            String v0_3 = com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.getWindowMessageType(p14);
            boolean v3_0 = v0_3.getType();
            if (v3_0) {
                if (v3_0.intValue() != 1) {
                    return;
                } else {
                    if (v8_3 != 0) {
                        if (v8_3.length() != 0) {
                            boolean v3_3 = v0_3.getMessage();
                            if (v3_3) {
                                if (v3_3.length() != 0) {
                                    boolean v3_5 = com.yunke.helper.service.NotificationMessageManager.INSTANCE;
                                    String v0_4 = v3_5.parseNotificationMessage(p14, v0_3);
                                    if (v0_4 != null) {
                                        kotlinx.coroutines.CoroutineScope v4_1 = com.yunke.util.LogUtils.a;
                                        int v5_1 = v0_4.getCompositeKey();
                                        int v6_4 = new StringBuilder();
                                        v6_4.append("解析到消息 - 组合Key: ");
                                        v6_4.append(v5_1);
                                        v4_1.c(v6_4.toString());
                                        int v5_3 = v0_4.getWechatInstanceNumber();
                                        int v6_5 = v0_4.getSenderName();
                                        com.yunke.helper.service.NotificationService$a v7_4 = new StringBuilder();
                                        v7_4.append("消息详情: 第");
                                        v7_4.append(v5_3);
                                        v7_4.append("个微信，发送者: ");
                                        v7_4.append(v6_5);
                                        v4_1.c(v7_4.toString());
                                        int v5_6 = v0_4.getExceptionType();
                                        int v6_6 = com.yunke.repository.db.table.NotificationExceptionType.INSTANCE;
                                        com.yunke.helper.service.NotificationService$a v7_7 = v6_6.getDescription(v0_4.getExceptionType());
                                        int v8_2 = new StringBuilder();
                                        v8_2.append("异常类型: ");
                                        v8_2.append(v5_6);
                                        v8_2.append(" (");
                                        v8_2.append(v7_7);
                                        v8_2.append(")");
                                        v4_1.c(v8_2.toString());
                                        int v5_10 = v0_4.getExceptionType();
                                        if (v5_10 == 0) {
                                            boolean v3_6 = com.yunke.util.TaskAutoManager.a;
                                            int v5_11 = v3_6.k();
                                            int v6_7 = v3_6.l();
                                            com.yunke.helper.service.NotificationService$a v7_9 = new StringBuilder();
                                            v7_9.append("正常个人消息，启动自动回复----");
                                            v7_9.append(v5_11);
                                            v7_9.append("----");
                                            v7_9.append(v6_7);
                                            v4_1.c(v7_9.toString());
                                            if (v3_6.k()) {
                                                return;
                                            } else {
                                                if (!v3_6.l()) {
                                                    kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getDefaultScope(), 0, 0, new com.yunke.helper.service.NotificationService$a(v0_4, 0), 3, 0);
                                                } else {
                                                    return;
                                                }
                                            }
                                        } else {
                                            if (v5_10 == 1) {
                                                v3_5.saveAndToSendAddToMsg(v0_4);
                                                return;
                                            } else {
                                                boolean v3_9 = v6_6.getDescription(v0_4.getExceptionType());
                                                int v5_15 = new StringBuilder();
                                                v5_15.append("检测到异常消息，类型: ");
                                                v5_15.append(v3_9);
                                                v4_1.c(v5_15.toString());
                                                String v0_5 = v0_4.getMessageContent();
                                                boolean v3_12 = new StringBuilder();
                                                v3_12.append("异常消息内容: ");
                                                v3_12.append(v0_5);
                                                v4_1.c(v3_12.toString());
                                                return;
                                            }
                                        }
                                    } else {
                                        return;
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                    return;
                }
            } else {
                return;
            }
        }
    }

    public void onListenerConnected()
    {
        super.onListenerConnected();
        com.yunke.helper.service.NotificationService.isServiceConnected = 1;
        com.yunke.util.j.a("通知栏内容", "NotificationService: 服务已连接，可以接收通知");
        return;
    }

    public void onListenerDisconnected()
    {
        super.onListenerDisconnected();
        com.yunke.helper.service.NotificationService.isServiceConnected = 0;
        com.yunke.util.j.a("通知栏内容", "NotificationService: 服务已断开连接，无法接收通知");
        return;
    }

    public void onNotificationPosted(android.service.notification.StatusBarNotification p4, android.service.notification.NotificationListenerService$RankingMap p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "sbn");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "rankingMap");
        if ((android.text.TextUtils.isEmpty(p4.getPackageName())) || (kotlin.jvm.internal.Intrinsics.areEqual(p4.getPackageName(), "com.tencent.mm"))) {
            this.getNotifyData(p4);
            if (p4.getNotification().actions != null) {
                Object[] v0_8 = p4.getNotification().actions.length;
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("rankingMap: ");
                v1_2.append(v0_8);
                com.blankj.utilcode.util.p0.a0(new Object[] {v1_2.toString()}));
            }
            super.onNotificationPosted(p4, p5);
            return;
        } else {
            return;
        }
    }

    public void onNotificationRemoved(android.service.notification.StatusBarNotification p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sbn");
        super.onNotificationRemoved(p2);
        if ((android.text.TextUtils.isEmpty(p2.getPackageName())) || (kotlin.jvm.internal.Intrinsics.areEqual(p2.getPackageName(), "com.tencent.mm"))) {
            com.yunke.util.LogUtils.a.c("-------onNotificationRemoved---");
            return;
        } else {
            return;
        }
    }

    public final void send(android.service.notification.StatusBarNotification p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "sbn");
        com.blankj.utilcode.util.p0.a0(new Object[] {"send 来了一条消息"}));
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.statusBarNotification, p10)) {
            this.statusBarNotification = p10;
            this.pendingIntent = p10.getNotification().contentIntent;
            androidx.core.app.RemoteInput[] v3_0 = p10.getNotification().extras.getCharSequence("android.text", "").toString();
            com.blankj.utilcode.util.p0.a0(new Object[] {v3_0}));
            android.content.Intent v10_11 = p10.getNotification();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_11, "sbn.notification");
            android.content.Context v0_20 = new androidx.core.app.NotificationCompat$CarExtender(v10_11);
            int v1_2 = new StringBuilder();
            v1_2.append("mCarExtender=");
            v1_2.append(v0_20);
            com.blankj.utilcode.util.p0.a0(new Object[] {v1_2.toString()}));
            v0_20.getUnreadConversation();
            android.content.Intent v10_14 = v10_11.extras;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_14, "notification.extras");
            new androidx.core.app.NotificationCompat$CarExtender();
            int v1_8 = v10_14.getString("android.title", "");
            android.app.PendingIntent v2_3 = new StringBuilder();
            v2_3.append("title=");
            v2_3.append(v1_8);
            com.blankj.utilcode.util.p0.a0(new Object[] {v2_3.toString()}));
            try {
                int v1_13 = ((android.graphics.drawable.Icon) v10_14.getParcelable("large_icon"));
                android.app.PendingIntent v2_5 = new StringBuilder();
                v2_5.append("largeIcon=");
                v2_5.append(v1_13);
                com.blankj.utilcode.util.p0.l(new Object[] {v2_5.toString()}));
            } catch (Exception) {
            }
            android.app.PendingIntent v2_1 = 0;
            try {
                Object[] v4_38 = v10_14.getBundle("android.car.EXTENSIONS");
                StringBuilder v5_8 = new StringBuilder();
                v5_8.append("android.car.EXTENSIONS = ");
                v5_8.append(v4_38);
                com.blankj.utilcode.util.p0.l(new Object[] {v5_8.toString()}));
            } catch (Exception) {
                Object[] v4_20 = new StringBuilder();
                v4_20.append("原始版本：");
                v4_20.append(v10_14);
                com.blankj.utilcode.util.p0.a0(new Object[] {v4_20.toString()}));
                v10_14.putString("KEY_NOTIFICATION_KEY", this.key);
                Object[] v4_25 = new StringBuilder();
                v4_25.append("插入版本：");
                v4_25.append(v10_14);
                com.blankj.utilcode.util.p0.a0(new Object[] {v4_25.toString()}));
                android.content.Intent v10_3 = v0_20.getUnreadConversation();
                if (v10_3 != null) {
                    v2_1 = v10_3.getReplyPendingIntent();
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                android.content.Intent v10_4 = v10_3.getRemoteInput();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v10_4);
                android.content.Context v0_7 = v10_4.getResultKey();
                Object[] v4_27 = new StringBuilder();
                v4_27.append("m1751 resultKey=");
                v4_27.append(v0_7);
                com.blankj.utilcode.util.p0.a0(new Object[] {v4_27.toString()}));
                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.key, v10_4.getResultKey())) {
                    this.key = v10_4.getResultKey();
                } else {
                    android.content.Intent v10_6 = this.key;
                    android.content.Context v0_13 = new StringBuilder();
                    v0_13.append("m1751 key=");
                    v0_13.append(v10_6);
                    com.blankj.utilcode.util.p0.l(new Object[] {v0_13.toString()}));
                }
                android.content.Intent v10_10 = new android.content.Intent();
                android.content.Context v0_16 = new android.os.Bundle();
                com.blankj.utilcode.util.p0.L(kotlin.text.StringsKt.split$default(v3_0, new String[] {":"}), 0, 0, 6, 0));
                v0_16.putString(this.key, "你好该条消息自动回复，有事请留言");
                Object[] v4_33 = this.key;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_33);
                androidx.core.app.RemoteInput.addResultsToIntent(new androidx.core.app.RemoteInput[] {new androidx.core.app.RemoteInput$Builder(v4_33).build()}), v10_10, v0_16);
                try {
                    v2_1.send(this.getApplicationContext(), 0, v10_10);
                } catch (Exception) {
                }
                return;
            }
            if (v4_38 == null) {
                StringBuilder v5_11 = 0;
            } else {
                v5_11 = v4_38.getBundle("car_conversation");
            }
            String v6_20 = new StringBuilder();
            v6_20.append("car_conversation = ");
            v6_20.append(v5_11);
            com.blankj.utilcode.util.p0.l(new Object[] {v6_20.toString()}));
            if (v5_11 == null) {
                String v6_2 = 0;
            } else {
                v6_2 = ((android.app.PendingIntent) v5_11.getParcelable("on_read"));
            }
            String v7_1 = new StringBuilder();
            v7_1.append("on_read= ");
            v7_1.append(v6_2);
            com.blankj.utilcode.util.p0.a0(new Object[] {v7_1.toString()}));
            if (v4_38 == null) {
                String v6_7 = 0;
            } else {
                v6_7 = v4_38.getParcelableArrayList("messages");
            }
            com.blankj.utilcode.util.p0.L(v6_7);
            if (v4_38 == null) {
                Object[] v4_0 = 0;
            } else {
                v4_0 = Integer.valueOf(v4_38.getInt("timestamp"));
            }
            String v6_11 = new StringBuilder();
            v6_11.append("time =");
            v6_11.append(v4_0);
            com.blankj.utilcode.util.p0.a0(new Object[] {v6_11.toString()}));
            if (v5_11 == null) {
                Object[] v4_4 = 0;
            } else {
                v4_4 = ((android.app.RemoteInput) v5_11.getParcelable("remote_input"));
            }
            String v6_13 = new StringBuilder();
            v6_13.append("remote_input= ");
            v6_13.append(v4_4);
            com.blankj.utilcode.util.p0.a0(new Object[] {v6_13.toString()}));
            if (v5_11 == null) {
                Object[] v4_9 = 0;
            } else {
                v4_9 = ((android.app.PendingIntent) v5_11.getParcelable("on_reply"));
            }
            String v6_15 = new StringBuilder();
            v6_15.append("on_reply= ");
            v6_15.append(v4_9);
            com.blankj.utilcode.util.p0.a0(new Object[] {v6_15.toString()}));
            if (v5_11 == null) {
                Object[] v4_16 = 0;
            } else {
                Object[] v4_15 = v5_11.getStringArray("participants");
                if (v4_15 == null) {
                } else {
                    v4_16 = v4_15[0];
                }
            }
            StringBuilder v5_1 = new StringBuilder();
            v5_1.append("participants= ");
            v5_1.append(v4_16);
            com.blankj.utilcode.util.p0.a0(new Object[] {v5_1.toString()}));
        } else {
            com.blankj.utilcode.util.p0.a0(new Object[] {"相同的消息！！！"}));
            return;
        }
    }
}
