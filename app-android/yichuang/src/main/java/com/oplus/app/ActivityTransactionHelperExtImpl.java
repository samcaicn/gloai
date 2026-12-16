package com.oplus.app;

import android.app.ActivityThread;
import android.app.LoadedApk;
import android.os.SystemProperties;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.content.OplusFeatures;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ActivityTransactionHelperExtImpl implements IActivityTransactionHelperExt {
    private static final String LAUNCHER_PACKAGE_NAME = "com.android.launcher";
    private static Boolean sEnableAdaptiveSmoothAnim = null;
    private static Boolean sLauncher = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class SingletonInstance {
        private static final ActivityTransactionHelperExtImpl INSTANCE = new ActivityTransactionHelperExtImpl();

        private SingletonInstance() {
        }
    }

    public static ActivityTransactionHelperExtImpl getInstance(Object base) {
        return SingletonInstance.INSTANCE;
    }

    private ActivityTransactionHelperExtImpl() {
    }

    public boolean needHelperThread(ActivityThread.ActivityClientRecord activityClientRecord) {
        if (sLauncher == null) {
            LoadedApk packageInfo = activityClientRecord.packageInfo;
            if (packageInfo != null) {
                sLauncher = Boolean.valueOf("com.android.launcher".equals(packageInfo.getPackageName()));
            } else {
                sLauncher = false;
            }
        }
        return sLauncher.booleanValue() && isEnableAdaptiveSmoothAnim();
    }

    public void execute(Runnable runnable) {
        OplusLifecycleHelperThread.getInstance().execute(runnable);
    }

    private boolean isEnableAdaptiveSmoothAnim() {
        if (sEnableAdaptiveSmoothAnim == null) {
            sEnableAdaptiveSmoothAnim = Boolean.valueOf(SystemProperties.getBoolean("persist.wm.debug.light_os_smooth_anim", false) || OplusFeatureConfigManager.getInstance().hasFeature(OplusFeatures.ReadonlyFeature.OPLUS_FEATURE_ADAPTIVE_SMOOTH_ANIM));
        }
        return sEnableAdaptiveSmoothAnim.booleanValue();
    }
}
