package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MaterialButtonBackgroundDrawable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class a extends RippleDrawable {
    /* JADX INFO: Access modifiers changed from: package-private */
    public a(ColorStateList colorStateList, InsetDrawable insetDrawable, Drawable drawable) {
        super(colorStateList, insetDrawable, drawable);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (getDrawable(0) != null) {
            ((GradientDrawable) ZeusTransformUtils.preCheckCast(((LayerDrawable) ZeusTransformUtils.preCheckCast(((InsetDrawable) ZeusTransformUtils.preCheckCast(getDrawable(0), InsetDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(), LayerDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getDrawable(0), GradientDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setColorFilter(colorFilter);
        }
    }
}
