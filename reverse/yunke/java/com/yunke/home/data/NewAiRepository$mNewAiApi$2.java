package com.yunke.home.data;
final class NewAiRepository$mNewAiApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.data.NewAiRepository$mNewAiApi$2 INSTANCE;

    static NewAiRepository$mNewAiApi$2()
    {
        com.yunke.home.data.NewAiRepository$mNewAiApi$2.INSTANCE = new com.yunke.home.data.NewAiRepository$mNewAiApi$2();
        return;
    }

    public NewAiRepository$mNewAiApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.home.data.k invoke()
    {
        return ((com.yunke.home.data.k) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.home.data.k));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
