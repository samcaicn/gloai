package com.bytedance.android.livesdk.chatroom.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.model.i;
import com.bytedance.android.livesdk.chatroom.model.z;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface BannerRetrofitApi {
    @GET("/webcast/room/live_end_page_banner/")
    Observable<d<z>> queryLiveEndPageBanner();

    @GET("/webcast/openapi/room/in_room_banner/")
    Observable<d<i>> queryLiveRoomBanner(@Query("room_id") long j, @Query("user_type") int i, @Query("live_ad_type") int i2);
}
