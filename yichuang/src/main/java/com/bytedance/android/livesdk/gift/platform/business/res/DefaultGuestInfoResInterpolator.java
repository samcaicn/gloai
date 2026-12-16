package com.bytedance.android.livesdk.gift.platform.business.res;

import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ILiveGiftGuestInfoResInterpolator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/res/DefaultGuestInfoResInterpolator;", "Lcom/bytedance/android/livesdk/gift/platform/business/res/ILiveGiftGuestInfoResInterpolator;", "()V", "getAvatarIconViewId", "", "getLayoutId", "getToUserNameViewId", "getUserProfileViewId", "getUserRankViewId", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.c.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DefaultGuestInfoResInterpolator implements ILiveGiftGuestInfoResInterpolator {
    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftGuestInfoResInterpolator
    public int a() {
        return ZeusTransformUtils.mapRes(R.id.avatar, "id", "avatar");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftGuestInfoResInterpolator
    public int b() {
        return ZeusTransformUtils.mapRes(R.id.to_user_name, "id", "to_user_name");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftGuestInfoResInterpolator
    public int c() {
        return ZeusTransformUtils.mapRes(R.id.user_profile, "id", "user_profile");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftGuestInfoResInterpolator
    public int d() {
        return ZeusTransformUtils.mapRes(R.id.user_rank, "id", "user_rank");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftResInterpolator
    public int i() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_gift_guest_info_widget, "layout", "ttlive_dialog_gift_guest_info_widget");
    }
}
