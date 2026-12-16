package com.bytedance.android.livesdk.live.api;

import com.bytedance.android.live.base.model.live.DislikeResult;
import com.bytedance.android.live.network.response.d;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface DislikeApi {
    @FormUrlEncoded
    @POST("/webcast/openapi/room/dislike/")
    Observable<d<DislikeResult>> dislikeRoomForDouyin(@Query("room_id") long j, @Query("owner_open_id") String str, @Query("request_id") String str2, @Query("source") String str3, @Query("enter_from_merge") String str4, @Query("enter_method") String str5, @Field("ad_id") String str6, @Field("creative_id") String str7, @Field("log_extra") String str8, @Field("tag") String str9, @Query("position_type") int i);
}
