package com.bytedance.android.livesdk.gift.platform.core.ui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class SpecialCombView extends View {
    private static final int ANGLE_360 = 360;
    private static final float PROGRESS_START_ANGLE = -90.0f;
    private int bgColor;
    private RectF bordRectF;
    private LinearGradient bordShader;
    private ValueAnimator borderAnimator;
    private float borderWidth;
    private Bitmap combBitmap;
    private Rect combBmRect;
    private RectF combDrawRectF;
    private Paint mPaint;
    private float progress;
    private float radius;
    private TextPaint textPaint;
    private int time;
    private String timeStr;
    private int totalTimeCount;
    private float viewHeight;
    private LinearGradient viewShader;
    private float viewWidth;

    public SpecialCombView(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.timeStr = "1s";
        this.progress = 0.0f;
        init();
    }

    public SpecialCombView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.timeStr = "1s";
        this.progress = 0.0f;
        init();
    }

    public SpecialCombView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.timeStr = "1s";
        this.progress = 0.0f;
        init();
    }

    private void init() {
        this.viewWidth = measureWidth();
        this.viewHeight = measureHeight();
        float dimension = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_special_comb_progress_border_width, "dimen", "ttlive_special_comb_progress_border_width"));
        this.borderWidth = dimension;
        this.radius = (this.viewWidth - (dimension * 2.0f)) / 2.0f;
        float f = dimension / 2.0f;
        float f2 = this.viewWidth;
        this.bordRectF = new RectF(f, f, f2 - f, f2 - f);
        this.combBitmap = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_combo, "drawable", "ttlive_ic_combo"));
        this.combBmRect = new Rect(0, 0, this.combBitmap.getWidth(), this.combBitmap.getHeight());
        float a = an.a(11.0f);
        this.combDrawRectF = new RectF(a, a, this.viewWidth - a, this.viewHeight - a);
        this.mPaint = new Paint();
        TextPaint textPaint = new TextPaint();
        this.textPaint = textPaint;
        textPaint.setAntiAlias(true);
        this.textPaint.setTextAlign(Paint.Align.CENTER);
        this.textPaint.setColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_special_comb_view_text_color, "color", "ttlive_special_comb_view_text_color")));
        this.textPaint.setTextSize(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_special_comb_text_size, "dimen", "ttlive_special_comb_text_size")));
        this.bordShader = new LinearGradient(0.0f, 0.0f, this.viewWidth, this.viewHeight, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_special_comb_bord_start_color, "color", "ttlive_special_comb_bord_start_color")), ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_special_comb_bord_end_color, "color", "ttlive_special_comb_bord_end_color")), Shader.TileMode.CLAMP);
        this.viewShader = new LinearGradient(this.viewWidth, 0.0f, 0.0f, this.viewHeight, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_special_comb_view_start_color, "color", "ttlive_special_comb_view_start_color")), ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_special_comb_view_end_color, "color", "ttlive_special_comb_view_end_color")), Shader.TileMode.CLAMP);
        this.bgColor = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_special_comb_background_color, "color", "ttlive_special_comb_background_color"));
    }

    public void setCircleBackgroundColor(int i, int i2) {
        this.viewShader = new LinearGradient(this.viewWidth, 0.0f, 0.0f, this.viewHeight, i, i2, Shader.TileMode.CLAMP);
    }

    public void setProgressColor(int i, int i2) {
        this.bordShader = new LinearGradient(0.0f, 0.0f, this.viewWidth, this.viewHeight, i, i2, Shader.TileMode.CLAMP);
    }

    public void setCountDownTime(int i) {
        this.totalTimeCount = i;
    }

    public float getProgress() {
        return this.progress;
    }

    public void setProgress(float f) {
        this.progress = f;
        this.time = ((int) ((f / 360.0f) * this.totalTimeCount)) + 1;
        this.timeStr = String.valueOf(this.time) + "s";
        invalidate();
    }

    private float measureWidth() {
        return ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_special_comb_view_width, "dimen", "ttlive_special_comb_view_width"));
    }

    private float measureHeight() {
        return ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_special_comb_view_height, "dimen", "ttlive_special_comb_view_height"));
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension((int) measureWidth(), (int) measureHeight());
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        this.mPaint.reset();
        this.mPaint.setAntiAlias(true);
        this.mPaint.setColor(this.bgColor);
        float f = this.viewWidth;
        canvas.drawCircle(f / 2.0f, this.viewHeight / 2.0f, f / 2.0f, this.mPaint);
        this.mPaint.reset();
        this.mPaint.setAntiAlias(true);
        this.mPaint.setShader(this.bordShader);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setStrokeWidth(this.borderWidth);
        canvas.drawArc(this.bordRectF, PROGRESS_START_ANGLE, -this.progress, false, this.mPaint);
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setShader(this.viewShader);
        canvas.drawCircle(this.viewWidth / 2.0f, this.viewHeight / 2.0f, this.radius, this.mPaint);
        canvas.drawBitmap(this.combBitmap, this.combBmRect, this.combDrawRectF, this.mPaint);
    }

    public void startScaleAnim(long j, Animator.AnimatorListener animatorListener) {
        animateBorderView(j, (Animator.AnimatorListener) ZeusTransformUtils.wrapperContextForParams(animatorListener, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
    }

    public void endScaleAnim() {
        ValueAnimator valueAnimator = this.borderAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.borderAnimator.end();
    }

    private void animateBorderView(long j, Animator.AnimatorListener animatorListener) {
        Animator.AnimatorListener animatorListener2 = (Animator.AnimatorListener) ZeusTransformUtils.wrapperContextForParams(animatorListener, Animator.AnimatorListener.class, "com.byted.broadcast.lite");
        if (this.borderAnimator == null) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.borderAnimator = ofFloat;
            if (animatorListener2 != null) {
                ofFloat.addListener(animatorListener2);
            }
            this.borderAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.gift.platform.core.ui.SpecialCombView.1
                private float a(float f) {
                    float f2;
                    float f3;
                    double d = f;
                    if (d <= 0.1d) {
                        f2 = -f;
                        f3 = 1.1f;
                    } else if (d <= 0.3333d) {
                        f2 = f * 0.4286f;
                        f3 = 0.9571f;
                    } else if (d <= 0.4333d) {
                        f2 = -f;
                        f3 = 1.4333f;
                    } else if (d <= 0.6667d) {
                        f2 = f * 0.4286f;
                        f3 = 0.8143f;
                    } else if (d <= 0.7667d) {
                        f2 = -f;
                        f3 = 1.76667f;
                    } else {
                        f2 = f * 0.4286f;
                        f3 = 0.6714f;
                    }
                    return f2 + f3;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float a = a(valueAnimator.getAnimatedFraction());
                    SpecialCombView.this.setScaleX(a);
                    SpecialCombView.this.setScaleY(a);
                    SpecialCombView.this.invalidate();
                }
            });
            this.borderAnimator.setDuration(j);
        }
        if (this.borderAnimator.isRunning()) {
            this.borderAnimator.cancel();
            setScaleX(1.0f);
            setScaleY(1.0f);
        }
        this.borderAnimator.start();
    }

    public void release() {
        ValueAnimator valueAnimator = this.borderAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.borderAnimator.removeAllUpdateListeners();
            this.borderAnimator.removeAllListeners();
            this.borderAnimator = null;
        }
    }
}
