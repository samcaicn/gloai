package com.yunke.helper.accessibility.chatdetect;
final class WechatChatDetectDelegate$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate b;
    final synthetic android.accessibilityservice.AccessibilityService c;

    WechatChatDetectDelegate$a(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p1, android.accessibilityservice.AccessibilityService p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$a(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        android.accessibilityservice.AccessibilityService v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(p4);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(500, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        com.yunke.util.j.d("AssistReply [Detect] [FLING-SETTLE] 滚动停顿，补一次提取");
        com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.c(this.b, this.c, 0);
        return kotlin.Unit.INSTANCE;
    }
}
