package com.oplus.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import com.oplus.view.IOplusScrollBarEffect;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusScrollBarEffect implements IOplusScrollBarEffect {
    public static final IOplusScrollBarEffect NO_EFFECT = new NoEffect();
    private static final float PIXEL_OFFSET = 0.5f;
    private static final int SCROLLBAR_MIN_HEIGHT_NORMAL = 48;
    private static final int SCROLLBAR_MIN_HEIGHT_OVERSCROLL = 4;
    private static final int SCROLLBAR_PADDING = 2;
    private static final String TAG = "OplusScrollBarEffect";
    private int mMinHeightNormal;
    private int mMinHeightOverScroll;
    private int mPadding;
    private final IOplusScrollBarEffect.ViewCallback mViewCallback;
    private int mOverScrollLengthY = 0;
    private boolean mIsTouchPressed = false;

    public OplusScrollBarEffect(Context context, IOplusScrollBarEffect.ViewCallback viewCallback) {
        this.mViewCallback = viewCallback;
        Resources res = context.getResources();
        try {
            this.mPadding = res.getDimensionPixelSize(201654378);
            this.mMinHeightOverScroll = res.getDimensionPixelSize(201654379);
            this.mMinHeightNormal = res.getDimensionPixelSize(201654380);
        } catch (Resources.NotFoundException e) {
            Log.e(TAG, "Constructor.context: " + e.getMessage());
            getDefaultValue(res);
        }
    }

    public OplusScrollBarEffect(Resources res, IOplusScrollBarEffect.ViewCallback viewCallback) {
        this.mViewCallback = viewCallback;
        try {
            this.mPadding = res.getDimensionPixelSize(201654378);
            this.mMinHeightOverScroll = res.getDimensionPixelSize(201654379);
            this.mMinHeightNormal = res.getDimensionPixelSize(201654380);
        } catch (Resources.NotFoundException e) {
            Log.e(TAG, "Constructor.res: " + e.getMessage());
            getDefaultValue(res);
        }
    }

    private void getDefaultValue(Resources res) {
        float density = res.getDisplayMetrics().density;
        this.mPadding = dp2px(density, 2);
        this.mMinHeightOverScroll = dp2px(density, 4);
        this.mMinHeightNormal = dp2px(density, 48);
    }

    private int dp2px(float density, int dp) {
        return (int) ((dp * density) + 0.5f);
    }

    @Override // com.oplus.view.IOplusScrollBarEffect
    public void getDrawRect(Rect rect) {
        rect.inset(0, this.mPadding);
        rect.offset(getOffsetX(), 0);
    }

    @Override // com.oplus.view.IOplusScrollBarEffect
    public int getThumbLength(int size, int thickness, int extent, int range) {
        int minLength = this.mOverScrollLengthY != 0 ? this.mMinHeightOverScroll : this.mMinHeightNormal;
        int length = (Math.max(Math.round((size * extent) / range), this.mMinHeightNormal) - this.mOverScrollLengthY) - (this.mPadding * 2);
        if (length < minLength) {
            return minLength;
        }
        return length;
    }

    @Override // com.oplus.view.IOplusScrollBarEffect
    public void onTouchEvent(MotionEvent event) {
        switch (event.getActionMasked()) {
            case 0:
                this.mIsTouchPressed = true;
                return;
            case 1:
            case 3:
                this.mIsTouchPressed = false;
                this.mViewCallback.awakenScrollBars();
                return;
            case 2:
            default:
                return;
        }
    }

    @Override // com.oplus.view.IOplusScrollBarEffect
    public void onOverScrolled(int scrollX, int scrollY, int scrollRangeX, int scrollRangeY) {
        this.mOverScrollLengthY = getOverScrollLength(scrollY, scrollRangeY);
    }

    @Override // com.oplus.view.IOplusScrollBarEffect
    public boolean isTouchPressed() {
        return this.mIsTouchPressed;
    }

    private int getOverScrollLength(int scrollPos, int scrollRange) {
        if (scrollPos < 0) {
            return -scrollPos;
        }
        if (scrollPos > scrollRange) {
            return scrollPos - scrollRange;
        }
        return 0;
    }

    private int getOffsetX() {
        return this.mViewCallback.isLayoutRtl() ? this.mPadding : -this.mPadding;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class NoEffect implements IOplusScrollBarEffect {
        private NoEffect() {
        }

        @Override // com.oplus.view.IOplusScrollBarEffect
        public void getDrawRect(Rect rect) {
        }

        @Override // com.oplus.view.IOplusScrollBarEffect
        public int getThumbLength(int size, int thickness, int extent, int range) {
            return OplusScrollBarUtils.getThumbLength(size, thickness, extent, range);
        }

        @Override // com.oplus.view.IOplusScrollBarEffect
        public void onTouchEvent(MotionEvent event) {
        }

        @Override // com.oplus.view.IOplusScrollBarEffect
        public void onOverScrolled(int scrollX, int scrollY, int scrollRangeX, int scrollRangeY) {
        }

        @Override // com.oplus.view.IOplusScrollBarEffect
        public boolean isTouchPressed() {
            return false;
        }
    }
}
