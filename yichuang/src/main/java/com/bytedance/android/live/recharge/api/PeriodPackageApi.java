package com.bytedance.android.live.recharge.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.recharge.period.model.PeriodCardResult;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: PeriodPackageApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/recharge/api/PeriodPackageApi;", "", "getPeriodPackageList", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/recharge/period/model/PeriodCardResult;", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface PeriodPackageApi {
    @GET("/webcast/diamond/period_card/")
    Observable<d<PeriodCardResult>> getPeriodPackageList();
}
