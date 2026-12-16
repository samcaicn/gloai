package com.bytedance.android.livesdk.gift.middleware.config;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.config.DefaultGiftDialogStrategy;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DouyinGiftDialogStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/middleware/config/DouyinGiftDialogStrategy;", "Lcom/bytedance/android/livesdk/gift/platform/business/config/DefaultGiftDialogStrategy;", "()V", "processGiftContinued", "", "processHonorLevelShow", "liveOrientation", "", "isOuterShow", "processTopDefaultView", "isLogin", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.middleware.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DouyinGiftDialogStrategy extends DefaultGiftDialogStrategy {
    @Override // com.bytedance.android.livesdk.gift.platform.business.config.DefaultGiftDialogStrategy, com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public boolean a(int i, boolean z) {
        return !z;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.DefaultGiftDialogStrategy, com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public boolean a(boolean z, int i) {
        return !z;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.DefaultGiftDialogStrategy, com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogStrategy
    public boolean a() {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_GIFT_DIALOG_STYLE;
        l.b(settingKey, "LiveSettingKeys.LIVE_GIFT_DIALOG_STYLE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        return num == null || num.intValue() != 1;
    }
}
