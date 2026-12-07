package com.yunke.guitask.config;
final class GuiDoubaoModelConfigManager$miscApi$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.guitask.config.GuiDoubaoModelConfigManager$miscApi$2 INSTANCE;

    static GuiDoubaoModelConfigManager$miscApi$2()
    {
        com.yunke.guitask.config.GuiDoubaoModelConfigManager$miscApi$2.INSTANCE = new com.yunke.guitask.config.GuiDoubaoModelConfigManager$miscApi$2();
        return;
    }

    public GuiDoubaoModelConfigManager$miscApi$2()
    {
        super(0);
        return;
    }

    public final com.yunke.guitask.api.b invoke()
    {
        return ((com.yunke.guitask.api.b) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.guitask.api.b));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
