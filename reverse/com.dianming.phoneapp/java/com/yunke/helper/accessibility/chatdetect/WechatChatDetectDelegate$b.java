package com.yunke.helper.accessibility.chatdetect;
final class WechatChatDetectDelegate$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate b;
    final synthetic android.accessibilityservice.AccessibilityService c;
    final synthetic android.view.accessibility.AccessibilityNodeInfo d;
    final synthetic int e;
    final synthetic int f;
    final synthetic int g;

    WechatChatDetectDelegate$b(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p1, android.accessibilityservice.AccessibilityService p2, android.view.accessibility.AccessibilityNodeInfo p3, int p4, int p5, int p6, kotlin.coroutines.Continuation p7)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        this.g = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p9, kotlin.coroutines.Continuation p10)
    {
        return new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$b(this.b, this.c, this.d, this.e, this.f, this.g, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p8);
            com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.i(this.b, this.c, this.d, this.e, this.f, this.g);
            return kotlin.Unit.INSTANCE;
        }
    }
}
