package android.app;

import android.common.OplusFeatureCache;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.os.SystemProperties;
import android.util.Log;
import android.view.InputEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.Window;
import android.view.WindowManagerGlobal;
import android.view.debug.IOplusViewDebugManager;
import android.view.debug.OplusViewExtraInfoHelper;
import android.view.rgbnormalize.IOplusRGBNormalizeManager;
import android.view.viewcache.IOplusViewCacheManager;
import com.android.internal.policy.PhoneWindow;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.content.OplusFeatures;
import com.oplus.debug.InputLog;
import com.oplus.dynamicframerate.DynamicFrameRateManagerImpl;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.util.OplusTypeCastingHelper;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oplus.util.OplusLogUtil;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ActivityExtImpl implements IActivityExt {
    public static final int CALLERS_DEPTH = 5;
    private static final String HEALTH_CLIENT_ACTIVITY = "com.healthclientyw.activity/com.healthclientyw.KT_Activity.YiwuIndexActivity";
    private static final String TAG = "ActivityExtImpl";
    private Activity mBase;
    private static final List<ComponentName> RESIDENT_ACTIVITY_NAMES = List.of(new ComponentName("com.android.launcher", "com.android.launcher.Launcher"));
    private static Boolean sEnableAdaptiveSmoothAnim = null;
    private boolean mSupportSplitScreenWindowingMode = false;
    private boolean mInPocketStudioMultiWindowModeBlackList = false;
    private int mScenario = 0;
    private boolean mIsFlexibleTaskAndHasCaption = false;
    private boolean mIsAdjustInputMethod = false;
    private boolean mIsMinimized = false;
    private boolean mIsSupportMiniPermissionDialog = false;

    public ActivityExtImpl(Object base) {
        this.mBase = (Activity) base;
    }

    public void onCreateForActivity(Activity activity, Bundle savedInstanceState) {
        ((IOplusCommonInjector) OplusFeatureCache.getOrCreate(IOplusCommonInjector.DEFAULT, new Object[0])).onCreateForActivity(activity, savedInstanceState);
    }

    public boolean isLoggable() {
        return "true".equals(SystemProperties.get("persist.sys.assert.panic"));
    }

    public void hookForInputLogIsLevelVerbose(String msg) {
        if (InputLog.isLevelVerbose()) {
            InputLog.v(TAG, msg);
        }
    }

    public void hookForInputLogV(String msg) {
        InputLog.v(TAG, msg);
    }

    public void hookForInputLogOnTouchEvent(String localClassName, MotionEvent event) {
        if (InputLog.isLevelVerbose() && event.getAction() == 0) {
            InputLog.v(TAG, "dispatchTouch onTouchEvent not handled:" + event + ", to:" + localClassName);
        }
    }

    public void debugEventHandled(InputEvent event, String detail) {
        InputLog.debugEventHandled(TAG, event, detail);
    }

    public void osenseSendFling(MotionEvent ev, int duration) {
        try {
            OplusActivityManager.getInstance().sendFlingTransit(ev, duration);
        } catch (Exception ex) {
            Log.e(TAG, "Exception = " + ex);
        }
    }

    public boolean isAppDebuggable(boolean isAppDebuggable) {
        return isAppDebuggable && isLoggable();
    }

    public boolean shouldInterceptBackKeyForMultiSearch(IBinder token, KeyEvent event) {
        try {
            if (event.getKeyCode() == 4 && event.getAction() == 0 && OplusActivityTaskManager.getInstance().shouldInterceptBackKeyForMultiSearch(token, true)) {
                InputLog.debugEventHandled(TAG, event, "intercept by multi-search");
                return true;
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isZoomSupportMultiWindow(Activity activity, int windowingMode) {
        return windowingMode == 100 && activity != null && activity.getActivityThread() != null && activity.getActivityThread().mOplusActivityThreadExt.isZoomSupportMultiWindow(activity, windowingMode);
    }

    public void dumpViewExtraInfo(String prefix, PrintWriter writer) {
        OplusViewExtraInfoHelper.getInstance().dump(prefix, writer);
        DynamicFrameRateManagerImpl.getInstance().dump(writer, prefix);
    }

    public void onConfigurationChanged(Configuration newConfig) {
        updateCloseOnTouchOutside(newConfig);
    }

    public void onAttach() {
        updateCloseOnTouchOutside(this.mBase.mCurrentConfig);
        init();
        updateActivityName();
    }

    private void updateActivityName() {
        PhoneWindow window = this.mBase.getWindow();
        if (window instanceof PhoneWindow) {
            PhoneWindow phoneWindow = window;
            phoneWindow.getWrapper().getExtImpl().updateActivityName(this.mBase.getClass().getName());
        }
    }

    private void updateCloseOnTouchOutside(Configuration config) {
        Window window = this.mBase.getWindow();
        if (window != null && FlexibleWindowManager.isFlexibleActivity(config)) {
            boolean flexibleActivitySuitable = FlexibleWindowManager.isFlexibleActivitySuitable(config);
            window.getWrapper().getExtImpl().setCloseOnTouchOutForFlexible(flexibleActivitySuitable);
            if (OplusLogUtil.DEBUG_PANIC) {
                Log.d(TAG, "updateCloseOnTouchOutside: activity=" + this.mBase + " flexibleActivitySuitable=" + flexibleActivitySuitable + " callers=" + Debug.getCallers(5));
            }
        }
    }

    public boolean finishFlexibleActivityOnTouchOutside(IBinder token) {
        boolean flexibleActivitySuitable = false;
        Configuration configuration = this.mBase.mCurrentConfig;
        if (FlexibleWindowManager.isFlexibleActivity(configuration)) {
            flexibleActivitySuitable = FlexibleWindowManager.isFlexibleActivitySuitable(configuration);
        }
        if (flexibleActivitySuitable) {
            try {
                return OplusActivityManager.getInstance().finishFlexibleActivityOnTouchOutside(token);
            } catch (Exception ex) {
                Log.e(TAG, "Exception = " + ex);
                return false;
            }
        }
        return false;
    }

    public boolean isSupportFlexibleSubDisplay() {
        return FlexibleWindowManager.getInstance().hasFSDFeature();
    }

    public boolean isInMultiWindowModeInPocketStudio() {
        return this.mScenario > 0 && this.mScenario != 3 && this.mSupportSplitScreenWindowingMode;
    }

    public int getScenario() {
        return this.mScenario;
    }

    public boolean isMinimized() {
        return this.mIsMinimized;
    }

    public boolean isSupportSplitScreenWindowingMode() {
        return this.mSupportSplitScreenWindowingMode;
    }

    public boolean isFlexibleTaskAndHasCaption() {
        return this.mIsFlexibleTaskAndHasCaption;
    }

    public boolean isAdjustInputMethod() {
        return this.mIsAdjustInputMethod;
    }

    public void onScenarioChanged(Configuration newConfig) {
        OplusBaseConfiguration baseConfig = (OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, newConfig);
        if (baseConfig == null) {
            return;
        }
        int newScenario = baseConfig.mOplusExtraConfiguration.getScenario();
        if (this.mScenario != newScenario || this.mIsMinimized) {
            this.mScenario = newScenario;
            updateActivityConfig();
        }
    }

    public void init() {
        OplusBaseConfiguration baseConfig = (OplusBaseConfiguration) OplusTypeCastingHelper.typeCasting(OplusBaseConfiguration.class, this.mBase.mCurrentConfig);
        if (baseConfig != null) {
            this.mScenario = baseConfig.mOplusExtraConfiguration.getScenario();
        }
        if (this.mScenario > 0) {
            updateActivityConfig();
        }
        this.mIsSupportMiniPermissionDialog = OplusFeatureConfigManager.getInstacne().hasFeature("oplus.software.permission_intercept_enabled");
    }

    private void updateActivityConfig() {
        Bundle bundle = getActivityConfigs();
        this.mSupportSplitScreenWindowingMode = bundle.getBoolean(FlexibleWindowManager.KEY_SUPPORT_SPLIT_SCREEN_WINDOWING_MODE, false);
        this.mIsFlexibleTaskAndHasCaption = bundle.getBoolean(FlexibleWindowManager.KEY_LAUNCH_TASK_HAS_CAPTION, false);
        this.mIsAdjustInputMethod = bundle.getBoolean(FlexibleWindowManager.KEY_LAUNCH_TASK_ADJUST_INPUT_METHOD, false);
        this.mIsMinimized = bundle.getBoolean(FlexibleWindowManager.KEY_LAUNCH_TASK_IS_MINIMIZED, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0043, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (android.os.Trace.isTagEnabled(64) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.os.Bundle getActivityConfigs() {
        /*
            r6 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            r1 = 64
            boolean r3 = android.os.Trace.isTagEnabled(r1)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            if (r3 == 0) goto L12
            java.lang.String r3 = "getActivityConfigs"
            android.os.Trace.traceBegin(r1, r3)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
        L12:
            android.app.OplusActivityTaskManager r3 = android.app.OplusActivityTaskManager.getInstance()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            android.app.Activity r4 = r6.mBase     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            android.os.IBinder r4 = r4.getActivityToken()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            android.app.Activity r5 = r6.mBase     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            java.lang.String r5 = r5.getPackageName()     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            android.os.Bundle r3 = r3.getActivityConfigs(r4, r5)     // Catch: java.lang.Throwable -> L31 java.lang.Exception -> L33
            r0 = r3
            boolean r3 = android.os.Trace.isTagEnabled(r1)
            if (r3 == 0) goto L43
        L2d:
            android.os.Trace.traceEnd(r1)
            goto L43
        L31:
            r3 = move-exception
            goto L44
        L33:
            r3 = move-exception
            java.lang.String r4 = "ActivityExtImpl"
            java.lang.String r5 = "getActivityConfigs Exception "
            android.util.Log.e(r4, r5, r3)     // Catch: java.lang.Throwable -> L31
            boolean r3 = android.os.Trace.isTagEnabled(r1)
            if (r3 == 0) goto L43
            goto L2d
        L43:
            return r0
        L44:
            boolean r4 = android.os.Trace.isTagEnabled(r1)
            if (r4 == 0) goto L4d
            android.os.Trace.traceEnd(r1)
        L4d:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.ActivityExtImpl.getActivityConfigs():android.os.Bundle");
    }

    public void dumpAllViewRootImpl(View view, String prefix, PrintWriter writer) {
        ArrayList<View> roots = WindowManagerGlobal.getInstance().getWindowViews();
        Iterator<View> it = roots.iterator();
        while (it.hasNext()) {
            View v = it.next();
            if (v != view && v.getViewRootImpl() != null) {
                v.getViewRootImpl().dump(prefix, writer);
            }
        }
        ((IOplusRGBNormalizeManager) OplusFeatureCache.getOrCreate(IOplusRGBNormalizeManager.DEFAULT, new Object[0])).onDumpActivity(view.getContext());
    }

    public boolean isSupportMiniPermissionDialog() {
        return this.mIsSupportMiniPermissionDialog;
    }

    public void inputLogDebug(String content) {
        getViewDebugManager().inputLogDebug(content, null);
    }

    public void inputLogError(String content) {
        getViewDebugManager().inputLogError(content, null);
    }

    public boolean isInputErrorLogOn() {
        return getViewDebugManager().isInputErrorLogOn();
    }

    public boolean isInputDebugLogOn() {
        return getViewDebugManager().isInputDebugLogOn();
    }

    public IOplusViewDebugManager getViewDebugManager() {
        return (IOplusViewDebugManager) OplusFeatureCache.getOrCreate(IOplusViewDebugManager.mDefault, new Object[0]);
    }

    public void updateViewRootResident(ViewRootImpl viewRootImpl) {
        ComponentName componentName;
        if (viewRootImpl != null && (componentName = this.mBase.getComponentName()) != null && RESIDENT_ACTIVITY_NAMES.contains(componentName) && isEnableAdaptiveSmoothAnim()) {
            viewRootImpl.getWrapper().getExtImpl().setResident(true);
        }
    }

    public boolean isEnableAdaptiveSmoothAnim() {
        if (sEnableAdaptiveSmoothAnim == null) {
            sEnableAdaptiveSmoothAnim = Boolean.valueOf(SystemProperties.getBoolean("persist.wm.debug.light_os_smooth_anim", false) || OplusFeatureConfigManager.getInstance().hasFeature(OplusFeatures.ReadonlyFeature.OPLUS_FEATURE_ADAPTIVE_SMOOTH_ANIM));
        }
        return sEnableAdaptiveSmoothAnim.booleanValue();
    }

    public void attach(Context context, ComponentName componentName) {
        ((IOplusViewCacheManager) OplusFeatureCache.getOrCreate(IOplusViewCacheManager.DEFAULT, new Object[0])).onActivityAttached(context, componentName);
    }

    public boolean finishActivityForNoTaskRoot(boolean isTaskRoot, Activity activity) {
        if (!isTaskRoot && HEALTH_CLIENT_ACTIVITY.equals(activity.getComponentName().flattenToShortString())) {
            activity.finishAfterTransition();
            return true;
        }
        return false;
    }
}
