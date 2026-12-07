package com.yunke.helper.script.wechat;
final class WechatGetFriendInfoScript$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef c;

    WechatGetFriendInfoScript$c(String p1, kotlin.jvm.internal.Ref$ObjectRef p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.script.wechat.WechatGetFriendInfoScript$c(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.wechat.WechatGetFriendInfoScript$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p5);
            String v0_2 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "mContext");
            String v1_1 = this.b;
            Object v2_1 = this.c.element;
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append(v1_1);
            v3_1.append(v2_1);
            com.yunke.helper.utils.JiKeDataUtils.a.l(v0_2, v3_1.toString());
            return kotlin.Unit.INSTANCE;
        }
    }
}
