package com.bytedance.android.livesdk.gift.middleware.config;

import com.bytedance.android.livesdk.gift.platform.business.config.DefaultGiftVerticalAndChangeTabDialogUIStrategy;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigStore;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogUIStrategy;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftStrategy;
import com.bytedance.android.livesdk.gift.platform.business.res.DefaultVerticalAndChangeBottomPositionResInterpolator;
import com.bytedance.android.livesdk.gift.platform.business.res.ILiveBaseGiftPanelResInterpolator;
import com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftListResInterpolator;
import com.bytedance.android.livesdk.gift.platform.business.res.VerticalGiftListInterpolator;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: DouyinConfigFactory.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/gift/middleware/config/DouyinChangeTabAndVerticalConfigFactory;", "Lcom/bytedance/android/livesdk/gift/middleware/config/DouyinConfigFactory;", "()V", "create", "Lcom/bytedance/android/livesdk/gift/platform/business/config/GiftConfigStore;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.middleware.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DouyinChangeTabAndVerticalConfigFactory extends DouyinConfigFactory {
    @Override // com.bytedance.android.livesdk.gift.middleware.config.DouyinConfigFactory, com.bytedance.android.livesdk.gift.platform.business.config.DefaultConfigFactory, com.bytedance.android.livesdk.gift.platform.business.config.IGiftConfigFactory
    public GiftConfigStore a() {
        return super.a().a(ILiveGiftListResInterpolator.class, (IGiftStrategy) ZeusTransformUtils.preCheckCast(new VerticalGiftListInterpolator(), IGiftStrategy.class, "com.byted.broadcast.lite")).a(ILiveBaseGiftPanelResInterpolator.class, (IGiftStrategy) ZeusTransformUtils.preCheckCast(new DefaultVerticalAndChangeBottomPositionResInterpolator(), IGiftStrategy.class, "com.byted.broadcast.lite")).a(IGiftDialogUIStrategy.class, (IGiftStrategy) ZeusTransformUtils.preCheckCast(new DefaultGiftVerticalAndChangeTabDialogUIStrategy(), IGiftStrategy.class, "com.byted.broadcast.lite"));
    }
}
