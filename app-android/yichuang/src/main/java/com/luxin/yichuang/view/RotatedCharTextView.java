package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RotatedCharTextView extends AppCompatTextView {
    public String a;

    public RotatedCharTextView(Context context) {
        super(context);
        this.a = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        if (this.a.isEmpty()) {
            super/*android.widget.TextView*/.onDraw(canvas);
            return;
        }
        TextPaint paint = getPaint();
        paint.setColor(getCurrentTextColor());
        paint.setTextSize(getTextSize());
        float height = getHeight() / 2.0f;
        float f2 = 0.0f;
        for (int i = 0; i < this.a.length(); i++) {
            f2 += paint.measureText(String.valueOf(this.a.charAt(i)));
        }
        float width = (getWidth() - f2) / 2.0f;
        for (int i2 = 0; i2 < this.a.length(); i2++) {
            String valueOf = String.valueOf(this.a.charAt(i2));
            float measureText = paint.measureText(valueOf);
            canvas.save();
            canvas.rotate(90.0f, (measureText / 2.0f) + width, height);
            canvas.drawText(valueOf, width, height - ((paint.descent() + paint.ascent()) / 2.0f), paint);
            canvas.restore();
            width += measureText;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.a = charSequence.toString();
        super/*android.widget.TextView*/.setText("", bufferType);
    }

    public RotatedCharTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = "";
    }
}
