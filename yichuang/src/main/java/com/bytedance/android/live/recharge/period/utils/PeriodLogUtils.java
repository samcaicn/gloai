package com.bytedance.android.live.recharge.period.utils;

import com.bytedance.android.live.recharge.period.model.DayBonus;
import com.bytedance.android.live.recharge.period.model.SingleCardInfo;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.ChargeDeal;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PeriodLogUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\bj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/recharge/period/utils/PeriodLogUtils;", "", "()V", "KEY_PERIOD_CARD_BUY", "", "KEY_PERIOD_CARD_CLICK", "KEY_PERIOD_CARD_SHOW", "getLoggerParams", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "cardInfo", "Lcom/bytedance/android/live/recharge/period/model/SingleCardInfo;", "logPeriodInfo", "", "event", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.d.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PeriodLogUtils {
    public static final PeriodLogUtils a = new PeriodLogUtils();

    private PeriodLogUtils() {
    }

    public final void a(String str, SingleCardInfo singleCardInfo) {
        l.d(str, "event");
        h.a().a(str, (Map) ZeusTransformUtils.preCheckCast(a(singleCardInfo), Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    private final HashMap<String, String> a(SingleCardInfo singleCardInfo) {
        ChargeDeal chargeDeal;
        List<DayBonus> b;
        ChargeDeal chargeDeal2;
        ChargeDeal chargeDeal3;
        HashMap<String, String> hashMap = new HashMap<>();
        int i = (singleCardInfo == null || singleCardInfo.getCardType() != 1) ? 30 : 7;
        int price = (singleCardInfo == null || (chargeDeal3 = singleCardInfo.getChargeDeal()) == null) ? 1 : chargeDeal3.getPrice();
        int exchangePrice = (singleCardInfo == null || (chargeDeal2 = singleCardInfo.getChargeDeal()) == null) ? 1 : chargeDeal2.getExchangePrice();
        float f = 0.0f;
        if (price != 0 && exchangePrice != 0) {
            f = (price / exchangePrice) - 1;
        }
        int i2 = 0;
        if (singleCardInfo != null && (b = singleCardInfo.b()) != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(b, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                i2 += ((DayBonus) ZeusTransformUtils.preCheckCast(it.next(), DayBonus.class, "com.byted.broadcast.lite")).getBonusCount();
            }
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("card_cycle", String.valueOf(i));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("card_price", String.valueOf(exchangePrice));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("card_return", String.valueOf((singleCardInfo == null || (chargeDeal = singleCardInfo.getChargeDeal()) == null) ? null : Integer.valueOf(chargeDeal.getDiamondCount())));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("card_extra", String.valueOf(i2));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("card_profit", String.valueOf(f));
        return hashMap;
    }
}
