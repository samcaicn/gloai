package com.bytedance.android.livesdk.gift.platform.business.res;

import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ILiveGiftListResInterpolator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/res/VerticalGiftListInterpolator;", "Lcom/bytedance/android/livesdk/gift/platform/business/res/DefaultLiveGiftListResInterpolator;", "()V", "getLayoutId", "", "getViewPagerId", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.c.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VerticalGiftListInterpolator extends DefaultLiveGiftListResInterpolator {
    @Override // com.bytedance.android.livesdk.gift.platform.business.res.DefaultLiveGiftListResInterpolator, com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftListResInterpolator
    public int a() {
        return ZeusTransformUtils.mapRes(R.id.view_pager, "id", "view_pager");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.DefaultLiveGiftListResInterpolator, com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftResInterpolator
    public int i() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_vertical_gift_list_widget_vertical, "layout", "ttlive_vertical_gift_list_widget_vertical");
    }
}
