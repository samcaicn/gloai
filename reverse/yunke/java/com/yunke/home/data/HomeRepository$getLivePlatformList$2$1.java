package com.yunke.home.data;
final class HomeRepository$getLivePlatformList$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.home.data.HomeRepository$getLivePlatformList$2$1 INSTANCE;

    static HomeRepository$getLivePlatformList$2$1()
    {
        com.yunke.home.data.HomeRepository$getLivePlatformList$2$1.INSTANCE = new com.yunke.home.data.HomeRepository$getLivePlatformList$2$1();
        return;
    }

    public HomeRepository$getLivePlatformList$2$1()
    {
        super(1);
        return;
    }

    public final Boolean invoke(com.yunke.home.ui.main.quick.LivePlatformVO p1)
    {
        Boolean v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "it");
        if (p1.getLivePlatform() != com.yunke.api.live.model.LivePlatform.TIKTOK) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return Boolean.valueOf(v0_2);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.home.ui.main.quick.LivePlatformVO) p1));
    }
}
