package com.yunke.helper.script.sendprivatemsg;
public final class SendChatRoomPrivateMsgUtil {
    public static final com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil a;
    private static final String b;
    private static final boolean c;
    public static final int d;

    static SendChatRoomPrivateMsgUtil()
    {
        com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil.a = new com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil();
        com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil.b = "1024";
        return;
    }

    private SendChatRoomPrivateMsgUtil()
    {
        return;
    }

    private final java.util.List a(String p9)
    {
        String v9_3;
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        String v9_1 = kotlin.text.StringsKt.split$default(p9, new String[] {":"}), 0, 2, 2, 0);
        if (v9_1.size() <= 1) {
            v9_3 = kotlin.text.StringsKt.trim(p9).toString();
        } else {
            v9_3 = kotlin.text.StringsKt.trim(((String) v9_1.get(1))).toString();
        }
        String v1_3 = new StringBuilder();
        v1_3.append("messageContent after colon split===");
        v1_3.append(v9_3);
        com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v1_3.toString());
        String v9_8 = kotlin.text.Regex.findAll$default(new kotlin.text.Regex("@([a-zA-Z0-9\一-\龥_]+)"), v9_3, 0, 2, 0).iterator();
        while (v9_8.hasNext()) {
            String v1_10 = ((kotlin.text.MatchResult) v9_8.next());
            String v4_2 = v1_10.getValue();
            String v1_13 = ((String) v1_10.getGroupValues().get(1));
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("found mention: ");
            v5_2.append(v4_2);
            v5_2.append(", userName: ");
            v5_2.append(v1_13);
            com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v5_2.toString());
            v0_1.add(v4_2);
        }
        String v9_10 = new StringBuilder();
        v9_10.append("final mentionList: ");
        v9_10.append(v0_1);
        com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v9_10.toString());
        return v0_1;
    }

    private final String b(String p8)
    {
        String v8_2;
        String v8_9 = kotlin.text.StringsKt.split$default(p8, new String[] {":"}), 0, 2, 2, 0);
        if (v8_9.size() <= 1) {
            v8_2 = kotlin.text.StringsKt.trim(p8).toString();
        } else {
            v8_2 = kotlin.text.StringsKt.trim(((String) v8_9.get(1))).toString();
        }
        StringBuilder v2_3 = new StringBuilder();
        v2_3.append("@");
        v2_3.append(com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil.b);
        v2_3.append("\\s*");
        return kotlin.text.StringsKt.trim(new kotlin.text.Regex(v2_3.toString()).replace(v8_2, "")).toString();
    }

    private final String c(String p8)
    {
        String v8_6 = kotlin.text.StringsKt.split$default(p8, new String[] {":"}), 0, 2, 2, 0);
        if (v8_6.size() <= 1) {
            return "";
        } else {
            return kotlin.text.StringsKt.trim(((String) v8_6.get(0))).toString();
        }
    }

    private final void e(String p15, String p16, String p17, long p18, int p20, java.util.List p21)
    {
        String v7 = this.b(p17);
        com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", "收到@自己的消息:");
        int v1_10 = new StringBuilder();
        v1_10.append("微信ID: ");
        v1_10.append(p15);
        com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v1_10.toString());
        kotlinx.coroutines.CoroutineScope v15_5 = new StringBuilder();
        v15_5.append("发送者: ");
        v15_5.append(p16);
        com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v15_5.toString());
        kotlinx.coroutines.CoroutineScope v15_8 = new StringBuilder();
        v15_8.append("消息内容: ");
        v15_8.append(v7);
        com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v15_8.toString());
        kotlinx.coroutines.CoroutineScope v15_11 = new StringBuilder();
        v15_11.append("@用户列表: ");
        v15_11.append(p21);
        com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v15_11.toString());
        kotlinx.coroutines.CoroutineScope v15_14 = new StringBuilder();
        v15_14.append("创建时间: ");
        v15_14.append(p18);
        com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v15_14.toString());
        kotlinx.coroutines.CoroutineScope v15_17 = new StringBuilder();
        v15_17.append("是否发送: ");
        v15_17.append(p20);
        com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v15_17.toString());
        com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil$a v0_3 = new com.yunke.repository.db.table.WechatRoomMsgModel(0, 0, p16, "微小助发包群", this.c(p17), "", v7, "下午好，测试下", 0, System.currentTimeMillis(), 3, 0);
        int v1_11 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_11, "mContext");
        com.yunke.repository.db.AppDB.Companion.get(v1_11).getWechatRoomMsgDao().insertAppInstanceModel(v0_3);
        if ((!com.yunke.helper.script.Script.a.o()) && (!com.yunke.util.TaskAutoManager.a.k())) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil$a(0), 3, 0);
            return;
        } else {
            com.yunke.util.j.c(com.yunke.helper.ui.windows.Windows.a.t(), "当前任务进行中--不去获取内容---");
            return;
        }
    }

    private final boolean g(java.util.List p8)
    {
        String v1_1 = new StringBuilder();
        v1_1.append("myName===");
        v1_1.append(com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil.b);
        com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v1_1.toString());
        if ((p8 == null) || (!p8.isEmpty())) {
            java.util.Iterator v8_1 = p8.iterator();
            while (v8_1.hasNext()) {
                boolean v2_4 = ((String) v8_1.next()).substring(1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "this as java.lang.String).substring(startIndex)");
                String v4_1 = com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil.b;
                String v5_1 = new StringBuilder();
                v5_1.append("comparing mentionName: ");
                v5_1.append(v2_4);
                v5_1.append(" with myName: ");
                v5_1.append(v4_1);
                com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v5_1.toString());
                boolean v2_6 = kotlin.jvm.internal.Intrinsics.areEqual(v2_4, v4_1);
                String v4_3 = new StringBuilder();
                v4_3.append("isMatch: ");
                v4_3.append(v2_6);
                com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v4_3.toString());
                if (v2_6) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final boolean i(String p15)
    {
        String v15_2 = kotlin.text.StringsKt.trim(p15).toString();
        if (!kotlin.text.StringsKt.startsWith$default(v15_2, "<?xml", 0, 2, 0)) {
            if ((kotlin.text.StringsKt.contains$default(v15_2, "<", 0, 2, 0)) && (kotlin.text.StringsKt.contains$default(v15_2, ">", 0, 2, 0))) {
                String v7 = "<des";
                String v9 = "<type>";
                String v11 = "<html>";
                java.util.Iterator v0_5 = kotlin.collections.CollectionsKt.listOf(new String[] {"<msg>", "<div>"}));
                if ((v0_5 == null) || (!v0_5.isEmpty())) {
                    java.util.Iterator v0_6 = v0_5.iterator();
                    while (v0_6.hasNext()) {
                        if (kotlin.text.StringsKt.contains(v15_2, ((String) v0_6.next()), 1)) {
                            return 1;
                        }
                    }
                } else {
                    return 0;
                }
            }
            return 0;
        } else {
            return 1;
        }
    }

    public final String d()
    {
        return com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil.b;
    }

    public final boolean f()
    {
        return com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil.c;
    }

    public final boolean h()
    {
        return com.yunke.helper.script.sendprivatemsg.SendChatRoomPrivateMsgUtil.c;
    }

    public final void j(String p10, String p11, String p12, long p13, int p15, int p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "wxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "talker");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "contentStr");
        if ((this.f()) && (p15 == 0)) {
            String v4 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.r(p16, p12);
            boolean v12_2 = new StringBuilder();
            v12_2.append("content===");
            v12_2.append(v4);
            com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v12_2.toString());
            if (!this.i(v4)) {
                java.util.List v8 = this.a(v4);
                boolean v12_6 = new StringBuilder();
                v12_6.append("mentionList===");
                v12_6.append(v8);
                com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v12_6.toString());
                boolean v12_8 = this.g(v8);
                void v1_3 = new StringBuilder();
                v1_3.append("isMentionMe===");
                v1_3.append(v12_8);
                com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", v1_3.toString());
                if (v12_8) {
                    this.e(p10, p11, v4, p13, p15, v8);
                }
            } else {
                com.yunke.util.j.a("SendChatRoomPrivateMsgUtil", "忽略XML/HTML消息");
                return;
            }
        }
        return;
    }
}
