package com.bytedance.android.livesdk.feed.api;

import com.bytedance.android.live.liveinteract.plantform.model.i;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface FeedLinkApi {
    @GET("/webcast/openapi/linkmic_audience/list/")
    Single<com.bytedance.android.live.network.response.d<i>> getList(@Query("room_id") long j, @Query("anchor_id") String str, @Query("link_status") int i, @Query("link_type") int i2);
}
