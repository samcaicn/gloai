package com.bytedance.android.live.profit.lottery;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.live.model.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LotteryConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0006R\u0011\u0010\u0013\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0006R\u0011\u0010\u0015\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0006R\u0011\u0010\u0017\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001a8BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0002\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/live/profit/lottery/LotteryConfig;", "", "()V", "anchorCreatePageUri", "", "getAnchorCreatePageUri", "()Ljava/lang/String;", "anchorDetailPageUri", "getAnchorDetailPageUri", "audienceResultPageUri", "getAudienceResultPageUri", "audienceWaitPageUri", "getAudienceWaitPageUri", "isEnabled", "", "()Z", "isRedDotEnabled", "networkErrorString", "getNetworkErrorString", "rejectedMessageString", "getRejectedMessageString", "rejectedTitleString", "getRejectedTitleString", "reviewingString", "getReviewingString", "settingKey", "Lcom/bytedance/android/livesdk/live/model/LotteryConfig;", "settingKey$annotations", "getSettingKey", "()Lcom/bytedance/android/livesdk/live/model/LotteryConfig;", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.profit.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LotteryConfig {
    public static final LotteryConfig a = new LotteryConfig();

    private LotteryConfig() {
    }

    private final c b() {
        SettingKey<c> settingKey = LiveConfigSettingKeys.LOTTERY_CONFIG;
        l.b(settingKey, "LiveConfigSettingKeys.LOTTERY_CONFIG");
        return (c) ZeusTransformUtils.preCheckCast(settingKey.getValue(), c.class, "com.byted.broadcast.lite");
    }

    public final boolean a() {
        c b = b();
        return (b != null ? b.a : 1) == 1;
    }
}
