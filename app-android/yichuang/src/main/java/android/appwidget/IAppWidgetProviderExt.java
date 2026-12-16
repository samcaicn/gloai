package android.appwidget;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IAppWidgetProviderExt {
    default boolean hookUpdateWidgetWhileScreenOff(Context context) {
        return true;
    }
}
