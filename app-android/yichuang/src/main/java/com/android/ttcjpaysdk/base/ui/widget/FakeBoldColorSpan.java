package com.android.ttcjpaysdk.base.ui.widget;

import android.graphics.Color;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ForegroundColorSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: FakeBoldColorSpan.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/widget/FakeBoldColorSpan;", "Landroid/text/style/ForegroundColorSpan;", "strokeWidth", "", "color", "", "(FI)V", "getColor", "()I", "getStrokeWidth", "()F", "updateDrawState", "", "ds", "Landroid/text/TextPaint;", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FakeBoldColorSpan extends ForegroundColorSpan {
    private final int color;
    private final float strokeWidth;

    public FakeBoldColorSpan() {
        this(0.0f, 0, 3, null);
    }

    public FakeBoldColorSpan(float f, int i) {
        super(i);
        this.strokeWidth = f;
        this.color = i;
    }

    public /* synthetic */ FakeBoldColorSpan(float f, int i, int i2, g gVar) {
        this((i2 & 1) != 0 ? 0.5f : f, (i2 & 2) != 0 ? Color.parseColor("#161823") : i);
    }

    public final int getColor() {
        return this.color;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    @Override // android.text.style.ForegroundColorSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds) {
        super.updateDrawState(ds);
        if (ds != null) {
            ds.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        if (ds != null) {
            ds.setStrokeWidth(this.strokeWidth);
        }
    }
}
