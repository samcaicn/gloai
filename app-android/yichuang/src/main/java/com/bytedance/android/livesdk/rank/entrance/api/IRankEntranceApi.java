package com.bytedance.android.livesdk.rank.entrance.api;

import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.rank.RankEntranceResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IRankEntranceApi {
    @PbRequest(PbRequest.SwitchType.RANK_LIST)
    @GET("/webcast/openapi/ranklist/hour/enter/")
    Observable<d<RankEntranceResponse>> getRankEntranceData(@Query("room_id") long j, @Query("anchor_open_id") String str);
}
