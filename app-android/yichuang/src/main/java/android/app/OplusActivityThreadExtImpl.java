package android.app;

import android.app.ActivityThread;
import android.common.OplusFeatureCache;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.IPackageManager;
import android.content.pm.OplusPackageManager;
import android.content.res.CompatibilityInfo;
import android.content.res.Configuration;
import android.content.res.IOplusThemeManager;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.SystemSensorManager;
import android.hardware.SystemSensorManagerExtImpl;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.OplusDebug;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.os.StrictMode;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.text.TextUtils;
import android.util.EventLog;
import android.util.Log;
import android.util.Printer;
import android.util.Slog;
import android.view.Choreographer;
import android.view.DisplayInfo;
import android.view.IOplusScrollToTopManager;
import android.view.OplusFlexibleViewManager;
import android.view.OplusTaskBarUtils;
import android.view.OplusViewMirrorManager;
import android.view.SurfaceControl;
import android.view.ViewRootImpl;
import android.view.WindowManagerGlobal;
import android.view.autolayout.IOplusAutoLayoutManager;
import android.view.debug.IOplusViewDebugManager;
import android.view.rgbnormalize.IOplusRGBNormalizeManager;
import android.view.springscroll.IOplusScrollManager;
import android.view.viewcache.IOplusViewCacheManager;
import android.view.viewdrag.IOplusViewDragManager;
import android.view.viewdrag.OplusViewDragManager;
import android.view.viewextract.IOplusViewExtractManager;
import com.google.android.collect.Sets;
import com.oplus.compactwindow.OplusCompactWindowManager;
import com.oplus.darkmode.IOplusDarkModeManager;
import com.oplus.darkmode.OplusDarkModeManager;
import com.oplus.deepthinker.OplusDeepThinkerManager;
import com.oplus.dynamicframerate.DynamicFrameRateManagerImpl;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.screenmode.IOplusAutoResolutionFeature;
import com.oplus.scrolloptim.ScrOptController;
import com.oplus.splitscreen.OplusSplitScreenManager;
import com.oplus.uamodel.OplusModelUtil;
import com.oplus.view.OplusWindowUtils;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import java.io.PrintWriter;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusActivityThreadExtImpl implements IActivityThreadExt {
    private static final String AUTONAVI_PKG = "com.autonavi.minimap";
    private static final short CONFIG_INDEX_FGC_MIN_MATCH_CNT = 4;
    private static final short CONFIG_INDEX_HIGH_CHECK_OR_SYNC_INV = 3;
    private static final short CONFIG_INDEX_HIGH_SYNC_PERCENT = 1;
    private static final short CONFIG_INDEX_LOW_CHECK_OR_SYNC_INV = 2;
    private static final short CONFIG_INDEX_LOW_SYNC_PERCENT = 0;
    private static final short CONFIG_INDEX_MAX = 5;
    private static final short DALVIK_MONITOR_BASE_VALUE = 100;
    private static final String DALVIK_SYNC_CONFIG_SEPARATOR = ",";
    private static final String DALVIK_SYNC_FEATURE_OFF = "disable";
    private static final int FORCE_GC_EVENT_TAG_ID = 2741;
    public static final String KEY_DISPLAY = "display";
    private static final String LAUNCHER_PACKAGE_NAME = "com.android.launcher";
    public static final int MIRAGE_ID_BASE = 10000;
    public static final String MODIFY_MAX_BOUNDS = "modifyMaxBounds";
    public static final String MODIFY_MAX_BOUNDS_ORIENTATION = "orientationForMaxBounds";
    public static final String NOT_SUPPORT_FULLSCREEN_BAR_OF_ZOOM = "notSupportZoomFullBar";
    private static final int OSENSE_TIMEOUT = 600;
    private static final String PROP_DALVIK_SYNC_CONFIG = "sys.oplus.dalvik_sync_config";
    private static final String TAG = "OplusA7ThreadExtImpl";
    private static final String TENCENT_MM_PACKAGE_NAME = "com.tencent.mm";
    private static final int TYPE_ENLARGE_HEAP_APPS = 4;
    private static Method sDesupressionGC = null;
    private static Method sGetRuntime = null;
    private static boolean sIsSupressionFeatureEnabled = false;
    private static Object sObj = null;
    private static final String sSYSTEM_UI_PKG = "com.android.systemui";
    private static Method sSupressionGC;
    private static long sVersionCode;
    private static Class sVmRuntime;
    private ActivityThread mBase;
    private static final Set<String> PACKAGES_RAISE_STATE_TO_TOP = Sets.newHashSet(new String[]{"com.android.launcher", OplusWindowUtils.PACKAGE_ASSISTANTSCREEN});
    private static final Set<String> PACKAGE_SYSTEM_IGNORE_UPDATE_DISPLAY = Sets.newHashSet(new String[]{"com.android.systemui", OplusWindowUtils.PACKAGE_INCALL});
    private static final Set<String> PACKAGE_ZOOM_IGNORE_DISPATCH_CONFIGURATIONCHANGED = Sets.newHashSet(new String[]{"com.truecaller", "com.htmedia.mint"});
    private static final HashMap<String, Set<String>> LOCAL_START_TOKENS = new HashMap<>();
    public static boolean sDoFrameOptEnabled = false;
    private static int sUid = -1;
    private static int sPid = -1;
    private static boolean sIs64Bit = false;
    private boolean mShouldCallActivityConfigChange = true;
    private boolean mShouldReportExtraConfigChange = false;
    private long mLaunchActivityStartTime = 0;
    private long mResumeActivityStartTime = 0;
    private long mPauseActivityStartTime = 0;
    private boolean mOnCreateState = false;
    private boolean mIsTopApp = false;
    private boolean mExecuteTransaction = false;
    private boolean mFreezeEnable = SystemProperties.getBoolean("persist.sys.hans.skipframe.enable", false);
    private long mSkipFramesCnt = SystemProperties.getInt("persist.sys.hans.skipframe.count", 30);
    private long mFreezeDuration = SystemProperties.getLong("persist.sys.hans.skipframe.f_duration", 30000);
    private long mLastFreezeTime = 0;
    private volatile String mCurrActivityName = null;
    private Boolean mIsZoomSupportMultiWindow = null;
    private long mNextExpectedTime = SystemClock.uptimeMillis();
    private Configuration mConfiguration = null;
    private ResourcesManager mResourcesManager = null;
    private int mDisplayId = -1;
    private Configuration mFakeDisplayConfiguration = new Configuration();
    private boolean mIsNeedModifyMaxBounds = false;
    private int mModifyMaxBoundsOrientation = -1;
    private boolean mIsInZoomFullBarWhiteList = false;
    private boolean mDalvikSyncFeatureOn = false;
    private int mLastDalvikSyncConfigHashCode = 0;
    private int mLowSyncPercent = 0;
    private int mHighSyncPercent = 0;
    private int mLowCheckOrSyncInv = 0;
    private int mHighCheckOrSyncInv = 0;
    private int mFrequentGcMinMatchCount = 0;
    private boolean mHasReportedWarningDalvik = false;
    private long mLastReportWarningDalvikTime = 0;
    private long mLastReportFrequentGcTime = 0;
    private long mDalvikMax = 0;
    private long mAppCreatedUptime = 0;
    private ArrayDeque<Long> mGcRunTimeQueue = null;
    private boolean mCommercialVersion = false;
    private Map<Integer, SurfaceControl> mBlurParamSurfaceControls = new HashMap();
    private Set<String> mResumedActivities = new HashSet();
    private int mVM_PROCESS_STATE_JANK_PERCEPTIBLE = 0;

    static {
        sIsSupressionFeatureEnabled = false;
        sVmRuntime = null;
        sGetRuntime = null;
        sObj = null;
        sSupressionGC = null;
        sDesupressionGC = null;
        LOCAL_START_TOKENS.put("com.tencent.mobileqq", Sets.newHashSet(new String[]{"qcircle-app"}));
        LOCAL_START_TOKENS.put("com.sina.weibo", Sets.newHashSet(new String[]{"mblog_tab"}));
        if (SystemProperties.getInt("sys.gcsupression.optimize.enable", 1) != 0) {
            sIsSupressionFeatureEnabled = true;
        }
        try {
            if (sVmRuntime == null) {
                sVmRuntime = Class.forName("dalvik.system.VMRuntime");
                sGetRuntime = sVmRuntime.getMethod("getRuntime", null);
                sObj = sGetRuntime.invoke(null, null);
                sSupressionGC = sVmRuntime.getMethod("SupressionGC", Integer.TYPE, Integer.TYPE);
                sDesupressionGC = sVmRuntime.getMethod("DesupressionGC", Integer.TYPE);
            }
        } catch (NoSuchMethodException e) {
            Log.d("OplusActivityThreadExtImpl", e.toString());
        } catch (Exception e2) {
            Log.d("OplusActivityThreadExtImpl", e2.toString());
        }
    }

    public OplusActivityThreadExtImpl(Object base) {
        this.mBase = (ActivityThread) base;
    }

    private void initVersionInfo(ApplicationInfo ai) {
        sVersionCode = ai.longVersionCode;
        sUid = Process.myUid();
        sPid = Process.myPid();
        sIs64Bit = Process.is64Bit();
        this.mAppCreatedUptime = ai.createTimestamp;
        Runtime runtime = Runtime.getRuntime();
        this.mDalvikMax = runtime.maxMemory();
    }

    public static long getPackageVersionCode() {
        return sVersionCode;
    }

    public static int getUid() {
        return sUid;
    }

    public static int getPid() {
        return sPid;
    }

    public static boolean is64Bit() {
        return sIs64Bit;
    }

    public static int changeConfigDiff(int diff) {
        int result = diff & (-16385);
        return result & (-9);
    }

    public void shouldInterceptConfigRelaunch(int diff, Configuration configuration) {
        if (((IOplusDarkModeManager) OplusFeatureCache.getOrCreate(IOplusDarkModeManager.DEFAULT, new Object[0])).shouldInterceptConfigRelaunch(diff, configuration)) {
            this.mShouldCallActivityConfigChange = true;
        }
    }

    public boolean shouldReportExtraConfig(ActivityInfo activityInfo, IPackageManager pm, Configuration currentConfig, Configuration newConfig, boolean shouldReportChange) {
        int realChanges = activityInfo.getRealConfigChanged();
        int extraDiff = currentConfig.diffPublicOnly(newConfig);
        if (shouldReportChange) {
            shouldInterceptConfigRelaunch(extraDiff, currentConfig);
        }
        if (!shouldReportChange && (((IOplusThemeManager) OplusFeatureCache.getOrCreate(IOplusThemeManager.DEFAULT, new Object[0])).shouldReportExtraConfig(extraDiff, realChanges) || ((IOplusThemeManager) OplusFeatureCache.getOrCreate(IOplusThemeManager.DEFAULT, new Object[0])).interceptOplusConfigChange(activityInfo, pm, newConfig, extraDiff) || (524288 & extraDiff) != 0)) {
            this.mShouldReportExtraConfigChange = true;
        }
        return false;
    }

    public void changeToSpecialModel(String packageName) {
        OplusModelUtil oplusModel = new OplusModelUtil();
        if (oplusModel.setModelOk(packageName)) {
            oplusModel.changeToSpecialModel();
        }
    }

    public boolean checkOplusExSystemService(boolean systemThread, String className) {
        return OplusExSystemServiceHelper.getInstance().checkOplusExSystemService(systemThread, className);
    }

    public boolean checkOplusExSystemService(boolean systemThread, Intent intent) {
        return OplusExSystemServiceHelper.getInstance().checkOplusExSystemService(systemThread, intent);
    }

    public boolean getShouldCallActivityConfigChangeState(boolean shouldReportChange) {
        boolean configChange = shouldReportChange || this.mShouldReportExtraConfigChange;
        this.mShouldReportExtraConfigChange = false;
        return configChange;
    }

    public void enableDoFrameOpt(boolean enable) {
        sDoFrameOptEnabled = enable;
    }

    public boolean shouldConfigChangeByMultiSystem(boolean change, int realConfigChange, int diff, String pkgName) {
        if (!change && (realConfigChange & diff) != 0 && "com.android.launcher".equals(pkgName)) {
            Slog.d("ActivityThread", "performActivityConfigurationChanged no relaunch need reportChange");
            this.mShouldReportExtraConfigChange = true;
            return true;
        }
        return false;
    }

    public boolean isWindowModeChanged(int currentMode, int newMode, String packageName) {
        List zoomPackageList = Arrays.asList(this.mBase.getSystemContext().getResources().getStringArray(201785416));
        if (zoomPackageList != null && zoomPackageList.contains(packageName)) {
            Slog.d("ActivityThread", "Avoid updating and notifying config for these zoom window packages ");
            return false;
        }
        if (currentMode != 100 || newMode == 100) {
            return false;
        }
        this.mShouldReportExtraConfigChange = true;
        return true;
    }

    public void handleLaunchActivity() {
        this.mLaunchActivityStartTime = System.nanoTime();
        try {
            OplusActivityManager.getInstance().setSceneActionTransit("", "OSENSE_ACTION_ACTIVITY_START", 600);
        } catch (Exception ex) {
            Log.e("ActivityThread", "Exception = " + ex);
        }
    }

    public void reportBindApplicationFinishedInActivityThread(Application app, ApplicationInfo ai) {
        try {
            OplusActivityManager.getInstance().hookAfterBindApplicationFinished(app.getPackageName(), app.getUserId(), Process.myPid(), Process.myUid(), Application.getProcessName());
        } catch (Exception ex) {
            Slog.e("ActivityThread", "Exception = " + ex);
        }
        if (OplusDebug.DEBUG_SYSTRACE_TAG && this.mBase.getLooper() != null) {
            this.mBase.getLooper().setTraceTag(64L);
        }
        initVersionInfo(ai);
    }

    public void setDynamicalLogEnable(boolean enable) {
        ActivityDynamicLogHelper.setDynamicalLogEnable(enable);
    }

    public void enableDynamicalLogIfNeed() {
        ActivityDynamicLogHelper.enableDynamicalLogIfNeed();
    }

    public void setDynamicalLogConfig(List<String> configs) {
        AppDynamicalLogEnabler.getInstance().setDynamicalLogConfig(configs);
    }

    public void initDisplayCompat(ApplicationInfo ai, CompatibilityInfo ci) {
        ((IOplusAutoResolutionFeature) OplusFeatureCache.getOrCreate(IOplusAutoResolutionFeature.DEFAULT, new Object[0])).initDisplayCompat(ai, ci);
    }

    public void onDisplayChanged(int displayId) {
        if (!"com.android.systemui".equals(ActivityThread.currentPackageName()) && !AUTONAVI_PKG.equals(ActivityThread.currentPackageName()) && (displayId == 2020 || displayId >= 10000)) {
            SystemSensorManager.mInMirage = true;
        } else {
            SystemSensorManager.mInMirage = false;
        }
    }

    public boolean isTopApp() {
        return this.mIsTopApp;
    }

    public void setTopApp(boolean topApp) {
        this.mIsTopApp = topApp;
    }

    public boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
        switch (code) {
            case 10005:
                data.enforceInterface(IOplusApplicationThread.DESCRIPTOR);
                boolean on = 1 == data.readInt();
                setZoomSensorState(on);
                return true;
            case 10006:
                data.enforceInterface(IOplusApplicationThread.DESCRIPTOR);
                final int level = data.readInt();
                Handler.getMain().post(new Runnable() { // from class: android.app.OplusActivityThreadExtImpl$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        OplusActivityThreadExtImpl.lambda$onTransact$0(level);
                    }
                });
                return true;
            case 10007:
                data.enforceInterface(IOplusApplicationThread.DESCRIPTOR);
                final OplusBracketModeUnit bracketModeUnit = (OplusBracketModeUnit) data.readParcelable(OplusBracketModeUnit.class.getClassLoader());
                Handler.getMain().post(new Runnable() { // from class: android.app.OplusActivityThreadExtImpl$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        OplusViewMirrorManager.getInstance().initBracketModeUnitDataSource(OplusBracketModeUnit.this);
                    }
                });
                return true;
            case 10008:
                data.enforceInterface(IOplusApplicationThread.DESCRIPTOR);
                final Bundle bundle = data.readBundle(getClass().getClassLoader());
                final IBinder iBinder = data.readStrongBinder();
                Handler.getMain().post(new Runnable() { // from class: android.app.OplusActivityThreadExtImpl$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        OplusActivityThreadExtImpl.this.lambda$onTransact$2(bundle, iBinder);
                    }
                });
                return true;
            case 10009:
                data.enforceInterface(IOplusApplicationThread.DESCRIPTOR);
                final String reason = data.readString();
                new Thread(new Runnable() { // from class: android.app.OplusActivityThreadExtImpl$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        OplusActivityThreadExtImpl.this.lambda$onTransact$3(reason);
                    }
                }, "oplus_force_gc_t").start();
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$onTransact$0(int level) {
        boolean success = WindowManagerGlobal.getInstance().getWrapper().trimMemoryIfAllowed(level);
        Slog.d("ActivityThread", "do gfx trim " + level + (success ? " success" : " failed"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTransact$2(Bundle bundle, IBinder iBinder) {
        ((IOplusViewExtractManager) OplusFeatureCache.getOrCreate(IOplusViewExtractManager.DEFAULT, new Object[0])).extractViewBundle(bundle, this.mBase, iBinder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onTransact$3(String reason) {
        EventLog.writeEvent(FORCE_GC_EVENT_TAG_ID, reason);
        Runtime.getRuntime().gc();
        handleAfterForceGc(reason);
    }

    private void handleAfterForceGc(String reason) {
        if ("athena-abmem-gc".equals(reason)) {
            if (this.mDalvikMax <= 0) {
                if (ActivityThread.DEBUG_MEMORY_TRIM) {
                    Log.d("ActivityThread", "dalvikMax <= 0, stop data reporting");
                }
            } else {
                Runtime runtime = Runtime.getRuntime();
                long curDalvikUsed = runtime.totalMemory() - runtime.freeMemory();
                int curDalvikPercent = (int) ((100 * curDalvikUsed) / this.mDalvikMax);
                reportDalvikMem(curDalvikPercent, SystemClock.uptimeMillis(), curDalvikUsed);
            }
        }
    }

    private void setZoomSensorState(boolean isZoom) {
        Slog.d("ActivityThread", "setZoomSensorState: isZoom " + isZoom);
        SystemSensorManagerExtImpl.sInZoomWindow = isZoom;
    }

    public final boolean hasImportMessage() {
        return this.mExecuteTransaction;
    }

    public void setImportMessage(boolean isFirstFrame) {
        this.mExecuteTransaction = isFirstFrame;
    }

    public Set<String> getResumedActivities() {
        return this.mResumedActivities;
    }

    public void handleResumeActivity(String activityName) {
        this.mResumedActivities.add(activityName);
        this.mResumeActivityStartTime = System.nanoTime();
        this.mCurrActivityName = activityName;
        ScrOptController.getInstance().getSceneManager().updateCurrentActivity(activityName);
    }

    public void handlePauseActivity(String activityName) {
        this.mResumedActivities.remove(activityName);
        this.mPauseActivityStartTime = System.nanoTime();
        Choreographer choreographer = Choreographer.getMainThreadInstance();
        if (choreographer != null && choreographer.mChoreographerExt != null) {
            choreographer.mChoreographerExt.makePauseActivityEnd();
        }
        if (activityName != null && activityName.equals(this.mCurrActivityName)) {
            this.mCurrActivityName = null;
            ScrOptController.getInstance().getSceneManager().updateCurrentActivity(null);
        }
    }

    public void setLifecycleState(int state) {
        if (state == 1) {
            this.mOnCreateState = true;
            return;
        }
        if (Choreographer.getMainThreadInstance() == null) {
            Choreographer.getInstance();
        }
        Choreographer choreographer = Choreographer.getMainThreadInstance();
        if (choreographer != null && choreographer.mChoreographerExt != null) {
            choreographer.mChoreographerExt.setLifecycleState(state, this.mOnCreateState, this.mLaunchActivityStartTime, this.mResumeActivityStartTime, this.mPauseActivityStartTime);
            this.mOnCreateState = false;
            this.mLaunchActivityStartTime = 0L;
            this.mResumeActivityStartTime = 0L;
            this.mPauseActivityStartTime = 0L;
        }
    }

    public String getCurrentActivityName() {
        return this.mCurrActivityName;
    }

    public void asyncReportFrames(long skippedFrames) {
        if (this.mFreezeEnable && skippedFrames >= this.mSkipFramesCnt) {
            long curTime = SystemClock.uptimeMillis();
            if (curTime - this.mLastFreezeTime >= this.mFreezeDuration) {
                try {
                    OplusActivityManager.getInstance().asyncReportFrames(ActivityThread.currentPackageName(), (int) skippedFrames);
                } catch (RemoteException e) {
                    Slog.e("ActivityThread", "asyncReportFrames ERROR");
                }
                this.mLastFreezeTime = curTime;
            }
        }
    }

    public void initCompactApplicationInfo(ApplicationInfo ai) {
        OplusFeatureCache.getOrCreate(IOplusCompactWindowAppManager.DEFAULT, new Object[0]).initCompactApplicationInfo(ai);
        OplusTaskBarUtils.getInstance().initTaskBarApplicationInfo(ai);
    }

    public boolean shouldInterceptConfigForSplit(IBinder token, Configuration config, Configuration newConfig, Configuration overrideConfig, boolean displayChanged, Boolean configChanged) {
        boolean z;
        if ((configChanged != null && !OplusSplitScreenManager.getInstance().isInSplitScreenMode()) || newConfig.windowConfiguration.getWindowingMode() != 6 || config == null || displayChanged || !ResourcesManager.getInstance().isSameResourcesOverrideConfig(token, overrideConfig)) {
            return false;
        }
        Activity activity = (token == null || this.mBase == null) ? null : this.mBase.getActivity(token);
        if (activity != null && FlexibleWindowManager.getInstance().isSupportPocketStudio(activity)) {
            return false;
        }
        int origRot = config.windowConfiguration.getDisplayRotation();
        int newRot = newConfig.windowConfiguration.getDisplayRotation();
        if (newRot == -1 || origRot == -1) {
        }
        if (origRot == newRot) {
            z = false;
        } else {
            z = true;
        }
        boolean rotationChanged = z;
        if (rotationChanged || configChanged.booleanValue()) {
            return false;
        }
        return true;
    }

    public int excludeExtConfigDiff(int diff) {
        if ((268435456 & diff) != 0) {
            return (-268435457) & diff;
        }
        return diff;
    }

    public boolean shouldSendConfigration(Configuration currentConfig, Configuration newConfig, IBinder token) {
        Activity activity = (token == null || this.mBase == null) ? null : this.mBase.getActivity(token);
        return OplusCompactWindowManager.getInstance().shouldSendConfigration(currentConfig, newConfig, token, activity);
    }

    public void hookHandleBindApplication(ActivityThread.AppBindData data, Context context) {
        getAutoLayoutManager().hookHandleBindApplication(data.appInfo, context);
        getRGBNormalizeManager().hookHandleBindApplication(data.appInfo);
        getScrollToTopManager().setIsInWhiteList(data.appInfo.mApplicationInfoExt.isInScrollToTopWhiteList());
        getScrollToTopManager().setNeedShowGuidePopup(data.appInfo.mApplicationInfoExt.isNeedShowScrollToTopGuidePopup());
        getScrollManager().hookHandleBindApplication(data.appInfo);
        OplusFeatureCache.getOrCreate(IOplusCompactWindowAppManager.DEFAULT, new Object[0]).registerDeviceStateCallBack(data.appInfo, context);
        ((IOplusViewDebugManager) OplusFeatureCache.getOrCreate(IOplusViewDebugManager.mDefault, new Object[0])).markOnBindApplication(data.appInfo);
        FlexibleWindowManager.getInstance().hookHandleBindApplication(data.config);
        Bundle applicationBundle = data.appInfo.mApplicationInfoExt.getResourcesManagerExtraBundle();
        if (applicationBundle != null) {
            String resourcesCacheList = applicationBundle.getString("resources_cache_list", "");
            ResourcesManagerExtImpl.setResourcesCacheList(resourcesCacheList);
        }
        try {
            Bundle viewDragBundle = data.appInfo.mApplicationInfoExt.getViewDragExtraBundle();
            if (viewDragBundle != null) {
                OplusViewDragManager.PackageDragConfig config = (OplusViewDragManager.PackageDragConfig) viewDragBundle.getParcelable(IOplusViewDragManager.VIEW_DRAG_PACKAGE_BUNDLE_KEY, OplusViewDragManager.PackageDragConfig.class);
                ((IOplusViewDragManager) OplusFeatureCache.getOrCreate(IOplusViewDragManager.DEFAULT, new Object[0])).setDragConfig(config);
                OplusViewDragManager.PackageDragConfig otherConfig = (OplusViewDragManager.PackageDragConfig) viewDragBundle.getParcelable(IOplusViewDragManager.SMART_LOOP_PACKAGE_BUNDLE_KEY, OplusViewDragManager.PackageDragConfig.class);
                ((IOplusViewDragManager) OplusFeatureCache.getOrCreate(IOplusViewDragManager.DEFAULT, new Object[0])).setOtherDragConfig(otherConfig);
                IBinder iRomBinder = viewDragBundle.getBinder(IOplusViewDragManager.SMART_LOOP_SERVICE_BINDER_KEY);
                if (iRomBinder != null) {
                    ((IOplusViewDragManager) OplusFeatureCache.getOrCreate(IOplusViewDragManager.DEFAULT, new Object[0])).setRomBinder(iRomBinder);
                }
            }
            ((IOplusViewDragManager) OplusFeatureCache.getOrCreate(IOplusViewDragManager.DEFAULT, new Object[0])).init(context);
        } catch (Exception e) {
            Log.e(TAG, "Failed to parse DragConfig, errorMsg = " + e.getMessage(), e);
        }
        DynamicFrameRateManagerImpl.getInstance().initDynamicFrameRateConfig(data.appInfo, context);
    }

    public void hookPerformLaunchActivity(ActivityInfo activityInfo, Configuration configuration) {
        getAutoLayoutManager().hookPerformLaunchActivity(activityInfo, configuration);
        getRGBNormalizeManager().hookPerformLaunchActivity(activityInfo);
        ((IOplusViewDebugManager) OplusFeatureCache.getOrCreate(IOplusViewDebugManager.mDefault, new Object[0])).hookActivity(activityInfo);
    }

    public void hookPerformResumeActivity(ActivityInfo activityInfo, Configuration configuration) {
        getAutoLayoutManager().hookPerformResumeActivity(activityInfo, configuration);
        getRGBNormalizeManager().hookPerformResumeActivity(activityInfo);
        ((IOplusViewDebugManager) OplusFeatureCache.getOrCreate(IOplusViewDebugManager.mDefault, new Object[0])).hookActivity(activityInfo);
        ((IOplusViewDragManager) OplusFeatureCache.getOrCreate(IOplusViewDragManager.DEFAULT, new Object[0])).updateSetting();
    }

    public void hookConfigurationChangedActivity(ActivityInfo activityInfo, Configuration configuration) {
        getAutoLayoutManager().hookConfigurationChangedActivity(activityInfo, configuration);
    }

    private IOplusAutoLayoutManager getAutoLayoutManager() {
        return (IOplusAutoLayoutManager) OplusFeatureCache.getOrCreate(IOplusAutoLayoutManager.mDefault, new Object[0]);
    }

    public void hookApplication(Application app) {
        getAutoLayoutManager().hookApplication(app);
        ((IOplusViewCacheManager) OplusFeatureCache.getOrCreate(IOplusViewCacheManager.DEFAULT, new Object[0])).init(app);
    }

    private IOplusScrollToTopManager getScrollToTopManager() {
        return (IOplusScrollToTopManager) OplusFeatureCache.getOrCreate(IOplusScrollToTopManager.DEFAULT, new Object[0]);
    }

    private IOplusRGBNormalizeManager getRGBNormalizeManager() {
        return (IOplusRGBNormalizeManager) OplusFeatureCache.getOrCreate(IOplusRGBNormalizeManager.DEFAULT, new Object[0]);
    }

    private IOplusScrollManager getScrollManager() {
        return (IOplusScrollManager) OplusFeatureCache.getOrCreate(IOplusScrollManager.mDefault, new Object[0]);
    }

    public void enableActivityThreadLog(ActivityThread activityThread) {
        String activitylog = SystemProperties.get("persist.vendor.sys.activitylog", (String) null);
        if (activitylog != null && !activitylog.equals("")) {
            if (activitylog.indexOf(" ") != -1 && activitylog.indexOf(" ") + 1 <= activitylog.length()) {
                String option = activitylog.substring(0, activitylog.indexOf(" "));
                String enable = activitylog.substring(activitylog.indexOf(" ") + 1, activitylog.length());
                boolean isEnable = "on".equals(enable);
                if (option.equals("x")) {
                    enableActivityThreadLog(isEnable, activityThread);
                    return;
                }
                return;
            }
            SystemProperties.set("persist.vendor.sys.activitylog", "");
        }
    }

    public void enableActivityThreadLog(boolean isEnable, ActivityThread activityThread) {
        ActivityThread.localLOGV = isEnable;
        ActivityThread.DEBUG_MESSAGES = isEnable;
        ActivityThread.DEBUG_BROADCAST = isEnable;
        ActivityThread.DEBUG_RESULTS = isEnable;
        ActivityThread.DEBUG_BACKUP = isEnable;
        ActivityThread.DEBUG_CONFIGURATION = isEnable;
        ActivityThread.DEBUG_SERVICE = isEnable;
        ActivityThread.DEBUG_MEMORY_TRIM = isEnable;
        ActivityThread.DEBUG_PROVIDER = isEnable;
        ActivityThread.DEBUG_ORDER = isEnable;
    }

    public void enableProcessMainThreadLooperLog() {
        Slog.v("ActivityThread", "enableMainThreadLooperLog:" + this.mBase.getProcessName() + ", mLooper=" + this.mBase.getLooper());
        if (this.mBase.getLooper() != null) {
            this.mBase.getLooper().setMessageLogging(new Printer() { // from class: android.app.OplusActivityThreadExtImpl$$ExternalSyntheticLambda4
                @Override // android.util.Printer
                public final void println(String str) {
                    Slog.v("ActivityThread", "main thread looper msg: " + str);
                }
            });
        }
    }

    public boolean isZoomSupportMultiWindow(Activity activity, int windowingMode) {
        if (windowingMode != 100) {
            return false;
        }
        if (this.mIsZoomSupportMultiWindow == null) {
            this.mIsZoomSupportMultiWindow = Boolean.valueOf(OplusZoomWindowManager.getInstance().isZoomSupportMultiWindow(activity.getPackageName(), activity.getComponentName()));
        }
        return this.mIsZoomSupportMultiWindow.booleanValue();
    }

    public void performConfigurationChangedForActivity(Activity activity, Configuration newConfiguration) {
        activity.getWrapper().getExtImpl().onScenarioChanged(newConfiguration);
    }

    public boolean handleScenarioChangeInPocketStudioIfNeeded(Activity activity, Configuration newConfiguration) {
        if (activity == null) {
            return false;
        }
        int extraDiff = activity.mCurrentConfig.diffPublicOnly(newConfiguration);
        boolean scenarioChanged = (524288 & extraDiff) != 0;
        boolean isSupportSplitScreenWindowingMode = activity.getWrapper().getExtImpl().isSupportSplitScreenWindowingMode();
        if (!scenarioChanged || (!isSupportSplitScreenWindowingMode && !forceDispatchMultiWindowModeChanged(activity, newConfiguration))) {
            return false;
        }
        boolean isInMultiWindowMode = activity.getWrapper().getExtImpl().isInMultiWindowModeInPocketStudio();
        activity.dispatchMultiWindowModeChanged(isInMultiWindowMode, newConfiguration);
        return true;
    }

    private boolean forceDispatchMultiWindowModeChanged(Activity activity, Configuration newConfiguration) {
        return activity.getWrapper().getExtImpl().isFlexibleTaskAndHasCaption() && newConfiguration.getOplusExtraConfiguration().getScenario() == 1 && activity.mCurrentConfig.getOplusExtraConfiguration().getScenario() == 2;
    }

    public void enableBitmapTracking() {
        boolean bPreVersion = SystemProperties.get("ro.build.version.ota", "ota_version").contains("PRE");
        boolean bReleaseType = SystemProperties.getBoolean("ro.build.release_type", false);
        boolean bEnabled = bPreVersion || !bReleaseType;
        this.mCommercialVersion = bReleaseType && !bPreVersion;
        if (bEnabled) {
            Bitmap.enableTracking(1);
        } else {
            Bitmap.enableTracking(0);
        }
    }

    public String dumpBitmapTrackingInfo() {
        return "\n" + Bitmap.dump(1) + "\n";
    }

    public boolean isCommercialVersion() {
        return this.mCommercialVersion;
    }

    private void checkUpdateDalvikSyncConfig() {
        String config = SystemProperties.get(PROP_DALVIK_SYNC_CONFIG);
        if (TextUtils.isEmpty(config)) {
            this.mDalvikSyncFeatureOn = false;
            return;
        }
        int curConfigHashCode = config.hashCode();
        if (curConfigHashCode != this.mLastDalvikSyncConfigHashCode) {
            this.mLastDalvikSyncConfigHashCode = curConfigHashCode;
            if ("disable".equals(config)) {
                this.mDalvikSyncFeatureOn = false;
            } else {
                this.mDalvikSyncFeatureOn = parseDalvikSyncConfig(config);
            }
        }
    }

    private boolean parseDalvikSyncConfig(String config) {
        String[] dalvikConfig = config.split(DALVIK_SYNC_CONFIG_SEPARATOR);
        if (dalvikConfig.length < 5) {
            return false;
        }
        try {
            this.mLowSyncPercent = Integer.parseInt(dalvikConfig[0]);
            this.mHighSyncPercent = Integer.parseInt(dalvikConfig[1]);
            this.mLowCheckOrSyncInv = Integer.parseInt(dalvikConfig[2]);
            this.mHighCheckOrSyncInv = Integer.parseInt(dalvikConfig[3]);
            this.mFrequentGcMinMatchCount = Integer.parseInt(dalvikConfig[4]);
            return true;
        } catch (Exception e) {
            if (ActivityThread.DEBUG_MEMORY_TRIM) {
                Log.e("ActivityThread", "parse dalvik sync config error: ", e);
            }
            return false;
        }
    }

    private boolean isFrequentGcScene(long curTime) {
        if (this.mHighCheckOrSyncInv <= 0 || this.mFrequentGcMinMatchCount <= 0) {
            return false;
        }
        if (this.mGcRunTimeQueue == null) {
            this.mGcRunTimeQueue = new ArrayDeque<>(this.mFrequentGcMinMatchCount);
        }
        this.mGcRunTimeQueue.add(Long.valueOf(curTime));
        if (this.mGcRunTimeQueue.size() >= this.mFrequentGcMinMatchCount) {
            Long oldestOne = this.mGcRunTimeQueue.poll();
            boolean report = oldestOne != null && oldestOne.longValue() >= curTime - ((long) this.mHighCheckOrSyncInv);
            if (report && curTime - this.mLastReportFrequentGcTime >= this.mHighCheckOrSyncInv && curTime - this.mLastReportWarningDalvikTime >= this.mHighCheckOrSyncInv) {
                this.mLastReportFrequentGcTime = curTime;
                return true;
            }
        }
        return false;
    }

    private void reportDalvikMem(int percent, long uptime, long used) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("pkgName", this.mBase.mBoundApplication.appInfo.packageName);
            bundle.putInt("uid", this.mBase.mBoundApplication.appInfo.uid);
            bundle.putString("procName", this.mBase.getProcessName());
            bundle.putLong("appCreatedUptime", this.mAppCreatedUptime);
            if (ActivityThread.DEBUG_MEMORY_TRIM) {
                try {
                } catch (RemoteException e) {
                    e = e;
                    Slog.e("ActivityThread", "asyncReportDalvikMem error: ", e);
                    return;
                }
                try {
                    Log.d("ActivityThread", "async dalvik event max=" + this.mDalvikMax + ", used=" + used + "(" + percent + ")");
                } catch (RemoteException e2) {
                    e = e2;
                    Slog.e("ActivityThread", "asyncReportDalvikMem error: ", e);
                    return;
                }
            }
            OplusActivityManager.getInstance().asyncReportDalvikMem(bundle, Process.myPid(), this.mDalvikMax, used, uptime);
        } catch (RemoteException e3) {
            e = e3;
        }
    }

    private void checkIfReportWarningDalvikMem(int percent, long curTime, long used, long checkInv) {
        if (curTime - this.mLastReportWarningDalvikTime >= checkInv) {
            this.mLastReportWarningDalvikTime = curTime;
            this.mHasReportedWarningDalvik = true;
            reportDalvikMem(percent, curTime, used);
        }
    }

    private void checkIfReportNormalDalvikMem(int percent, long curTime, long used) {
        if (this.mHasReportedWarningDalvik) {
            reportDalvikMem(percent, curTime, used);
            this.mHasReportedWarningDalvik = false;
        }
    }

    public void asyncReportDalvikMem() {
        boolean frequentGc;
        if (this.mDalvikMax <= 0) {
            return;
        }
        checkUpdateDalvikSyncConfig();
        if (!this.mDalvikSyncFeatureOn) {
            this.mGcRunTimeQueue = null;
            return;
        }
        long curTime = SystemClock.uptimeMillis();
        if (curTime >= this.mNextExpectedTime) {
            frequentGc = false;
        } else {
            boolean frequentGc2 = isFrequentGcScene(curTime);
            if (frequentGc2) {
                frequentGc = frequentGc2;
            } else {
                return;
            }
        }
        Runtime runtime = Runtime.getRuntime();
        long curDalvikUsed = runtime.totalMemory() - runtime.freeMemory();
        int curDalvikPercent = (int) ((100 * curDalvikUsed) / this.mDalvikMax);
        if (frequentGc && ActivityThread.DEBUG_MEMORY_TRIM) {
            Log.d("ActivityThread", "report frequent gc event max=" + this.mDalvikMax + ", used=" + curDalvikUsed + "(" + curDalvikPercent + ")");
        }
        long checkInv = curDalvikPercent < this.mHighSyncPercent ? this.mLowCheckOrSyncInv : this.mHighCheckOrSyncInv;
        this.mNextExpectedTime = curTime + checkInv;
        if (curDalvikPercent < this.mLowSyncPercent) {
            checkIfReportNormalDalvikMem(curDalvikPercent, curTime, curDalvikUsed);
        } else {
            checkIfReportWarningDalvikMem(curDalvikPercent, curTime, curDalvikUsed, checkInv);
        }
    }

    public static boolean isMirageWindowDisplayId(int displayId) {
        if (displayId == 2020 || displayId >= 10000) {
            return true;
        }
        return false;
    }

    public int needChangeDiff(int diff, int lastDisplayId, int newDisplayId) {
        if (isMirageWindowDisplayId(lastDisplayId) || isMirageWindowDisplayId(newDisplayId)) {
            Slog.d("TAG", " mirage display clear CONFIG_COLOR_MODE and CONFIG_TOUCHSCREEN change for ActivityThread");
            return changeConfigDiff(diff);
        }
        return diff;
    }

    public void setConfigurationAndResourceManager(Configuration configuration, ResourcesManager resourcesManager) {
        this.mConfiguration = configuration;
        this.mResourcesManager = resourcesManager;
    }

    public Configuration getConfiguration() {
        return this.mConfiguration;
    }

    public ResourcesManager getResourcesManager() {
        return this.mResourcesManager;
    }

    public void extractBundleDataIfNeeded(Bundle bundle) {
        this.mDisplayId = -1;
        if (bundle.containsKey("display")) {
            this.mDisplayId = bundle.getInt("display");
            bundle.remove("display");
        }
        if (bundle.getBoolean(MODIFY_MAX_BOUNDS, false)) {
            this.mIsNeedModifyMaxBounds = true;
        }
        if (bundle.getBoolean(NOT_SUPPORT_FULLSCREEN_BAR_OF_ZOOM, false)) {
            this.mIsInZoomFullBarWhiteList = true;
        }
        if (bundle.getInt(MODIFY_MAX_BOUNDS_ORIENTATION) != -1) {
            this.mModifyMaxBoundsOrientation = bundle.getInt(MODIFY_MAX_BOUNDS_ORIENTATION);
        }
        List<Parcelable> darkModeParcelable = bundle.getParcelableArrayList("dark_mode_list");
        OplusDarkModeManager.setDarkModeData(darkModeParcelable);
    }

    public void applyConfigurationToAppResourcesLocked(ResourcesManager resourcesManager, Context app, int displayId, Configuration config, boolean needToJudge) {
        if (!needToJudge || ((app == null || !isMirageWindowDisplayId(app.getDisplayId())) && !isMirageWindowDisplayId(displayId))) {
            this.mDisplayId = displayId;
        }
        applyConfigurationToAppResourcesLocked(resourcesManager, app, config);
    }

    public void applyDisplayChangeForNonActivityRoots(int preDisplayId, int newDisplayId, ActivityThread.ActivityClientRecord r, ViewRootImpl activityRoot) {
        Context rootContext;
        if (activityRoot == null || activityRoot.getWrapper().getContext() == null) {
            return;
        }
        if (newDisplayId >= 10000 || preDisplayId >= 10000) {
            ArrayList<ViewRootImpl> rootViews = WindowManagerGlobal.getInstance().getRootViews(r.token);
            Iterator<ViewRootImpl> it = rootViews.iterator();
            while (it.hasNext()) {
                ViewRootImpl root = it.next();
                if (root != null && root != activityRoot && (rootContext = root.getWrapper().getContext()) != null) {
                    boolean rootIsActivity = (rootContext instanceof Activity) && ((Activity) rootContext) == r.activity;
                    boolean rootBaseIsActivity = (rootContext instanceof ContextWrapper) && ((ContextWrapper) rootContext).getBaseContext() != null && ((ContextWrapper) rootContext).getBaseContext().equals(r.activity);
                    boolean activityBaseIsRoot = r.activity.getBaseContext() != null && r.activity.getBaseContext().equals(rootContext);
                    if (rootIsActivity || rootBaseIsActivity || activityBaseIsRoot) {
                        Slog.v("ActivityThread", " update activity related windows r:" + r.activityInfo.name + ", newDisplayId=" + newDisplayId + ", rootIsActivity=" + rootIsActivity + ", rootBaseIsActivity=" + rootBaseIsActivity + ", activityBaseIsRoot=" + activityBaseIsRoot + ", root=" + root);
                        root.updateConfiguration(newDisplayId);
                    }
                }
            }
        }
    }

    public void applyConfigurationToAppResourcesLocked(ResourcesManager resourcesManager, Context app, Configuration config) {
        resourcesManager.mIResourcesManagerExt.applyConfigurationToAppResourcesLocked(app, this.mDisplayId, config, resourcesManager.getWrapper().getResourceReferences());
    }

    public void resetDisplayId() {
        this.mDisplayId = -1;
    }

    public int getDisplayId() {
        return this.mDisplayId;
    }

    public boolean isSecondDisplay(int displayId) {
        return displayId == 1;
    }

    public boolean isNeedModifyMaxBounds() {
        return this.mIsNeedModifyMaxBounds;
    }

    public int getModifyMaxBoundsOrientation() {
        return this.mModifyMaxBoundsOrientation;
    }

    public boolean isInZoomFullBarWhiteList() {
        return this.mIsInZoomFullBarWhiteList;
    }

    public void updateSystemUIOrientation(ConfigurationController configurationController, Configuration updatedConfig, Configuration globalConfig) {
        Configuration config = configurationController.getConfiguration();
        if ("com.android.systemui".equals(ActivityThread.currentPackageName()) && updatedConfig == null && config != null && (globalConfig.diffPublicOnly(config) & 128) != 0) {
            Log.d("ActivityThread", "updateSystemUIOrientation: " + globalConfig);
            this.mBase.sendMessage(118, globalConfig);
        }
    }

    public void updateDisplayIfNeed(Application application, int displayId, Configuration overrideConfig) {
        boolean isSuitableApplication = false;
        boolean isValidDisplay = displayId == 0 || isSecondDisplay(displayId) || overrideConfig.getOplusExtraConfiguration().isPuttDisplay();
        if (application != null && !PACKAGE_SYSTEM_IGNORE_UPDATE_DISPLAY.contains(application.getPackageName())) {
            isSuitableApplication = true;
        }
        if (isSuitableApplication && isValidDisplay && application.getDisplayId() != displayId) {
            Slog.d("ActivityThread", "updateDisplayIfNeed update displayId to " + displayId);
            this.mDisplayId = displayId;
            application.updateDisplay(this.mDisplayId);
        }
    }

    public void hookResumeActivity(String className, boolean finished, int lifecycleState) {
        Slog.d("ActivityThread", className + " checkFinished=" + finished + " " + lifecycleState);
        Trace.traceBegin(64L, className + " hookFinished=" + finished + " " + lifecycleState);
        Trace.traceEnd(64L);
    }

    public boolean isPerfMonitorEnable() {
        return StrictMode.isPerfMonitorEnable();
    }

    public boolean enlargeHeapGrowthLimit(String pkgName) {
        OplusPackageManager pm = new OplusPackageManager();
        if (pkgName == null) {
            return false;
        }
        try {
            boolean isEnlargeHeapApp = pm.inOplusStandardWhiteList("sys_launch_opt_whitelist", 4, pkgName);
            if (isEnlargeHeapApp) {
                Class vmRuntime = Class.forName("dalvik.system.VMRuntime");
                Method getRuntime = vmRuntime.getMethod("getRuntime", null);
                Object obj = getRuntime.invoke(null, null);
                Method enlargeHeapGrowthLimit = vmRuntime.getMethod("enlargeHeapGrowthLimit", null);
                enlargeHeapGrowthLimit.invoke(obj, null);
            }
            return isEnlargeHeapApp;
        } catch (NoSuchMethodException e) {
            Slog.d("ActivityThread", e.toString());
            return false;
        } catch (Exception e2) {
            Slog.d("ActivityThread", e2.toString());
            return false;
        }
    }

    public Configuration getFakeDisplayConfiguration() {
        return this.mFakeDisplayConfiguration;
    }

    public int hookCreateBaseContextForActivity(Application application, ActivityThread.ActivityClientRecord r, int displayId) {
        if (!FlexibleWindowManager.getInstance().hasFSDFeature()) {
            return displayId;
        }
        if (application != null && application.getBaseContext() != null && r != null && displayId == 0) {
            Set<String> tokens = LOCAL_START_TOKENS.get(application.getPackageName());
            boolean isLocalStartToken = tokens != null && tokens.contains(r.embeddedID);
            Context applicationContext = application.getApplicationContext();
            if (isLocalStartToken && applicationContext != null) {
                Configuration config = applicationContext.getResources().getConfiguration();
                int scenario = config != null ? config.getOplusExtraConfiguration().getScenario() : 0;
                if (scenario == 3) {
                    Slog.d("ActivityThread", "hookCreateBaseContextForActivity: 1");
                    return 1;
                }
            }
        }
        return displayId;
    }

    public void handleRelaunchActivityConfig(ActivityThread.ActivityClientRecord ac, ActivityThread thread) {
        if (ac != null && thread != null && thread.getSystemContext() != null && ac.activity != null) {
            DisplayInfo lastDisplay = new DisplayInfo();
            DisplayInfo currentDisplay = new DisplayInfo();
            ac.activity.getDisplay().getDisplayInfo(lastDisplay);
            thread.getSystemContext().getDisplay().getDisplayInfo(currentDisplay);
            Slog.d("ActivityThread", "lastDisplayInfo is: " + lastDisplay + " currentDisplay is: " + currentDisplay);
            if (lastDisplay.displayId == 1 && currentDisplay.displayId == 0 && lastDisplay.state == 1 && currentDisplay.state == 2) {
                Slog.d("ActivityThread", "handleRelaunchActivityConfig, activity config is: " + ac.overrideConfig + " application config is: " + thread.getConfiguration());
                ac.overrideConfig.updateFrom(thread.getConfiguration());
            }
        }
    }

    public int getLabApplicationDisplayId(Application application, ActivityThread.ActivityClientRecord activityClientRecord, Configuration activityConfig, Configuration overrideConfig) {
        if (application != null && activityClientRecord != null && activityConfig != null && overrideConfig != null) {
            int currentDisplayId = application.getDisplayId();
            int preDisplayId = activityClientRecord.activity.getDisplayId();
            String packageName = application.getPackageName();
            boolean isWechat = packageName != null && packageName.equals(TENCENT_MM_PACKAGE_NAME);
            boolean isLabScene = activityConfig.getOplusExtraConfiguration().getScenario() == 3 && overrideConfig.getOplusExtraConfiguration().getScenario() == 0;
            if (currentDisplayId == 0 && preDisplayId == 1 && isLabScene && isWechat) {
                Slog.d("ActivityThread", "getLabApplicationDisplayId: 0");
                return 0;
            }
            return -1;
        }
        return -1;
    }

    public boolean isDispatchConfigurationChanged(Configuration currentConfiguration, Configuration newConfiguration, Activity activity) {
        if (currentConfiguration != null && newConfiguration != null) {
            Rect currentappbounds = currentConfiguration.windowConfiguration.getAppBounds();
            Rect newappbounds = newConfiguration.windowConfiguration.getAppBounds();
            if (currentappbounds != null && newappbounds != null && !currentappbounds.equals(newappbounds) && newConfiguration.windowConfiguration.getWindowingMode() == 100 && currentConfiguration.windowConfiguration.getWindowingMode() == 100 && PACKAGE_ZOOM_IGNORE_DISPATCH_CONFIGURATIONCHANGED.contains(activity.getPackageName())) {
                if (loggingWhenFolding(newConfiguration)) {
                    Slog.d("ActivityThread", "FSS_isDispatchConfigurationChanged: return false");
                    return false;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public void hookUpdateProcessState(int state, int stateValue) {
        if (this.mBase != null && PACKAGES_RAISE_STATE_TO_TOP.contains(ActivityThread.currentPackageName()) && state != this.mVM_PROCESS_STATE_JANK_PERCEPTIBLE && stateValue <= 5) {
            getAppHeapManager().updateProcessState(this.mVM_PROCESS_STATE_JANK_PERCEPTIBLE, 2);
        } else {
            getAppHeapManager().updateProcessState(state, stateValue);
        }
    }

    public void hookBindApplication(ApplicationInfo ai) {
        if (ai == null || ai.mApplicationInfoExt == null) {
            return;
        }
        getAppHeapManager().setIsInWhiteList(ai.mApplicationInfoExt.isInAppHeapWhiteList(), ai.packageName);
    }

    private IOplusAppHeapManager getAppHeapManager() {
        return (IOplusAppHeapManager) OplusFeatureCache.getOrCreate(IOplusAppHeapManager.DEFAULT, new Object[0]);
    }

    public void setLastReportedConfig(Configuration configuration) {
        OplusFlexibleViewManager.setLastReportedConfig(configuration);
    }

    public void callGcSupression(int type, int time) {
        if (sIsSupressionFeatureEnabled) {
            try {
                sSupressionGC.invoke(sObj, Integer.valueOf(type), Integer.valueOf(time));
            } catch (Exception e) {
                Log.d("callGcSupression", e.toString());
            }
        }
    }

    public void callGcDesupression(int type) {
        if (sIsSupressionFeatureEnabled) {
            try {
                sDesupressionGC.invoke(sObj, Integer.valueOf(type));
            } catch (Exception e) {
                Log.d("callGcDesupression", e.toString());
            }
        }
    }

    public void setBackgroundBlurRadius(SurfaceControl.Transaction t, SurfaceControl parent, int radius) {
        Integer key = Integer.valueOf(parent.hashCode());
        SurfaceControl blurParamSurfaceControl = this.mBlurParamSurfaceControls.get(key);
        if (radius <= 0) {
            if (blurParamSurfaceControl != null) {
                Log.d("BlurSystemManager", "remove SurfaceControl");
                t.remove(blurParamSurfaceControl);
                this.mBlurParamSurfaceControls.remove(key);
                return;
            }
            return;
        }
        if (blurParamSurfaceControl == null) {
            Log.d("BlurSystemManager", "add SurfaceControl");
            SurfaceControl blurParamSurfaceControl2 = new SurfaceControl.Builder().setName(parent + "#BlurParamsSurface").setParent(parent).build();
            t.setBackgroundBlurRadius(blurParamSurfaceControl2, radius);
            t.setRelativeLayer(blurParamSurfaceControl2, parent, -1);
            t.show(blurParamSurfaceControl2);
            this.mBlurParamSurfaceControls.put(key, blurParamSurfaceControl2);
            return;
        }
        Log.d("BlurSystemManager", "use SurfaceControl");
        t.setBackgroundBlurRadius(blurParamSurfaceControl, radius);
    }

    public void hookDumpActivity(String prefix, PrintWriter pw, ActivityThread.ActivityClientRecord r) {
        if (r != null && r.activity != null) {
            pw.print(prefix + "r =");
            pw.println(r.getStateString());
            pw.print(prefix + "r.overrideConfig=");
            pw.println(r.overrideConfig);
            if (r.activity.getOverrideConfiguration() != null) {
                pw.print(prefix + "activity getOverrideConfiguration()=");
                pw.println(r.activity.getOverrideConfiguration());
            }
        }
    }

    public boolean loggingWhenFolding(Configuration configToReport) {
        return OplusFoldScreenSwitchUtils.loggingWhenFolding(configToReport);
    }

    public boolean skipGrabAppSplashScreen(ActivityThread.ActivityClientRecord r) {
        if (r.packageInfo == null || !"com.grabtaxi.driver2".equals(r.packageInfo.mPackageName) || r.activityInfo == null || r.activity == null || r.activity.getApplicationContext() == null) {
            return false;
        }
        Locale applicationLocale = r.activity.getApplicationContext().getResources().getConfiguration().getLocales().get(0);
        Locale activityLocale = r.activity.getResources().getConfiguration().getLocales().get(0);
        return applicationLocale != null && applicationLocale.getLanguage().contains(OplusDeepThinkerManager.ARG_ID) && activityLocale != null && activityLocale.getLanguage().contains("in");
    }
}
