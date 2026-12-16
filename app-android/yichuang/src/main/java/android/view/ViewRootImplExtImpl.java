package android.view;

import android.app.Activity;
import android.app.ActivityThread;
import android.app.OplusActivityTaskManager;
import android.app.OplusFoldScreenSwitchUtils;
import android.app.WindowConfiguration;
import android.common.OplusFeatureCache;
import android.common.OplusFrameworkFactory;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.BLASTBufferQueue;
import android.graphics.FrameInfo;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.display.DisplayManagerGlobal;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.MergedConfiguration;
import android.util.Slog;
import android.util.TypedValue;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewRootImpl;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.debug.IOplusViewDebugManager;
import android.view.debug.OplusViewDebugManager;
import android.view.inputmethod.InputMethodManager;
import android.view.performance.IOplusViewRootPerfInjector;
import android.view.viewdrag.IOplusViewDragManager;
import com.android.internal.policy.DecorView;
import com.android.internal.policy.PhoneWindow;
import com.oplus.animation.LaunchViewInfo;
import com.oplus.bracket.OplusBracketModeManager;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.darkmode.IOplusDarkModeManager;
import com.oplus.darkmode.OplusDarkModeData;
import com.oplus.debug.InputLog;
import com.oplus.dynamicframerate.DynamicFrameRateManagerImpl;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.screenmode.OplusRefreshRateInjector;
import com.oplus.screenshot.OplusLongshotViewRoot;
import com.oplus.scrolloptim.ScrOptController;
import com.oplus.uifirst.IOplusUIFirstManager;
import com.oplus.util.OplusTypeCastingHelper;
import com.oplus.view.OplusWindowUtils;
import com.oplus.zoomwindow.OplusZoomWindowInfo;
import java.io.File;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ViewRootImplExtImpl implements IViewRootImplExt {
    private static final String AC_PRELOAD_DISPLAY_NAME = "ActivityPreloadDisplay";
    private static final int DEBUG_CANCELDRAW_COUNT = 50;
    private static final int GESTURE_START_AREA_HEIGHT = 50;
    private static final int GESTURE_START_AREA_WIDTH = 50;
    private static final int MAX_SCREEN_WIDTH_DP = 2000;
    private static final int MAX_WAITING_SYNC_FRAME = 60;
    private static final int MIN_SCREEN_WIDTH_DP = 0;
    private static final String MIRAGE_APP_SHARE_DISPALY = "Mirage_appshare_display";
    private static final String MIRAGE_CAR_DISPALY = "Mirage_car_display";
    private static final int MIRAGE_ID_BASE = 10000;
    private static final int MIRAGE_ID_TVMODE = 2020;
    private static final String PKG_CAMERA = "com.oplus.camera";
    private static final int PRINT_BARRIER_LIMIT = 1000;
    private static final int PRINT_BARRIER_MAX = 5000;
    private static final int SAVED_BARRIER_LIMIT = 3;
    private static final String SETTINGS_FOLD_MODE = "oplus_system_folding_mode";
    private static final int SHIFT_ROUND_BIT_NUM_DP = 16;
    private static final int SHIFT_ROUND_BIT_NUM_RESIDENT_WS = 4;
    private static final int SHIFT_ROUND_BIT_NUM_ROTATION = 8;
    private static final String TAG = "ViewRootImplExtImpl";
    private static final String UNSPPORT_LOCAL_LAYOUT_PACKAGE = "com.tencent.mm";
    private static final int WINDOW_TYPE_MINIZOOM = 2;
    private int insertFrameCount;
    private boolean isCommercialVersion;
    private boolean mAcquiredBlurProp;
    private int mBlurCache;
    private SurfaceControl mBlurParamSurfaceControl;
    private float[] mBlurParams;
    private boolean mIsMirageDisplayAdded;
    private long mLastScheduleTraversalTime;
    private OplusActivityTaskManager mOplusAtm;
    private OplusLetterBoxedTouchpadHelper mOplusLetterBoxedTouchpadHelper;
    private IOplusScrollToTopManager mOplusScrollToTopManager;
    private IOplusViewDragManager mOplusViewDragManager;
    private IOplusViewRootPerfInjector mOplusViewRootPerfInjector;
    private int mPrintBarrierNum;
    private IRemoteTaskWindowInsetHelperExt mRTWindowInsetHelper;
    private boolean mSplitScreenImmersiveEnable;
    private OplusViewDebugManager.SyncBarrierMonitor mSyncBarrierMonitor;
    private IOplusSystemUINavigationGesture mSystemUINavigationGesture;
    private TransparentWindowDetector mTransparentWindowDetector;
    private IOplusUIFirstManager mUIFirstMgr;
    public OplusViewRootImplHooks mViewRootHooks;
    private ViewRootImpl mViewRootImpl;
    private static final boolean DEBUG_PANIC = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final List<String> WECHAT_LONGPIC_SLIDE_OPT_WHITE_LIST = Arrays.asList("com.tencent.mm/com.tencent.mm.plugin.sns.ui.SnsBrowseUI", "com.tencent.mm/com.tencent.mm.ui.LauncherUI", "com.tencent.mm/com.tencent.mm.plugin.record.ui.RecordMsgImageUI", "com.tencent.mm/com.tencent.mm.plugin.fav.ui.FavImgGalleryUI", "com.tencent.mm/com.tencent.mm.ui.chatting.gallery.ImageGalleryUI", "com.tencent.mm/com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
    private static final List<String> ACTIVITY_ADJUST_VISIBLE_INSETS_WHITE_LIST = Arrays.asList("com.mfw.roadbook/com.mfw.web.implement.activity.WebViewActivity", "com.tencent.mm/com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI", "com.whatsapp/com.whatsapp.Conversation", "com.whatsapp.w4b/com.whatsapp.Conversation", "com.jingdong.pdj/com.jingdong.pdj.plunginhomeaddres.address.activity.MyInfoHomeAddressActivity");
    private static final List<String> ACTIVITY_ADJUST_SYSTEM_BAR_INSETS_BLACK_LIST = Arrays.asList("com.kugou.android/.app.splash.SplashActivity", "com.whatsapp/.status.playback.StatusReplyActivity");
    private static final List<String> PACKAGES_NEED_SHOW_SURFACE_VIEW_BG = Arrays.asList("com.qiyi.video", "tv.danmaku.bili");
    private static final List<String> PACKAGES_IS_FLEXIBLE_NEED_SHOW_SURFACE_VIEW_BG = Arrays.asList("com.taobao.taobao");
    private static final List<String> PACKAGES_NEED_SYNC_BINDER = Arrays.asList("com.baidu.input", "com.baidu.input_oppo", "com.sohu.inputmethod.sogouoem", "tv.danmaku.bili");
    private static final List<String> PACKAGES_SYNC_DIFF_BOUND = Arrays.asList(OplusWindowUtils.PACKAGE_ASSISTANTSCREEN);
    private static final List<String> PACKAGES_NEED_CANCEL_RELAYOUT = Arrays.asList("com.android.launcher");
    private static final List<String> PACKAGES_VIEW_LOCATION_OFFSET_WHITE_LIST = Arrays.asList("com.sina.news", "com.changba", "com.hlg.daydaytobusiness", "com.tencent.gamereva", "com.tencent.weread", "com.sina.weibo", "com.whatsapp", "com.vgjump.jump", "com.microsoft.amp.apps.bingnews", "com.microsoft.office.outlook", "com.eg.android.AlipayGphone", "com.instagram.android", "com.google.android.apps.youtube.music", "com.sankuai.movie", "com.grofers.customerapp");
    private static final List<String> ACTIVITY_VIEW_LOCATION_OFFSET_WHITE_LIST = Arrays.asList("com.tencent.mm/com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
    private static final boolean IS_OSIE_NEED_NO_COMPRESS = SystemProperties.getBoolean("debug.sys.osie.neednocompress", false);
    private static final ArrayList<FlexibleTaskFrameChangeCallback> FRAME_CHANGE_CALLBACKS = new ArrayList<>();
    private NotifyFramePendingAction mNotifyFramePendingRun = null;
    private String mIpeQuickNotesState = "ipe_quick_notes_state";
    private String mIpePencilSwipeFunction = "ipe_pencil_swipe_function";
    private boolean isTableDevice = false;
    public IOplusDarkModeManager mManager = null;
    private List<String> mAEPkgList = Arrays.asList("com.oplus.gesture");
    private OplusRefreshRateInjector mOplusRefreshRateInjector = null;
    private volatile HashMap<Integer, String> mBarrierEvents = new HashMap<>();
    private volatile HashMap<Integer, Boolean> mBarrierDcsLog = new HashMap<>();
    private int mBlurRadius = 0;
    private boolean mBlurDestroy = false;
    private float mGlobalScale = 1.0f;
    private boolean mPendingBufferCountSetting = false;
    private int mCancelDrawCount = 0;
    private boolean mWaitingLastSyncDraw = false;
    private int mWaitingSyncDrawFrame = 0;
    private int mScenario = 0;
    private Rect mFlexibleFrame = new Rect();
    private float mFlexibleScale = 1.0f;
    private boolean mResident = false;
    private boolean mHideByCache = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class NotifyFramePendingAction implements Runnable {
        private final WeakReference<ViewRootImpl> mViewRootRef;

        private NotifyFramePendingAction(ViewRootImpl viewRootImpl) {
            this.mViewRootRef = new WeakReference<>(viewRootImpl);
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewRootImpl viewRootImpl = this.mViewRootRef.get();
            if (viewRootImpl != null) {
                viewRootImpl.notifyRendererOfFramePending();
            }
        }

        public ViewRootImpl getViewRootImpl() {
            return this.mViewRootRef.get();
        }
    }

    public ViewRootImplExtImpl(Object base) {
        this.mViewRootImpl = (ViewRootImpl) base;
    }

    public void init(ViewRootImpl viewRootImpl, Context context) {
        this.mViewRootImpl = viewRootImpl;
        OplusViewBackgroundThread.init();
        hookViewRootImplHooks(context);
        this.isTableDevice = OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.tablet");
        this.mTransparentWindowDetector = new TransparentWindowDetector(this.mViewRootImpl);
        this.isCommercialVersion = isCommercialVersion();
    }

    public void hookNewInstance(Context context) {
        this.mManager = ((IOplusDarkModeManager) OplusFeatureCache.getOrCreate(IOplusDarkModeManager.DEFAULT, new Object[0])).newOplusDarkModeManager();
        this.mOplusRefreshRateInjector = OplusRefreshRateInjector.newInstance(context);
        this.mOplusViewRootPerfInjector = new OplusViewRootPerfInjector(this.mViewRootImpl);
        this.mOplusLetterBoxedTouchpadHelper = new OplusLetterBoxedTouchpadHelper(this.mViewRootImpl);
        this.mRTWindowInsetHelper = new RemoteTaskWindowInsetHelperExtImpl(context);
        this.mOplusAtm = new OplusActivityTaskManager();
        this.mUIFirstMgr = (IOplusUIFirstManager) OplusFeatureCache.getOrCreate(IOplusUIFirstManager.DEFAULT, new Object[0]);
    }

    public IOplusViewRootPerfInjector getOplusViewRootPerfInjector() {
        return this.mOplusViewRootPerfInjector;
    }

    public void logConfigurationNightError(Context context, boolean useAutoDark) {
        this.mManager.logConfigurationNightError(context, useAutoDark);
    }

    public void logForceDarkAllowedStatus(Context context, boolean forceDarkAllowedDefault) {
        this.mManager.logForceDarkAllowedStatus(context, forceDarkAllowedDefault);
    }

    public void forceDarkWithoutTheme(Context context, View view, boolean useAutoDark) {
        this.mManager.forceDarkWithoutTheme(context, view, useAutoDark);
    }

    public int changeSystemUiVisibility(int mSystemUiVisibility) {
        return this.mManager.changeSystemUiVisibility(mSystemUiVisibility);
    }

    public int changeAppearance(int oldAppearance) {
        return this.mManager.changeAppearance(oldAppearance);
    }

    public void setDarkModeProgress(View view, Configuration globalConfig) {
        this.mManager.setDarkModeProgress(view, globalConfig);
        OplusBracketModeManager.getInstance().onConfigChange(view, globalConfig);
    }

    public void refreshForceDark(View view, Parcelable mOplusDarkModeData) {
        this.mManager.refreshForceDark(view, (OplusDarkModeData) OplusTypeCastingHelper.typeCasting(OplusDarkModeData.class, mOplusDarkModeData));
    }

    public void updateLogLevel() {
        InputLog.updateLogLevel();
    }

    public boolean isLevelDebug() {
        return InputLog.isLevelDebug();
    }

    public void debugInputStageDeliverd(String mTag, int flag, InputEvent event, String stage, String detail) {
        InputLog.debugInputStageDeliverd(mTag, flag, event, stage, detail);
    }

    public void v(String tag, String msg) {
        if (InputLog.isLevelVerbose()) {
            InputLog.v(tag, msg);
        }
    }

    public void debugEventHandled(String tag, InputEvent event, String detail) {
        InputLog.debugEventHandled(tag, event, detail);
    }

    public void debugInputEventEnqueue(String tag, InputEvent event, boolean immediately, boolean scheduled) {
        InputLog.debugInputEventEnqueue(tag, event, immediately, scheduled);
    }

    public void debugInputEventFinished(String tag, int flag, InputEvent event) {
        WindowManager.LayoutParams windowAttributes = this.mViewRootImpl.getWrapper().getWindowAttributes();
        InputLog.debugInputEventFinished(tag, flag, event, windowAttributes);
    }

    public void debugInputEventStart(String tag, InputEvent event) {
        WindowManager.LayoutParams windowAttributes = this.mViewRootImpl.getWrapper().getWindowAttributes();
        InputLog.debugInputEventStart(tag, event, windowAttributes);
    }

    public void setRefreshRateIfNeed(boolean ifNeed, Context context, View view, ViewRootImpl.W window) {
        if (ifNeed) {
            this.mOplusRefreshRateInjector.setRefreshRateIfNeed(context, (ViewGroup) view, window.asBinder());
        }
    }

    public void dispatchDetachedFromWindow(View view) {
        this.mViewRootHooks.dispatchDetachedFromWindow(view);
    }

    public void hookSetView(View view, Context context) {
        this.mViewRootHooks.setView(view);
        ((IOplusBurmeseZgHooks) OplusFrameworkFactory.getInstance().getFeature(IOplusBurmeseZgHooks.DEFAULT, new Object[0])).initBurmeseZgFlag(context);
    }

    public ViewRootImpl.W createWindowClient() {
        return this.mViewRootHooks.createWindowClient(this.mViewRootImpl);
    }

    public void hookViewRootImplHooks(Context context) {
        this.mViewRootHooks = new OplusViewRootImplHooks(this.mViewRootImpl, context);
    }

    public void setConnected(boolean isConnected) {
        OplusLongshotViewRoot longshot;
        if (this.mViewRootHooks != null && (longshot = this.mViewRootHooks.getLongshotViewRoot()) != null) {
            longshot.setConnected(isConnected);
        }
    }

    public boolean isConnected() {
        OplusLongshotViewRoot longshot;
        if (this.mViewRootHooks != null && (longshot = this.mViewRootHooks.getLongshotViewRoot()) != null) {
            return longshot.isConnected();
        }
        return false;
    }

    public void checkIsFragmentAnimUI() {
        this.mOplusViewRootPerfInjector.checkIsFragmentAnimUI();
    }

    public boolean isFragmentAnimUI() {
        return this.mOplusViewRootPerfInjector.isFragmentAnimUI();
    }

    public void showSoftInput(String pkg) {
        this.mViewRootImpl.getWrapper().getChoreographer().mChoreographerExt.showSoftInput(false);
        if (pkg != null && pkg.contains(UNSPPORT_LOCAL_LAYOUT_PACKAGE)) {
            this.mOplusViewRootPerfInjector.setIsFragmentAnimUI(false);
        }
    }

    public void hideSoftInputFromWindow(String pkg) {
        if (pkg != null && pkg.contains(UNSPPORT_LOCAL_LAYOUT_PACKAGE)) {
            this.mOplusViewRootPerfInjector.setIsFragmentAnimUI(true);
        }
    }

    public boolean checkTraversalsImmediatelyProssible(boolean isFirst) {
        return this.mOplusViewRootPerfInjector.checkTraversalsImmediatelyProssible(isFirst);
    }

    public boolean checkTraversalsImmediatelyProssibleInTraversals(boolean isFirst, boolean mIsInTraversal) {
        return this.mOplusViewRootPerfInjector.checkTraversalsImmediatelyProssibleInTraversals(isFirst, mIsInTraversal);
    }

    public void disableClickIfNeededWhenInputEventStart(InputEvent inputEvent) {
        if (this.mOplusLetterBoxedTouchpadHelper != null) {
            this.mOplusLetterBoxedTouchpadHelper.disableClickIfNeededWhenInputEventStart(inputEvent);
        }
    }

    public void enableClickIfNeededWhenInputEventFinish(InputEvent inputEvent) {
        if (this.mOplusLetterBoxedTouchpadHelper != null) {
            this.mOplusLetterBoxedTouchpadHelper.enableClickIfNeededWhenInputEventFinish(inputEvent);
        }
    }

    public boolean isClickDisabled() {
        if (this.mOplusLetterBoxedTouchpadHelper != null) {
            return this.mOplusLetterBoxedTouchpadHelper.isClickDisabled();
        }
        return false;
    }

    public float getWindowGlobalScale() {
        return this.mGlobalScale;
    }

    public IRemoteTaskWindowInsetHelperExt getRTWindowInsetHelper() {
        return this.mRTWindowInsetHelper;
    }

    public void initSystemUINavigationGesture(ViewRootImpl viewRootImpl, Context context) {
        this.mSystemUINavigationGesture = new OplusSystemUINavigationGesture(viewRootImpl, context);
    }

    public void checkKeyguardAndConfig(String tag) {
        this.mSystemUINavigationGesture.checkKeyguardAndConfig(tag);
    }

    public void handleGestureMotionDown(View view) {
        this.mSystemUINavigationGesture.handleGestureMotionDown(view);
    }

    public void handleGestureConfigCheck() {
        this.mSystemUINavigationGesture.handleGestureConfigCheck();
    }

    public void setSystemGestureExclusionRegion(List<Rect> rects) {
        this.mSystemUINavigationGesture.setSystemGestureExclusionRegion(rects);
    }

    public boolean processGestureEvent(MotionEvent event) {
        if (Trace.isTagEnabled(8L)) {
            Trace.traceBegin(8L, "processGestureEvent coord:x=" + event.getX() + " y=" + event.getY() + " rawX=" + event.getRawX() + " rawY=" + event.getRawY());
        }
        try {
            return this.mSystemUINavigationGesture.processGestureEvent(event);
        } finally {
            Trace.traceEnd(8L);
        }
    }

    public void setLastReportedMergedConfiguration(View mView, Configuration newConfig, Context context) {
    }

    public void onWindowFocusChangedByRoot(boolean hasWindowFocus, View view, MergedConfiguration configuration) {
    }

    public void updateInputEventForBracketModeIfNeeded(View view, InputEvent event, InputEventReceiver receiver) {
        OplusBracketModeManager.getInstance().updateInputEventInTouchPanel(view, event, receiver);
    }

    public void updateInputEventToInputMethod(InputEvent event) {
        if (event instanceof MotionEvent) {
            int action = ((MotionEvent) event).getAction();
            InputMethodManager.getStaticExtImpl().getInstanceForDisplay(this.mViewRootImpl.getDisplayId()).getWrapper().getExtImpl().onViewRootTouchEvent(this.mViewRootImpl, (MotionEvent) event);
            if (action == 0 || action == 1) {
                this.mUIFirstMgr.ofbBoostHint(Process.myPid(), 0, 0, 0, 402, 0);
            }
        }
    }

    public int getColorMode(int colorMode) {
        return OplusColorModeManager.getInstance().getColorMode(colorMode);
    }

    public String getOsieLayerName(String tag, String title) {
        if (IS_OSIE_NEED_NO_COMPRESS) {
            return tag + "[" + title + "]";
        }
        return tag;
    }

    public int getBaseSize(WindowManager.LayoutParams lp, TypedValue value, Resources res) {
        if (lp.type == 2005) {
            res.getValue(201654463, value, true);
        }
        return (int) value.getDimension(res.getDisplayMetrics());
    }

    public boolean showSurfaceViewBackground(int subLayer) {
        String name = this.mViewRootImpl.getTitle().toString();
        if (subLayer == -2 || subLayer == -1) {
            Log.d(TAG, "showSurfaceViewBackground subLayer:" + subLayer + ", name:" + name);
            Iterator<String> it = PACKAGES_NEED_SHOW_SURFACE_VIEW_BG.iterator();
            while (it.hasNext()) {
                if (name.contains(it.next())) {
                    return true;
                }
            }
            for (String pkgName : PACKAGES_IS_FLEXIBLE_NEED_SHOW_SURFACE_VIEW_BG) {
                if (name.contains(pkgName) && isFlexibleTaskAndHasCaption()) {
                    Log.d(TAG, "showSurfaceViewBackground in flexible window, package:" + pkgName);
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public void debugCancelDraw(String tag, boolean cancelDraw, boolean isViewVisible) {
        if (!cancelDraw && this.mCancelDrawCount > 0) {
            if (this.mCancelDrawCount >= 50) {
                Log.d(tag, " debugCancelDraw  cancelDraw=" + cancelDraw + ",count = " + this.mCancelDrawCount + "," + this.mViewRootImpl);
            }
            this.mCancelDrawCount = 0;
        } else if (cancelDraw && isViewVisible) {
            this.mCancelDrawCount++;
        }
        if (this.mCancelDrawCount == 50) {
            Log.d(tag, " debugCancelDraw some OnPreDrawListener onPreDraw return false,cancelDraw=" + cancelDraw + ",count=" + this.mCancelDrawCount + "," + this.mViewRootImpl);
        }
    }

    public void dump(String prefix, PrintWriter writer) {
        String str = prefix + "  ";
        writer.println(prefix + TAG);
        writer.println(prefix + "  mCancelDrawCount:" + this.mCancelDrawCount);
        writer.println(prefix + "  mWaitingLastSyncDraw:" + this.mWaitingLastSyncDraw);
    }

    public void hookCreateSyncIfNeeded(String tag, boolean syncBuffer, int seqId) {
        this.mWaitingLastSyncDraw = syncBuffer;
        this.mWaitingSyncDrawFrame = 0;
        if (DEBUG_PANIC && syncBuffer) {
            Log.d(tag, " hookCreateSyncIfNeeded seqId=" + seqId + " ,this=" + this);
        }
    }

    public void hookReportDrawFinished(String tag, int seqId) {
        if (DEBUG_PANIC && this.mWaitingLastSyncDraw) {
            Log.d(tag, " hookReportDrawFinished  frame=" + this.mWaitingSyncDrawFrame + ",seqId=" + seqId);
        }
        this.mWaitingSyncDrawFrame = 0;
        this.mWaitingLastSyncDraw = false;
    }

    public boolean cancelAndRedraw(String tag, boolean cancelAndRedraw, boolean isViewVisible, boolean syncBuffer) {
        if (!cancelAndRedraw && this.mWaitingLastSyncDraw && isViewVisible) {
            if (this.mWaitingSyncDrawFrame < 60) {
                Log.d(tag, " cancelAndRedraw  mWaitingLastSyncDraw = " + this.mWaitingLastSyncDraw + ",syncBuffer=" + syncBuffer + ",mWaitingSyncDrawFrame = " + this.mWaitingSyncDrawFrame);
                this.mWaitingSyncDrawFrame++;
                return true;
            }
        } else {
            debugCancelDraw(tag, cancelAndRedraw, isViewVisible);
        }
        return cancelAndRedraw;
    }

    public void registerRemoteAnimationsForWindow(RemoteAnimationDefinition definition) {
        OplusWindowManager oplusWm = new OplusWindowManager();
        if (this.mViewRootImpl.mWindow != null && definition != null) {
            try {
                oplusWm.registerRemoteAnimationsForWindow(this.mViewRootImpl.mWindow, definition);
            } catch (RemoteException e) {
                Log.e(TAG, "registerRemoteAnimationsForWin remoteException", new Throwable());
            }
        }
    }

    public void unregisterRemoteAnimationsForWindow() {
        OplusWindowManager oplusWm = new OplusWindowManager();
        if (this.mViewRootImpl.mWindow != null) {
            try {
                oplusWm.unregisterRemoteAnimationsForWindow(this.mViewRootImpl.mWindow);
            } catch (RemoteException e) {
                Log.e(TAG, "unregisterRemoteAnimationsForWindow remoteException", new Throwable());
            }
        }
    }

    public void setLaunchViewInfoForWindow(Object launchViewInfo) {
        OplusWindowManager oplusWm = new OplusWindowManager();
        if (this.mViewRootImpl.mWindow != null && launchViewInfo != null) {
            try {
                LaunchViewInfo oplusInfo = (LaunchViewInfo) launchViewInfo;
                oplusWm.setOplusLaunchViewInfoForWindow(this.mViewRootImpl.mWindow, oplusInfo);
            } catch (RemoteException e) {
                Log.e(TAG, "setOplusLaunchViewInfoForWindow remoteException", new Throwable());
            }
        }
    }

    public void clearLaunchViewInfoForWindow() {
        OplusWindowManager oplusWm = new OplusWindowManager();
        if (this.mViewRootImpl.mWindow != null) {
            try {
                oplusWm.clearOplusLaunchViewInfoForWindow(this.mViewRootImpl.mWindow);
            } catch (RemoteException e) {
                Log.e(TAG, "clearOplusLaunchViewInfoForWindow, remoteException:", new Throwable());
            }
        }
    }

    public int wrapConfigInfoIntoFlags(int flags, int smallestScreenWidthDp, int rotation, boolean relayoutAsync) {
        int newFlags = flags;
        if (smallestScreenWidthDp >= 0 && smallestScreenWidthDp <= 2000) {
            newFlags += smallestScreenWidthDp << 16;
        }
        if (rotation > 0) {
            newFlags += rotation << 8;
        }
        if (isResident()) {
            newFlags += 16;
        }
        if (newFlags != flags && this.mViewRootImpl.mWindowAttributes.isFullscreen()) {
            Log.d(TAG, "wrapConfigInfoIntoFlags rotation=" + rotation + ", smallestScreenWidthDp=" + smallestScreenWidthDp + ", relayoutAsync=" + relayoutAsync + ", flags=" + flags + ", newFlags=" + newFlags + ", residentWS=" + isResident() + ", title=" + ((Object) this.mViewRootImpl.getTitle()));
        }
        return newFlags;
    }

    public void attachToWindow() {
        OplusViewMirrorManager.getInstance().attachToWindow(this.mViewRootImpl);
    }

    public boolean shouldDrawOnMirrorContent(View view) {
        return OplusViewMirrorManager.getInstance().shouldDrawOnMirrorContent(this.mViewRootImpl, view);
    }

    public void addMirrorSurfaceControl(IBinder mirrorToken, SurfaceControl mirrorRoot) {
        OplusWindowManager oplusWm = new OplusWindowManager();
        if (this.mViewRootImpl.mWindow != null && mirrorRoot != null && mirrorToken != null) {
            oplusWm.addBracketMirrorRootLeash(mirrorToken, mirrorRoot, this.mViewRootImpl.getSurfaceControl());
        }
    }

    public void removeMirrorSurfaceControl(IBinder mirrorToken) {
        OplusWindowManager oplusWm = new OplusWindowManager();
        if (this.mViewRootImpl.mWindow != null && mirrorToken != null) {
            oplusWm.removeBracketMirrorRootLeash(mirrorToken);
        }
    }

    public void notifySurfaceViewReplaced() {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        for (int i = 0; i < this.mViewRootImpl.getWrapper().getSurfaceChangedCallbacks().size(); i++) {
            ((ViewRootImpl.SurfaceChangedCallback) this.mViewRootImpl.getWrapper().getSurfaceChangedCallbacks().get(i)).surfaceReplaced(transaction);
        }
        this.mViewRootImpl.applyTransactionOnDraw(transaction);
    }

    public void drawViewRoot() {
        OplusViewMirrorManager.getInstance().drawRoot(this.mViewRootImpl);
    }

    public void setFrame(int width, int height) {
        OplusViewMirrorManager.getInstance().relayout(this.mViewRootImpl, width, height);
    }

    public void doDie() {
        OplusViewMirrorManager.getInstance().die(this.mViewRootImpl);
    }

    public void notifySurfaceDestroyed() {
        OplusViewMirrorManager.getInstance().notifySurfaceDestroyed(this.mViewRootImpl);
        destroyBackgroundBlurRadius();
    }

    public void updateBlastSurfaceIfNeeded(BLASTBufferQueue blastBufferQueue) {
        if (blastBufferQueue != null && blastBufferQueue.isSameSurfaceControl(this.mViewRootImpl.getSurfaceControl())) {
            OplusViewMirrorManager.getInstance().updateBlastSurface(this.mViewRootImpl);
        }
        updateBackgroundBlurRadius();
    }

    public void updateSurfaceViewRelativeZIfNeed(SurfaceView view, SurfaceControl.Transaction t) {
        if (view != null && view.getSurfaceControl() != null && view.getSurfaceControl().isValid()) {
            OplusViewMirrorManager.getInstance().updateSurfaceViewRelativeZ(this.mViewRootImpl, view, t);
        }
    }

    public Rect adjustSurfaceViewFrameIfNeed(SurfaceView view, Rect inRect) {
        if (view != null) {
            return OplusViewMirrorManager.getInstance().adjustSurfaceViewFrameIfNeed(this.mViewRootImpl, view, inRect);
        }
        return inRect;
    }

    public void hookDispatchDispatchSystemUiVisibilityChanged() {
        OplusViewMirrorManager.getInstance().hookDispatchDispatchSystemUiVisibilityChanged(this.mViewRootImpl);
    }

    public void setScrollToTopRootView(View view, WindowManager.LayoutParams params) {
        initScrollToTopManager();
        this.mOplusScrollToTopManager.setWindowRootView(view, params);
    }

    public void setScrollToTopWinFrame(Rect winFrame) {
        initScrollToTopManager();
        this.mOplusScrollToTopManager.setWindowFrame(winFrame);
    }

    public void handleWindowFocusChanged(Context context, boolean hasFocus) {
        initScrollToTopManager();
        this.mOplusScrollToTopManager.handleWindowFocusChanged(context, hasFocus);
        DynamicFrameRateManagerImpl.getInstance().onHandleWindowFocusChanged(this.mViewRootImpl, hasFocus);
        if (this.mTransparentWindowDetector != null) {
            this.mTransparentWindowDetector.onWindowFocusChanged(hasFocus);
        }
    }

    public void postShowGuidePopupRunnable(View decorView) {
        initScrollToTopManager();
        this.mOplusScrollToTopManager.postShowGuidePopupRunnable(decorView);
    }

    public void processPointerEvent(MotionEvent e, Context context, boolean handled) {
        getViewDragManager().handlePointerEvent(e, context, this.mViewRootImpl.mView);
        if (handled && e.getAction() == 1) {
            Log.d(TAG, "the up motion event handled by client, just return");
        } else {
            initScrollToTopManager();
            this.mOplusScrollToTopManager.processPointerEvent(e, context);
        }
    }

    public void onWindowDying() {
        initScrollToTopManager();
        this.mOplusScrollToTopManager.onWindowDying();
        if (this.mSystemUINavigationGesture != null) {
            this.mSystemUINavigationGesture.unRegisterNavGestureListener();
        }
    }

    private void initScrollToTopManager() {
        if (this.mOplusScrollToTopManager == null) {
            this.mOplusScrollToTopManager = ((IOplusScrollToTopManager) OplusFeatureCache.getOrCreate(IOplusScrollToTopManager.DEFAULT, new Object[0])).newInstance();
        }
    }

    public boolean needUpdateInternalDisplay(Context context, Display display) {
        boolean movedToDifferentDisplay;
        if (context != null) {
            int activityDisplayId = context.getDisplayId();
            DisplayManagerGlobal displayManagerGlobal = DisplayManagerGlobal.getInstance();
            if (displayManagerGlobal == null) {
                return false;
            }
            DisplayInfo displayInfo = displayManagerGlobal.getDisplayInfo(display.getDisplayId());
            if (displayInfo != null && MIRAGE_APP_SHARE_DISPALY.equals(displayInfo.name)) {
                return false;
            }
            if ((activityDisplayId < 10000 || display.getDisplayId() != 0) && ((activityDisplayId != 0 || display.getDisplayId() < 10000) && ((activityDisplayId != 2020 || display.getDisplayId() != 0) && (activityDisplayId != 0 || display.getDisplayId() != 2020)))) {
                movedToDifferentDisplay = false;
            } else {
                movedToDifferentDisplay = true;
            }
            if (movedToDifferentDisplay) {
                Slog.i(TAG, "need to update dispalyId=" + activityDisplayId + " Context=" + context);
                return true;
            }
        }
        return false;
    }

    public void intersectOverrideWindowBoundsIfNeed(MergedConfiguration mergedConfiguration, Rect outRect) {
        if (this.mViewRootImpl.getDisplayId() == 0) {
            sanitizeWindowBounds(outRect);
            return;
        }
        int windowType = this.mViewRootImpl.mWindowAttributes.type;
        if ((windowType != 2010 && windowType != 2003) || Process.myUid() != 1000) {
            return;
        }
        Rect overrideWindowBounds = mergedConfiguration.getOverrideConfiguration().windowConfiguration.getBounds();
        if (!overrideWindowBounds.isEmpty()) {
            outRect.intersect(overrideWindowBounds);
        }
        Slog.i(TAG, "intersectOverrideWindowBoundsIfNeed outRect =:" + outRect);
    }

    public boolean updateAlwaysConsumeSystemBarsIfNeeded(boolean pendingAlwaysConsumeSystemBars) {
        boolean changed = this.mViewRootImpl.mPendingAlwaysConsumeSystemBars != pendingAlwaysConsumeSystemBars && this.mViewRootImpl.getHostVisibility() == 0;
        if (changed) {
            this.mViewRootImpl.mAttachInfo.mAlwaysConsumeSystemBars = pendingAlwaysConsumeSystemBars;
            this.mViewRootImpl.mApplyInsetsRequested = true;
            Slog.d(TAG, "updateAlwaysConsumeSystemBarsIfNeeded: pendingAlwaysConsumeSystemBars has changed, we should apply it to make sure the layout is correct");
        }
        return changed;
    }

    public boolean changeActivityPreloadDisplay(int displayId, String displayName) {
        if (displayId == 0 && displayName != null && displayName.equals(AC_PRELOAD_DISPLAY_NAME)) {
            Slog.i(TAG, "changeActivityPreloadDisplay to default!");
            return true;
        }
        return false;
    }

    public boolean isZoomWindowMode(int windowMode) {
        return windowMode == 100;
    }

    public boolean isMiniZoomState() {
        Activity activity = getActivityFromView();
        try {
            OplusZoomWindowInfo zoomWindowInfo = this.mOplusAtm.getCurrentZoomWindowState();
            if (activity != null && activity.getPackageName() != null && zoomWindowInfo != null && activity.getPackageName().equals(zoomWindowInfo.zoomPkg) && zoomWindowInfo.windowType == 2) {
                Log.d(TAG, "don't do back invoked for mini zoom state!");
                return true;
            }
            return false;
        } catch (Exception e) {
            Log.e(TAG, "isMiniZoomState exception: ", new Throwable());
            return false;
        }
    }

    private void sanitizeWindowBounds(Rect bounds) {
        try {
            Resources r = ActivityThread.currentActivityThread().getSystemContext().getResources();
            WindowConfiguration winConfig = r.getConfiguration().windowConfiguration;
            if (winConfig != null && winConfig.getWindowingMode() == 6 && bounds.height() <= dpToPx(80.0f, r)) {
                int adjustment = bounds.top + dpToPx(220.0f, r);
                if (ViewRootImpl.DEBUG_DIALOG) {
                    Slog.d(TAG, "sanitizeWindowBounds old=" + bounds + ", newBottom=" + adjustment + ", title=" + ((Object) this.mViewRootImpl.getTitle()) + ", this=" + this.mViewRootImpl);
                }
                bounds.bottom = adjustment;
            }
        } catch (Exception e) {
        }
    }

    private static int dpToPx(float dpValue, Resources res) {
        return (int) TypedValue.applyDimension(1, dpValue, res.getDisplayMetrics());
    }

    public void updateSplitScreenImmersiveFlag(Bundle bundle) {
        if (bundle != null) {
            this.mSplitScreenImmersiveEnable = bundle.getBoolean("SplitScreenImmersiveEnable", false);
            this.mGlobalScale = bundle.getFloat("WindowGlobalScale", 1.0f);
        }
    }

    public WindowInsets adjustWindowInsetsForDispatchIfNeed(WindowInsets windowInsets, InsetsState tempInsets) {
        if (this.mSplitScreenImmersiveEnable) {
            return windowInsets.removeCutoutInsets();
        }
        adjustStatusBarIfNeed(windowInsets, tempInsets);
        return windowInsets;
    }

    public Insets adjustVisibleInsetsIfNeed(WindowInsets windowInsets, Insets visibleInsets) {
        ComponentName componentName;
        if ((this.mViewRootImpl.mWindowAttributes.oplusFlags & 16) != 0) {
            Activity activity = getActivityFromView();
            if (activity == null || (componentName = activity.getComponentName()) == null) {
                return visibleInsets;
            }
            if (!ACTIVITY_ADJUST_VISIBLE_INSETS_WHITE_LIST.contains(componentName.flattenToString())) {
                return visibleInsets;
            }
            Insets statusInsets = windowInsets.getInsets(WindowInsets.Type.statusBars());
            Insets tmpVisibleInsets = visibleInsets;
            if (statusInsets != null) {
                tmpVisibleInsets = Insets.max(tmpVisibleInsets, statusInsets);
            }
            Insets naviBarInsets = windowInsets.getInsets(WindowInsets.Type.navigationBars());
            if (naviBarInsets != null) {
                return Insets.max(tmpVisibleInsets, naviBarInsets);
            }
            return tmpVisibleInsets;
        }
        return visibleInsets;
    }

    private void adjustStatusBarIfNeed(WindowInsets windowInsets, InsetsState tempInsets) {
        InsetsSource statusBarSource;
        Activity activity = getActivityFromView();
        if (activity == null) {
            return;
        }
        ComponentName componentName = activity.getComponentName();
        if ((componentName == null || !ACTIVITY_ADJUST_SYSTEM_BAR_INSETS_BLACK_LIST.contains(componentName.flattenToShortString())) && activity.getWrapper().getExtImpl().isFlexibleTaskAndHasCaption() && tempInsets != null) {
            Insets statusInsets = windowInsets.getInsets(WindowInsets.Type.statusBars());
            Insets navInsets = windowInsets.getInsets(WindowInsets.Type.navigationBars());
            WindowManager.LayoutParams windowAttributes = this.mViewRootImpl.getWrapper().getWindowAttributes();
            if (statusInsets != null && windowAttributes.isFullscreen() && (statusBarSource = tempInsets.getWrapper().getExtImpl().peekDefaultSource(WindowInsets.Type.statusBars())) != null && statusInsets.bottom == 0 && statusInsets.top < statusBarSource.getFrame().height()) {
                windowInsets.setStatusBarInsets(new Rect(0, statusBarSource.getFrame().height(), 0, 0));
            }
            if (navInsets != null && windowAttributes.isFullscreen()) {
                InsetsSource navBarSource = tempInsets.getWrapper().getExtImpl().peekDefaultSource(WindowInsets.Type.navigationBars());
                if (navInsets.bottom == 0 && navInsets.top == 0 && navBarSource != null) {
                    windowInsets.setNavBarInsets(new Rect(0, 0, 0, navBarSource.getFrame().height()));
                }
            }
        }
    }

    public boolean isFlexibleTaskAndHasCaption() {
        Activity activity = getActivityFromView();
        return activity != null && activity.getWrapper().getExtImpl().isFlexibleTaskAndHasCaption();
    }

    public boolean isCanvasEmbeddedTask() {
        Activity activity = getActivityFromView();
        return activity != null && activity.getWrapper().getExtImpl().getScenario() == 2;
    }

    public boolean isMinimizedTask() {
        Activity activity = getActivityFromView();
        return activity != null && activity.getWrapper().getExtImpl().isMinimized();
    }

    public void updateAttributes(WindowManager.LayoutParams inOutWindowAttributes) {
        if (isFlexibleTaskAndHasCaption()) {
            inOutWindowAttributes.oplusFlags |= 16;
        } else {
            inOutWindowAttributes.oplusFlags &= -17;
        }
        if (isCanvasEmbeddedTask()) {
            inOutWindowAttributes.oplusFlags |= 128;
        } else {
            inOutWindowAttributes.oplusFlags &= -129;
        }
        if (isMinimizedTask()) {
            inOutWindowAttributes.oplusFlags |= 256;
        } else {
            inOutWindowAttributes.oplusFlags &= -257;
        }
    }

    private Activity getActivityFromView() {
        DecorView view = this.mViewRootImpl.getView();
        if (!(view instanceof DecorView)) {
            return null;
        }
        DecorView decorView = view;
        PhoneWindow phoneWindow = decorView.getWrapper().getWindow();
        if (phoneWindow == null) {
            return null;
        }
        Activity activity = unWrapContextToActivity(phoneWindow.getContext());
        return activity;
    }

    private Activity unWrapContextToActivity(Context context) {
        Context wrappedContext = context;
        while (wrappedContext instanceof ContextWrapper) {
            if (wrappedContext instanceof Activity) {
                return (Activity) wrappedContext;
            }
            ContextWrapper wrapper = (ContextWrapper) wrappedContext;
            wrappedContext = wrapper.getBaseContext();
        }
        return null;
    }

    public boolean isInterceptedProcessPointerEvent(String tag, MotionEvent event, Context context) {
        if (isStylusEvent(event) && tag.contains("StatusBar") && context != null && !Process.isIsolated() && ((Settings.Global.getInt(context.getContentResolver(), this.mIpeQuickNotesState, 0) == 1 || Settings.Global.getInt(context.getContentResolver(), this.mIpePencilSwipeFunction, 0) != 2) && (Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", 0) == 1 || this.isTableDevice))) {
            int width = dpToPx(50.0f, context.getResources());
            int height = dpToPx(50.0f, context.getResources());
            DisplayMetrics dm = context.getResources().getDisplayMetrics();
            Rect rect = new Rect(dm.widthPixels - width, 0, dm.widthPixels, height);
            if (rect.contains((int) event.getX(), (int) event.getY())) {
                Slog.e(TAG, "ProcessPointerEvent  Intercepted StatusBar");
                return true;
            }
        }
        return false;
    }

    private boolean isStylusEvent(MotionEvent event) {
        if (event == null || !event.isFromSource(16386)) {
            return false;
        }
        int tool = event.getToolType(0);
        boolean isStylusType = tool == 2 || tool == 4;
        boolean isNotHoverAction = (event.getAction() == 9 || event.getAction() == 7 || event.getAction() == 10) ? false : true;
        return isStylusType && isNotHoverAction;
    }

    public void updateRecordSurfaceViewState(boolean surfaceState, boolean attachedToWindow) {
        IBinder windowToken = this.mViewRootImpl.getWindowToken();
        if (DEBUG_PANIC) {
            Log.d(TAG, "notifyDrawFinished, updateRecordSurfaceViewState windowToken=" + windowToken);
        }
        if (windowToken != null) {
            try {
                this.mOplusAtm.updateRecordSurfaceViewState(windowToken, surfaceState, attachedToWindow);
            } catch (Exception e) {
                Log.e(TAG, "updateRecordSurfaceViewState exception: ", new Throwable());
            }
        }
    }

    public void markBeforeDispatchTouchEvent(MotionEvent event, String title) {
        getViewDebugManager().markBeforeDispatchTouchEvent(event, title);
    }

    public void markAfterDispatchTouchEvent(MotionEvent event) {
        getViewDebugManager().markAfterDispatchTouchEvent(event);
    }

    public void markAndDumpWindowFocusChangeMsg(String tag, Handler handler) {
        getViewDebugManager().markAndDumpWindowFocusChangeMsg(tag, handler);
    }

    public String markPerformLayout(View hostView, WindowManager.LayoutParams windowAttrs) {
        return getViewDebugManager().markPerformLayout(hostView, windowAttrs);
    }

    public String markPerformMeasure(View hostView, WindowManager.LayoutParams windowAttrs, int childWidthMeasureSpec, int childHeightMeasureSpec) {
        return getViewDebugManager().markPerformMeasure(hostView, windowAttrs, childWidthMeasureSpec, childHeightMeasureSpec);
    }

    public String markPerformDraw(View hostView, WindowManager.LayoutParams windowAttrs) {
        return getViewDebugManager().markPerformDraw(hostView, windowAttrs);
    }

    public String markScheduleTraversals(View hostView, WindowManager.LayoutParams windowAttrs) {
        this.mLastScheduleTraversalTime = SystemClock.elapsedRealtime();
        return getViewDebugManager().markScheduleTraversals(hostView, windowAttrs);
    }

    public String getLastScheduleTraversalsInfo() {
        return "mLastScheduleTraversalTime=" + this.mLastScheduleTraversalTime + ",CurrentTime=" + SystemClock.elapsedRealtime();
    }

    public void markOnHandleMessageImpl(String msgName) {
        getViewDebugManager().markOnHandleMessageImpl(msgName);
    }

    public void markPerformMeasureReason(String reason) {
        getViewDebugManager().markPerformMeasureReason(reason);
    }

    public void markPerformLayoutReason(String reason) {
        getViewDebugManager().markPerformLayoutReason(reason);
    }

    public void markOnSetFrame(Rect frame, WindowManager.LayoutParams windowAttrs) {
        getViewDebugManager().markOnSetFrame(frame, windowAttrs);
    }

    public void markHandleAppVisibility(boolean visible, WindowManager.LayoutParams windowAttrs) {
        getViewDebugManager().markHandleAppVisibility(visible, windowAttrs);
    }

    public void markShowInsets(int insetsType, boolean fromIme) {
        getViewDebugManager().markShowInsets(insetsType, fromIme);
    }

    public void markHideInsets(int insetsType, boolean fromIme) {
        getViewDebugManager().markHideInsets(insetsType, fromIme);
    }

    public void markOnPerformTraversalsStart(View hostView, boolean first) {
        getViewDebugManager().markOnPerformTraversalsStart(hostView, first);
    }

    public void markOnPerformTraversalsEnd(View hostView) {
        getViewDebugManager().markOnPerformTraversalsEnd(hostView);
    }

    public void markHandleWindowFocusChange(boolean windowFocusChanged, boolean upcomingWindowFocus, boolean added, WindowManager.LayoutParams windowAttributes) {
        getViewDebugManager().markHandleWindowFocusChange(windowFocusChanged, upcomingWindowFocus, added, windowAttributes);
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

    public void setPendingBufferCountSetting(boolean pendingBufferCountSetting) {
        this.mPendingBufferCountSetting = pendingBufferCountSetting;
        if (ScrOptController.getInstance().getOptimConfig().checkOptEnable() && ScrOptController.getInstance().checkFrameInsertEnable()) {
            this.insertFrameCount = ScrOptController.getInstance().getOptimConfig().checkInsertNum();
        }
    }

    public void checkPendingBufferCountSetting(Surface surface) {
        if (surface != null && surface.isValid() && this.mPendingBufferCountSetting) {
            if (this.insertFrameCount > 1) {
                surface.getSurfaceExt().setMaxDequeuedBufferCount(this.insertFrameCount + 1);
            }
            Log.d(TAG, "setMaxDequeuedBufferCount: " + (this.insertFrameCount + 1));
            this.mPendingBufferCountSetting = false;
        }
    }

    public boolean isSnsBrowseUIOptEnable(long delayMilliseconds) {
        if (Thread.currentThread() == this.mViewRootImpl.getWrapper().getMainThread() && delayMilliseconds == 0 && WECHAT_LONGPIC_SLIDE_OPT_WHITE_LIST.contains(getActivityName())) {
            return true;
        }
        return false;
    }

    public void updateTaskBarInset(View view, WindowInsets insets, InsetsState insetsState) {
        OplusTaskBarUtils.getInstance().updateTaskBarInset(view, insets, insetsState);
    }

    public boolean isSupportLocalLayout(int displayId) {
        DisplayManagerGlobal displayManagerGlobal;
        DisplayInfo displayInfo;
        Configuration configuration = this.mViewRootImpl.mContext.getResources().getConfiguration();
        boolean isConfigurationBoundsChanged = !configuration.windowConfiguration.getBounds().equals(this.mViewRootImpl.mWinFrame);
        if (configuration.windowConfiguration.getWindowingMode() == 120 && (this.mViewRootImpl.mWindowAttributes.type != 1 || (UNSPPORT_LOCAL_LAYOUT_PACKAGE.equals(this.mViewRootImpl.mWindowAttributes.packageName) && isConfigurationBoundsChanged))) {
            return false;
        }
        MergedConfiguration lastMergedConfig = this.mViewRootImpl.getWrapper().getLastReportedMergedConfiguration();
        WindowConfiguration lastWinConfig = lastMergedConfig != null ? lastMergedConfig.getMergedConfiguration().windowConfiguration : null;
        boolean configChange = (lastWinConfig == null || lastWinConfig.getBounds().equals(configuration.windowConfiguration.getBounds())) ? false : true;
        boolean posOutOfScreen = this.mViewRootImpl.mWindowAttributes.x < 0 || this.mViewRootImpl.mWindowAttributes.y < 0;
        if ((configChange || posOutOfScreen) && PACKAGES_SYNC_DIFF_BOUND.contains(this.mViewRootImpl.mWindowAttributes.packageName)) {
            if (DEBUG_PANIC && posOutOfScreen) {
                Log.d(TAG, "isSupportLocalLayout return false: " + this.mViewRootImpl.mWindowAttributes.packageName + ", position out of screen");
            } else if (DEBUG_PANIC && configChange) {
                Log.d(TAG, "isSupportLocalLayout return false: " + this.mViewRootImpl.mWindowAttributes.packageName + ",resource winconfig=" + configuration.windowConfiguration + ",lastWinConfig =" + lastWinConfig);
            }
            return false;
        }
        if (configuration.windowConfiguration.getWindowingMode() == 6 && this.mViewRootImpl.mWindowAttributes.type == 2 && configuration.getLayoutDirection() == 1 && this.mAEPkgList.contains(ActivityThread.currentPackageName())) {
            return false;
        }
        if (isConfigurationBoundsChanged && ((this.mViewRootImpl.mWindowAttributes.type == 2 || this.mViewRootImpl.mWindowAttributes.type == 1) && (FlexibleWindowManager.getInstance().isFlexibleWindowScenario(configuration.getOplusExtraConfiguration().getScenario(), 3) || UNSPPORT_LOCAL_LAYOUT_PACKAGE.equals(this.mViewRootImpl.mWindowAttributes.packageName)))) {
            return false;
        }
        if (displayId == 0 && PACKAGES_NEED_SYNC_BINDER.contains(ActivityThread.currentPackageName())) {
            return false;
        }
        return displayId == 0 || (displayManagerGlobal = DisplayManagerGlobal.getInstance()) == null || (displayInfo = displayManagerGlobal.getDisplayInfo(displayId)) == null || !MIRAGE_CAR_DISPALY.equals(displayInfo.name);
    }

    public void onDisplayChanged(int changedDisplayId) {
        if (this.mViewRootImpl == null) {
            return;
        }
        Log.d(TAG, "onDisplayChanged " + changedDisplayId + " for VRI " + this.mViewRootImpl);
    }

    public boolean isMirageDisplayAdded() {
        return this.mIsMirageDisplayAdded;
    }

    public void onWindowPreDraw() {
        if (this.mTransparentWindowDetector != null) {
            this.mTransparentWindowDetector.onWindowBeginDraw();
        }
    }

    public void onWindowPostDraw() {
        if (this.mTransparentWindowDetector != null) {
            this.mTransparentWindowDetector.onWindowEndDraw();
        }
    }

    public void onViewPreDrawn(View view) {
        if (this.mTransparentWindowDetector != null) {
            this.mTransparentWindowDetector.onViewPreDrawn(view);
        }
    }

    public void onViewPostDrawn(View view) {
        if (this.mTransparentWindowDetector != null) {
            this.mTransparentWindowDetector.onViewPostDrawn(view);
        }
    }

    public void hookSetBinderUxFlag(boolean applyToUx, WindowManager.LayoutParams windowAttributes) {
        if (windowAttributes == null || this.mViewRootImpl == null) {
            return;
        }
        Context context = this.mViewRootImpl.getWrapper().getContext();
        Configuration config = context != null ? context.getResources().getConfiguration() : null;
        if (windowAttributes.type == 3 || ((config != null && config.windowConfiguration.getActivityType() == 2) || PKG_CAMERA.equals(this.mViewRootImpl.mBasePackageName))) {
            int flag = applyToUx ? 2 : 0;
            if (DEBUG_PANIC) {
                Slog.i(TAG, "hookSetBinderUxFlag:" + applyToUx + " mBasePackageName:" + this.mViewRootImpl.mBasePackageName);
            }
            ((IOplusUIFirstManager) OplusFeatureCache.getOrCreate(IOplusUIFirstManager.DEFAULT, new Object[0])).setBinderThreadUxFlag(-1, flag);
        }
    }

    public void setViewUxFlag(boolean applyUx) {
        if (DEBUG_PANIC) {
            String packageName = "";
            if (this.mViewRootImpl != null) {
                packageName = this.mViewRootImpl.mBasePackageName;
            }
            Slog.i(TAG, "setViewUxFlag " + applyUx + " for " + packageName);
        }
        int flag = 0;
        if (applyUx) {
            flag = 1;
            if (this.mViewRootImpl != null && "com.allpower.pickcolor".equals(this.mViewRootImpl.mBasePackageName)) {
                flag = 2;
            }
        }
        ((IOplusUIFirstManager) OplusFeatureCache.getOrCreate(IOplusUIFirstManager.DEFAULT, new Object[0])).setBinderThreadUxFlag(-1, flag);
    }

    public void saveBarrierEvent(int syncBarrier) {
        if (this.isCommercialVersion) {
            return;
        }
        try {
            if (this.mBarrierEvents.size() > 3) {
                this.mPrintBarrierNum++;
                if (this.mPrintBarrierNum * 1000 < 5000) {
                    Log.e(TAG, "There are over 3 barrier(s) not removed.");
                    return;
                }
                return;
            }
            this.mPrintBarrierNum = 0;
            this.mBarrierEvents.put(Integer.valueOf(syncBarrier), Thread.currentThread().getName());
        } catch (Exception e) {
            Log.d(TAG, "Failed to savePostBarrierEvent " + syncBarrier + " " + e.getMessage());
        }
    }

    public void removeBarrierEvent(int syncBarrier) {
        if (this.isCommercialVersion) {
            return;
        }
        try {
            this.mBarrierEvents.remove(Integer.valueOf(syncBarrier));
            this.mBarrierDcsLog.remove(Integer.valueOf(syncBarrier));
            if (this.mBarrierEvents.size() > 0) {
                Set<Integer> keySet = this.mBarrierEvents.keySet();
                int minBarrier = Integer.MAX_VALUE;
                for (Integer keyBarrier : keySet) {
                    if (keyBarrier.intValue() < minBarrier) {
                        minBarrier = keyBarrier.intValue();
                    }
                }
                if (syncBarrier > minBarrier) {
                    boolean isDcsLog = false;
                    if (this.mBarrierDcsLog.get(Integer.valueOf(minBarrier)) != null) {
                        isDcsLog = this.mBarrierDcsLog.get(Integer.valueOf(minBarrier)).booleanValue();
                    }
                    if (!isDcsLog) {
                        String threadName = this.mBarrierEvents.get(Integer.valueOf(minBarrier));
                        this.mBarrierDcsLog.put(Integer.valueOf(minBarrier), true);
                        startSyncBarrierMonitor(minBarrier, threadName);
                    }
                }
            }
        } catch (Exception e) {
            Log.d(TAG, "Failed to removeBarrierEvent " + syncBarrier + " " + e.getMessage());
        }
    }

    private boolean isCommercialVersion() {
        if (ActivityThread.isSystem()) {
            return true;
        }
        ActivityThread currThread = ActivityThread.currentActivityThread();
        if (currThread != null) {
            return currThread.mOplusActivityThreadExt.isCommercialVersion();
        }
        return false;
    }

    private void startSyncBarrierMonitor(int syncBarrier, String threadName) {
        Handler backgroundHandler = OplusViewBackgroundThread.getHandler();
        if (this.mSyncBarrierMonitor == null) {
            this.mSyncBarrierMonitor = getViewDebugManager().getNewSyncBarrierMonitor(syncBarrier, threadName);
        } else {
            this.mSyncBarrierMonitor.updateBarrierMonitor(syncBarrier, threadName);
        }
        Log.v(TAG, "startSyncBarrierMonitor : " + syncBarrier + " ,name: " + threadName);
        backgroundHandler.post(this.mSyncBarrierMonitor);
    }

    public void markOnDumpStart() {
        long currentTime = SystemClock.elapsedRealtime();
        long intervalTime = currentTime - this.mLastScheduleTraversalTime;
        Log.d(TAG, "markOnDumpStart, intervalTime from last scheduleTraversals is " + intervalTime);
    }

    public void applyViewLocationOffsetIfNeeded(int[] outLocation) {
        FlexibleWindowManager.getInstance().applyViewLocationOffsetIfNeeded(this.mViewRootImpl, outLocation, (PACKAGES_VIEW_LOCATION_OFFSET_WHITE_LIST.contains(this.mViewRootImpl.mBasePackageName) && !this.mViewRootImpl.mAccessibilityManager.isEnabled()) || ACTIVITY_VIEW_LOCATION_OFFSET_WHITE_LIST.contains(getActivityName()));
    }

    public void updateFlexibleTaskFrame(Bundle bundle, boolean needCallback) {
        if (bundle == null) {
            this.mScenario = 0;
            this.mFlexibleFrame.setEmpty();
            return;
        }
        if (needCallback) {
            synchronized (FRAME_CHANGE_CALLBACKS) {
                for (int i = FRAME_CHANGE_CALLBACKS.size() - 1; i >= 0; i--) {
                    FRAME_CHANGE_CALLBACKS.get(i).onFlexibleTaskFrameChanged(bundle);
                }
            }
        }
        this.mScenario = bundle.getInt(FlexibleWindowManager.KEY_LAUNCH_TASK_SCENARIO, 0);
        Rect embeddedFrame = (Rect) bundle.getParcelable(FlexibleWindowManager.KEY_TASK_FRAME);
        this.mFlexibleScale = bundle.getFloat(FlexibleWindowManager.KEY_LAUNCH_TASK_SCALE, 1.0f);
        if (this.mScenario == 2 && embeddedFrame != null && !embeddedFrame.isEmpty()) {
            this.mFlexibleFrame.set(embeddedFrame);
            Log.d(TAG, "updateFlexibleTaskFrame: embeddedFrame=" + embeddedFrame + " mFlexibleScale = " + this.mFlexibleScale);
        } else {
            this.mFlexibleFrame.setEmpty();
        }
    }

    public Rect getFlexibleWindowFrame() {
        return this.mFlexibleFrame;
    }

    public void addTaskFrameChangeCallback(FlexibleTaskFrameChangeCallback callback) {
        synchronized (FRAME_CHANGE_CALLBACKS) {
            FRAME_CHANGE_CALLBACKS.add(callback);
        }
    }

    public void removeTaskFrameChangeCallback(FlexibleTaskFrameChangeCallback callback) {
        synchronized (FRAME_CHANGE_CALLBACKS) {
            FRAME_CHANGE_CALLBACKS.remove(callback);
        }
    }

    public void applyViewLocationOffsetForCanvas(int[] outLocation) {
        if (this.mScenario == 2 && this.mFlexibleFrame != null && !this.mFlexibleFrame.isEmpty()) {
            outLocation[0] = this.mFlexibleFrame.left + ((int) (outLocation[0] * this.mFlexibleScale));
            outLocation[1] = this.mFlexibleFrame.top + ((int) (outLocation[1] * this.mFlexibleScale));
        }
    }

    private String getActivityName() {
        ComponentName componentName;
        Activity activity = getActivityFromView();
        if (activity != null && (componentName = activity.getComponentName()) != null) {
            return componentName.flattenToString();
        }
        return "";
    }

    private IOplusViewDragManager getViewDragManager() {
        if (this.mOplusViewDragManager == null) {
            this.mOplusViewDragManager = (IOplusViewDragManager) OplusFeatureCache.getOrCreate(IOplusViewDragManager.DEFAULT, new Object[0]);
            return this.mOplusViewDragManager;
        }
        return this.mOplusViewDragManager;
    }

    public boolean cancelRelayoutWithNoSizeChange(boolean frameChanged, boolean configChanged, boolean attachedFrameChanged, boolean displayChanged, boolean compatScaleChanged, boolean dragResizingChanged) {
        boolean noSizeChange = (frameChanged || attachedFrameChanged || dragResizingChanged || compatScaleChanged) ? false : true;
        boolean noConfigOrDisplayChange = (configChanged || displayChanged) ? false : true;
        if (!noSizeChange || !noConfigOrDisplayChange || !PACKAGES_NEED_CANCEL_RELAYOUT.contains(this.mViewRootImpl.mBasePackageName)) {
            return false;
        }
        Slog.d(TAG, "cancelRelayoutWithNoSizeChange and package is: " + this.mViewRootImpl.mBasePackageName);
        return true;
    }

    public void setBackgroundBlurRadius(int radius, float[] blurParams) {
        if (!this.mAcquiredBlurProp) {
            this.mBlurCache = SystemProperties.getInt("debug.sf.disable_client_composition_cache", 0);
            this.mAcquiredBlurProp = true;
        }
        if (this.mBlurCache == 1 && this.mBlurParamSurfaceControl != null) {
            Log.d(TAG, "unsupported cache");
            this.mBlurRadius = 0;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        if (radius <= 0) {
            if (this.mBlurParamSurfaceControl != null) {
                Log.d(TAG, "remove SurfaceControl");
                transaction.remove(this.mBlurParamSurfaceControl);
                this.mBlurParamSurfaceControl = null;
                this.mBlurRadius = radius;
                transaction.apply();
                return;
            }
            return;
        }
        if (blurParams == null) {
            Log.d(TAG, "blurParams is null");
            return;
        }
        if (this.mBlurParamSurfaceControl == null) {
            createBlurParamSurfaceControl(transaction, radius, blurParams);
        } else if (this.mViewRootImpl.getSurfaceControl().isValid()) {
            Log.d(TAG, "use SurfaceControl..");
            transaction.setBackgroundBlurRadius(this.mBlurParamSurfaceControl, radius, blurParams);
            transaction.reparent(this.mBlurParamSurfaceControl, this.mViewRootImpl.getSurfaceControl());
            transaction.setRelativeLayer(this.mBlurParamSurfaceControl, this.mViewRootImpl.getSurfaceControl(), -1);
            this.mBlurDestroy = false;
            transaction.apply();
        }
        this.mBlurParams = blurParams;
        this.mBlurRadius = radius;
    }

    public boolean loggingWhenFolding(Configuration configToReport, int hostVisibility, boolean hasWindowFocus) {
        boolean isViewVisible = hostVisibility == 0;
        return isViewVisible && hasWindowFocus && OplusFoldScreenSwitchUtils.loggingWhenFolding(configToReport);
    }

    private void updateBackgroundBlurRadius() {
        if (this.mBlurRadius <= 0 || this.mBlurParams == null) {
            return;
        }
        if (this.mBlurParamSurfaceControl == null) {
            Log.d(TAG, "updateBackgroundBlurRadius create.");
            createBlurParamSurfaceControl(new SurfaceControl.Transaction(), this.mBlurRadius, this.mBlurParams);
        } else if (this.mBlurDestroy) {
            Log.d(TAG, "updateBackgroundBlurRadius show.");
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setBackgroundBlurRadius(this.mBlurParamSurfaceControl, this.mBlurRadius, this.mBlurParams);
            transaction.reparent(this.mBlurParamSurfaceControl, this.mViewRootImpl.getSurfaceControl());
            transaction.setRelativeLayer(this.mBlurParamSurfaceControl, this.mViewRootImpl.getSurfaceControl(), -1);
            transaction.apply();
            this.mBlurDestroy = false;
        }
    }

    private void destroyBackgroundBlurRadius() {
        if (this.mBlurParamSurfaceControl != null) {
            Log.d(TAG, "destroyBackgroundBlurRadius");
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.remove(this.mBlurParamSurfaceControl);
            this.mBlurParamSurfaceControl = null;
            this.mBlurDestroy = true;
            transaction.apply();
        }
    }

    private void createBlurParamSurfaceControl(SurfaceControl.Transaction transaction, int radius, float[] blurParams) {
        this.mBlurParamSurfaceControl = new SurfaceControl.Builder().setName(this.mViewRootImpl.getSurfaceControl() + "#BlurParamsSurface").setParent(this.mViewRootImpl.getSurfaceControl()).build();
        transaction.setBackgroundBlurRadius(this.mBlurParamSurfaceControl, radius, blurParams);
        transaction.setRelativeLayer(this.mBlurParamSurfaceControl, this.mViewRootImpl.getSurfaceControl(), -1);
        transaction.show(this.mBlurParamSurfaceControl);
        transaction.apply();
    }

    public boolean hookDispatchDragEvent(DragEvent event, View rootView, final View.AttachInfo attachInfo, WindowManager.LayoutParams windowAttributes) {
        if (!isDragFeatureEnabledForCurrentPackage()) {
            return rootView.dispatchDragEvent(event);
        }
        if (!TextUtils.isEmpty(attachInfo.mDragBitmapPath) && event.getAction() == 4) {
            final String toBeDeletedBitmapPath = new String(attachInfo.mDragBitmapPath);
            Log.d(TAG, "Posted a delay task to delete " + toBeDeletedBitmapPath);
            OplusViewBackgroundThread.getHandler().postDelayed(new Runnable() { // from class: android.view.ViewRootImplExtImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    ViewRootImplExtImpl.this.deleteBitmapAfterDropIfNeeded(attachInfo, toBeDeletedBitmapPath);
                }
            }, 2000L);
        }
        if (attachInfo != null) {
            if (attachInfo.mDragData == null || getViewDragManager().getClipData() == null) {
                if ((event.getClipData() != null && getViewDragManager().getClipData() != null) || isSubWindowType(windowAttributes)) {
                    return true;
                }
                return rootView.dispatchDragEvent(event);
            }
            return true;
        }
        return true;
    }

    private boolean isSubWindowType(WindowManager.LayoutParams windowAttributes) {
        return windowAttributes.type >= 1000 && windowAttributes.type <= 1999;
    }

    private boolean isDragFeatureEnabledForCurrentPackage() {
        return getViewDragManager().getDragConfig() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteBitmapAfterDropIfNeeded(View.AttachInfo attachInfo, String bitmapPathStr) {
        if (!TextUtils.isEmpty(bitmapPathStr)) {
            File file = new File(bitmapPathStr);
            if (file.exists()) {
                file.delete();
                Log.d(TAG, "Deleted file success" + bitmapPathStr);
            }
            if (attachInfo != null && bitmapPathStr.equals(attachInfo.mDragBitmapPath)) {
                attachInfo.mDragBitmapPath = null;
            }
        }
    }

    public boolean delayNotifyFramePending() {
        FrameInfo frameInfo = this.mViewRootImpl.mChoreographer.mFrameInfo;
        if (frameInfo.frameInfo[5] > frameInfo.frameInfo[7]) {
            return false;
        }
        if (this.mNotifyFramePendingRun == null) {
            this.mNotifyFramePendingRun = new NotifyFramePendingAction(this.mViewRootImpl);
        }
        if (this.mNotifyFramePendingRun.getViewRootImpl() == null) {
            return false;
        }
        long delayMillis = ((-this.mViewRootImpl.mChoreographer.getFrameIntervalNanos()) / 1000000) - 1;
        if (delayMillis > 0) {
            return false;
        }
        this.mViewRootImpl.mChoreographer.postCallbackDelayed(1, this.mNotifyFramePendingRun, null, delayMillis);
        return true;
    }

    public View.DragShadowBuilder getDragShadowBuilderForWebView(View view, ClipData data) {
        if (view == null || data == null || getViewDragManager().getClipData() != null) {
            return null;
        }
        return getViewDragManager().getDragShadowBuilderForWebView(view, data);
    }

    public void transformCoordinateToAbs(Point outLocation) {
        Configuration configuration;
        Rect rect;
        if (isFlexibleTaskAndHasCaption() && (configuration = this.mViewRootImpl.mContext.getResources().getConfiguration()) != null && (rect = configuration.windowConfiguration.getBounds()) != null && this.mViewRootImpl.getWrapper().getLastReportedActivityWindowInfo() != null) {
            float scale = this.mViewRootImpl.getWrapper().getLastReportedActivityWindowInfo().getTaskScale();
            outLocation.x = (int) (((outLocation.x - rect.left) * scale) + rect.left);
            outLocation.y = (int) (((outLocation.y - rect.top) * scale) + rect.top);
        }
    }

    public void setResident(boolean resident) {
        this.mResident = resident;
    }

    public boolean isResident() {
        return this.mResident;
    }

    public boolean setHideByCache(boolean hideByCache) {
        if (!this.mResident) {
            return false;
        }
        if (hideByCache && isFinishCalled()) {
            return false;
        }
        if (this.mHideByCache == hideByCache) {
            return hideByCache;
        }
        this.mHideByCache = hideByCache;
        ThreadedRenderer renderer = this.mViewRootImpl.mAttachInfo.mThreadedRenderer;
        if (hideByCache) {
            forceNextRelayout("rebuiltByCache");
            if (renderer != null) {
                renderer.discardFreeBuffers();
            }
        } else if (renderer != null) {
            renderer.allocateBuffers();
        }
        return hideByCache;
    }

    public boolean isHideByCache() {
        return this.mHideByCache;
    }

    private void forceNextRelayout(String reason) {
        this.mViewRootImpl.mForceNextWindowRelayout = true;
        this.mViewRootImpl.mReportNextDraw = true;
        this.mViewRootImpl.mLastReportNextDrawReason = reason;
    }

    private boolean isFinishCalled() {
        return this.mViewRootImpl.getView() != null && (this.mViewRootImpl.getView().getContext() instanceof Activity) && ((Activity) this.mViewRootImpl.getView().getContext()).isFinishing();
    }
}
