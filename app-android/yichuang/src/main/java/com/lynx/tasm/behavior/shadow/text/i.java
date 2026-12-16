package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: FontFamilySpan.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i extends MetricAffectingSpan {
    private Typeface a;

    public i(Typeface typeface) {
        this.a = typeface;
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        Typeface typeface = this.a;
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        Typeface typeface = this.a;
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((i) ZeusTransformUtils.preCheckCast(obj, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a);
    }

    public int hashCode() {
        int style = this.a.getStyle() + 31 + 31;
        return Build.VERSION.SDK_INT >= 28 ? style + this.a.getWeight() + 31 : style;
    }
}
