package com.bytedance.android.live.recharge.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.recharge.exchange.model.IncomeExchangeOrder;
import com.bytedance.android.live.recharge.exchange.model.IncomeInfo;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.ChargeDealSet;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: CashExchangeApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00040\u00032\u0014\b\u0001\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H'J\u001a\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00032\b\b\u0001\u0010\f\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0003H'¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/recharge/api/CashExchangeApi;", "", "createIncomeOrder", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/recharge/exchange/model/IncomeExchangeOrder;", "map", "", "", "", "getCashExchangeDiamondList", "Lcom/bytedance/android/livesdkapi/depend/model/ChargeDealSet;", "entrance", "", "getIncomeInfo", "Lcom/bytedance/android/live/recharge/exchange/model/IncomeInfo;", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface CashExchangeApi {
    @POST("/webcast/openapi/wallet/income_exchange/")
    Observable<d<IncomeExchangeOrder>> createIncomeOrder(@QueryMap Map<String, Long> map);

    @GET("/webcast/openapi/diamond/?type=6")
    Observable<ChargeDealSet> getCashExchangeDiamondList(@Query("entrance") int entrance);

    @GET("/webcast/openapi/wallet/get_user_income/")
    Observable<IncomeInfo> getIncomeInfo();
}
