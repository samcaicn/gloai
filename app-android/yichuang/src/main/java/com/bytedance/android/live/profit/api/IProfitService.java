package com.bytedance.android.live.profit.api;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.DataContext;
import kotlin.Metadata;

/* compiled from: IProfitService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J/\u0010\u0002\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\u00042\u0006\u0010\t\u001a\u00020\nH&¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/profit/api/IProfitService;", "Lcom/bytedance/android/live/base/IService;", "createProfitContext", "Lcom/bytedance/android/live/profit/api/IProfitContext;", "RC", "Lcom/bytedance/live/datacontext/DataContext;", "context", "Landroid/content/Context;", "roomContext", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Landroid/content/Context;Lcom/bytedance/live/datacontext/DataContext;Lcom/bytedance/ies/sdk/widgets/DataCenter;)Lcom/bytedance/android/live/profit/api/IProfitContext;", "liveprofit-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IProfitService extends IService {
    <RC extends g> IProfitContext createProfitContext(Context context, RC rc, com.bytedance.ies.sdk.widgets.a aVar);
}
