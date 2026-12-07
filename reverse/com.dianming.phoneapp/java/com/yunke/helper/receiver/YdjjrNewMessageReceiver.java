package com.yunke.helper.receiver;
public final class YdjjrNewMessageReceiver extends android.content.BroadcastReceiver {
    public static final int a;

    static YdjjrNewMessageReceiver()
    {
        return;
    }

    public YdjjrNewMessageReceiver()
    {
        return;
    }

    private final String a(long p4)
    {
        try {
            String v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date(p4));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "{\n            val sdf = …ate(timestamp))\n        }");
            return v0_2;
        } catch (Exception) {
            return String.valueOf(p4);
        }
    }

    private final com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel b(String p21, String p22, String p23, String p24, String p25)
    {
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_1 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
        v0_1.setType("message_reply_ajkm");
        v0_1.setThirdUserId(p21);
        v0_1.setThirdUserNickName("移动经纪人");
        v0_1.setThirdFriendId(p23);
        v0_1.setThirdFriendNickName(p22);
        java.util.List v1_7 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
        v1_7.setType("1");
        v1_7.setContent(p24);
        v1_7.setTime(p25);
        v1_7.setRole("friend");
        v0_1.setUnreads(kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel[] {v1_7})));
        return v0_1;
    }

    private final boolean e(long p3)
    {
        if ((System.currentTimeMillis() - p3) <= 10000) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void f(String p11, String p12, String p13, int p14, String p15, long p16)
    {
        String v2 = com.yunke.login.l0.C().userId;
        long v0_7 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.p0();
        if ((v0_7 != 0) && (v0_7.contains("ajk"))) {
            if (!this.e(p16)) {
                long v0_4 = new StringBuilder();
                v0_4.append(p13);
                v0_4.append("&&");
                v0_4.append(p14);
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, kotlin.collections.CollectionsKt.mutableListOf(new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel[] {this.b(p11, p12, v0_4.toString(), p15, String.valueOf(p16))})), 0, 2, 0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "loginUserId");
                com.yunke.helper.autoTask.HistoryUploadManager.f(com.yunke.helper.autoTask.HistoryUploadManager.a, v2, "message_reply_ajkm", 0, 4, 0);
                return;
            } else {
                com.yunke.util.j.c("YdjjrNewMessageReceiver", "消息时间超过十秒钟存入数据库");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "loginUserId");
                this.c(v2, p11, p12, p13, p14, p15, p16);
                return;
            }
        } else {
            com.yunke.util.j.c("YdjjrNewMessageReceiver", "---当前没有开启托管，消息直接插入数据库---");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "loginUserId");
            this.c(v2, p11, p12, p13, p14, p15, p16);
            return;
        }
    }

    public final void c(String p13, String p14, String p15, String p16, int p17, String p18, long p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "loginUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "receiverId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "senderName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "senderId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "message");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.receiver.YdjjrNewMessageReceiver$a(this, p13, p14, p16, p17, p15, p18, p19, 0), 3, 0);
        return;
    }

    public final Object d(com.yunke.repository.db.table.AiAnalysisHistoryChatsModel p4, kotlin.coroutines.Continuation p5)
    {
        kotlin.Unit v4_2 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.receiver.YdjjrNewMessageReceiver$b(p4, 0), p5);
        if (v4_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v4_2;
        }
    }

    public void onReceive(android.content.Context p21, android.content.Intent p22)
    {
        com.yunke.util.j.c("YdjjrNewMessageReceiver", "----onReceive----YdjjrNewMessageReceiver");
        if (p22 != null) {
            String v2_28 = p22.getAction();
            String v3_14 = new StringBuilder();
            v3_14.append("YdjjrNewMessageReceiver---收到广播: action = ");
            v3_14.append(v2_28);
            com.yunke.util.j.c("YdjjrNewMessageReceiver", v3_14.toString());
            com.yunke.common.utils.b0.p("key_ydjjr_flag", 1);
            String v2_15 = com.yunke.helper.script.Script.a;
            if ((!v2_15.o()) || (!kotlin.jvm.internal.Intrinsics.areEqual(v2_15.n(), "移动经纪人获取私信"))) {
                String v5_3;
                String v2_24 = p22.getStringExtra("message_text");
                if (v2_24 != null) {
                    v5_3 = v2_24;
                } else {
                    v5_3 = "";
                }
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "it.getStringExtra(\"message_text\") ?: \"\"");
                String v2_27 = p22.getStringExtra("message_type");
                if (v2_27 == null) {
                    v2_27 = "";
                }
                String v9;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_27, "it.getStringExtra(\"message_type\") ?: \"\"");
                void v4_8 = p22.getStringExtra("msg_card_content");
                if (v4_8 != 0) {
                    v9 = v4_8;
                } else {
                    v9 = "";
                }
                String v10;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9, "it.getStringExtra(\"msg_card_content\") ?: \"\"");
                void v4_11 = p22.getStringExtra("msg_card_title");
                if (v4_11 != 0) {
                    v10 = v4_11;
                } else {
                    v10 = "";
                }
                String v11;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10, "it.getStringExtra(\"msg_card_title\") ?: \"\"");
                void v4_14 = p22.getStringExtra("msg_card_price");
                if (v4_14 != 0) {
                    v11 = v4_14;
                } else {
                    v11 = "";
                }
                String v12;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11, "it.getStringExtra(\"msg_card_price\") ?: \"\"");
                void v4_17 = p22.getStringExtra("msg_message_type");
                if (v4_17 != 0) {
                    v12 = v4_17;
                } else {
                    v12 = "";
                }
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12, "it.getStringExtra(\"msg_message_type\") ?: \"\"");
                void v4_20 = this.a(p22.getLongExtra("timestamp", 0));
                long v6_1 = p22.getLongExtra("update_time", 0);
                String v13_2 = this.a(v6_1);
                String v14_1 = p22.getStringExtra("sender_user_id");
                if (v14_1 == null) {
                    v14_1 = "";
                }
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_1, "it.getStringExtra(\"sender_user_id\") ?: \"\"");
                String v15_2 = p22.getStringExtra("user_getNameSpell");
                if (v15_2 == null) {
                    v15_2 = "";
                }
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_2, "it.getStringExtra(\"user_getNameSpell\") ?: \"\"");
                String v0_3 = p22.getIntExtra("sender_user_source", 0);
                String v3_2 = p22.getStringExtra("receiver_user_id");
                if (v3_2 == null) {
                    v3_2 = "";
                }
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "it.getStringExtra(\"receiver_user_id\") ?: \"\"");
                String v17 = v3_2;
                int v16 = p22.getIntExtra("receiver_user_source", 0);
                boolean v18 = p22.getBooleanExtra("user_isAttention", 0);
                boolean v19 = p22.getBooleanExtra("user_isStar", 0);
                String v1_1 = p22.getBooleanExtra("user_isBlacked", 0);
                String v3_5 = new StringBuilder();
                v3_5.append("\n                收到新消息:\n                内容: ");
                v3_5.append(v5_3);
                v3_5.append("\n                类型: ");
                v3_5.append(v2_27);
                v3_5.append("\n                当前消息类型: ");
                v3_5.append(v12);
                v3_5.append("\n                时间: ");
                v3_5.append(v4_20);
                v3_5.append("\n                发送时间: ");
                v3_5.append(v6_1);
                v3_5.append("  formatUpdateTimes：");
                v3_5.append(v13_2);
                v3_5.append("\n                卡片信息：\"");
                v3_5.append(v10);
                v3_5.append(v9);
                v3_5.append(v11);
                v3_5.append("\"\n                发送者: ");
                v3_5.append(v14_1);
                v3_5.append(" (来源: ");
                v3_5.append(v0_3);
                v3_5.append(") 姓名：");
                v3_5.append(v15_2);
                v3_5.append("\n                接收者: ");
                void v4_3 = v17;
                v3_5.append(v4_3);
                v3_5.append(" (来源: ");
                v3_5.append(v16);
                v3_5.append(")\n                用户状态: 关注(");
                v3_5.append(v18);
                v3_5.append("), 星标(");
                v3_5.append(v19);
                v3_5.append("), 拉黑(");
                v3_5.append(v1_1);
                v3_5.append(")\n            ");
                com.yunke.util.j.c("YdjjrNewMessageReceiver", kotlin.text.StringsKt.trimIndent(v3_5.toString()));
                String v1_6 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.p0();
                String v2_17 = new StringBuilder();
                v2_17.append("---准备校验类型---");
                v2_17.append(v1_6);
                com.yunke.util.j.c("YdjjrNewMessageReceiver", v2_17.toString());
                if ((v14_1.length() > 0) && ((v12.length() > 0) && (v5_3.length() > 0))) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v12, "text")) {
                        String v1_13 = v4_3;
                        String v3_9 = v14_1;
                        String v2_19 = v15_2;
                        void v4_4 = v0_3;
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v12, "link_card")) {
                            String v0_7 = new StringBuilder();
                            v0_7.append("当前消息类型是 ");
                            v0_7.append(v12);
                            v0_7.append(" 不处理");
                            com.yunke.util.j.c("YdjjrNewMessageReceiver", v0_7.toString());
                        } else {
                            String v0_10 = new StringBuilder();
                            v0_10.append("卡片：");
                            v0_10.append(v10);
                            v0_10.append("，");
                            v0_10.append(v9);
                            v0_10.append("，");
                            v0_10.append(v11);
                            this.f(v1_13, v2_19, v3_9, v4_4, v0_10.toString(), v6_1);
                            return;
                        }
                    } else {
                        this.f(v4_3, v15_2, v14_1, v0_3, v5_3, v6_1);
                        return;
                    }
                }
                return;
            } else {
                com.yunke.util.j.c("YdjjrNewMessageReceiver", "当前正在执行获取私信，不去处理消息类型");
                return;
            }
        } else {
            return;
        }
    }
}
