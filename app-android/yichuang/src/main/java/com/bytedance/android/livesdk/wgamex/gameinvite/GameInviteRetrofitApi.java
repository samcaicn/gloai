package com.bytedance.android.livesdk.wgamex.gameinvite;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface GameInviteRetrofitApi {
    @FormUrlEncoded
    @POST("/webcast/game/invite/accept/")
    Observable<com.bytedance.android.live.network.response.d<Void>> accept(@Field("room_id") long j, @Field("invite_id") String str);

    @FormUrlEncoded
    @POST("/webcast/game/invite/cancel/")
    Observable<com.bytedance.android.live.network.response.d<GameInviteResponse>> cancel(@Field("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/game/invite/ignore/")
    Observable<com.bytedance.android.live.network.response.d<Void>> ignore(@Field("room_id") long j, @Field("invite_id") String str);

    @FormUrlEncoded
    @POST("/webcast/game/invite/invite/")
    Observable<com.bytedance.android.live.network.response.d<GameInviteResponse>> invite(@Field("room_id") long j, @Field("kind") int i, @Field("game_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/game/invite/invite/")
    Observable<com.bytedance.android.live.network.response.d<GameInviteResponse>> invite(@Field("room_id") long j, @Field("kind") int i, @Field("user_id") String str, @Field("game_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/game/invite/status/")
    Observable<com.bytedance.android.live.network.response.d<GameStatusResponse>> status(@Field("room_id") long j, @Field("offset") long j2, @Field("count") long j3);

    @FormUrlEncoded
    @POST("/webcast/game/invite/user_status/")
    Observable<com.bytedance.android.live.network.response.d<GameUserStatusResponse>> userStatus(@Field("room_id") long j, @Field("user_id") String str);
}
