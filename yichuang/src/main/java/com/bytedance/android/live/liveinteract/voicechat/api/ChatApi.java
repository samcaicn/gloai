package com.bytedance.android.live.liveinteract.voicechat.api;

import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger.a;
import com.bytedance.android.live.network.response.d;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface ChatApi {
    @GET("/webcast/openapi/linkmic_audience/fast_match/")
    Single<d<a>> cityFastMatch(@Query("room_id") long j, @Query("anchor_open_id") String str, @Query("is_manual") boolean z, @Query("re_match") boolean z2, @Query("match_type") int i, @Query("match_scene") int i2, @Query("city_code") int i3);

    @GET("/webcast/openapi/linkmic_audience/fast_match/")
    Single<d<a>> fastMatch(@Query("room_id") long j, @Query("anchor_open_id") String str, @Query("is_manual") boolean z, @Query("re_match") boolean z2, @Query("match_type") int i);
}
