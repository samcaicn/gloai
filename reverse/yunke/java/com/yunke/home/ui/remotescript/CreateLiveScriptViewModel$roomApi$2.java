package com.yunke.home.ui.remotescript;
final class CreateLiveScriptViewModel$roomApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$roomApi$2 INSTANCE;

    static CreateLiveScriptViewModel$roomApi$2()
    {
        com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$roomApi$2.INSTANCE = new com.yunke.home.ui.remotescript.CreateLiveScriptViewModel$roomApi$2();
        return;
    }

    public CreateLiveScriptViewModel$roomApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.data.m invoke()
    {
        return ((com.yunke.home.data.m) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.home.data.m));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
