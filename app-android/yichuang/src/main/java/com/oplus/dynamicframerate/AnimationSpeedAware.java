package com.oplus.dynamicframerate;

import android.os.Looper;
import android.view.InputEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.animation.AnimationUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AnimationSpeedAware implements IAnimationSpeedAware {
    private static final int ANIMATION_SPEED_RATE_DENOMINATOR = 10;
    private static final int FLING_MIN_VELOCITY = 100;
    private static final int RAPID_DECREASE_GAP = 80;
    private static final int SECOND_OF_MS = 1000;
    private static final String STRING_STATE_FLING_ANIMATION = "STATE_FLING_ANIMATION";
    private static final String STRING_STATE_IDLE = "STATE_IDLE";
    private static final String STRING_STATE_SCROLL_ANIMATION = "STATE_SCROLL_ANIMATION";
    private UserActionStats mUserActionStats;
    private static final String TAG = AnimationSpeedAware.class.getSimpleName();
    private static final int RAPID_DECREASE_VELOCITY = FRTCConfigManager.LEVEL_THRESHOLD_LIST[2][1];
    private boolean mIsHighCapacity = false;
    private InputEventInfo mInputEventInfo = new InputEventInfo();
    private TypedAnimationInfo mOffInputScrollTypedInfo = new FlingTypedAnimationInfo(this.mInputEventInfo);
    private FlingTypedAnimationInfo mFlingTypedInfo = new FlingTypedAnimationInfo(this.mInputEventInfo);

    public AnimationSpeedAware() {
        if (OplusDebugUtil.DEBUG_USERACTIONSTATS) {
            this.mUserActionStats = new UserActionStats();
        }
    }

    public static String getStateString(int state) {
        switch (state) {
            case 0:
                return STRING_STATE_IDLE;
            case 1:
            default:
                return "";
            case 2:
                return STRING_STATE_SCROLL_ANIMATION;
            case 3:
                return STRING_STATE_FLING_ANIMATION;
        }
    }

    public static boolean isDynamicFramerateState(int state) {
        return state != 0;
    }

    @Override // com.oplus.dynamicframerate.IAnimationSpeedAware
    public void onFlingStart(int duration, int velocity, int position) {
        if (!isInMainThread()) {
            return;
        }
        this.mFlingTypedInfo.onFlingStart(duration, velocity, position);
    }

    @Override // com.oplus.dynamicframerate.IAnimationSpeedAware
    public void onFlingPositionUpdate(int velocity, int position) {
        if (!isInMainThread()) {
            return;
        }
        this.mFlingTypedInfo.onFlingPositionUpdate(velocity, position);
    }

    @Override // com.oplus.dynamicframerate.IAnimationSpeedAware
    public void onFlingStateUpdate(int state) {
        if (!isInMainThread()) {
            return;
        }
        this.mFlingTypedInfo.onFlingStateUpdate(state);
    }

    @Override // com.oplus.dynamicframerate.IAnimationSpeedAware
    public void onFlingFinish() {
        if (!isInMainThread()) {
            return;
        }
        this.mFlingTypedInfo.onFlingFinish();
    }

    @Override // com.oplus.dynamicframerate.IAnimationSpeedAware
    public void onScrollChanged(int l, int t, int oldl, int oldt) {
        if (!isInMainThread()) {
            return;
        }
        this.mFlingTypedInfo.onScrollChanged(l, t, oldl, oldt);
    }

    @Override // com.oplus.dynamicframerate.IAnimationSpeedAware
    public void onStartScroll(int x, int y) {
        isInMainThread();
    }

    @Override // com.oplus.dynamicframerate.IAnimationSpeedAware
    public void onFinishScroll() {
        isInMainThread();
    }

    @Override // com.oplus.dynamicframerate.IAnimationSpeedAware
    public void onDeliverInputEvent(InputEvent event) {
        if (event instanceof KeyEvent) {
            OplusDebugUtil.i(TAG, "onDeliverInputEvent: key event");
            this.mInputEventInfo.mUpdated = true;
        }
        if (event instanceof MotionEvent) {
            handleMotionEvent((MotionEvent) event);
        }
    }

    public String toString() {
        return "AnimationSpeedAware{" + Integer.toHexString(System.identityHashCode(this)) + "}";
    }

    @Override // com.oplus.dynamicframerate.IAnimationSpeedAware
    public void syncInfoTogether() {
        this.mFlingTypedInfo.syncInfoTogether();
        this.mInputEventInfo.reset();
    }

    @Override // com.oplus.dynamicframerate.IAnimationSpeedAware
    public void resetAnimationInfo() {
        if (this.mInputEventInfo.mIsMoving) {
            this.mInputEventInfo.resetAnimationInfo();
            OplusDebugUtil.w(TAG, "resetAnimationInfo: hit case for resetting input-idle state");
        }
        this.mInputEventInfo.mIsMultiPointer = false;
        this.mFlingTypedInfo.mState = 0;
        this.mOffInputScrollTypedInfo.mState = 0;
    }

    public FlingTypedAnimationInfo getFlingTypedAnimationInfo() {
        return this.mFlingTypedInfo;
    }

    public void setIsHighCapacity(boolean isHighCapacity) {
        this.mIsHighCapacity = isHighCapacity;
    }

    private void handleMotionEvent(MotionEvent ev) {
        InputEventInfo info = this.mInputEventInfo;
        info.mAction = ev.getActionMasked();
        boolean isLightDebugInfoOutput = false;
        switch (info.mAction) {
            case 0:
                isLightDebugInfoOutput = true;
                info.mIsMoving = true;
                break;
            case 1:
            case 3:
                isLightDebugInfoOutput = true;
                info.mIsMultiPointer = false;
                this.mInputEventInfo.resetAnimationInfo();
                break;
            case 2:
                info.mIsMoving = true;
                break;
        }
        if (ev.getPointerCount() > 1) {
            info.mIsMultiPointer = true;
        }
        info.mVelocityTracker.addMovement(ev);
        info.mVsyncTime = AnimationUtils.currentAnimationTimeMillis();
        info.mUpdated = true;
        if (OplusDebugUtil.DEBUG || isLightDebugInfoOutput) {
            OplusDebugUtil.i(TAG, "onEventHandled: info: " + info);
        }
        if (OplusDebugUtil.DEBUG) {
            OplusDebugUtil.trace("onEventHandled: info: " + info);
        }
    }

    private boolean isInMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public abstract class BaseInfo {
        boolean mUpdated;
        long mVsyncTime;

        abstract void reset();

        public BaseInfo() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class ScrollAnimationInfo extends BaseInfo {
        int mVelocity;
        int mXOffset;
        int mYOffset;

        ScrollAnimationInfo() {
            super();
        }

        @Override // com.oplus.dynamicframerate.AnimationSpeedAware.BaseInfo
        public void reset() {
            this.mUpdated = false;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(ScrollAnimationInfo.class.getSimpleName());
            sb.append(": mXOffset = ").append(this.mXOffset).append(", mYOffset = ").append(this.mYOffset).append(", mVelocity = ").append(this.mVelocity).append(", mVsyncTime = ").append(this.mVsyncTime).append(", mUpdated = ").append(this.mUpdated);
            return sb.toString();
        }

        public int chooseVelocity(int yVelocity, int xVelocity) {
            if (Math.abs(this.mXOffset) > Math.abs(this.mYOffset)) {
                return Math.abs(xVelocity);
            }
            return Math.abs(yVelocity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class InputEventInfo extends BaseInfo {
        int mAction;
        boolean mAvoidRapidDecrease;
        boolean mHasClearVelocityTracker;
        boolean mHasComputeVelocity;
        boolean mIsMoving;
        boolean mIsMultiPointer;
        int mVelocity;
        VelocityTracker mVelocityTracker;
        int mX;
        int mY;

        InputEventInfo() {
            super();
            this.mVelocityTracker = VelocityTracker.obtain();
        }

        @Override // com.oplus.dynamicframerate.AnimationSpeedAware.BaseInfo
        public void reset() {
            this.mX = 0;
            this.mY = 0;
            this.mAction = -1;
            this.mUpdated = false;
            this.mHasComputeVelocity = false;
            this.mHasClearVelocityTracker = false;
        }

        public void resetAnimationInfo() {
            this.mIsMoving = false;
            this.mAvoidRapidDecrease = false;
            this.mVelocity = 0;
        }

        public void clearVelocityTracker() {
            if (!this.mHasClearVelocityTracker) {
                this.mVelocityTracker.clear();
                this.mHasClearVelocityTracker = true;
            }
        }

        public float getXVelocity() {
            if (this.mIsMultiPointer) {
                return 10000.0f;
            }
            return AnimationSpeedAware.this.mInputEventInfo.mVelocityTracker.getXVelocity();
        }

        public float getYVelocity() {
            if (this.mIsMultiPointer) {
                return 10000.0f;
            }
            return AnimationSpeedAware.this.mInputEventInfo.mVelocityTracker.getYVelocity();
        }

        public void computeCurrentVelocity(int unit) {
            if (!this.mHasComputeVelocity) {
                this.mHasComputeVelocity = true;
                this.mVelocityTracker.computeCurrentVelocity(unit);
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(InputEventInfo.class.getSimpleName());
            sb.append(": mX = ").append(this.mX).append(", mY = ").append(this.mY).append(", mAction = ").append(this.mAction).append(", xVelocity = ").append(this.mVelocityTracker.getXVelocity()).append(", yVelocity = ").append(this.mVelocityTracker.getYVelocity()).append(", mIsMultiPointer = ").append(this.mIsMultiPointer).append(", mVsyncTime = ").append(this.mVsyncTime).append(", mIsMoving = ").append(this.mIsMoving).append(", mUpdated = ").append(this.mUpdated);
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class FlingAnimationInfo extends BaseInfo {
        static final int BALLISTIC = 2;
        static final int CUBIC = 1;
        static final int SPLINE = 0;
        int mDuration;
        boolean mFinished;
        int mInitVelocity;
        boolean mIsSplineState;
        int mPosition;
        int mStartCount;
        boolean mStarted;
        int mState;
        int mVelocity;

        FlingAnimationInfo() {
            super();
        }

        @Override // com.oplus.dynamicframerate.AnimationSpeedAware.BaseInfo
        public void reset() {
            this.mUpdated = false;
            this.mFinished = false;
            this.mStarted = false;
            this.mStartCount = 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(FlingAnimationInfo.class.getSimpleName());
            sb.append(": mDuration = ").append(this.mDuration).append(", mVelocity = ").append(this.mVelocity).append(", mInitVelocity = ").append(this.mInitVelocity).append(", mPosition = ").append(this.mPosition).append(", mState = ").append(this.mState).append(", mStartCount = ").append(this.mStartCount).append(", mFinished = ").append(this.mFinished).append(", mStarted = ").append(this.mStarted).append(", mIsSplineState = ").append(this.mIsSplineState).append(", mVsyncTime = ").append(this.mVsyncTime).append(", mUpdated = ").append(this.mUpdated);
            return sb.toString();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class AnimationInfo {
        public int state;
        public int mScrollVelocity = -2;
        public Object mScrollObj = new Object();
        public int mFlingVelocity = -2;
        public Object mFlingObj = new Object();
        public boolean mIsAbortByInput = false;
        public boolean mIsInputEventUpdate = true;
        public int mVelocity = -2;

        public AnimationInfo() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(AnimationInfo.class.getSimpleName());
            sb.append(": mVelocity = ").append(this.mVelocity).append(", state = ").append(AnimationSpeedAware.getStateString(this.state)).append(", mScrollVelocity = ").append(this.mScrollVelocity).append(", mFlingVelocity = ").append(this.mFlingVelocity);
            return sb.toString();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public abstract class TypedAnimationInfo {
        AnimationInfo mAnimationInfo;
        FlingAnimationInfo mFlingAnimationInfo;
        InputEventInfo mInputEventInfo;
        ScrollAnimationInfo mScrollAnimationInfo;
        int mState;

        public TypedAnimationInfo() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public class FlingTypedAnimationInfo extends TypedAnimationInfo {
        public FlingTypedAnimationInfo(InputEventInfo inputEventInfo) {
            super();
            this.mInputEventInfo = inputEventInfo;
            this.mFlingAnimationInfo = new FlingAnimationInfo();
            this.mScrollAnimationInfo = new ScrollAnimationInfo();
            this.mAnimationInfo = new AnimationInfo();
        }

        public AnimationInfo getAnimationInfo() {
            return this.mAnimationInfo;
        }

        public void onFlingStart(int duration, int velocity, int position) {
            long newVsyncTime = AnimationUtils.currentAnimationTimeMillis();
            int newVelocity = Math.abs(velocity);
            FlingAnimationInfo info = this.mFlingAnimationInfo;
            if (newVsyncTime == info.mVsyncTime || info.mUpdated) {
                info.mVsyncTime = newVsyncTime;
                info.mInitVelocity = Math.max(newVelocity, info.mInitVelocity);
                info.mPosition = position;
            } else {
                info.mDuration = duration;
                info.mInitVelocity = newVelocity;
                info.mUpdated = true;
                info.mVsyncTime = newVsyncTime;
                info.mPosition = position;
            }
            onFlingStateUpdate(0);
            info.mStarted = true;
            info.mFinished = false;
            info.mStartCount++;
            OplusDebugUtil.i(AnimationSpeedAware.TAG, "onFlingStart: animation info: " + info);
            if (OplusDebugUtil.DEBUG) {
                OplusDebugUtil.trace("onFlingStart: animation info: " + info);
            }
        }

        public void onFlingPositionUpdate(int velocity, int position) {
            FlingAnimationInfo info = this.mFlingAnimationInfo;
            int newVel = Math.abs(velocity);
            if (info.mUpdated) {
                newVel = Math.max(newVel, info.mVelocity);
            }
            info.mVelocity = newVel;
            info.mPosition = position;
            info.mUpdated = true;
            if (OplusDebugUtil.DEBUG) {
                OplusDebugUtil.trace("onFlingPositionUpdate: animation info: " + info);
                OplusDebugUtil.d(AnimationSpeedAware.TAG, "onFlingPositionUpdate: animation info: " + info);
            }
        }

        public void onFlingStateUpdate(int state) {
            FlingAnimationInfo info = this.mFlingAnimationInfo;
            info.mState = state;
            info.mUpdated = true;
            info.mIsSplineState = state == 0;
            if (OplusDebugUtil.DEBUG) {
                OplusDebugUtil.trace("onFlingStateUpdate: animation info: " + info);
                OplusDebugUtil.d(AnimationSpeedAware.TAG, "onFlingStateUpdate: animation info: " + info);
            }
        }

        public void onFlingFinish() {
            FlingAnimationInfo info = this.mFlingAnimationInfo;
            info.mFinished = true;
            info.mUpdated = true;
            info.mStartCount--;
            if (OplusDebugUtil.DEBUG) {
                OplusDebugUtil.trace("onFlingFinish: animation info: " + info);
                OplusDebugUtil.d(AnimationSpeedAware.TAG, "onFlingFinish: animation info: " + info);
            }
        }

        public void onScrollChanged(int l, int t, int oldl, int oldt) {
            this.mScrollAnimationInfo.mUpdated = true;
            this.mScrollAnimationInfo.mXOffset = l - oldl;
            this.mScrollAnimationInfo.mYOffset = t - oldt;
            if (OplusDebugUtil.DEBUG) {
                OplusDebugUtil.trace("onScrollChanged: left from " + oldl + " to " + l + ", offset = " + (l - oldl) + ", top from " + oldt + " to " + t + ", offset = " + (t - oldt));
                OplusDebugUtil.d(AnimationSpeedAware.TAG, "onScrollChanged: left from " + oldl + " to " + l + ", offset = " + (l - oldl) + ", top from " + oldt + " to " + t + ", offset = " + (t - oldt));
            }
        }

        public void syncInfoTogether() {
            int previousState = this.mState;
            switch (this.mState) {
                case 0:
                    handleIdleState();
                    updateAnimationInfoFromIdle();
                    break;
                case 2:
                    handleScrollAnimationState();
                    updateAnimationInfoFromScroll();
                    break;
                case 3:
                    handleFlingAnimationState();
                    updateAnimationInfoFromFling();
                    break;
            }
            this.mAnimationInfo.state = this.mState;
            this.mAnimationInfo.mIsInputEventUpdate = this.mInputEventInfo.mUpdated;
            userActionState(previousState);
            if (!OplusDebugUtil.DEBUG && previousState != this.mState) {
                OplusDebugUtil.i(AnimationSpeedAware.TAG, "syncInfoTogether: from " + AnimationSpeedAware.getStateString(previousState) + " to " + AnimationSpeedAware.getStateString(this.mState));
            }
            if (OplusDebugUtil.DEBUG && (this.mFlingAnimationInfo.mUpdated || this.mInputEventInfo.mUpdated || this.mScrollAnimationInfo.mUpdated)) {
                OplusDebugUtil.trace("syncInfoTogether: from " + AnimationSpeedAware.getStateString(previousState) + " to " + AnimationSpeedAware.getStateString(this.mState) + "\n\t" + this.mFlingAnimationInfo + "\n\t" + this.mInputEventInfo + "\n\t" + this.mScrollAnimationInfo + "\n\t" + this.mAnimationInfo);
                OplusDebugUtil.d(AnimationSpeedAware.TAG, "syncInfoTogether: from " + AnimationSpeedAware.getStateString(previousState) + " to " + AnimationSpeedAware.getStateString(this.mState) + "\n\t" + this.mFlingAnimationInfo + "\n\t" + this.mInputEventInfo + "\n\t" + this.mScrollAnimationInfo + "\n\t" + this.mAnimationInfo);
            }
            resetAllInfo();
        }

        private void userActionState(int previousState) {
            if (OplusDebugUtil.DEBUG_USERACTIONSTATS) {
                AnimationSpeedAware.this.mUserActionStats.mFramesCount++;
                int i = AnimationSpeedAware.this.mUserActionStats.mFramesCount;
                UserActionStats unused = AnimationSpeedAware.this.mUserActionStats;
                boolean isNeedUpdate = i % UserActionStats.PRINT_FRAMES_INTERVAL == 0;
                if (isNeedUpdate || previousState != this.mState) {
                    AnimationSpeedAware.this.mUserActionStats.mCurFrameTimeMs = AnimationUtils.currentAnimationTimeMillis();
                    long durFrametime = AnimationSpeedAware.this.mUserActionStats.mCurFrameTimeMs - AnimationSpeedAware.this.mUserActionStats.mPrevFrameTimeMs;
                    long[] jArr = AnimationSpeedAware.this.mUserActionStats.mAllStateDurTimeStatsMs;
                    jArr[previousState] = jArr[previousState] + durFrametime;
                    AnimationSpeedAware.this.mUserActionStats.mPrevFrameTimeMs = AnimationSpeedAware.this.mUserActionStats.mCurFrameTimeMs;
                }
                int velocityStats = this.mAnimationInfo.mVelocity;
                int pkgIndex = AnimationSpeedAware.this.mUserActionStats.mPkgIndex;
                if (pkgIndex >= 0) {
                    AnimationSpeedAware.this.mUserActionStats.changeVecStats(velocityStats, this.mState, pkgIndex);
                }
            }
        }

        private void handleIdleState() {
            if (this.mScrollAnimationInfo.mUpdated && this.mInputEventInfo.mUpdated && this.mInputEventInfo.mIsMoving) {
                commonScrollAnimationInfoHandle();
                return;
            }
            boolean toFling = false;
            if (this.mFlingAnimationInfo.mUpdated) {
                if (this.mFlingAnimationInfo.mStarted) {
                    this.mState = 3;
                    toFling = true;
                    this.mAnimationInfo.mVelocity = this.mFlingAnimationInfo.mInitVelocity;
                }
                commonFlingAnimationInfoHandle();
            }
            if ((this.mInputEventInfo.mUpdated || this.mInputEventInfo.mIsMoving) && !toFling) {
                commonOtherInputEventHandle();
            }
        }

        private void handleScrollAnimationState() {
            if (this.mInputEventInfo.mUpdated && this.mInputEventInfo.mIsMoving) {
                commonScrollAnimationInfoHandle();
                return;
            }
            boolean isFlingStart = false;
            if (this.mFlingAnimationInfo.mUpdated) {
                if (this.mFlingAnimationInfo.mStarted) {
                    this.mState = 3;
                    this.mAnimationInfo.mVelocity = this.mFlingAnimationInfo.mInitVelocity;
                    isFlingStart = true;
                }
                commonFlingAnimationInfoHandle();
            }
            if (this.mInputEventInfo.mUpdated || this.mInputEventInfo.mIsMoving) {
                if (!isFlingStart || this.mInputEventInfo.mAction != 1) {
                    commonOtherInputEventHandle();
                }
            }
        }

        private void handleFlingAnimationState() {
            if (this.mScrollAnimationInfo.mUpdated && this.mInputEventInfo.mUpdated && this.mInputEventInfo.mIsMoving) {
                commonScrollAnimationInfoHandle();
                return;
            }
            if (this.mFlingAnimationInfo.mUpdated) {
                if (this.mFlingAnimationInfo.mStarted) {
                    this.mAnimationInfo.mVelocity = this.mFlingAnimationInfo.mInitVelocity;
                } else {
                    this.mAnimationInfo.mVelocity = this.mFlingAnimationInfo.mVelocity;
                }
                commonFlingAnimationInfoHandle();
            }
            if (this.mInputEventInfo.mUpdated || this.mInputEventInfo.mIsMoving) {
                commonOtherInputEventHandle();
                this.mAnimationInfo.mIsAbortByInput = true;
            }
        }

        private void commonFlingAnimationInfoHandle() {
            if (!this.mFlingAnimationInfo.mIsSplineState) {
                if (this.mState == 3) {
                    OplusDebugUtil.i(AnimationSpeedAware.TAG, "commonFlingAnimationInfoHandle: mIsSplineState = false, from STATE_FLING to STATE_IDLE");
                }
                this.mState = 0;
            }
            if (this.mFlingAnimationInfo.mFinished && this.mFlingAnimationInfo.mStartCount <= 0 && this.mFlingAnimationInfo.mVelocity < 100) {
                if (this.mState == 3) {
                    OplusDebugUtil.i(AnimationSpeedAware.TAG, "commonFlingAnimationInfoHandle: fling finished & velocity < FLING_MIN_VELOCITY, from STATE_FLING to STATE_IDLE");
                }
                this.mState = 0;
            }
        }

        private void commonScrollAnimationInfoHandle() {
            this.mState = 2;
            this.mInputEventInfo.computeCurrentVelocity(1000);
            float xVelocity = this.mInputEventInfo.getXVelocity();
            float yVelocity = this.mInputEventInfo.getYVelocity();
            int currentVelocity = (this.mScrollAnimationInfo.chooseVelocity(Math.round(yVelocity), Math.round(xVelocity)) * FRTCConfigManager.SCROLL_ANIMATION_SPEED_RATE) / 10;
            if (AnimationSpeedAware.this.mIsHighCapacity) {
                this.mScrollAnimationInfo.mVelocity = getHighCapacityScrollVelocity(currentVelocity);
            } else {
                this.mScrollAnimationInfo.mVelocity = currentVelocity;
            }
            this.mAnimationInfo.mVelocity = this.mScrollAnimationInfo.mVelocity;
            this.mFlingAnimationInfo.mIsSplineState = true;
        }

        private void commonOtherInputEventHandle() {
            this.mState = 0;
            checkInputEventInfo(this.mInputEventInfo);
        }

        private int getHighCapacityScrollVelocity(int currentVelocity) {
            int lastVelocity = this.mInputEventInfo.mVelocity;
            if (currentVelocity < AnimationSpeedAware.RAPID_DECREASE_VELOCITY && lastVelocity - currentVelocity > 80 && !this.mInputEventInfo.mAvoidRapidDecrease) {
                this.mInputEventInfo.mAvoidRapidDecrease = true;
            }
            if (this.mInputEventInfo.mAvoidRapidDecrease) {
                this.mInputEventInfo.mVelocity = lastVelocity;
                if (currentVelocity > AnimationSpeedAware.RAPID_DECREASE_VELOCITY) {
                    this.mInputEventInfo.mAvoidRapidDecrease = false;
                    this.mInputEventInfo.mVelocity = currentVelocity;
                }
            } else {
                this.mInputEventInfo.mVelocity = currentVelocity;
            }
            return this.mInputEventInfo.mVelocity;
        }

        private void checkInputEventInfo(InputEventInfo info) {
            switch (info.mAction) {
                case 1:
                case 3:
                    info.clearVelocityTracker();
                    return;
                case 2:
                default:
                    return;
            }
        }

        private void resetAllInfo() {
            this.mFlingAnimationInfo.reset();
            this.mScrollAnimationInfo.reset();
        }

        private void updateAnimationInfoFromIdle() {
            if (this.mState == 3) {
                this.mAnimationInfo.mFlingVelocity = -1;
            } else if (this.mState == 2) {
                this.mAnimationInfo.mScrollVelocity = -1;
            }
        }

        private void updateAnimationInfoFromScroll() {
            this.mAnimationInfo.mScrollVelocity = -2;
            if (this.mState == 3) {
                this.mAnimationInfo.mFlingVelocity = -1;
            } else if (this.mState == 2) {
                this.mAnimationInfo.mScrollVelocity = this.mAnimationInfo.mVelocity;
            }
        }

        private void updateAnimationInfoFromFling() {
            this.mAnimationInfo.mFlingVelocity = -2;
            if (this.mState == 3) {
                this.mAnimationInfo.mFlingVelocity = this.mAnimationInfo.mVelocity;
            } else if (this.mState == 2) {
                this.mAnimationInfo.mScrollVelocity = -1;
            }
        }
    }
}
