package com.yunke.helper.ui.notificationAuto;
public final class TiktokNotificationSendAutoService extends android.app.IntentService {
    public static final int a;

    static TiktokNotificationSendAutoService()
    {
        return;
    }

    public TiktokNotificationSendAutoService()
    {
        super(com.yunke.helper.ui.notificationAuto.TiktokNotificationSendAutoService.getName());
        return;
    }

    private final void a(com.yunke.common.net.request.AutoReplyMatchingContentBody p4)
    {
        p4.setSource(3);
        com.yunke.helper.ui.notificationAuto.TiktokNotificationSendAutoService$pushMatchingContent$1 v0_6 = com.yunke.util.GsonUtils.a.d(p4);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("--上传匹配到的关键词信息--");
        v1_1.append(v0_6);
        com.yunke.util.j.d(v1_1.toString());
        com.yunke.common.net.d.witchNewWxz().P(p4).enqueue(new com.yunke.helper.ui.notificationAuto.TiktokNotificationSendAutoService$pushMatchingContent$1());
        return;
    }

    protected void onHandleIntent(android.content.Intent p8)
    {
        if (p8 != null) {
            com.yunke.util.j.d("---TiktokNotificationSendAutoService-----");
            com.yunke.helper.ui.notificationAuto.NotificationUtil v0_8 = p8.getStringExtra("popType");
            String v1_9 = p8.getIntExtra("type", -1);
            String v3_1 = p8.getStringExtra("note");
            String v4_1 = p8.getStringExtra("message");
            p8.getStringExtra("time");
            com.yunke.common.net.request.AutoReplyMatchingContentBody v8_14 = new StringBuilder();
            v8_14.append("TiktokNotificationSendAutoService:  noteName ");
            v8_14.append(v3_1);
            v8_14.append("  message");
            v8_14.append(v4_1);
            v8_14.append("   popType：");
            v8_14.append(v0_8);
            v8_14.append("    type：");
            v8_14.append(v1_9);
            com.yunke.util.j.d(v8_14.toString());
            if ((v4_1 != null) && ((!android.text.TextUtils.isEmpty(v3_1)) && ((!android.text.TextUtils.isEmpty(v4_1)) && (v1_9 != -1)))) {
                boolean v5_6;
                boolean v2_2 = "";
                if (v3_1 != null) {
                    v5_6 = v3_1;
                } else {
                    v5_6 = "";
                }
                if (com.yunke.helper.ui.notificationAuto.TiktokNotificationHelper.a.b(v5_6) != null) {
                    com.yunke.util.j.d("TiktokNotificationSendAutoService----关键词回复消息---111");
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v0_8, "sendMsg")) {
                        if (v1_9 == 1) {
                            com.yunke.util.j.d("TiktokNotificationSendAutoService----关键词回复消息---111");
                            com.yunke.common.net.request.AutoReplyMatchingContentBody v8_21 = com.yunke.util.LogUtils.a;
                            v8_21.c("TiktokNotificationSendAutoService: 2222");
                            com.yunke.helper.ui.notificationAuto.NotificationUtil v0_11 = com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE;
                            String v1_8 = v0_11.getAutoReplyReply(this, v4_1, 3);
                            v8_21.c("-----2222-----");
                            if ((v1_8 != null) && (!v1_8.isEmpty())) {
                                v8_21.c("-----3333-----");
                                boolean v2_7 = com.yunke.util.GsonUtils.a.d(v1_8);
                                boolean v5_11 = new StringBuilder();
                                v5_11.append("autoReplyReplyList: ");
                                v5_11.append(v2_7);
                                v8_21.c(v5_11.toString());
                                com.yunke.common.net.request.AutoReplyMatchingContentBody v8_22 = v0_11.getAutoMessageList(this, v1_8);
                                com.yunke.helper.ui.notificationAuto.NotificationUtil v0_13 = new java.util.ArrayList();
                                com.yunke.common.net.request.AutoReplyMatchingContentBody v8_23 = v8_22.iterator();
                                while (v8_23.hasNext()) {
                                    boolean v2_1 = ((String) v8_23.next());
                                    if (!android.text.TextUtils.isEmpty(v2_1)) {
                                        v0_13.add(v2_1);
                                    }
                                }
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
                                com.yunke.helper.ui.notificationAuto.TiktokNotificationHelper.a.d(this, v3_1, v0_13, v4_1);
                                this.a(com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.getPushBody(v4_1, v3_1, v1_8));
                                return;
                            } else {
                                com.yunke.common.net.request.AutoReplyMatchingContentBody v8_2;
                                v8_21.c("没有合适的方案，去发送默认回复内容");
                                if (v3_1 != null) {
                                    v8_2 = v3_1;
                                } else {
                                    v8_2 = "";
                                }
                                com.yunke.common.net.request.AutoReplyMatchingContentBody v8_3 = v0_11.getDefaultList(this, v8_2);
                                if (!v8_3.isEmpty()) {
                                    if (v3_1 != null) {
                                        v2_2 = v3_1;
                                    }
                                    v0_11.setSendFriends(this, v2_2);
                                    com.yunke.helper.ui.notificationAuto.NotificationUtil v0_2 = new java.util.ArrayList();
                                    com.yunke.common.net.request.AutoReplyMatchingContentBody v8_4 = v8_3.iterator();
                                    while (v8_4.hasNext()) {
                                        String v1_5 = ((String) v8_4.next());
                                        if (!android.text.TextUtils.isEmpty(v1_5)) {
                                            v0_2.add(v1_5);
                                        }
                                    }
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
                                    com.yunke.helper.ui.notificationAuto.TiktokNotificationHelper.a.d(this, v3_1, v0_2, v4_1);
                                    com.yunke.common.net.request.AutoReplyMatchingContentBody v8_7 = com.yunke.login.l0.C().getUserId();
                                    if (!android.text.TextUtils.isEmpty(v8_7)) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_7, "userId");
                                        this.a(com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.getDefBody(v4_1, v3_1, v8_7));
                                    }
                                }
                            }
                        } else {
                            com.yunke.util.LogUtils.a.c("--暂时只回复私信---");
                            return;
                        }
                    }
                } else {
                    com.yunke.common.net.request.AutoReplyMatchingContentBody v8_11 = new StringBuilder();
                    v8_11.append("TiktokNotificationSendAutoService----关键词回复消息---sbn == null 或者开关没开");
                    v8_11.append(1);
                    com.yunke.util.j.d(v8_11.toString());
                    return;
                }
            }
        }
        return;
    }
}
