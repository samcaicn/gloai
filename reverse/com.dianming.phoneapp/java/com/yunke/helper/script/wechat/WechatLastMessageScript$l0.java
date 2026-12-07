package com.yunke.helper.script.wechat;
final class WechatLastMessageScript$l0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody c;
    final synthetic kotlin.Pair d;
    final synthetic int e;

    WechatLastMessageScript$l0(String p1, com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody p2, kotlin.Pair p3, int p4, kotlin.coroutines.Continuation p5)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p7, kotlin.coroutines.Continuation p8)
    {
        return new com.yunke.helper.script.wechat.WechatLastMessageScript$l0(this.b, this.c, this.d, this.e, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatLastMessageScript$l0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p7);
            String v0_1 = new android.content.Intent();
            android.app.Application v1_0 = this.b;
            Class v2_0 = this.c;
            kotlin.Pair v3 = this.d;
            int v4 = this.e;
            v0_1.addFlags(268435456);
            v0_1.putExtra("wxid", v1_0);
            v0_1.putExtra("body", com.yunke.util.GsonUtils.a.d(v2_0));
            v0_1.putExtra("batchId", ((String) v3.getSecond()));
            v0_1.putExtra("platform", v4);
            v0_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity);
            com.yunke.helper.UiApp.mContext.startActivity(v0_1);
            return kotlin.Unit.INSTANCE;
        }
    }
}
