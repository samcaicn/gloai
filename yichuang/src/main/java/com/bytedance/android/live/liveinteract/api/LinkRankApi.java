package com.bytedance.android.live.liveinteract.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface LinkRankApi {
    @GET("/webcast/ranklist/linker/")
    Observable<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.e>> getLinkerRankList(@Query("room_id") long j, @Query("sec_anchor_id") String str, @Query("sec_linker_user_id") String str2, @Query("scene") long j2);
}
