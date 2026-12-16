package com.oplus.wrapper.appwidget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AppWidgetManager {
    private final android.appwidget.AppWidgetManager mTarget;

    public AppWidgetManager(android.appwidget.AppWidgetManager appWidgetManager) {
        this.mTarget = appWidgetManager;
    }

    public boolean hasBindAppWidgetPermission(String packageName) {
        return this.mTarget.hasBindAppWidgetPermission(packageName);
    }

    public void setBindAppWidgetPermission(String packageName, boolean permission) {
        this.mTarget.setBindAppWidgetPermission(packageName, permission);
    }
}
