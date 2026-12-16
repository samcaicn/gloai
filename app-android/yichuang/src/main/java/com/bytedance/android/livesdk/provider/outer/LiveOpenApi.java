package com.bytedance.android.livesdk.provider.outer;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import io.reactivex.Single;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface LiveOpenApi {
    @GET("/webcast/openapi/feed_pre/")
    Call<com.bytedance.android.live.network.response.d<CirculationData>> getCirculationData(@Query("ad_token") String str, @Query("union_ad_request_json") String str2);

    @GET("/webcast/openapi/feed/trim/")
    Call<String> getOpenRoomInfoList(@Query("channel_id") String str, @Query("count") int i, @Query("enter_source") String str2, @Query("pull_type") int i2, @Query("ad_token") String str3, @Query("union_ad_request_json") String str4, @Query("cover_width") String str5, @Query("cover_height") String str6, @Query("cover_type") String str7);

    @GET("/webcast/openapi/room/info_by_scene/")
    Observable<com.bytedance.android.live.network.response.d<Room>> getRoomByOpenRoomId(@Query("open_room_id") String str, @Query("scene") String str2);

    @GET("/webcast/openapi/room/get_user_identity/")
    Call<com.bytedance.android.live.network.response.d<String>> getUserIdentity();

    @GET("/webcast/openapi/user/me/")
    Single<com.bytedance.android.live.network.response.b<User, User.b>> queryMe();
}
