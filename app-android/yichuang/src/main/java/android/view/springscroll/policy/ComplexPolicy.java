package android.view.springscroll.policy;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.springscroll.policy.RusConfig;
import android.widget.OplusSpringOverScroller;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ComplexPolicy extends SimplePolicy {
    private static final String TAG = "ComplexPolicy";
    private Fling mFling;
    private WeakReference<View> mFocusedContainer;
    private final WeakHashMap<View, Integer> mWebContainerWeakMap;

    public ComplexPolicy(RusConfig.Info info) {
        super(info);
        this.mWebContainerWeakMap = new WeakHashMap<>();
    }

    private boolean isWebContainer(View view) {
        return getInfo().webContainerList.contains(view.getClass().getName());
    }

    @Override // android.view.springscroll.policy.SimplePolicy, android.view.springscroll.policy.AbsPolicy
    public void support(View view) {
        super.support(view);
        if (isWebContainer(view)) {
            Log.d(TAG, "add web container " + view);
            this.mWebContainerWeakMap.put(view, Integer.valueOf(System.identityHashCode(view)));
        }
    }

    private boolean isContainerParent(ViewGroup group) {
        View focusedView = getFocusedContainer();
        if (focusedView != null && getParent(focusedView, 1) == group) {
            return true;
        }
        for (Map.Entry<View, Integer> entry : this.mWebContainerWeakMap.entrySet()) {
            if (group == getParent(entry.getKey(), 1)) {
                setFocusedContainer(entry.getKey());
                return true;
            }
        }
        setFocusedContainer(null);
        return false;
    }

    private View getFocusedContainer() {
        if (this.mFocusedContainer != null) {
            return this.mFocusedContainer.get();
        }
        return null;
    }

    private void setFocusedContainer(View view) {
        this.mFocusedContainer = view != null ? new WeakReference<>(view) : null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.springscroll.policy.SimplePolicy, android.view.springscroll.policy.AbsPolicy
    public boolean onInterceptTouchEvent(ViewGroup viewGroup, MotionEvent ev) {
        if (isInvalid(viewGroup)) {
            return false;
        }
        if (ev.getAction() == 0 && this.mFling != null && this.mFling.getDownTime() != ev.getDownTime()) {
            this.mFling.stop();
        }
        if (isWebParent(viewGroup)) {
            if (ev.getAction() == 0) {
                if (this.mFling == null) {
                    this.mFling = new Fling(viewGroup.getContext());
                    if (getInfo().overScrollerEnableSpringScroll && !TextUtils.isEmpty(getInfo().highLevelScrollConfig)) {
                        this.mFling.setSpringConfigFromRus(getInfo().highLevelScrollConfig);
                    }
                }
                Log.d(TAG, "mFling = " + this.mFling);
            }
        } else if (isContainerParent(viewGroup)) {
            addMovement(ev);
            switch (ev.getAction()) {
                case 0:
                    Log.d(TAG, "  focusedView = " + getFocusedView() + "; parent = " + viewGroup);
                    if (this.mFling != null) {
                        this.mFling.stop();
                        break;
                    }
                    break;
                case 1:
                    if (this.mFling != null && getFocusedContainer() != null) {
                        float flingVel = getFlingVelocity();
                        if (flingVel != 0.0f) {
                            Log.d(TAG, "  [start scroll]");
                            this.mFling.start(getFocusedContainer(), ev, 0, (int) flingVel);
                            return true;
                        }
                    }
                    break;
            }
        }
        return false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class Fling implements Runnable {
        private long mBaseDownTime;
        private float mBaseX;
        private float mBaseY;
        private int mLast;
        private OplusSpringOverScroller mScroller;
        private View mView;

        public Fling(Context context) {
            this.mScroller = new OplusSpringOverScroller(context);
        }

        public void setSpringConfigFromRus(String springConfig) {
            this.mScroller.setSpringConfigFromRus(springConfig);
        }

        public void start(View view, MotionEvent ev, int init, int velocity) {
            this.mView = view;
            this.mBaseDownTime = System.currentTimeMillis();
            this.mBaseX = ev.getX();
            this.mBaseY = ev.getY();
            this.mLast = init;
            this.mScroller.fling(0, init, 0, velocity, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
            this.mView.postOnAnimation(this);
        }

        public void stop() {
            if (!this.mScroller.isOplusFinished()) {
                this.mScroller.abortAnimation();
                this.mView.removeCallbacks(this);
            }
        }

        public long getDownTime() {
            return this.mBaseDownTime;
        }

        @Override // java.lang.Runnable
        public void run() {
            int action;
            if (!this.mScroller.computeScrollOffset()) {
                action = 1;
            } else if (this.mLast == 0) {
                action = 0;
            } else {
                action = 2;
            }
            int curr = this.mScroller.getOplusCurrY();
            int diff = this.mLast - curr;
            this.mLast = curr;
            boolean isEnd = action == 1;
            long eventTime = System.currentTimeMillis();
            if (diff != 0) {
                MotionEvent event = MotionEvent.obtain(this.mBaseDownTime, eventTime, action, this.mBaseX, this.mBaseY + (curr - this.mScroller.getOplusStartY()), 0);
                this.mView.dispatchTouchEvent(event);
            }
            if (!isEnd) {
                this.mView.postOnAnimation(this);
            }
        }
    }
}
