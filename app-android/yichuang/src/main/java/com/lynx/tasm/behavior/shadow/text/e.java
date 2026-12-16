package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.text.style.LineHeightSpan;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CustomLineHeightSpan.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e implements LineHeightSpan {
    private final int a;
    private final boolean b;

    public e(float f, boolean z) {
        this.a = (int) Math.ceil(f);
        this.b = z;
    }

    public boolean equals(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, e.class)) {
            return this.a == ((e) ZeusTransformUtils.preCheckCast(obj, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a;
        }
        return false;
    }

    public int hashCode() {
        return this.a + 31;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.b) {
            int i5 = fontMetricsInt.descent - fontMetricsInt.ascent;
            int i6 = this.a;
            int i7 = (i6 - i5) / 2;
            fontMetricsInt.ascent -= i7;
            fontMetricsInt.descent += (i6 - i7) - i5;
            if (fontMetricsInt.descent < 0) {
                fontMetricsInt.ascent -= fontMetricsInt.descent;
                fontMetricsInt.descent = 0;
            }
            if (fontMetricsInt.ascent > 0) {
                fontMetricsInt.descent -= fontMetricsInt.ascent;
                fontMetricsInt.ascent = 0;
            }
            for (o oVar : (o[]) ((SpannableStringBuilder) ZeusTransformUtils.preCheckCast(charSequence2, SpannableStringBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSpans(i, i2, o.class)) {
                oVar.a(fontMetricsInt);
            }
            return;
        }
        int i8 = fontMetricsInt.descent;
        int i9 = this.a;
        if (i8 > i9) {
            int min = Math.min(i9, fontMetricsInt.descent);
            fontMetricsInt.descent = min;
            fontMetricsInt.bottom = min;
            fontMetricsInt.ascent = 0;
            fontMetricsInt.top = 0;
            return;
        }
        if ((-fontMetricsInt.ascent) + fontMetricsInt.descent > this.a) {
            fontMetricsInt.bottom = fontMetricsInt.descent;
            int i10 = (-this.a) + fontMetricsInt.descent;
            fontMetricsInt.ascent = i10;
            fontMetricsInt.top = i10;
            return;
        }
        if ((-fontMetricsInt.ascent) + fontMetricsInt.bottom > this.a) {
            fontMetricsInt.top = fontMetricsInt.ascent;
            fontMetricsInt.bottom = fontMetricsInt.ascent + this.a;
            return;
        }
        if ((-fontMetricsInt.top) + fontMetricsInt.bottom > this.a) {
            fontMetricsInt.top = fontMetricsInt.bottom - this.a;
            return;
        }
        int round = Math.round((r5 - ((-fontMetricsInt.top) + fontMetricsInt.bottom)) / 2.0f);
        int round2 = Math.round((this.a - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2.0f);
        fontMetricsInt.top -= round;
        fontMetricsInt.bottom += round;
        fontMetricsInt.ascent -= round2;
        fontMetricsInt.descent += round2;
    }
}
