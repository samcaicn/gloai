package com.yunke.helper.newScript.wechat;
final class WechatAddGroupScript$u extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.newScript.wechat.WechatAddGroupScript a;

    WechatAddGroupScript$u(com.yunke.helper.newScript.wechat.WechatAddGroupScript p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(com.yunke.common.net.entity.GroupFriendsEntity p3, boolean p4)
    {
        int v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "friend");
        java.util.List v0_2 = com.yunke.helper.newScript.wechat.WechatAddGroupScript.W(this.a);
        if (p4 == 0) {
            v4_1 = 2;
        } else {
            v4_1 = 1;
        }
        v0_2.add(com.yunke.helper.newScript.wechat.WechatAddGroupScript.O(this.a, p3, v4_1));
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((com.yunke.common.net.entity.GroupFriendsEntity) p1), ((Boolean) p2).booleanValue());
        return kotlin.Unit.INSTANCE;
    }
}
