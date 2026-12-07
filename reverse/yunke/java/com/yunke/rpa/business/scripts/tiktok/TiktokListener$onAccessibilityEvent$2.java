package com.yunke.rpa.business.scripts.tiktok;
final class TiktokListener$onAccessibilityEvent$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.rpa.business.scripts.tiktok.TiktokListener$onAccessibilityEvent$2 INSTANCE;

    static TiktokListener$onAccessibilityEvent$2()
    {
        com.yunke.rpa.business.scripts.tiktok.TiktokListener$onAccessibilityEvent$2.INSTANCE = new com.yunke.rpa.business.scripts.tiktok.TiktokListener$onAccessibilityEvent$2();
        return;
    }

    public TiktokListener$onAccessibilityEvent$2()
    {
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        com.yunke.rpa.model.UiObject v3_0 = com.yunke.rpa.util.By.a;
        if (v3_0.y("Don’t show for").s(500) != null) {
            Object[] v1_1 = new Object[0];
            timber.log.Timber.a.a("关闭连线弹窗", v1_1);
            com.yunke.rpa.model.UiObject v3_2 = v3_0.y("Decline").s(50);
            if (v3_2 != null) {
                v3_2.clicks();
            }
        }
        return;
    }
}
