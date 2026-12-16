package com.bytedance.android.livesdk.broadcast.lottery.model;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LotteryInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"timeRemainInSecond", "", "Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;", "getTimeRemainInSecond", "(Lcom/bytedance/android/livesdk/broadcast/lottery/model/LotteryInfo;)J", "livesdk_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class j {
    public static final long a(LotteryInfo lotteryInfo) {
        l.d(lotteryInfo, "$this$timeRemainInSecond");
        return lotteryInfo.getDrawTime() - lotteryInfo.getCurrentTime();
    }
}
