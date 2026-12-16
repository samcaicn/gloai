package com.bytedance.android.livesdk.gift.platform.core.utils;

import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.gift.platform.business.config.IGiftDialogUIStrategy;
import com.bytedance.android.livesdk.gift.util.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.SetsKt;

/* compiled from: GiftSettingHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0006\u0010\u0003\u001a\u00020\u0001¨\u0006\u0004"}, d2 = {"isChangeTabGiftPanel", "", "isVerticalAndChangeTabPanel", "isVerticalAndChangeTabPanelByFactory", "livegift-impl_release"}, k = 2, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class e {
    public static final boolean a() {
        return ((IGiftDialogUIStrategy) ZeusTransformUtils.preCheckCast(a.c().a(IGiftDialogUIStrategy.class), IGiftDialogUIStrategy.class, "com.byted.broadcast.lite")).g() == 1;
    }

    public static final boolean b() {
        return SetsKt.setOf(new Integer[]{2, 3}).contains(Integer.valueOf(LiveInitSettingKeys.get_LIVE_GIFT_PANEL_STYLE()));
    }

    public static final boolean c() {
        return ((IGiftDialogUIStrategy) ZeusTransformUtils.preCheckCast(a.c().a(IGiftDialogUIStrategy.class), IGiftDialogUIStrategy.class, "com.byted.broadcast.lite")).b() == 1 && ((IGiftDialogUIStrategy) ZeusTransformUtils.preCheckCast(a.c().a(IGiftDialogUIStrategy.class), IGiftDialogUIStrategy.class, "com.byted.broadcast.lite")).g() == 1;
    }
}
