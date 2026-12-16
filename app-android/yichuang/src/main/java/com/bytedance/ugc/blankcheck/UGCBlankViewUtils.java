package com.bytedance.ugc.blankcheck;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: UGCBlankViewUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/ugc/blankcheck/UGCBlankViewUtils;", "", "()V", "assertVisible", "", "view", "Landroid/view/View;", "checkDrawable", "", "drawable", "Landroid/graphics/drawable/Drawable;", "ugc-blank-check_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ugc.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class UGCBlankViewUtils {
    public static final UGCBlankViewUtils a = new UGCBlankViewUtils();

    private UGCBlankViewUtils() {
    }

    public final boolean a(View view) {
        l.d(view, "view");
        return view.getVisibility() != 0 || ((double) view.getAlpha()) < 0.05d || ((double) view.getScaleX()) < 0.01d || ((double) view.getScaleY()) < 0.01d;
    }

    public final int a(Drawable drawable) {
        while (ZeusTransformUtils.instanceOf(drawable, StateListDrawable.class)) {
            drawable = ((StateListDrawable) ZeusTransformUtils.preCheckCast(drawable, StateListDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCurrent();
        }
        if (drawable == null) {
            return 0;
        }
        if (ZeusTransformUtils.instanceOf(drawable, ColorDrawable.class)) {
            int color = ((ColorDrawable) ZeusTransformUtils.preCheckCast(drawable, ColorDrawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getColor();
            if (Color.alpha(color) < 5) {
                return 0;
            }
            int red = Color.red(color);
            int green = Color.green(color);
            int blue = Color.blue(color);
            if (red > 240 && green > 240 && blue > 240) {
                return 2;
            }
        }
        return 1;
    }
}
