package com.yunke.helper.script.wechat;
final class WechatGetFriendInfoScript$f extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;
    final synthetic com.yunke.common.net.entity.WindowWebVariables d;

    WechatGetFriendInfoScript$f(String p1, String p2, com.yunke.common.net.entity.WindowWebVariables p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.script.wechat.WechatGetFriendInfoScript$f(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript$f) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p6);
            String v0_1 = new android.content.Intent();
            Class v2_0 = this.c;
            com.yunke.common.net.entity.WindowWebVariables v3 = this.d;
            v0_1.putExtra("url", this.b);
            v0_1.putExtra("variables", v2_0);
            v0_1.putExtra("WindowWebVariables", v3);
            v0_1.addFlags(268435456);
            v0_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.web.WindowWebActivity);
            com.yunke.helper.UiApp.mContext.startActivity(v0_1);
            return kotlin.Unit.INSTANCE;
        }
    }
}
