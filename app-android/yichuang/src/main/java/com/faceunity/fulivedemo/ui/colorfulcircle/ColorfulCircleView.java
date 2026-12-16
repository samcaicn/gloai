package com.faceunity.fulivedemo.ui.colorfulcircle;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.Nullable;
import com.example.faceunitytest.R;
import com.faceunity.fulivedemo.ui.colorfulcircle.CircleFilledColor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class ColorfulCircleView extends View {
    private static final int DEFAULT_COLOR = 16777215;
    private RectF mBoundRectF;
    private CircleFilledColor mCircleFillColor;
    private int mDefaultSize;
    private Paint mPaint1;
    private Paint mPaint2;
    private Paint mPaint3;
    private Paint mPaint4;

    /* renamed from: com.faceunity.fulivedemo.ui.colorfulcircle.ColorfulCircleView$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] $SwitchMap$com$faceunity$fulivedemo$ui$colorfulcircle$CircleFilledColor$FillMode;

        static {
            int[] iArr = new int[CircleFilledColor.FillMode.values().length];
            $SwitchMap$com$faceunity$fulivedemo$ui$colorfulcircle$CircleFilledColor$FillMode = iArr;
            try {
                iArr[CircleFilledColor.FillMode.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$faceunity$fulivedemo$ui$colorfulcircle$CircleFilledColor$FillMode[CircleFilledColor.FillMode.DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$faceunity$fulivedemo$ui$colorfulcircle$CircleFilledColor$FillMode[CircleFilledColor.FillMode.TRIPLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$faceunity$fulivedemo$ui$colorfulcircle$CircleFilledColor$FillMode[CircleFilledColor.FillMode.QUADRUPLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ColorfulCircleView(Context context) {
        super(context);
        init();
    }

    private void init() {
        Paint paint = new Paint(1);
        this.mPaint1 = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mPaint1.setColor(this.mCircleFillColor.getFillColor1());
        Paint paint2 = new Paint(1);
        this.mPaint2 = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.mPaint2.setColor(this.mCircleFillColor.getFillColor2());
        Paint paint3 = new Paint(1);
        this.mPaint3 = paint3;
        paint3.setStyle(Paint.Style.FILL);
        this.mPaint3.setColor(this.mCircleFillColor.getFillColor3());
        Paint paint4 = new Paint(1);
        this.mPaint4 = paint4;
        paint4.setStyle(Paint.Style.FILL);
        this.mPaint4.setColor(this.mCircleFillColor.getFillColor4());
        this.mBoundRectF = new RectF();
        this.mDefaultSize = getResources().getDimensionPixelSize(R.dimen.x80);
    }

    public CircleFilledColor getCircleFillColor() {
        return this.mCircleFillColor;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        final int max = Math.max(Math.max(getPaddingLeft(), getPaddingTop()), Math.max(getPaddingRight(), getPaddingBottom()));
        final int i = measuredWidth - max;
        final int i2 = measuredHeight - max;
        float f2 = max;
        this.mBoundRectF.set(f2, f2, i, i2);
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new ViewOutlineProvider() { // from class: com.faceunity.fulivedemo.ui.colorfulcircle.ColorfulCircleView.1
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view, Outline outline) {
                    outline.setOval(max, max, i, i2);
                }
            });
        }
        int i3 = AnonymousClass2.$SwitchMap$com$faceunity$fulivedemo$ui$colorfulcircle$CircleFilledColor$FillMode[this.mCircleFillColor.getFillMode().ordinal()];
        if (i3 == 1) {
            canvas.drawArc(this.mBoundRectF, 0.0f, 360.0f, true, this.mPaint1);
            return;
        }
        if (i3 == 2) {
            canvas.drawArc(this.mBoundRectF, 0.0f, 180.0f, true, this.mPaint2);
            canvas.drawArc(this.mBoundRectF, 180.0f, 180.0f, true, this.mPaint1);
            return;
        }
        if (i3 == 3) {
            canvas.drawArc(this.mBoundRectF, 0.0f, 360.0f, true, this.mPaint2);
            canvas.drawArc(this.mBoundRectF, 20.0f, 140.0f, false, this.mPaint3);
            canvas.drawArc(this.mBoundRectF, 200.0f, 140.0f, false, this.mPaint1);
        } else {
            if (i3 != 4) {
                return;
            }
            canvas.drawArc(this.mBoundRectF, 0.0f, 90.0f, true, this.mPaint4);
            canvas.drawArc(this.mBoundRectF, 90.0f, 90.0f, true, this.mPaint3);
            canvas.drawArc(this.mBoundRectF, 180.0f, 90.0f, true, this.mPaint2);
            canvas.drawArc(this.mBoundRectF, 270.0f, 90.0f, true, this.mPaint1);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
            size = this.mDefaultSize;
            size2 = size;
        } else if (mode == Integer.MIN_VALUE) {
            size = this.mDefaultSize;
        } else if (mode2 == Integer.MIN_VALUE) {
            size2 = this.mDefaultSize;
        } else {
            size = measuredWidth;
            size2 = measuredHeight;
        }
        int min = Math.min(size, size2);
        setMeasuredDimension(min, min);
    }

    public void setCircleFillColor(CircleFilledColor circleFilledColor) {
        this.mCircleFillColor = circleFilledColor;
        this.mPaint1.setColor(circleFilledColor.getFillColor1());
        this.mPaint2.setColor(circleFilledColor.getFillColor2());
        this.mPaint3.setColor(circleFilledColor.getFillColor3());
        this.mPaint4.setColor(circleFilledColor.getFillColor4());
        invalidate();
    }

    public ColorfulCircleView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        init();
    }

    public ColorfulCircleView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ColorfulCircleView);
        this.mCircleFillColor = new CircleFilledColor(obtainStyledAttributes.getColor(R.styleable.ColorfulCircleView_fill_color_1, DEFAULT_COLOR), obtainStyledAttributes.getColor(R.styleable.ColorfulCircleView_fill_color_2, DEFAULT_COLOR), obtainStyledAttributes.getColor(R.styleable.ColorfulCircleView_fill_color_3, DEFAULT_COLOR), obtainStyledAttributes.getColor(R.styleable.ColorfulCircleView_fill_color_4, DEFAULT_COLOR), CircleFilledColor.FillMode.ofValue(obtainStyledAttributes.getInt(R.styleable.ColorfulCircleView_fill_mode, CircleFilledColor.FillMode.SINGLE.getValue())));
        obtainStyledAttributes.recycle();
        init();
    }
}
