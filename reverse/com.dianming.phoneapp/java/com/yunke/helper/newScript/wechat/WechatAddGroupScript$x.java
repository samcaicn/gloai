package com.yunke.helper.newScript.wechat;
final class WechatAddGroupScript$x extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    synthetic Object b;
    final synthetic com.yunke.helper.newScript.wechat.WechatAddGroupScript c;
    final synthetic com.yunke.common.net.entity.GroupFriendsEntity d;

    WechatAddGroupScript$x(com.yunke.helper.newScript.wechat.WechatAddGroupScript p1, com.yunke.common.net.entity.GroupFriendsEntity p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final Object a(String p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.WechatAddGroupScript$x) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.newScript.wechat.WechatAddGroupScript$x v0_1 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$x(this.c, this.d, p5);
        v0_1.b = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((String) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            IllegalStateException v5_6 = ((String) this.b);
            String v0_2 = com.yunke.helper.newScript.wechat.WechatAddGroupScript.W(this.c);
            com.yunke.helper.newScript.wechat.WechatAddGroupScript v1 = this.c;
            com.yunke.common.net.entity.GroupFriendsEntity v2 = this.d;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "label");
            v0_2.add(com.yunke.helper.newScript.wechat.WechatAddGroupScript.a0(v1, v2, v5_6));
            return kotlin.Unit.INSTANCE;
        }
    }
}
