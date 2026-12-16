package com.bytedance.android.livesdk.broadcast.api;

import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.BaseGamePlayResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.InteractionPlayConfigResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.InteractionPlayOpenResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.RoomGameEntranceResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayApplyListResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayConfigResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlaySubmitResp;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import kotlin.Metadata;

/* compiled from: GamePlayRetrofitApi.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\u000bH'J*\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u00032\b\b\u0001\u0010\r\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\u000bH'J*\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0010\u001a\u00020\u0007H'J>\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010\u0013\u001a\u00020\u0007H'JJ\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00040\u00032\b\b\u0001\u0010\r\u001a\u00020\u00072\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\u0017\u001a\u00020\u000b2\b\b\u0003\u0010\u0018\u001a\u00020\u000b2\b\b\u0003\u0010\n\u001a\u00020\u000bH'JT\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00040\u00032\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\u001b\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010\u001c\u001a\u00020\u000bH'JR\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u001f\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010 \u001a\u00020\u00072\b\b\u0003\u0010!\u001a\u00020\u000bH'Jf\u0010\"\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010$\u001a\u00020\u000b2\b\b\u0003\u0010 \u001a\u00020\u00072\b\b\u0003\u0010%\u001a\u00020\u000b2\b\b\u0003\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010&\u001a\u00020\u000b2\b\b\u0003\u0010\u001c\u001a\u00020\u000bH'J4\u0010'\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u00032\b\b\u0001\u0010\r\u001a\u00020\u00072\b\b\u0001\u0010(\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\u000bH'J4\u0010)\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u00032\b\b\u0001\u0010\r\u001a\u00020\u00072\b\b\u0001\u0010(\u001a\u00020\u00072\b\b\u0003\u0010\n\u001a\u00020\u000bH'¨\u0006*"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/api/GamePlayRetrofitApi;", "", "closeInteractionPlay", "Lio/reactivex/Observable;", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/BaseGamePlayResp;", "gameId", "", "roomId", "", "liveId", "", "closeTeamPlay", "playId", "fetchGamePlayEntrance", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/RoomGameEntranceResp;", "openRoomId", "fetchInteractionPlayConfig", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/InteractionPlayConfigResp;", "playTypeList", "fetchTeamPlayApplyList", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayApplyListResp;", "cursor", "count", "sortStrategy", "fetchTeamPlayConfig", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayConfigResp;", "fromSource", "scene", "openInteractionPlay", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/InteractionPlayOpenResp;", "playInfoId", "enterMethod", "env", "openTeamPlay", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlaySubmitResp;", "joinType", "joinCondition", "type", "teamPlayApplyPermit", "userId", "teamPlayKickOut", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface GamePlayRetrofitApi {
    @FormUrlEncoded
    @POST("/webcast/gameplay/link/interaction_play/close")
    Observable<d<BaseGamePlayResp>> closeInteractionPlay(@Field("game_id") String gameId, @Field("room_id") long roomId, @Query("live_id") int liveId);

    @GET("/webcast/gameplay/link/team_play/close")
    Observable<d<BaseGamePlayResp>> closeTeamPlay(@Query("play_id") String playId, @Query("live_id") int liveId);

    @GET("/webcast/openapi/lightweight_room/game_entrance/")
    Observable<d<RoomGameEntranceResp>> fetchGamePlayEntrance(@Query("game_id") String gameId, @Query("open_room_id") String openRoomId);

    @FormUrlEncoded
    @POST("/webcast/gameplay/link/anchor/play_description")
    Observable<d<InteractionPlayConfigResp>> fetchInteractionPlayConfig(@Field("game_id") String gameId, @Field("room_id") long roomId, @Query("live_id") int liveId, @Field("link_play_type_list") String playTypeList);

    @GET("/webcast/gameplay/link/team_play/apply_list")
    Observable<d<TeamPlayApplyListResp>> fetchTeamPlayApplyList(@Query("play_id") String playId, @Query("cursor") String cursor, @Query("count") int count, @Query("sort_strategy") int sortStrategy, @Query("live_id") int liveId);

    @GET("/webcast/gameplay/link/team_play/captain_panel")
    Observable<d<TeamPlayConfigResp>> fetchTeamPlayConfig(@Query("play_id") String playId, @Query("game_id") String gameId, @Query("room_id") long roomId, @Query("from_source") String fromSource, @Query("live_id") int liveId, @Query("scene") int scene);

    @FormUrlEncoded
    @POST("/webcast/gameplay/link/interaction_play/open")
    Observable<d<InteractionPlayOpenResp>> openInteractionPlay(@Field("game_id") String gameId, @Field("room_id") long roomId, @Field("play_info_id") String playInfoId, @Query("live_id") int liveId, @Query("enter_method") String enterMethod, @Field("env") int env);

    @GET("/webcast/gameplay/link/team_play/submit")
    Observable<d<TeamPlaySubmitResp>> openTeamPlay(@Query("game_id") String gameId, @Query("room_id") long roomId, @Query("join_type") int joinType, @Query("enter_method") String enterMethod, @Query("join_condition") int joinCondition, @Query("live_id") int liveId, @Query("type") int type, @Query("scene") int scene);

    @GET("/webcast/gameplay/link/team_play/apply_permit")
    Observable<d<BaseGamePlayResp>> teamPlayApplyPermit(@Query("play_id") String playId, @Query("target_user_id") String userId, @Query("live_id") int liveId);

    @GET("/webcast/gameplay/link/team_play/kick_out")
    Observable<d<BaseGamePlayResp>> teamPlayKickOut(@Query("play_id") String playId, @Query("target_user_id") String userId, @Query("live_id") int liveId);

    /* compiled from: GamePlayRetrofitApi.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public static /* synthetic */ Observable a(GamePlayRetrofitApi gamePlayRetrofitApi, String str, String str2, long j, String str3, int i, int i2, int i3, Object obj) {
            GamePlayRetrofitApi gamePlayRetrofitApi2 = (GamePlayRetrofitApi) ZeusTransformUtils.wrapperContextForParams(gamePlayRetrofitApi, GamePlayRetrofitApi.class, "com.byted.broadcast.lite");
            if (obj == null) {
                return gamePlayRetrofitApi2.fetchTeamPlayConfig(str, str2, j, (i3 & 8) != 0 ? "lightweight_live" : str3, (i3 & 16) != 0 ? 1 : i, (i3 & 32) != 0 ? 1 : i2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTeamPlayConfig");
        }

        public static /* synthetic */ Observable a(GamePlayRetrofitApi gamePlayRetrofitApi, String str, long j, int i, String str2, int i2, int i3, int i4, int i5, int i6, Object obj) {
            GamePlayRetrofitApi gamePlayRetrofitApi2 = (GamePlayRetrofitApi) ZeusTransformUtils.wrapperContextForParams(gamePlayRetrofitApi, GamePlayRetrofitApi.class, "com.byted.broadcast.lite");
            if (obj == null) {
                return gamePlayRetrofitApi2.openTeamPlay(str, j, i, (i6 & 8) != 0 ? "lightweight_live" : str2, (i6 & 16) != 0 ? 1 : i2, (i6 & 32) != 0 ? 1 : i3, (i6 & 64) != 0 ? 1 : i4, (i6 & 128) != 0 ? 1 : i5);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openTeamPlay");
        }

        public static /* synthetic */ Observable a(GamePlayRetrofitApi gamePlayRetrofitApi, String str, String str2, int i, int i2, int i3, int i4, Object obj) {
            GamePlayRetrofitApi gamePlayRetrofitApi2 = (GamePlayRetrofitApi) ZeusTransformUtils.wrapperContextForParams(gamePlayRetrofitApi, GamePlayRetrofitApi.class, "com.byted.broadcast.lite");
            if (obj == null) {
                return gamePlayRetrofitApi2.fetchTeamPlayApplyList(str, str2, (i4 & 4) != 0 ? 10 : i, (i4 & 8) != 0 ? 1 : i2, (i4 & 16) != 0 ? 1 : i3);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchTeamPlayApplyList");
        }

        public static /* synthetic */ Observable a(GamePlayRetrofitApi gamePlayRetrofitApi, String str, String str2, int i, int i2, Object obj) {
            GamePlayRetrofitApi gamePlayRetrofitApi2 = (GamePlayRetrofitApi) ZeusTransformUtils.wrapperContextForParams(gamePlayRetrofitApi, GamePlayRetrofitApi.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: teamPlayApplyPermit");
            }
            if ((i2 & 4) != 0) {
                i = 1;
            }
            return gamePlayRetrofitApi2.teamPlayApplyPermit(str, str2, i);
        }

        public static /* synthetic */ Observable b(GamePlayRetrofitApi gamePlayRetrofitApi, String str, String str2, int i, int i2, Object obj) {
            GamePlayRetrofitApi gamePlayRetrofitApi2 = (GamePlayRetrofitApi) ZeusTransformUtils.wrapperContextForParams(gamePlayRetrofitApi, GamePlayRetrofitApi.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: teamPlayKickOut");
            }
            if ((i2 & 4) != 0) {
                i = 1;
            }
            return gamePlayRetrofitApi2.teamPlayKickOut(str, str2, i);
        }

        public static /* synthetic */ Observable a(GamePlayRetrofitApi gamePlayRetrofitApi, String str, int i, int i2, Object obj) {
            GamePlayRetrofitApi gamePlayRetrofitApi2 = (GamePlayRetrofitApi) ZeusTransformUtils.wrapperContextForParams(gamePlayRetrofitApi, GamePlayRetrofitApi.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: closeTeamPlay");
            }
            if ((i2 & 2) != 0) {
                i = 1;
            }
            return gamePlayRetrofitApi2.closeTeamPlay(str, i);
        }

        public static /* synthetic */ Observable a(GamePlayRetrofitApi gamePlayRetrofitApi, String str, long j, int i, String str2, int i2, Object obj) {
            GamePlayRetrofitApi gamePlayRetrofitApi2 = (GamePlayRetrofitApi) ZeusTransformUtils.wrapperContextForParams(gamePlayRetrofitApi, GamePlayRetrofitApi.class, "com.byted.broadcast.lite");
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchInteractionPlayConfig");
            }
            int i3 = (i2 & 4) != 0 ? 1 : i;
            if ((i2 & 8) != 0) {
                str2 = "[2]";
            }
            return gamePlayRetrofitApi2.fetchInteractionPlayConfig(str, j, i3, str2);
        }

        public static /* synthetic */ Observable a(GamePlayRetrofitApi gamePlayRetrofitApi, String str, long j, String str2, int i, String str3, int i2, int i3, Object obj) {
            GamePlayRetrofitApi gamePlayRetrofitApi2 = (GamePlayRetrofitApi) ZeusTransformUtils.wrapperContextForParams(gamePlayRetrofitApi, GamePlayRetrofitApi.class, "com.byted.broadcast.lite");
            if (obj == null) {
                return gamePlayRetrofitApi2.openInteractionPlay(str, j, str2, (i3 & 8) != 0 ? 1 : i, (i3 & 16) != 0 ? "lightweight_live" : str3, (i3 & 32) != 0 ? 0 : i2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openInteractionPlay");
        }
    }
}
