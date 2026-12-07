package com.yunke.api.home;
final class DigitalPersonConfigManager$api$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.api.home.DigitalPersonConfigManager$api$2 INSTANCE;

    static DigitalPersonConfigManager$api$2()
    {
        com.yunke.api.home.DigitalPersonConfigManager$api$2.INSTANCE = new com.yunke.api.home.DigitalPersonConfigManager$api$2();
        return;
    }

    public DigitalPersonConfigManager$api$2()
    {
        super(0);
        return;
    }

    public final com.yunke.base.data.a invoke()
    {
        return ((com.yunke.base.data.a) com.android.sdk.net.NetContext.Companion.get().serviceFactory().create(com.yunke.base.data.a));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
