package com.yunke.versioncontrol.widget;
public class ProgressArc extends android.view.View {
    public static final int PROGRESS_STYLE_DOWNLOADING = 0;
    public static final int PROGRESS_STYLE_NO_PROGRESS = 255;
    public static final int PROGRESS_STYLE_WAITING = 1;
    private static final float RATIO = 17332;
    private static final int SET_PROGRESS_END_TIME = 1000;
    private static final int START_PROGRESS = 166;
    private int mArcDiameter;
    private android.graphics.RectF mArcRect;
    private float mCurrentProgress;
    private android.graphics.drawable.Drawable mDrawableForegroud;
    private int mDrawableForegroudResId;
    private long mEndTime;
    private android.graphics.Paint mPaint;
    private float mProgress;
    private com.yunke.versioncontrol.widget.ProgressArc$OnProgressChangeListener mProgressChangeListener;
    private int mProgressColor;
    private float mStartProgress;
    private long mStartTime;
    private int mStyle;
    private float mSweep;
    private boolean mUserCenter;

    public ProgressArc(android.content.Context p4)
    {
        super(p4);
        super.mUserCenter = 0;
        super.mStyle = -1;
        float v0_3 = com.yunke.versioncontrol.utils.UIUtils.dip2px(1073741824);
        android.graphics.Paint v1_3 = new android.graphics.Paint();
        super.mPaint = v1_3;
        v1_3.setAntiAlias(1);
        super.mPaint.setStyle(android.graphics.Paint$Style.STROKE);
        super.mPaint.setStrokeWidth(((float) v0_3));
        super.mUserCenter = 0;
        super.mArcRect = new android.graphics.RectF();
        return;
    }

    private void invalidateSafe()
    {
        if (!com.yunke.versioncontrol.utils.UIUtils.isRunOnUiThread()) {
            this.invalidate();
            return;
        } else {
            this.postInvalidate();
            return;
        }
    }

    private void notifyProgressChanged(float p2)
    {
        com.yunke.versioncontrol.widget.ProgressArc$OnProgressChangeListener v0 = this.mProgressChangeListener;
        if (v0 != null) {
            v0.onProgressChange(p2);
        }
        return;
    }

    public void drawArc(android.graphics.Canvas p12)
    {
        float v0_0 = this.mStyle;
        if ((v0_0 == 0) || (v0_0 == 1)) {
            float v0_3;
            float v0_4 = System.currentTimeMillis();
            if (this.mProgress != 1120403456) {
                android.graphics.Canvas v5_0 = this.mStartTime;
                if ((v0_4 - v5_0) >= 0) {
                    long v9_1 = this.mEndTime;
                    if ((v0_4 - v5_0) <= v9_1) {
                        v0_3 = (((float) (v0_4 - v5_0)) / ((float) v9_1));
                    } else {
                        v0_3 = 1065353216;
                    }
                } else {
                    v0_3 = 0;
                }
            }
            this.mPaint.setColor(this.mProgressColor);
            float v1_4 = org.bouncycastle.asn1.cmc.a.a(this.mProgress, this.mStartProgress, v0_3, this.mStartProgress);
            this.mCurrentProgress = v1_4;
            float v8 = (v1_4 * 1135869952);
            this.mSweep = v8;
            p12.drawArc(this.mArcRect, -1028390912, v8, this.mUserCenter, this.mPaint);
            if ((v0_3 != 1065353216) && (this.mStyle == 0)) {
                this.invalidate();
            }
            float v12_3 = this.mCurrentProgress;
            if (v12_3 > 0) {
                this.notifyProgressChanged(v12_3);
            }
        }
        return;
    }

    public void onDraw(android.graphics.Canvas p5)
    {
        android.graphics.drawable.Drawable v0_0 = this.mDrawableForegroud;
        if (v0_0 != null) {
            v0_0.setBounds(0, 0, this.getMeasuredWidth(), this.getMeasuredHeight());
            this.mDrawableForegroud.draw(p5);
        }
        this.drawArc(p5);
        return;
    }

    public void onMeasure(int p7, int p8)
    {
        android.graphics.RectF v0_0 = android.view.View$MeasureSpec.getMode(p7);
        float v1_0 = android.view.View$MeasureSpec.getMode(p8);
        int v7_1 = android.view.View$MeasureSpec.getSize(p7);
        int v8_1 = android.view.View$MeasureSpec.getSize(p8);
        int v3_0 = 0;
        if (v0_0 != 1073741824) {
            int v5_1;
            int v5_0 = this.mDrawableForegroud;
            if (v5_0 != 0) {
                v5_1 = v5_0.getIntrinsicWidth();
            } else {
                v5_1 = 0;
            }
            if (v0_0 != -2147483648) {
                v7_1 = v5_1;
            } else {
                v7_1 = Math.min(v5_1, v7_1);
            }
        }
        if (v1_0 != 1073741824) {
            android.graphics.RectF v0_1 = this.mDrawableForegroud;
            if (v0_1 != null) {
                v3_0 = v0_1.getIntrinsicHeight();
            }
            if (v1_0 != -2147483648) {
                v8_1 = v3_0;
            } else {
                v8_1 = Math.min(v3_0, v8_1);
            }
        }
        android.graphics.RectF v0_2 = this.mArcRect;
        float v1_1 = this.mArcDiameter;
        v0_2.left = (((float) (v7_1 - v1_1)) * 1056964608);
        v0_2.top = (((float) (v8_1 - v1_1)) * 1056964608);
        v0_2.right = (((float) (v7_1 + v1_1)) * 1056964608);
        v0_2.bottom = (((float) (v1_1 + v8_1)) * 1056964608);
        this.setMeasuredDimension(v7_1, v8_1);
        return;
    }

    public void setArcDiameter(int p1)
    {
        this.mArcDiameter = p1;
        return;
    }

    public void setForegroundResource(int p2)
    {
        if (this.mDrawableForegroudResId != p2) {
            this.mDrawableForegroudResId = p2;
            this.mDrawableForegroud = com.yunke.versioncontrol.utils.UIUtils.getDrawable(p2);
            this.invalidateSafe();
            return;
        } else {
            return;
        }
    }

    public void setProgress(float p3, boolean p4)
    {
        this.mProgress = p3;
        if (p3 == 0) {
            this.mCurrentProgress = 0;
        }
        this.mStartProgress = this.mCurrentProgress;
        this.mStartTime = System.currentTimeMillis();
        if (!p4) {
            this.mEndTime = 0;
        } else {
            this.mEndTime = 1000;
        }
        this.invalidateSafe();
        return;
    }

    public void setProgressChangeListener(com.yunke.versioncontrol.widget.ProgressArc$OnProgressChangeListener p1)
    {
        this.mProgressChangeListener = p1;
        return;
    }

    public void setProgressColor(int p2)
    {
        this.mProgressColor = p2;
        this.mPaint.setColor(p2);
        return;
    }

    public void setStyle(int p2)
    {
        this.mStyle = p2;
        if (p2 != 0) {
            if (p2 == -1) {
                this.setForegroundResource(2131165405);
                this.invalidateSafe();
            }
            return;
        } else {
            this.setForegroundResource(2131165404);
            this.invalidateSafe();
            return;
        }
    }
}
