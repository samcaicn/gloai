package com.yunke.helper.autoTask;
public final class MessageReplyUtil {
    public static final com.yunke.helper.autoTask.MessageReplyUtil a;
    private static long b;
    public static final int c;

    static MessageReplyUtil()
    {
        com.yunke.helper.autoTask.MessageReplyUtil.a = new com.yunke.helper.autoTask.MessageReplyUtil();
        com.yunke.helper.autoTask.MessageReplyUtil.c = 8;
        return;
    }

    private MessageReplyUtil()
    {
        return;
    }

    public static synthetic void a(android.content.Context p0, String p1, String p2, String p3, com.yunke.repository.db.table.AggregateChatModel p4, int p5)
    {
        com.yunke.helper.autoTask.MessageReplyUtil.r(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static synthetic void d(com.yunke.helper.autoTask.MessageReplyUtil p0, android.content.Context p1, String p2, String p3, Boolean p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = Boolean.TRUE;
        }
        p0.c(p1, p2, p3, p4);
        return;
    }

    public static synthetic void f(com.yunke.helper.autoTask.MessageReplyUtil p0, android.content.Context p1, String p2, String p3, Boolean p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = Boolean.TRUE;
        }
        p0.e(p1, p2, p3, p4);
        return;
    }

    public static synthetic void h(com.yunke.helper.autoTask.MessageReplyUtil p0, android.content.Context p1, String p2, String p3, Boolean p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = Boolean.TRUE;
        }
        p0.g(p1, p2, p3, p4);
        return;
    }

    public static synthetic void j(com.yunke.helper.autoTask.MessageReplyUtil p0, android.content.Context p1, String p2, String p3, Boolean p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = Boolean.TRUE;
        }
        p0.i(p1, p2, p3, p4);
        return;
    }

    private final void k(android.content.Context p10, com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity p11, String p12, Boolean p13)
    {
        String v0_2 = com.yunke.common.utils.b0.e("key_ydjjr_message_head", 0);
        android.content.Context v2_3 = new StringBuilder();
        v2_3.append("-----检测对象---");
        v2_3.append(v0_2);
        com.yunke.util.j.c("MessageReplyUtil", v2_3.toString());
        if (v0_2 <= null) {
            com.yunke.util.j.c("MessageReplyUtil", "-----当前可以去检测---");
            com.yunke.common.utils.b0.q("key_ydjjr_message_head", 1);
            void v1_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
            com.yunke.helper.script.util.AjkScriptUtil.a.f(v1_2);
        } else {
            String v4_0 = com.yunke.util.TaskGlobalTimesManager.a;
            if (!v4_0.h("key_ydjjr_message", 10)) {
                if ((v0_2 == 2) && (!v4_0.h("key_ydjjr_message", 10))) {
                    com.yunke.util.j.c("MessageReplyUtil", "-----当前直接发送---");
                    android.app.Application v12_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_1, "mContext");
                    com.yunke.helper.script.util.AjkScriptUtil.a.h(v12_1, p11.getText(), p11.getThirdFriendId());
                    return;
                }
            }
        }
        String v0_7 = com.yunke.login.l0.C().userId;
        if (v0_7 == null) {
            v0_7 = "";
        }
        this.m(p10, p11, p12, v0_7, 5);
        boolean v10_3 = p11.getThirdFriendId();
        if ((v10_3) && (v10_3.length() != 0)) {
            this.l(p10, p11, p13);
            return;
        } else {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p13, Boolean.TRUE)) {
                this.o();
            }
            return;
        }
    }

    private final void l(android.content.Context p9, com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity p10, Boolean p11)
    {
        com.yunke.util.j.c("MessageReplyUtil", "-----handleYdjjrMessageAsync---");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.autoTask.MessageReplyUtil$a(p9, p10, p11, 0), 3, 0);
        return;
    }

    private final void m(android.content.Context p34, com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity p35, String p36, String p37, int p38)
    {
        android.content.Context v0_4 = ((java.util.List) com.blankj.utilcode.util.k0.i(p35.getText(), com.blankj.utilcode.util.k0.n(com.yunke.repository.db.model.MsgContent)));
        if (v0_4 != null) {
            com.yunke.repository.db.table.AggregateChatModel v3_1 = new com.yunke.repository.db.table.AggregateChatModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268435455, 0);
            v3_1.setUserId(p37);
            v3_1.setPushType(p36);
            v3_1.setId(p35.getLogId());
            v3_1.setLogId(p35.getLogId());
            v3_1.setMsgId(p35.getMsgId());
            v3_1.setWechatType(Integer.valueOf(p38));
            v3_1.setCusNickName(p35.getThirdFriendNickName());
            v3_1.setCusWxId(p35.getThirdFriendId());
            v3_1.setCusWxAlias(p35.getThirdFriendId());
            v3_1.setCusPhone(p35.getThirdFriendId());
            v3_1.setUserWxId(p35.getThirdUserId());
            v3_1.setUserWxAlias(p35.getThirdUserId());
            v3_1.setUserWxName(p35.getThirdUserNickName());
            v3_1.setQuoteMessageNickName(p35.getQuoteMessageNickName());
            v3_1.setQuoteMessageCompanyNickName(p35.getQuoteMessageCompanyNickName());
            v3_1.setQuoteInfo(p35.getQuoteInfo());
            v3_1.setSendName(p35.getSendName());
            v3_1.setSendCompanyName(p35.getSendCompanyName());
            v3_1.setMsgContentList(v0_4);
            v3_1.setOnlyAuto(-1);
            v3_1.setUpdateTime(new java.util.Date());
            v3_1.setIndex(0);
            com.yunke.helper.autoTask.MessageReplyUtil.a.q(p34, v3_1);
        }
        return;
    }

    private final com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity p(String p3)
    {
        try {
            return ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) new com.google.gson.Gson().fromJson(p3, new com.yunke.helper.autoTask.MessageReplyUtil$parseMessageEntity$1().getType()));
        } catch (int v3_1) {
            int v3_2 = v3_1.getMessage();
            String v0_3 = new StringBuilder();
            v0_3.append("解析消息失败---");
            v0_3.append(v3_2);
            com.yunke.util.j.c("MessageReplyUtil", v0_3.toString());
            return 0;
        }
    }

    private final void q(android.content.Context p11, com.yunke.repository.db.table.AggregateChatModel p12)
    {
        com.yunke.repository.db.AppDB v0_2 = p12.getUserId();
        if ((v0_2 != null) && (v0_2.length() != 0)) {
            String v6;
            com.yunke.repository.db.AppDB v0_12 = p12.getId();
            if (v0_12 != null) {
                v6 = v0_12;
            } else {
                v6 = "";
            }
            String v5;
            com.yunke.repository.db.AppDB v0_0 = p12.getMsgId();
            if (v0_0 != null) {
                v5 = v0_0;
            } else {
                v5 = "";
            }
            String v7;
            com.yunke.repository.db.AppDB v0_1 = p12.getUserId();
            if (v0_1 != null) {
                v7 = v0_1;
            } else {
                v7 = "";
            }
            com.yunke.repository.db.AppDB v0_4;
            com.yunke.repository.db.AppDB v0_3 = p12.getWechatType();
            if (v0_3 == null) {
                v0_4 = 1;
            } else {
                try {
                    v0_4 = v0_3.intValue();
                } catch (com.yunke.repository.db.AppDB v0_5) {
                    Exception v11_1 = v0_5;
                    String v8_0 = p12;
                    Exception v11_2 = v11_1.getMessage();
                    String v12_1 = v8_0.getId();
                    com.yunke.repository.db.AppDB v0_10 = v8_0.getUserId();
                    StringBuilder v2_1 = new StringBuilder();
                    v2_1.append("插入聊天记录失败: ");
                    v2_1.append(v11_2);
                    v2_1.append(", logId=");
                    v2_1.append(v12_1);
                    v2_1.append(", userId=");
                    v2_1.append(v0_10);
                    com.yunke.util.j.c("MessageReplyUtil", v2_1.toString());
                    return;
                }
            }
            v8_0 = p12;
            com.yunke.repository.db.AppDB.Companion.get(p11).runInTransaction(new com.yunke.helper.autoTask.k(p11, v5, v6, v7, p12, v0_4));
            return;
        } else {
            Exception v11_6 = p12.getUserId();
            String v12_3 = new StringBuilder();
            v12_3.append("userId不能为空: userId=");
            v12_3.append(v11_6);
            com.yunke.util.j.c("MessageReplyUtil", v12_3.toString());
            return;
        }
    }

    private static final void r(android.content.Context p8, String p9, String p10, String p11, com.yunke.repository.db.table.AggregateChatModel p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$msgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$logId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "$model");
        String v8_2 = com.yunke.repository.db.AppDB.Companion.get(p8).getAggregateChatDao();
        if (p9.length() != 0) {
            if (v8_2.checkDuplicateMessage(p10, p9, p11, p13) <= 0) {
                long v6_0 = v8_2.aggregateChatInsert(p12);
                String v8_4 = new StringBuilder();
                v8_4.append("成功插入新消息: logId=\'");
                v8_4.append(p10);
                v8_4.append("\', msgId=\'");
                v8_4.append(p9);
                v8_4.append("\', userId=");
                v8_4.append(p11);
                v8_4.append(", wechatType=");
                v8_4.append(p13);
                v8_4.append(", insertId=");
                v8_4.append(v6_0);
                com.yunke.util.j.a("MessageReplyUtil", v8_4.toString());
                return;
            } else {
                String v8_7 = new StringBuilder();
                v8_7.append("消息已存在，跳过插入: logId=\'");
                v8_7.append(p10);
                v8_7.append("\', msgId=\'");
                v8_7.append(p9);
                v8_7.append("\', userId=");
                v8_7.append(p11);
                v8_7.append(", wechatType=");
                v8_7.append(p13);
                com.yunke.util.j.a("MessageReplyUtil", v8_7.toString());
                return;
            }
        } else {
            int v0_8 = new StringBuilder();
            v0_8.append("logId或msgId为空字符串，跳过去重检查直接插入: logId=\'");
            v0_8.append(p10);
            v0_8.append("\', msgId=\'");
            v0_8.append(p9);
            v0_8.append("\', userId=");
            v0_8.append(p11);
            com.yunke.util.j.a("MessageReplyUtil", v0_8.toString());
            long v6_2 = v8_2.aggregateChatInsert(p12);
            String v8_10 = new StringBuilder();
            v8_10.append("成功插入新消息(跳过去重): logId=\'");
            v8_10.append(p10);
            v8_10.append("\', msgId=\'");
            v8_10.append(p9);
            v8_10.append("\', userId=");
            v8_10.append(p11);
            v8_10.append(", wechatType=");
            v8_10.append(p13);
            v8_10.append(", insertId=");
            v8_10.append(v6_2);
            com.yunke.util.j.a("MessageReplyUtil", v8_10.toString());
            return;
        }
    }

    private final boolean s(android.content.Context p1, String p2, String p3)
    {
        if ((p1 != 0) && ((p2 != null) && ((p2.length() != 0) && ((p3 != null) && (p3.length() != 0))))) {
            return 1;
        } else {
            return 0;
        }
    }

    public final void b(android.content.Context p39, String p40)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "mContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "message");
        void v1_8 = ((com.yunke.helper.entity.PrivateSendMessageMqttDataEntity) new com.google.gson.Gson().fromJson(p40, new com.yunke.helper.autoTask.MessageReplyUtil$handleAiPrivateSendMessage$entity$1().getType()));
        if ((v1_8 != 0) && (v1_8.getData() != null)) {
            int v2_3 = v1_8.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
            if (!v2_3.getMsgContentList().isEmpty()) {
                int v2_6 = com.yunke.helper.script.Script.a;
                String v3_1 = v2_6.o();
                String v5_1 = new StringBuilder();
                v5_1.append("handleAiPrivateSendMessage--111");
                v5_1.append(v3_1);
                v5_1.append("---");
                v5_1.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                com.yunke.util.j.c("MqttHelper", v5_1.toString());
                boolean v4_11 = com.yunke.login.l0.C().userId;
                if (!v4_11) {
                    v4_11 = "";
                }
                StringBuilder v7_3 = new com.yunke.repository.db.table.AggregateChatModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268435455, 0);
                v7_3.setUserId(v4_11);
                v7_3.setPushType("message_reply_tiktok");
                boolean v4_13 = v1_8.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_13);
                v7_3.setId(v4_13.getId());
                v7_3.setMsgId("");
                boolean v4_15 = v1_8.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_15);
                v7_3.setCusNickName(v4_15.getNickName());
                boolean v4_0 = v1_8.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_0);
                v7_3.setCusWxId(v4_0.getReceiverWechatId());
                boolean v4_2 = v1_8.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
                v7_3.setUserWxId(v4_2.getSenderWechatId());
                void v1_1 = v1_8.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                v7_3.setMsgContentList(v1_1.getMsgContentList());
                v7_3.setOnlyAuto(1);
                v7_3.setUpdateTime(new java.util.Date());
                this.q(p39, v7_3);
                com.yunke.helper.service.PrivateSendMessageUtil v0_1 = v2_6.o();
                boolean v4_6 = android.text.TextUtils.isEmpty(com.yunke.helper.task.TaskId.get().mTaskKey);
                StringBuilder v7_1 = new StringBuilder();
                v7_1.append("handleAiPrivateSendMessage--333");
                v7_1.append(v0_1);
                v7_1.append("---");
                v7_1.append(v4_6);
                v7_1.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                com.yunke.util.j.c("MqttHelper", v7_1.toString());
                if ((!v2_6.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                    com.yunke.helper.service.PrivateSendMessageUtil.a.j(0);
                }
            }
        }
        return;
    }

    public final void c(android.content.Context p9, String p10, String p11, Boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "mContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "type");
        if (this.s(p9, p10, p11)) {
            com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity v4 = this.p(p10);
            if (v4 != null) {
                if (v4.getText().length() != 0) {
                    String v10_4 = com.yunke.login.l0.C().userId;
                    if (v10_4 == null) {
                        v10_4 = "";
                    }
                    String v6 = v10_4;
                    int v1_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
                    com.yunke.repository.db.AppDB.Companion.get(v1_1).getMessageReplyDao().delete(v4.getMsgId(), v6);
                    String v10_9 = com.yunke.common.utils.b0.b("key_ydjjr_flag", 0);
                    String v0_4 = com.yunke.helper.script.Script.a.o();
                    void v2_1 = new StringBuilder();
                    v2_1.append("handleAiWhatsAppPrivateSendMessage--111");
                    v2_1.append(v0_4);
                    v2_1.append("---");
                    v2_1.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                    v2_1.append("----keyFlag--");
                    v2_1.append(v10_9);
                    com.yunke.util.j.c("MqttHelper", v2_1.toString());
                    this.m(p9, v4, p11, v6, 5);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p12, Boolean.TRUE)) {
                        this.o();
                    }
                } else {
                    return;
                }
            }
        }
        return;
    }

    public final void e(android.content.Context p38, String p39, String p40, Boolean p41)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "mContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "type");
        Boolean v1_4 = ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) new com.google.gson.Gson().fromJson(p39, new com.yunke.helper.autoTask.MessageReplyUtil$handleAiQWPrivateSendMessage$entity$1().getType()));
        if (v1_4 != null) {
            if (v1_4.getText().length() != 0) {
                String v4_4 = com.yunke.helper.script.Script.a.o();
                com.yunke.repository.db.table.AggregateChatModel v6_1 = new StringBuilder();
                v6_1.append("handleAiPrivateSendMessage--111");
                v6_1.append(v4_4);
                v6_1.append("---");
                v6_1.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                com.yunke.util.j.c("MqttHelper", v6_1.toString());
                String v4_8 = com.yunke.login.l0.C().userId;
                if (v4_8 == null) {
                    v4_8 = "";
                }
                com.yunke.repository.db.table.AggregateChatModel v6_2 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "mContext");
                com.yunke.repository.db.AppDB.Companion.get(v6_2).getMessageReplyDao().delete(v1_4.getMsgId(), v4_8);
                java.util.List v3_5 = ((java.util.List) com.blankj.utilcode.util.k0.i(v1_4.getText(), com.blankj.utilcode.util.k0.n(com.yunke.repository.db.model.MsgContent)));
                if (v3_5 != null) {
                    com.yunke.repository.db.table.AggregateChatModel v6_4 = new com.yunke.repository.db.table.AggregateChatModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268435455, 0);
                    v6_4.setUserId(v4_8);
                    v6_4.setPushType(p40);
                    v6_4.setWechatType(Integer.valueOf(2));
                    v6_4.setFriendType(Integer.valueOf(3));
                    v6_4.setId(v1_4.getLogId());
                    v6_4.setLogId(v1_4.getLogId());
                    v6_4.setMsgId(v1_4.getMsgId());
                    v6_4.setCusNickName(v1_4.getThirdFriendNickName());
                    v6_4.setCusWxId(v1_4.getThirdFriendId());
                    v6_4.setUserWxId(v1_4.getThirdUserId());
                    v6_4.setUserWxName(v1_4.getThirdUserNickName());
                    v6_4.setCusRemark(v1_4.getThirdFriendNickName());
                    v6_4.setQuoteMessageNickName(v1_4.getQuoteMessageNickName());
                    v6_4.setQuoteMessageCompanyNickName(v1_4.getQuoteMessageCompanyNickName());
                    v6_4.setQuoteInfo(v1_4.getQuoteInfo());
                    v6_4.setSendName(v1_4.getSendName());
                    v6_4.setSendCompanyName(v1_4.getSendCompanyName());
                    v6_4.setMsgContentList(v3_5);
                    v6_4.setOnlyAuto(-1);
                    v6_4.setUpdateTime(new java.util.Date());
                    void v5 = com.yunke.helper.autoTask.MessageReplyUtil.a.q(p38, v6_4);
                }
                com.yunke.util.j.a("handleAiTiktokPrivateSendMessage===", v1_4.getText());
                com.yunke.util.j.a("handleAiTiktokPrivateSendMessage===", String.valueOf(((java.util.List) com.blankj.utilcode.util.k0.i(v1_4.getText(), com.blankj.utilcode.util.k0.n(com.yunke.helper.entity.PrivateSendMessageMqttItemEntity))).size()));
                if (kotlin.jvm.internal.Intrinsics.areEqual(p41, Boolean.TRUE)) {
                    this.o();
                }
            } else {
                return;
            }
        }
        return;
    }

    public final void g(android.content.Context p38, String p39, String p40, Boolean p41)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "mContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "type");
        Boolean v1_2 = ((com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity) new com.google.gson.Gson().fromJson(p39, new com.yunke.helper.autoTask.MessageReplyUtil$handleAiTiktokPrivateSendMessage$entity$1().getType()));
        if (v1_2 != null) {
            if (v1_2.getText().length() != 0) {
                String v4_4 = com.yunke.helper.script.Script.a.o();
                com.yunke.repository.db.model.MsgContent v6_4 = new StringBuilder();
                v6_4.append("handleAiPrivateSendMessage--111");
                v6_4.append(v4_4);
                v6_4.append("---");
                v6_4.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                com.yunke.util.j.c("MqttHelper", v6_4.toString());
                String v4_8 = com.yunke.login.l0.C().userId;
                if (v4_8 == null) {
                    v4_8 = "";
                }
                if (!android.text.TextUtils.isEmpty(v1_2.getMsgId())) {
                    com.yunke.repository.db.model.MsgContent v6_5 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "mContext");
                    com.yunke.repository.db.AppDB.Companion.get(v6_5).getMessageReplyDao().delete(v1_2.getMsgId(), v4_8);
                }
                java.util.List v3_5 = ((java.util.List) com.blankj.utilcode.util.k0.i(v1_2.getText(), com.blankj.utilcode.util.k0.n(com.yunke.repository.db.model.MsgContent)));
                if (v3_5 != null) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p40, "message_reply_wechat")) {
                        void v5_14 = v3_5.iterator();
                        while (v5_14.hasNext()) {
                            com.yunke.repository.db.model.MsgContent v6_2 = ((com.yunke.repository.db.model.MsgContent) v5_14.next());
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_2.getAnswerType(), "49")) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_2.getAnswerType(), "43")) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_2.getAnswerType(), "34")) {
                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v6_2.getAnswerType(), "51")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v6_2.getAnswerType(), "47"))) {
                                            if ((kotlin.jvm.internal.Intrinsics.areEqual(v6_2.getAnswerType(), "3")) && (!com.yunke.helper.autoTask.MessageReplyUtil.a.n(v6_2.getFile_url()))) {
                                                v6_2.setAnswerType("2");
                                            }
                                        } else {
                                            v6_2.setAnswerType("1");
                                        }
                                    } else {
                                        v6_2.setAnswerType("6");
                                    }
                                } else {
                                    v6_2.setAnswerType("3");
                                }
                            } else {
                                v6_2.setAnswerType("5");
                            }
                        }
                    }
                    com.yunke.repository.db.model.MsgContent v6_0 = new com.yunke.repository.db.table.AggregateChatModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268435455, 0);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p40, "message_reply_wechat_video")) {
                        v6_0.setWechatType(Integer.valueOf(4));
                    }
                    v6_0.setUserId(v4_8);
                    v6_0.setPushType(p40);
                    v6_0.setId(v1_2.getLogId());
                    v6_0.setLogId(v1_2.getLogId());
                    v6_0.setMsgId(v1_2.getMsgId());
                    v6_0.setCusNickName(v1_2.getThirdFriendNickName());
                    v6_0.setCusWxId(v1_2.getThirdFriendId());
                    v6_0.setCusWxAlias(v1_2.getThirdFriendId());
                    v6_0.setUserWxId(v1_2.getThirdUserId());
                    v6_0.setUserWxAlias(v1_2.getThirdUserId());
                    v6_0.setUserWxName(v1_2.getThirdUserNickName());
                    v6_0.setQuoteMessageNickName(v1_2.getQuoteMessageNickName());
                    v6_0.setQuoteMessageCompanyNickName(v1_2.getQuoteMessageCompanyNickName());
                    v6_0.setQuoteInfo(v1_2.getQuoteInfo());
                    v6_0.setSendName(v1_2.getSendName());
                    v6_0.setSendCompanyName(v1_2.getSendCompanyName());
                    v6_0.setMsgContentList(v3_5);
                    v6_0.setOnlyAuto(-1);
                    v6_0.setUpdateTime(new java.util.Date());
                    void v5 = com.yunke.helper.autoTask.MessageReplyUtil.a.q(p38, v6_0);
                }
                com.yunke.util.j.a("handleAiTiktokPrivateSendMessage===", v1_2.getText());
                com.yunke.util.j.a("handleAiTiktokPrivateSendMessage===", String.valueOf(((java.util.List) com.blankj.utilcode.util.k0.i(v1_2.getText(), com.blankj.utilcode.util.k0.n(com.yunke.helper.entity.PrivateSendMessageMqttItemEntity))).size()));
                if (kotlin.jvm.internal.Intrinsics.areEqual(p41, Boolean.TRUE)) {
                    this.o();
                }
            } else {
                return;
            }
        }
        return;
    }

    public final void i(android.content.Context p9, String p10, String p11, Boolean p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "mContext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "type");
        if (this.s(p9, p10, p11)) {
            com.yunke.common.net.entity.PrivateSendMessageMqttAllEntity v4 = this.p(p10);
            if (v4 != null) {
                if (v4.getText().length() != 0) {
                    String v10_4 = com.yunke.helper.script.Script.a.o();
                    void v2_1 = new StringBuilder();
                    v2_1.append("handleAiWhatsAppPrivateSendMessage--111");
                    v2_1.append(v10_4);
                    v2_1.append("---");
                    v2_1.append(com.yunke.helper.task.TaskId.get().mCurrentId);
                    com.yunke.util.j.c("MqttHelper", v2_1.toString());
                    String v10_8 = com.yunke.login.l0.C().userId;
                    if (v10_8 == null) {
                        v10_8 = "";
                    }
                    String v6 = v10_8;
                    android.app.Application v1_5 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "mContext");
                    com.yunke.repository.db.AppDB.Companion.get(v1_5).getMessageReplyDao().delete(v4.getMsgId(), v6);
                    this.m(p9, v4, p11, v6, 3);
                    com.yunke.util.j.a("handleAiTiktokPrivateSendMessage===", v4.getText());
                    com.yunke.util.j.a("handleAiTiktokPrivateSendMessage===", String.valueOf(((java.util.List) com.blankj.utilcode.util.k0.i(v4.getText(), com.blankj.utilcode.util.k0.n(com.yunke.helper.entity.PrivateSendMessageMqttItemEntity))).size()));
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p12, Boolean.TRUE)) {
                        this.o();
                    }
                } else {
                    return;
                }
            }
        }
        return;
    }

    public final boolean n(String p9)
    {
        if ((p9) && (p9.length() != 0)) {
            boolean v9_1 = kotlin.text.StringsKt.substringAfterLast(p9, 46, "").toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String v3 = "mov";
            String v5 = "mkv";
            return kotlin.collections.CollectionsKt.listOf(new String[] {"mp4", "flv"})).contains(v9_1);
        } else {
            return 0;
        }
    }

    public final boolean o()
    {
        if ((System.currentTimeMillis() - com.yunke.helper.autoTask.MessageReplyUtil.b) >= 20000) {
            com.yunke.helper.autoTask.MessageReplyUtil.b = System.currentTimeMillis();
            String v0_1 = com.yunke.helper.script.Script.a;
            if ((!v0_1.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                android.app.Application v2_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
                if (!android.text.TextUtils.isEmpty(v2_5)) {
                    android.app.Application v2_7 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v2_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
                    if (v2_7 == null) {
                        com.yunke.util.j.a("MqttHelper", "没有启动托管");
                    } else {
                        if ((v2_7.g() != null) && (com.yunke.helper.UiApp.mContext != null)) {
                            Class v4_3 = v2_7.g();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_3);
                            if (v4_3.booleanValue()) {
                                android.app.Application v2_9 = v2_7.f();
                                if ((v2_9 == null) || (com.yunke.common.utils.e.u(v2_9.getWorkStart(), v2_9.getWorkEnd()))) {
                                    com.yunke.util.j.a("MqttHelper", "启动托管");
                                    com.yunke.util.TaskAutoManager.a.v(0);
                                    v0_1.t().set(0);
                                    android.content.Intent v1_2 = new android.content.Intent();
                                    v1_2.putExtra("type", "startTask");
                                    v1_2.putExtra("isFromMqtt", 1);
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
}
