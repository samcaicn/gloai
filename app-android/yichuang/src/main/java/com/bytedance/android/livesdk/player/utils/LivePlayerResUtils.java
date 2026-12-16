package com.bytedance.android.livesdk.player.utils;

import android.content.res.Resources;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LivePlayerResUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\b\u0010\b\u001a\u00020\u0006H\u0007J\b\u0010\t\u001a\u00020\u0006H\u0007J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/player/utils/LivePlayerResUtils;", "", "()V", "DIP_UPPER", "", "dp2Px", "", "dp", "getScreenHeight", "getScreenWidth", "px2Dp", "px", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.e.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerResUtils {
    public static final LivePlayerResUtils a = new LivePlayerResUtils();

    private LivePlayerResUtils() {
    }

    @JvmStatic
    public static final int a() {
        Resources system = Resources.getSystem();
        l.c(system, "Resources.getSystem()");
        return system.getDisplayMetrics().heightPixels;
    }

    @JvmStatic
    public static final int b() {
        Resources system = Resources.getSystem();
        l.c(system, "Resources.getSystem()");
        return system.getDisplayMetrics().widthPixels;
    }

    public final int a(float f) {
        Resources system = Resources.getSystem();
        l.c(system, "Resources.getSystem()");
        return (int) ((f * system.getDisplayMetrics().density) + 0.5f);
    }
}
