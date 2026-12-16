package com.oplus.uifirst;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PerformanceManager;
import android.os.Process;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.os.Trace;
import android.os.UserHandle;
import android.util.IntArray;
import android.util.Log;
import android.util.Pair;
import com.oplus.filter.DynamicFilterManager;
import com.oplus.filter.IDynamicFilterService;
import com.oplus.osense.OsenseResManager;
import com.oplus.uifirst.Utils;
import dalvik.annotation.optimization.FastNative;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusUIFirstManager implements IOplusUIFirstManager {
    static final int APP_MOVE_TO_BG_DELAY = 1000;
    private static final String BINDER_THREAD_UX_DEBUG = "/proc/oplus_binder/sched_debug";
    private static final String BINDER_UX_FLAG_PATH = "/proc/oplus_binder/ux_flag";
    private static final String FRAME_BOOST_DEBUG = "/proc/sys/fbg/frame_boost_debug";
    private static final String FRAME_BOOST_DEBUG_LEGACY = "/proc/sys/kernel/frame_boost_debug";
    private static final String FRAME_BOOST_INFO_PATH = "/proc/oplus_frame_boost/info";
    static final int HANDLE_THREAD_OP_DELAY = 1000;
    private static final String HMBIRD_SCHED_DEBUG = "/proc/hmbird_sched/hmbirdcore_debug";
    static final int HOT_LAUNCH_BOOST_DURATION = 1000;
    private static final String INKERNEL_FBT_CPU_PARAM_BHR_OPP = "sys/module/fbt_cpu/parameters/bhr_opp";
    private static final int INPUT_CHANNEL_TYPE_STATUS_AND_NAVIGATION_BAR = 1;
    static final int LAUNCH_BOOST_DURATION = 3000;
    static final int MSG_APP_MOVE_TO_BG = 2;
    static final int MSG_APP_MOVE_TO_BG_DELAY = 3;
    static final int MSG_APP_STATUS_CHANGED = 0;
    static final int MSG_DISABLE_LAUNCH_BOOST = 1;
    static final int MSG_HANDEL_FBTHREAD_OP = 8;
    static final int MSG_HANDEL_FBTHREAD_OP_BY_PKG = 9;
    static final int MSG_HANDLE_FBTHREAD_FPS_CHANGED = 11;
    static final int MSG_HANDLE_FBTHREAD_RESET_PREVIOUS = 10;
    static final int MSG_HANDLE_GLTHREAD_OP = 4;
    static final int MSG_HANDLE_GLTHREAD_OP_BY_PKG = 5;
    static final int MSG_HANDLE_TPD_THREAD_OP = 6;
    static final int MSG_HANDLE_TPD_THREAD_OP_BY_PKG = 7;
    private static final String MULTI_FRAME_BOOST_FLAG = "MULTI FRAME GROUP";
    static final int PID_NUM = 4;
    static final String PKG_ASSISTANT_SCREEN = "com.coloros.assistantscreen";
    static final String PKG_BAIDUIMS = "com.baidu.input";
    static final String PKG_DUMMY_INPUT_METHOD = "DUMMY_INPUT_METHOD";
    static final String PKG_KEY_IMS = "inputmethod:";
    static final String PKG_LAUNCHER = "com.android.launcher";
    static final String PKG_QUICK_SEARCH_BOX = "com.heytap.quicksearchbox";
    static final String PKG_SYSTEMUI = "com.android.systemui";
    static final int RENDER_PID = 1;
    private static final String SCHED_ASSIST_DEBUG = "/proc/oplus_scheduler/sched_assist/debug_enabled";
    private static final String SCHED_ASSIST_JNI_LIB = "SchedAssistJni";
    private static final String TAG = "OplusUIFirst";
    static final int TASK_ANIMATION_BOOST_FREQ = 50;
    static final int TASK_ANIMATION_BOOST_MIGR = 50;
    public static final int UIFIRST_PRIORITY_TOP_APP = 167772160;
    static final int UIFIRST_PRIORITY_VIS_APP = 150994944;
    private static final String UX_IM_FLAG_PATH = "/proc/oplus_scheduler/sched_assist/im_flag";
    private String mBhrOpp;
    private FBThreadManager mFBThreadManager;
    private IDynamicFilterService mFilterService;
    private GlThreadManager mGlThreadManager;
    private Handler mHandler;
    private boolean mIsMultiFbEnable;
    private String mRealInputMethodPkg;
    private HandlerThread mThread;
    private TpdManager mTpdManager;
    private UagManager mUagManager;
    private static final boolean IS_PROP_UAF_ENABLED = SystemProperties.getBoolean("ro.oplus.osense.uaf_enable", false);
    private static OplusUIFirstManager sInstance = null;
    private AppInfo mAssistantScreen = null;
    private AppInfo mOnTopSystemUi = null;
    private int mMainSystemUiPid = -1;
    private AppInfo mOnTopLauncher = null;
    private AppInfo mOnTopApp = null;
    private AppInfo mOnTopAppLast = null;
    private boolean mSystemUiShowed = false;
    private boolean mAssistantScreenShowed = false;
    private boolean mInputMethodShowed = false;
    private AppInfo mInputMethod = null;
    private int mRemoteAnimationPid = -1;

    @FastNative
    static native void nMfbFrameHint(int i, int i2);

    static native void nMfbSetFrameBufferObject(long j);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int nativeCtrlThreadUx(int i, int i2, int i3);

    static native int[] nativeGetThreadUclamp(int i);

    static native int[] nativeGetUxAppTids();

    @FastNative
    static native int nativeOfbBoostHint(int i, int i2, int i3, int i4, int i5, int i6);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void nativeOfbCfgAppFrameParam(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void nativeOfbCfgEnabled(boolean z);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void nativeOfbCfgFrameTask(int i, int i2, int i3, int i4, int i5);

    static native void nativeOfbCfgUxTask(int i, int i2, int i3, int i4, int i5);

    static native void nativeOfbEndFrame(int i, int i2, long j);

    static native void nativeOfbSetFps(int i, int i2, long j, long j2);

    static native int nativeReadThreadUx(int i, int i2);

    static native void nativeSetImFlag(int i, int i2);

    static native int nativeSetInputDispatchPid(int i, int i2);

    static native void nativeSetProcessUx(int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native int nativeSetThreadUclamp(int i, int i2, int i3);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static native void nativeSetThreadUx(int i, int i2, int i3);

    private OplusUIFirstManager() {
        System.loadLibrary(SCHED_ASSIST_JNI_LIB);
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "OplusUIFirstManager disabled: " + OsenseResManager.getInstance().isUafKeyThreadEnabled());
        }
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void serviceReady() {
        this.mFilterService = IDynamicFilterService.Stub.asInterface(ServiceManager.getService(DynamicFilterManager.SERVICE_NAME));
        this.mThread = new HandlerThread("OplusUIFirst", -2);
        this.mThread.start();
        this.mHandler = new UIFirstHandler(this.mThread.getLooper());
        nativeSetThreadUx(Process.myPid(), this.mThread.getThreadId(), 129);
        this.mIsMultiFbEnable = isSupportMultiFrameBoost();
        Log.i("OplusUIFirst", "multi frame boost feature is " + (this.mIsMultiFbEnable ? "supported" : "not supported"));
        ThreadSnooper.initialize(this.mThread.getLooper());
        GlThreadManager.initialize(this, this.mHandler);
        this.mGlThreadManager = GlThreadManager.getInstance();
        FBThreadManager.initialize(this, this.mHandler);
        this.mFBThreadManager = FBThreadManager.getInstance();
        this.mTpdManager = new TpdManager(this, this.mHandler);
        this.mUagManager = new UagManager(this, this.mHandler);
        this.mTpdManager.handleProcessStart("system_server", 1000, Process.myPid(), false, "system_server");
        this.mTpdManager.handleProcessStart("system", 0, -1, false, "system");
        this.mInputMethod = new AppInfo(PKG_DUMMY_INPUT_METHOD, 0, 0, null, true, 0);
        updateLoadBalanceConfig();
        updatePropertyConfig();
    }

    public static OplusUIFirstManager getInstance() {
        if (sInstance == null) {
            sInstance = new OplusUIFirstManager();
        }
        return sInstance;
    }

    private boolean isSupportMultiFrameBoost() {
        return Utils.readProcNodeForContentFilter(FRAME_BOOST_INFO_PATH, MULTI_FRAME_BOOST_FLAG);
    }

    public boolean multiFrameBoostEnable() {
        return this.mIsMultiFbEnable;
    }

    public void setMultiFrameBoostEnable(boolean enable) {
        this.mIsMultiFbEnable = enable;
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void acquireUxSceneBoost(String scene, int timeout) {
        if (this.mHandler.hasMessages(1)) {
            this.mHandler.removeMessages(1);
        } else {
            PerformanceManager.setSchedAssistScene(scene);
        }
        this.mHandler.sendEmptyMessageDelayed(1, timeout);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void acquireLaunchBoost() {
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "acquireLaunchBoost");
        }
        if (this.mHandler.hasMessages(1)) {
            this.mHandler.removeMessages(1);
        } else {
            PerformanceManager.setSchedAssistScene(String.valueOf(129));
        }
        this.mHandler.sendEmptyMessageDelayed(1, 3000L);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setResumedApp(String pkgName, int uid, int pid) {
        String inStr = "fg " + Integer.toString(pid);
        if ("com.android.launcher".equals(pkgName)) {
            inStr = "fgLauncher " + Integer.toString(pid);
        }
        PerformanceManager.setSchedAssistImptTask(inStr);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setTaskAnimation(String packageName, int type, int pid, int renderTid, String uxValue, String flag) {
        int[] appPids = getUxAppTids();
        int renderPid = appPids[1];
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "setTaskAnimation: package is " + packageName + " type is " + type + " flag is " + flag + " pid is " + pid);
        }
        switch (type) {
            case 4:
                String sceneValue = String.valueOf(16);
                if (flag.equals("4")) {
                    String sceneValue2 = String.valueOf(144);
                    if (checkUxRemoteAnimationList(packageName)) {
                        Utils.setUxThreadValue(pid, pid, 132);
                        Utils.setUxThreadValue(pid, renderPid, 132);
                    }
                    Trace.asyncTraceBegin(64L, "Task SI Animation", 0);
                    sceneValue = sceneValue2;
                } else {
                    Trace.asyncTraceEnd(64L, "Task SI Animation", 0);
                }
                PerformanceManager.setSchedAssistScene(sceneValue);
                return;
            case 5:
                String sceneValue3 = String.valueOf(24);
                int processValue = 4;
                if (flag.equals("1")) {
                    String sceneValue4 = String.valueOf(136);
                    processValue = 132;
                    sceneValue3 = sceneValue4;
                } else if (!flag.equals("0")) {
                    String sceneValue5 = String.valueOf(144);
                    processValue = 132;
                    sceneValue3 = sceneValue5;
                }
                boolean isAppInAnimationList = checkUxRemoteAnimationList(packageName);
                if (!flag.equals("0")) {
                    if (isAppInAnimationList) {
                        nativeOfbCfgAppFrameParam(0, 50, 50, 255, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1);
                    }
                    Trace.asyncTraceBegin(64L, "Task Animation", 0);
                } else {
                    if (isAppInAnimationList) {
                        nativeOfbCfgAppFrameParam(0, 4474182, -1, 255, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1);
                    }
                    Trace.asyncTraceEnd(64L, "Task Animation", 0);
                }
                PerformanceManager.setSchedAssistScene(sceneValue3);
                if (isAppInAnimationList) {
                    Utils.setUxThreadValue(pid, pid, processValue);
                    Utils.setUxThreadValue(pid, renderPid, processValue);
                    return;
                }
                return;
            case 6:
                try {
                    int processValue2 = Integer.parseInt(uxValue);
                    if (processValue2 > 128) {
                        Trace.asyncTraceBegin(64L, "Set Process Ux: " + pid, pid);
                    } else {
                        Trace.asyncTraceEnd(64L, "Set Process Ux: " + pid, pid);
                    }
                    Utils.setUxThreadValue(pid, pid, processValue2);
                    return;
                } catch (NumberFormatException e) {
                    Log.e("OplusUIFirst", "set process ux value error, msg = " + e.toString());
                    return;
                }
            default:
                return;
        }
    }

    public boolean inFilter(String tag, String packageName) {
        try {
            if (this.mFilterService == null) {
                return false;
            }
            if (this.mFilterService.inFilter(tag, packageName)) {
                return true;
            }
            return false;
        } catch (RemoteException e) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getFilterConfig(String tag, String packageName) {
        try {
            if (this.mFilterService != null) {
                return this.mFilterService.getFilterTagValue(tag, packageName);
            }
            return null;
        } catch (RemoteException e) {
            return null;
        }
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setUxThreadValue(int pid, int tid, String value) {
        if (OsenseResManager.getInstance().isUafKeyThreadEnabled() || pid == 0 || tid == 0) {
            return;
        }
        Utils.setUxThreadValue(pid, tid, value);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setUxThreadValueByFile(int pid, int tid, int value) {
        if (OsenseResManager.getInstance().isUafKeyThreadEnabled() || pid == 0 || tid == 0) {
            return;
        }
        nativeSetThreadUx(pid, tid, value);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public int[] getUxAppTids() {
        return nativeGetUxAppTids();
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void writeProcNode(String filePath, String val) {
        if (val != null) {
            Utils.writeProcNode(filePath, val);
        }
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public String readProcNode(String filePath) {
        return Utils.readProcNode(filePath);
    }

    void uxTrace(int appPid, int renderThreadTid, int[] threads, boolean boost) {
        if (OsenseResManager.getInstance().isUafKeyThreadEnabled() || !Trace.isTagEnabled(64L)) {
            return;
        }
        StringBuilder tids = new StringBuilder();
        tids.append(appPid);
        if (renderThreadTid > 0) {
            tids.append(",").append(renderThreadTid);
        }
        if (threads.length > 0) {
            String hwuiTasks = (String) Arrays.stream(threads).filter(new IntPredicate() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda2
                @Override // java.util.function.IntPredicate
                public final boolean test(int i) {
                    return OplusUIFirstManager.lambda$uxTrace$0(i);
                }
            }).mapToObj(new IntFunction() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda3
                @Override // java.util.function.IntFunction
                public final Object apply(int i) {
                    return Integer.toString(i);
                }
            }).collect(Collectors.joining(","));
            tids.append(",").append(hwuiTasks);
        }
        String tidsStr = tids.toString();
        if (boost) {
            Trace.asyncTraceBegin(64L, "UX Boost: " + tidsStr, appPid);
        } else {
            Trace.asyncTraceEnd(64L, "UX Boost: " + tidsStr, appPid);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$uxTrace$0(int e) {
        return e > 0;
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public boolean checkUxRemoteAnimationList(String packageName) {
        return packageName != null && "com.android.launcher".equals(packageName);
    }

    boolean checkIsListPickPkg(String packageName) {
        return packageName != null && packageName.equals(SystemProperties.get("ro.oplus.system.camera.name", ""));
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setTaskAsRemoteAnimationUx(int appPid, int renderThreadTid, IntArray hwuiTasks, String packageName, boolean isRemoteAnimation) {
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public synchronized void adjustUxProcess(final String packageName, int status, final int appPid, final int renderThreadTid, IntArray hwuiTasks, final boolean isRemoteAnimation, final int uid) {
        boolean isInputMethod;
        String sceneValue;
        ThreadSnooper.getInstance().reconnectIfNeed();
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "adjustUxProcess: " + uid + " " + packageName + ", pid: " + appPid + ", status: " + status + ", isRemoteAnimation:" + isRemoteAnimation);
        }
        if (this.mIsMultiFbEnable && checkUxRemoteAnimationList(packageName)) {
            if (isRemoteAnimation) {
                Trace.asyncTraceBegin(64L, "Oplus Animation " + packageName + " " + appPid + " " + renderThreadTid, appPid);
                this.mRemoteAnimationPid = appPid;
            } else if (this.mRemoteAnimationPid == appPid) {
                Trace.asyncTraceEnd(64L, "Oplus Animation " + packageName + " " + appPid + " " + renderThreadTid, appPid);
                this.mRemoteAnimationPid = -1;
            }
            this.mHandler.post(new Runnable() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    OplusUIFirstManager.this.lambda$adjustUxProcess$1(packageName, appPid, uid, renderThreadTid, isRemoteAnimation);
                }
            });
        }
        if ("com.android.systemui".equals(packageName)) {
            updateMainSystemUiPid(appPid, uid);
            if (status == 5) {
                if (this.mOnTopSystemUi == null) {
                    this.mOnTopSystemUi = new AppInfo(packageName, appPid, renderThreadTid, hwuiTasks, uid);
                } else {
                    this.mOnTopSystemUi.mAppPid = appPid;
                    this.mOnTopSystemUi.mRenderThreadTid = renderThreadTid;
                    this.mOnTopSystemUi.mHwuiTasks = hwuiTasks;
                    this.mOnTopSystemUi.mUid = uid;
                }
            } else if (this.mOnTopSystemUi != null) {
                this.mOnTopSystemUi.mAppPid = 0;
            }
            updateTopApp();
        } else if ("com.android.launcher".equals(packageName)) {
            if (status == 5) {
                if (this.mOnTopLauncher == null) {
                    this.mOnTopLauncher = new AppInfo(packageName, appPid, renderThreadTid, hwuiTasks, uid);
                } else {
                    this.mOnTopLauncher.mAppPid = appPid;
                    this.mOnTopLauncher.mRenderThreadTid = renderThreadTid;
                    this.mOnTopLauncher.mHwuiTasks = hwuiTasks;
                    this.mOnTopLauncher.mUid = uid;
                }
            } else if (this.mOnTopLauncher != null) {
                this.mOnTopLauncher.mAppPid = 0;
            }
            updateTopApp();
        } else if ("com.coloros.assistantscreen".equals(packageName)) {
            if (status == 5) {
                if (this.mAssistantScreen == null) {
                    this.mAssistantScreen = new AppInfo(packageName, appPid, renderThreadTid, hwuiTasks, uid);
                } else {
                    this.mAssistantScreen.mAppPid = appPid;
                    this.mAssistantScreen.mRenderThreadTid = renderThreadTid;
                    this.mAssistantScreen.mHwuiTasks = hwuiTasks;
                    this.mAssistantScreen.mUid = uid;
                }
            }
            updateTopApp();
        } else if (packageName != null && this.mRealInputMethodPkg != null && (packageName.equals(this.mRealInputMethodPkg) || packageName.contains(PKG_BAIDUIMS))) {
            if (status == 5) {
                this.mInputMethod.mAppPid = appPid;
                this.mInputMethod.mRenderThreadTid = renderThreadTid;
                this.mInputMethod.mHwuiTasks = hwuiTasks;
                this.mInputMethod.mUid = uid;
            } else if (this.mInputMethod != null) {
                this.mInputMethod.mAppPid = 0;
            }
            updateTopApp();
        }
        String sceneValue2 = null;
        if (inFilter(DynamicFilterManager.FILTER_UI_FIRST_BLACK, packageName)) {
            return;
        }
        boolean isSystemui = "com.android.systemui".equals(packageName);
        boolean isLauncher = "com.android.launcher".equals(packageName);
        boolean isAssistantScreen = "com.coloros.assistantscreen".equals(packageName);
        if (this.mRealInputMethodPkg != null && this.mRealInputMethodPkg.equals(packageName)) {
            if (Utils.DEBUG) {
                Log.d("OplusUIFirst", "input method,mRealInputMethodPkg: " + this.mRealInputMethodPkg);
            }
            isInputMethod = true;
        } else {
            isInputMethod = false;
        }
        final String packageFinal = isInputMethod ? PKG_DUMMY_INPUT_METHOD : packageName;
        if (isAssistantScreen) {
            return;
        }
        switch (status) {
            case 1:
                if (isLauncher) {
                    break;
                } else {
                    setUxThreadValueByFile(appPid, appPid, 642);
                    setUxThreadValueByFile(appPid, renderThreadTid, 642);
                    for (int i = 0; i < hwuiTasks.size(); i++) {
                        int thread = hwuiTasks.get(i);
                        setUxThreadValueByFile(appPid, thread, 641);
                    }
                    this.mGlThreadManager.updateUxForPkg(packageName, uid, appPid, 642);
                    if (!this.mIsMultiFbEnable || packageFinal == null) {
                        break;
                    } else {
                        this.mHandler.post(new Runnable() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda7
                            @Override // java.lang.Runnable
                            public final void run() {
                                OplusUIFirstManager.this.lambda$adjustUxProcess$3(packageFinal, appPid, uid, renderThreadTid);
                            }
                        });
                        break;
                    }
                }
            case 2:
                if (isSystemui) {
                    String sceneValue3 = String.valueOf(16);
                    PerformanceManager.setSchedAssistScene(sceneValue3);
                }
                if (!isLauncher) {
                    setUxThreadValueByFile(appPid, appPid, 0);
                    setUxThreadValueByFile(appPid, renderThreadTid, 0);
                    for (int i2 = 0; i2 < hwuiTasks.size(); i2++) {
                        int thread2 = hwuiTasks.get(i2);
                        setUxThreadValueByFile(appPid, thread2, 0);
                    }
                    this.mGlThreadManager.moveToBack(packageName, uid, appPid);
                }
                if (this.mOnTopAppLast != null && this.mOnTopAppLast.mPackageName != null && this.mOnTopAppLast.mPackageName.equals(packageName) && this.mOnTopAppLast.mAppPid == appPid && this.mOnTopAppLast.mRenderThreadTid == renderThreadTid) {
                    this.mOnTopAppLast = null;
                }
                if (this.mIsMultiFbEnable && packageFinal != null) {
                    this.mHandler.post(new Runnable() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda8
                        @Override // java.lang.Runnable
                        public final void run() {
                            OplusUIFirstManager.this.lambda$adjustUxProcess$4(packageFinal, uid, appPid);
                        }
                    });
                }
                uxTrace(appPid, renderThreadTid, hwuiTasks.toArray(), false);
                break;
            case 5:
                setUxThreadValueByFile(appPid, appPid, 167772802);
                setUxThreadValueByFile(appPid, renderThreadTid, 167772802);
                if (isSystemui) {
                    String sceneValue4 = String.valueOf(144);
                    PerformanceManager.setSchedAssistScene(sceneValue4);
                    sceneValue2 = sceneValue4;
                }
                for (int i3 = 0; i3 < hwuiTasks.size(); i3++) {
                    int thread3 = hwuiTasks.get(i3);
                    setUxThreadValueByFile(appPid, thread3, 167772801);
                }
                this.mGlThreadManager.moveToFore(packageName, uid, appPid);
                if (packageFinal == null) {
                    sceneValue = sceneValue2;
                } else if (this.mIsMultiFbEnable) {
                    sceneValue = sceneValue2;
                    this.mHandler.post(new Runnable() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda6
                        @Override // java.lang.Runnable
                        public final void run() {
                            OplusUIFirstManager.this.lambda$adjustUxProcess$2(packageFinal, appPid, uid, renderThreadTid);
                        }
                    });
                } else {
                    sceneValue = sceneValue2;
                    this.mFBThreadManager.moveToFore(packageFinal, appPid, uid, renderThreadTid);
                }
                this.mTpdManager.moveToFore(packageName, uid, appPid);
                uxTrace(appPid, renderThreadTid, hwuiTasks.toArray(), true);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$adjustUxProcess$1(String packageName, int appPid, int uid, int renderThreadTid, boolean isRemoteAnimation) {
        this.mFBThreadManager.handleFbProcAnimation(packageName, appPid, uid, renderThreadTid, isRemoteAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$adjustUxProcess$2(String packageFinal, int appPid, int uid, int renderThreadTid) {
        this.mFBThreadManager.moveToFore(packageFinal, appPid, uid, renderThreadTid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$adjustUxProcess$3(String packageFinal, int appPid, int uid, int renderThreadTid) {
        this.mFBThreadManager.moveToFore(packageFinal, appPid, uid, renderThreadTid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$adjustUxProcess$4(String packageFinal, int uid, int appPid) {
        this.mFBThreadManager.moveToBack(packageFinal, uid, appPid);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void addApplicationGlThread(String packageName, int pid, int tid) {
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void addApplicationGlThread(final String packageName, final int uid, final int pid, final int tid) {
        this.mGlThreadManager.addGlThread(packageName, uid, pid, tid);
        if (this.mIsMultiFbEnable) {
            this.mHandler.post(new Runnable() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    OplusUIFirstManager.this.lambda$addApplicationGlThread$5(packageName, uid, pid, tid);
                }
            });
        } else {
            this.mFBThreadManager.addGlThread(packageName, uid, pid, tid);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addApplicationGlThread$5(String packageName, int uid, int pid, int tid) {
        this.mFBThreadManager.addGlThread(packageName, uid, pid, tid);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void removeApplicationGlThread(String packageName, int pid, int tid) {
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public int getApplicationGlThreadValue(String packageName) {
        return 0;
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void addApplicationHwuiTaskThread(String packageName, int uid, int pid, int tid) {
        this.mGlThreadManager.addHwuiTaskThread(packageName, uid, pid, tid);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setApplicationKeyThreads(String packageName, int uid, int op, int pid, int[] tids) {
        this.mGlThreadManager.setHookKeyThread(packageName, uid, op, pid, tids);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setRenderThreadTid(String packageName, int pid, int tid) {
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setRenderThreadTid(String packageName, int uid, int pid, int tid) {
        this.mGlThreadManager.setRenderThreadTid(packageName, uid, pid, tid);
        this.mFBThreadManager.setRenderThreadTid(packageName, uid, pid, tid);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void onAppStatusChanged(int status, String packageName, String activityName) {
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void onAppStatusChanged(final int status, final String packageName, final String activityName, final int uid) {
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "onAppStatusChanged: " + status + " for " + uid + "/" + packageName + "/" + activityName);
        }
        this.mGlThreadManager.handleActivityEvent(status, packageName, uid, activityName);
        if (this.mIsMultiFbEnable) {
            this.mHandler.post(new Runnable() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    OplusUIFirstManager.this.lambda$onAppStatusChanged$6(status, packageName, uid, activityName);
                }
            });
        } else {
            this.mFBThreadManager.handleActivityEvent(status, packageName, uid, activityName);
        }
        this.mTpdManager.handleActivityEvent(status, packageName, uid, activityName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAppStatusChanged$6(int status, String packageName, int uid, String activityName) {
        this.mFBThreadManager.handleActivityEvent(status, packageName, uid, activityName);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void onScreenStateChanged(final boolean screenOn) {
        if (this.mIsMultiFbEnable) {
            this.mHandler.post(new Runnable() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    OplusUIFirstManager.this.lambda$onScreenStateChanged$7(screenOn);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onScreenStateChanged$7(boolean screenOn) {
        this.mFBThreadManager.notifyScreenStateChanged(screenOn);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void processMultiWindow(final List<Bundle> windowInfos) {
        if (this.mIsMultiFbEnable) {
            this.mHandler.post(new Runnable() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    OplusUIFirstManager.this.lambda$processMultiWindow$8(windowInfos);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processMultiWindow$8(List windowInfos) {
        this.mFBThreadManager.processMultiWindow(windowInfos);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void handleProcessStart(String packageName, final int uid, final int pid, final boolean isolated, final String processName) {
        boolean isInputMethod;
        if ("com.google.android.setupwizard".equals(packageName) && "com.google.android.setupwizard:remote".equals(processName)) {
            setUxThreadValueByFile(pid, pid, 130);
        }
        if (this.mRealInputMethodPkg != null && packageName.equals(this.mRealInputMethodPkg)) {
            isInputMethod = true;
        } else {
            isInputMethod = false;
        }
        final String packageFinal = isInputMethod ? PKG_DUMMY_INPUT_METHOD : packageName;
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "handleProcessStart: " + packageName + " " + uid + " " + pid + " " + isolated + " " + processName + " " + isInputMethod);
        }
        this.mGlThreadManager.handleProcessStart(packageName, uid, pid, isolated, processName);
        if (packageFinal != null) {
            if (this.mIsMultiFbEnable) {
                this.mHandler.post(new Runnable() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda10
                    @Override // java.lang.Runnable
                    public final void run() {
                        OplusUIFirstManager.this.lambda$handleProcessStart$9(packageFinal, uid, pid, isolated, processName);
                    }
                });
            } else {
                this.mFBThreadManager.handleProcessStart(packageFinal, uid, pid, isolated, processName);
            }
        }
        this.mTpdManager.handleProcessStart(packageName, uid, pid, isolated, processName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleProcessStart$9(String packageFinal, int uid, int pid, boolean isolated, String processName) {
        this.mFBThreadManager.handleProcessStart(packageFinal, uid, pid, isolated, processName);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setfpsgoparamforperformance() {
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "set fps go para fo performance");
        }
        writeProcNode(INKERNEL_FBT_CPU_PARAM_BHR_OPP, "15");
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void getfpsgoparamforreserve() {
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "get now origin fpsgo param");
        }
        this.mBhrOpp = readProcNode(INKERNEL_FBT_CPU_PARAM_BHR_OPP);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void backfpsgoparam() {
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "back to origin fpsgo param");
        }
        writeProcNode(INKERNEL_FBT_CPU_PARAM_BHR_OPP, this.mBhrOpp);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void enableUXTrace(boolean enable) {
        if (enable) {
            writeProcNode(SCHED_ASSIST_DEBUG, "1");
            writeProcNode(FRAME_BOOST_DEBUG, "1");
            writeProcNode(FRAME_BOOST_DEBUG_LEGACY, "1");
            writeProcNode(BINDER_THREAD_UX_DEBUG, "1");
            writeProcNode(HMBIRD_SCHED_DEBUG, "1");
            return;
        }
        writeProcNode(SCHED_ASSIST_DEBUG, "0");
        writeProcNode(FRAME_BOOST_DEBUG, "0");
        writeProcNode(FRAME_BOOST_DEBUG_LEGACY, "0");
        writeProcNode(BINDER_THREAD_UX_DEBUG, "0");
        writeProcNode(HMBIRD_SCHED_DEBUG, "0");
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void enableUXTraceWithFlag(boolean enable, long flag) {
        if (!enable) {
            enableUXTrace(false);
            return;
        }
        if ((TraceFlag.CPU_UX.getValue() & flag) == TraceFlag.CPU_UX.getValue()) {
            writeProcNode(SCHED_ASSIST_DEBUG, "1");
        }
        if ((TraceFlag.FRAME_BOOST.getValue() & flag) == TraceFlag.FRAME_BOOST.getValue()) {
            writeProcNode(FRAME_BOOST_DEBUG, "1");
            writeProcNode(FRAME_BOOST_DEBUG_LEGACY, "1");
        }
        if ((TraceFlag.OPLUS_BINDER.getValue() & flag) == TraceFlag.OPLUS_BINDER.getValue()) {
            writeProcNode(BINDER_THREAD_UX_DEBUG, "1");
            writeProcNode(HMBIRD_SCHED_DEBUG, "1");
        }
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setUxImFlag(int pid, int flag) {
        String str = "p " + pid + " " + flag;
        writeProcNode(UX_IM_FLAG_PATH, str);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setBinderThreadUxFlag(int pid, int flag) {
        String str = "p " + pid + " " + flag;
        writeProcNode(BINDER_UX_FLAG_PATH, str);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setSchedAssistScene(String scene) {
        PerformanceManager.setSchedAssistScene(scene);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public synchronized void handleProcessStop(String packageName, final int uid, final int pid) {
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "handleProcessStop: " + packageName + " " + pid);
        }
        boolean isInputMethod = false;
        if (this.mOnTopSystemUi != null && this.mOnTopSystemUi.mAppPid == pid) {
            this.mOnTopSystemUi.mAppPid = 0;
        } else if (this.mAssistantScreen != null && this.mAssistantScreen.mAppPid == pid) {
            this.mAssistantScreen.mAppPid = 0;
        } else if (this.mInputMethod != null && this.mInputMethod.mAppPid == pid) {
            this.mInputMethod.mAppPid = 0;
            isInputMethod = true;
        }
        this.mGlThreadManager.removeAppPid(packageName, uid, pid);
        final String packageFinal = isInputMethod ? PKG_DUMMY_INPUT_METHOD : packageName;
        if (packageFinal != null) {
            if (this.mIsMultiFbEnable) {
                this.mHandler.post(new Runnable() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        OplusUIFirstManager.this.lambda$handleProcessStop$10(packageFinal, uid, pid);
                    }
                });
            } else {
                this.mFBThreadManager.removeAppPid(packageFinal, uid, pid);
            }
        }
        this.mTpdManager.removeAppPid(packageName, uid, pid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleProcessStop$10(String packageFinal, int uid, int pid) {
        this.mFBThreadManager.removeAppPid(packageFinal, uid, pid);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public synchronized void notifyUiSwitched(String uiInfo, int status) {
        char c;
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "notifyUiSwitched: " + uiInfo + " " + status);
        }
        if ("com.android.systemui".equals(uiInfo)) {
            return;
        }
        switch (uiInfo.hashCode()) {
            case -648482826:
                if (uiInfo.equals("com.coloros.assistantscreen")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1698344559:
                if (uiInfo.equals("com.android.systemui")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                this.mSystemUiShowed = status > 0;
                adjustLauncherPrio(this.mSystemUiShowed);
                break;
            case 1:
                this.mAssistantScreenShowed = status > 0;
                adjustLauncherPrio(this.mAssistantScreenShowed);
                if (this.mAssistantScreen != null) {
                    int value = 0;
                    if (this.mAssistantScreenShowed) {
                        value = 167772802;
                    }
                    setUxThreadValueByFile(this.mAssistantScreen.mAppPid, this.mAssistantScreen.mAppPid, value);
                    setUxThreadValueByFile(this.mAssistantScreen.mAppPid, this.mAssistantScreen.mRenderThreadTid, value);
                    if (this.mAssistantScreenShowed) {
                        value = 167772801;
                    }
                    for (int i = 0; i < this.mAssistantScreen.mHwuiTasks.size(); i++) {
                        int thread = this.mAssistantScreen.mHwuiTasks.get(i);
                        setUxThreadValueByFile(this.mAssistantScreen.mAppPid, thread, value);
                    }
                    break;
                }
                break;
            default:
                if (uiInfo.startsWith(PKG_KEY_IMS)) {
                    this.mInputMethodShowed = status > 0;
                    if (this.mRealInputMethodPkg == null || uiInfo.indexOf(this.mRealInputMethodPkg) < 0) {
                        this.mRealInputMethodPkg = uiInfo.substring(PKG_KEY_IMS.length());
                        break;
                    }
                }
                break;
        }
        updateTopApp();
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public synchronized void onPanelRevealed(int items) {
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "onPanelRevealed: items=" + items);
        }
        this.mSystemUiShowed = true;
        updateTopApp();
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public synchronized void onPanelHidden() {
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "onPanelHidden");
        }
        this.mSystemUiShowed = false;
        updateTopApp();
    }

    public void requestFbForScene(final int uid, final String packageName, final int pid, final int renderTid, final int[] tids, final int priority, final boolean enable) {
        if (!this.mIsMultiFbEnable) {
            Log.w("OplusUIFirst", "multifb is not enabled");
            return;
        }
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "setFbForThread pid:" + pid + ", packageName: " + packageName);
        }
        this.mHandler.post(new Runnable() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                OplusUIFirstManager.this.lambda$requestFbForScene$11(uid, packageName, pid, renderTid, tids, priority, enable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestFbForScene$11(int uid, String packageName, int pid, int renderTid, int[] tids, int priority, boolean enable) {
        this.mFBThreadManager.requestFbForScene(uid, packageName, pid, renderTid, tids, priority, enable);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public synchronized void notifyRomUpdate() {
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "notifyRomUpdate start");
        }
        this.mUagManager.updateConfig();
        updateLoadBalanceConfig();
        updatePropertyConfig();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public enum TraceFlag {
        CPU_UX(2),
        FRAME_BOOST(4),
        OPLUS_BINDER(8);

        long mValue;

        TraceFlag(long value) {
            this.mValue = value;
        }

        public long getValue() {
            return this.mValue;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private class UIFirstHandler extends Handler {
        public UIFirstHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            try {
                switch (msg.what) {
                    case 0:
                        return;
                    case 1:
                        if (Utils.DEBUG) {
                            Log.d("OplusUIFirst", "disableLaunchBoost");
                        }
                        PerformanceManager.setSchedAssistScene(String.valueOf(1));
                        return;
                    case 2:
                        return;
                    case 3:
                        return;
                    case 4:
                        Pair<App, Utils.ThreadOp> pair = (Pair) msg.obj;
                        App app = (App) pair.first;
                        Utils.ThreadOp op = (Utils.ThreadOp) pair.second;
                        int pid = msg.arg1;
                        OplusUIFirstManager.this.mGlThreadManager.handleGlThreadOp(app, pid, op);
                        return;
                    case 5:
                        Pair<App, Utils.ThreadOp> pair2 = (Pair) msg.obj;
                        App app2 = (App) pair2.first;
                        Utils.ThreadOp op2 = (Utils.ThreadOp) pair2.second;
                        OplusUIFirstManager.this.mGlThreadManager.handleGlThreadOp(app2, op2);
                        return;
                    case 6:
                        Pair<App, Utils.ThreadOp> pair3 = (Pair) msg.obj;
                        App app3 = (App) pair3.first;
                        Utils.ThreadOp op3 = (Utils.ThreadOp) pair3.second;
                        int pid2 = msg.arg1;
                        OplusUIFirstManager.this.mTpdManager.handleThreadOp(app3, pid2, op3);
                        return;
                    case 7:
                        Pair<App, Utils.ThreadOp> pair4 = (Pair) msg.obj;
                        App app4 = (App) pair4.first;
                        Utils.ThreadOp op4 = (Utils.ThreadOp) pair4.second;
                        OplusUIFirstManager.this.mTpdManager.handleThreadOp(app4, op4);
                        return;
                    case 8:
                        Pair<App, Utils.ThreadOp> pair5 = (Pair) msg.obj;
                        App app5 = (App) pair5.first;
                        Utils.ThreadOp op5 = (Utils.ThreadOp) pair5.second;
                        int pid3 = msg.arg1;
                        OplusUIFirstManager.this.mFBThreadManager.handleFbThreadOp(app5, pid3, op5);
                        return;
                    case 9:
                        Pair<App, Utils.ThreadOp> pair6 = (Pair) msg.obj;
                        App app6 = (App) pair6.first;
                        Utils.ThreadOp op6 = (Utils.ThreadOp) pair6.second;
                        OplusUIFirstManager.this.mFBThreadManager.handleFbThreadOp(app6, op6);
                        return;
                    case 10:
                        OplusUIFirstManager.this.mFBThreadManager.handleResetPreviousFbFrame();
                        return;
                    case 11:
                        int rate = msg.arg1;
                        OplusUIFirstManager.this.mFBThreadManager.handleFpsChanged(rate);
                        return;
                    default:
                        return;
                }
            } catch (Exception e) {
                Log.e("OplusUIFirst", "exception in handle msg: " + e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class AppInfo {
        int mAppPid;
        IntArray mHwuiTasks;
        boolean mInputMethodRtg;
        String mPackageName;
        int mRenderThreadTid;
        int mUid;

        AppInfo(String packageName, int appPid, int renderThreadTid, IntArray hwuiTasks) {
            this(packageName, appPid, renderThreadTid, hwuiTasks, false, -1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public AppInfo(String packageName, int appPid, int renderThreadTid, IntArray hwuiTasks, int uid) {
            this(packageName, appPid, renderThreadTid, hwuiTasks, false, uid);
        }

        AppInfo(String packageName, int appPid, int renderThreadTid, IntArray hwuiTasks, boolean inputMethodRtg, int uid) {
            this.mPackageName = packageName;
            this.mAppPid = appPid;
            this.mRenderThreadTid = renderThreadTid;
            this.mHwuiTasks = hwuiTasks;
            this.mInputMethodRtg = inputMethodRtg;
            this.mUid = uid;
        }
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public synchronized void adjustTopApp(String packageName, int appPid, int renderThreadTid, IntArray hwuiTasks) {
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public synchronized void adjustTopApp(String packageName, int appPid, int renderThreadTid, IntArray hwuiTasks, int uid) {
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "adjustTopApp: " + uid + " " + packageName + " " + appPid + " " + renderThreadTid);
        }
        if ("com.android.permissioncontroller".equals(packageName)) {
            return;
        }
        if (this.mOnTopApp == null) {
            this.mOnTopApp = new AppInfo(packageName, appPid, renderThreadTid, hwuiTasks, uid);
        } else {
            this.mOnTopApp.mPackageName = packageName;
            this.mOnTopApp.mAppPid = appPid;
            this.mOnTopApp.mRenderThreadTid = renderThreadTid;
            this.mOnTopApp.mHwuiTasks = hwuiTasks;
            this.mOnTopApp.mUid = uid;
        }
        updateTopApp();
    }

    private void adjustLauncherPrio(boolean down) {
        if (OsenseResManager.getInstance().isUafKeyThreadEnabled()) {
            return;
        }
        int value = 640 + (down ? UIFIRST_PRIORITY_VIS_APP : UIFIRST_PRIORITY_TOP_APP);
        if (this.mOnTopLauncher == null || this.mOnTopLauncher.mAppPid <= 0) {
            return;
        }
        setUxThreadValueByFile(this.mOnTopLauncher.mAppPid, this.mOnTopLauncher.mAppPid, value + 2);
        setUxThreadValueByFile(this.mOnTopLauncher.mAppPid, this.mOnTopLauncher.mRenderThreadTid, value + 2);
        for (int i = 0; i < this.mOnTopLauncher.mHwuiTasks.size(); i++) {
            int thread = this.mOnTopLauncher.mHwuiTasks.get(i);
            setUxThreadValueByFile(this.mOnTopLauncher.mAppPid, thread, value + 1);
        }
    }

    private void updateMainSystemUiPid(int pid, int uid) {
        if (UserHandle.getUserId(uid) == 0 && pid > 0 && this.mMainSystemUiPid != pid) {
            Log.d("OplusUIFirst", "set mainSystemUiPid: " + pid);
            nativeSetInputDispatchPid(1, pid);
            this.mMainSystemUiPid = pid;
        }
    }

    private void updateTopApp() {
        AppInfo info;
        if (this.mOnTopSystemUi != null && this.mOnTopSystemUi.mAppPid != 0 && this.mSystemUiShowed) {
            info = this.mOnTopSystemUi;
        } else if (this.mInputMethod != null && this.mInputMethod.mAppPid != 0 && this.mInputMethodShowed) {
            info = this.mInputMethod;
        } else if (this.mAssistantScreen != null && this.mAssistantScreen.mAppPid != 0 && this.mAssistantScreenShowed && !PKG_QUICK_SEARCH_BOX.equals(this.mOnTopApp.mPackageName)) {
            info = this.mAssistantScreen;
        } else {
            info = this.mOnTopApp;
        }
        if (info != null) {
            if (this.mOnTopAppLast == null) {
                this.mOnTopAppLast = new AppInfo(info.mPackageName, info.mAppPid, info.mRenderThreadTid, info.mHwuiTasks, info.mUid);
            } else {
                if (this.mOnTopAppLast.mAppPid == info.mAppPid && this.mOnTopAppLast.mRenderThreadTid == info.mRenderThreadTid && this.mOnTopAppLast.mHwuiTasks.size() == info.mHwuiTasks.size()) {
                    if (Utils.DEBUG) {
                        Log.d("OplusUIFirst", "updateTopApp curr freground app ingore:" + info.mPackageName + " " + info.mAppPid + " " + info.mRenderThreadTid);
                        return;
                    }
                    return;
                }
                this.mOnTopAppLast.mPackageName = info.mPackageName;
                this.mOnTopAppLast.mAppPid = info.mAppPid;
                this.mOnTopAppLast.mRenderThreadTid = info.mRenderThreadTid;
                this.mOnTopAppLast.mHwuiTasks = info.mHwuiTasks;
                this.mOnTopAppLast.mUid = info.mUid;
            }
            if (this.mIsMultiFbEnable) {
                final AppInfo finalInfo = new AppInfo(info.mPackageName, info.mAppPid, info.mRenderThreadTid, info.mHwuiTasks, info.mInputMethodRtg, info.mUid);
                this.mHandler.post(new Runnable() { // from class: com.oplus.uifirst.OplusUIFirstManager$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        OplusUIFirstManager.this.lambda$updateTopApp$12(finalInfo);
                    }
                });
            } else {
                this.mFBThreadManager.moveToTop(info);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateTopApp$12(AppInfo finalInfo) {
        this.mFBThreadManager.moveToTop(finalInfo);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void dump(FileDescriptor fd, PrintWriter pw, String[] args) {
        try {
            if ("fb".equals(args[1])) {
                this.mFBThreadManager.dump(pw, args);
            }
        } catch (Exception e) {
        }
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setImFlag(int tid, int im) {
        nativeSetImFlag(tid, im);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void ofbSetFps(int pid, int tid, long fpsNs, long vsyncNs) {
        nativeOfbSetFps(pid, tid, fpsNs, vsyncNs);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public int ofbBoostHint(int pid, int tid, int hwtid1, int hwtid2, int stage, int groupId) {
        return nativeOfbBoostHint(pid, tid, hwtid1, hwtid2, stage, groupId);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void ofbEndFrame(int pid, int tid, long fnumber) {
        nativeOfbEndFrame(pid, tid, fnumber);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void mfbFrameHint(int stage, int data) {
        nMfbFrameHint(stage, data);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void mfbSetFrameBufferObject(long ptr) {
        nMfbSetFrameBufferObject(ptr);
    }

    @Override // com.oplus.uifirst.IOplusUIFirstManager
    public void setProcessUxValue(int pid, int value) {
        if (OsenseResManager.getInstance().isUafKeyThreadEnabled()) {
            return;
        }
        nativeSetProcessUx(pid, value);
    }

    public void ofbCfgUxTask(int pid, int tid, int value, int depth, int width) {
        if (OsenseResManager.getInstance().isUafKeyThreadEnabled()) {
            return;
        }
        nativeOfbCfgUxTask(pid, tid, value, depth, width);
    }

    public int ctrlUxThreadValueByFile(int pid, int tid, int value) {
        return nativeCtrlThreadUx(pid, tid, value);
    }

    public int readUxThreadValueByFile(int pid, int tid) {
        return nativeReadThreadUx(pid, tid);
    }

    void updateLoadBalanceConfig() {
        String cfg = getFilterConfig("loadbalance", "lb_enable");
        if (Utils.DEBUG) {
            Log.d("OplusUIFirst", "loadbalance: lb_enable=" + cfg);
        }
        if (cfg != null) {
            Utils.writeProcNode("/proc/oplus_scheduler/sched_assist/lb_enable", cfg);
        }
    }

    void updatePropertyConfig() {
        String cfg = getFilterConfig("property", "sys.boostfwk.frametracking.enable");
        String defCfg = SystemProperties.get("sys.boostfwk.frametracking.enable", "0");
        if (cfg == null || cfg.equals(defCfg)) {
            return;
        }
        SystemProperties.set("sys.boostfwk.frametracking.enable", cfg);
    }

    public int setThreadUclamp(int tid, int minUtil, int maxUtil) {
        if (Process.myUid() != 1000) {
            return -1;
        }
        return nativeSetThreadUclamp(tid, minUtil, maxUtil);
    }

    public int[] getThreadUclamp(int tid) {
        if (Process.myUid() != 1000) {
            return null;
        }
        return nativeGetThreadUclamp(tid);
    }
}
