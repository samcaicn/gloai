package android.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.ConstantState;
import android.util.LongArray;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public abstract class Animator implements Cloneable {
    public static final long DURATION_INFINITE = -1;
    private static long sBackgroundPauseDelay = 1000;
    private AnimatorConstantState mConstantState;
    ArrayList<AnimatorListener> mListeners = null;
    ArrayList<AnimatorPauseListener> mPauseListeners = null;
    boolean mPaused = false;
    int mChangingConfigurations = 0;
    private AtomicReference<Object[]> mCachedList = new AtomicReference<>();
    boolean mStartListenersCalled = false;
    IAnimatorExt mExt = (IAnimatorExt) ExtLoader.type(IAnimatorExt.class).base(this).create();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface AnimatorPauseListener {
        void onAnimationPause(Animator animator);

        void onAnimationResume(Animator animator);
    }

    public abstract long getDuration();

    public abstract long getStartDelay();

    public abstract boolean isRunning();

    public abstract Animator setDuration(long j);

    public abstract void setInterpolator(TimeInterpolator timeInterpolator);

    public abstract void setStartDelay(long j);

    public static void setBackgroundPauseDelay(long value) {
        sBackgroundPauseDelay = value;
    }

    public static long getBackgroundPauseDelay() {
        return sBackgroundPauseDelay;
    }

    public static void setAnimatorPausingEnabled(boolean enable) {
        AnimationHandler.setAnimatorPausingEnabled(enable);
        AnimationHandler.setOverrideAnimatorPausingSystemProperty(!enable);
    }

    public void start() {
    }

    public void cancel() {
    }

    public void end() {
    }

    public void pause() {
        if ((isStarted() || this.mStartListenersCalled) && !this.mPaused) {
            this.mPaused = true;
            notifyPauseListeners(AnimatorCaller.ON_PAUSE);
        }
    }

    public void resume() {
        if (this.mPaused) {
            this.mPaused = false;
            notifyPauseListeners(AnimatorCaller.ON_RESUME);
        }
    }

    public boolean isPaused() {
        return this.mPaused;
    }

    public long getTotalDuration() {
        long duration = getDuration();
        if (duration == -1) {
            return -1L;
        }
        return getStartDelay() + duration;
    }

    public TimeInterpolator getInterpolator() {
        return null;
    }

    public boolean isStarted() {
        return isRunning();
    }

    public void addListener(AnimatorListener listener) {
        if (this.mListeners == null) {
            this.mListeners = new ArrayList<>();
        }
        this.mListeners.add(listener);
    }

    public void removeListener(AnimatorListener listener) {
        if (this.mListeners == null) {
            return;
        }
        try {
            this.mListeners.remove(listener);
            if (this.mListeners.size() == 0) {
                this.mListeners = null;
            }
        } catch (NullPointerException e) {
        }
    }

    public ArrayList<AnimatorListener> getListeners() {
        return this.mListeners;
    }

    public void addPauseListener(AnimatorPauseListener listener) {
        if (this.mPauseListeners == null) {
            this.mPauseListeners = new ArrayList<>();
        }
        this.mPauseListeners.add(listener);
    }

    public void removePauseListener(AnimatorPauseListener listener) {
        if (this.mPauseListeners == null) {
            return;
        }
        this.mPauseListeners.remove(listener);
        if (this.mPauseListeners.size() == 0) {
            this.mPauseListeners = null;
        }
    }

    public void removeAllListeners() {
        if (this.mListeners != null) {
            this.mListeners.clear();
            this.mListeners = null;
        }
        if (this.mPauseListeners != null) {
            this.mPauseListeners.clear();
            this.mPauseListeners = null;
        }
    }

    public int getChangingConfigurations() {
        return this.mChangingConfigurations;
    }

    public void setChangingConfigurations(int configs) {
        this.mChangingConfigurations = configs;
    }

    public void appendChangingConfigurations(int configs) {
        this.mChangingConfigurations |= configs;
    }

    public ConstantState<Animator> createConstantState() {
        return new AnimatorConstantState(this);
    }

    @Override // 
    /* renamed from: clone */
    public Animator mo83clone() {
        try {
            Animator anim = (Animator) super.clone();
            if (this.mListeners != null) {
                anim.mListeners = new ArrayList<>(this.mListeners);
            }
            if (this.mPauseListeners != null) {
                anim.mPauseListeners = new ArrayList<>(this.mPauseListeners);
            }
            anim.mCachedList.set(null);
            anim.mStartListenersCalled = false;
            return anim;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    public void setupStartValues() {
    }

    public void setupEndValues() {
    }

    public void setTarget(Object target) {
    }

    public boolean canReverse() {
        return false;
    }

    public void reverse() {
        throw new IllegalStateException("Reverse is not supported");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean pulseAnimationFrame(long frameTime) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void startWithoutPulsing(boolean inReverse) {
        if (inReverse) {
            reverse();
        } else {
            start();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void skipToEndValue(boolean inReverse) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isInitialized() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void animateValuesInRange(long currentPlayTime, long lastPlayTime) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void animateSkipToEnds(long currentPlayTime, long lastPlayTime) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getStartAndEndTimes(LongArray times, long offset) {
        long startTime = getStartDelay() + offset;
        if (times.indexOf(startTime) < 0) {
            times.add(startTime);
        }
        long duration = getTotalDuration();
        if (duration != -1) {
            long endTime = duration + offset;
            if (times.indexOf(endTime) < 0) {
                times.add(endTime);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyListeners(AnimatorCaller<AnimatorListener, Animator> notification, boolean isReverse) {
        callOnList(this.mListeners, notification, this, isReverse);
    }

    void notifyPauseListeners(AnimatorCaller<AnimatorPauseListener, Animator> notification) {
        callOnList(this.mPauseListeners, notification, this, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyStartListeners(boolean isReversing) {
        boolean startListenersCalled = this.mStartListenersCalled;
        this.mStartListenersCalled = true;
        if (this.mListeners != null && !startListenersCalled) {
            notifyListeners(AnimatorCaller.ON_START, isReversing);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyEndListeners(boolean isReversing) {
        boolean startListenersCalled = this.mStartListenersCalled;
        this.mStartListenersCalled = false;
        if (this.mListeners != null && startListenersCalled) {
            notifyListeners(AnimatorCaller.ON_END, isReversing);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public <T, A> void callOnList(ArrayList<T> list, AnimatorCaller<T, A> animatorCaller, A animator, boolean isReverse) {
        int size = list == null ? 0 : list.size();
        if (size > 0) {
            Object[] array = this.mCachedList.getAndSet(null);
            if (array == null || array.length < size) {
                array = new Object[size];
            }
            list.toArray(array);
            for (int i = 0; i < size; i++) {
                animatorCaller.call(array[i], animator, isReverse);
                array[i] = null;
            }
            this.mCachedList.compareAndSet(null, array);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface AnimatorListener {
        void onAnimationCancel(Animator animator);

        void onAnimationEnd(Animator animator);

        void onAnimationRepeat(Animator animator);

        void onAnimationStart(Animator animator);

        default void onAnimationStart(Animator animation, boolean isReverse) {
            onAnimationStart(animation);
        }

        default void onAnimationEnd(Animator animation, boolean isReverse) {
            onAnimationEnd(animation);
        }
    }

    public void setAllowRunningAsynchronously(boolean mayRunAsync) {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    private static class AnimatorConstantState extends ConstantState<Animator> {
        final Animator mAnimator;
        int mChangingConf;

        public AnimatorConstantState(Animator animator) {
            this.mAnimator = animator;
            this.mAnimator.mConstantState = this;
            this.mChangingConf = this.mAnimator.getChangingConfigurations();
        }

        @Override // android.content.res.ConstantState
        public int getChangingConfigurations() {
            return this.mChangingConf;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.content.res.ConstantState
        public Animator newInstance() {
            Animator clone = this.mAnimator.mo83clone();
            clone.mConstantState = this;
            return clone;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface AnimatorCaller<T, A> {
        public static final AnimatorCaller<AnimatorListener, Animator> ON_START = new AnimatorCaller() { // from class: android.animation.Animator$AnimatorCaller$$ExternalSyntheticLambda0
            @Override // android.animation.Animator.AnimatorCaller
            public final void call(Object obj, Object obj2, boolean z) {
                ((Animator.AnimatorListener) obj).onAnimationStart((Animator) obj2, z);
            }
        };
        public static final AnimatorCaller<AnimatorListener, Animator> ON_END = new AnimatorCaller() { // from class: android.animation.Animator$AnimatorCaller$$ExternalSyntheticLambda1
            @Override // android.animation.Animator.AnimatorCaller
            public final void call(Object obj, Object obj2, boolean z) {
                ((Animator.AnimatorListener) obj).onAnimationEnd((Animator) obj2, z);
            }
        };
        public static final AnimatorCaller<AnimatorListener, Animator> ON_CANCEL = new AnimatorCaller() { // from class: android.animation.Animator$AnimatorCaller$$ExternalSyntheticLambda2
            @Override // android.animation.Animator.AnimatorCaller
            public final void call(Object obj, Object obj2, boolean z) {
                ((Animator.AnimatorListener) obj).onAnimationCancel((Animator) obj2);
            }
        };
        public static final AnimatorCaller<AnimatorListener, Animator> ON_REPEAT = new AnimatorCaller() { // from class: android.animation.Animator$AnimatorCaller$$ExternalSyntheticLambda3
            @Override // android.animation.Animator.AnimatorCaller
            public final void call(Object obj, Object obj2, boolean z) {
                ((Animator.AnimatorListener) obj).onAnimationRepeat((Animator) obj2);
            }
        };
        public static final AnimatorCaller<AnimatorPauseListener, Animator> ON_PAUSE = new AnimatorCaller() { // from class: android.animation.Animator$AnimatorCaller$$ExternalSyntheticLambda4
            @Override // android.animation.Animator.AnimatorCaller
            public final void call(Object obj, Object obj2, boolean z) {
                ((Animator.AnimatorPauseListener) obj).onAnimationPause((Animator) obj2);
            }
        };
        public static final AnimatorCaller<AnimatorPauseListener, Animator> ON_RESUME = new AnimatorCaller() { // from class: android.animation.Animator$AnimatorCaller$$ExternalSyntheticLambda5
            @Override // android.animation.Animator.AnimatorCaller
            public final void call(Object obj, Object obj2, boolean z) {
                ((Animator.AnimatorPauseListener) obj).onAnimationResume((Animator) obj2);
            }
        };
        public static final AnimatorCaller<ValueAnimator.AnimatorUpdateListener, ValueAnimator> ON_UPDATE = new AnimatorCaller() { // from class: android.animation.Animator$AnimatorCaller$$ExternalSyntheticLambda6
            @Override // android.animation.Animator.AnimatorCaller
            public final void call(Object obj, Object obj2, boolean z) {
                ((ValueAnimator.AnimatorUpdateListener) obj).onAnimationUpdate((ValueAnimator) obj2);
            }
        };

        void call(T t, A a, boolean z);
    }
}
