package android.app;

import android.app.ActivityThread;
import android.content.Context;
import android.content.Intent;
import android.content.integrity.InstallerAllowedByManifestFormula;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageManager;
import android.content.res.CompatibilityInfo;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.view.SurfaceControl;
import android.view.ViewRootImpl;
import java.io.PrintWriter;
import java.util.List;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IActivityThreadExt {
    default void shouldInterceptConfigRelaunch(int diff, Configuration configuration) {
    }

    default boolean shouldReportExtraConfig(ActivityInfo activityInfo, IPackageManager pm, Configuration currentConfig, Configuration newConfig, boolean shouldReportChange) {
        return shouldReportChange;
    }

    default void changeToSpecialModel(String packageName) {
    }

    default boolean checkOplusExSystemService(boolean systemThread, String className) {
        return false;
    }

    default boolean checkOplusExSystemService(boolean systemThread, Intent intent) {
        return false;
    }

    default boolean getShouldCallActivityConfigChangeState(boolean shouldReportChange) {
        return shouldReportChange;
    }

    default boolean shouldConfigChangeByMultiSystem(boolean change, int realConfigChange, int diff, String pkgName) {
        return false;
    }

    default void enableDoFrameOpt(boolean enable) {
    }

    default boolean isWindowModeChanged(int currentMode, int newMode, String packageName) {
        return false;
    }

    default void handleLaunchActivity() {
    }

    default void reportBindApplicationFinishedInActivityThread(Application app, ApplicationInfo ai) {
    }

    default void setDynamicalLogEnable(boolean enable) {
    }

    default void enableDynamicalLogIfNeed() {
    }

    default void setDynamicalLogConfig(List<String> configs) {
    }

    default void initDisplayCompat(ApplicationInfo ai, CompatibilityInfo compat) {
    }

    default void onDisplayChanged(int displayId) {
    }

    default boolean isTopApp() {
        return false;
    }

    default void setTopApp(boolean topApp) {
    }

    default boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
        return false;
    }

    default boolean hasImportMessage() {
        return false;
    }

    default void setImportMessage(boolean isFirstFrame) {
    }

    default String getCurrentActivityName() {
        return null;
    }

    default void asyncReportFrames(long skippedFrames) {
    }

    default void initCompactApplicationInfo(ApplicationInfo ai) {
    }

    default void setLifecycleState(int state) {
    }

    default void handleResumeActivity(String activityName) {
    }

    default void handlePauseActivity(String activityName) {
    }

    default boolean shouldInterceptConfigForSplit(IBinder token, Configuration config, Configuration newConfig, Configuration overrideConfig, boolean displayChanged, Boolean configChanged) {
        return false;
    }

    default int excludeExtConfigDiff(int diff) {
        return diff;
    }

    default boolean shouldSendConfigration(Configuration overrideConfig, Configuration newconfig, IBinder token) {
        return false;
    }

    default void hookPerformLaunchActivity(ActivityInfo activityInfo, Configuration configuration) {
    }

    default void hookPerformResumeActivity(ActivityInfo activityInfo, Configuration configuration) {
    }

    default void hookConfigurationChangedActivity(ActivityInfo activityInfo, Configuration configuration) {
    }

    default void hookHandleBindApplication(ActivityThread.AppBindData data, Context context) {
    }

    default void hookApplication(Application app) {
    }

    default void enableActivityThreadLog(boolean isEnable, ActivityThread activityThread) {
    }

    default void enableActivityThreadLog(ActivityThread activityThread) {
    }

    default void enableProcessMainThreadLooperLog() {
    }

    default boolean isZoomSupportMultiWindow(Activity activity, int windowingMode) {
        return false;
    }

    default void enableBitmapTracking() {
    }

    default String dumpBitmapTrackingInfo() {
        return InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED;
    }

    default boolean isCommercialVersion() {
        return false;
    }

    default void asyncReportDalvikMem() {
    }

    default int needChangeDiff(int diff, int lastDisplayId, int newDisplayId) {
        return diff;
    }

    default boolean handleScenarioChangeInPocketStudioIfNeeded(Activity activity, Configuration newConfiguration) {
        return false;
    }

    default void performConfigurationChangedForActivity(Activity activity, Configuration newConfiguration) {
    }

    default int getDisplayId() {
        return -1;
    }

    default boolean isSecondDisplay(int displayId) {
        return false;
    }

    default void extractBundleDataIfNeeded(Bundle bundle) {
    }

    default void applyConfigurationToAppResourcesLocked(ResourcesManager resourcesManager, Context app, int displayId, Configuration config, boolean needToJudge) {
    }

    default void applyDisplayChangeForNonActivityRoots(int preDisplayId, int newDisplayId, ActivityThread.ActivityClientRecord r, ViewRootImpl activityRoot) {
    }

    default void applyConfigurationToAppResourcesLocked(ResourcesManager resourcesManager, Context app, Configuration config) {
    }

    default void resetDisplayId() {
    }

    default void setConfigurationAndResourceManager(Configuration configuration, ResourcesManager resourcesManager) {
    }

    default Configuration getConfiguration() {
        return null;
    }

    default ResourcesManager getResourcesManager() {
        return null;
    }

    default void updateSystemUIOrientation(ConfigurationController configurationController, Configuration updatedConfig, Configuration globalConfig) {
    }

    default void updateDisplayIfNeed(Application application, int displayId, Configuration overrideConfig) {
    }

    default void hookResumeActivity(String className, boolean finished, int lifecycleState) {
    }

    default boolean isPerfMonitorEnable() {
        return false;
    }

    default boolean enlargeHeapGrowthLimit(String pkgName) {
        return false;
    }

    default Configuration getFakeDisplayConfiguration() {
        return null;
    }

    default int hookCreateBaseContextForActivity(Application application, ActivityThread.ActivityClientRecord activityClientRecord, int displayId) {
        return displayId;
    }

    default Set<String> getResumedActivities() {
        return null;
    }

    default void handleRelaunchActivityConfig(ActivityThread.ActivityClientRecord activityClientRecord, ActivityThread thread) {
    }

    default int getLabApplicationDisplayId(Application application, ActivityThread.ActivityClientRecord activityClientRecord, Configuration activityConfig, Configuration overrideConfig) {
        return -1;
    }

    default boolean isDispatchConfigurationChanged(Configuration currentConfiguration, Configuration newConfiguration, Activity activity) {
        return false;
    }

    default boolean isNeedModifyMaxBounds() {
        return false;
    }

    default int getModifyMaxBoundsOrientation() {
        return -1;
    }

    default boolean isInZoomFullBarWhiteList() {
        return false;
    }

    default void hookUpdateProcessState(int state, int stateValue) {
    }

    default void hookBindApplication(ApplicationInfo ai) {
    }

    default void setLastReportedConfig(Configuration configuration) {
    }

    default void callGcSupression(int type, int time) {
    }

    default void callGcDesupression(int type) {
    }

    default void setBackgroundBlurRadius(SurfaceControl.Transaction t, SurfaceControl parent, int radius) {
    }

    default void hookDumpActivity(String prefix, PrintWriter pw, ActivityThread.ActivityClientRecord r) {
    }

    default boolean loggingWhenFolding(Configuration configToReport) {
        return false;
    }

    default boolean skipGrabAppSplashScreen(ActivityThread.ActivityClientRecord r) {
        return false;
    }
}
