package com.bytedance.android.livesdk.player.vr;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;

/* compiled from: EulerAngle.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/player/vr/EulerAngle;", "", "()V", "quaternion2Euler", "", "", "w", "x", "y", "z", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.g.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class EulerAngle {
    public static final EulerAngle a = new EulerAngle();

    private EulerAngle() {
    }

    public final List<Float> a(float f, float f2, float f3, float f4) {
        float asin;
        float f5 = f2 * f2;
        float f6 = ((f * f2) + (f3 * f4)) * 2.0f;
        float atan2 = (float) Math.atan2(((f * f4) + (f2 * f3)) * 2.0d, 1.0d - (((f4 * f4) + f5) * 2.0d));
        float atan22 = (float) Math.atan2(((f * f3) + (f2 * f4)) * 2.0d, 1.0d - ((f5 + (f3 * f3)) * 2.0d));
        if (Math.abs(f6) >= 1) {
            asin = Math.copySign(1.57075f, f6);
        } else {
            asin = (float) Math.asin(f6);
        }
        return s.b(new Float[]{Float.valueOf((float) Math.toDegrees(atan2)), Float.valueOf((float) Math.toDegrees(atan22)), Float.valueOf((float) Math.toDegrees(asin))});
    }
}
