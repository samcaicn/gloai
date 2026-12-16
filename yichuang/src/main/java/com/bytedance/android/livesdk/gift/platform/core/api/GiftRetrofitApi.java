package com.bytedance.android.livesdk.gift.platform.core.api;

import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.gift.model.GiftExtraList;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.gift.platform.core.model.c;
import com.bytedance.android.livesdk.gift.platform.core.model.i;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface GiftRetrofitApi {
    @PbRequest(PbRequest.SwitchType.GIFT)
    @GET("/webcast/gift/free_cell_stats/")
    Observable<d<Object>> checkFreeCellStatus(@Query("room_id") long j, @Query("anchor_id") String str, @Query("gift_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/openapi/gift/extra/")
    Observable<d<GiftExtraList>> getGiftExtraInfo(@Field("gift_ids") String str, @Query("to_room_id") long j, @Field("to_user_id") long j2, @Field("from_anchor_id") long j3, @Field("from_room_id") long j4);

    @FormUrlEncoded
    @POST("/webcast/gift/live_gift_guidance/")
    Observable<d<Object>> getGiftGuidance(@Field("room_id") String str);

    @FormUrlEncoded
    @PbRequest(PbRequest.SwitchType.GIFT)
    @POST("/webcast/gift/game_gift/monkey/")
    Observable<d> reportMonkeyGiftResult(@Field("room_id") long j, @Field("anchor_id") String str, @Field("click_point") int i, @Field("seed") long j2, @Field("token") String str2, @Field("gift_id") long j3);

    @FormUrlEncoded
    @PbRequest(PbRequest.SwitchType.GIFT)
    @POST("/webcast/openapi/gift/send/")
    Observable<d<j>> send(@Field("gift_id") long j, @Query("room_id") long j2, @Field("to_open_id") String str, @Field("count") int i, @Field("gift_source") int i2, @Field("send_type") int i3, @Field("send_scene") int i4, @Field("to_room_id") long j3);

    @FormUrlEncoded
    @PbRequest(PbRequest.SwitchType.GIFT)
    @POST("/webcast/openapi/gift/send/")
    Observable<d<j>> send(@Field("gift_id") long j, @Query("room_id") long j2, @Field("to_open_id") String str, @Field("count") int i, @Field("send_type") int i2, @Field("send_scene") int i3, @Field("to_room_id") long j3);

    @FormUrlEncoded
    @PbRequest(PbRequest.SwitchType.GIFT)
    @POST("/webcast/openapi/gift/send/")
    Observable<d<j>> send(@Field("gift_id") long j, @Query("room_id") long j2, @Field("to_open_id") String str, @Field("count") int i, @Field("send_type") int i2, @Field("send_scene") int i3, @Field("to_room_id") long j3, @Field("extra") String str2);

    @FormUrlEncoded
    @POST("/webcast/gift/golden_beans_send/")
    Observable<d<j>> sendGoldenGift(@Field("gift_id") long j, @Query("room_id") long j2, @Field("sec_to_user_id") long j3, @Field("count") int i);

    @FormUrlEncoded
    @PbRequest(PbRequest.SwitchType.GIFT)
    @POST("/webcast/openapi/gift/send/")
    Observable<d<j>> sendWithComment(@Field("gift_id") long j, @Query("room_id") long j2, @Field("to_open_id") String str, @Field("count") int i, @Field("send_type") int i2, @Field("send_scene") int i3, @Field("to_room_id") long j3, @Field("trigger_word") String str2);

    @FormUrlEncoded
    @PbRequest(PbRequest.SwitchType.GIFT)
    @POST("/webcast/openapi/gift/send/")
    Observable<d<j>> sendWithExtra(@Field("gift_id") long j, @Query("room_id") long j2, @Field("to_open_id") String str, @Field("count") int i, @Field("gift_source") int i2, @Field("send_type") int i3, @Field("send_scene") int i4, @Field("to_room_id") long j3, @Field("extra") String str2);

    @GET("/webcast/openapi/gift/list/")
    Observable<d<c>> syncGiftList(@Query("room_id") String str, @Query("fetch_giftlist_from") int i, @Query("anchor_open_id") String str2, @Query("gift_scene") int i2, @Query("extra") String str3);

    @PbRequest(PbRequest.SwitchType.GIFT)
    @GET("/webcast/openapi/gift/list/")
    Observable<d<c>> syncGiftList(@Query("room_id") String str, @Query("to_room_id") long j, @Query("gift_scene") int i, @Query("to_open_id") String str2, @Query("fetch_giftlist_from") int i2, @Query("anchor_open_id") String str3);

    @GET("/webcast/freegift/get_watermelon_seeds/")
    Observable<d<i>> syncXgCoin();
}
