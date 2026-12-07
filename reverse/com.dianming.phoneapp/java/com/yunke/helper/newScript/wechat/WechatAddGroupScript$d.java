package com.yunke.helper.newScript.wechat;
final class WechatAddGroupScript$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3 {
    int a;
    synthetic Object b;
    synthetic Object c;
    final synthetic com.yunke.helper.newScript.wechat.WechatAddGroupScript d;

    WechatAddGroupScript$d(com.yunke.helper.newScript.wechat.WechatAddGroupScript p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(3, p2);
        return;
    }

    public final Object a(com.yunke.common.net.entity.GroupFriendsEntity p3, String p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.newScript.wechat.WechatAddGroupScript$d v0_1 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$d(this.d, p5);
        v0_1.b = p3;
        v0_1.c = p4;
        return v0_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.a(((com.yunke.common.net.entity.GroupFriendsEntity) p1), ((String) p2), ((kotlin.coroutines.Continuation) p3));
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            IllegalStateException v4_6 = ((com.yunke.common.net.entity.GroupFriendsEntity) this.b);
            String v0_2 = ((String) this.c);
            com.yunke.helper.newScript.wechat.WechatAddGroupScript.h0(this.d, 1);
            com.yunke.helper.newScript.wechat.WechatAddGroupScript.W(this.d).add(com.yunke.helper.newScript.wechat.WechatAddGroupScript.a0(this.d, v4_6, v0_2));
            return kotlin.Unit.INSTANCE;
        }
    }
}
