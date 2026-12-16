package com.faceunity.fulivedemo.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.example.faceunitytest.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class XfermodeRadioButton extends AppCompatRadioButton {
    private int baseLineY;
    private Paint mMyRadioButtonPaint;
    private int textColorXfermodeChecked;
    private int textColorXfermodeNormal;
    private int textSizeXfermode;
    private String textXfermode;
    private int textXfermodeWidth;

    public XfermodeRadioButton(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        super/*android.widget.RadioButton*/.onDraw(canvas);
        canvas.drawText(this.textXfermode, (getMeasuredWidth() - this.textXfermodeWidth) / 2, this.baseLineY, this.mMyRadioButtonPaint);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMeasure(int i, int i2) {
        super/*android.widget.RadioButton*/.onMeasure(i, i2);
        this.textXfermodeWidth = (int) this.mMyRadioButtonPaint.measureText(this.textXfermode);
        Paint.FontMetrics fontMetrics = this.mMyRadioButtonPaint.getFontMetrics();
        this.baseLineY = ((int) ((getMeasuredHeight() - fontMetrics.top) - fontMetrics.bottom)) / 2;
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setChecked(boolean z) {
        super/*android.widget.RadioButton*/.setChecked(z);
        Paint paint = this.mMyRadioButtonPaint;
        if (paint != null) {
            paint.setColor(z ? this.textColorXfermodeChecked : this.textColorXfermodeNormal);
            this.mMyRadioButtonPaint.setXfermode(new PorterDuffXfermode(z ? PorterDuff.Mode.SRC_ATOP : PorterDuff.Mode.XOR));
        }
    }

    public XfermodeRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.radioButtonStyle);
    }

    public XfermodeRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.textColorXfermodeNormal = -1;
        this.textColorXfermodeChecked = -1727721708;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.xfermode_radio_btn, i, 0);
        this.textXfermode = obtainStyledAttributes.getString(R.styleable.xfermode_radio_btn_text_xfermode);
        this.textSizeXfermode = obtainStyledAttributes.getDimensionPixelSize(R.styleable.xfermode_radio_btn_text_size_xfermode, (int) TypedValue.applyDimension(2, 12.0f, context.getResources().getDisplayMetrics()));
        obtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.mMyRadioButtonPaint = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.XOR));
        this.mMyRadioButtonPaint.setColor(this.textColorXfermodeNormal);
        this.mMyRadioButtonPaint.setTextSize(this.textSizeXfermode);
        this.mMyRadioButtonPaint.setAntiAlias(true);
        setButtonDrawable(new StateListDrawable());
    }
}
