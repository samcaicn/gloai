package com.bytedance.android.livesdk.chatroom.api;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.live.network.response.b;
import com.bytedance.android.live.network.response.c;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.network.response.e;
import com.bytedance.android.livesdk.chatroom.model.AudioChatResult;
import com.bytedance.android.livesdk.chatroom.model.Barrage;
import com.bytedance.android.livesdk.chatroom.model.ChatGuidanceResult;
import com.bytedance.android.livesdk.chatroom.model.ChatResult;
import com.bytedance.android.livesdk.chatroom.model.CheckAnchorMemorialResult;
import com.bytedance.android.livesdk.chatroom.model.DecorationTextAuditResult;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.model.LiveRoomIDData;
import com.bytedance.android.livesdk.chatroom.model.MultiRoomInfo;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.chatroom.model.UserRankExtra;
import com.bytedance.android.livesdk.rank.model.CurrentRankListResponse;
import com.bytedance.android.livesdk.rank.model.PeriodRankExtra;
import com.bytedance.android.livesdk.rank.model.PeriodRankListResponse;
import com.bytedance.android.livesdk.rank.model.g;
import com.bytedance.android.livesdk.rank.model.h;
import com.bytedance.android.livesdk.rank.model.vip.VipRankListResult;
import com.bytedance.android.livesdk.rank.model.vip.VipSeatResult;
import com.bytedance.android.livesdkapi.depend.model.ShortTouchResponseData;
import com.bytedance.android.livesdkapi.depend.model.backtrace.AnchorBackRecordData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.report.ReportCommitData;
import com.bytedance.android.livesdkapi.depend.model.report.ReportReason;
import com.bytedance.android.livesdkapi.ping.PingResult;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface RoomRetrofitApi {
    @GET("/webcast/anchor/memorial/check_memorial/")
    Observable<d<CheckAnchorMemorialResult>> checkAnchorMemorial(@Query("anchor_id") String str);

    @GET("/webcast/room/collect_unread/")
    Observable<d<Object>> collectUnreadRequest(@Query("room_id") long j, @Query("anchor_id") String str, @Query("unread_extra") String str2, @Query("room_ids") String str3);

    @FormUrlEncoded
    @POST("/webcast/openapi/room/create/")
    Observable<e<Room>> createRoom(@FieldMap HashMap<String, String> hashMap);

    @GET("/hotsoon/room/{roomId}/_deblock_mosaic/")
    Observable<d<Object>> deblockMosaic(@Path("roomId") long j);

    @FormUrlEncoded
    @POST("/webcast/room/digg/")
    Observable<d<Object>> digg(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @PbRequest(PbRequest.SwitchType.ROOM)
    @POST("/webcast/openapi/room/enter/")
    Observable<b<Room, EnterRoomExtra>> enterRoom(@Field("room_id") long j, @Field("hold_living_room") long j2, @Field("is_login") long j3, @Field("enter_from_uid_by_shared") long j4, @FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST("/webcast/openapi/strategy/ack_trigger/")
    Observable<d<Object>> enterRoomACK(@Field("anchor_open_id") String str, @Field("type") int i);

    @GET("/webcast/openapi/room/audio_chat_setting_get/")
    Observable<d<Object>> fetchAudioChatSwitch(@Query("room_id") long j);

    @PbRequest(PbRequest.SwitchType.ROOM)
    @GET("/webcast/openapi/room/info_by_user/")
    Observable<d<Room>> fetchUserRoom(@Query("open_id") String str, @Query("union_id") String str2, @Query("scene") String str3);

    @GET("/webcast/openapi/room/finish_abnormal/")
    Observable<d<Object>> finishRoomAbnormal();

    @GET("/webcast/openapi/ranklist/hour/")
    Observable<b<com.bytedance.android.livesdk.rank.model.b, Extra>> getDailyRankContent(@QueryMap HashMap<String, String> hashMap);

    @PbRequest(PbRequest.SwitchType.RANK_LIST)
    @GET("/webcast/openapi/ranklist/hour/")
    Observable<b<com.bytedance.android.livesdk.rank.model.b, Extra>> getDailyRankContentPb(@QueryMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @PbRequest(PbRequest.SwitchType.ROOM)
    @POST("/webcast/openapi/room/live_room_id/")
    Observable<d<LiveRoomIDData>> getLiveRoomId(@Field("ids") String str, @Field("scene") String str2, @Field("use_string_result") boolean z);

    @GET("/hotsoon/room/follow/ids/")
    Call<c<Long>> getLivingRoomIds();

    @FormUrlEncoded
    @POST("/webcast/openapi/room/mget_info_by_scene/")
    Observable<d<MultiRoomInfo>> getMultipleRoomInfo(@Field("room_ids") String str, @Field("scene") String str2);

    @GET("/webcast/ranklist/noble/")
    Observable<d<Object>> getNobleUserRank(@QueryMap HashMap<String, String> hashMap);

    @PbRequest(PbRequest.SwitchType.RANK_LIST)
    @GET("/webcast/ranklist/noble/")
    Observable<d<Object>> getNobleUserRankPb(@QueryMap HashMap<String, String> hashMap);

    @GET("/webcast/ranklist/contributor/")
    Observable<b<PeriodRankListResponse, PeriodRankExtra>> getPeriodUserRank(@QueryMap HashMap<String, String> hashMap);

    @PbRequest(PbRequest.SwitchType.RANK_LIST)
    @GET("/webcast/ranklist/contributor/")
    Observable<b<PeriodRankListResponse, PeriodRankExtra>> getPeriodUserRankPb(@QueryMap HashMap<String, String> hashMap);

    @PbRequest(PbRequest.SwitchType.REPORT)
    @GET("/webcast/user/report/reason/")
    Observable<c<ReportReason>> getReportReasons();

    @GET("/webcast/room/chat/guidance/")
    Observable<d<ChatGuidanceResult>> getRoomChatGuidance(@QueryMap HashMap<String, String> hashMap);

    @GET("/webcast/openapi/room/info_by_scene/")
    Observable<d<Room>> getRoomInfoByScene(@Query("room_id") long j, @Query("scene") String str);

    @GET("/webcast/openapi/room/info_by_scene/")
    Call<d<Room>> getRoomStats(@Query("room_id") long j, @Query("scene") String str);

    @GET("/webcast/openapi/ranklist/room/{room_id}/contributor/")
    Observable<b<CurrentRankListResponse, UserRankExtra>> getUserRankContent(@Path("room_id") long j, @QueryMap HashMap<String, String> hashMap);

    @PbRequest(PbRequest.SwitchType.RANK_LIST)
    @GET("/webcast/openapi/ranklist/room/{room_id}/contributor/")
    Observable<b<CurrentRankListResponse, UserRankExtra>> getUserRankContentPb(@Path("room_id") long j, @QueryMap HashMap<String, String> hashMap);

    @GET("/webcast/vip/ranklist/")
    Observable<d<VipRankListResult>> getVipUserRankList(@Query("room_id") long j);

    @GET("/webcast/freegift/get_watermelon_rank/")
    Observable<b<CurrentRankListResponse, PeriodRankExtra>> getXgUserRank(@QueryMap HashMap<String, String> hashMap);

    @PbRequest(PbRequest.SwitchType.RANK_LIST)
    @GET("/webcast/freegift/get_watermelon_rank/")
    Observable<b<CurrentRankListResponse, PeriodRankExtra>> getXgUserRankPb(@QueryMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST("/webcast/openapi/room/leave/")
    Observable<d<Object>> leaveRoom(@Field("room_id") long j);

    @FormUrlEncoded
    @PbRequest(PbRequest.SwitchType.REPORT)
    @POST("/webcast/user/report/commit/")
    Observable<d<ReportCommitData>> postReportReasons(@Field("target_room_id") long j, @Field("target_anchor_id") String str, @Field("reason") long j2, @Field("report_record_extra") String str2);

    @PbRequest(PbRequest.SwitchType.ROOM)
    @GET("/webcast/openapi/room/backrecord/anchor/")
    Observable<d<AnchorBackRecordData>> queryAnchorBacktrack(@Query("room_id") long j, @Query("record_seconds") long j2);

    @FormUrlEncoded
    @PbRequest(PbRequest.SwitchType.POPULAR)
    @POST("/webcast/openapi/anchor/popular/cards/")
    Observable<b<g, Extra>> queryPopularCardInfo(@Field("room_id") long j, @Field("user_id") String str, @Field("offset") long j2, @Field("count") long j3);

    @PbRequest(PbRequest.SwitchType.POPULAR)
    @GET("/webcast/openapi/anchor/popular/status/")
    Observable<b<h, Extra>> queryPopularCardStatus(@Query("city_code") String str);

    @PbRequest(PbRequest.SwitchType.ROOM)
    @GET("/webcast/openapi/room/short_touch/")
    Observable<d<ShortTouchResponseData>> queryShortTouchInfo(@Query("room_id") long j, @Query("enter_source") String str, @Query("enter_schema_params") String str2);

    @GET("/webcast/vip/seat/")
    Observable<d<VipSeatResult>> queryVipSeatInfo(@Query("room_id") long j);

    @GET("/webcast/room/background_img/delete/")
    Observable<d<Void>> removeRoomBackgroundImg(@Query("room_id") long j, @Query("user_id") String str);

    @POST("/webcast/openapi/room/audio_chat/")
    Observable<d<AudioChatResult>> sendAudioMessage(@Query("room_id") long j, @Query("audio_duration") long j2, @Body TypedOutput typedOutput);

    @FormUrlEncoded
    @POST("/webcast/openapi/screen_chat/")
    Observable<d<Barrage>> sendBarrage(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST("/webcast/openapi/room/decoration/audit_text/")
    Observable<d<DecorationTextAuditResult>> sendDecorationText(@FieldMap HashMap<String, String> hashMap);

    @GET("/webcast/openapi/room/ping/audience/")
    Observable<d<PingResult>> sendPlayingPing(@Query("room_id") long j, @Query("only_status") int i);

    @FormUrlEncoded
    @POST("/webcast/room/share/")
    Observable<d<ShareReportResult>> sendShare(@Field("room_id") long j, @FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST("/webcast/openapi/room/chat/")
    Observable<d<ChatResult>> sendTextMessage(@FieldMap HashMap<String, String> hashMap);

    @FormUrlEncoded
    @POST("/webcast/openapi/room/decoration/set/")
    Observable<d<Object>> setDecoration(@Field("room_id") long j, @FieldMap HashMap<String, String> hashMap);

    @GET("/webcast/openapi/review/auditing/apply/")
    Observable<d<Object>> unblockRoom(@Query("room_id") long j);

    @GET("/webcast/openapi/review/auditing/limit/")
    Observable<d<Object>> unblockTimeLimit(@Query("room_id") long j, @Query("limit_notice_key") String str);

    @GET("/webcast/anchor/memorial/memorial_reported/")
    Observable<d<Void>> updateAnchorMemorial(@Query("anchor_id") String str);

    @FormUrlEncoded
    @POST("/webcast/room/update/auto_cover")
    Observable<b<Void, Extra>> updateAutoCoverStatus(@Field("room_id") long j, @Field("auto_cover") long j2);

    @FormUrlEncoded
    @POST("/webcast/openapi/room/auth/")
    Observable<d<Object>> updateBanUserCardStatus(@Field("anchor_id") long j, @Field("room_id") long j2, @Field("is_show_user_card") boolean z);

    @GET("/hotsoon/room/{room_id}/_update_status/")
    Observable<d<Void>> updateRoomStatus(@Path("room_id") long j, @QueryMap Map<String, String> map);
}
