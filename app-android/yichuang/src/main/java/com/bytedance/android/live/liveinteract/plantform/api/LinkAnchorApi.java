package com.bytedance.android.live.liveinteract.plantform.api;

import com.bytedance.android.live.liveinteract.multianchor.g.f;
import com.bytedance.android.live.liveinteract.plantform.model.a;
import com.bytedance.android.live.liveinteract.plantform.model.g;
import com.bytedance.android.live.liveinteract.plantform.model.i;
import com.bytedance.android.live.network.response.b;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.g_.a_.e;
import com.bytedance.android.livesdk.chatroom.g_.a_.o;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface LinkAnchorApi {
    @GET("/webcast/openapi/linkmic/apply/")
    Observable<d<a>> apply(@Query("room_id") long j, @Query("to_room_id") long j2, @Query("to_open_id") String str, @Query("apply_type") int i, @Query("scene") int i2, @Query("channel_id") long j3);

    @GET("/webcast/openapi/linkmic/auto_match/")
    Observable<b<com.bytedance.android.live.liveinteract.multianchor.g.a, com.bytedance.android.live.liveinteract.multianchor.g.d>> autoMatchAnchorLink(@Query("room_id") long j, @Query("is_first") int i);

    @GET("/webcast/openapi/linkmic/cancel_match/")
    Observable<d<Void>> cancelMatchAnchorLink();

    @GET("/webcast/openapi/linkmic_audience/list/")
    Single<d<i>> getAllList(@Query("room_id") long j, @Query("anchor_open_id") String str, @Query("link_status") int i, @Query("link_type") int i2, @Query("enable_pagination") boolean z);

    @GET("/webcast/openapi/linkmic_audience/list_friends/")
    Observable<d<com.bytedance.android.live.liveinteract.chatroom.chatroom.f_.b>> getAnchorFriends(@Query("count") long j);

    @GET("/webcast/openapi/linkmic/get_settings/")
    Single<d<e>> getAnchorLinkSetting(@Query("room_id") long j, @Query("open_id") String str);

    @GET("/webcast/openapi/linkmic_audience/invite_list/")
    Single<d<i>> getInviteList(@Query("room_id") long j, @Query("type") int i);

    @GET("/webcast/openapi/linkmic/list/")
    Single<d<f>> getLinkAnchorList(@Query("channel_id") long j, @Query("link_status") long j2, @Query("offset") long j3, @Query("count") long j4, @Query("scene") int i, @Query("use_local_cache") boolean z, @Query("request_source") String str);

    @GET("/webcast/openapi/linkmic_audience/list/v2/")
    Single<d<g>> getLinkListV2(@Query("room_id") long j, @Query("anchor_open_id") String str);

    @GET("/webcast/openapi/linkmic_audience/list/")
    Single<d<i>> getPageList(@Query("room_id") long j, @Query("anchor_open_id") String str, @Query("link_status") int i, @Query("link_type") int i2, @Query("count") long j2, @Query("enable_pagination") boolean z, @Query("extra") String str2, @Query("modify_time_after") long j3, @Query("cursor") String str3);

    @GET("/webcast/openapi/linkmic_audience/list_pair_users/")
    Single<d<com.bytedance.android.live.liveinteract.plantform.model.e>> getPairUserList(@Query("room_id") long j);

    @GET("/webcast/openapi/linkmic_audience/invite/")
    Observable<d<o>> invite(@Query("vender") int i, @Query("room_id") long j, @Query("layout") int i2, @Query("to_open_id") String str);

    @GET("/webcast/openapi/linkmic_audience/invite/")
    Observable<d<o>> invite(@Query("room_id") long j, @Query("to_open_id") String str, @Query("layout") int i);

    @GET("/webcast/openapi/linkmic/kick_out/")
    Single<d<Void>> kickOut(@Query("channel_id") long j, @Query("to_open_id") String str, @Query("sec_to_user_id") String str2, @Query("scene") int i);

    @GET("/webcast/openapi/linkmic/kick_out/")
    Single<d<Void>> kickOut(@Query("channel_id") long j, @Query("to_open_id") String str, @Query("sec_to_user_id") String str2, @Query("scene") int i, @Query("request_source") String str3);

    @GET("/webcast/linkmic_audience/open_pair/")
    Single<d<Void>> openPair(@Query("room_id") long j, @Query("guest_id") String str, @Query("investor_id") String str2);

    @GET("/webcast/openapi/linkmic/permit/")
    Observable<d<com.bytedance.android.live.liveinteract.plantform.model.b>> permit(@Query("channel_id") long j, @Query("permit_status") int i, @Query("room_id") long j2, @Query("apply_open_id") String str, @Query("scene") int i2);

    @GET("/webcast/openapi/linkmic_audience/invite_search/")
    Single<d<i>> searchInvite(@Query("room_id") long j, @Query("query_word") String str);

    @GET("/webcast/openapi/linkmic_audience/call_to_linkmic/")
    Single<d<Object>> sendLinkCall(@Query("room_id") long j);

    @GET("/webcast/openapi/linkmic/switch_scene/")
    Single<d<com.bytedance.android.livesdk.message.linker.f>> switchScene(@Query("channel_id") long j, @Query("room_id") long j2, @Query("from_scene") int i, @Query("to_scene") int i2);

    @GET("/webcast/openapi/linkmic/update_settings/")
    Single<d<Void>> updateAnchorLinkSetting(@Query("room_id") long j, @Query("sec_user_id") String str, @Query("effective_field") int i, @QueryMap Map<String, Object> map);

    @GET("/webcast/linkmic_audience/update_pair_user/")
    Single<d<com.bytedance.android.live.liveinteract.plantform.model.e>> updatePairUser(@Query("room_id") long j, @Query("guest_id") String str, @Query("investor_id") String str2);
}
