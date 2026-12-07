package com.yunke.helper.newScript.wechat;
final class WechatGroupSettingsScript$o extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.newScript.wechat.WechatGroupSettingsScript a;

    WechatGroupSettingsScript$o(com.yunke.helper.newScript.wechat.WechatGroupSettingsScript p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(com.yunke.common.net.entity.GroupFriendsEntity p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "friend");
        java.util.Map v0_2 = com.yunke.helper.newScript.wechat.WechatGroupSettingsScript.U(this.a);
        String v2_1 = p2.getNickname();
        if (v2_1 == null) {
            v2_1 = "";
        }
        v0_2.put(v2_1, Boolean.valueOf(p3));
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((com.yunke.common.net.entity.GroupFriendsEntity) p1), ((Boolean) p2).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
