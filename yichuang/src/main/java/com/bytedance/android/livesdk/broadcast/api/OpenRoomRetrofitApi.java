package com.bytedance.android.livesdk.broadcast.api;

import com.bytedance.android.live.base.model.user.f;
import com.bytedance.android.live.broadcast.api.model.RoomStatsResponse;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.network.response.e;
import com.bytedance.android.livesdkapi.depend.model.live.OpenLightRoom;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface OpenRoomRetrofitApi {
    @GET("/webcast/openapi/data/data_center/room_stats/")
    Observable<d<p>> broadcastRoomStatus(@Query("room_id") String str);

    @FormUrlEncoded
    @POST("/webcast/openapi/lightweight_room/create/")
    Observable<e<OpenLightRoom>> createRoom(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST("/webcast/openapi/lightweight_room/close/")
    Observable<d<Object>> turnOffBroadcast(@FieldMap HashMap<String, String> hashMap);

    @POST("/webcast/openapi/room/upload/image/")
    Single<d<f>> uploadAvatar(@Body TypedOutput typedOutput);
}
