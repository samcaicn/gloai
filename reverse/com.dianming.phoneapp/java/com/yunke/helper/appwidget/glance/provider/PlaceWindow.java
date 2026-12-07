package com.yunke.helper.appwidget.glance.provider;
public final class PlaceWindow {
    public static final int $stable;
    public static final com.yunke.helper.appwidget.glance.provider.PlaceWindow INSTANCE;
    private static final java.util.concurrent.atomic.AtomicBoolean broken;

    static PlaceWindow()
    {
        com.yunke.helper.appwidget.glance.provider.PlaceWindow.INSTANCE = new com.yunke.helper.appwidget.glance.provider.PlaceWindow();
        com.yunke.helper.appwidget.glance.provider.PlaceWindow.broken = new java.util.concurrent.atomic.AtomicBoolean(0);
        com.yunke.helper.appwidget.glance.provider.PlaceWindow.$stable = 8;
        return;
    }

    private PlaceWindow()
    {
        return;
    }

    public final boolean breakIfActive()
    {
        if ((!com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.access$getPlaceRefreshRunning$p().get()) || ((com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.access$getLastPlaceAt$p().get() <= 0) || ((android.os.SystemClock.elapsedRealtime() - com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.access$getLastPlaceAt$p().get()) >= 48000))) {
            java.util.concurrent.atomic.AtomicLong v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        com.yunke.helper.appwidget.glance.provider.PlaceWindow.broken.set(1);
        com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.access$getLastPlaceAt$p().set(0);
        return v0_4;
    }

    public final boolean isBroken$ui_yxz_dRelease()
    {
        return com.yunke.helper.appwidget.glance.provider.PlaceWindow.broken.get();
    }

    public final void reset$ui_yxz_dRelease()
    {
        com.yunke.helper.appwidget.glance.provider.PlaceWindow.broken.set(0);
        return;
    }
}
