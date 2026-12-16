package com.bytedance.android.livesdk.pannel.utils;

import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: StyleUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/pannel/utils/StyleUtils;", "", "()V", "getStandardTheme", "", "isLandscape", "", "isPad", "panel_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.pannel.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class StyleUtils {
    public static final StyleUtils a = new StyleUtils();

    private StyleUtils() {
    }

    public final int a(boolean z, boolean z2) {
        if (z2) {
            return ZeusTransformUtils.mapRes(R.style.ttlive_standard_dialog_hd_theme, "style", "ttlive_standard_dialog_hd_theme");
        }
        if (z) {
            return ZeusTransformUtils.mapRes(R.style.ttlive_standard_dialog_right_theme, "style", "ttlive_standard_dialog_right_theme");
        }
        return ZeusTransformUtils.mapRes(R.style.ttlive_standard_dialog_bottom_theme, "style", "ttlive_standard_dialog_bottom_theme");
    }
}
