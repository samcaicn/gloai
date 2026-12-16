package com.bytedance.android.livesdk.gift.platform.business.config;

import com.bytedance.android.live.recharge.util.LiveRechargeUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import kotlin.Metadata;

/* compiled from: GiftStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/config/DouyinGiftDialogUIStrategy;", "Lcom/bytedance/android/livesdk/gift/platform/business/config/DefaultGiftDialogUIStrategy;", "()V", "getDiamondExchangeEnable", "", "getFirstRechargeStyle", "", "getShowCashExchangeWidget", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.a.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DouyinGiftDialogUIStrategy extends DefaultGiftDialogUIStrategy {
    @Override // com.bytedance.android.livesdk.gift.platform.business.config.DefaultGiftDialogUIStrategy, com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogUIStrategy
    public int d() {
        return 1;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.DefaultGiftDialogUIStrategy, com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogUIStrategy
    public boolean f() {
        return LiveRechargeUtils.a.a();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.config.DefaultGiftDialogUIStrategy, com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogUIStrategy
    public boolean h() {
        return LiveRechargeUtils.a.b();
    }
}
