package com.yunke.helper.ui.wxWindows;
final class WechatLastMessageResultActivity$onClick$1$success$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity b;

    WechatLastMessageResultActivity$onClick$1$success$1(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$onClick$1$success$1(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$onClick$1$success$1) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.ResultKt.throwOnFailure(p5);
            java.util.List v1_1 = com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity.M(this.b);
            if (v1_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v1_1 = 0;
            }
            java.util.List v1_2 = v1_1.getData();
            int v3_1 = com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity.N(this.b);
            this.a = 1;
            Object v5_1 = com.yunke.helper.script.wechat.WechatLastMessageScript.a.N0(v1_2, v3_1, this);
            if (v5_1 != v0_0) {
                return v5_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_3 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p5);
                return p5;
            }
        }
    }
}
