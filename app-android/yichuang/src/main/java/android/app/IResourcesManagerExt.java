package android.app;

import android.content.Context;
import android.content.res.CompatibilityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.ResourcesImpl;
import android.content.res.ResourcesKey;
import android.os.IBinder;
import android.util.ArrayMap;
import android.util.DisplayMetrics;
import android.util.IndentingPrintWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IResourcesManagerExt {
    default void updateResourcesForActivity(String packageName, IBinder activityToken, Configuration overrideConfig, int displayId) {
    }

    default void redirectResourcesToNewImplLocked(Resources r, ResourcesImpl impl, boolean update) {
    }

    default void applyConfigurationToResources(Configuration config, int change) {
    }

    default void redirectAllResourcesToNewImplLocked(Resources r, ResourcesImpl impl, boolean update) {
    }

    default void updateCompactWindowConfigToApplicationResourcesImpl(Configuration activityThreadConfig, ResourcesImpl impl) {
    }

    default void setCompactWindowDisplayAdjustment(ResourcesImpl impl, Configuration oldOverrideConfig, Configuration newOverrideConfig) {
    }

    default void updateCustomDarkModeForWechat(Configuration targetConfig, Configuration theadConfig, ResourcesImpl targetImpl, String currentProcessName) {
    }

    default boolean isPackageInCompatMode() {
        return false;
    }

    default boolean canUseOverlayConfiguration(ResourcesKey resourcesKey, Configuration configuration) {
        return true;
    }

    default DisplayMetrics hookGetDisplayMetrics(DisplayMetrics originalDisplayMetrics) {
        return originalDisplayMetrics;
    }

    default boolean canOverrideConfig(Configuration config, Configuration mOverrideConfiguration) {
        return false;
    }

    default void updateAppBoundsForComapctWindowIfNeed(Configuration config, DisplayMetrics displayMetrics, boolean forceUpdateConfig) {
    }

    default void checkAppConfigChanged(Context context, Configuration newConfig) {
    }

    default ResourcesImpl getApplicationContextResImpl() {
        return null;
    }

    default void forceUpdateAppContextResource(Application application, Configuration newConfig, CompatibilityInfo compat) {
    }

    default void applyConfigurationToAppResourcesLocked(Context app, int displayId, Configuration config, ArrayList<WeakReference<Resources>> resourcesReferences) {
    }

    default void dumpExtraInfo(IndentingPrintWriter pw, ArrayList<WeakReference<Resources>> arrayList, ArrayMap<ResourcesKey, WeakReference<ResourcesImpl>> arrayMap) {
    }

    default Object getCachedSupplier(String apkPath) {
        return null;
    }

    default void cacheSupplier(String apkPath, Object object) {
    }

    default boolean needUseFixedUIMode() {
        return false;
    }
}
