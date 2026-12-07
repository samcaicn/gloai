package com.yunke.helper.script.wechat;
final class WechatMassTextingScript$q0 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.script.wechat.WechatMassTextingScript a;

    WechatMassTextingScript$q0(com.yunke.helper.script.wechat.WechatMassTextingScript p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final CharSequence invoke(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        String v0_4 = ((String) com.yunke.helper.script.wechat.WechatMassTextingScript.l0(this.a).get(p3));
        if (v0_4 == null) {
            v0_4 = "未知原因";
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p3);
        v1_1.append("(");
        v1_1.append(v0_4);
        v1_1.append(")");
        return v1_1.toString();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((String) p1));
    }
}
