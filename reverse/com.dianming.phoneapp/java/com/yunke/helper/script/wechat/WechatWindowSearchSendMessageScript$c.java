package com.yunke.helper.script.wechat;
final class WechatWindowSearchSendMessageScript$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic boolean b;
    final synthetic String c;
    final synthetic int d;

    WechatWindowSearchSendMessageScript$c(boolean p1, String p2, int p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$c(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_2 = this.a;
        if (v1_2 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
            if ((!this.b) || (this.c.length() <= 0)) {
                if (com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.b() == this.d) {
                    com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.f(this.d);
                    return kotlin.Unit.INSTANCE;
                } else {
                    com.yunke.helper.util.g.S(com.yunke.helper.UiApp.mContext);
                }
            } else {
                int v1_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
                com.yunke.helper.script.util.WechatScriptUtil.a.R(v1_1, "", this.c);
            }
            int v1_3 = this.d;
            this.a = 1;
            if (com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.y("微信", v1_3, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        com.yunke.helper.script.wechat.WechatWindowSearchSendMessageScript.f(this.d);
        return kotlin.Unit.INSTANCE;
    }
}
