package com.bytedance.android.live.liveinteract.chatroom.chatroom.api;

import com.bytedance.android.live.liveinteract.api.data.LinkAutoMatchModel;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.c;
import com.bytedance.android.live.network.response.b;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface LinkPKApi {
    @GET("/webcast/openapi/linkmic/battle/auto_match/")
    Observable<b<LinkAutoMatchModel, c>> autoMatch(@Query("room_id") long j, @Query("is_first") int i, @Query("match_type") int i2, @Query("sub_type") int i3, @Query("high_way") boolean z);

    @GET("/webcast/openapi/battle/cancel_invite/")
    Observable<d<Void>> battleCancelInvite(@Query("channel_id") long j, @Query("invite_type") int i);

    @GET("/webcast/openapi/linkmic/battle/invite/")
    Observable<d<Void>> battleInvite(@Query("channel_id") long j, @Query("after_punish") boolean z, @Query("invite_type") int i);

    @GET("/webcast/openapi/linkmic/battle/reject/")
    Observable<d<Void>> battleReject(@Query("channel_id") long j, @Query("invite_type") int i);

    @GET("/webcast/openapi/linkmic/battle/stats/")
    Observable<d<RoomLinkInfo>> battleStats(@Query("anchor_id") String str, @Query("room_id") long j);

    @GET("/webcast/openapi/linkmic/battle/cancel_match/")
    Observable<d<Void>> cancleMatch();

    @GET("/webcast/openapi/linkmic/battle/cut_short_count/")
    Observable<d<a>> cutShortCount();

    @GET("/webcast/openapi/linkmic/battle/finish/")
    Observable<d<Void>> finish(@Query("channel_id") long j, @Query("battle_source") int i, @Query("is_cut_short") int i2, @Query("sub_type") long j2, @Query("mode") long j3, @Query("reason") int i3);

    @GET("/hotsoon/linkmic/v3/battle/mode_finish/")
    Observable<d<com.bytedance.android.live.liveinteract.api.data.b>> finishMode(@Query("mode") int i, @Query("channel_id") long j);

    @GET("/webcast/openapi/linkmic/battle/get_settings/")
    Single<d<com.bytedance.android.livesdk.chatroom.g_.a_.a>> getAnchorBattleSetting(@Query("room_id") long j, @Query("open_id") String str, @Query("user_id") String str2, @Query("scene") int i);

    @GET("/hotsoon/linkmic/v3/battle/mode_get/")
    Observable<d<List<Object>>> getMode(@Query("mode") int i);

    @GET("/webcast/openapi/linkmic/battle/open/")
    Observable<d<Void>> openBattle(@Query("channel_id") long j, @Query("duration") int i, @Query("match_type") int i2, @Query("theme") String str);

    @GET("/webcast/openapi/linkmic/battle/open/")
    Observable<d<Void>> openBattle(@Query("channel_id") long j, @Query("duration") long j2, @Query("theme") String str, @Query("mode") long j3, @Query("config") String str2, @Query("invite_type") int i);

    @GET("/webcast/openapi/battle/precision/match/")
    Observable<d<Void>> replyPrecisionMatch(@Query("respond") int i, @Query("precision_match_id") long j);

    @GET("/hotsoon/linkmic/v3/battle/mode_set/")
    Observable<d<Void>> setMode(@Query("mode") int i, @Query("open") int i2);

    @GET("/hotsoon/linkmic/v3/battle/mode_start/")
    Observable<d<Void>> startMode(@Query("mode") int i, @Query("channel_id") long j);

    @GET("/webcast/openapi/linkmic/battle/update_settings/")
    Single<d<Void>> updateAnchorBattleSetting(@Query("room_id") long j, @Query("sec_user_id") String str, @Query("battle_effective_field") int i, @QueryMap Map<String, Object> map);
}
