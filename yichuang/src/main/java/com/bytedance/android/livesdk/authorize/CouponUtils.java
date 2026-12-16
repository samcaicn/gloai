package com.bytedance.android.livesdk.authorize;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: CouponUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/authorize/CouponUtils;", "", "()V", "COUPON_TYPE_22", "", "COUPON_TYPE_26", "getCouponInfo", "Lkotlin/Pair;", "", "type", "threshold", "amount", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.authorize.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CouponUtils {
    public static final CouponUtils a = new CouponUtils();

    private CouponUtils() {
    }

    public final kotlin.n<String, String> a(int i, int i2, int i3) {
        String valueOf;
        String str = "";
        if (i == 22) {
            str = "减" + i3 + "优惠券";
            valueOf = String.valueOf(i3);
        } else if (i == 26) {
            str = "满" + i2 + "减" + i3 + "优惠券";
            valueOf = String.valueOf(i3);
        } else {
            new kotlin.n("", "");
            valueOf = "";
        }
        return new kotlin.n<>(str, valueOf);
    }
}
