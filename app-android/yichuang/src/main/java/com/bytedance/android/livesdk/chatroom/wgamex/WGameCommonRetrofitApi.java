package com.bytedance.android.livesdk.chatroom.wgamex;

import com.bytedance.android.live.network.response.d;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface WGameCommonRetrofitApi {
    @FormUrlEncoded
    @POST("/webcast/game/permission/authorize/")
    Observable<d> authorize(@Field("auth_kind") int i, @Field("game_id") long j);

    @FormUrlEncoded
    @POST("/webcast/game/permission/check/")
    Observable<d<CheckPermissionResponse>> checkPermission(@Field("game_id") long j, @Field("auth_kind") int i);

    @FormUrlEncoded
    @POST("/webcast/game/resource/config/")
    Observable<d<ConfigExtraResponse>> fetchConfigExtra(@Field("room_id") long j, @Field("game_id") long j2, @Field("play_kind") long j3);
}
