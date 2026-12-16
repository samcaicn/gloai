package android.appwidget;

import android.content.Context;
import android.os.PowerManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AppWidgetProviderExtImpl implements IAppWidgetProviderExt {
    private PowerManager mPowerManager = null;

    public AppWidgetProviderExtImpl(Object base) {
    }

    public boolean hookUpdateWidgetWhileScreenOff(Context context) {
        if (this.mPowerManager == null) {
            this.mPowerManager = (PowerManager) context.getSystemService("power");
        }
        return this.mPowerManager == null || this.mPowerManager.isInteractive();
    }
}
