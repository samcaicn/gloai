package com.yunke.helper.script.wechat;
final class WechatFileSendFriendsScript$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.script.entity.WechatSendFileEntity b;

    WechatFileSendFriendsScript$e(com.yunke.helper.script.entity.WechatSendFileEntity p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.wechat.WechatFileSendFriendsScript$e(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatFileSendFriendsScript$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            IllegalStateException v5_2 = com.blankj.utilcode.util.s1.b(new java.io.File(this.b.getFilePath()));
            android.app.Application v2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "mContext");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "muri");
            com.yunke.helper.UiApp.mContext.startActivity(com.yunke.helper.script.wechat.WechatShareScript.a.c(v2, v5_2, com.yunke.helper.script.wechat.WechatShareScript$ShareType.f.b()));
            return kotlin.Unit.INSTANCE;
        }
    }
}
