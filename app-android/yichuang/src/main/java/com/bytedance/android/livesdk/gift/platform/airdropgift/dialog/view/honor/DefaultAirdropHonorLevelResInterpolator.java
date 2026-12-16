package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor;

import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ILiveAirdropGiftHonorLevelResInterpolator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/honor/DefaultAirdropHonorLevelResInterpolator;", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/honor/ILiveAirdropGiftHonorLevelResInterpolator;", "()V", "getDetailBtnViewId", "", "getHonorDividerViewId", "getLayoutId", "getLeftLevelImageViewId", "getLevelUpEffectGroupViewId", "getLevelUpEffectTvViewId", "getLiveGiftHonorProgressViewId", "getNeedLabelViewId", "getZeroPayCountTipsViewId", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DefaultAirdropHonorLevelResInterpolator implements ILiveAirdropGiftHonorLevelResInterpolator {
    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.ILiveAirdropGiftHonorLevelResInterpolator
    public int a() {
        return ZeusTransformUtils.mapRes(R.id.detail_btn, "id", "detail_btn");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.ILiveAirdropGiftHonorLevelResInterpolator
    public int b() {
        return ZeusTransformUtils.mapRes(R.id.levelup_effect, "id", "levelup_effect");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.ILiveAirdropGiftHonorLevelResInterpolator
    public int c() {
        return ZeusTransformUtils.mapRes(R.id.levelup_effect_text, "id", "levelup_effect_text");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.ILiveAirdropGiftHonorLevelResInterpolator
    public int d() {
        return ZeusTransformUtils.mapRes(R.id.honor_progress, "id", "honor_progress");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.ILiveAirdropGiftHonorLevelResInterpolator
    public int e() {
        return ZeusTransformUtils.mapRes(R.id.need_label, "id", "need_label");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.ILiveAirdropGiftHonorLevelResInterpolator
    public int f() {
        return ZeusTransformUtils.mapRes(R.id.left_level_img, "id", "left_level_img");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.ILiveAirdropGiftHonorLevelResInterpolator
    public int g() {
        return ZeusTransformUtils.mapRes(R.id.zeropay_tips, "id", "zeropay_tips");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.ILiveAirdropGiftHonorLevelResInterpolator
    public int h() {
        return ZeusTransformUtils.mapRes(R.id.gift_honor_divider, "id", "gift_honor_divider");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftResInterpolator
    public int i() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_airdrop_gift_honor_level_view, "layout", "ttlive_airdrop_gift_honor_level_view");
    }
}
