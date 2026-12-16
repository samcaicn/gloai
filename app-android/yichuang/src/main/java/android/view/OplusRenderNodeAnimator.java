package android.view;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.RenderNode;
import android.graphics.animation.RenderNodeAnimator;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import com.android.internal.util.VirtualRefBasePtr;
import com.oplus.view.OplusRenderNodeAnimator;
import dalvik.annotation.optimization.CriticalNative;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusRenderNodeAnimator extends Animator implements RenderNodeAnimator.ViewListener {
    protected static final int STATE_DELAYED = 1;
    protected static final int STATE_FINISHED = 3;
    protected static final int STATE_PREPARE = 0;
    protected static final int STATE_RUNNING = 2;
    protected static ThreadLocal<DelayedAnimationHelper> sAnimationHelper = new ThreadLocal<>();
    protected float mFinalValue;
    protected Handler mHandler;
    protected VirtualRefBasePtr mNativePtr;
    private List<Runnable> mPendingActions;
    protected int mRenderProperty;
    protected long mStartDelay;
    private long mStartTime;
    protected int mState;
    protected RenderNode mTarget;
    protected boolean mUiThreadHandlesDelay;
    protected long mUnscaledStartDelay;
    private RenderNodeAnimator.ViewListener mViewListener;
    protected View mViewTarget;
    protected boolean mWaitingAttach;

    private static native void nAddAnimator(long j, long j2);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native long nCreateAnimator(int i, float f);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native long nCreateOplusClipAnimator(OplusRenderNodeAnimator.SpringProperty springProperty, OplusRenderNodeAnimator.SpringProperty springProperty2, OplusRenderNodeAnimator.SpringProperty springProperty3);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native long nCreateOplusClipAnimatorA(OplusRenderNodeAnimator.SpringProperty springProperty, OplusRenderNodeAnimator.SpringProperty springProperty2, float f);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native long nCreateOplusClipAnimatorRA(OplusRenderNodeAnimator.SpringProperty springProperty, float f, float f2);

    private static native long nCreateOplusRenderPropertyAnimator(int i, float f, float f2, float f3);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native long nCreateSurfaceAnimator(long j, List<OplusRenderNodeAnimator.SurfaceProperty> list);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native long nCreateValueAnimator();

    private static native void nEnd(long j);

    protected static native long nGetDuration(long j);

    private static native float nGetFinalPosition(long j);

    private static native float nGetMaxValue(long j);

    private static native float nGetMinValue(long j);

    private static native float nGetMinimumVisibleChange(long j);

    @CriticalNative
    public static native boolean nOffsetLeftAndRight(long j, int i);

    @CriticalNative
    public static native boolean nOffsetTopAndBottom(long j, int i);

    @CriticalNative
    public static native boolean nResetPivot(long j);

    private static native void nReverse(long j);

    private static native void nSetAllowRunningAsync(long j, boolean z);

    @CriticalNative
    public static native boolean nSetAlpha(long j, float f);

    @CriticalNative
    public static native boolean nSetBackdropRenderEffect(long j, long j2);

    @CriticalNative
    public static native boolean nSetBackgroundRenderEffect(long j, long j2);

    @CriticalNative
    public static native boolean nSetBottom(long j, int i);

    @CriticalNative
    public static native boolean nSetClipBounds(long j, int i, int i2, int i3, int i4);

    @CriticalNative
    public static native boolean nSetClipBoundsEmpty(long j);

    @CriticalNative
    public static native boolean nSetClipToBounds(long j, boolean z);

    @CriticalNative
    public static native boolean nSetClipToOutline(long j, boolean z);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nSetDuration(long j, long j2);

    @CriticalNative
    public static native boolean nSetElevation(long j, float f);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nSetInterpolator(long j, long j2);

    @CriticalNative
    public static native boolean nSetLeft(long j, int i);

    @CriticalNative
    public static native boolean nSetLeftTopRightBottom(long j, int i, int i2, int i3, int i4);

    private static native void nSetListener(long j, OplusRenderNodeAnimator oplusRenderNodeAnimator);

    private static native void nSetMaxValue(long j, float f);

    private static native void nSetMinValue(long j, float f);

    private static native void nSetMinimumVisibleChange(long j, float f);

    @CriticalNative
    public static native boolean nSetOutlineEmpty(long j);

    @CriticalNative
    public static native boolean nSetOutlineNone(long j);

    @CriticalNative
    public static native boolean nSetOutlineRoundRect(long j, int i, int i2, int i3, int i4, float f, float f2);

    @CriticalNative
    public static native boolean nSetOutlineSmoothRoundRect(long j, int i, int i2, int i3, int i4, float f, float f2, boolean z, float f3);

    @CriticalNative
    public static native boolean nSetPivotX(long j, float f);

    @CriticalNative
    public static native boolean nSetPivotY(long j, float f);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nSetQueue(long j, long j2);

    @CriticalNative
    public static native boolean nSetRenderEffect(long j, long j2);

    @CriticalNative
    public static native boolean nSetRevealClip(long j, boolean z, float f, float f2, float f3);

    @CriticalNative
    public static native boolean nSetRight(long j, int i);

    @CriticalNative
    public static native boolean nSetRotation(long j, float f);

    @CriticalNative
    public static native boolean nSetRotationX(long j, float f);

    @CriticalNative
    public static native boolean nSetRotationY(long j, float f);

    @CriticalNative
    public static native boolean nSetScaleX(long j, float f);

    @CriticalNative
    public static native boolean nSetScaleY(long j, float f);

    @CriticalNative
    public static native boolean nSetSpotShadowColor(long j, int i);

    /* JADX INFO: Access modifiers changed from: protected */
    public static native void nSetStartDelay(long j, long j2);

    private static native void nSetStartValue(long j, float f);

    private static native void nSetStartVelocity(long j, float f);

    @CriticalNative
    public static native boolean nSetTop(long j, int i);

    @CriticalNative
    public static native boolean nSetTranslationX(long j, float f);

    @CriticalNative
    public static native boolean nSetTranslationY(long j, float f);

    @CriticalNative
    public static native boolean nSetTranslationZ(long j, float f);

    private static native void nStart(long j);

    public OplusRenderNodeAnimator(int property, OplusRenderNodeAnimator.SpringProperty springPro) {
        this.mState = 0;
        this.mStartDelay = 0L;
        this.mUnscaledStartDelay = 0L;
        this.mRenderProperty = -1;
        this.mWaitingAttach = false;
        this.mPendingActions = new ArrayList();
        checkFinalPosition(springPro);
        this.mRenderProperty = property;
        this.mFinalValue = springPro.getFinalPosition();
        this.mUiThreadHandlesDelay = true;
        init(nCreateOplusRenderPropertyAnimator(property, springPro.getFinalPosition(), springPro.getStiffness(), springPro.getDampingRatio()));
        initSpringProperty(springPro);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public OplusRenderNodeAnimator(long ptr) {
        this.mState = 0;
        this.mStartDelay = 0L;
        this.mUnscaledStartDelay = 0L;
        this.mRenderProperty = -1;
        this.mWaitingAttach = false;
        this.mPendingActions = new ArrayList();
        this.mNativePtr = new VirtualRefBasePtr(ptr);
        this.mUiThreadHandlesDelay = true;
    }

    private void init(long ptr) {
        this.mNativePtr = new VirtualRefBasePtr(ptr);
    }

    private void initSpringProperty(OplusRenderNodeAnimator.SpringProperty springPro) {
        if (springPro.getStartValue() != 0.0f) {
            nSetStartValue(this.mNativePtr.get(), springPro.getStartValue());
        }
        if (springPro.getStartVelocity() != 0.0f) {
            nSetStartVelocity(this.mNativePtr.get(), springPro.getStartVelocity());
        }
        if (springPro.getMinimumVisibleChange() != 1.0f) {
            nSetMinimumVisibleChange(this.mNativePtr.get(), springPro.getMinimumVisibleChange());
        }
        if (springPro.getMaxValue() != Float.MAX_VALUE) {
            nSetMaxValue(this.mNativePtr.get(), springPro.getMaxValue());
        }
        if (springPro.getMinValue() != -3.4028235E38f) {
            nSetMinValue(this.mNativePtr.get(), springPro.getMinValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void checkMutable() {
        if (this.mState != 0) {
            throw new IllegalStateException("Animator has already started, cannot change it now!");
        }
        if (this.mNativePtr == null) {
            throw new IllegalStateException("Animator's target has been destroyed (trying to modify an animation after activity destroy?)");
        }
    }

    @Override // android.animation.Animator
    public void start() {
        if (this.mWaitingAttach) {
            runAfterAttached(new Runnable() { // from class: android.view.OplusRenderNodeAnimator$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    OplusRenderNodeAnimator.this.start();
                }
            });
            return;
        }
        if (this.mTarget == null) {
            throw new IllegalStateException("Missing target!");
        }
        if (this.mState != 0) {
            throw new IllegalStateException("Already started!");
        }
        this.mState = 1;
        if (this.mHandler == null) {
            this.mHandler = new Handler(true);
        }
        if (this.mNativePtr == null) {
            cancel();
        } else if (this.mStartDelay <= 0 || !this.mUiThreadHandlesDelay) {
            nSetStartDelay(this.mNativePtr.get(), this.mStartDelay);
            doStart();
        } else {
            getHelper().addDelayedAnimation(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void doStart() {
        if (this.mRenderProperty == 11 && this.mViewListener != null) {
            this.mViewListener.onAlphaAnimationStart(this.mFinalValue);
        }
        moveToRunningState();
        if (this.mViewListener != null) {
            this.mViewListener.invalidateParent(false);
        }
    }

    private void moveToRunningState() {
        this.mState = 2;
        if (this.mNativePtr != null) {
            nStart(this.mNativePtr.get());
        }
        notifyStartListeners();
    }

    private void notifyStartListeners() {
        ArrayList<Animator.AnimatorListener> listeners = cloneListeners();
        int numListeners = listeners == null ? 0 : listeners.size();
        for (int i = 0; i < numListeners; i++) {
            listeners.get(i).onAnimationStart(this);
        }
    }

    @Override // android.animation.Animator
    public void cancel() {
        if (this.mWaitingAttach) {
            runAfterAttached(new Runnable() { // from class: android.view.OplusRenderNodeAnimator$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    OplusRenderNodeAnimator.this.cancel();
                }
            });
            return;
        }
        if (this.mState != 0 && this.mState != 3) {
            if (this.mState == 1) {
                getHelper().removeDelayedAnimation(this);
                moveToRunningState();
            }
            ArrayList<Animator.AnimatorListener> listeners = cloneListeners();
            int numListeners = listeners == null ? 0 : listeners.size();
            for (int i = 0; i < numListeners; i++) {
                listeners.get(i).onAnimationCancel(this);
            }
            end();
        }
    }

    @Override // android.animation.Animator
    public void end() {
        if (this.mWaitingAttach) {
            runAfterAttached(new Runnable() { // from class: android.view.OplusRenderNodeAnimator$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    OplusRenderNodeAnimator.this.end();
                }
            });
            return;
        }
        if (this.mState != 3) {
            if (this.mState < 2) {
                getHelper().removeDelayedAnimation(this);
                doStart();
            }
            if (this.mNativePtr != null) {
                nEnd(this.mNativePtr.get());
                if (this.mViewListener != null) {
                    this.mViewListener.invalidateParent(false);
                    return;
                }
                return;
            }
            onFinished();
        }
    }

    @Override // android.animation.Animator
    public void pause() {
        throw new UnsupportedOperationException();
    }

    @Override // android.animation.Animator
    public void resume() {
        throw new UnsupportedOperationException();
    }

    public void setViewListener(RenderNodeAnimator.ViewListener listener) {
        this.mViewListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setTarget(RenderNode node) {
        checkMutable();
        if (this.mTarget != null) {
            throw new IllegalStateException("Target already set!");
        }
        nSetListener(this.mNativePtr.get(), this);
        this.mTarget = node;
        addAnimatorToRenderNode(node);
    }

    public void setTarget(View view) {
        this.mViewTarget = view;
        setViewListener(this);
        runAfterAttached(new Runnable() { // from class: android.view.OplusRenderNodeAnimator$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                OplusRenderNodeAnimator.this.lambda$setTarget$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setTarget$0() {
        setTarget(this.mViewTarget.mRenderNode);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void runAfterAttached(Runnable action) {
        this.mPendingActions.add(action);
        if (this.mViewTarget.isAttachedToWindow()) {
            execPendingActions();
        } else if (!this.mWaitingAttach) {
            this.mWaitingAttach = true;
            this.mViewTarget.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: android.view.OplusRenderNodeAnimator.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View v) {
                    OplusRenderNodeAnimator.this.execPendingActions();
                    OplusRenderNodeAnimator.this.mViewTarget.removeOnAttachStateChangeListener(this);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View v) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void execPendingActions() {
        this.mWaitingAttach = false;
        this.mPendingActions.forEach(new OplusRenderNodeAnimator$$ExternalSyntheticLambda3());
        this.mPendingActions.clear();
    }

    public View getViewTarget() {
        return this.mViewTarget;
    }

    @Override // android.animation.Animator
    public void setStartDelay(long startDelay) {
        checkMutable();
        if (startDelay < 0) {
            throw new IllegalArgumentException("startDelay must be positive; " + startDelay);
        }
        this.mUnscaledStartDelay = startDelay;
        this.mStartDelay = ValueAnimator.getDurationScale() * ((float) startDelay);
    }

    public void setStartValue(float startValue) {
        checkMutable();
        nSetStartValue(this.mNativePtr.get(), startValue);
    }

    @Override // android.animation.Animator
    public long getStartDelay() {
        return this.mUnscaledStartDelay;
    }

    @Override // android.animation.Animator
    public OplusRenderNodeAnimator setDuration(long duration) {
        throw new UnsupportedOperationException();
    }

    @Override // android.animation.Animator
    public long getDuration() {
        throw new UnsupportedOperationException();
    }

    @Override // android.animation.Animator
    public long getTotalDuration() {
        throw new UnsupportedOperationException();
    }

    @Override // android.animation.Animator
    public boolean isRunning() {
        return this.mState == 1 || this.mState == 2;
    }

    @Override // android.animation.Animator
    public boolean isStarted() {
        return this.mState != 0;
    }

    @Override // android.animation.Animator
    public void setInterpolator(TimeInterpolator interpolator) {
        throw new UnsupportedOperationException();
    }

    @Override // android.animation.Animator
    public TimeInterpolator getInterpolator() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onFinished() {
        if (this.mState == 0) {
            releaseNativePtr();
            return;
        }
        if (this.mState == 1) {
            getHelper().removeDelayedAnimation(this);
            notifyStartListeners();
        }
        this.mState = 3;
        ArrayList<Animator.AnimatorListener> listeners = cloneListeners();
        int numListeners = listeners == null ? 0 : listeners.size();
        for (int i = 0; i < numListeners; i++) {
            listeners.get(i).onAnimationEnd(this);
        }
        releaseNativePtr();
    }

    private void releaseNativePtr() {
        if (this.mNativePtr != null) {
            this.mNativePtr.release();
            this.mNativePtr = null;
        }
    }

    private ArrayList<Animator.AnimatorListener> cloneListeners() {
        ArrayList<Animator.AnimatorListener> listeners = getListeners();
        if (listeners != null) {
            return (ArrayList) listeners.clone();
        }
        return listeners;
    }

    public long getNativeAnimator() {
        return this.mNativePtr.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean processDelayed(long frameTimeMs) {
        if (this.mStartTime == 0) {
            this.mStartTime = frameTimeMs;
            return false;
        }
        if (frameTimeMs - this.mStartTime >= this.mStartDelay) {
            doStart();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static DelayedAnimationHelper getHelper() {
        DelayedAnimationHelper helper = sAnimationHelper.get();
        if (helper == null) {
            DelayedAnimationHelper helper2 = new DelayedAnimationHelper();
            sAnimationHelper.set(helper2);
            return helper2;
        }
        return helper;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class DelayedAnimationHelper implements Runnable {
        private boolean mCallbackScheduled;
        private ArrayList<OplusRenderNodeAnimator> mDelayedAnims = new ArrayList<>();
        private final Choreographer mChoreographer = Choreographer.getInstance();

        DelayedAnimationHelper() {
        }

        public void addDelayedAnimation(OplusRenderNodeAnimator animator) {
            this.mDelayedAnims.add(animator);
            scheduleCallback();
        }

        public void removeDelayedAnimation(OplusRenderNodeAnimator animator) {
            this.mDelayedAnims.remove(animator);
        }

        private void scheduleCallback() {
            if (!this.mCallbackScheduled) {
                this.mCallbackScheduled = true;
                this.mChoreographer.postCallback(1, this, null);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            long frameTimeMs = this.mChoreographer.getFrameTime();
            this.mCallbackScheduled = false;
            int end = 0;
            for (int i = 0; i < this.mDelayedAnims.size(); i++) {
                OplusRenderNodeAnimator animator = this.mDelayedAnims.get(i);
                if (!animator.processDelayed(frameTimeMs)) {
                    if (end != i) {
                        this.mDelayedAnims.set(end, animator);
                    }
                    end++;
                }
            }
            while (this.mDelayedAnims.size() > end) {
                this.mDelayedAnims.remove(this.mDelayedAnims.size() - 1);
            }
            if (this.mDelayedAnims.size() > 0) {
                scheduleCallback();
            }
        }
    }

    private static void callOnFinished(final OplusRenderNodeAnimator animator) {
        animator.onFinishedAsync();
        if (animator.mHandler != null) {
            Handler handler = animator.mHandler;
            Objects.requireNonNull(animator);
            handler.post(new Runnable() { // from class: android.view.OplusRenderNodeAnimator$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    OplusRenderNodeAnimator.this.onFinished();
                }
            });
        } else {
            Handler handler2 = new Handler(Looper.getMainLooper(), null, true);
            Objects.requireNonNull(animator);
            handler2.post(new Runnable() { // from class: android.view.OplusRenderNodeAnimator$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    OplusRenderNodeAnimator.this.onFinished();
                }
            });
        }
    }

    private static boolean callOnUpdated(OplusRenderNodeAnimator animator, long playTime, long frameNumber) {
        return animator.onUpdated(playTime, frameNumber);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onFinishedAsync() {
    }

    protected boolean onUpdated(long playTime, long frameNumber) {
        return true;
    }

    @Override // android.animation.Animator
    public Animator clone() {
        throw new IllegalStateException("Cannot clone this animator");
    }

    public void setAllowRunningAsynchronously(boolean mayRunAsync) {
        checkMutable();
        nSetAllowRunningAsync(this.mNativePtr.get(), true);
    }

    public void onAlphaAnimationStart(float finalAlpha) {
        this.mViewTarget.ensureTransformationInfo();
        this.mViewTarget.setAlphaInternal(finalAlpha);
    }

    public void invalidateParent(boolean forceRedraw) {
        this.mViewTarget.invalidateViewProperty(true, false);
    }

    private void addAnimatorToRenderNode(RenderNode renderNode) {
        nAddAnimator(renderNode.mNativeRenderNode, this.mNativePtr.get());
        this.mViewTarget.mAttachInfo.mViewRootImpl.registerAnimatingRenderNode(renderNode);
    }

    protected void checkNativeNull() {
        if (this.mNativePtr == null) {
            throw new IllegalStateException("Animator's target has been destroyed (trying to modify an animation after activity destroy?)");
        }
    }

    private void checkFinalPosition(OplusRenderNodeAnimator.SpringProperty springPro) {
        float finalPosition = springPro.getFinalPosition();
        if (finalPosition > springPro.getMaxValue()) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (finalPosition < springPro.getMinValue()) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    public void reverse() {
        try {
            checkNativeNull();
            nReverse(getNativeAnimator());
        } catch (IllegalStateException e) {
            Log.i("OplusRenderNodeAnimator", "Animator maybe stopped, please reverse while it running!");
        }
    }
}
