package com.yunke.helper.accessibility.chatdetect;
public final class WechatChatDetectDelegateKt {
    private static final String LIST_CLASS_NAME = "androidx.recyclerview.widget.RecyclerView";
    private static final String LIST_VIEW_ID = "com.tencent.mm:id/bp0";
    private static final String WECHAT_PACKAGE = "com.tencent.mm";
    private static final kotlin.Lazy detectDispatcher$delegate;
    private static final kotlin.Lazy probeDispatcher$delegate;

    static WechatChatDetectDelegateKt()
    {
        com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt.detectDispatcher$delegate = kotlin.LazyKt.lazy(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt$a.a);
        com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt.probeDispatcher$delegate = kotlin.LazyKt.lazy(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt$b.a);
        return;
    }

    public static final synthetic kotlinx.coroutines.CoroutineDispatcher access$getDetectDispatcher()
    {
        return com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt.getDetectDispatcher();
    }

    public static final synthetic kotlinx.coroutines.CoroutineDispatcher access$getProbeDispatcher()
    {
        return com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt.getProbeDispatcher();
    }

    private static final kotlinx.coroutines.CoroutineDispatcher getDetectDispatcher()
    {
        return ((kotlinx.coroutines.CoroutineDispatcher) com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt.detectDispatcher$delegate.getValue());
    }

    private static final kotlinx.coroutines.CoroutineDispatcher getProbeDispatcher()
    {
        return ((kotlinx.coroutines.CoroutineDispatcher) com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegateKt.probeDispatcher$delegate.getValue());
    }
}
