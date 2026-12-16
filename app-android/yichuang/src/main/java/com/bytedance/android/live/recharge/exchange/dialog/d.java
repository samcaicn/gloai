package com.bytedance.android.live.recharge.exchange.dialog;

import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final /* synthetic */ class d {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[ExchangeType.values().length];
        a = iArr;
        iArr[ExchangeType.EXCHANGE_TYPE_FANS.ordinal()] = 1;
        iArr[ExchangeType.EXCHANGE_TYPE_RED_PACKET.ordinal()] = 2;
        iArr[ExchangeType.EXCHANGE_TYPE_LOTTERY.ordinal()] = 3;
        iArr[ExchangeType.EXCHANGE_TYPE_GIFT.ordinal()] = 4;
        iArr[ExchangeType.EXCHANGE_TYPE_FAST_GIFT.ordinal()] = 5;
        iArr[ExchangeType.EXCHANGE_TYPE_GIFT_GUIDE.ordinal()] = 6;
        iArr[ExchangeType.EXCHANGE_TYPE_BARRAGE.ordinal()] = 7;
        int[] iArr2 = new int[ExchangeType.values().length];
        b = iArr2;
        iArr2[ExchangeType.EXCHANGE_TYPE_GIFT.ordinal()] = 1;
        iArr2[ExchangeType.EXCHANGE_TYPE_FAST_GIFT.ordinal()] = 2;
        iArr2[ExchangeType.EXCHANGE_TYPE_GIFT_GUIDE.ordinal()] = 3;
    }
}
