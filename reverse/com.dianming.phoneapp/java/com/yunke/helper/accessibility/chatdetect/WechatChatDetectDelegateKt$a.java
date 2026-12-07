package com.yunke.helper.accessibility.chatdetect;
final class WechatChatDetectDelegateKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt$a a;

    static WechatChatDetectDelegateKt$a()
    {
        com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt$a.a = new com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt$a();
        return;
    }

    WechatChatDetectDelegateKt$a()
    {
        super(0);
        return;
    }

    public static synthetic Thread a(Runnable p0)
    {
        return com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt$a.c(p0);
    }

    private static final Thread c(Runnable p2)
    {
        Thread v0_1 = new Thread(p2, "chat-detect");
        v0_1.setDaemon(1);
        return v0_1;
    }

    public final kotlinx.coroutines.ExecutorCoroutineDispatcher b()
    {
        kotlinx.coroutines.ExecutorCoroutineDispatcher v0_2 = java.util.concurrent.Executors.newSingleThreadExecutor(new com.yunke.helper.accessibility.chatdetect.a());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "newSingleThreadExecutor …{ isDaemon = true }\n    }");
        return kotlinx.coroutines.ExecutorsKt.from(v0_2);
    }

    public bridge synthetic Object invoke()
    {
        return this.b();
    }
}
