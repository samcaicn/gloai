package com.bytedance.android.live.liveinteract.plantform.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.chatroom.model.c;
import com.bytedance.android.livesdk.chatroom.model.interact.GetUserWaitingRankResult;
import com.bytedance.android.livesdk.chatroom.model.interact.a;
import com.bytedance.android.livesdk.chatroom.model.interact.q;
import com.bytedance.android.livesdk.chatroom.model.k;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface LinkAudienceApi {
    @FormUrlEncoded
    @POST("/webcast/openapi/linkmic_audience/apply/")
    Single<d<c>> apply(@Field("room_id") long j, @Field("anchor_open_id") String str, @FieldMap Map<String, String> map);

    @GET("/webcast/openapi/linkmic_audience/check_linkers/")
    Single<d<k>> checkLinkers(@Query("room_id") long j, @Query("linkmic_id_list") String str, @Query("request_source") String str2);

    @GET("/webcast/openapi/linkmic_audience/get_audience_settings/")
    Single<d<LinkmicAudienceSettingResponse>> getAudienceSettings(@Query("keys") String str);

    @GET("/webcast/openapi/linkmic_audience/get_user_waiting_offset/")
    Single<d<GetUserWaitingRankResult>> getUserWaitingRankPosition(@Query("room_id") long j, @Query("linker_id") long j2, @Query("scene") int i, @Query("type") int i2);

    @GET("/webcast/openapi/linkmic_audience/invite/")
    Observable<d<o>> invite(@Query("room_id") long j, @Query("to_open_id") String str, @Query("layout") int i);

    @GET("/webcast/openapi/linkmic_audience/reply/")
    Observable<d<a>> reply(@Query("room_id") long j, @Query("to_open_id") String str, @Query("reply_type") int i, @Query("layout") int i2);

    @GET("/webcast/openapi/linkmic_audience/reply/")
    Observable<d<a>> reply(@Query("room_id") long j, @Query("to_open_id") String str, @Query("reply_type") int i, @Query("layout") int i2, @Query("link_type") int i3, @Query("user_distribution_source") String str2);

    @FormUrlEncoded
    @POST("/webcast/openapi/linkmic_audience/show_guideline/")
    Single<d<q>> showApplyPopupSuccess(@Field("room_id") long j, @Field("guideline_type") long j2);

    @GET("/webcast/openapi/linkmic_audience/update_application_reason/")
    Single<d<Void>> updateApplyReason(@Query("room_id") long j, @Query("scene") int i, @Query("type") int i2, @Query("reason") String str);

    @FormUrlEncoded
    @POST("/webcast/openapi/linkmic_audience/update_audience_settings/")
    Single<d<Void>> updateAudienceSettings(@Field("room_id") long j, @Field("settings") String str);
}
