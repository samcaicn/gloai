package com.bytedance.android.livesdk.chatroom.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface BanTalkApi {
    @GET("/webcast/openapi/room/silence/")
    Observable<d<Object>> silence(@Query("room_id") long j, @Query("open_id") String str);

    @POST("/webcast/openapi/room/anonymous_silence/")
    Observable<d<Object>> silenceAnonymousUser(@Query("room_id") long j, @Query("silence") boolean z);

    @GET("/webcast/openapi/room/unsilence/")
    Observable<d<Object>> unsilence(@Query("room_id") long j, @Query("open_id") String str);
}
