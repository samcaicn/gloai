package com.yunke.helper.accessibility.chatdetect;
final class WechatChatDetectDelegate$c extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate b;
    final synthetic android.accessibilityservice.AccessibilityService c;
    final synthetic android.view.accessibility.AccessibilityNodeInfo d;

    WechatChatDetectDelegate$c(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate p1, android.accessibilityservice.AccessibilityService p2, android.view.accessibility.AccessibilityNodeInfo p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$c(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate$c) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p7);
            if ((android.os.SystemClock.uptimeMillis() - com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.h(this.b)) >= 500) {
                android.accessibilityservice.AccessibilityService v0_2 = System.currentTimeMillis();
                if ((v0_2 - com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.g(this.b)) >= 150) {
                    com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.s(this.b, v0_2);
                    com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.c(this.b, this.c, this.d);
                    return kotlin.Unit.INSTANCE;
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        }
    }
}
