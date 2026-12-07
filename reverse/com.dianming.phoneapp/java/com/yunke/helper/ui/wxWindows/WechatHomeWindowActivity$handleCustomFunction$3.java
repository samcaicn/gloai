package com.yunke.helper.ui.wxWindows;
final class WechatHomeWindowActivity$handleCustomFunction$3 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity b;
    final synthetic com.yunke.common.net.entity.WindowFunctionAllEntity c;

    WechatHomeWindowActivity$handleCustomFunction$3(com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity p1, com.yunke.common.net.entity.WindowFunctionAllEntity p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$handleCustomFunction$3(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity$handleCustomFunction$3) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.friendinfo.GetFriendInfoScript v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p8);
            IllegalStateException v8_5 = com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.O(this.b);
            int v3_1 = com.yunke.helper.ui.wxWindows.WechatHomeWindowActivity.P(this.b);
            String v4_1 = this.c.getJumpUrl();
            String v5_1 = this.c.getVariables();
            this.a = 1;
            IllegalStateException v8_1 = com.yunke.helper.script.friendinfo.GetFriendInfoScript.a.a(v8_5, v3_1, v4_1, v5_1, this);
            if (v8_1 != v0_0) {
                return v8_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p8);
                return p8;
            }
        }
    }
}
