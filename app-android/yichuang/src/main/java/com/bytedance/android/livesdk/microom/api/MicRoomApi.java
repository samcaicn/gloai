package com.bytedance.android.livesdk.microom.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.microom.api.a.a;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface MicRoomApi {
    @GET("/webcast/openapi/room/next_official_channel/")
    Observable<d<a>> getNextRoomData(@Query("channel_open_id") String str, @Query("anchor_open_id") String str2);
}
