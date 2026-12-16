package com.bytedance.android.live.recharge.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ExchangeType.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/recharge/model/ExchangeType;", "", "(Ljava/lang/String;I)V", "EXCHANGE_TYPE_GIFT", "EXCHANGE_TYPE_FAST_GIFT", "EXCHANGE_TYPE_GIFT_GUIDE", "EXCHANGE_TYPE_FANS", "EXCHANGE_TYPE_RED_PACKET", "EXCHANGE_TYPE_LOTTERY", "EXCHANGE_TYPE_BARRAGE", "liverecharge-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.recharge.model.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum ExchangeType {
    EXCHANGE_TYPE_GIFT,
    EXCHANGE_TYPE_FAST_GIFT,
    EXCHANGE_TYPE_GIFT_GUIDE,
    EXCHANGE_TYPE_FANS,
    EXCHANGE_TYPE_RED_PACKET,
    EXCHANGE_TYPE_LOTTERY,
    EXCHANGE_TYPE_BARRAGE;

    public static ExchangeType valueOf(String str) {
        return (ExchangeType) ZeusTransformUtils.preCheckCast(Enum.valueOf(ExchangeType.class, str), ExchangeType.class, "com.byted.broadcast.lite");
    }
}
