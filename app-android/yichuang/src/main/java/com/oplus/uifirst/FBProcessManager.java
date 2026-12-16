package com.oplus.uifirst;

import android.app.ActivityTaskManager;
import android.app.TaskStackListener;
import android.content.pm.IPackageManager;
import android.net.wifi.OplusWifiManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.app.IOplusSplitScreenObserver;
import com.oplus.flexiblewindow.FlexibleWindowManager;
import com.oplus.splitscreen.OplusSplitScreenManager;
import com.oplus.uifirst.FBProcessManager;
import com.oplus.uifirst.FBThreadManager;
import com.oplus.uifirst.OplusUIFirstManager;
import com.oplus.zoomwindow.IOplusZoomWindowObserver;
import com.oplus.zoomwindow.OplusZoomWindowInfo;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class FBProcessManager {
    public static final int FLOAT_WINDOW_TYPE_OVERLAY = 3;
    public static final int FLOAT_WINDOW_TYPE_PIP = 2;
    public static final int FLOAT_WINDOW_TYPE_ZOOM = 1;
    static final int FLOAT_WIN_MODE = 2;
    private static final int INVALID_VALUE = -1;
    public static final String KEY_FLOAT_WINDOW_TYPE = "floatWindowType";
    public static final String KEY_HWUI_TASK_THREADS = "hwuiTaskThreads";
    public static final String KEY_IS_ENTER = "isEnter";
    public static final String KEY_IS_EXIT_WINDOW = "isExitWindow";
    public static final String KEY_IS_FOCUSED = "isFocused";
    public static final String KEY_IS_VISIBLE = "isVisible";
    public static final String KEY_PID = "pid";
    public static final String KEY_PKG_NAME = "pkgName";
    public static final String KEY_RENDER_THREAD_TID = "renderThreadTid";
    public static final String KEY_SHOULD_FILTER = "shouldFilter";
    public static final String KEY_TYPE = "type";
    public static final String KEY_UID = "uid";
    private static final String PKG_DUMMY_INPUT_METHOD = "DUMMY_INPUT_METHOD";
    private static final String PKG_LAUNCHER = "com.android.launcher";
    private static final String PKG_SYSTEMUI = "com.android.systemui";
    static final int SINGLE_WIN_MODE = 0;
    static final int SPLIT_WIN_MODE = 1;
    public static final int STATE_CACHED = 3;
    public static final int STATE_PREVIOUS = 2;
    public static final int STATE_SPECIAL_SCENE = 4;
    public static final int STATE_TOP = 1;
    public static final int STATE_UNKNOWN = 0;
    public static final int STATE_VISIBLE = 5;
    private static final String TAG = "FBProcessManager";
    public static final int TYPE_APPLICATION = 1;
    public static final int TYPE_APPLICATION_FILTER = 3;
    public static final int TYPE_INPUT_METHOD = 2;
    public static final int WINDOW_TYPE_FLOAT_WINDOW = 2;
    public static final int WINDOW_TYPE_FULL_WINDOW = 1;
    public static final int WINDOW_TYPE_SPLIT_SCREEN = 3;
    private final FBThreadManager mFbThreadManager;
    private OSenseSplitScreenObserver mSplitScreenObServer;
    private OSenseTaskStackListener mTaskStackListener;
    private final OplusUIFirstManager mUIFirstManager;
    private OSenseZoomWindowObserver mZoomWindowObserver;
    private static final boolean DEBUG = Utils.DEBUG;
    private static boolean sInZoomWinMode = false;
    private static boolean sInPinnedWinMode = false;
    private static String sCurrPinnedPackage = null;
    private static String sCurrZoomedPackage = null;
    private List<FBProcessInfo> mFbProcList = new ArrayList();
    private IPackageManager mPkm = null;
    private List<String> mShowingOverlayWindows = new ArrayList();

    public FBProcessManager(FBThreadManager fbThreadManager, OplusUIFirstManager uiFirstManager) {
        this.mFbThreadManager = fbThreadManager;
        this.mUIFirstManager = uiFirstManager;
        registerSplitScreenObserver();
        registerZoomWindowObserver();
        registerTaskStackListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isReady() {
        if (this.mFbThreadManager == null || this.mFbThreadManager.getHandler() == null) {
            Log.i(TAG, "FBProcessManager is not ready.");
            return false;
        }
        return true;
    }

    private void registerSplitScreenObserver() {
        this.mSplitScreenObServer = new OSenseSplitScreenObserver();
        try {
            OplusSplitScreenManager.getInstance().registerSplitScreenObserver(this.mSplitScreenObServer);
        } catch (Exception exception) {
            Log.e(TAG, "Failed to registerSplitScreenObserver: " + exception);
        }
    }

    private void registerZoomWindowObserver() {
        this.mZoomWindowObserver = new OSenseZoomWindowObserver();
        try {
            OplusZoomWindowManager.getInstance().registerZoomWindowObserver(this.mZoomWindowObserver);
        } catch (Exception exception) {
            Log.e(TAG, "Failed to registerZoomWindowObserver: " + exception);
        }
    }

    private void registerTaskStackListener() {
        this.mTaskStackListener = new OSenseTaskStackListener();
        try {
            ActivityTaskManager.getService().registerTaskStackListener(this.mTaskStackListener);
        } catch (Exception exception) {
            Log.e(TAG, "Failed to registerTaskStackListener: " + exception);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSplitScreenStateChanged() {
        boolean inSplitScreenMode = OplusSplitScreenManager.getInstance().isInSplitScreenMode();
        if (DEBUG) {
            Log.d(TAG, "handleSplitScreenStateChanged, inSplitScreenMode:" + inSplitScreenMode);
        }
        if (!inSplitScreenMode) {
            removeSplitWinFbProc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class OSenseSplitScreenObserver extends IOplusSplitScreenObserver.Stub {
        private OSenseSplitScreenObserver() {
        }

        @Override // com.oplus.app.IOplusSplitScreenObserver
        public void onStateChanged(String event, Bundle bundle) {
            if (!FBProcessManager.this.isReady()) {
                return;
            }
            if (bundle == null) {
                Log.e(FBProcessManager.TAG, "Failed to onStateChanged bundle is null");
            } else {
                FBProcessManager.this.mFbThreadManager.getHandler().post(new Runnable() { // from class: com.oplus.uifirst.FBProcessManager$OSenseSplitScreenObserver$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FBProcessManager.OSenseSplitScreenObserver.this.lambda$onStateChanged$0();
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStateChanged$0() {
            FBProcessManager.this.handleSplitScreenStateChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleZoomWindowShowed(String zoomPkg) {
        if (DEBUG) {
            Log.d(TAG, "handleZoomWindowShowed, pkg=" + zoomPkg);
        }
        sCurrZoomedPackage = zoomPkg;
        sInZoomWinMode = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleZoomWindowHided(String zoomPkg) {
        if (DEBUG) {
            Log.d(TAG, "handleZoomWindowHided, pkg=" + zoomPkg);
        }
        synchronized (this.mFbProcList) {
            int i = 0;
            while (i < this.mFbProcList.size()) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                if (procInfo != null && procInfo.getPkgName() != null && procInfo.getPkgName().equals(zoomPkg) && procInfo.getWindowMode() == 2) {
                    if (DEBUG) {
                        Log.d(TAG, "onZoomWindowHide recycleFbProc " + procInfo.toString());
                    }
                    recycleFbProc(procInfo);
                    i--;
                }
                i++;
            }
        }
        if (zoomPkg.equals(sCurrZoomedPackage)) {
            sCurrZoomedPackage = null;
            sInZoomWinMode = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class OSenseZoomWindowObserver extends IOplusZoomWindowObserver.Stub {
        private OSenseZoomWindowObserver() {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onZoomWindowShow(final OplusZoomWindowInfo oplusZoomWindowInfo) {
            if (FBProcessManager.this.isReady()) {
                if (oplusZoomWindowInfo == null) {
                    Log.w(FBProcessManager.TAG, "Failed to onZoomWindowShow oplusZoomWindowInfo is null");
                } else if (TextUtils.isEmpty(oplusZoomWindowInfo.zoomPkg)) {
                    Log.w(FBProcessManager.TAG, "Failed to onZoomWindowShow zoomPkg is null");
                } else {
                    FBProcessManager.this.mFbThreadManager.getHandler().post(new Runnable() { // from class: com.oplus.uifirst.FBProcessManager$OSenseZoomWindowObserver$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            FBProcessManager.OSenseZoomWindowObserver.this.lambda$onZoomWindowShow$0(oplusZoomWindowInfo);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onZoomWindowShow$0(OplusZoomWindowInfo oplusZoomWindowInfo) {
            FBProcessManager.this.handleZoomWindowShowed(oplusZoomWindowInfo.zoomPkg);
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onZoomWindowHide(final OplusZoomWindowInfo oplusZoomWindowInfo) {
            if (FBProcessManager.this.isReady()) {
                if (oplusZoomWindowInfo == null) {
                    Log.w(FBProcessManager.TAG, "Failed to onZoomWindowHide oplusZoomWindowInfo is null");
                } else if (TextUtils.isEmpty(oplusZoomWindowInfo.zoomPkg)) {
                    Log.w(FBProcessManager.TAG, "Failed to onZoomWindowHide zoomPkg is null");
                } else {
                    FBProcessManager.this.mFbThreadManager.getHandler().post(new Runnable() { // from class: com.oplus.uifirst.FBProcessManager$OSenseZoomWindowObserver$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            FBProcessManager.OSenseZoomWindowObserver.this.lambda$onZoomWindowHide$1(oplusZoomWindowInfo);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onZoomWindowHide$1(OplusZoomWindowInfo oplusZoomWindowInfo) {
            FBProcessManager.this.handleZoomWindowHided(oplusZoomWindowInfo.zoomPkg);
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onZoomWindowDied(String appName) {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomWindowObserver
        public void onInputMethodChanged(boolean isShown) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleActivityPinned(String pkgName) {
        if (DEBUG) {
            Log.d(TAG, "handleActivityPinned, pkg=" + pkgName);
        }
        sCurrPinnedPackage = pkgName;
        sInPinnedWinMode = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleActivityUnpinned() {
        if (DEBUG) {
            Log.d(TAG, "handleActivityUnpinned, pkg=" + sCurrPinnedPackage);
        }
        synchronized (this.mFbProcList) {
            int i = 0;
            while (i < this.mFbProcList.size()) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                if (procInfo != null && procInfo.getPkgName() != null && procInfo.getPkgName().equals(sCurrPinnedPackage) && procInfo.getWindowMode() == 2) {
                    if (DEBUG) {
                        Log.d(TAG, "handleActivityUnpinned recycleFbProc " + procInfo.toString());
                    }
                    recycleFbProc(procInfo);
                    i--;
                }
                i++;
            }
        }
        sInPinnedWinMode = false;
        sCurrPinnedPackage = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class OSenseTaskStackListener extends TaskStackListener {
        private String mPkgName;

        private OSenseTaskStackListener() {
        }

        public void onActivityPinned(final String packageName, int userId, int taskId, int stackId) {
            if (!FBProcessManager.this.isReady()) {
                return;
            }
            if (TextUtils.isEmpty(packageName)) {
                Log.w(FBProcessManager.TAG, "Failed to onActivityPinned packageName is null");
            } else {
                this.mPkgName = packageName;
                FBProcessManager.this.mFbThreadManager.getHandler().post(new Runnable() { // from class: com.oplus.uifirst.FBProcessManager$OSenseTaskStackListener$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        FBProcessManager.OSenseTaskStackListener.this.lambda$onActivityPinned$0(packageName);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onActivityPinned$0(String packageName) {
            FBProcessManager.this.handleActivityPinned(packageName);
        }

        public void onActivityUnpinned() {
            if (!FBProcessManager.this.isReady()) {
                return;
            }
            if (TextUtils.isEmpty(this.mPkgName)) {
                Log.w(FBProcessManager.TAG, "Failed to onActivityUnpinned packageName is null");
            } else {
                FBProcessManager.this.mFbThreadManager.getHandler().post(new Runnable() { // from class: com.oplus.uifirst.FBProcessManager$OSenseTaskStackListener$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FBProcessManager.OSenseTaskStackListener.this.lambda$onActivityUnpinned$1();
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onActivityUnpinned$1() {
            FBProcessManager.this.handleActivityUnpinned();
        }
    }

    private FBProcessInfo getFbProcInfoByPid(int pid) {
        synchronized (this.mFbProcList) {
            for (int i = 0; i < this.mFbProcList.size(); i++) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                if (procInfo.getUiTid() == pid) {
                    return procInfo;
                }
            }
            return null;
        }
    }

    private FBProcessInfo getFbProcInfoByState(int state) {
        synchronized (this.mFbProcList) {
            for (int i = 0; i < this.mFbProcList.size(); i++) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                if (procInfo.getProcState() == state) {
                    return procInfo;
                }
            }
            return null;
        }
    }

    private List<FBProcessInfo> getFbProcInfoByType(int procType) {
        ArrayList<FBProcessInfo> procInfoList = new ArrayList<>();
        synchronized (this.mFbProcList) {
            for (int i = 0; i < this.mFbProcList.size(); i++) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                if (procInfo.getProcType() == procType) {
                    procInfoList.add(procInfo);
                }
            }
        }
        return procInfoList;
    }

    private FBProcessInfo getFbProcInfoByUidAndPkgame(int uid, String pkgName) {
        synchronized (this.mFbProcList) {
            for (int i = 0; i < this.mFbProcList.size(); i++) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                if (procInfo.getProcUid() == uid && pkgName.equals(procInfo.getPkgName())) {
                    return procInfo;
                }
            }
            return null;
        }
    }

    public FBProcessInfo addFbProc(int pid, int renderTid, int state, int procType, int uid, String packageName) {
        if (DEBUG) {
            Log.d(TAG, "addFbProc: uid=" + uid + " packageName=" + packageName + " pid=" + pid + " renderTid=" + renderTid + " state=" + state + " procType=" + procType);
        }
        FBProcessInfo procInfo = getFbProcInfoByUidAndPkgame(uid, packageName);
        if (procInfo != null) {
            if (renderTid > 0) {
                procInfo.setRenderTid(renderTid);
            }
            procInfo.setUiTid(pid);
            procInfo.setProcState(state);
            procInfo.setProcType(procType);
        } else {
            procInfo = FBProcessInfo.obtain(pid, renderTid, state, procType, uid, packageName, this.mFbThreadManager);
            synchronized (this.mFbProcList) {
                if (DEBUG) {
                    Log.d(TAG, "mFbProcList.add:" + procInfo.toString());
                }
                this.mFbProcList.add(procInfo);
            }
        }
        boolean isInPocketStudio = FlexibleWindowManager.getInstance().isInPocketStudio(0);
        if (procInfo.getWindowMode() == 1 && !"com.android.launcher".equals(packageName) && !"com.android.systemui".equals(packageName)) {
            procInfo.setForPocketStudio(isInPocketStudio);
        }
        return procInfo;
    }

    public void addMultiWindowFbProc(int pid, int renderTid, int uid, String packageName, boolean shouldFilter) {
        if (DEBUG) {
            Log.d(TAG, "addMultiWindowFbProc: uid=" + uid + " packageName=" + packageName + " pid=" + pid + " renderTid=" + renderTid);
        }
        synchronized (this.mFbProcList) {
            for (int i = 0; i < this.mFbProcList.size(); i++) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                if (procInfo.getUiTid() == pid && (procInfo.getProcState() == 1 || procInfo.getProcState() == 5)) {
                    return;
                }
            }
            FBProcessInfo procInfo2 = addFbProc(pid, renderTid, 5, shouldFilter ? 3 : 1, uid, packageName);
            procInfo2.setFbgType(FbgType.FBG_TYPE_TOP_TASK_KEY);
            enableFbProc(procInfo2);
        }
    }

    public void setFbProcWinMode(int pid, int windowMode) {
        FBProcessInfo procInfo = getFbProcInfoByPid(pid);
        if (procInfo == null) {
            return;
        }
        if (windowMode > 3 || windowMode < 1) {
            if (procInfo.getProcState() == 1 && procInfo.getWindowMode() != 1) {
                if (DEBUG) {
                    Log.d(TAG, "setFbProcWinMode invalid windowMode!process already top and float or split mode,ignore!");
                    return;
                }
                return;
            } else {
                if (DEBUG) {
                    Log.d(TAG, "setFbProcWinMode invalid windowMode!set to default!");
                }
                procInfo.setWindowMode(1);
                return;
            }
        }
        if (DEBUG) {
            Log.i(TAG, "setFbProcWinMode pid=" + pid + ",windowMode=" + windowMode);
        }
        boolean isInPocketStudio = FlexibleWindowManager.getInstance().isInPocketStudio(0);
        if (isInPocketStudio && windowMode == 1 && !"com.android.launcher".equals(procInfo.getPkgName()) && !"com.android.systemui".equals(procInfo.getPkgName())) {
            procInfo.setForPocketStudio(true);
        }
        if (procInfo.getForPocketStudio() && windowMode == 2) {
            procInfo.setForPocketStudio(false);
        }
        if (((sInPinnedWinMode && procInfo.getPkgName() != null && procInfo.getPkgName().equals(sCurrPinnedPackage)) || ((sInZoomWinMode && procInfo.getPkgName() != null && procInfo.getPkgName().equals(sCurrZoomedPackage)) || this.mShowingOverlayWindows.contains(procInfo.getPkgName()))) && procInfo.getWindowMode() == 2) {
            if (DEBUG) {
                Log.i(TAG, "Float Window Mode,ignore setFbProcWinMode");
                return;
            }
            return;
        }
        procInfo.setWindowMode(windowMode);
    }

    public void setRenderThreadTid(String packageName, int pid, int renderTid) {
        FBProcessInfo procInfo = getFbProcInfoByPid(pid);
        if (procInfo == null) {
            return;
        }
        procInfo.setRenderTid(renderTid);
    }

    private void filterAppByRate(int rate) {
        FBProcessInfo topInfo = getFbProcInfoByState(1);
        if (topInfo != null && topInfo.getProcType() != 3 && !topInfo.hasFbProcFlag(2)) {
            topInfo.setFbgRate(rate);
            enableFbProc(topInfo);
        }
    }

    public void enableFbProc(FBProcessInfo procInfo) {
        if (procInfo.getProcType() != 3) {
            procInfo.setFbProcFlags(2);
            procInfo.setFbgThread();
            procInfo.setFbgAttr();
        }
    }

    public void onFpsChanged(int rate) {
        if (DEBUG) {
            Log.d(TAG, "fps changed, rate=" + rate);
        }
        filterAppByRate(rate);
        setFrameRate(rate);
    }

    private void setFrameRate(int rate) {
        synchronized (this.mFbProcList) {
            for (int i = 0; i < this.mFbProcList.size(); i++) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                procInfo.setFbgRate(rate);
                procInfo.setFbgAttr();
            }
        }
    }

    private void appendTopProc(int pid, int renderTid, int procType, String packageName, int uid) {
        FBProcessInfo procInfo = addFbProc(pid, renderTid, 1, procType, uid, packageName);
        procInfo.setFbgType(FbgType.FBG_TYPE_VIP);
        enableFbProc(procInfo);
    }

    private void updateTopProc(FBProcessInfo processInfo, int renderTid) {
        if (processInfo == null) {
            return;
        }
        processInfo.setRenderTid(renderTid);
        if (processInfo.getProcType() != 3) {
            processInfo.setFbgThread();
        }
    }

    private void appendInputMethodProc(int pid, int renderTid, String packageName, int uid) {
        FBProcessInfo procInfo = addFbProc(pid, renderTid, 3, 2, uid, packageName);
        procInfo.setFbgType(FbgType.FBG_TYPE_VIP);
        enableFbProc(procInfo);
    }

    private void recycleFbProc(FBProcessInfo procInfo) {
        if (DEBUG) {
            Log.d(TAG, "mFbProcList.remove:" + procInfo.toString());
        }
        synchronized (this.mFbProcList) {
            this.mFbProcList.remove(procInfo);
        }
        procInfo.freeFbgId();
        procInfo.recycle();
    }

    public void moveTopToPrevious(int willTopPid) {
        if (DEBUG) {
            Log.d(TAG, "moveTopToPrevious ...");
        }
        FBProcessInfo topInfo = getFbProcInfoByState(1);
        if (topInfo != null) {
            FBProcessInfo previousInfo = getFbProcInfoByState(2);
            if (previousInfo != null && topInfo != previousInfo) {
                if (previousInfo.getUiTid() != willTopPid) {
                    if (DEBUG) {
                        Log.d(TAG, "moveTopToPrevious recycleFbProc " + previousInfo.toString());
                    }
                    if (previousInfo.hasFbProcFlag(1)) {
                        if (DEBUG) {
                            Log.d(TAG, "moveTopToPrevious previous proc is in animation,don't recycle!");
                        }
                        previousInfo.setProcState(3);
                    } else {
                        recycleFbProc(previousInfo);
                    }
                } else {
                    topInfo.setProcState(3);
                }
            }
            if (topInfo.getUiTid() != willTopPid) {
                setFbProcToPrevious(topInfo);
            }
        }
    }

    private void setFbProcToPrevious(FBProcessInfo procInfo) {
        if (DEBUG) {
            Log.d(TAG, "setFbProcToPrevious: packageName=" + procInfo.toString());
        }
        procInfo.setProcState(2);
        if (procInfo.hasFbProcFlag(1)) {
            if (DEBUG) {
                Log.d(TAG, "setFbProcToPrevious,running remote animation,set to vip");
            }
            procInfo.setFbgType(FbgType.FBG_TYPE_VIP);
        } else {
            procInfo.setFbgType(FbgType.FBG_TYPE_TOP_TASK_KEY);
        }
        enableFbProc(procInfo);
        this.mFbThreadManager.sendResetPreviousFbMessage();
    }

    public void stopPreviousFbFrame(boolean timeout) {
        FBProcessInfo procInfo = getFbProcInfoByState(2);
        if (procInfo != null) {
            if (DEBUG) {
                Log.d(TAG, "stopPreviousFbFrame: packageName=" + procInfo.toString());
            }
            if (!timeout || !procInfo.hasFbProcFlag(1)) {
                procInfo.clearFbProcFlags(2);
                procInfo.clearFbProcFlags(1);
                recycleFbProc(procInfo);
            } else if (DEBUG) {
                Log.d(TAG, "stopPreviousFbFrame:" + procInfo.getPkgName() + " is in animation,do nothing!");
            }
        }
    }

    private int getFbProcUiTidByState(int state) {
        FBProcessInfo proc = getFbProcInfoByState(state);
        if (proc == null) {
            return -1;
        }
        return proc.getUiTid();
    }

    private int getFbProcRenderTid(int pid) {
        FBProcessInfo proc = getFbProcInfoByPid(pid);
        if (proc == null) {
            return -1;
        }
        return proc.getRenderTid();
    }

    private void doScreenOn() {
        FBProcessInfo procInfo = getFbProcInfoByState(1);
        if (procInfo != null && procInfo.getProcType() != 3) {
            enableFbProc(procInfo);
        }
    }

    public void onScreenStateChanged(boolean screenOn) {
        if (DEBUG) {
            Log.d(TAG, screenOn ? "screen on ..." : "screen off ...");
        }
        if (screenOn) {
            doScreenOn();
        }
    }

    public void disableAppFb(OplusUIFirstManager.AppInfo appInfo) {
        FBProcessInfo procInfo = getFbProcInfoByUidAndPkgame(appInfo.mUid, appInfo.mPackageName);
        if (procInfo != null) {
            procInfo.clearFbProcFlags(2);
            procInfo.setProcType(3);
            procInfo.freeFbgId();
        }
    }

    private void removeUnkownFbProc() {
        synchronized (this.mFbProcList) {
            int i = 0;
            while (i < this.mFbProcList.size()) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                if (procInfo != null && (procInfo.getProcState() == 0 || procInfo.getUiTid() == 0)) {
                    if (DEBUG) {
                        Log.d(TAG, "removeUnkownFbProc recycleFbProc " + procInfo.toString());
                    }
                    recycleFbProc(procInfo);
                    i--;
                }
                i++;
            }
        }
    }

    public void clearAllFbProcs() {
        synchronized (this.mFbProcList) {
            for (int i = this.mFbProcList.size() - 1; i >= 0; i--) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                if (procInfo != null) {
                    if (DEBUG) {
                        Log.d(TAG, "clearAllFbProcs recycleFbProc " + procInfo.toString());
                    }
                    recycleFbProc(procInfo);
                }
            }
        }
    }

    private void removeSplitWinFbProc() {
        synchronized (this.mFbProcList) {
            int i = 0;
            while (i < this.mFbProcList.size()) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                if (procInfo != null && procInfo.getProcState() == 1) {
                    procInfo.setForPocketStudio(false);
                } else if (procInfo != null && (procInfo.getWindowMode() == 3 || procInfo.getForPocketStudio())) {
                    if (DEBUG) {
                        Log.d(TAG, "removeSplitWinFbProc recycleFbProc " + procInfo.toString());
                    }
                    recycleFbProc(procInfo);
                    i--;
                }
                i++;
            }
        }
    }

    private void removeFloatWinFbProc() {
        synchronized (this.mFbProcList) {
            int i = 0;
            while (i < this.mFbProcList.size()) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                if (procInfo != null && procInfo.getWindowMode() == 2) {
                    if (DEBUG) {
                        Log.d(TAG, "removeFloatWinFbProc recycleFbProc " + procInfo.toString());
                    }
                    recycleFbProc(procInfo);
                    i--;
                }
                i++;
            }
        }
    }

    private void removeRedundantFbProc(List<Bundle> windowInfos) {
        synchronized (this.mFbProcList) {
            int i = 0;
            while (i < this.mFbProcList.size()) {
                boolean found = false;
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                if (procInfo != null) {
                    if (procInfo != null && (procInfo.getProcState() == 1 || procInfo.getProcState() == 2 || procInfo.getProcState() == 3 || procInfo.getProcState() == 4)) {
                        if (DEBUG) {
                            Log.d(TAG, "removeRedundantFbProc,don't removeFbProc:" + procInfo.toString());
                        }
                    } else {
                        Iterator<Bundle> it = windowInfos.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Bundle windowInfo = it.next();
                            if (windowInfo != null && procInfo.getUiTid() == windowInfo.getInt("pid")) {
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            if (DEBUG) {
                                Log.d(TAG, "removeRedundantFbProc: pkg=" + procInfo.toString());
                            }
                            recycleFbProc(procInfo);
                            i--;
                        }
                    }
                }
                i++;
            }
        }
    }

    private void removeNonFullWinFbProc() {
        synchronized (this.mFbProcList) {
            int i = 0;
            while (i < this.mFbProcList.size()) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                if (procInfo.getWindowMode() != 1) {
                    if (DEBUG) {
                        Log.d(TAG, "removeNonFullWinFbProc: pkg=" + procInfo.toString());
                    }
                    recycleFbProc(procInfo);
                    i--;
                }
                i++;
            }
        }
    }

    private void removeFbProc(int pid) {
        FBProcessInfo procInfo = getFbProcInfoByPid(pid);
        if (procInfo != null) {
            if (DEBUG) {
                Log.d(TAG, "removeFbProc: pkg=" + procInfo.toString());
            }
            recycleFbProc(procInfo);
        }
    }

    public void processDied(int pid) {
        FBProcessInfo procInfo = getFbProcInfoByPid(pid);
        if (procInfo != null) {
            if (DEBUG) {
                Log.d(TAG, "free fbg for process died: pid=" + procInfo.toString());
            }
            if (procInfo.getProcType() != 2) {
                if (procInfo.getProcState() == 2) {
                    this.mFbThreadManager.removeHandlerMessage(10);
                } else {
                    procInfo.getProcState();
                }
            }
            recycleFbProc(procInfo);
        }
    }

    public void addTidForProc(int uid, String pkgName, int pid, int tid) {
        if (DEBUG) {
            Log.d(TAG, "add (pid=" + pid + " tid=" + tid + ") to proc (uid=" + uid + ", pkgname=" + pkgName + ").");
        }
        if (uid <= 0 || pid <= 0 || tid <= 0) {
            return;
        }
        FBProcessInfo procInfo = getFbProcInfoByUidAndPkgame(uid, pkgName);
        if (procInfo != null) {
            procInfo.addTidToList(tid);
            return;
        }
        if (DEBUG) {
            Log.d(TAG, "addTidForProc proc not exits,create one");
        }
        FBProcessInfo newProcInfo = addFbProc(pid, 0, 0, 1, uid, pkgName);
        newProcInfo.addTidToList(tid);
    }

    public void requestFbForScene(int uid, String pkgName, int pid, int renderTid, int[] tids, int fbgType, boolean enable) {
        int uid2;
        if (DEBUG) {
            Log.d(TAG, "requestFbForScene (pid=" + pid + " renderTid=" + renderTid + " tids=" + Arrays.toString(tids) + ") to proc (uid=" + uid + ", pkgname=" + pkgName + ").");
        }
        if (uid > 0) {
            uid2 = uid;
        } else {
            uid2 = getUidForPkgName(pkgName);
        }
        if (uid2 <= 0 || pid <= 0 || tids.length == 0) {
            return;
        }
        FBProcessInfo procInfo = getFbProcInfoByUidAndPkgame(uid2, pkgName);
        int i = 0;
        if (enable) {
            if (procInfo != null) {
                procInfo.setFbgType(fbgType == 0 ? FbgType.FBG_TYPE_VIP : FbgType.FBG_TYPE_TOP_TASK_KEY);
                enableFbProc(procInfo);
                int length = tids.length;
                while (i < length) {
                    int tid = tids[i];
                    if (tid != procInfo.getUiTid() && tid != procInfo.getRenderTid()) {
                        procInfo.addTidToList(tid);
                    }
                    i++;
                }
                return;
            }
            if (DEBUG) {
                Log.d(TAG, "requestFbForScene proc not exits,create one");
            }
            FBProcessInfo newProcInfo = addFbProc(pid, renderTid, 4, 1, uid2, pkgName);
            newProcInfo.setFbgType(fbgType == 0 ? FbgType.FBG_TYPE_VIP : FbgType.FBG_TYPE_TOP_TASK_KEY);
            enableFbProc(newProcInfo);
            int length2 = tids.length;
            while (i < length2) {
                int tid2 = tids[i];
                if (tid2 != newProcInfo.getUiTid() && tid2 != newProcInfo.getRenderTid()) {
                    newProcInfo.addTidToList(tid2);
                }
                i++;
            }
            return;
        }
        if (procInfo != null) {
            if (procInfo.getProcState() == 4) {
                if (DEBUG) {
                    Log.d(TAG, "requestFbForScene recycleFbProc");
                }
                recycleFbProc(procInfo);
                return;
            }
            int length3 = tids.length;
            while (i < length3) {
                int tid3 = tids[i];
                if (tid3 != procInfo.getUiTid() && tid3 != procInfo.getRenderTid()) {
                    if (DEBUG) {
                        Log.d(TAG, "requestFbForScene removeTidFromList tid = " + tid3);
                    }
                    procInfo.removeTidFromList(tid3);
                }
                i++;
            }
            if (procInfo.getProcState() == 2) {
                setFbProcToPrevious(procInfo);
                return;
            }
            return;
        }
        if (DEBUG) {
            Log.d(TAG, "requestFbForScene procInfo already recycled,do nothing!");
        }
    }

    public void removeTidForProc(int uid, String pkgName, int pid, int tid) {
        if (DEBUG) {
            Log.d(TAG, "remove (pid=" + pid + " tid=" + tid + ") to proc (uid=" + uid + ", pkgname=" + pkgName + ").");
        }
        FBProcessInfo procInfo = getFbProcInfoByUidAndPkgame(uid, pkgName);
        if (procInfo != null) {
            procInfo.removeTidFromList(tid);
        }
    }

    public void moveToTop(OplusUIFirstManager.AppInfo appInfo, boolean shouldFilter) {
        if (DEBUG) {
            Log.d(TAG, "moveToTop: uid=" + appInfo.mUid + " mAppPid=" + appInfo.mAppPid + " mRenderThreadTid=" + appInfo.mRenderThreadTid + " packageName=" + appInfo.mPackageName + " isInputMethod=" + appInfo.mInputMethodRtg);
            Trace.traceBegin(64L, "FBProcessManager.moveToTop");
        }
        FBProcessInfo procInfo = getFbProcInfoByState(1);
        if (procInfo == null || procInfo.getUiTid() != appInfo.mAppPid) {
            moveTopStatus(appInfo.mAppPid, appInfo.mInputMethodRtg);
            if (appInfo.mInputMethodRtg) {
                appendInputMethodProc(appInfo.mAppPid, appInfo.mRenderThreadTid, appInfo.mPackageName, appInfo.mUid);
            } else {
                appendTopProc(appInfo.mAppPid, appInfo.mRenderThreadTid, shouldFilter ? 3 : 1, appInfo.mPackageName, appInfo.mUid);
                if (appInfo.mPackageName != null && appInfo.mPackageName.equals(sCurrZoomedPackage) && sInZoomWinMode) {
                    setFbProcWinMode(appInfo.mAppPid, 2);
                }
            }
            removeUnkownFbProc();
        } else if (procInfo.getRenderTid() <= 0 && appInfo.mRenderThreadTid > 0) {
            updateTopProc(procInfo, appInfo.mRenderThreadTid);
        }
        if (DEBUG) {
            Trace.traceEnd(64L);
        }
    }

    private void moveTopStatus(int pid, boolean inputMethod) {
        FBProcessInfo topInfo = getFbProcInfoByState(1);
        FBProcessInfo willTopInfo = getFbProcInfoByPid(pid);
        boolean isInPocketStudio = FlexibleWindowManager.getInstance().isInPocketStudio(0);
        if (topInfo != null) {
            if (topInfo.getWindowMode() != 1 || ((willTopInfo != null && willTopInfo.getWindowMode() == 2) || ((isInPocketStudio && !"com.android.launcher".equals(topInfo.getPkgName())) || inputMethod))) {
                moveTopToVisible(pid);
                return;
            } else {
                moveTopToPrevious(pid);
                return;
            }
        }
        if (DEBUG) {
            Log.d(TAG, "moveTopStatus topInfo is null, return");
        }
    }

    public void moveTopToVisible(int willTopPid) {
        FBProcessInfo topInfo = getFbProcInfoByState(1);
        if (topInfo == null || topInfo.getUiTid() == willTopPid) {
            return;
        }
        topInfo.setProcState(5);
        topInfo.setFbgType(FbgType.FBG_TYPE_TOP_TASK_KEY);
        enableFbProc(topInfo);
        if (DEBUG) {
            Log.d(TAG, "moveTopToVisible: " + topInfo.getPkgName() + ", pid: " + topInfo.getUiTid());
        }
        FBProcessInfo previousInfo = getFbProcInfoByState(2);
        if (previousInfo != null && topInfo != previousInfo && previousInfo.getUiTid() != willTopPid) {
            if (DEBUG) {
                Log.d(TAG, "moveTopToVisible recycleFbProc previous " + previousInfo.toString());
            }
            if (previousInfo.hasFbProcFlag(1)) {
                if (DEBUG) {
                    Log.d(TAG, "moveTopToVisible previous proc is in animation,don't recycle!");
                }
                previousInfo.setProcState(3);
                return;
            }
            recycleFbProc(previousInfo);
        }
    }

    public void moveToFore(String packageName, int appPid, int uid, int renderThreadTid, boolean shouldFilter) {
        if (uid != getUidForPkgName(packageName) || appPid == 0) {
            if (DEBUG) {
                Log.d(TAG, "moveToFore illegal uid or pid! packageName=" + packageName + ",uid=" + uid + ",pid=" + appPid);
                return;
            }
            return;
        }
        if (!sInPinnedWinMode && !sInZoomWinMode && !this.mShowingOverlayWindows.contains(packageName)) {
            if (DEBUG) {
                Log.d(TAG, "moveToFore not in Float WinMode!");
                return;
            }
            return;
        }
        FBProcessInfo procInfo = getFbProcInfoByPid(appPid);
        if (procInfo != null) {
            if (DEBUG) {
                Log.d(TAG, "moveToFore:" + procInfo.toString());
            }
            if (procInfo.getProcState() == 2) {
                this.mFbThreadManager.removeHandlerMessage(10);
                return;
            }
            return;
        }
        FBProcessInfo newProcInfo = addFbProc(appPid, renderThreadTid, 5, shouldFilter ? 3 : 1, uid, packageName);
        newProcInfo.setFbgType(FbgType.FBG_TYPE_TOP_TASK_KEY);
        enableFbProc(newProcInfo);
        if (DEBUG) {
            Log.d(TAG, "moveToFore create new procInfo:" + newProcInfo.toString());
        }
    }

    public void moveToBack(String packageName, int appPid) {
        FBProcessInfo preProcInfo = getFbProcInfoByState(2);
        if (DEBUG) {
            Log.d(TAG, "moveToBack: packageName=" + packageName + " appPid=" + appPid);
            if (preProcInfo != null) {
                Log.d(TAG, "moveToBack: preProcInfo=" + preProcInfo.toString());
            } else {
                Log.d(TAG, "moveToBack: previous procInfo null");
            }
        }
        if (preProcInfo != null && preProcInfo.getUiTid() == appPid) {
            if (DEBUG) {
                Log.d(TAG, "being moveTopToPrevious,don't removeFbProc:" + packageName + " appPid=" + appPid);
                return;
            }
            return;
        }
        FBProcessInfo toBeBackProcInfo = getFbProcInfoByPid(appPid);
        if (sInPinnedWinMode && toBeBackProcInfo != null && toBeBackProcInfo.getWindowMode() == 2 && packageName.equals(sCurrPinnedPackage)) {
            if (DEBUG) {
                Log.d(TAG, "moveToBack but " + packageName + " is in pinned floatwindow mode,ignore");
                return;
            }
            return;
        }
        if (this.mShowingOverlayWindows.contains(packageName) && toBeBackProcInfo != null && toBeBackProcInfo.getWindowMode() == 2) {
            if (DEBUG) {
                Log.d(TAG, "moveToBack but " + packageName + " is in overlay floatwindow mode,ignore");
                return;
            }
            return;
        }
        if (DEBUG) {
            synchronized (this.mFbProcList) {
                for (int i = 0; i < this.mFbProcList.size(); i++) {
                    FBProcessInfo procInfo = this.mFbProcList.get(i);
                    Log.d(TAG, "moveToBack:all proc info:" + procInfo.toString());
                }
            }
        }
        removeFbProc(appPid);
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x029e, code lost:
    
        if (r25 == null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x02a0, code lost:
    
        r15 = android.util.IntArray.wrap(r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x02a6, code lost:
    
        r27 = r9;
        r10 = new com.oplus.uifirst.OplusUIFirstManager.AppInfo(r5, r7, r8, r15, r12);
        moveToTop(r10, r16);
        r8 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02a5, code lost:
    
        r15 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onWindowStatusChanged(java.util.List<android.os.Bundle> r29) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.uifirst.FBProcessManager.onWindowStatusChanged(java.util.List):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void handleFbProcAnimation(String packageName, int appPid, int uid, int renderThreadTid, boolean isRemoteAnimation) {
        if (DEBUG) {
            Log.i(TAG, "handleFbProcAnimation:packageName=" + packageName + ",appPid=" + appPid + ",isRemoteAnimation=" + isRemoteAnimation);
        }
        FBProcessInfo procInfo = getFbProcInfoByPid(appPid);
        if (procInfo == null) {
            procInfo = addFbProc(appPid, renderThreadTid, 0, 1, uid, packageName);
        }
        if (isRemoteAnimation) {
            procInfo.setFbProcFlags(1);
        } else {
            procInfo.clearFbProcFlags(1);
        }
        if (procInfo.getProcState() != 1) {
            doFbProcAnimation(procInfo, isRemoteAnimation);
        }
    }

    private void doFbProcAnimation(FBProcessInfo procInfo, boolean isRemoteAnimation) {
        FbgType fbgType = isRemoteAnimation ? FbgType.FBG_TYPE_VIP : FbgType.FBG_TYPE_TOP_TASK_KEY;
        if (isRemoteAnimation) {
            procInfo.setFbgType(fbgType);
            enableFbProc(procInfo);
            return;
        }
        if (procInfo.getFbgType() != fbgType) {
            procInfo.setFbgType(fbgType);
            procInfo.setFbgAttr();
        }
        if (procInfo.getProcState() == 2) {
            stopPreviousFbFrame(false);
        } else {
            recycleFbProc(procInfo);
        }
    }

    public int getUidForPkgName(String pkgName) {
        IPackageManager pm = getIPackageManager();
        try {
            int packageUid = pm.getPackageUid(pkgName, OplusWifiManager.OPLUS_WIFI_FEATURE_NOT_SUPPORT_AUTO_CHANGE, 0);
            return packageUid;
        } catch (RemoteException e) {
            return -1;
        }
    }

    private IPackageManager getIPackageManager() {
        if (this.mPkm != null) {
            return this.mPkm;
        }
        this.mPkm = IPackageManager.Stub.asInterface(ServiceManager.getService("package"));
        return this.mPkm;
    }

    public void setMfbAppParaForActivity(int uid, String pkgName, FBThreadManager.FBPara activityAppPara) {
        if (DEBUG) {
            Log.d(TAG, "setMfbAppParaForActivity: uid = " + uid + " packagename = " + pkgName + "activity app para = " + activityAppPara.toString());
        }
        FBProcessInfo procInfo = getFbProcInfoByUidAndPkgame(uid, pkgName);
        if (procInfo != null) {
            procInfo.setMfbAppPara(activityAppPara);
        }
    }

    public void restoreMfbAppParaToDefault(int uid, String pkgName) {
        if (DEBUG) {
            Log.d(TAG, "restoreMfbAppParaToDefault: uid = " + uid + " packagename = " + pkgName);
        }
        FBProcessInfo procInfo = getFbProcInfoByUidAndPkgame(uid, pkgName);
        if (procInfo != null) {
            procInfo.setFbgAttr();
        }
    }

    public void dumpFbProcInfos(PrintWriter pw, String[] args) {
        synchronized (this.mFbProcList) {
            for (int i = 0; i < this.mFbProcList.size(); i++) {
                FBProcessInfo procInfo = this.mFbProcList.get(i);
                pw.println(procInfo.toString());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public enum FbgType {
        FBG_TYPE_VIP(0, "vip"),
        FBG_TYPE_TOP_TASK_KEY(1, "keyTop"),
        FBG_TYPE_TOP(2, "top");

        private final String str;
        private final int value;

        FbgType(int value, String str) {
            this.value = value;
            this.str = str;
        }

        public int getValue() {
            return this.value;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.str + "(" + this.value + ")";
        }
    }
}
