package com.bytedance.android.livesdk.gift.platform.business.res;

import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ILiveGiftBottomResInterpolator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\u000b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\b\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0004H\u0016¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/res/DefaultBottomResInterpolator;", "Lcom/bytedance/android/livesdk/gift/platform/business/res/ILiveGiftBottomResInterpolator;", "()V", "getChargeArrowIvId", "", "getChargeButtonId", "getDiamondIvId", "getDiamondTvId", "getLayoutId", "getRechargeGuideButtonTvId", "getRechargeGuideHintTvId", "getRechargeLyViewId", "getSendGroupCountRtlTvId", "getSendGroupCountTvId", "getSendRepeatSpecialCombViewId", "getSendViewId", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DefaultBottomResInterpolator implements ILiveGiftBottomResInterpolator {
    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftBottomResInterpolator
    public int a() {
        return ZeusTransformUtils.mapRes(R.id.recharge_guide_hint, "id", "recharge_guide_hint");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftBottomResInterpolator
    public int b() {
        return ZeusTransformUtils.mapRes(R.id.recharge_guide_button, "id", "recharge_guide_button");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftBottomResInterpolator
    public int c() {
        return ZeusTransformUtils.mapRes(R.id.recharge_layout, "id", "recharge_layout");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftBottomResInterpolator
    public int d() {
        return ZeusTransformUtils.mapRes(R.id.tv_diamond, "id", "tv_diamond");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftBottomResInterpolator
    public int e() {
        return ZeusTransformUtils.mapRes(R.id.iv_diamond, "id", "iv_diamond");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftBottomResInterpolator
    public int f() {
        return ZeusTransformUtils.mapRes(R.id.charge_btn, "id", "charge_btn");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftBottomResInterpolator
    public int g() {
        return ZeusTransformUtils.mapRes(R.id.charge_arrow, "id", "charge_arrow");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftBottomResInterpolator
    public int h() {
        return ZeusTransformUtils.mapRes(R.id.send, "id", "send");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftBottomResInterpolator
    public int j() {
        return ZeusTransformUtils.mapRes(R.id.send_group_count, "id", "send_group_count");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftBottomResInterpolator
    public int k() {
        return ZeusTransformUtils.mapRes(R.id.send_group_count_rtl, "id", "send_group_count_rtl");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftBottomResInterpolator
    public int l() {
        return ZeusTransformUtils.mapRes(R.id.send_repeat_special_comb_view, "id", "send_repeat_special_comb_view");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftResInterpolator
    public int i() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_gift_bottom_widget, "layout", "ttlive_dialog_gift_bottom_widget");
    }
}
