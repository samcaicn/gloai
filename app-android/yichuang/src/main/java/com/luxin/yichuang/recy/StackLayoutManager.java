package com.luxin.yichuang.recy;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class StackLayoutManager extends RecyclerView.LayoutManager {
    private static final String TAG = "StackLayoutManager";
    private int animateValue;
    private ObjectAnimator animator;
    private int curPosition;
    private Align direction;
    private int duration;
    private boolean initial;
    private int initialOffset;
    private int initialStackCount;
    private int lastAnimateValue;
    private int mItemHeight;
    private int mItemWidth;
    private int mMinVelocityX;
    private RecyclerView.OnFlingListener mOnFlingListener;
    private int mPendingScrollPosition;
    private RecyclerView mRV;
    private int mRealOffset;
    private int mSpace;
    private int mTotalOffset;
    private View.OnTouchListener mTouchListener;
    private int mUnit;
    private VelocityTracker mVelocityTracker;
    private int maxStackCount;
    private e onSelPositionCallback;
    private float parallex;
    private int pointerId;
    private RecyclerView.Recycler recycler;
    private Method sSetScrollState;
    private float scaleRatio;
    private float secondaryScale;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            StackLayoutManager.this.mVelocityTracker.addMovement(motionEvent);
            if (motionEvent.getAction() == 0) {
                if (StackLayoutManager.this.animator != null && StackLayoutManager.this.animator.isRunning()) {
                    StackLayoutManager.this.animator.cancel();
                }
                StackLayoutManager.this.pointerId = motionEvent.getPointerId(0);
            }
            if (motionEvent.getAction() == 1) {
                if (view.isPressed()) {
                    view.performClick();
                }
                StackLayoutManager.this.mVelocityTracker.computeCurrentVelocity(1000, 14000.0f);
                float xVelocity = StackLayoutManager.this.mVelocityTracker.getXVelocity(StackLayoutManager.this.pointerId);
                int i = StackLayoutManager.this.mTotalOffset % StackLayoutManager.this.mUnit;
                if (Math.abs(xVelocity) < StackLayoutManager.this.mMinVelocityX && i != 0) {
                    int i2 = i >= StackLayoutManager.this.mUnit / 2 ? StackLayoutManager.this.mUnit - i : -i;
                    int abs = (int) (Math.abs((i2 + 0.0f) / StackLayoutManager.this.mUnit) * StackLayoutManager.this.duration);
                    Log.i(StackLayoutManager.TAG, "onTouch: ======BREW===");
                    StackLayoutManager.this.brewAndStartAnimator(abs, i2);
                }
            }
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends RecyclerView.OnFlingListener {
        public b() {
        }

        public boolean onFling(int i, int i2) {
            int i3 = StackLayoutManager.this.mTotalOffset % StackLayoutManager.this.mUnit;
            int i4 = StackLayoutManager.this.mUnit - i3;
            if (StackLayoutManager.this.direction.layoutDirection * StackLayoutManager.this.absMax(i, i2) <= 0) {
                i4 = -i3;
            }
            StackLayoutManager.this.brewAndStartAnimator(StackLayoutManager.this.computeSettleDuration(Math.abs(i4), Math.abs(r4)), i4);
            StackLayoutManager.this.setScrollStateIdle();
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            StackLayoutManager.this.lastAnimateValue = 0;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            StackLayoutManager.this.lastAnimateValue = 0;
            glide.w_.a.m.a.b("aaat", "brewAndStartAnimator_onAnimationEnd");
            if (StackLayoutManager.this.onSelPositionCallback != null) {
                StackLayoutManager.this.onSelPositionCallback.a(StackLayoutManager.this.curPosition);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Align.values().length];
            a = iArr;
            try {
                iArr[Align.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Align.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Align.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface e {
        void a(int i);
    }

    public StackLayoutManager(glide.r_.a.l.a aVar) {
        this();
        this.maxStackCount = aVar.b;
        this.mSpace = aVar.a;
        this.initialStackCount = aVar.c;
        this.secondaryScale = aVar.d;
        this.scaleRatio = aVar.e;
        this.direction = aVar.g;
        this.parallex = aVar.f370f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int absMax(int i, int i2) {
        return Math.abs(i) > Math.abs(i2) ? i : i2;
    }

    private float alpha(int i) {
        return 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void brewAndStartAnimator(int i, int i2) {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "animateValue", 0, i2);
        this.animator = ofInt;
        ofInt.setDuration(i);
        this.animator.start();
        this.animator.addListener(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int computeSettleDuration(int i, float f2) {
        return (int) ((((i * 0.5f) / this.mUnit) + (f2 > 0.0f ? (this.mMinVelocityX * 0.5f) / f2 : 0.0f)) * this.duration);
    }

    private int fill(RecyclerView.Recycler recycler, int i, boolean z) {
        Align align = this.direction;
        int i2 = align.layoutDirection * i;
        if (z) {
            i2 = (int) (i2 * this.parallex);
        }
        if (align == Align.LEFT) {
            return fillFromLeft(recycler, i2);
        }
        if (align == Align.RIGHT) {
            return fillFromRight(recycler, i2);
        }
        return align == Align.TOP ? fillFromTop(recycler, i2) : i;
    }

    private int fillFromLeft(RecyclerView.Recycler recycler, int i) {
        if (this.mTotalOffset + i < 0 || ((r0 + i) + 0.0f) / this.mUnit > getItemCount() - 1) {
            return 0;
        }
        detachAndScrapAttachedViews(recycler);
        this.mTotalOffset += this.direction.layoutDirection * i;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (recycleHorizontally(childAt, i)) {
                removeAndRecycleView(childAt, recycler);
            }
        }
        int i3 = this.mTotalOffset / this.mUnit;
        int width = getWidth();
        int left = left(i3);
        int i4 = this.mUnit;
        int i5 = ((width - (left + i4)) / i4) + 2 + i3;
        int i6 = this.maxStackCount;
        if (i5 >= getItemCount()) {
            i5 = getItemCount() - 1;
        }
        for (int i7 = i3 - i6 >= 0 ? i3 - i6 : 0; i7 <= i5; i7++) {
            View viewForPosition = recycler.getViewForPosition(i7);
            float scale = scale(i7);
            float alpha = alpha(i7);
            addView(viewForPosition);
            measureChildWithMargins(viewForPosition, 0, 0);
            int left2 = (int) (left(i7) - (((1.0f - scale) * viewForPosition.getMeasuredWidth()) / 2.0f));
            layoutDecoratedWithMargins(viewForPosition, left2, 0, left2 + viewForPosition.getMeasuredWidth(), viewForPosition.getMeasuredHeight() + 0);
            viewForPosition.setAlpha(alpha);
            viewForPosition.setScaleY(scale);
            viewForPosition.setScaleX(scale);
        }
        return i;
    }

    private int fillFromRight(RecyclerView.Recycler recycler, int i) {
        if (this.mTotalOffset + i < 0 || ((r0 + i) + 0.0f) / this.mUnit > getItemCount() - 1) {
            return 0;
        }
        detachAndScrapAttachedViews(recycler);
        this.mTotalOffset += i;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (recycleHorizontally(childAt, i)) {
                removeAndRecycleView(childAt, recycler);
            }
        }
        int i3 = this.mTotalOffset / this.mUnit;
        int left = (left(i3) / this.mUnit) + 2 + i3;
        int i4 = this.maxStackCount;
        if (left >= getItemCount()) {
            left = getItemCount() - 1;
        }
        this.curPosition = i3;
        for (int i5 = i3 - i4 <= 0 ? 0 : i3 - i4; i5 <= left; i5++) {
            View viewForPosition = recycler.getViewForPosition(i5);
            float scale = scale(i5);
            float alpha = alpha(i5);
            addView(viewForPosition);
            measureChildWithMargins(viewForPosition, 0, 0);
            int left2 = (int) (left(i5) - (((1.0f - scale) * viewForPosition.getMeasuredWidth()) / 2.0f));
            layoutDecoratedWithMargins(viewForPosition, left2, 0, left2 + viewForPosition.getMeasuredWidth(), viewForPosition.getMeasuredHeight());
            viewForPosition.setAlpha(alpha);
            viewForPosition.setScaleY(scale);
            viewForPosition.setScaleX(scale);
        }
        return i;
    }

    private int fillFromTop(RecyclerView.Recycler recycler, int i) {
        if (this.mTotalOffset + i < 0 || ((r0 + i) + 0.0f) / this.mUnit > getItemCount() - 1) {
            return 0;
        }
        detachAndScrapAttachedViews(recycler);
        this.mTotalOffset += this.direction.layoutDirection * i;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (recycleVertically(childAt, i)) {
                removeAndRecycleView(childAt, recycler);
            }
        }
        int i3 = this.mTotalOffset / this.mUnit;
        int height = getHeight();
        int left = left(i3);
        int i4 = this.mUnit;
        int i5 = ((height - (left + i4)) / i4) + 2 + i3;
        int i6 = this.maxStackCount;
        if (i5 >= getItemCount()) {
            i5 = getItemCount() - 1;
        }
        int width = (getWidth() / 2) - (this.mItemWidth / 2);
        for (int i7 = i3 - i6 >= 0 ? i3 - i6 : 0; i7 <= i5; i7++) {
            View viewForPosition = recycler.getViewForPosition(i7);
            float scale = scale(i7);
            float alpha = alpha(i7);
            addView(viewForPosition);
            measureChildWithMargins(viewForPosition, 0, 0);
            int left2 = (int) (left(i7) - (((1.0f - scale) * viewForPosition.getMeasuredHeight()) / 2.0f));
            layoutDecoratedWithMargins(viewForPosition, width, left2, viewForPosition.getMeasuredWidth() + width, viewForPosition.getMeasuredHeight() + left2);
            viewForPosition.setAlpha(alpha);
            viewForPosition.setScaleY(scale);
            viewForPosition.setScaleX(scale);
        }
        return i;
    }

    private int left(int i) {
        int i2 = this.mTotalOffset;
        int i3 = this.mUnit;
        int i4 = i2 / i3;
        int i5 = i2 % i3;
        float f2 = ((i2 + 0.0f) / i3) - i4;
        if (d.a[this.direction.ordinal()] != 2) {
            return ltr(i, i4, i5, f2);
        }
        return rtl(i, i4, i5, f2);
    }

    private int ltr(int i, int i2, int i3, float f2) {
        int i4;
        if (i <= i2) {
            if (i == i2) {
                return (int) (this.mSpace * (this.maxStackCount - f2));
            }
            return (int) (this.mSpace * ((this.maxStackCount - f2) - (i2 - i)));
        }
        int i5 = i2 + 1;
        if (i == i5) {
            i4 = ((this.mSpace * this.maxStackCount) + this.mUnit) - i3;
        } else {
            float scale = scale(i5);
            int i6 = this.maxStackCount * this.mSpace;
            int i7 = this.mUnit;
            i4 = (int) ((((int) ((((i6 + i7) - i3) + (scale * (i7 - r0))) + r0)) + (r4 * i7)) - ((((i - i2) - 2) * (1.0f - this.secondaryScale)) * (i7 - r0)));
        }
        if (i4 <= 0) {
            return 0;
        }
        return i4;
    }

    private boolean recycleHorizontally(View view, int i) {
        return view != null && (view.getLeft() - i < 0 || view.getRight() - i > getWidth());
    }

    private boolean recycleVertically(View view, int i) {
        return view != null && (view.getTop() - i < 0 || view.getBottom() - i > getHeight());
    }

    private int resolveInitialOffset() {
        int i = this.initialStackCount;
        int i2 = this.mUnit;
        int i3 = i * i2;
        int i4 = this.mPendingScrollPosition;
        if (i4 != -1) {
            i3 = i4 * i2;
            this.mPendingScrollPosition = -1;
        }
        Align align = this.direction;
        if (align == Align.LEFT) {
            return i3;
        }
        if (align == Align.RIGHT) {
            return -i3;
        }
        if (align == Align.TOP) {
        }
        return i3;
    }

    private int rtl(int i, int i2, int i3, float f2) {
        return (int) ((getWidth() - ltr(i, i2, i3, f2)) - (this.mItemWidth * scale(i)));
    }

    private float scale(int i) {
        int i2 = d.a[this.direction.ordinal()];
        return scaleDefault(i);
    }

    private float scaleDefault(int i) {
        int i2 = this.mTotalOffset;
        int i3 = this.mUnit;
        int i4 = i2 / i3;
        float f2 = (i2 + 0.0f) / i3;
        float f3 = i4;
        float f4 = f2 - f3;
        if (i < i4) {
            int i5 = this.maxStackCount;
            if (i < i4 - i5) {
                return 0.0f;
            }
            return 1.0f - ((this.scaleRatio * ((f4 + f3) - i)) / i5);
        }
        if (i == i4) {
            return 1.0f - ((this.scaleRatio * f4) / this.maxStackCount);
        }
        if (i == i4 + 1) {
            float f5 = this.secondaryScale;
            return f5 + (f4 > 0.5f ? 1.0f - f5 : (1.0f - f5) * 2.0f * f4);
        }
        return this.secondaryScale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollStateIdle() {
        try {
            if (this.sSetScrollState == null) {
                this.sSetScrollState = RecyclerView.class.getDeclaredMethod("setScrollState", Integer.TYPE);
            }
            this.sSetScrollState.setAccessible(true);
            this.sSetScrollState.invoke(this.mRV, 0);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }

    public boolean canScrollHorizontally() {
        Align align = this.direction;
        return align == Align.LEFT || align == Align.RIGHT;
    }

    public boolean canScrollVertically() {
        Align align = this.direction;
        return align == Align.TOP || align == Align.BOTTOM;
    }

    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public int getAnimateValue() {
        return this.animateValue;
    }

    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        this.initial = false;
        this.mRealOffset = 0;
        this.mTotalOffset = 0;
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.mRV = recyclerView;
        recyclerView.setOnTouchListener(this.mTouchListener);
        recyclerView.setOnFlingListener(this.mOnFlingListener);
    }

    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getItemCount() <= 0) {
            return;
        }
        this.recycler = recycler;
        detachAndScrapAttachedViews(recycler);
        View viewForPosition = recycler.getViewForPosition(0);
        measureChildWithMargins(viewForPosition, 0, 0);
        this.mItemWidth = viewForPosition.getMeasuredWidth();
        this.mItemHeight = viewForPosition.getMeasuredHeight();
        if (canScrollHorizontally()) {
            this.mUnit = this.mItemWidth + this.mSpace;
        } else {
            this.mUnit = this.mItemHeight + this.mSpace;
        }
        this.initialOffset = resolveInitialOffset();
        this.mMinVelocityX = ViewConfiguration.get(viewForPosition.getContext()).getScaledMinimumFlingVelocity();
        fill(recycler, 0);
    }

    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        if (getItemCount() > 0 && !this.initial) {
            fill(this.recycler, this.initialOffset, false);
            this.initial = true;
        }
    }

    public void requestLayout() {
        super.requestLayout();
        this.initial = false;
    }

    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return fill(recycler, i);
    }

    public void scrollToPosition(int i) {
        if (i > getItemCount() - 1) {
            Log.i(TAG, "position is " + i + " but itemCount is " + getItemCount());
            return;
        }
        int i2 = this.mTotalOffset;
        int i3 = this.mUnit;
        int i4 = (i - (i2 / i3)) * i3;
        brewAndStartAnimator(computeSettleDuration(Math.abs(i4), 0.0f), i4);
    }

    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        return fill(recycler, i);
    }

    public void setAnimateValue(int i) {
        this.animateValue = i;
        fill(this.recycler, this.direction.layoutDirection * (i - this.lastAnimateValue), false);
        this.lastAnimateValue = i;
    }

    public void setOnSelPositionCallback(e eVar) {
        this.onSelPositionCallback = eVar;
    }

    public StackLayoutManager() {
        this.mSpace = 60;
        this.duration = 300;
        this.maxStackCount = 4;
        this.initialStackCount = 4;
        this.secondaryScale = 0.8f;
        this.scaleRatio = 0.4f;
        this.parallex = 1.0f;
        this.mVelocityTracker = VelocityTracker.obtain();
        this.direction = Align.LEFT;
        this.mPendingScrollPosition = -1;
        this.mTouchListener = new a();
        this.mOnFlingListener = new b();
        setAutoMeasureEnabled(true);
    }

    public int fill(RecyclerView.Recycler recycler, int i) {
        return fill(recycler, i, true);
    }
}
