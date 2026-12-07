package com.yunke.helper.ui.wxMessageReceiver;
public final class WxMessageReceiver extends android.content.BroadcastReceiver {
    public static final com.yunke.helper.ui.wxMessageReceiver.WxMessageReceiver$Companion a = None;
    public static final int b = 0;
    private static final String c = "WxMessageReceiver";
    private static final String d = "com.android.link.mm.newMessage";

    static WxMessageReceiver()
    {
        com.yunke.helper.ui.wxMessageReceiver.WxMessageReceiver.a = new com.yunke.helper.ui.wxMessageReceiver.WxMessageReceiver$Companion(0);
        return;
    }

    public WxMessageReceiver()
    {
        return;
    }

    private final void a(com.yunke.helper.ui.wxMessageReceiver.WxMessage p2)
    {
        com.yunke.helper.ui.wxMessageReceiver.WxMessageDispatcher.a.n(p2);
        return;
    }

    private final void b(android.content.Intent p5)
    {
        String v5_1 = com.yunke.helper.ui.wxMessageReceiver.WxMessageExtKt.toWxMessage(p5);
        if (v5_1 != null) {
            if (com.yunke.helper.autoTask.AiGetAppSettingUtil.a.D()) {
                this.c(v5_1);
                if ((v5_1.Q().length() != 0) && ((v5_1.N().length() != 0) && (v5_1.B().length() != 0))) {
                    this.a(v5_1);
                    return;
                } else {
                    int v1_6 = v5_1.Q();
                    String v5_2 = v5_1.N();
                    StringBuilder v2_1 = new StringBuilder();
                    v2_1.append("消息字段不完整，跳过: wxid=");
                    v2_1.append(v1_6);
                    v2_1.append(", talker=");
                    v2_1.append(v5_2);
                    com.yunke.util.j.a("WxMessageReceiver", v2_1.toString());
                    return;
                }
            } else {
                com.yunke.util.j.a("WxMessageReceiver", "当前未开启快速收发或者微信平台");
                return;
            }
        } else {
            com.yunke.util.j.a("WxMessageReceiver", "消息解析失败，跳过处理");
            return;
        }
    }

    private final void c(com.yunke.helper.ui.wxMessageReceiver.WxMessage p8)
    {
        StringBuilder v0_1 = new StringBuilder();
        String v1_5 = p8.Q();
        String v2_19 = new StringBuilder();
        v2_19.append("收到消息: wxid=");
        v2_19.append(v1_5);
        v0_1.append(v2_19.toString());
        String v1_2 = p8.M();
        String v2_6 = new StringBuilder();
        v2_6.append(", svrid=");
        v2_6.append(v1_2);
        v0_1.append(v2_6.toString());
        String v1_4 = p8.N();
        String v2_13 = new StringBuilder();
        v2_13.append(", talker=");
        v2_13.append(v1_4);
        v0_1.append(v2_13.toString());
        String v1_7 = p8.B();
        String v2_15 = new StringBuilder();
        v2_15.append(", content=");
        v2_15.append(v1_7);
        v0_1.append(v2_15.toString());
        String v1_9 = p8.X();
        String v2_18 = new StringBuilder();
        v2_18.append(", isSend=");
        v2_18.append(v1_9);
        v0_1.append(v2_18.toString());
        String v1_11 = p8.C();
        String v2_21 = new StringBuilder();
        v2_21.append(", createTime=");
        v2_21.append(v1_11);
        v0_1.append(v2_21.toString());
        StringBuilder v0_21 = v0_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_21, "StringBuilder().apply(builderAction).toString()");
        String v2_23 = new StringBuilder();
        long v3_15 = p8.S();
        String v4_6 = new StringBuilder();
        v4_6.append("isAtMe=");
        v4_6.append(v3_15);
        v2_23.append(v4_6.toString());
        long v3_17 = p8.R();
        String v4_8 = new StringBuilder();
        v4_8.append(", isAtAll=");
        v4_8.append(v3_17);
        v2_23.append(v4_8.toString());
        long v3_19 = p8.O();
        String v4_10 = new StringBuilder();
        v4_10.append(", 群名称=");
        v4_10.append(v3_19);
        v2_23.append(v4_10.toString());
        long v3_21 = p8.K();
        String v4_1 = new StringBuilder();
        v4_1.append(", 群成员名称=");
        v4_1.append(v3_21);
        v2_23.append(v4_1.toString());
        long v3_1 = p8.A();
        String v4_3 = new StringBuilder();
        v4_3.append(", atUserList=");
        v4_3.append(v3_1);
        v2_23.append(v4_3.toString());
        String v2_0 = v2_23.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "StringBuilder().apply(builderAction).toString()");
        com.yunke.util.j.a("WxMessageReceiver", v0_21);
        com.yunke.util.j.a("WxMessageReceiver", v2_0);
        if (p8.F().length() > 0) {
            StringBuilder v0_5 = p8.F().length();
            String v2_2 = new StringBuilder();
            v2_2.append("imageData长度=");
            v2_2.append(v0_5);
            com.yunke.util.j.a("WxMessageReceiver", v2_2.toString());
        }
        String v8_1 = p8.J();
        if (v8_1 != null) {
            StringBuilder v0_7 = v8_1.v();
            String v2_5 = new StringBuilder();
            v2_5.append("引用消息 - 本次消息: ");
            v2_5.append(v0_7);
            com.yunke.util.j.a("WxMessageReceiver", v2_5.toString());
            StringBuilder v0_9 = v8_1.l();
            String v2_8 = new StringBuilder();
            v2_8.append("引用消息 - 被引用内容: ");
            v2_8.append(v0_9);
            com.yunke.util.j.a("WxMessageReceiver", v2_8.toString());
            StringBuilder v0_11 = v8_1.q();
            String v2_9 = v8_1.r();
            long v3_8 = new StringBuilder();
            v3_8.append("引用消息 - 被引用发送者: ");
            v3_8.append(v0_11);
            v3_8.append(" (");
            v3_8.append(v2_9);
            v3_8.append(")");
            com.yunke.util.j.a("WxMessageReceiver", v3_8.toString());
            StringBuilder v0_15 = v8_1.s();
            String v2_10 = v8_1.u();
            long v3_9 = v8_1.p();
            StringBuilder v5_3 = new StringBuilder();
            v5_3.append("引用消息 - 被引用消息ID: ");
            v5_3.append(v0_15);
            v5_3.append(", 类型: ");
            v5_3.append(v2_10);
            v5_3.append(", 时间: ");
            v5_3.append(v3_9);
            com.yunke.util.j.a("WxMessageReceiver", v5_3.toString());
            String v8_2 = v8_1.n();
            StringBuilder v0_20 = new StringBuilder();
            v0_20.append("引用消息 - 被引用聊天对象wxid: ");
            v0_20.append(v8_2);
            com.yunke.util.j.a("WxMessageReceiver", v0_20.toString());
        }
        return;
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        if (p3 != null) {
            try {
                boolean v2_3 = p3.getAction();
            } catch (boolean v2_0) {
                boolean v2_1 = v2_0.getMessage();
                String v3_2 = new StringBuilder();
                v3_2.append("获取内容异常: ");
                v3_2.append(v2_1);
                com.yunke.util.j.a("WxMessageReceiver", v3_2.toString());
            }
            if (v2_3) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(v2_3, "com.android.link.mm.newMessage")) {
                    this.b(p3);
                    return;
                } else {
                }
            } else {
            }
        }
        return;
    }
}
