package com.oplus.dynamicframerate;

import android.app.ActivityThread;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.IApplicationInfoExt;
import android.graphics.HardwareRenderer;
import android.os.Handler;
import android.os.Looper;
import android.view.DisplayInfo;
import android.view.InputEvent;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewRootImpl;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.content.OplusFeatures;
import com.oplus.dynamicframerate.DynamicFrameRateManagerImpl;
import com.oplus.dynamicframerate.FRTCConfigManager;
import com.oplus.dynamicframerate.OplusDebugUtil;
import com.oplus.dynamicframerate.OplusDynamicFrameRateConfig;
import com.oplus.dynamicframerate.util.FramerateUtil;
import com.oplus.frameratemanager.FrameRateManager;
import com.oplus.wrapper.os.Bundle;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DynamicFrameRateManagerImpl implements IDynamicFrameRateManager {
    private static final String FRTC_DESCRIPTION = "version-3-";
    private static final boolean FRTC_STRICT_MODE = false;
    public static final int LEVEL_DEFAULT = 0;
    public static final int LEVEL_HIGH_PRECISION = 2;
    public static final int LEVEL_LOW_PRECISION = 1;
    private static final String TAG = "DynamicFrameRateManagerImpl";
    private static final int TIMEOUT_TO_IDLE = 3000;
    public static final int TIMING_DO_DRAW_FRAME = 1;
    public static final int TIMING_DO_FRAME_FINISH = 0;
    public static final int TIMING_DO_IDLE = 2;
    public static final int TIMING_DO_WINDOW_ANIMATION = 3;
    public static final int TYPE_DEFAULT = 0;
    public static final int TYPE_FLING = 3;
    public static final int TYPE_VIEW = 1;
    public static final int TYPE_WINDOW = 2;
    private static volatile IDynamicFrameRateManager sInstance;
    private static FRTCConfigManager.FrameRateConfig sLegacyFrameRateConfig;
    private static String sPackageName;
    private DynamicFrameRateController mDynamicFrameRateController;
    private static boolean LP_SUPPORT = false;
    private static boolean HP_SUPPORT = false;
    private final ThreadLocal<ViewRootWeakCache> mViewRootWeakCache = new ThreadLocal<>();
    private final SurfaceControl.Transaction mViewTransaction = new SurfaceControl.Transaction();
    private final SurfaceControl.Transaction mIdleTransaction = new SurfaceControl.Transaction();
    private int mMaintainCount = 0;
    private int mStableFrameCount = 1;
    public Runnable mIdleRunnable = new Runnable() { // from class: com.oplus.dynamicframerate.DynamicFrameRateManagerImpl.1
        @Override // java.lang.Runnable
        public void run() {
            OplusDebugUtil.debugI(DynamicFrameRateManagerImpl.TAG, "mIdleRunnable-run: mCachedWindowRequest = " + DynamicFrameRateManagerImpl.this.mCachedWindowRequest + ", controlUnit = " + DynamicFrameRateManagerImpl.this.mControlUnit + ", mIsMoving = " + DynamicFrameRateManagerImpl.this.mControlUnit.mIsMoving);
            if (DynamicFrameRateManagerImpl.this.mControlUnit.mIsMoving && !DynamicFrameRateManagerImpl.this.mCachedWindowRequest.isEmpty()) {
                OplusDebugUtil.i(DynamicFrameRateManagerImpl.TAG, "mIdleRunnable-run: in moving state, mCachedWindowRequest = " + DynamicFrameRateManagerImpl.this.mCachedWindowRequest);
                Iterator<Integer> iterator = DynamicFrameRateManagerImpl.this.mCachedWindowRequest.keySet().iterator();
                while (true) {
                    if (!iterator.hasNext()) {
                        break;
                    }
                    int uniqueId = iterator.next().intValue();
                    FrameRateRequest request = (FrameRateRequest) DynamicFrameRateManagerImpl.this.mCachedWindowRequest.get(Integer.valueOf(uniqueId));
                    if (request == null) {
                        iterator.remove();
                    } else if (DynamicFrameRateManagerImpl.this.setFrameRateInternalForWindow(request, 2)) {
                        DynamicFrameRateManagerImpl.this.mIdleTransaction.apply();
                        break;
                    }
                }
            } else {
                Iterator<Integer> iterator2 = DynamicFrameRateManagerImpl.this.mCachedWindowRequest.keySet().iterator();
                while (iterator2.hasNext()) {
                    int uniqueId2 = iterator2.next().intValue();
                    FrameRateRequest request2 = (FrameRateRequest) DynamicFrameRateManagerImpl.this.mCachedWindowRequest.get(Integer.valueOf(uniqueId2));
                    if (request2 == null) {
                        iterator2.remove();
                    } else {
                        request2.mVelocity = -2;
                        iterator2.remove();
                    }
                }
            }
            if (DynamicFrameRateManagerImpl.this.mControlUnit.mIsMoving && !DynamicFrameRateManagerImpl.this.mCachedViewRequest.isEmpty()) {
                OplusDebugUtil.i(DynamicFrameRateManagerImpl.TAG, "mIdleRunnable-run: in moving state, mCachedViewRequest = " + DynamicFrameRateManagerImpl.this.mCachedViewRequest + ", controlUnit = " + DynamicFrameRateManagerImpl.this.mControlUnit);
                DynamicFrameRateManagerImpl.this.setFrameRateInternalForView(DynamicFrameRateManagerImpl.this.mControlUnit, 2);
                DynamicFrameRateManagerImpl.this.sendIdle();
                return;
            }
            FrameRateControlUnit controlUnit = DynamicFrameRateManagerImpl.this.mControlUnit;
            if (controlUnit.mIsActive) {
                controlUnit.mTargetFrameRate = 0;
                controlUnit.markInactive();
                DynamicFrameRateManagerImpl.this.mCachedViewRequest.clear();
                DynamicFrameRateManagerImpl.this.setFrameRateInternalForView(controlUnit, 2);
                controlUnit.resetControlUnitInfo();
            }
        }
    };
    private final OplusDebugUtil.ADFRHistory mADFRHistory = new OplusDebugUtil.ADFRHistory();
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final Map<Integer, OplusDynamicFrameRateConfig.TypeItem> mTypeMap = new ConcurrentHashMap();
    private final Map<Integer, FrameRateRequest> mCachedViewRequest = new ConcurrentHashMap();
    private final Map<Integer, FrameRateRequest> mCachedWindowRequest = new ConcurrentHashMap();
    private final Deque<FrameRateRequest> mTodoViewRequests = new ConcurrentLinkedDeque();
    private final FrameRateControlUnit mControlUnit = new FrameRateControlUnit();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class ViewRootWeakCache {
        WeakReference<SurfaceControl> mSc;
        WeakReference<SurfaceControl.Transaction> mTransaction;
        WeakReference<ViewRootImpl> viewRootWeakReference;

        public boolean isValid() {
            return (this.mSc == null || this.mSc.get() == null || this.mTransaction == null || this.mTransaction.get() == null || this.viewRootWeakReference == null || this.viewRootWeakReference.get() == null) ? false : true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class FrameRateRequest {
        public boolean mHasPendingRequest;
        public SurfaceControl mSc;
        public SurfaceControl.Transaction mTransaction;
        public OplusDynamicFrameRateConfig.TypeItem mTypeItem;
        private final int mUniqueID;
        public int mVelocity;
        private int mPreviousFrameRate = 0;
        private boolean mBindWithSC = false;

        public FrameRateRequest(int id, OplusDynamicFrameRateConfig.TypeItem typeItem) {
            this.mTypeItem = typeItem;
            this.mUniqueID = id;
        }

        public boolean isValid() {
            return (this.mSc == null || !this.mSc.isValid() || this.mTransaction == null) ? false : true;
        }

        public void setSurfaceControl(SurfaceControl sc, SurfaceControl.Transaction transaction) {
            this.mSc = sc;
            this.mTransaction = transaction;
            this.mBindWithSC = true;
        }

        public boolean hasBindWithSC() {
            return this.mBindWithSC;
        }

        public int getId() {
            return this.mUniqueID;
        }

        public int getTargetFrameRate() {
            int frameRateThreshold = FramerateUtil.getFramerateThreshold();
            if (!this.mTypeItem.enableBreakAppRate60 && frameRateThreshold == 60) {
                return Math.min(60, this.mTypeItem.targetFramerate);
            }
            if (!this.mTypeItem.enableBreakAppRate90 && frameRateThreshold == 90) {
                return Math.min(90, this.mTypeItem.targetFramerate);
            }
            return this.mTypeItem.targetFramerate;
        }

        public int generateControlInfo() {
            int ret = 0;
            if (this.mTypeItem.enableEndLowRate) {
                ret = 0 | 1;
            }
            if (this.mTypeItem.isWidespreadAnim) {
                ret |= 2;
            }
            if (this.mTypeItem.isInGameAnim) {
                return ret | 4;
            }
            return ret;
        }

        public String toString() {
            StringBuilder builder = new StringBuilder("FrameRateRequest: { ");
            builder.append(" mUniqueID = ").append(this.mUniqueID);
            builder.append(", mVelocity = ").append(this.mVelocity);
            builder.append(", mPreviousFrameRate = ").append(this.mPreviousFrameRate);
            builder.append(", mBindWithSC = ").append(this.mBindWithSC);
            builder.append(", mSc = ").append(this.mSc);
            builder.append(", mTransaction = ").append(this.mTransaction);
            if (OplusDebugUtil.DEBUG) {
                builder.append(", mTypeItem = ").append(this.mTypeItem);
            } else {
                builder.append(", Type = ").append(this.mTypeItem.type);
            }
            builder.append(" } ");
            return builder.toString().replace("\n", ", ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class FrameRateControlUnit {
        int mControlInfo;
        ViewRootImpl mDrawViewRoot;
        public boolean mEnableEndLowRate;
        boolean mIsActive;
        public boolean mIsInGameAnim;
        public boolean mIsMoving;
        public boolean mIsWidespreadAnim;
        public Thread mThread;
        int mUnitFrameRate;
        ViewRootImpl mViewRoot;
        int mTargetFrameRate = 0;
        int mPreviewFrameRate = 0;
        int mPreviousControlInfo = 0;
        int mTakeEffectType = -1;
        public boolean mHasPendingRequest = false;
        public boolean mHasFocusChange = false;

        public FrameRateControlUnit() {
        }

        public void setViewRoot(ViewRootImpl viewRoot) {
            this.mViewRoot = viewRoot;
        }

        public ViewRootImpl getViewRoot() {
            return this.mViewRoot;
        }

        public void mergeFrameControlInfo(FrameRateRequest request) {
            int tmp;
            if (!DynamicFrameRateManagerImpl.HP_SUPPORT && !this.mIsActive && (tmp = request.getTargetFrameRate()) >= this.mUnitFrameRate) {
                this.mUnitFrameRate = tmp;
            }
            int requestFrameRate = DynamicFrameRateManagerImpl.getSuggestFrameRate(request.mVelocity, request.mTypeItem.type);
            if (requestFrameRate > request.mTypeItem.targetFramerate) {
                requestFrameRate = request.mTypeItem.targetFramerate;
            }
            if (this.mUnitFrameRate != 0) {
                if (requestFrameRate != 0) {
                    this.mTargetFrameRate = this.mUnitFrameRate;
                }
            } else {
                this.mTargetFrameRate = Math.max(requestFrameRate, this.mTargetFrameRate);
            }
            boolean z = true;
            this.mEnableEndLowRate = this.mEnableEndLowRate && request.mTypeItem.enableEndLowRate;
            this.mIsInGameAnim = this.mIsInGameAnim || request.mTypeItem.isInGameAnim;
            if (!this.mIsWidespreadAnim && !request.mTypeItem.isWidespreadAnim) {
                z = false;
            }
            this.mIsWidespreadAnim = z;
        }

        public void setThread() {
            this.mThread = Thread.currentThread();
        }

        public boolean checkThread() {
            return this.mThread == Thread.currentThread();
        }

        public void resetControlInfo() {
            this.mEnableEndLowRate = true;
            this.mIsInGameAnim = false;
            this.mIsWidespreadAnim = false;
        }

        public void resetControlUnitInfo() {
            resetControlInfo();
            this.mTargetFrameRate = 0;
            this.mControlInfo = 0;
            this.mPreviewFrameRate = 0;
            this.mPreviousControlInfo = 0;
            this.mViewRoot = null;
            this.mUnitFrameRate = 0;
            this.mThread = null;
            this.mTakeEffectType = -1;
            this.mHasFocusChange = false;
        }

        public void markActive() {
            this.mIsActive = true;
        }

        public void markInactive() {
            this.mIsActive = false;
        }

        public int generateControlInfo() {
            int ret = 0;
            if (this.mEnableEndLowRate) {
                ret = 0 | 1;
            }
            if (this.mIsWidespreadAnim) {
                ret |= 2;
            }
            if (this.mIsInGameAnim) {
                return ret | 4;
            }
            return ret;
        }

        public boolean isControlInfoUpdate() {
            boolean ret = (this.mPreviousControlInfo == this.mControlInfo && this.mPreviewFrameRate == this.mTargetFrameRate) ? false : true;
            boolean ret2 = ret && !(this.mPreviewFrameRate == this.mTargetFrameRate && this.mTargetFrameRate == 0);
            return ret2 || this.mHasPendingRequest;
        }

        public void updatePreviousInfo() {
            this.mPreviousControlInfo = this.mControlInfo;
            this.mPreviewFrameRate = this.mTargetFrameRate;
        }

        public boolean isValid() {
            return (this.mViewRoot == null || this.mViewRoot.getSurfaceControl() == null || !this.mViewRoot.getSurfaceControl().isValid()) ? false : true;
        }

        public void apply(int timing) {
            if (timing == 1) {
                if (this.mViewRoot != null) {
                    if (this.mViewRoot == this.mDrawViewRoot) {
                        int tempFrameRate = this.mTargetFrameRate;
                        registerCallbackForCurrentFrame(DynamicFrameRateManagerImpl.this.mViewTransaction, this.mViewRoot, tempFrameRate);
                        return;
                    } else {
                        OplusDebugUtil.w(DynamicFrameRateManagerImpl.TAG, "FrameRateControlUnit.apply: " + OplusDebugUtil.timmingToString(timing) + ", ControlUnit.ViewRootImpl is not the draw ViewRootImpl, applyAsyncUnsafe after doFrame");
                        DynamicFrameRateManagerImpl.this.mViewTransaction.applyAsyncUnsafe();
                        return;
                    }
                }
                OplusDebugUtil.e(DynamicFrameRateManagerImpl.TAG, "FrameRateControlUnit.apply: " + OplusDebugUtil.timmingToString(timing) + ", ViewRootImpl is invalid!");
            }
            if (timing == 0 || timing == 2) {
                OplusDebugUtil.w(DynamicFrameRateManagerImpl.TAG, "FrameRateControlUnit.apply: " + OplusDebugUtil.timmingToString(timing) + " applyAsyncUnsafe after doFrame");
                DynamicFrameRateManagerImpl.this.mViewTransaction.applyAsyncUnsafe();
            }
        }

        private void registerCallbackForCurrentFrame(SurfaceControl.Transaction hdrTransaction, ViewRootImpl viewRoot, int frameRate) {
            if (viewRoot.getWrapper().isRemoved() || !viewRoot.isHardwareEnabled()) {
                hdrTransaction.apply();
                return;
            }
            SurfaceControl.Transaction t = new SurfaceControl.Transaction();
            t.merge(hdrTransaction);
            viewRoot.registerRtFrameCallback(new AnonymousClass1(frameRate, viewRoot, t));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.oplus.dynamicframerate.DynamicFrameRateManagerImpl$FrameRateControlUnit$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public class AnonymousClass1 implements HardwareRenderer.FrameDrawingCallback {
            final /* synthetic */ int val$frameRate;
            final /* synthetic */ SurfaceControl.Transaction val$t;
            final /* synthetic */ ViewRootImpl val$viewRoot;

            AnonymousClass1(int i, ViewRootImpl viewRootImpl, SurfaceControl.Transaction transaction) {
                this.val$frameRate = i;
                this.val$viewRoot = viewRootImpl;
                this.val$t = transaction;
            }

            public HardwareRenderer.FrameCommitCallback onFrameDraw(int syncResult, final long frame) {
                if (this.val$frameRate == FrameRateControlUnit.this.mTargetFrameRate) {
                    this.val$viewRoot.mergeWithNextTransaction(this.val$t, frame);
                } else {
                    OplusDebugUtil.e(DynamicFrameRateManagerImpl.TAG, "when the current callback，the frame has already changed through other timing, so this frame rate submission will be ignored. frame = " + this.val$frameRate + " mTargetFrameRate = " + FrameRateControlUnit.this.mTargetFrameRate);
                }
                if ((syncResult & 6) != 0) {
                    this.val$viewRoot.getWrapper().getBLASTBufferQueue().applyPendingTransactions(frame);
                    return null;
                }
                final ViewRootImpl viewRootImpl = this.val$viewRoot;
                return new HardwareRenderer.FrameCommitCallback() { // from class: com.oplus.dynamicframerate.DynamicFrameRateManagerImpl$FrameRateControlUnit$1$$ExternalSyntheticLambda0
                    public final void onFrameCommit(boolean z) {
                        DynamicFrameRateManagerImpl.FrameRateControlUnit.AnonymousClass1.lambda$onFrameDraw$0(viewRootImpl, frame, z);
                    }
                };
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$onFrameDraw$0(ViewRootImpl viewRoot, long frame, boolean didProduceBuffer) {
                if (!didProduceBuffer) {
                    viewRoot.getWrapper().getBLASTBufferQueue().applyPendingTransactions(frame);
                }
            }

            public void onFrameDraw(long frame) {
            }
        }

        public String toString() {
            StringBuilder builder = new StringBuilder("FrameRateControlUnit: { ");
            builder.append("mTargetFrameRate = ").append(this.mTargetFrameRate);
            builder.append(", mPreviewFrameRate = ").append(this.mPreviewFrameRate);
            builder.append(", mControlInfo = ").append(this.mControlInfo);
            builder.append(", mViewRoot = ").append(this.mViewRoot);
            builder.append(", mTakeEffectType = ").append(this.mTakeEffectType);
            builder.append(", mPreviousControlInfo = ").append(this.mPreviousControlInfo);
            builder.append(", mIsActive = ").append(this.mIsActive);
            builder.append(", mIsMoving = ").append(this.mIsMoving);
            builder.append(", mEnableEndLowRate = ").append(this.mEnableEndLowRate);
            builder.append(", mIsInGameAnim = ").append(this.mIsInGameAnim);
            builder.append(", mIsWidespreadAnim = ").append(this.mIsWidespreadAnim);
            builder.append(" mUnitFrameRate = ").append(this.mUnitFrameRate);
            builder.append(" } ");
            return builder.toString();
        }
    }

    public static boolean hasInstance() {
        return sInstance != null;
    }

    public static IDynamicFrameRateManager getInstance() {
        if (sInstance == null) {
            synchronized (DynamicFrameRateManagerImpl.class) {
                if (sInstance == null) {
                    LP_SUPPORT = OplusFeatureConfigManager.getInstance().hasFeature(OplusFeatures.ReadonlyFeature.OPLUS_FEATURE_DISPLAY_ADFR_V32_LP);
                    HP_SUPPORT = OplusFeatureConfigManager.getInstance().hasFeature(OplusFeatures.ReadonlyFeature.OPLUS_FEATURE_DISPLAY_ADFR_V32_HP);
                    if (!LP_SUPPORT && !HP_SUPPORT) {
                        sInstance = IDynamicFrameRateManager.mDefault;
                    }
                    sInstance = new DynamicFrameRateManagerImpl();
                }
            }
        }
        return sInstance;
    }

    private DynamicFrameRateManagerImpl() {
        checkSystemProcess();
    }

    private void checkSystemProcess() {
        if (ActivityThread.isSystem()) {
            sPackageName = "system_server";
            OplusDebugUtil.i(TAG, "checkSystemProcess: LP_SUPPORT = " + LP_SUPPORT + ", HP_SUPPORT = " + HP_SUPPORT);
        }
    }

    private int generateControlInfo(OplusDynamicFrameRateConfig.TypeItem item) {
        int ret = 0;
        if (item.enableEndLowRate) {
            ret = 0 | 1;
        }
        if (item.isWidespreadAnim) {
            ret |= 2;
        }
        if (item.isInGameAnim) {
            return ret | 4;
        }
        return ret;
    }

    private void initDefaultItem() {
        boolean enable = (LP_SUPPORT || HP_SUPPORT) && this.mDynamicFrameRateController.isHighCapability();
        OplusDynamicFrameRateConfig.TypeItem item = new OplusDynamicFrameRateConfig.TypeItem();
        item.type = 0;
        item.enable = enable || OplusDebugUtil.DEFAULT_TYPE_ENABLE;
        item.velocityFramerate = OplusDebugUtil.DEFAULT_VELOCITY_FRAME_RATE;
        item.targetFramerate = OplusDebugUtil.DEFAULT_TARGET_FRAME_RATE;
        item.isInGameAnim = OplusDebugUtil.DEFAULT_IS_IN_GAME_ANIM;
        item.enableEndLowRate = OplusDebugUtil.DEFAULT_ENABLE_END_LOW_RATE;
        item.isWidespreadAnim = OplusDebugUtil.DEFAULT_IS_WIDESPREAD_ANIM;
        item.enableBreakAppRate60 = OplusDebugUtil.DEFAULT_ENABLE_BREAK_APP_RATE_LIMIT60;
        item.enableBreakAppRate90 = OplusDebugUtil.DEFAULT_ENABLE_BREAK_APP_RATE_LIMIT90;
        if (!this.mTypeMap.containsKey(Integer.valueOf(item.type))) {
            this.mTypeMap.put(Integer.valueOf(item.type), item);
        }
        OplusDynamicFrameRateConfig.TypeItem item2 = new OplusDynamicFrameRateConfig.TypeItem();
        item2.type = 1;
        item2.enable = enable;
        item2.velocityFramerate = true;
        item2.targetFramerate = 120;
        item2.isInGameAnim = false;
        item2.enableEndLowRate = true;
        item2.isWidespreadAnim = true;
        item2.enableBreakAppRate60 = true;
        item2.enableBreakAppRate90 = true;
        if (!this.mTypeMap.containsKey(Integer.valueOf(item2.type))) {
            this.mTypeMap.put(Integer.valueOf(item2.type), item2);
        }
        OplusDynamicFrameRateConfig.TypeItem item3 = new OplusDynamicFrameRateConfig.TypeItem();
        item3.type = 2;
        item3.enable = enable;
        item3.velocityFramerate = true;
        item3.targetFramerate = 120;
        item3.isInGameAnim = false;
        item3.enableEndLowRate = true;
        item3.isWidespreadAnim = true;
        item3.enableBreakAppRate60 = true;
        item3.enableBreakAppRate90 = true;
        if (!this.mTypeMap.containsKey(Integer.valueOf(item3.type))) {
            this.mTypeMap.put(Integer.valueOf(item3.type), item3);
        }
    }

    @Deprecated
    public static boolean setFrameRateView(View view, int frameRate, Bundle bundle) {
        return getInstance().setFrameRateViewInner(view, frameRate, null);
    }

    @Deprecated
    public static boolean setFrameRateWindow(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int frameRate, Bundle bundle) {
        return getInstance().setFrameRateWindowInner(surfaceControl, transaction, frameRate, null);
    }

    public static boolean setFrameRateObject(Object object, int typeId, int velocity, android.os.Bundle bundle) {
        return getInstance().setFrameRateObjectInner(object, typeId, velocity, bundle);
    }

    public static boolean setFrameRateWindow(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int typeId, int velocity, android.os.Bundle bundle) {
        return getInstance().setFrameRateWindowInner(surfaceControl, transaction, typeId, velocity, bundle);
    }

    public static boolean isTypeEnable(int type) {
        return getInstance().isTypeEnableInner(type);
    }

    public static int getSuggestFrameRate(int velocity, int type) {
        if (velocity == -1) {
            return 120;
        }
        if (velocity == -2 || velocity <= -1) {
            return 0;
        }
        if (sLegacyFrameRateConfig != null) {
            int frameRate = sLegacyFrameRateConfig.getTargetFrameRate(velocity);
            return frameRate;
        }
        return 120;
    }

    public static int getDynamicFrameRateType() {
        if (HP_SUPPORT) {
            return 2;
        }
        if (LP_SUPPORT) {
            return 1;
        }
        return 0;
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    @Deprecated
    public boolean setFrameRateWindowInner(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int frameRate, android.os.Bundle bundle) {
        if (surfaceControl == null || transaction == null) {
            OplusDebugUtil.e(TAG, "setFrameRateWindowInner: surfaceControl = null");
            return false;
        }
        OplusDynamicFrameRateConfig.TypeItem typeItem = getTypeItemOfId(2);
        if (typeItem == null || !typeItem.enable) {
            return false;
        }
        int uniqueId = surfaceControl.hashCode();
        FrameRateRequest request = getWindowRequest(uniqueId, typeItem);
        request.mVelocity = getVelocityFromFrameRate(frameRate);
        request.setSurfaceControl(surfaceControl, transaction);
        setFrameRateInternalForWindow(request, 3);
        return true;
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    public boolean setFrameRateWindowInner(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, int typeId, int velocity, android.os.Bundle bundle) {
        if (surfaceControl == null || transaction == null) {
            OplusDebugUtil.e(TAG, "setFrameRateWindowInner: surfaceControl or transaction is not valid");
            return false;
        }
        OplusDynamicFrameRateConfig.TypeItem typeItem = getTypeItemOfId(typeId);
        if (typeItem == null || !typeItem.enable || (!typeItem.velocityFramerate && velocity >= 0)) {
            return false;
        }
        int uniqueId = surfaceControl.hashCode();
        if (velocity == -2 && !this.mCachedWindowRequest.containsKey(Integer.valueOf(uniqueId))) {
            OplusDebugUtil.w(TAG, "setFrameRateWindowInner: typeId = " + typeId + ", uniqueId = " + uniqueId + ", request end but no valid request before");
            return false;
        }
        FrameRateRequest request = getWindowRequest(uniqueId, typeItem);
        request.mVelocity = velocity;
        request.setSurfaceControl(surfaceControl, transaction);
        setFrameRateInternalForWindow(request, 3);
        return true;
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    @Deprecated
    public boolean setFrameRateViewInner(View view, int frameRate, android.os.Bundle bundle) {
        if (view == null) {
            OplusDebugUtil.e(TAG, "setFrameRateView: view = null");
            return false;
        }
        OplusDynamicFrameRateConfig.TypeItem typeItem = getTypeItemOfId(1);
        if (typeItem == null || !typeItem.enable) {
            return false;
        }
        int uniqueId = view.hashCode();
        FrameRateRequest request = getViewRequest(uniqueId, typeItem);
        request.mVelocity = getVelocityFromFrameRate(frameRate);
        OplusDebugUtil.debugI(TAG, "setFrameRateViewInner  id = " + uniqueId + ", type = " + typeItem.type + " velocity = " + request.mVelocity);
        this.mTodoViewRequests.add(request);
        return true;
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    public boolean setFrameRateObjectInner(Object object, int typeId, int velocity, android.os.Bundle bundle) {
        if (object == null) {
            OplusDebugUtil.e(TAG, "setFrameRateObject: object = null");
            return false;
        }
        OplusDynamicFrameRateConfig.TypeItem typeItem = getTypeItemOfId(typeId);
        if (typeItem == null || !typeItem.enable || ((!typeItem.velocityFramerate && velocity >= 0) || !isActivityEnable(typeItem))) {
            return false;
        }
        int uniqueId = object.hashCode();
        OplusDebugUtil.debugI(TAG, "setFrameRateObjectInner  id = " + uniqueId + ", type = " + typeItem.type + " velocity = " + velocity);
        if (velocity == -2 && !this.mCachedViewRequest.containsKey(Integer.valueOf(uniqueId))) {
            OplusDebugUtil.w(TAG, "setFrameRateObjectInner: typeId = " + typeId + ", uniqueId = " + uniqueId + "request end but no valid request before");
        }
        FrameRateRequest request = getViewRequest(uniqueId, typeItem);
        request.mVelocity = velocity;
        this.mTodoViewRequests.add(request);
        return true;
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    public boolean isTypeEnableInner(int type) {
        return this.mTypeMap.containsKey(Integer.valueOf(type));
    }

    private boolean isActivityEnable(OplusDynamicFrameRateConfig.TypeItem typeItem) {
        if (typeItem.enableActivities == null) {
            return true;
        }
        Set<String> resumedActivities = ActivityThread.currentActivityThread().mOplusActivityThreadExt.getResumedActivities();
        for (String activity : resumedActivities) {
            if (typeItem.enableActivities.contains(activity)) {
                return true;
            }
        }
        return false;
    }

    private void checkPackageName() {
        if (sPackageName == null) {
            sPackageName = ActivityThread.currentProcessName();
        }
    }

    private OplusDynamicFrameRateConfig.TypeItem getTypeItemOfId(int type) {
        return this.mTypeMap.get(Integer.valueOf(type));
    }

    private boolean isInvalidRequested(int frameRate) {
        return FramerateUtil.getFramerateThreshold() == 60 && frameRate == 60;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean setFrameRateInternalForWindow(FrameRateRequest request, int timing) {
        if (request == null || !request.isValid()) {
            OplusDebugUtil.e(TAG, "setFrameRateInternalForWindow: " + OplusDebugUtil.timmingToString(timing) + " request is not valid = " + request);
            if (request != null) {
                this.mCachedWindowRequest.remove(Integer.valueOf(request.mUniqueID));
            }
            return false;
        }
        int frameRate = Math.min(getSuggestFrameRate(request.mVelocity, request.mTypeItem.type), request.getTargetFrameRate());
        OplusDebugUtil.e(TAG, "setFrameRateInternalForWindow: " + OplusDebugUtil.timmingToString(timing) + " request is = " + request + ", frameRate " + frameRate);
        if (isInvalidRequested(frameRate)) {
            OplusDebugUtil.i(TAG, "setFrameRateInternalForWindow: request invalid frameRate [60]");
            sendIdle();
            return false;
        }
        if (timing != 2 && request.mPreviousFrameRate == frameRate && !request.mHasPendingRequest) {
            return false;
        }
        if (!isFrameStable(request.mPreviousFrameRate, frameRate)) {
            request.mHasPendingRequest = true;
            return false;
        }
        request.mHasPendingRequest = false;
        if (frameRate == 0) {
            this.mCachedWindowRequest.remove(Integer.valueOf(request.mUniqueID));
        }
        checkPackageName();
        FrameRateManager.getInstance().setFrameRate(request.mSc, timing == 2 ? this.mIdleTransaction : request.mTransaction, frameRate, sPackageName, "version-3-window", request.generateControlInfo());
        request.mPreviousFrameRate = frameRate;
        OplusDebugUtil.traceCounter("WindowFrameRateRequest", frameRate);
        this.mADFRHistory.addEntry(OplusDebugUtil.timmingToString(timing) + " " + request);
        sendIdle();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean setFrameRateInternalForView(FrameRateControlUnit controlUnit, int timing) {
        if (!controlUnit.isValid()) {
            OplusDebugUtil.e(TAG, "setFrameRateInternalForView: " + OplusDebugUtil.timmingToString(timing) + " controlUnit is not valid = " + controlUnit);
            controlUnit.resetControlUnitInfo();
            return false;
        }
        if (isInvalidRequested(controlUnit.mUnitFrameRate)) {
            OplusDebugUtil.i(TAG, "setFrameRateInternalForView: request invalid frameRate [60]");
            sendIdle();
            return false;
        }
        if (!isFrameStable(controlUnit.mPreviewFrameRate, controlUnit.mTargetFrameRate)) {
            controlUnit.mHasPendingRequest = true;
            controlUnit.mTargetFrameRate = controlUnit.mPreviewFrameRate;
            return false;
        }
        controlUnit.mHasPendingRequest = false;
        checkPackageName();
        OplusDebugUtil.i(TAG, "setFrameRateInternalForView: " + OplusDebugUtil.timmingToString(timing) + " " + controlUnit);
        FrameRateManager.getInstance().setFrameRate(controlUnit.mViewRoot.getSurfaceControl(), this.mViewTransaction, controlUnit.mTargetFrameRate, sPackageName, "version-3-object", controlUnit.mControlInfo);
        controlUnit.apply(timing);
        OplusDebugUtil.traceCounter("ViewFrameRateRequest", controlUnit.mTargetFrameRate);
        this.mADFRHistory.addEntry(OplusDebugUtil.timmingToString(timing) + " " + controlUnit);
        return true;
    }

    private int getVelocityFromFrameRate(int frameRate) {
        if (frameRate == 120) {
            return -1;
        }
        if (frameRate == 0) {
            return -2;
        }
        if (frameRate == 90) {
            return 1081;
        }
        if (frameRate == 72) {
            return 301;
        }
        if (frameRate != 60) {
            return -2;
        }
        return 201;
    }

    private FrameRateRequest getViewRequest(int id, OplusDynamicFrameRateConfig.TypeItem typeItem) {
        if (this.mCachedViewRequest.containsKey(Integer.valueOf(id))) {
            FrameRateRequest request = this.mCachedViewRequest.get(Integer.valueOf(id));
            if (request != null) {
                request.mTypeItem = typeItem;
            }
            return request;
        }
        FrameRateRequest frameRateRequest = new FrameRateRequest(id, typeItem);
        this.mCachedViewRequest.put(Integer.valueOf(id), frameRateRequest);
        return frameRateRequest;
    }

    private FrameRateRequest getWindowRequest(int id, OplusDynamicFrameRateConfig.TypeItem typeItem) {
        if (this.mCachedWindowRequest.containsKey(Integer.valueOf(id))) {
            return this.mCachedWindowRequest.get(Integer.valueOf(id));
        }
        FrameRateRequest frameRateRequest = new FrameRateRequest(id, typeItem);
        this.mCachedWindowRequest.put(Integer.valueOf(id), frameRateRequest);
        return frameRateRequest;
    }

    private void ensureLegacyControllerValid() {
        if (this.mDynamicFrameRateController == null) {
            this.mDynamicFrameRateController = DynamicFrameRateController.getInstance();
            sLegacyFrameRateConfig = this.mDynamicFrameRateController.getFrameRateConfig();
            initDefaultItem();
            if (OplusDebugUtil.DEBUG_FRAME_STABLE_PARAM == -1) {
                this.mStableFrameCount = 7;
            } else {
                this.mStableFrameCount = OplusDebugUtil.DEBUG_FRAME_STABLE_PARAM;
            }
        }
    }

    private boolean isViewRootValid(ViewRootImpl viewRoot) {
        return (viewRoot == null || viewRoot.getSurfaceControl() == null || !viewRoot.getSurfaceControl().isValid()) ? false : true;
    }

    private ViewRootWeakCache getViewRootWeakCache() {
        if (this.mViewRootWeakCache.get() == null) {
            this.mViewRootWeakCache.set(new ViewRootWeakCache());
        }
        return this.mViewRootWeakCache.get();
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    public void onViewRootImplUpdate(ViewRootImpl viewRoot) {
        ViewRootImpl cachedViewRoot;
        if (!isViewRootValid(viewRoot)) {
            return;
        }
        if (OplusDebugUtil.DEBUG) {
            OplusDebugUtil.trace("onViewRootImplUpdate: viewRoot = " + viewRoot + ", getTitle = " + ((Object) viewRoot.mWindowAttributes.getTitle()) + ", type = " + viewRoot.mWindowAttributes.type);
        }
        try {
            ViewRootWeakCache viewRootCache = getViewRootWeakCache();
            if (viewRootCache.viewRootWeakReference != null && viewRootCache.viewRootWeakReference.get() != null && (cachedViewRoot = viewRootCache.viewRootWeakReference.get()) != null && cachedViewRoot.mWindowAttributes.type <= 99 && viewRoot.mWindowAttributes.type >= 1000 && isViewRootValid(cachedViewRoot)) {
                if (OplusDebugUtil.DEBUG) {
                    OplusDebugUtil.i(TAG, "onViewRootImplUpdate: select priority cachedViewRoot " + cachedViewRoot + " title = " + ((Object) cachedViewRoot.mWindowAttributes.getTitle()) + ", input viewRoot " + viewRoot + " title = " + ((Object) viewRoot.mWindowAttributes.getTitle()));
                }
            } else {
                viewRootCache.viewRootWeakReference = new WeakReference<>(viewRoot);
                viewRootCache.mSc = new WeakReference<>(viewRoot.getWrapper().getSurfaceControl());
                viewRootCache.mTransaction = new WeakReference<>(viewRoot.getWrapper().getSurfaceControlTransaction());
            }
        } catch (NullPointerException exception) {
            OplusDebugUtil.w(TAG, "onViewRootImplUpdate: " + exception);
        }
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    public void onDoFrameFinish() {
        ensureLegacyControllerValid();
        this.mDynamicFrameRateController.onDoFrameFinished();
        ViewRootWeakCache viewRootCache = getViewRootWeakCache();
        if (viewRootCache.isValid()) {
            handleInFrameRequest(viewRootCache.viewRootWeakReference.get(), 0);
        }
        updateFrameStableCount();
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    public void onHandleInputEvent(InputEvent event) {
        ensureLegacyControllerValid();
        if (event.getDeviceId() == 0) {
            return;
        }
        this.mDynamicFrameRateController.onDeliverInputEvent(event);
        if (event instanceof MotionEvent) {
            MotionEvent ev = (MotionEvent) event;
            int action = ev.getActionMasked();
            switch (action) {
                case 0:
                case 2:
                    this.mControlUnit.mIsMoving = true;
                    return;
                case 1:
                case 3:
                    this.mControlUnit.mIsMoving = false;
                    if (!this.mCachedWindowRequest.isEmpty() || this.mCachedViewRequest.isEmpty()) {
                        sendIdle();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    public void onHandleDisplayEvent(int displayId, int event, DisplayInfo info) {
        if (displayId == 0 && event == 2 && info != null && info.name != null) {
            float refreshRate = info.getRefreshRate();
            int framerateThreshold = (int) refreshRate;
            OplusDebugUtil.debugI(TAG, "handleDisplayEvent: update framerateThreshold to " + framerateThreshold);
            FramerateUtil.updateFramerateThreshold(framerateThreshold);
        }
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    public void onHandleWindowFocusChanged(ViewRootImpl viewRoot, boolean hasFocus) {
        if (viewRoot == this.mControlUnit.mViewRoot && this.mControlUnit.isValid() && this.mControlUnit.mIsActive) {
            this.mControlUnit.mHasFocusChange = true;
        }
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    public void onViewDraw(View view) {
        onViewRootImplUpdate(view.getViewRootImpl());
        handleInFrameRequest(view.getViewRootImpl(), 1);
    }

    private void handleInFrameRequest(ViewRootImpl viewRoot, int timing) {
        if (this.mCachedViewRequest.isEmpty() || this.mTodoViewRequests.isEmpty()) {
            return;
        }
        FrameRateControlUnit controlUnit = this.mControlUnit;
        if (controlUnit.getViewRoot() == null) {
            controlUnit.setViewRoot(viewRoot);
            controlUnit.setThread();
        }
        if (!controlUnit.checkThread()) {
            OplusDebugUtil.e(TAG, "handleInFrameRequest: checkThread invalid");
            return;
        }
        OplusDebugUtil.debugI(TAG, "handleInFrameRequest: mTodoViewRequests " + this.mTodoViewRequests + ", mCachedViewRequest = " + this.mCachedViewRequest + ", timing " + OplusDebugUtil.timmingToString(timing));
        for (FrameRateRequest request : this.mTodoViewRequests) {
            if (!request.hasBindWithSC()) {
                request.setSurfaceControl(controlUnit.getViewRoot().getSurfaceControl(), this.mViewTransaction);
            }
        }
        this.mTodoViewRequests.clear();
        Iterator<Integer> iterator = this.mCachedViewRequest.keySet().iterator();
        int i = 0;
        controlUnit.mTargetFrameRate = 0;
        controlUnit.resetControlInfo();
        while (iterator.hasNext()) {
            int uniqueId = iterator.next().intValue();
            FrameRateRequest request2 = this.mCachedViewRequest.get(Integer.valueOf(uniqueId));
            if (request2 == null) {
                iterator.remove();
            } else {
                if (request2.mVelocity == -2) {
                    iterator.remove();
                }
                controlUnit.mergeFrameControlInfo(request2);
                controlUnit.mTakeEffectType = request2.mTypeItem.type;
            }
        }
        controlUnit.mControlInfo = controlUnit.generateControlInfo();
        if (controlUnit.mHasFocusChange) {
            OplusDebugUtil.i(TAG, "handleInFrameRequest: hit mHasFocusChange case");
            controlUnit.mControlInfo &= -2;
            if (controlUnit.mTargetFrameRate != 0) {
                i = 120;
            }
            controlUnit.mTargetFrameRate = i;
        }
        if (this.mCachedViewRequest.isEmpty()) {
            controlUnit.markInactive();
            if (this.mCachedWindowRequest.isEmpty()) {
                this.mHandler.removeCallbacks(this.mIdleRunnable);
            }
        } else {
            controlUnit.markActive();
        }
        if (controlUnit.isControlInfoUpdate()) {
            this.mControlUnit.mDrawViewRoot = timing == 1 ? viewRoot : null;
            if (setFrameRateInternalForView(controlUnit, timing)) {
                sendIdle();
            }
            this.mControlUnit.mDrawViewRoot = null;
            controlUnit.updatePreviousInfo();
        }
        if (this.mCachedViewRequest.isEmpty()) {
            controlUnit.resetControlUnitInfo();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendIdle() {
        if (this.mHandler != null) {
            if (this.mCachedWindowRequest.isEmpty() && this.mCachedViewRequest.isEmpty()) {
                this.mHandler.removeCallbacks(this.mIdleRunnable);
            } else {
                this.mHandler.removeCallbacks(this.mIdleRunnable);
                this.mHandler.postDelayed(this.mIdleRunnable, 3000L);
            }
        }
    }

    private void updateFrameStableCount() {
        ensureLegacyControllerValid();
        if (this.mDynamicFrameRateController.isHighCapability()) {
            this.mMaintainCount++;
        }
    }

    private boolean isFrameStable(int previousFrameRate, int targetFrameRate) {
        boolean ret = true;
        ensureLegacyControllerValid();
        if (this.mDynamicFrameRateController.isHighCapability()) {
            if (this.mMaintainCount < this.mStableFrameCount && ((previousFrameRate != 0 || targetFrameRate != 120) && targetFrameRate != 0)) {
                ret = false;
            }
            if (ret) {
                this.mMaintainCount = 0;
            }
            if (OplusDebugUtil.DEBUG) {
                OplusDebugUtil.d(TAG, "isFrameStable:   previousFrameRate = " + previousFrameRate + " targetFrameRate = " + targetFrameRate + " maintain count = " + this.mMaintainCount + " ret = " + ret);
            }
        }
        return ret;
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    public void dump(PrintWriter pw, String prefix) {
        pw.println("DynamicFrameRateManagerImpl # ");
        for (Map.Entry<Integer, OplusDynamicFrameRateConfig.TypeItem> entry : this.mTypeMap.entrySet()) {
            Integer key = entry.getKey();
            OplusDynamicFrameRateConfig.TypeItem value = entry.getValue();
            pw.println("Key: " + key + ", Value: " + value);
        }
        this.mADFRHistory.dump(pw, prefix);
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    public void initDynamicFrameRateConfig(ApplicationInfo appInfo, Context context) {
        OplusDynamicFrameRateConfig.PackageItem packageItem;
        IApplicationInfoExt appInfoExt = appInfo == null ? null : appInfo.mApplicationInfoExt;
        if (appInfoExt == null || (packageItem = appInfoExt.getDynamicFrameRateConfig()) == null) {
            return;
        }
        for (OplusDynamicFrameRateConfig.TypeItem item : packageItem.mTypeItems) {
            this.mTypeMap.put(Integer.valueOf(item.type), item);
            if (item.enableActivitiyList != null && !item.enableActivitiyList.isEmpty()) {
                item.enableActivities = new HashSet(Arrays.asList(item.enableActivitiyList.split("\\|")));
            }
        }
    }

    @Override // com.oplus.dynamicframerate.IDynamicFrameRateManager
    public void updateSystemFrameRateConfig(OplusDynamicFrameRateConfig.PackageItem packageItem) {
        OplusDebugUtil.d(TAG, "updateSystemFrameRateConfig: " + packageItem);
        if (packageItem == null) {
            return;
        }
        this.mTypeMap.clear();
        for (OplusDynamicFrameRateConfig.TypeItem item : packageItem.mTypeItems) {
            this.mTypeMap.put(Integer.valueOf(item.type), item);
            if (item.enableActivitiyList != null && !item.enableActivitiyList.isEmpty()) {
                item.enableActivities = new HashSet(Arrays.asList(item.enableActivitiyList.split("\\|")));
            }
        }
        LP_SUPPORT = OplusFeatureConfigManager.getInstance().hasFeature(OplusFeatures.ReadonlyFeature.OPLUS_FEATURE_DISPLAY_ADFR_V32_LP);
        HP_SUPPORT = OplusFeatureConfigManager.getInstance().hasFeature(OplusFeatures.ReadonlyFeature.OPLUS_FEATURE_DISPLAY_ADFR_V32_HP);
    }
}
