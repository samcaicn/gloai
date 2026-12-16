package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.shadow.text.v;
import com.lynx.tasm.behavior.shadow.text.z;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TextHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class s {
    public static TextPaint a(com.lynx.tasm.behavior.j jVar, r rVar, z.b bVar) throws v.b {
        return a(rVar, b((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), rVar, (z.b) ZeusTransformUtils.wrapperContextForParams(bVar, z.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    public static TextPaint a(r rVar, Typeface typeface) throws v.b {
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(rVar.n);
        String str = rVar.s;
        if (TextUtils.isEmpty(str)) {
            if (com.lynx.tasm.utils.c.a()) {
                textPaint.setTypeface(com.lynx.tasm.utils.c.b());
            }
        } else {
            if (typeface == null) {
                throw new v.b(str);
            }
            textPaint.setTypeface(typeface);
        }
        if (rVar.l != 1.0E21f && Build.VERSION.SDK_INT >= 21) {
            textPaint.setLetterSpacing(rVar.l / textPaint.getTextSize());
        }
        if ((rVar.u & 1) != 0) {
            textPaint.setUnderlineText(true);
        }
        if ((rVar.u & 2) != 0) {
            textPaint.setStrikeThruText(true);
        }
        if (rVar.t != null) {
            textPaint.setShadowLayer(rVar.t.d, rVar.t.b, rVar.t.c, rVar.t.a);
        }
        return textPaint;
    }

    public static Typeface b(com.lynx.tasm.behavior.j jVar, r rVar, z.b bVar) {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str = rVar.s;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return z.a(jVar2, str, rVar.a());
    }
}
