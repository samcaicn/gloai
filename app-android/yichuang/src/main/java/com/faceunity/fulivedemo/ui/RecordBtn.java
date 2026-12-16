package com.faceunity.fulivedemo.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import com.example.faceunitytest.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class RecordBtn extends View implements View.OnTouchListener {
    private static final String TAG = "RecordBtn";
    private int drawWidth;
    private boolean mIsLongClick;
    private int mLongPressTimeout;
    private OnRecordListener mOnRecordListener;
    private RectF mOvalRectF;
    private Paint mPaintFill;
    private long mSecond;
    private int mShadowPadding;
    private long mStartTimestamp;
    private long max;
    private Paint paint;
    private int ringColor;
    private int ringSecondColor;
    private float ringWidth;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface OnRecordListener {
        void startRecord();

        void stopRecord();

        void takePic();
    }

    public RecordBtn(Context context) {
        this(context, null);
    }

    public int getCricleColor() {
        return this.ringColor;
    }

    public int getCriclesecondColor() {
        return this.ringSecondColor;
    }

    public int getDrawWidth() {
        return this.drawWidth;
    }

    public synchronized long getMax() {
        return this.max;
    }

    public synchronized long getSecond() {
        return this.mSecond;
    }

    public float getringWidth() {
        return this.ringWidth;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        OnRecordListener onRecordListener;
        super.onDraw(canvas);
        if (this.drawWidth <= 0) {
            this.drawWidth = getWidth();
        }
        this.ringWidth = (this.drawWidth * 15.0f) / 228.0f;
        int width = getWidth() / 2;
        int height = getHeight() - (this.drawWidth / 2);
        int i = ((int) ((r2 / 2) - (this.ringWidth / 2.0f))) - this.mShadowPadding;
        this.paint.setColor(this.ringColor);
        this.paint.setStrokeWidth(this.ringWidth);
        float f2 = width;
        float f3 = height;
        float f4 = i;
        canvas.drawCircle(f2, f3, f4, this.mPaintFill);
        canvas.drawCircle(f2, f3, f4, this.paint);
        this.paint.setStrokeWidth(this.ringWidth * 0.75f);
        this.paint.setColor(this.ringSecondColor);
        this.mOvalRectF.set(width - i, height - i, width + i, height + i);
        canvas.drawArc(this.mOvalRectF, 270.0f, (float) ((this.mSecond * 360) / this.max), false, this.paint);
        if (this.mSecond < this.max || (onRecordListener = this.mOnRecordListener) == null) {
            return;
        }
        onRecordListener.stopRecord();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.mOnRecordListener != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.mStartTimestamp = System.currentTimeMillis();
                return true;
            }
            if (action == 2) {
                if (!this.mIsLongClick && System.currentTimeMillis() - this.mStartTimestamp > this.mLongPressTimeout) {
                    this.mOnRecordListener.startRecord();
                    this.mIsLongClick = true;
                }
                return true;
            }
            if (action == 1) {
                if (System.currentTimeMillis() - this.mStartTimestamp < this.mLongPressTimeout) {
                    this.mOnRecordListener.takePic();
                } else if (this.mIsLongClick) {
                    this.mOnRecordListener.stopRecord();
                }
                this.mIsLongClick = false;
                this.mStartTimestamp = 0L;
                return true;
            }
        }
        return false;
    }

    public void setCricleColor(int i) {
        this.ringColor = i;
        invalidate();
    }

    public void setCriclesecondColor(int i) {
        this.ringSecondColor = i;
    }

    public void setDrawWidth(int i) {
        this.drawWidth = i;
        invalidate();
    }

    public synchronized void setMax(int i) {
        if (i >= 0) {
            this.max = i;
        } else {
            throw new IllegalArgumentException("max not less than 0");
        }
    }

    public void setOnRecordListener(OnRecordListener onRecordListener) {
        this.mOnRecordListener = onRecordListener;
    }

    public synchronized void setSecond(long j) {
        if (j >= 0) {
            long j2 = this.max;
            if (j >= j2) {
                this.mSecond = j2;
            }
            if (j < j2) {
                this.mSecond = j;
            }
            postInvalidate();
        } else {
            throw new IllegalArgumentException("mSecond not less than 0");
        }
    }

    public void setringWidth(float f2) {
        this.ringWidth = f2;
        invalidate();
    }

    public RecordBtn(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RecordBtn(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ringColor = -1;
        this.max = SwitchConfig.VIDEO_RECORD_DURATION;
        this.mSecond = 0L;
        this.mLongPressTimeout = ViewConfiguration.getLongPressTimeout();
        setLayerType(1, null);
        this.ringSecondColor = context.getResources().getColor(R.color.main_color);
        setOnTouchListener(this);
        Paint paint = new Paint(1);
        this.paint = paint;
        paint.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint(1);
        this.mPaintFill = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.mPaintFill.setColor(Color.parseColor("#47FFFFFF"));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.x2);
        this.mShadowPadding = dimensionPixelSize;
        this.paint.setShadowLayer(dimensionPixelSize, 0.0f, 0.0f, Color.parseColor("#802D2D2D"));
        this.mOvalRectF = new RectF();
        Log.d(TAG, "RecordBtn: mLongPressTimeout " + this.mLongPressTimeout);
    }
}
