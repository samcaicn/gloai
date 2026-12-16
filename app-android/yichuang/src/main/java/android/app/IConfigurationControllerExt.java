package android.app;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IConfigurationControllerExt {
    void handleConfigurationChangedBeforeApplyResource(Application application, Configuration configuration);

    void onConfigurationChanged(ComponentCallbacks2 componentCallbacks2, Configuration configuration, Application application);

    default void updateFoldStateForApplication() {
    }

    default boolean hookHandleConfigurationChanged(Application application, Configuration config, int diff, Configuration configuration) {
        return false;
    }

    default boolean handleStateCheck(String packageName, Configuration newConfig, Configuration oldConfig) {
        return true;
    }

    default void hookConfigChangeForLocale(Context appCxt, Configuration config) {
    }

    default void hookHandleConfigurationChangedForBracket(Application app, Configuration currWinConfig, Configuration newWinConfig) {
    }

    default boolean loggingWhenFolding(Configuration configToReport, ActivityThreadInternal activityThreadInternal) {
        return false;
    }
}
