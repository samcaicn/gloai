package com.android.ttcjpaysdk.base.ui;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class SwipeToFinishView {
    private boolean isSwipeToFinish;
    private boolean isSwipeToStart;
    private MySwipeView mySwipeView;

    public SwipeToFinishView(Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        MySwipeView mySwipeView = new MySwipeView(this, activity2);
        this.mySwipeView = mySwipeView;
        mySwipeView.setActivity(activity2);
    }

    public void setBackgroundColor(String str) {
        if (this.mySwipeView.contentView != null) {
            this.mySwipeView.contentView.setBackgroundColor(Color.parseColor(str));
        }
    }

    public void setEnableSwipe(boolean z) {
        if (this.mySwipeView.contentView != null) {
            this.mySwipeView.swipeEnabled = z;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private class MySwipeView extends FrameLayout {
        private Activity activity;
        private View contentView;
        private ViewGroup decorView;
        private int horizontalDragRange;
        private float intercept_X;
        private float intercept_Y;
        private boolean mDrawShadow;
        private VelocityTracker mVelocityTracker;
        private boolean swipeEnabled;
        final /* synthetic */ SwipeToFinishView this$0;
        private int touchSlop;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public MySwipeView(com.android.ttcjpaysdk.base.ui.SwipeToFinishView r3, android.content.Context r4, android.util.AttributeSet r5, int r6) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                android.util.AttributeSet r5 = (android.util.AttributeSet) r5
                r2.this$0 = r3
                r2.<init>(r4, r5, r6)
                r3 = 0
                r2.intercept_X = r3
                r2.intercept_Y = r3
                r3 = 0
                r2.touchSlop = r3
                r3 = 1
                r2.swipeEnabled = r3
                r2.mDrawShadow = r3
                android.content.Context r3 = r2.getContext()
                android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
                java.lang.Class<android.content.Context> r4 = android.content.Context.class
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
                android.content.Context r3 = (android.content.Context) r3
                android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
                int r3 = r3.getScaledTouchSlop()
                r2.touchSlop = r3
                android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
                r4 = -1
                r3.<init>(r4, r4)
                r2.setLayoutParams(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.SwipeToFinishView.MySwipeView.<init>(com.android.ttcjpaysdk.base.ui.SwipeToFinishView, android.content.Context, android.util.AttributeSet, int):void");
        }

        public MySwipeView(SwipeToFinishView swipeToFinishView, Context context, AttributeSet attributeSet) {
            this(swipeToFinishView, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
        }

        public MySwipeView(SwipeToFinishView swipeToFinishView, Context context) {
            this(swipeToFinishView, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
        }

        @Override // android.view.View
        public void onSizeChanged(int i, int i2, int i3, int i4) {
            super.onSizeChanged(i, i2, i3, i4);
            this.horizontalDragRange = i;
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return shouldInterceptEvent(motionEvent);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!this.swipeEnabled) {
                return false;
            }
            processTouchEvent(motionEvent);
            return true;
        }

        public void setActivity(Activity activity) {
            this.activity = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            initCoverView();
        }

        private void initCoverView() {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getWindow(this.activity, "com.byted.broadcast.lite").getDecorView(), ViewGroup.class, "com.byted.broadcast.lite");
            this.decorView = viewGroup;
            ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(R.id.content), ViewGroup.class, "com.byted.broadcast.lite");
            this.contentView = viewGroup2;
            ViewGroup viewGroup3 = (ViewGroup) ZeusTransformUtils.preCheckCast(viewGroup2.getParent(), ViewGroup.class, "com.byted.broadcast.lite");
            viewGroup3.removeView(this.contentView);
            addView(this.contentView);
            this.contentView.setBackgroundColor(-1);
            viewGroup3.addView(this);
        }

        private boolean shouldInterceptEvent(MotionEvent motionEvent) {
            if (!this.swipeEnabled) {
                return false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.intercept_X = motionEvent.getX();
                this.intercept_Y = motionEvent.getY();
                return false;
            }
            if (action == 1 || action != 2) {
                return false;
            }
            float abs = Math.abs(motionEvent.getY() - this.intercept_Y);
            return abs < ((float) (this.touchSlop * 3)) && abs <= Math.abs(motionEvent.getX() - this.intercept_X) && motionEvent.getX() - this.intercept_X >= ((float) (this.touchSlop * 3));
        }

        private void processTouchEvent(MotionEvent motionEvent) {
            if (this.mVelocityTracker == null) {
                this.mVelocityTracker = VelocityTracker.obtain();
            }
            this.mVelocityTracker.addMovement(motionEvent);
            int action = motionEvent.getAction();
            if (action == 1) {
                if (this.contentView.getTranslationX() >= this.contentView.getMeasuredWidth() / 3 || this.mVelocityTracker.getXVelocity() > 4000.0f) {
                    collapse();
                    releaseVelocityTracker();
                    return;
                } else {
                    open();
                    return;
                }
            }
            if (action != 2) {
                return;
            }
            this.mVelocityTracker.computeCurrentVelocity(1000);
            float x = motionEvent.getX() - this.intercept_X;
            if (x > 0.0f) {
                if (this.mDrawShadow) {
                    setBackgroundColor(getAlphaBlack(1.0f - (x / this.horizontalDragRange)));
                } else {
                    setBackgroundColor(0);
                }
                this.contentView.setTranslationX(x);
                hideSystemKeyboard((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            }
        }

        private void hideSystemKeyboard(Context context) {
            View currentFocus;
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite");
                InputMethodManager inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("input_method"), InputMethodManager.class, "com.byted.broadcast.lite");
                if (inputMethodManager == null || (currentFocus = activity.getCurrentFocus()) == null) {
                    return;
                }
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
            }
        }

        private int getAlphaBlack(float f) {
            return Color.argb((int) (f * 255.0f * 0.3d), 0, 0, 0);
        }

        private void open() {
            this.contentView.clearAnimation();
            ObjectAnimator.ofFloat(this.contentView, (Property<View, Float>) View.TRANSLATION_X, 0.0f).start();
        }

        private void collapse() {
            this.contentView.clearAnimation();
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.contentView, (Property<View, Float>) View.TRANSLATION_X, this.contentView.getMeasuredWidth());
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.ttcjpaysdk.base.ui.SwipeToFinishView.MySwipeView.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    MySwipeView.this.setBackgroundColor(0);
                    MySwipeView.this.this$0.isSwipeToFinish = true;
                    try {
                        ((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(MySwipeView.this.activity, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).onBackPressed();
                    } catch (Exception unused) {
                    }
                }
            });
            ofFloat.start();
        }

        private void releaseVelocityTracker() {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
                this.mVelocityTracker.recycle();
                this.mVelocityTracker = null;
            }
        }
    }

    public boolean isSwipeToFinish() {
        return this.isSwipeToFinish;
    }
}
