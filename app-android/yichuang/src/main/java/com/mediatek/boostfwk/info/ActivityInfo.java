package com.mediatek.boostfwk.info;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.graphics.BLASTBufferQueue;
import android.os.Bundle;
import android.os.Process;
import android.util.SparseArray;
import android.view.Surface;
import android.view.ThreadedRenderer;
import android.view.ViewConfiguration;
import android.view.Window;
import android.view.WindowManager;
import com.mediatek.boostfwk.identify.launch.LaunchIdentify;
import com.mediatek.boostfwk.policy.frame.FrameDecision;
import com.mediatek.boostfwk.utils.Config;
import com.mediatek.boostfwk.utils.LogUtil;
import com.mediatek.boostfwk.utils.TasksUtil;
import com.mediatek.boostfwk.utils.Util;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public final class ActivityInfo {
    private static final int DEFAULT_MIN_FLING_VELOCITY = 500;
    private static final int DEFAULT_TOUCH_SLOP = 24;
    public static final int NON_RENDER_THREAD_TID = -1;
    public static final int NO_CHECKED_STATUS = 0;
    public static final int PAGE_TYPE_AOSP_DESIGN = 1;
    public static final int PAGE_TYPE_AOSP_DESIGN_COMPOSE = 1024;
    public static final int PAGE_TYPE_AOSP_DESIGN_MULTI_FRAME = 4096;
    public static final int PAGE_TYPE_FLUTTER = 8;
    public static final int PAGE_TYPE_SPECIAL_DESIGN = 2;
    public static final int PAGE_TYPE_SPECIAL_DESIGN_FULLSCREEN_GLTHREAD = 64;
    public static final int PAGE_TYPE_SPECIAL_DESIGN_MAP = 256;
    public static final int PAGE_TYPE_SPECIAL_DESIGN_MUTIL_DRAW = 512;
    public static final int PAGE_TYPE_SPECIAL_DESIGN_NO_ACTIVITY = 128;
    public static final int PAGE_TYPE_SPECIAL_DESIGN_RO = 2048;
    public static final int PAGE_TYPE_WEBVIEW = 4;
    public static final int PAGE_TYPE_WEBVIEW_60FPS = 32;
    public static final int PAGE_TYPE_WEBVIEW_APPBRAND = 16;
    public static final int SBE_MASK_BUFFER_COUNT_HINT = 16;
    public static final int SBE_MASK_DEBUG_HINT = 8;
    public static final int SBE_MASK_FRAME_HINT = 2;
    public static final int SBE_MASK_RECUE_HINT = 1;
    public static final int SBE_MASK_SKIP_FRAME_END_HINT = 4;
    public static final int SBE_MASK_SKIP_INSERT_FRAME = 1610547200;
    private static final String TAG = "ActivityInfo";
    private ArrayList<ActivityChangeListener> activityChangeListeners;
    private WindowManager.LayoutParams attrs;
    private ViewConfiguration mConfiguration;
    private int mSpecificRenderSize;
    private String mSpecificRenderStr;
    private static int mSBEMask = 0;
    private static ActivityInfo instance = null;
    private static final Object LOCK = new Object();
    private WeakReference<Context> activityContext = null;
    private float density = -1.0f;
    private String packageName = null;
    private int mRenderThreadTid = Integer.MIN_VALUE;
    private int mWebviewRenderPid = Integer.MIN_VALUE;
    private int mFlutterRenderTid = Integer.MIN_VALUE;
    private int mTouchSlop = DEFAULT_TOUCH_SLOP;
    private int mMinimumFlingVelocity = 500;
    ActivityStateListener mActivityStateListener = null;
    private volatile int mActivityCount = 0;
    private int mPageType = 0;
    private boolean mIsMutilDrawPage = false;
    public String mGLTaskName = null;
    private final int CAPACITY_DEFAULT_SIZE = 20;
    private LinkedList<Integer> mLatestFrameCapacity = new LinkedList<>();
    private SparseArray<WeakReference<ThreadedRenderer>> mWeakThreadedRenderArray = null;
    private WeakReference<ThreadedRenderer> mWeakThreadedRender = null;
    private WeakReference<BLASTBufferQueue> mWeakBlastBufferQueue = null;
    private SparseArray<List<RenderInfo>> mRenderInfoArray = new SparseArray<>();
    private List<String> mFlutterRenderList = new ArrayList();
    private String mFlutterRenderNameList = "";

    private ActivityInfo() {
        this.activityChangeListeners = null;
        this.mSpecificRenderStr = null;
        this.mSpecificRenderSize = 0;
        this.activityChangeListeners = new ArrayList<>(10);
        this.mSpecificRenderStr = "JNISurfaceTextu,CrGpuMain,Chrome_InProcGp";
        this.mSpecificRenderSize = 3;
    }

    public static ActivityInfo getInstance() {
        if (instance == null) {
            synchronized (LOCK) {
                if (instance == null) {
                    instance = new ActivityInfo();
                }
            }
        }
        return instance;
    }

    public Context getContext() {
        if (this.activityContext == null) {
            return null;
        }
        return this.activityContext.get();
    }

    public void setContext(Context context) {
        if (context == null) {
            return;
        }
        if (this.activityContext == null) {
            this.activityContext = new WeakReference<>(context);
            initialBasicInfo(context);
        } else if (!context.equals(this.activityContext.get())) {
            this.activityContext.clear();
            this.activityContext = new WeakReference<>(context);
            initialBasicInfo(context);
        }
        notifyActivityUpdate(context);
    }

    private void initialBasicInfo(Context context) {
        this.attrs = null;
        this.density = context.getResources().getDisplayMetrics().density;
        this.packageName = context.getPackageName();
        if (this.mActivityStateListener == null) {
            this.mActivityStateListener = new ActivityStateListener();
            if (context instanceof Activity) {
                Application app = ((Activity) context).getApplication();
                app.registerActivityLifecycleCallbacks(this.mActivityStateListener);
                this.mActivityCount++;
                this.mConfiguration = ViewConfiguration.get(context);
                if (this.mConfiguration != null) {
                    this.mTouchSlop = this.mConfiguration.getScaledTouchSlop();
                    this.mMinimumFlingVelocity = this.mConfiguration.getScaledMinimumFlingVelocity();
                } else {
                    this.mTouchSlop = ViewConfiguration.getTouchSlop();
                    this.mMinimumFlingVelocity = ViewConfiguration.getMinimumFlingVelocity();
                }
            }
            if (Config.getBoostFwkVersion() > 2) {
                FrameDecision.getInstance();
            }
            if (Config.isEnableSBEMbrain()) {
                ScrollMbrainSync.getInstance();
            }
        }
    }

    private void notifyActivityUpdate(Context context) {
        this.mPageType = 0;
        this.mIsMutilDrawPage = false;
        Config.resetFeatureOption();
        Iterator<ActivityChangeListener> it = this.activityChangeListeners.iterator();
        while (it.hasNext()) {
            ActivityChangeListener listener = it.next();
            listener.onChange(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAllActivityPause(Context context) {
        Iterator<ActivityChangeListener> it = this.activityChangeListeners.iterator();
        while (it.hasNext()) {
            ActivityChangeListener listener = it.next();
            listener.onAllActivityPaused(context);
        }
        if (Config.isEnableSBEMbrain()) {
            ScrollMbrainSync.tryunRegisterCallback();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyActivityPause(Context context) {
        Iterator<ActivityChangeListener> it = this.activityChangeListeners.iterator();
        while (it.hasNext()) {
            ActivityChangeListener listener = it.next();
            listener.onActivityPaused(context);
        }
    }

    public WindowManager.LayoutParams getWindowLayoutAttr() {
        if (this.attrs != null) {
            return this.attrs;
        }
        if (this.activityContext == null) {
            return null;
        }
        Context context = this.activityContext.get();
        Window win = null;
        if (context != null && (context instanceof Activity)) {
            win = ((Activity) context).getWindow();
        }
        if (win == null) {
            return null;
        }
        this.attrs = win.getAttributes();
        return this.attrs;
    }

    public float getDensity() {
        return this.density;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public void setRenderThreadTid(int renderThreadTid) {
        this.mRenderThreadTid = renderThreadTid;
    }

    public int getRenderThreadTid() {
        if (this.mRenderThreadTid == Integer.MIN_VALUE) {
            this.mRenderThreadTid = TasksUtil.findRenderTheadTid(Process.myPid());
        }
        return this.mRenderThreadTid;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public interface ActivityChangeListener {
        void onChange(Context context);

        default void onAllActivityPaused(Context c) {
        }

        default void onActivityPaused(Context c) {
        }
    }

    public void registerActivityListener(ActivityChangeListener changeListener) {
        if (changeListener == null) {
            return;
        }
        this.activityChangeListeners.add(changeListener);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public class ActivityStateListener implements Application.ActivityLifecycleCallbacks {
        public ActivityStateListener() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            ActivityInfo.this.mActivityCount++;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            ActivityInfo activityInfo = ActivityInfo.this;
            int i = activityInfo.mActivityCount - 1;
            activityInfo.mActivityCount = i;
            if (i == 0) {
                ActivityInfo.this.notifyAllActivityPause(activity);
            }
            ActivityInfo.this.notifyActivityPause(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    public int getPageType() {
        if (this.mPageType != 0) {
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd(TAG, "pageType--> " + pageType2Str());
            }
            LogUtil.traceMessage("pageType " + this.mPageType);
            return this.mPageType;
        }
        Context context = getContext();
        if (context == null) {
            this.mPageType = PAGE_TYPE_SPECIAL_DESIGN_NO_ACTIVITY;
            return this.mPageType;
        }
        this.mRenderInfoArray.clear();
        Map<String, Integer> threads = TasksUtil.getCurProcThreadNameMap();
        if (threads == null || threads.isEmpty()) {
            this.mPageType = 0;
            return this.mPageType;
        }
        String hasMapTask = TasksUtil.hasMapTask(threads);
        this.mGLTaskName = hasMapTask;
        if (hasMapTask != null) {
            this.mPageType = 258;
        }
        if (Util.IsFullScreen(getWindowLayoutAttr()) && (isPage(PAGE_TYPE_SPECIAL_DESIGN_MAP) || TasksUtil.hasGLTask(threads))) {
            this.mPageType = 64;
        } else {
            if (TasksUtil.isAppBrand()) {
                this.mPageType |= 18;
            }
            if (TasksUtil.isFlutterApp(context)) {
                this.mPageType |= 10;
                tryUpdateRenderInfo(8, "\\d*.raster", "\\d*.ui", threads);
                updateFlutterRenderTaskInfo();
            }
            if (TasksUtil.isWebview(threads)) {
                if (Config.getBoostFwkVersion() <= 2 && !isPage(DEFAULT_TOUCH_SLOP) && ScrollState.getRefreshRate() == ScrollState.REFRESHRATE_60) {
                    this.mPageType |= 34;
                } else {
                    this.mPageType |= 6;
                }
                this.mWebviewRenderPid = Integer.MIN_VALUE;
            }
            if (this.packageName != null && Config.GAME_FILTER_LIST.contains(this.packageName)) {
                this.mPageType |= 2050;
                tryUpdateRenderInfo(PAGE_TYPE_SPECIAL_DESIGN_RO, "Thread-\\d*", "", threads);
            }
            if (!isSpecialPageDesign()) {
                this.mPageType = 1;
                if (TasksUtil.hasCompose(context.getClass().getClassLoader())) {
                    this.mPageType |= 1024;
                }
            }
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceAndMLogd(TAG, getPackageName() + " finally pageType--> " + pageType2Str());
        }
        return this.mPageType;
    }

    public void markAsMutilDrawPage() {
        if (this.mPageType != 0) {
            this.mPageType |= 512;
        } else {
            this.mIsMutilDrawPage = true;
        }
    }

    private void addOrRemovePageType(boolean add, int pageType) {
        if (this.mPageType == 0) {
            return;
        }
        if (add) {
            this.mPageType |= pageType;
        } else {
            this.mPageType &= ~pageType;
        }
    }

    public void mutilFramePage(boolean add) {
        addOrRemovePageType(add, PAGE_TYPE_AOSP_DESIGN_MULTI_FRAME);
    }

    public void clearMutilDrawPage() {
        if (this.mPageType != 0) {
            this.mPageType &= -513;
        }
        this.mIsMutilDrawPage = false;
    }

    public boolean isMutilDrawPage() {
        return isPage(512);
    }

    public boolean isSpecialPageDesign() {
        return isPage(2);
    }

    public boolean isAOSPPageDesign() {
        return isPage(1);
    }

    public boolean isPage(int pageType) {
        return (this.mPageType & pageType) != 0;
    }

    public String pageType2Str() {
        if (!LogUtil.DEBUG) {
            return "";
        }
        int i = this.mPageType;
        if (this.mPageType == 0) {
            return "NO_CHECKED_STATUS";
        }
        if (isPage(PAGE_TYPE_SPECIAL_DESIGN_NO_ACTIVITY)) {
            return "PAGE_TYPE_SPECIAL_DESIGN_NO_ACTIVITY";
        }
        if (isPage(1)) {
            if (isPage(1024)) {
                return "PAGE_TYPE_AOSP_DESIGN & PAGE_TYPE_AOSP_DESIGN_COMPOSE";
            }
            return "PAGE_TYPE_AOSP_DESIGN";
        }
        if (isPage(64)) {
            return "PAGE_TYPE_SPECIAL_DESIGN_FULLSCREEN_GLTHREAD";
        }
        String result = isPage(4) ? "PAGE_TYPE_SPECIAL_DESIGN & PAGE_TYPE_WEBVIEW" : "PAGE_TYPE_SPECIAL_DESIGN";
        if (isPage(8)) {
            result = result + " & PAGE_TYPE_FLUTTER";
        }
        if (isPage(32)) {
            result = result + " & PAGE_TYPE_WEBVIEW_60FPS";
        }
        if (isPage(16)) {
            result = result + " & PAGE_TYPE_WEBVIEW_APPBRAND";
        }
        if (isPage(PAGE_TYPE_SPECIAL_DESIGN_MAP)) {
            result = result + " & PAGE_TYPE_SPECIAL_DESIGN_MAP";
        }
        if (isPage(512)) {
            return result + " & PAGE_TYPE_SPECIAL_DESIGN_MUTIL_DRAW";
        }
        return result;
    }

    private void tryUpdateRenderInfo(int pageType, String renderRegex, String depRegex, Map<String, Integer> threads) {
        if (renderRegex == null || depRegex == null) {
            return;
        }
        List<RenderInfo> renders = this.mRenderInfoArray.get(pageType);
        if (renders != null) {
            renders.clear();
        }
        List<String> depList = new ArrayList<>();
        List<Integer> depTidList = new ArrayList<>();
        Set<String> theadNames = threads.keySet();
        for (String taskName : theadNames) {
            if (taskName != null && taskName.matches(renderRegex)) {
                RenderInfo render = new RenderInfo();
                render.renderName = taskName;
                render.renderTid = threads.get(taskName).intValue();
                if (renders == null) {
                    renders = new ArrayList();
                    renders.add(render);
                } else if (!renders.contains(render)) {
                    renders.add(render);
                }
            }
            if (taskName != null && taskName.matches(depRegex)) {
                depList.add(taskName);
                depTidList.add(threads.get(taskName));
            }
        }
        if (renders != null && renders.size() > 0) {
            for (RenderInfo render2 : renders) {
                render2.knownDepNameList.addAll(depList);
                render2.knownDepTidList.addAll(depTidList);
                if (LogUtil.DEBUG) {
                    LogUtil.traceAndMLogd(TAG, "add a new render for page " + pageType + " render->" + render2);
                }
                if (pageType != 1 && !this.mSpecificRenderStr.contains(render2.renderName)) {
                    this.mSpecificRenderStr += "," + render2.renderName;
                    this.mSpecificRenderSize++;
                }
            }
            this.mRenderInfoArray.put(pageType, renders);
        }
        if (pageType != 1 && depList.size() > 0) {
            for (String depName : depList) {
                if (!this.mSpecificRenderStr.contains(depName)) {
                    this.mSpecificRenderStr += "," + depName;
                    this.mSpecificRenderSize++;
                }
            }
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd(TAG, "final SpecificRender=" + this.mSpecificRenderStr + " size=" + this.mSpecificRenderSize);
            }
        }
    }

    public int updateSpecialPageTypeIfNecessary(boolean isRunning, int pageType) {
        if (isRunning) {
            this.mPageType |= pageType;
        } else {
            this.mPageType &= ~pageType;
        }
        if (this.mPageType == 2) {
            this.mPageType = 1;
        }
        if (LogUtil.DEBUG) {
            LogUtil.traceAndLog(TAG, "updateSpecialPageTypeIfNecessary  mPageType = " + this.mPageType);
        }
        return this.mPageType;
    }

    public int getSpecificRenderSize() {
        return this.mSpecificRenderSize;
    }

    public String getSpecificRenderStr() {
        return this.mSpecificRenderStr;
    }

    public List<RenderInfo> getRendersByPageType(int pageType) {
        return this.mRenderInfoArray.get(pageType);
    }

    public void tryUpdateWebViewRenderPid() {
        if (LogUtil.DEBUG) {
            LogUtil.mLogd(TAG, "tryUpdateWebViewRenderPid");
        }
        List<RenderInfo> renders = this.mRenderInfoArray.get(4);
        if (renders == null) {
            renders = new ArrayList();
        } else {
            renders.clear();
        }
        Context context = getContext();
        if (context != null) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(LaunchIdentify.HOSTTYPE_ACTIVITY);
            if (activityManager == null) {
                this.mWebviewRenderPid = -1;
                return;
            }
            List<ActivityManager.RunningAppProcessInfo> processInfos = activityManager.getRunningAppProcesses();
            if (processInfos == null) {
                this.mWebviewRenderPid = -1;
                return;
            }
            int l = TasksUtil.BLINK_WEBVIEW_PROCESS.length;
            for (ActivityManager.RunningAppProcessInfo p : processInfos) {
                String pName = p.processName;
                if (pName != null) {
                    for (int i = 0; i < l; i++) {
                        if (pName.contains(TasksUtil.BLINK_WEBVIEW_PROCESS[i])) {
                            RenderInfo renderInfo = new RenderInfo();
                            renderInfo.renderName = TasksUtil.BLINK_WEBVIEW_RENDER_NAME;
                            renderInfo.renderPid = p.pid;
                            renders.add(renderInfo);
                            if (LogUtil.DEBUG) {
                                LogUtil.mLogd(TAG, "findGPUProcessPid pid=" + renderInfo.renderPid);
                            }
                        }
                    }
                }
            }
            this.mRenderInfoArray.put(4, renders);
        }
    }

    public int getWebViewRenderPid() {
        if (this.mWebviewRenderPid != Integer.MIN_VALUE) {
            return this.mWebviewRenderPid;
        }
        Context context = getContext();
        if (context != null) {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(LaunchIdentify.HOSTTYPE_ACTIVITY);
            if (activityManager == null) {
                this.mWebviewRenderPid = -1;
                return this.mWebviewRenderPid;
            }
            List<ActivityManager.RunningAppProcessInfo> processInfos = activityManager.getRunningAppProcesses();
            if (processInfos == null) {
                this.mWebviewRenderPid = -1;
                return this.mWebviewRenderPid;
            }
            int l = TasksUtil.BLINK_WEBVIEW_PROCESS.length;
            for (ActivityManager.RunningAppProcessInfo p : processInfos) {
                String pName = p.processName;
                if (pName != null) {
                    for (int i = 0; i < l; i++) {
                        if (pName.contains(TasksUtil.BLINK_WEBVIEW_PROCESS[i])) {
                            this.mWebviewRenderPid = p.pid;
                            if (LogUtil.DEBUG) {
                                LogUtil.mLogd(TAG, "findGPUProcessPid pid=" + this.mWebviewRenderPid);
                            }
                            return this.mWebviewRenderPid;
                        }
                    }
                }
            }
        }
        this.mWebviewRenderPid = -1;
        return this.mWebviewRenderPid;
    }

    public int getFlutterRenderTid() {
        if (this.mFlutterRenderTid != Integer.MIN_VALUE) {
            return this.mFlutterRenderTid;
        }
        this.mFlutterRenderTid = TasksUtil.findFlutterRenderTidForPid();
        return this.mFlutterRenderTid;
    }

    public void updateFlutterRenderTaskInfo() {
        synchronized (this.mRenderInfoArray) {
            StringBuilder renderTaskBuilder = new StringBuilder();
            this.mFlutterRenderList.clear();
            this.mFlutterRenderList.add(TasksUtil.FLUTTER_TASKS);
            renderTaskBuilder.append(TasksUtil.FLUTTER_TASKS);
            for (int i = 0; i < TasksUtil.FLUTTER_RENDER_TASK.length; i++) {
                String renderString = TasksUtil.FLUTTER_RENDER_TASK[i];
                if (!this.mFlutterRenderList.contains(renderString)) {
                    this.mFlutterRenderList.add(renderString);
                    renderTaskBuilder.append(",").append(renderString);
                }
            }
            List<RenderInfo> renders = this.mRenderInfoArray.get(8);
            if (renders != null && renders.size() > 0) {
                for (RenderInfo render : renders) {
                    String renderName = render.getRenderName();
                    if (renderName != null && !this.mFlutterRenderList.contains(renderName)) {
                        this.mFlutterRenderList.add(renderName);
                        renderTaskBuilder.append(",").append(renderName);
                    }
                }
            }
            this.mFlutterRenderNameList = renderTaskBuilder.toString();
            if (LogUtil.DEBUG) {
                LogUtil.mLogd(TAG, "updateFlutterRenderTaskInfo->" + this.mFlutterRenderList.toString() + " mFlutterRenderNameList->" + this.mFlutterRenderNameList);
            }
        }
    }

    public String getFlutterRenderTask() {
        return this.mFlutterRenderNameList;
    }

    public int getFlutterRenderTaskNum() {
        if (!Util.isEmptyStr(this.mFlutterRenderNameList) && this.mFlutterRenderList != null) {
            return this.mFlutterRenderList.size();
        }
        return 0;
    }

    public void setBufferQueue(BLASTBufferQueue blastBufferQueue) {
        if (blastBufferQueue != null) {
            this.mWeakBlastBufferQueue = new WeakReference<>(blastBufferQueue);
            if (LogUtil.DEBUG) {
                LogUtil.mLogd(TAG, "add new bufferqueue = " + blastBufferQueue);
            }
        }
    }

    public BLASTBufferQueue getBLASTBufferQueue() {
        if (this.mWeakBlastBufferQueue == null) {
            return null;
        }
        return this.mWeakBlastBufferQueue.get();
    }

    public void setThreadedRenderer(ThreadedRenderer threadedRenderer) {
        if (threadedRenderer == null) {
            return;
        }
        synchronized (LOCK) {
            if (this.mWeakThreadedRenderArray == null) {
                this.mWeakThreadedRenderArray = new SparseArray<>();
            }
            int index = threadedRenderer.hashCode();
            if (this.mWeakThreadedRenderArray.contains(index)) {
                return;
            }
            WeakReference<ThreadedRenderer> weakThreadedRender = new WeakReference<>(threadedRenderer);
            this.mWeakThreadedRenderArray.put(index, weakThreadedRender);
            if (LogUtil.DEBUG) {
                LogUtil.mLogd(TAG, "add new render = " + threadedRenderer);
            }
        }
    }

    public ThreadedRenderer getThreadedRenderer(boolean checkSurface) {
        ThreadedRenderer render;
        Surface surface;
        ThreadedRenderer render2;
        synchronized (LOCK) {
            if (this.mWeakThreadedRenderArray == null) {
                return null;
            }
            if (this.mWeakThreadedRender != null && (render2 = this.mWeakThreadedRender.get()) != null) {
                if (Config.getBoostFwkVersion() <= 2 || !checkSurface) {
                    return render2;
                }
                Surface surface2 = render2.getSurface();
                if (LogUtil.DEBUG) {
                    LogUtil.mLogd(TAG, "check cache render= " + render2 + " enable=" + (surface2 != null && surface2.isValid()));
                }
                if (surface2 != null && surface2.isValid()) {
                    return render2;
                }
            }
            synchronized (LOCK) {
                int size = this.mWeakThreadedRenderArray.size();
                if (size == 0) {
                    return null;
                }
                for (int i = size - 1; i >= 0; i--) {
                    int key = this.mWeakThreadedRenderArray.keyAt(i);
                    WeakReference<ThreadedRenderer> weakThreadedRender = this.mWeakThreadedRenderArray.get(key);
                    if (weakThreadedRender != null && (render = weakThreadedRender.get()) != null) {
                        if (Config.getBoostFwkVersion() > 2 && checkSurface && ((surface = render.getSurface()) == null || !surface.isValid())) {
                            if (LogUtil.DEBUG) {
                                LogUtil.mLogd(TAG, "check render= " + render + " enable=" + (surface != null && surface.isValid()));
                            }
                        } else {
                            this.mWeakThreadedRender = weakThreadedRender;
                            return render;
                        }
                    }
                }
                this.mWeakThreadedRenderArray.clear();
                return null;
            }
        }
    }

    public ThreadedRenderer getThreadedRenderer() {
        return getThreadedRenderer(false);
    }

    public synchronized int getBufferCountFromProducer() {
        BLASTBufferQueue queue;
        queue = getBLASTBufferQueue();
        return queue == null ? 0 : (int) queue.getBufferCountFromProducer();
    }

    public static synchronized int updateSBEMask(int mask, boolean add) {
        int i;
        synchronized (ActivityInfo.class) {
            if (add) {
                mSBEMask |= mask;
            } else {
                mSBEMask &= ~mask;
            }
            if (LogUtil.DEBUG) {
                LogUtil.traceAndMLogd(TAG, "updateSBEMask to " + mSBEMask);
            }
            i = mSBEMask;
        }
        return i;
    }

    public static void clearFrameInfo() {
        mSBEMask &= 65535;
    }

    public static boolean containMask(int mask) {
        return (mSBEMask & mask) != 0;
    }

    public void recordLastFrameCapacity(int capacity) {
        if (capacity <= 0) {
            return;
        }
        if (this.mLatestFrameCapacity.size() == 20) {
            this.mLatestFrameCapacity.removeFirst();
        }
        this.mLatestFrameCapacity.addLast(Integer.valueOf(capacity));
    }

    public int getLastFrameCapacity() {
        Integer result = this.mLatestFrameCapacity.peekLast();
        if (result == null || result.intValue() <= 0) {
            return -1;
        }
        return result.intValue();
    }

    public int getScaledTouchSlop() {
        return this.mTouchSlop;
    }

    public int getMinimumFlingVelocity() {
        return this.mMinimumFlingVelocity;
    }
}
