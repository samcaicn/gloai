package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Rect;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* compiled from: LynxTextGradientSpan.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class m extends MetricAffectingSpan {
    private Rect a = new Rect();
    private final com.lynx.tasm.behavior.ui.a.a b;

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
    }

    public m(com.lynx.tasm.behavior.ui.a.a aVar) {
        this.b = aVar;
    }

    public void a(Rect rect) {
        this.a.set(rect);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (this.a.width() == 0 || this.a.height() == 0) {
            return;
        }
        this.b.setBounds(this.a);
        textPaint.setShader(this.b.f());
    }
}
