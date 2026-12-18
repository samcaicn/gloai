package com.bytedance.android.live.liveinteract.plantform.api;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.liveinteract.api.b.model.LatestBanRecord;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.SendTalkRoomEmojiResponse;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiListResponse;
import com.bytedance.android.live.network.response.b;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.g_.a_.i;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.android.livesdk.chatroom.g_.a_.x;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkerUpdatePositionResult;
import com.bytedance.android.livesdk.chatroom.model.interact.c;
import com.bytedance.android.livesdk.chatroom.model.interact.f;
import com.bytedance.android.livesdk.chatroom.model.interact.g;
import com.bytedance.android.livesdk.chatroom.model.interact.j;
import com.bytedance.android.livesdk.chatroom.model.interact.r;
import com.bytedance.android.livesdk.chatroom.model.w;
import com.bytedance.android.livesdk.rank.model.e;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface LinkApi {
    @GET("/webcast/openapi/linkmic/leave/")
    Single<d<f>> anchorLeave(@Query("channel_id") long j, @Query("scene") int i, @Query("request_source") String str);

    @GET("/webcast/openapi/linkmic/cancel/")
    Observable<d<Void>> cancel(@Query("channel_id") long j, @Query("to_room_id") long j2, @Query("to_user_id") String str, @Query("to_open_id") String str2, @Query("scene") int i, @Query("cancel_type") int i2, @Query("request_source") String str3);

    @GET("/webcast/openapi/linkmic_audience/check_permission/")
    Single<b<Void, c>> checkPermissionV1(@Query("room_id") long j, @Query("anchor_open_id") String str, @Query("linkmic_layout") int i, @Query("link_type") int i2);

    @GET("/webcast/openapi/linkmic/check_permission/")
    Observable<d<Object>> checkPermissionV3(@Query("room_id") long j);

    @GET("/webcast/openapi/linkmic/check_permission/")
    Observable<d<Object>> checkPermissionV3(@Query("room_id") long j, @Query("type") int i);

    @GET("/webcast/linkmic_audience/contributors/")
    Single<d<Object>> contributorRank(@Query("room_id") long j, @Query("user_id") String str, @Query("offset") int i);

    @GET("/webcast/openapi/linkmic_audience/finish/")
    Single<d<Void>> finishV1(@Query("room_id") long j, @Query("layout") int i, @Query("request_source") String str);

    @GET("/webcast/openapi/linkmic/finish/")
    Observable<d<Void>> finishV3(@Query("channel_id") long j, @Query("is_to_audience") int i, @Query("scene") int i2, @Query("request_source") String str);

    @GET("/webcast/openapi/linkmic/finish/")
    Observable<d<Void>> finishV3(@Query("channel_id") long j, @Query("is_to_audience") int i, @Query("request_source") String str);

    @GET("/webcast/openapi/battle/record/")
    Observable<d<i>> getBattleRecords(@Query("offset") int i, @Query("count") int i2);

    @GET("/webcast/openapi/review/get_latest_ban_record/")
    Single<d<a>> getLatestBanRecord(@Query("ban_type") long j);

    @GET("/webcast/openapi/ranklist/linker/")
    Observable<d<e>> getLinkerRankList(@Query("room_id") long j, @Query("sec_anchor_id") String str, @Query("sec_linker_user_id") String str2, @Query("scene") long j2);

    @GET("/webcast/openapi/linkmic_audience/get_linkmic_info_with_rtc_info/")
    Observable<d<com.bytedance.android.livesdk.message.linker.e>> getLinkmicInfoWithRtcInfo(@Query("room_id") long j);

    @GET("/webcast/openapi/linkmic_audience/get_settings/")
    Single<d<com.bytedance.android.livesdk.chatroom.model.interact.b>> getSetting(@Query("room_id") long j, @Query("owner_open_id") String str);

    @GET("/webcast/openapi/linkmic_audience/list_emojis/")
    Observable<d<TalkRoomEmojiListResponse>> getTalkRoomEmojiList(@Query("room_id") long j);

    @GET("/webcast/openapi/linkmic/invite/")
    Observable<d<o>> invite(@Query("vendor") int i, @Query("to_room_id") long j, @Query("room_id") long j2, @Query("invite_type") int i2, @Query("match_type") int i3, @Query("to_open_id") String str, @Query("scene") int i4, @Query("theme") String str2, @Query("duration") int i5, @Query("sub_type") int i6, @Query("resource_id") long j3);

    @GET("/webcast/openapi/linkmic/invite/")
    Observable<d<o>> inviteWithBattleOn(@Query("layout") int i, @Query("vendor") int i2, @Query("to_room_id") long j, @Query("room_id") long j2, @Query("theme") String str, @Query("duration") int i3, @Query("match_type") int i4, @Query("invite_type") int i5, @Query("sub_type") int i6, @Query("to_open_id") String str2);

    @GET("/webcast/openapi/linkmic/invite/")
    Observable<d<o>> inviteWithBattleOn(@Query("layout") int i, @Query("vendor") int i2, @Query("to_room_id") long j, @Query("room_id") long j2, @Query("theme") String str, @Query("duration") int i3, @Query("match_type") int i4, @Query("to_open_id") String str2);

    @GET("/webcast/openapi/linkmic_audience/join_channel/")
    Single<d<w>> joinChannelV1(@Query("room_id") long j);

    @GET("/webcast/openapi/linkmic/join_channel/")
    Observable<d<w>> joinChannelV3(@Query("channel_id") long j);

    @GET("/webcast/openapi/linkmic/join_channel/")
    Observable<d<w>> joinChannelV3(@Query("channel_id") long j, @Query("is_from_audience") int i, @Query("scene") int i2, @Query("resource_id") long j2);

    @GET("/webcast/openapi/linkmic_audience/kick_out/")
    Single<d<Void>> kickOut(@Query("room_id") long j, @Query("to_user_open_id") String str, @Query("to_union_id") String str2, @Query("request_source") String str3);

    @GET("/webcast/openapi/linkmic_audience/leave/")
    Single<d<Void>> leave(@Query("room_id") long j);

    @GET("/webcast/openapi/linkmic_audience/leave/")
    Single<d<Void>> leave(@Query("room_id") long j, @Query("request_source") String str);

    @GET("/webcast/openapi/linkmic_audience/lock_position/")
    Single<d<Object>> lockPosition(@Query("room_id") long j, @Query("position") int i, @Query("lock_status") int i2);

    @GET("/webcast/openapi/linkmic/silence/")
    Single<d<Void>> mute(@Query("room_id") long j, @Query("scene") int i, @Query("to_user_id") String str, @Query("channel_id") long j2);

    @GET("/webcast/openapi/linkmic_audience/permit/")
    Single<d<com.bytedance.android.livesdk.chatroom.model.interact.e>> permit(@Query("room_id") long j, @Query("to_user_open_id") String str, @Query("to_union_id") String str2);

    @GET("/webcast/openapi/linkmic/reply/")
    Observable<d<g>> reply(@Query("channel_id") long j, @Query("room_id") long j2, @Query("reply_status") int i, @Query("invite_open_id") String str, @Query("scene") int i2, @Query("resource_id") long j3);

    @GET("/webcast/openapi/linkmic/reply/")
    Observable<d<g>> reply(@Query("channel_id") long j, @Query("room_id") long j2, @Query("reply_status") int i, @Query("invite_open_id") String str, @Query("sec_invite_user_id") String str2);

    @GET("/webcast/linkmic/reply/")
    Observable<d<g>> reply(@Query("channel_id") long j, @Query("room_id") long j2, @Query("reply_status") int i, @Query("to_open_id") String str, @Query("sec_invite_user_id") String str2, @Query("scene") int i2, @Query("resource_id") long j3);

    @FormUrlEncoded
    @POST("/webcast/openapi/linkmic/monitor/vendor/")
    Observable<d<Void>> reportStartLinkStatus(@Field("vendor") String str, @Field("status") int i, @Field("err_code") int i2);

    @GET("/webcast/openapi/linkmic/rivals/")
    Observable<b<x, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.c>> rivalsList(@Query("rivals_type") int i, @Query("use_last_recommend_result") boolean z);

    @GET("/webcast/openapi/battle/rivals/recommend/")
    Observable<d<com.bytedance.android.livesdk.chatroom.g_.a_.w>> searchRankRecommendRivals(@Query("entrance") int i, @Query("tab_name") String str, @Query("reuse_last_recommend") boolean z, @Query("tab_type") int i2);

    @GET("/webcast/openapi/linkmic/rivals/search/")
    Observable<d<com.bytedance.android.livesdk.chatroom.model.interact.i>> searchRivals(@Query("query_word") String str, @Query("offset") int i, @Query("count") int i2, @Query("search_id") String str2);

    @GET("https://i.snssdk.com/api/suggest_words/")
    Observable<com.bytedance.android.livesdk.chatroom.model.interact.o<List<j>, Extra>> searchRivalsHint(@Query("pd") String str, @Query("business_id") long j, @Query("query") String str2);

    @FormUrlEncoded
    @POST("/webcast/openapi/linkmic_audience/send_signal/")
    Single<d<Void>> sendSignalV1(@Field("room_id") long j, @Field("content") String str, @Field("to_user_open_ids") String[] strArr);

    @GET("/webcast/openapi/linkmic/send_signal/")
    Observable<d<Void>> sendSignalV3(@Query("channel_id") long j, @Query("content") String str, @Query("to_user_ids") long[] jArr, @Query("scene") int i);

    @GET("/webcast/openapi/linkmic_audience/send_emoji/")
    Observable<d<SendTalkRoomEmojiResponse>> sendTalkRoomEmoji(@Query("room_id") long j, @Query("emoji_id") long j2);

    @GET("/webcast/openapi/linkmic/settings/")
    Observable<d<Void>> settings(@Query("link_mic_stats") int i);

    @GET("/webcast/openapi/linkmic_audience/silence/")
    Single<d<Void>> silence(@Query("room_id") long j, @Query("to_user_open_id") String str);

    @GET("/webcast/openapi/linkmic_audience/silence/")
    Single<d<Void>> silence(@Query("room_id") long j, @Query("to_user_open_id") String str, @Query("silence_type") int i);

    @GET("/webcast/openapi/linkmic_audience/switch_scene/")
    Single<d<r>> switchScene(@Query("room_id") long j, @Query("linker_id") long j2, @Query("from_scene") int i, @Query("to_scene") int i2);

    @GET("/webcast/openapi/linkmic_audience/unsilence/")
    Single<d<Void>> unSilence(@Query("room_id") long j, @Query("to_user_open_id") String str);

    @GET("/webcast/openapi/linkmic_audience/update_position/")
    Single<d<LinkerUpdatePositionResult>> updateLinkerPosition(@Query("room_id") long j, @Query("channel_id") long j2, @Query("to_position") long j3, @Query("scene") long j4);

    @GET("/webcast/openapi/linkmic_audience/update_settings/")
    Single<d<Void>> updateSetting(@Query("room_id") long j, @QueryMap Map<String, Object> map);
}
