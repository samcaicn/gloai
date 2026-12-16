package com.bytedance.android.live.recharge.api;

import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdkapi.depend.model.ChargeDealSet;
import com.bytedance.android.livesdkapi.depend.model.FirstChargeCheck;
import com.bytedance.android.livesdkapi.depend.model.wallet.WalletInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface RechargeApi {
    @GET("/webcast/diamond/?type=1")
    Observable<ChargeDealSet> getDiamondList(@Query("entrance") int i, @Query("need_recharge_price") long j, @Query("fetch_diamond_list_from") int i2);

    @GET("/webcast/wallet/info/")
    Observable<d<WalletInfo>> getWalletInfo(@Query("sec_user_id") String str);

    @PbRequest(PbRequest.SwitchType.RECHARGE)
    @GET("/webcast/diamond/first_charge/")
    Observable<d<FirstChargeCheck>> isFirstCharge(@Query("extra") String str);
}
