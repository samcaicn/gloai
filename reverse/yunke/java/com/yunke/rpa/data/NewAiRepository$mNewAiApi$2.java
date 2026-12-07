package com.yunke.rpa.data;
final class NewAiRepository$mNewAiApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.rpa.data.NewAiRepository$mNewAiApi$2 INSTANCE;

    static NewAiRepository$mNewAiApi$2()
    {
        com.yunke.rpa.data.NewAiRepository$mNewAiApi$2.INSTANCE = new com.yunke.rpa.data.NewAiRepository$mNewAiApi$2();
        return;
    }

    public NewAiRepository$mNewAiApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.rpa.data.f invoke()
    {
        return ((com.yunke.rpa.data.f) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.rpa.data.f));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
