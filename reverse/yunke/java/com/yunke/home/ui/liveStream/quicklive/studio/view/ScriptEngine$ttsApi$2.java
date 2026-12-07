package com.yunke.home.ui.liveStream.quicklive.studio.view;
final class ScriptEngine$ttsApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$ttsApi$2 INSTANCE;

    static ScriptEngine$ttsApi$2()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$ttsApi$2.INSTANCE = new com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine$ttsApi$2();
        return;
    }

    public ScriptEngine$ttsApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.data.n invoke()
    {
        return ((com.yunke.home.data.n) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.home.data.n));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
