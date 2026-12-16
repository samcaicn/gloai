package android.net.connectivity.org.chromium.base;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.FeatureInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ProxyInfo;
import android.net.connectivity.org.chromium.base.compat.ApiHelperForP;
import android.net.connectivity.org.chromium.build.BuildConfig;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class BuildInfo {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MAX_FINGERPRINT_LENGTH = 128;
    private static final String TAG = "BuildInfo";
    private static ApplicationInfo sBrowserApplicationInfo;
    private static PackageInfo sBrowserPackageInfo;
    private static boolean sInitialized;
    public final String abiString;
    public final String androidBuildFingerprint;
    public final String customThemes;
    public final String gmsVersionCode;
    public final String hostPackageLabel;
    public final String hostPackageName;
    public final long hostVersionCode;
    public final String installerPackageName;
    public final boolean isAutomotive;
    public final boolean isFoldable;
    public final boolean isTV;
    public final String packageName;
    public final String resourcesVersion;
    public final long versionCode;
    public final String versionName;
    public final int vulkanDeqpLevel;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Holder {
        private static final BuildInfo INSTANCE = new BuildInfo();

        private Holder() {
        }
    }

    private static String[] getAll() {
        return getInstance().getAllProperties();
    }

    private String[] getAllProperties() {
        return new String[]{Build.BRAND, Build.DEVICE, Build.ID, Build.MANUFACTURER, Build.MODEL, String.valueOf(Build.VERSION.SDK_INT), Build.TYPE, Build.BOARD, this.hostPackageName, String.valueOf(this.hostVersionCode), this.hostPackageLabel, this.packageName, String.valueOf(this.versionCode), this.versionName, this.androidBuildFingerprint, this.gmsVersionCode, this.installerPackageName, this.abiString, this.customThemes, this.resourcesVersion, String.valueOf(ContextUtils.getApplicationContext().getApplicationInfo().targetSdkVersion), isDebugAndroid() ? "1" : "0", this.isTV ? "1" : "0", Build.VERSION.INCREMENTAL, Build.HARDWARE, Build.VERSION.SDK_INT >= 33 ? "1" : "0", this.isAutomotive ? "1" : "0", Build.VERSION.SDK_INT >= 34 ? "1" : "0", targetsAtLeastU() ? "1" : "0", Build.VERSION.CODENAME, String.valueOf(this.vulkanDeqpLevel), this.isFoldable ? "1" : "0"};
    }

    private static String nullToEmpty(CharSequence seq) {
        return seq == null ? ProxyInfo.LOCAL_EXCL_LIST : seq.toString();
    }

    public static long packageVersionCode(PackageInfo pi) {
        return ApiHelperForP.getLongVersionCode(pi);
    }

    public static void setBrowserPackageInfo(PackageInfo packageInfo) {
        sBrowserPackageInfo = packageInfo;
    }

    public ApplicationInfo getBrowserApplicationInfo() {
        return sBrowserApplicationInfo;
    }

    public static BuildInfo getInstance() {
        if (BuildConfig.IS_FOR_TEST) {
            return new BuildInfo();
        }
        return Holder.INSTANCE;
    }

    private BuildInfo() {
        Long providedPackageVersionCode;
        Long providedPackageVersionCode2;
        String providedPackageVersionName;
        String providedPackageVersionName2;
        String providedPackageName;
        String providedHostPackageLabel;
        String providedHostPackageName;
        String providedHostPackageName2;
        String str;
        boolean isAutomotive;
        int vulkanLevel;
        int vulkanLevel2;
        sInitialized = true;
        Context appContext = ContextUtils.getApplicationContext();
        String appContextPackageName = appContext.getPackageName();
        PackageManager pm = appContext.getPackageManager();
        if (!CommandLine.isInitialized()) {
            providedPackageVersionCode = null;
            providedPackageVersionCode2 = null;
            providedPackageVersionName = null;
            providedPackageVersionName2 = null;
            providedPackageName = null;
            providedHostPackageLabel = null;
        } else {
            CommandLine commandLine = CommandLine.getInstance();
            String providedHostPackageName3 = commandLine.getSwitchValue(BaseSwitches.HOST_PACKAGE_NAME);
            String providedHostPackageLabel2 = commandLine.getSwitchValue(BaseSwitches.HOST_PACKAGE_LABEL);
            String providedPackageName2 = commandLine.getSwitchValue(BaseSwitches.PACKAGE_NAME);
            String providedPackageVersionName3 = commandLine.getSwitchValue(BaseSwitches.PACKAGE_VERSION_NAME);
            Long providedHostVersionCode = commandLine.hasSwitch(BaseSwitches.HOST_VERSION_CODE) ? Long.valueOf(Long.parseLong(commandLine.getSwitchValue(BaseSwitches.HOST_VERSION_CODE))) : null;
            if (!commandLine.hasSwitch(BaseSwitches.PACKAGE_VERSION_CODE)) {
                providedPackageVersionCode = null;
                providedPackageVersionCode2 = providedHostVersionCode;
                providedPackageVersionName = providedPackageVersionName3;
                providedPackageVersionName2 = providedPackageName2;
                providedPackageName = providedHostPackageLabel2;
                providedHostPackageLabel = providedHostPackageName3;
            } else {
                Long providedPackageVersionCode3 = Long.valueOf(Long.parseLong(commandLine.getSwitchValue(BaseSwitches.PACKAGE_VERSION_CODE)));
                providedPackageVersionCode = providedPackageVersionCode3;
                providedPackageVersionCode2 = providedHostVersionCode;
                providedPackageVersionName = providedPackageVersionName3;
                providedPackageVersionName2 = providedPackageName2;
                providedPackageName = providedHostPackageLabel2;
                providedHostPackageLabel = providedHostPackageName3;
            }
        }
        boolean hostInformationProvided = (providedHostPackageLabel == null || providedPackageName == null || providedPackageVersionCode2 == null || providedPackageVersionName2 == null || providedPackageVersionName == null || providedPackageVersionCode == null) ? false : true;
        String appInstalledPackageName = appContextPackageName;
        if (hostInformationProvided) {
            this.hostPackageName = providedHostPackageLabel;
            this.hostPackageLabel = providedPackageName;
            this.hostVersionCode = providedPackageVersionCode2.longValue();
            this.versionName = providedPackageVersionName;
            this.packageName = providedPackageVersionName2;
            this.versionCode = providedPackageVersionCode.longValue();
            sBrowserApplicationInfo = appContext.getApplicationInfo();
            providedHostPackageName = providedHostPackageLabel;
            providedHostPackageName2 = appInstalledPackageName;
        } else {
            String sdkQualifiedName = appInstalledPackageName;
            if (ContextUtils.isSdkSandboxProcess()) {
                int hostId = Process.myUid() - 10000;
                String[] packageNames = pm.getPackagesForUid(hostId);
                if (packageNames.length > 0) {
                    appInstalledPackageName = packageNames[0];
                    sdkQualifiedName = sdkQualifiedName + ":" + appInstalledPackageName;
                }
            }
            PackageInfo pi = PackageUtils.getPackageInfo(appInstalledPackageName, 0);
            this.hostPackageName = sdkQualifiedName;
            this.hostPackageLabel = nullToEmpty(pm.getApplicationLabel(pi.applicationInfo));
            providedHostPackageName = providedHostPackageLabel;
            this.hostVersionCode = packageVersionCode(pi);
            if (sBrowserPackageInfo != null) {
                this.packageName = sBrowserPackageInfo.packageName;
                this.versionCode = packageVersionCode(sBrowserPackageInfo);
                this.versionName = nullToEmpty(sBrowserPackageInfo.versionName);
                sBrowserApplicationInfo = sBrowserPackageInfo.applicationInfo;
                sBrowserPackageInfo = null;
            } else {
                this.packageName = appContextPackageName;
                this.versionCode = this.hostVersionCode;
                this.versionName = nullToEmpty(pi.versionName);
                sBrowserApplicationInfo = appContext.getApplicationInfo();
            }
            providedHostPackageName2 = appInstalledPackageName;
        }
        this.installerPackageName = nullToEmpty(pm.getInstallerPackageName(providedHostPackageName2));
        PackageInfo gmsPackageInfo = PackageUtils.getPackageInfo("com.google.android.gms", 0);
        if (gmsPackageInfo != null) {
            str = String.valueOf(packageVersionCode(gmsPackageInfo));
        } else {
            str = "gms versionCode not available.";
        }
        this.gmsVersionCode = str;
        this.customThemes = String.valueOf(PackageUtils.isPackageInstalled("projekt.substratum"));
        String currentResourcesVersion = "Not Enabled";
        if (BuildConfig.R_STRING_PRODUCT_VERSION != 0) {
            try {
                currentResourcesVersion = ContextUtils.getApplicationContext().getString(BuildConfig.R_STRING_PRODUCT_VERSION);
            } catch (Exception e) {
                currentResourcesVersion = "Not found";
            }
        }
        this.resourcesVersion = currentResourcesVersion;
        this.abiString = TextUtils.join(", ", Build.SUPPORTED_ABIS);
        this.androidBuildFingerprint = Build.FINGERPRINT.substring(0, Math.min(Build.FINGERPRINT.length(), 128));
        UiModeManager uiModeManager = (UiModeManager) appContext.getSystemService("uimode");
        this.isTV = uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
        try {
            isAutomotive = pm.hasSystemFeature("android.hardware.type.automotive");
        } catch (SecurityException e2) {
            Log.e(TAG, "Unable to query for Automotive system feature", (Throwable) e2);
            isAutomotive = false;
        }
        this.isAutomotive = isAutomotive;
        this.isFoldable = pm.hasSystemFeature("android.hardware.sensor.hinge_angle");
        if (Build.VERSION.SDK_INT < 33) {
            vulkanLevel = 0;
        } else {
            FeatureInfo[] features = pm.getSystemAvailableFeatures();
            if (features == null) {
                vulkanLevel = 0;
            } else {
                int length = features.length;
                vulkanLevel = 0;
                int vulkanLevel3 = 0;
                while (vulkanLevel3 < length) {
                    Context appContext2 = appContext;
                    FeatureInfo feature = features[vulkanLevel3];
                    FeatureInfo[] features2 = features;
                    String appContextPackageName2 = appContextPackageName;
                    if (!"android.software.vulkan.deqp.level".equals(feature.name)) {
                        vulkanLevel3++;
                        appContext = appContext2;
                        features = features2;
                        appContextPackageName = appContextPackageName2;
                    } else {
                        vulkanLevel2 = feature.version;
                        break;
                    }
                }
            }
        }
        vulkanLevel2 = vulkanLevel;
        this.vulkanDeqpLevel = vulkanLevel2;
    }

    public static boolean isDebugAndroid() {
        return "eng".equals(Build.TYPE) || "userdebug".equals(Build.TYPE);
    }

    public static boolean isDebugApp() {
        int appFlags = ContextUtils.getApplicationContext().getApplicationInfo().flags;
        return (appFlags & 2) != 0;
    }

    public static boolean isDebugAndroidOrApp() {
        return isDebugAndroid() || isDebugApp();
    }

    @Deprecated
    public static boolean targetsAtLeastT() {
        int target = ContextUtils.getApplicationContext().getApplicationInfo().targetSdkVersion;
        return target >= 33;
    }

    public static boolean targetsAtLeastU() {
        int target = ContextUtils.getApplicationContext().getApplicationInfo().targetSdkVersion;
        return target >= 34;
    }
}
