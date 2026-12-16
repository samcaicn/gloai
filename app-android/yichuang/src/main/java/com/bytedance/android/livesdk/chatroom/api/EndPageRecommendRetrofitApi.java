package com.bytedance.android.livesdk.chatroom.api;

import com.bytedance.android.live.base.model.media.e;
import com.bytedance.android.live.network.response.a;
import com.bytedance.android.live.network.response.c;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface EndPageRecommendRetrofitApi {
    @GET("/webcast/room/recommend_live/")
    Observable<a<Room, com.bytedance.android.live.base.model.feed.a>> getLive(@Query("room_id") long j);

    @GET("/webcast/room/recommend_item/")
    Observable<c<e>> getVideos(@Query("room_id") long j);
}
