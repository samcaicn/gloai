package com.bytedance.android.livesdk.gift.platform.business.res;

import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ILiveGiftListResInterpolator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/res/DefaultLiveGiftListResInterpolator;", "Lcom/bytedance/android/livesdk/gift/platform/business/res/ILiveGiftListResInterpolator;", "()V", "getLayoutId", "", "getNoDataViewId", "getPagerBottomShowerId", "getRecyclerViewId", "getViewPagerId", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.c.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DefaultLiveGiftListResInterpolator implements ILiveGiftListResInterpolator {
    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftListResInterpolator
    public int a() {
        return 0;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftListResInterpolator
    public int b() {
        return ZeusTransformUtils.mapRes(R.id.list, "id", "list");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftListResInterpolator
    public int c() {
        return ZeusTransformUtils.mapRes(R.id.pager_bottom_shower, "id", "pager_bottom_shower");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftListResInterpolator
    public int d() {
        return ZeusTransformUtils.mapRes(R.id.no_data_view, "id", "no_data_view");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.res.ILiveGiftResInterpolator
    public int i() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_list_widget, "layout", "ttlive_base_gift_list_widget");
    }
}
