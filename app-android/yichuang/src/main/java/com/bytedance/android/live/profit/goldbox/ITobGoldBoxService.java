package com.bytedance.android.live.profit.goldbox;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.Metadata;

/* compiled from: ITobGoldBoxService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/live/profit/goldbox/ITobGoldBoxService;", "Lcom/bytedance/android/live/base/IService;", "provideGoldBoxWidgetPortrait", "Lcom/bytedance/ies/sdk/widgets/Widget;", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ITobGoldBoxService extends IService {
    Widget provideGoldBoxWidgetPortrait();
}
