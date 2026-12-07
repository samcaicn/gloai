package com.yunke.helper.ui.notificationAuto;
public final class NotificationSendAutoService extends android.app.IntentService {
    public static final int b = 8;
    private long a;

    static NotificationSendAutoService()
    {
        return;
    }

    public NotificationSendAutoService()
    {
        super(com.yunke.helper.ui.notificationAuto.NotificationSendAutoService.getName());
        return;
    }

    private final boolean b()
    {
        if ((System.currentTimeMillis() - this.a) >= 20000) {
            this.a = System.currentTimeMillis();
            if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                String v0_6 = com.yunke.common.utils.b0.h("key_custody_time", "");
                if (!android.text.TextUtils.isEmpty(v0_6)) {
                    String v0_9 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_6, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
                    if (v0_9 == null) {
                        com.yunke.util.j.a("MqttHelper", "没有启动托管");
                    } else {
                        if ((v0_9.g() != null) && (com.yunke.helper.UiApp.mContext != null)) {
                            int v3_3 = v0_9.g();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_3);
                            if (v3_3.booleanValue()) {
                                String v0_11 = v0_9.f();
                                if ((v0_11 == null) || (com.yunke.common.utils.e.u(v0_11.getWorkStart(), v0_11.getWorkEnd()))) {
                                    com.yunke.util.j.a("MqttHelper", "启动托管");
                                    com.yunke.util.TaskAutoManager.a.v(0);
                                    android.content.Intent v1_2 = new android.content.Intent();
                                    v1_2.putExtra("type", "startTask");
                                    v1_2.putExtra("isFromWelcome", 1);
                                    v1_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.autoTask.AutoTaskQueueService);
                                    com.yunke.helper.UiApp.mContext.startService(v1_2);
                                    return 1;
                                } else {
                                    com.yunke.util.j.a("MqttHelper", "超出执行时间范围");
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    }
                } else {
                    return 0;
                }
            }
            return 0;
        } else {
            com.yunke.util.j.d("----重复进入，直接返回---");
            return 0;
        }
    }

    private final void c(com.yunke.common.net.request.AutoReplyMatchingContentBody p4)
    {
        com.yunke.helper.ui.notificationAuto.NotificationSendAutoService$pushMatchingContent$1 v0_4 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("--上传匹配到的关键词信息--");
        v1_1.append(v0_4);
        com.yunke.util.j.d(v1_1.toString());
        com.yunke.common.net.d.witchNewWxz().P(p4).enqueue(new com.yunke.helper.ui.notificationAuto.NotificationSendAutoService$pushMatchingContent$1());
        return;
    }

    private final void d(com.yunke.common.net.request.PopMsgBody p6)
    {
        StringBuilder v1_0 = com.yunke.util.GsonUtils.a;
        String v2_2 = v1_0.d(p6);
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("----body---");
        v3_1.append(v2_2);
        com.yunke.util.LogUtils.a.c(v3_1.toString());
        com.yunke.helper.ui.notificationAuto.NotificationSendAutoService$pushPopMsg$1 v0_1 = v1_0.d(p6);
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("---上传-body---");
        v1_2.append(v0_1);
        com.yunke.util.j.d(v1_2.toString());
        com.yunke.helper.ui.notificationAuto.NotificationSendAutoService$pushPopMsg$1 v0_4 = new java.util.ArrayList();
        v0_4.add(p6);
        com.yunke.common.net.d.with().Z(v0_4).enqueue(new com.yunke.helper.ui.notificationAuto.NotificationSendAutoService$pushPopMsg$1());
        return;
    }

    private final void e(String p1, String p2, String p3)
    {
        if ((!android.text.TextUtils.isEmpty(p1)) && (!android.text.TextUtils.isEmpty(p2))) {
            this.b();
        }
        return;
    }

    public final void a(String p4, android.service.notification.StatusBarNotification p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "sbn");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "noteName");
        com.yunke.common.net.request.AiQuestionBody v0_7 = new StringBuilder();
        v0_7.append("-----获取大模型消息--");
        v0_7.append(p6);
        com.yunke.util.j.d(v0_7.toString());
        com.yunke.common.net.request.AiQuestionBody v0_3 = new com.yunke.common.net.request.AiQuestionBody();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        com.yunke.common.net.request.AiSnsContentsBody v2_1 = new com.yunke.common.net.request.AiSnsContentsBody();
        v2_1.setContent(p4);
        v2_1.setCusWxNickName(p6);
        v1_1.add(v2_1);
        v0_3.setCusWxNickName(p6);
        v0_3.setQuestionType(2);
        v0_3.setContents(v1_1);
        com.yunke.common.net.d.witchNewWxz().t2(v0_3).enqueue(new com.yunke.helper.ui.notificationAuto.NotificationSendAutoService$getAiReplyContent$2(p5));
        return;
    }

    protected void onHandleIntent(android.content.Intent p13)
    {
        if (p13 != null) {
            com.yunke.util.j.d("---NotificationSendAutoService-----");
            com.yunke.helper.ui.notificationAuto.NotificationUtil v0_24 = p13.getStringExtra("popType");
            com.yunke.helper.ui.notificationAuto.NotificationHelper v1_12 = p13.getIntExtra("type", -1);
            String v2_1 = p13.getStringExtra("note");
            String v3_0 = p13.getStringExtra("message");
            com.yunke.helper.ui.notificationAuto.NotificationHelper v4_9 = p13.getStringExtra("time");
            String v5_3 = new StringBuilder();
            v5_3.append("NotificationSendAutoService:  noteName ");
            v5_3.append(v2_1);
            v5_3.append("  message");
            v5_3.append(v3_0);
            v5_3.append("   popType：");
            v5_3.append(v0_24);
            com.yunke.util.j.d(v5_3.toString());
            if ((!android.text.TextUtils.isEmpty(v2_1)) && (!android.text.TextUtils.isEmpty(v3_0))) {
                android.service.notification.StatusBarNotification v7_0;
                String v5_9 = com.yunke.helper.ui.notificationAuto.NotificationHelper.a;
                if (v2_1 != null) {
                    v7_0 = v2_1;
                } else {
                    v7_0 = "";
                }
                android.service.notification.StatusBarNotification v7_1 = v5_9.b(v7_0);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_24, "notification_welcome_send_msg")) {
                    if ((v7_1 != null) && (new androidx.core.app.NotificationCompat$CarExtender(v7_1.getNotification()).getUnreadConversation() != null)) {
                        com.yunke.util.j.d("----关键词回复消息---000");
                        if (v0_24 != null) {
                            switch (v0_24.hashCode()) {
                                case -219811321:
                                    if (v0_24.equals("pushMsg")) {
                                        com.yunke.util.LogUtils.a.c("--pushMsg-----");
                                        com.yunke.util.j.d("---NotificationSendAutoService-----pushMsg-----");
                                        com.yunke.helper.ui.notificationAuto.NotificationUtil v0_20 = new com.yunke.common.net.request.PopMsgBody();
                                        v0_20.setMsgContentType(1);
                                        v0_20.setSendTime(v4_9);
                                        if (v1_12 == 1) {
                                            if (v2_1 == null) {
                                                v2_1 = "";
                                            }
                                            v0_20.setFriendNickName(v2_1);
                                            if (v3_0 == null) {
                                                v3_0 = "";
                                            }
                                            v0_20.setMsgContent(v3_0);
                                            v0_20.setMsgType(1);
                                        } else {
                                            if (v1_12 == 2) {
                                                com.yunke.common.net.request.AutoReplyMatchingContentBody v13_28 = p13.getStringExtra("gorupName");
                                                if (android.text.TextUtils.isEmpty(v13_28)) {
                                                    com.yunke.helper.ui.notificationAuto.NotificationUtil v0_22 = new StringBuilder();
                                                    v0_22.append("gorupName ");
                                                    v0_22.append(v13_28);
                                                    com.yunke.util.j.d(v0_22.toString());
                                                } else {
                                                    if (v13_28 == null) {
                                                        v13_28 = "";
                                                    }
                                                    v0_20.setFriendNickName(v13_28);
                                                    if (v2_1 == null) {
                                                        v2_1 = "";
                                                    }
                                                    v0_20.setFriendRemark(v2_1);
                                                    if (v3_0 == null) {
                                                        v3_0 = "";
                                                    }
                                                    v0_20.setMsgContent(v3_0);
                                                    v0_20.setMsgType(2);
                                                    this.d(v0_20);
                                                    return;
                                                }
                                            } else {
                                                com.yunke.util.j.d("type不对---");
                                            }
                                            com.yunke.util.j.d("解析有问题就不上传了---");
                                            return;
                                        }
                                        this.d(v0_20);
                                        return;
                                    }
                                case 394396952:
                                    if (v0_24.equals("sendPopMsg")) {
                                        com.yunke.common.net.request.AutoReplyMatchingContentBody v13_25;
                                        if (v3_0 != null) {
                                            v13_25 = v3_0;
                                        } else {
                                            v13_25 = "";
                                        }
                                        com.yunke.helper.ui.notificationAuto.NotificationUtil v0_15 = new StringBuilder();
                                        v0_15.append("---popo---sendPopMsg---message:");
                                        v0_15.append(v13_25);
                                        com.yunke.util.j.d(v0_15.toString());
                                        if (!android.text.TextUtils.isEmpty(v3_0)) {
                                            if (v3_0 == null) {
                                                v3_0 = "";
                                            }
                                            v5_9.g(this, v7_1, v3_0);
                                            return;
                                        }
                                    }
                                case 1015445040:
                                    if (v0_24.equals("autoSendMessage")) {
                                        if (v1_12 != 2) {
                                            if ((v3_0 != null) && (v3_0.length() != 0)) {
                                                com.yunke.common.net.request.AutoReplyMatchingContentBody v13_18;
                                                com.yunke.common.net.request.AutoReplyMatchingContentBody v13_17 = com.yunke.helper.ui.notificationAuto.AutoVoiceDataUtil.a.c(v3_0);
                                                if (v13_17 == null) {
                                                    v13_18 = 0;
                                                } else {
                                                    com.yunke.common.net.request.AutoReplyMatchingContentBody v13_19 = v13_17.getContent();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_19, "entity.content");
                                                    v5_9.g(this, v7_1, v13_19);
                                                    v13_18 = kotlin.Unit.INSTANCE;
                                                }
                                                if (v13_18 != null) {
                                                    return;
                                                } else {
                                                    com.yunke.util.LogUtils.a.c("没有匹配到关键词，去网络获取");
                                                    if ((v2_1 == null) || (android.text.TextUtils.isEmpty(v2_1))) {
                                                        v2_1 = "";
                                                    }
                                                    this.a(v3_0, v7_1, v2_1);
                                                }
                                            }
                                            return;
                                        } else {
                                            com.yunke.util.LogUtils.a.c("--暂时不回复群组内容消息---");
                                            return;
                                        }
                                    }
                                case 1979896537:
                                    if (v0_24.equals("sendMsg")) {
                                        if (v1_12 != 2) {
                                            com.yunke.helper.ui.notificationAuto.NotificationHelper v1_10;
                                            com.yunke.util.j.d("----关键词回复消息---111");
                                            com.yunke.common.net.request.AutoReplyMatchingContentBody v13_36 = com.yunke.util.LogUtils.a;
                                            v13_36.c("NotificationSendAutoService: 2222");
                                            com.yunke.helper.ui.notificationAuto.NotificationUtil v0_26 = com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE;
                                            if (v3_0 != null) {
                                                v1_10 = v3_0;
                                            } else {
                                                v1_10 = "";
                                            }
                                            com.yunke.helper.ui.notificationAuto.NotificationHelper v1_11 = v0_26.getAutoReplyReply(this, v1_10, 1);
                                            v13_36.c("-----2222-----");
                                            if ((v1_11 != null) && (!v1_11.isEmpty())) {
                                                v13_36.c("-----3333-----");
                                                com.yunke.helper.ui.notificationAuto.NotificationHelper v4_14 = com.yunke.util.GsonUtils.a.d(v1_11);
                                                String v5_11 = new StringBuilder();
                                                v5_11.append("autoReplyReplyList: ");
                                                v5_11.append(v4_14);
                                                v13_36.c(v5_11.toString());
                                                com.yunke.common.net.request.AutoReplyMatchingContentBody v13_1 = v0_26.getAutoMessageList(this, v1_11);
                                                com.yunke.helper.ui.notificationAuto.NotificationUtil v0_1 = v13_1.size();
                                                com.yunke.helper.ui.notificationAuto.NotificationHelper v4_2 = new StringBuilder();
                                                v4_2.append("--消息匹配到");
                                                v4_2.append(v0_1);
                                                v4_2.append("条内容。准备回复");
                                                com.yunke.util.j.d(v4_2.toString());
                                                com.yunke.common.net.request.AutoReplyMatchingContentBody v13_2 = v13_1.iterator();
                                                while (v13_2.hasNext()) {
                                                    com.yunke.helper.ui.notificationAuto.NotificationUtil v0_6 = ((String) v13_2.next());
                                                    if (!android.text.TextUtils.isEmpty(v0_6)) {
                                                        com.yunke.helper.ui.notificationAuto.NotificationHelper v4_5 = new StringBuilder();
                                                        v4_5.append("当前回复的内容是---");
                                                        v4_5.append(v0_6);
                                                        com.yunke.util.j.d(v4_5.toString());
                                                        com.yunke.helper.ui.notificationAuto.NotificationHelper.a.g(this, v7_1, v0_6);
                                                    }
                                                }
                                                if (v3_0 == null) {
                                                    v3_0 = "";
                                                }
                                                if (v2_1 == null) {
                                                    v2_1 = "";
                                                }
                                                this.c(com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.getPushBody(v3_0, v2_1, v1_11));
                                            } else {
                                                com.yunke.common.net.request.AutoReplyMatchingContentBody v13_5;
                                                v13_36.c("没有合适的方案，去发送默认回复内容");
                                                if (v2_1 != null) {
                                                    v13_5 = v2_1;
                                                } else {
                                                    v13_5 = "";
                                                }
                                                com.yunke.common.net.request.AutoReplyMatchingContentBody v13_6 = v0_26.getDefaultList(this, v13_5);
                                                if (!v13_6.isEmpty()) {
                                                    com.yunke.helper.ui.notificationAuto.NotificationHelper v1_2;
                                                    if (v2_1 != null) {
                                                        v1_2 = v2_1;
                                                    } else {
                                                        v1_2 = "";
                                                    }
                                                    v0_26.setSendFriends(this, v1_2);
                                                    com.yunke.common.net.request.AutoReplyMatchingContentBody v13_7 = v13_6.iterator();
                                                    while (v13_7.hasNext()) {
                                                        com.yunke.helper.ui.notificationAuto.NotificationUtil v0_11 = ((String) v13_7.next());
                                                        if (!android.text.TextUtils.isEmpty(v0_11)) {
                                                            com.yunke.helper.ui.notificationAuto.NotificationHelper.a.g(this, v7_1, v0_11);
                                                        }
                                                    }
                                                    com.yunke.common.net.request.AutoReplyMatchingContentBody v13_9 = com.yunke.login.l0.C().getUserId();
                                                    if (v13_9 == null) {
                                                        v13_9 = "";
                                                    }
                                                    if (!android.text.TextUtils.isEmpty(v13_9)) {
                                                        if (v3_0 == null) {
                                                            v3_0 = "";
                                                        }
                                                        if (v2_1 == null) {
                                                            v2_1 = "";
                                                        }
                                                        this.c(com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.getDefBody(v3_0, v2_1, v13_9));
                                                    }
                                                }
                                            }
                                            com.yunke.util.j.d("----关键词回复消息---222");
                                            return;
                                        } else {
                                            com.yunke.util.LogUtils.a.c("--暂时不回复群组内容消息---");
                                            return;
                                        }
                                    }
                                default:
                            }
                        }
                    } else {
                        com.yunke.util.j.d("----关键词回复消息---sbn == null 或者开关没开");
                    }
                } else {
                    this.e(v2_1, v3_0, v4_9);
                    return;
                }
            }
        }
        return;
    }
}
