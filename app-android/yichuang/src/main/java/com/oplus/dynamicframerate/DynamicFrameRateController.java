package com.oplus.dynamicframerate;

import android.app.ActivityThread;
import android.hardware.display.DisplayManagerGlobal;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.os.Trace;
import android.view.DisplayInfo;
import android.view.InputEvent;
import com.oplus.dynamicframerate.AnimationSpeedAware;
import com.oplus.dynamicframerate.FRTCConfigManager;
import com.oplus.dynamicframerate.util.FramerateUtil;
import com.oplus.vrr.IOPlusRefreshRate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DynamicFrameRateController {
    private static final String DEBUG_PROPERTY = "debug.os.perf.vrr.adfr.tfc.enable";
    private static final String FRTC_DESCRIPTION_PREFIX = "version-2-";
    private static final String FRTC_TRACE_COUNTER_NAME = "FRTC-framerate";
    protected static final int MSG_SCHEDULE_TRAVERVALS = 1;
    private static final String SYSTEM_SERVER_PACKAGE_NAME = "android";
    private static final String TAG = DynamicFrameRateController.class.getSimpleName();
    private static final int TIMEOUT_TO_IDLE = 3000;
    private static volatile DynamicFrameRateController sInstance;
    private AnimationSpeedAware.AnimationInfo mFlingTypedInfo;
    private Handler mHandler;
    private Runnable mIdleRunnable;
    private boolean mIs72Valid;
    private boolean mIs90Valid;
    private boolean mIsEnabled;
    private boolean mIsHighCapability;
    private int mPendingFramerate;
    private int mPreviousFlingVelocity;
    private long mPreviousFrameIntervalNanos;
    private int mPreviousScrollVelocity;
    private SceneManager mSceneManager;
    private int mStableFrameCount;
    private int mMaintainframes = 1;
    private boolean mIsInFrameUpdated = false;
    private String mPackageName = getPackageName();
    private final boolean mIsSystem = "android".equals(this.mPackageName);
    private IOPlusRefreshRate mOplusRefreshRateService = getOplusRefreshRateService();
    private String mFRTCDescription = FRTC_DESCRIPTION_PREFIX + this.mPackageName;
    private FRTCConfigManager mFrtcConfigManager = new FRTCConfigManager(this.mOplusRefreshRateService, this.mPackageName);
    private final int mDefaultFramerate = this.mFrtcConfigManager.getDefaultFrameRate();
    private int mPreviousFramerate = this.mDefaultFramerate;

    private DynamicFrameRateController() {
        this.mPreviousFrameIntervalNanos = 0L;
        this.mPreviousFrameIntervalNanos = FramerateUtil.getFrameIntervalFromFramerate(this.mDefaultFramerate);
        if (!SystemProperties.get(DEBUG_PROPERTY).isEmpty()) {
            this.mIsEnabled = SystemProperties.getBoolean(DEBUG_PROPERTY, true);
        } else {
            this.mIsEnabled = this.mFrtcConfigManager.isPackageEnable();
        }
        if (this.mIsSystem) {
            this.mIsEnabled = false;
        }
        this.mSceneManager = new SceneManager(this.mIsEnabled);
        if (this.mSceneManager.getAnimationSpeedAware() instanceof AnimationSpeedAware) {
            AnimationSpeedAware animationSpeedAware = (AnimationSpeedAware) this.mSceneManager.getAnimationSpeedAware();
            this.mFlingTypedInfo = animationSpeedAware.getFlingTypedAnimationInfo().getAnimationInfo();
            animationSpeedAware.setIsHighCapacity(this.mFrtcConfigManager.isHighCapability());
        }
        this.mPreviousScrollVelocity = -2;
        this.mPreviousFlingVelocity = -2;
        OplusDebugUtil.i(TAG, "init info: mPackageName = " + this.mPackageName + ", mIsEnabled = " + this.mIsEnabled);
        if (this.mIsEnabled) {
            this.mIsHighCapability = this.mFrtcConfigManager.isHighCapability();
            if (this.mIsHighCapability || OplusDebugUtil.DEBUG_STABLEFRAMERATE) {
                if (OplusDebugUtil.DEBUG_FRAME_STABLE_PARAM == -1) {
                    this.mStableFrameCount = 7;
                } else {
                    this.mStableFrameCount = OplusDebugUtil.DEBUG_FRAME_STABLE_PARAM;
                }
            }
            this.mHandler = new MyHandler(Looper.getMainLooper());
            this.mIdleRunnable = new Runnable() { // from class: com.oplus.dynamicframerate.DynamicFrameRateController.1
                @Override // java.lang.Runnable
                public void run() {
                    OplusDebugUtil.i(DynamicFrameRateController.TAG, "mIdleRunnable: run");
                    int defaultFramerate = DynamicFrameRateController.this.mFrtcConfigManager.getDefaultFrameRate();
                    if (DynamicFrameRateController.this.mPreviousFramerate != defaultFramerate) {
                        OplusDebugUtil.i(DynamicFrameRateController.TAG, "mIdleRunnable: run- setFrameRateTargetControl to " + defaultFramerate);
                        DynamicFrameRateController.this.dispatchTargetFramerate(defaultFramerate);
                        DynamicFrameRateController.this.mSceneManager.resetAnimationInfo();
                    }
                }
            };
            this.mSceneManager.setHandler(this.mHandler);
            DisplayManagerGlobal displayManagerGlobal = DisplayManagerGlobal.getInstance();
            DisplayInfo displayInfo = displayManagerGlobal != null ? displayManagerGlobal.getDisplayInfo(0) : null;
            if (displayInfo != null) {
                float refreshRate = displayInfo.getRefreshRate();
                int framerateThreshold = (int) refreshRate;
                OplusDebugUtil.i(TAG, "DynamicFrameRateController: init framerateThreshold is " + framerateThreshold);
                FramerateUtil.updateFramerateThreshold(framerateThreshold);
            }
        }
    }

    public static boolean hasInstance() {
        return sInstance != null;
    }

    public static DynamicFrameRateController getInstance() {
        if (sInstance == null) {
            synchronized (DynamicFrameRateController.class) {
                if (sInstance == null) {
                    sInstance = new DynamicFrameRateController();
                }
            }
        }
        return sInstance;
    }

    public SceneManager getSceneManager() {
        return this.mSceneManager;
    }

    private String getPackageName() {
        String pkgName = ActivityThread.currentPackageName();
        if (pkgName != null) {
            return pkgName;
        }
        return "";
    }

    public boolean isEnable() {
        return this.mIsEnabled;
    }

    public IAnimationSpeedAware getAnimationSpeedAware() {
        return this.mSceneManager.getAnimationSpeedAware();
    }

    public void handlePendingFramerateChange() {
        dispatchTargetFramerate(this.mPendingFramerate);
        OplusDebugUtil.i(TAG, "handlePendingFramerateChange: dispatch pending framerate change task, for target " + this.mPendingFramerate);
    }

    public boolean isHighCapabilityFrameRate() {
        return this.mFrtcConfigManager.isHighCapability() && isUnderTargetFramerate();
    }

    public boolean isHighCapability() {
        return this.mFrtcConfigManager.getFrtcCapability() == 360;
    }

    public void onDoFrameFinished() {
        if (!this.mIsEnabled) {
            return;
        }
        if (!this.mIsInFrameUpdated) {
            this.mFlingTypedInfo = this.mSceneManager.getUpdatedAnimationInfo();
            this.mIsInFrameUpdated = true;
        }
        if ((this.mFlingTypedInfo.mFlingVelocity >= 0 || this.mFlingTypedInfo.mScrollVelocity >= 0) && this.mFrtcConfigManager.getFrtcCapability() == 120) {
            return;
        }
        if (this.mFrtcConfigManager.getFrtcCapability() == 0) {
            if (this.mFlingTypedInfo.mScrollVelocity > -1) {
                this.mFlingTypedInfo.mScrollVelocity = 10000;
            }
            if (this.mFlingTypedInfo.mFlingVelocity > -1) {
                this.mFlingTypedInfo.mFlingVelocity = 10000;
            }
        }
        if (this.mPreviousScrollVelocity != this.mFlingTypedInfo.mScrollVelocity) {
            DynamicFrameRateManagerImpl.getInstance().setFrameRateObjectInner(this.mFlingTypedInfo.mScrollObj, 10001, this.mFlingTypedInfo.mScrollVelocity, null);
            this.mPreviousScrollVelocity = this.mFlingTypedInfo.mScrollVelocity;
        }
        if (this.mPreviousFlingVelocity != this.mFlingTypedInfo.mFlingVelocity) {
            if (this.mFlingTypedInfo.mIsAbortByInput) {
                this.mFlingTypedInfo.mIsAbortByInput = false;
                OplusDebugUtil.w(TAG, "onDoFrameFinished: is aborted by input event");
                DynamicFrameRateManagerImpl.getInstance().setFrameRateObjectInner(this.mFlingTypedInfo.mFlingObj, 10001, this.mFlingTypedInfo.mFlingVelocity, null);
            } else {
                DynamicFrameRateManagerImpl.getInstance().setFrameRateObjectInner(this.mFlingTypedInfo.mFlingObj, 10003, this.mFlingTypedInfo.mFlingVelocity, null);
            }
            this.mPreviousFlingVelocity = this.mFlingTypedInfo.mFlingVelocity;
        }
    }

    public boolean onDoFrameFinishedForLowCapability(boolean isPreDraw) {
        int frameRateThreshold;
        if (!this.mIsEnabled || this.mFrtcConfigManager.getFrtcCapability() == 0 || 144 == (frameRateThreshold = FramerateUtil.getFramerateThreshold())) {
            return false;
        }
        boolean z = true;
        if (!this.mIsInFrameUpdated) {
            this.mFlingTypedInfo = this.mSceneManager.getUpdatedAnimationInfo();
            this.mIsInFrameUpdated = true;
        }
        int targetFrameRate = getTargetFrameRate(this.mFlingTypedInfo);
        if (this.mPreviousFramerate == targetFrameRate) {
            return false;
        }
        if (targetFrameRate > frameRateThreshold) {
            dispatchTargetFramerate(targetFrameRate);
            OplusDebugUtil.i(TAG, "onDoFrameFinished: targetFrameRate is greater than framerate-threshold, , mPreviousFramerate = " + this.mPreviousFramerate + ", targetFrameRate = " + targetFrameRate + ", frameRateThreshold = " + frameRateThreshold);
            return false;
        }
        if (targetFrameRate == this.mDefaultFramerate && this.mPreviousFramerate == frameRateThreshold) {
            z = false;
        }
        boolean hasFramerateChange = z;
        OplusDebugUtil.i(TAG, "onDoFrameFinished: mPreviousFramerate = " + this.mPreviousFramerate + ", targetFrameRate = " + targetFrameRate + ", frameRateThreshold = " + frameRateThreshold + ", hasFramerateChange = " + hasFramerateChange + ", FlingTypedInfo.state = " + this.mFlingTypedInfo.state);
        if (OplusDebugUtil.DEBUG) {
            OplusDebugUtil.trace("onDoFrameFinished: mPreviousFramerate = " + this.mPreviousFramerate + ", targetFrameRate = " + targetFrameRate + ", frameRateThreshold = " + frameRateThreshold + ", hasFramerateChange = " + hasFramerateChange + ", FlingTypedInfo.state = " + this.mFlingTypedInfo.state);
        }
        if (isPreDraw && hasFramerateChange && !this.mFlingTypedInfo.mIsInputEventUpdate) {
            this.mPendingFramerate = targetFrameRate;
            return hasFramerateChange;
        }
        dispatchTargetFramerate(targetFrameRate);
        return false;
    }

    public void setIsInFrameUpdated(boolean isInFrameUpdated) {
        this.mIsInFrameUpdated = isInFrameUpdated;
    }

    public void onDeliverInputEvent(InputEvent event) {
        getAnimationSpeedAware().onDeliverInputEvent(event);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FRTCConfigManager.FrameRateConfig getFrameRateConfig() {
        return this.mFrtcConfigManager.getFrameRateConfig();
    }

    private boolean isUnderTargetFramerate() {
        if (this.mPreviousFramerate == 90) {
            this.mIs90Valid = FramerateUtil.isSameFrameInterval(this.mPreviousFrameIntervalNanos, FramerateUtil.getFrameIntervalNanos());
        } else if (this.mPreviousFramerate == 72) {
            this.mIs72Valid = FramerateUtil.isSameFrameInterval(this.mPreviousFrameIntervalNanos, FramerateUtil.getFrameIntervalNanos());
        }
        if (OplusDebugUtil.DEBUG) {
            Trace.traceBegin(8L, "isUnderTargetFramerate: mPreviousFrameIntervalNanos = " + this.mPreviousFrameIntervalNanos + ", FramerateUtil.getFrameIntervalNanos() = " + FramerateUtil.getFrameIntervalNanos() + ", mIs90Valid = " + this.mIs90Valid + ", mIs72Valid = " + this.mIs72Valid);
            Trace.traceEnd(8L);
        }
        return this.mIs90Valid || this.mIs72Valid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchTargetFramerate(int targetFrameRate) {
        setFrameRateTargetControl(targetFrameRate);
        this.mPreviousFramerate = targetFrameRate;
        this.mPreviousFrameIntervalNanos = FramerateUtil.getFrameIntervalFromFramerate(this.mPreviousFramerate);
    }

    private int getTargetFrameRate(AnimationSpeedAware.AnimationInfo info) {
        FRTCConfigManager.FrameRateConfig frameRateConfig = this.mFrtcConfigManager.getFrameRateConfig();
        if (!AnimationSpeedAware.isDynamicFramerateState(info.state)) {
            if (OplusDebugUtil.DEBUG) {
                OplusDebugUtil.d(TAG, "getTargetFrameRate: framerate default targetFrameRate = " + this.mDefaultFramerate + ", state = " + AnimationSpeedAware.getStateString(info.state));
                OplusDebugUtil.trace("getTargetFrameRate: framerate default targetFrameRate = " + this.mDefaultFramerate + ", state = " + AnimationSpeedAware.getStateString(info.state));
            }
            return this.mDefaultFramerate;
        }
        int ret = frameRateConfig.getTargetFrameRate(info.mVelocity);
        if (OplusDebugUtil.DEBUG) {
            OplusDebugUtil.d(TAG, "getTargetFrameRate: velocity-based targetFrameRate = " + ret + ", state = " + AnimationSpeedAware.getStateString(info.state) + ", velocity = " + info.mVelocity);
            OplusDebugUtil.trace("getTargetFrameRate: velocity-based targetFrameRate = " + ret + ", state = " + AnimationSpeedAware.getStateString(info.state) + ", velocity = " + info.mVelocity);
        }
        return ret;
    }

    private void setFrameRateTargetControl(int frameRate) {
        OplusDebugUtil.i(TAG, "setFrameRateTargetControl: set framerate to " + frameRate);
        if (isHighCapability()) {
            if (OplusDebugUtil.DEBUG) {
                OplusDebugUtil.traceCounter(FRTC_TRACE_COUNTER_NAME, frameRate);
            }
        } else if (this.mOplusRefreshRateService == null) {
            if (OplusDebugUtil.DEBUG) {
                OplusDebugUtil.e(TAG, "setFrameRateTargetControl: OplusRefreshRateService not avaliable");
            }
        } else {
            try {
                this.mOplusRefreshRateService.setFrameRateTargetControl(frameRate, this.mPackageName, false, this.mFRTCDescription);
                Trace.traceCounter(8L, FRTC_TRACE_COUNTER_NAME, frameRate);
            } catch (RemoteException e) {
                OplusDebugUtil.w(TAG, "setFrameRateTargetControl: RemoteException" + e.getMessage());
            }
            sendIdle(frameRate);
        }
    }

    private void sendIdle(int frameRate) {
        if (this.mHandler != null) {
            this.mHandler.removeCallbacks(this.mIdleRunnable);
            if (frameRate != this.mFrtcConfigManager.getDefaultFrameRate()) {
                this.mHandler.postDelayed(this.mIdleRunnable, 3000L);
            }
        }
    }

    private IOPlusRefreshRate getOplusRefreshRateService() {
        IOPlusRefreshRate ret = null;
        try {
            IBinder b = ServiceManager.getService("oplus_vrr_service");
            if (b == null) {
                OplusDebugUtil.e(TAG, "getOplusRefreshRateService: can't get service binder: IOPlusRefreshRate");
            }
            ret = IOPlusRefreshRate.Stub.asInterface(b);
            if (ret == null) {
                OplusDebugUtil.e(TAG, "getOplusRefreshRateService: can't get service interface: IOPlusRefreshRate");
            }
        } catch (Exception e) {
            OplusDebugUtil.e(TAG, "getOplusRefreshRateService: can't get service interface: IOPlusRefreshRate, exception info: " + e.getMessage());
        }
        return ret;
    }

    private boolean isInMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    class MyHandler extends Handler {
        public MyHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int i = msg.what;
        }
    }
}
