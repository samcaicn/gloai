package com.yunke.helper.script.wechat;
final class WechatMassTextingScript$z extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.script.wechat.WechatMassTextingScript a;

    WechatMassTextingScript$z(com.yunke.helper.script.wechat.WechatMassTextingScript p1)
    {
        this.a = p1;
        super(3);
        return;
    }

    public final String a(int p3, int p4, Integer p5)
    {
        int v4_2 = com.yunke.helper.script.wechat.WechatMassTextingScript.n0(this.a).size();
        int v5_2 = com.yunke.helper.script.wechat.WechatMassTextingScript.m0(this.a).size();
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("第 ");
        v0_1.append(p3);
        v0_1.append(" 批群发 (已处理 ");
        v0_1.append(v4_2);
        v0_1.append("/");
        v0_1.append(v5_2);
        v0_1.append(" 个标签)");
        return v0_1.toString();
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.a(((Number) p1).intValue(), ((Number) p2).intValue(), ((Integer) p3));
    }
}
