package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.helper;

import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.bytedance.android.livesdk.gift.model.c;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManager;
import com.bytedance.android.livesdk.gift.util.f;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: CustomGiftHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0014\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/helper/CustomGiftHelper;", "", "()V", "canShowCustomGift", "", "gift", "Lcom/bytedance/android/livesdk/gift/model/Gift;", "getGiftExtraInfo", "Lcom/bytedance/android/livesdk/gift/model/GiftExtraInfo;", "getRelateGift", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CustomGiftHelper {
    public static final CustomGiftHelper a = new CustomGiftHelper();

    private CustomGiftHelper() {
    }

    @JvmStatic
    public static final GiftExtraInfo a(c cVar) {
        Map<String, GiftExtraInfo> a2 = glide.a();
        if (cVar == null || a2 == null) {
            return null;
        }
        return (GiftExtraInfo) ZeusTransformUtils.preCheckCast(a2.get(String.valueOf(cVar.d())), GiftExtraInfo.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final c b(c cVar) {
        GiftExtraInfo a2;
        if (!a.c(cVar) || (a2 = a(cVar)) == null || a2.subscribeGiftPackInfo == null) {
            return null;
        }
        SubscribeGiftPackInfo subscribeGiftPackInfo = a2.subscribeGiftPackInfo;
        return GiftManager.inst().findGiftById(subscribeGiftPackInfo != null ? subscribeGiftPackInfo.relatedGiftId : 0L);
    }

    public final boolean c(c cVar) {
        GiftExtraInfo a2 = a(cVar);
        if (a2 == null || a2.subscribeGiftPackInfo == null) {
            return false;
        }
        SubscribeGiftPackInfo subscribeGiftPackInfo = a2.subscribeGiftPackInfo;
        return (subscribeGiftPackInfo != null ? subscribeGiftPackInfo.leftScores : 0) > 0;
    }
}
