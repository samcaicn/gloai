package com.yunke.helper.newScript.wechat;
final class WakeUpSendMessageScript$f extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$f a;

    static WakeUpSendMessageScript$f()
    {
        com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$f.a = new com.yunke.helper.newScript.wechat.WakeUpSendMessageScript$f();
        return;
    }

    WakeUpSendMessageScript$f()
    {
        super(3);
        return;
    }

    public final String a(com.yunke.common.net.entity.WakeupCusEntity p3, int p4, Integer p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "customer");
        String v3_2 = p3.getCusWxNickName();
        if (v3_2 == null) {
            v3_2 = "未知";
        }
        if (p5 == null) {
            String v4_5 = (p4 + 1);
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("处理第 ");
            v5_2.append(v4_5);
            v5_2.append(" 个客户: ");
            v5_2.append(v3_2);
            return v5_2.toString();
        } else {
            String v4_2 = (p4 + 1);
            String v0_3 = new StringBuilder();
            v0_3.append("处理客户 ");
            v0_3.append(v4_2);
            v0_3.append("/");
            v0_3.append(p5);
            v0_3.append(": ");
            v0_3.append(v3_2);
            return v0_3.toString();
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.a(((com.yunke.common.net.entity.WakeupCusEntity) p1), ((Number) p2).intValue(), ((Integer) p3));
    }
}
