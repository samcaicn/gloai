package com.bytedance.android.live.liveinteract.plantform.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.model.interact.e;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface LinkApis {
    @GET("/webcast/openapi/linkmic_audience/init/")
    Single<d<e>> initV2(@Query("room_id") long j, @Query("linkmic_vendor") int i, @Query("linkmic_layout") int i2, @Query("passive_start") boolean z, @Query("scene") int i3, @Query("supported_scenes") String str, @Query("linkmic_init_source") int i4);

    @GET("/webcast/openapi/linkmic_audience/init/")
    Single<d<e>> initV2(@Query("room_id") long j, @Query("linkmic_vendor") int i, @Query("passive_start") boolean z, @Query("scene") int i2);
}
