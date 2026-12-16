package com.bytedance.android.livesdk.fansclub;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface LiveFansClubApi {
    @GET
    Observable<f> queryFansClubInfo(@Url String str, @Query("anchor_id") String str2);

    @GET("/webcast/openapi/fansclub/me/")
    Observable<com.bytedance.android.live.network.response.d<a>> queryFansClubMe(@Query("anchor_open_id") String str, @Query("anchor_union_id") String str2);

    @GET
    Observable<Object> queryFansDouyinClubInfo(@Url String str, @Query("anchor_id") String str2);
}
