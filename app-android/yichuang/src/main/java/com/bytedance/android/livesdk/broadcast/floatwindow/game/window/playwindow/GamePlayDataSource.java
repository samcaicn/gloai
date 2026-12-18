package com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.broadcast.api.GamePlayRetrofitApi;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.BaseGamePlayResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.InteractionPlayConfigResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.InteractionPlayOpenResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.RoomGameEntranceResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.RoomGamePlayData;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayApplyListResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayConfigResp;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlayJoinType;
import com.bytedance.android.livesdk.broadcast.floatwindow.game.window.playwindow.models.TeamPlaySubmitResp;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* compiled from: GamePlayDataSource.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Je\u0010\f\u001a\u00020\r2#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f28\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0016Jm\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00042#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f28\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0016Jm\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00042#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u001e¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00140\u000f28\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0016Je\u0010 \u001a\u00020\r2#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010!¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f28\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0016Jw\u0010\"\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u00042#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010$¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f28\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0016Je\u0010%\u001a\u00020\r2#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010&¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f28\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0016Jo\u0010%\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010&¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f28\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0016J0\u0010'\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010\u001e2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00140,Jw\u0010-\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010.\u001a\u00020\u00042#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010/¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f28\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0016H\u0002Jm\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\u00042#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010/¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f28\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0016Jm\u00100\u001a\u00020\r2\u0006\u00101\u001a\u0002022#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u000103¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f28\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0016Jw\u00100\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u00101\u001a\u0002022#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u000103¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f28\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0016H\u0002Ju\u00104\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u00042#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f28\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0016Ju\u00106\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u00042#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000f28\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u00067"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/GamePlayDataSource;", "", "()V", "TAG", "", "gameId", "getGameId", "()Ljava/lang/String;", "roomId", "", "getRoomId", "()J", "closeInteractionPlay", "Lio/reactivex/disposables/Disposable;", "onResult", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/BaseGamePlayResp;", "Lkotlin/ParameterName;", "name", "result", "", "onFail", "Lkotlin/Function2;", "", "errorCode", "errMsg", "closeTeamPlay", "playId", "fetchGamePlayEntrance", "openRoomId", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/RoomGameEntranceResp;", "data", "fetchInteractionPlayConfig", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/InteractionPlayConfigResp;", "fetchTeamPlayApplyList", "cursor", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayApplyListResp;", "fetchTeamPlayConfig", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayConfigResp;", "openGamePlay", "hostConfigInfo", "Lorg/json/JSONObject;", "gameEntranceResp", "onTeamPlayOpened", "Lkotlin/Function0;", "openInteractionPlay", "playInfoId", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/InteractionPlayOpenResp;", "openTeamPlay", "joinType", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlayJoinType;", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlaySubmitResp;", "teamPlayApplyPermit", "userId", "teamPlayKickOut", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GamePlayDataSource {
    public static final GamePlayDataSource a = new GamePlayDataSource();

    /* compiled from: GamePlayDataSource.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/TeamPlaySubmitResp;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function1<TeamPlaySubmitResp, ab> {
        final /* synthetic */ Function0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Function0 function0) {
            super(1);
            this.a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((TeamPlaySubmitResp) ZeusTransformUtils.preCheckCast(obj, TeamPlaySubmitResp.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(TeamPlaySubmitResp teamPlaySubmitResp) {
            String playId = teamPlaySubmitResp != null ? teamPlaySubmitResp.getPlayId() : null;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(playId, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("openTeamPlay failed, playId is null message:");
                sb.append(teamPlaySubmitResp != null ? teamPlaySubmitResp.getA() : null);
                sb.append(", prompts:");
                sb.append(teamPlaySubmitResp != null ? teamPlaySubmitResp.getB() : null);
                com.bytedance.android.live.core.b_.a.e("GamePlayDataSource", sb.toString());
                return;
            }
            this.a.invoke();
            com.bytedance.android.live.core.b_.a.c("GamePlayDataSource", "openTeamPlay success, playId: " + playId);
        }
    }

    /* compiled from: GamePlayDataSource.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends kotlin.jvm.internal.m implements Function2<Integer, String, ab> {
        public static final g a = new g();

        g() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            com.bytedance.android.live.core.b_.a.e("GamePlayDataSource", "openTeamPlay error, errorCode: " + i + ", errMsg: " + str);
        }
    }

    /* compiled from: GamePlayDataSource.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/playwindow/models/InteractionPlayOpenResp;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends kotlin.jvm.internal.m implements Function1<InteractionPlayOpenResp, ab> {
        public static final h a = new h();

        h() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((InteractionPlayOpenResp) ZeusTransformUtils.preCheckCast(obj, InteractionPlayOpenResp.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(InteractionPlayOpenResp interactionPlayOpenResp) {
            String playId = interactionPlayOpenResp != null ? interactionPlayOpenResp.getPlayId() : null;
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(playId, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("openInteractionPlay failed, playId is null message:");
                sb.append(interactionPlayOpenResp != null ? interactionPlayOpenResp.getA() : null);
                sb.append(", prompts:");
                sb.append(interactionPlayOpenResp != null ? interactionPlayOpenResp.getB() : null);
                com.bytedance.android.live.core.b_.a.e("GamePlayDataSource", sb.toString());
                return;
            }
            com.bytedance.android.live.core.b_.a.c("GamePlayDataSource", "openInteractionPlay success, playId: " + playId);
        }
    }

    /* compiled from: GamePlayDataSource.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "errorCode", "", "errMsg", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends kotlin.jvm.internal.m implements Function2<Integer, String, ab> {
        public static final i a = new i();

        i() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue(), (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(int i, String str) {
            com.bytedance.android.live.core.b_.a.e("GamePlayDataSource", "openInteractionPlay error, errorCode: " + i + ", errMsg: " + str);
        }
    }

    private GamePlayDataSource() {
    }

    public final String a() {
        String gameId = ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).gameId();
        return gameId != null ? gameId : "";
    }

    public final long b() {
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            return currentRoom.getId();
        }
        return 0L;
    }

    public final Disposable a(String str, Function1<? super RoomGameEntranceResp, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "openRoomId");
        kotlin.jvm.internal.l.d(function12, "onResult");
        kotlin.jvm.internal.l.d(function22, "onFail");
        Observable observeOn = ((GamePlayRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GamePlayRetrofitApi.class), GamePlayRetrofitApi.class, "com.byted.broadcast.lite")).fetchGamePlayEntrance(a(), str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        kotlin.jvm.internal.l.b(observeOn, "this\n    .subscribeOn(Sc…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(function12), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "this\n    .subscribeOn(Sc…nSuccess.invoke(result) }");
        return subscribe;
    }

    public final void a(long j2, JSONObject jSONObject, RoomGameEntranceResp roomGameEntranceResp, Function0<ab> function0) {
        RoomGamePlayData interactionPLayData;
        RoomGamePlayData teamPLayData;
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function02, "onTeamPlayOpened");
        if (jSONObject == null || roomGameEntranceResp == null) {
            return;
        }
        String optString = jSONObject.optString("team_play_join_mode", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        kotlin.jvm.internal.l.b(optString, "hostConfigInfo.optString…eam_play_join_mode\", \"0\")");
        Integer c2 = n.c(optString);
        int intValue = c2 != null ? c2.intValue() : 0;
        TeamPlayJoinType[] values = TeamPlayJoinType.values();
        TeamPlayJoinType teamPlayJoinType = (intValue < 0 || intValue > kotlin.collections.j.h(values)) ? TeamPlayJoinType.Undefined : values[intValue];
        if (teamPlayJoinType.compareTo((TeamPlayJoinType) ZeusTransformUtils.preCheckCast(TeamPlayJoinType.Undefined, Enum.class, "com.byted.broadcast.lite")) > 0 && (teamPLayData = roomGameEntranceResp.getTeamPLayData()) != null && teamPLayData.getShowEntrance()) {
            a(j2, teamPlayJoinType, (Function1<? super TeamPlaySubmitResp, ab>) ZeusTransformUtils.preCheckCast(new f(function02), Function1.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(g.a, Function2.class, "com.byted.broadcast.lite"));
        }
        String optString2 = jSONObject.optString("interaction_play_info_id", "");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(optString2, CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || charSequence.length() == 0) || (interactionPLayData = roomGameEntranceResp.getInteractionPLayData()) == null || !interactionPLayData.getShowEntrance()) {
            return;
        }
        a(j2, optString2, (Function1<? super InteractionPlayOpenResp, ab>) ZeusTransformUtils.preCheckCast(h.a, Function1.class, "com.byted.broadcast.lite"), (Function2<? super Integer, ? super String, ab>) ZeusTransformUtils.preCheckCast(i.a, Function2.class, "com.byted.broadcast.lite"));
    }

    public final Disposable a(Function1<? super TeamPlayConfigResp, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1<? super TeamPlayConfigResp, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2<? super Integer, ? super String, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function12, "onResult");
        kotlin.jvm.internal.l.d(function22, "onFail");
        return b(null, function12, function22);
    }

    public final Disposable b(String str, Function1<? super TeamPlayConfigResp, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function12, "onResult");
        kotlin.jvm.internal.l.d(function22, "onFail");
        Observable observeOn = GamePlayRetrofitApi.a.a((GamePlayRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GamePlayRetrofitApi.class), GamePlayRetrofitApi.class, "com.byted.broadcast.lite"), str, a(), b(), (String) null, 0, 0, 56, (Object) null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        kotlin.jvm.internal.l.b(observeOn, "this\n    .subscribeOn(Sc…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(function12), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "this\n    .subscribeOn(Sc…nSuccess.invoke(result) }");
        return subscribe;
    }

    public final Disposable a(TeamPlayJoinType teamPlayJoinType, Function1<? super TeamPlaySubmitResp, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1<? super TeamPlaySubmitResp, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2<? super Integer, ? super String, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(teamPlayJoinType, "joinType");
        kotlin.jvm.internal.l.d(function12, "onResult");
        kotlin.jvm.internal.l.d(function22, "onFail");
        return a(b(), teamPlayJoinType, function12, function22);
    }

    private final Disposable a(long j2, TeamPlayJoinType teamPlayJoinType, Function1<? super TeamPlaySubmitResp, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        Observable observeOn = GamePlayRetrofitApi.a.a((GamePlayRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GamePlayRetrofitApi.class), GamePlayRetrofitApi.class, "com.byted.broadcast.lite"), a(), j2, teamPlayJoinType.ordinal(), null, 0, 0, 0, 0, 248, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        kotlin.jvm.internal.l.b(observeOn, "this\n    .subscribeOn(Sc…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new k(function12), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "this\n    .subscribeOn(Sc…nSuccess.invoke(result) }");
        return subscribe;
    }

    public final Disposable a(String str, String str2, Function1<? super TeamPlayApplyListResp, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "playId");
        kotlin.jvm.internal.l.d(function12, "onResult");
        kotlin.jvm.internal.l.d(function22, "onFail");
        Observable observeOn = GamePlayRetrofitApi.a.a((GamePlayRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GamePlayRetrofitApi.class), GamePlayRetrofitApi.class, "com.byted.broadcast.lite"), str, str2, 0, 0, 0, 28, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        kotlin.jvm.internal.l.b(observeOn, "this\n    .subscribeOn(Sc…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(function12), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "this\n    .subscribeOn(Sc…nSuccess.invoke(result) }");
        return subscribe;
    }

    /* compiled from: GamePromotionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "T", "result", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V", "com/bytedance/android/livesdk/broadcast/game/GamePromotionManagerKt$simpleSubscribe$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<T> {
        final /* synthetic */ Function1 a;

        public a(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public final void accept(T t) {
            this.a.invoke(((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite")).data);
        }
    }

    /* compiled from: GamePromotionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "T", "result", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V", "com/bytedance/android/livesdk/broadcast/game/GamePromotionManagerKt$simpleSubscribe$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<T> {
        final /* synthetic */ Function1 a;

        public b(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public final void accept(T t) {
            this.a.invoke(((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite")).data);
        }
    }

    /* compiled from: GamePromotionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "T", "result", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V", "com/bytedance/android/livesdk/broadcast/game/GamePromotionManagerKt$simpleSubscribe$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<T> {
        final /* synthetic */ Function1 a;

        public c(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public final void accept(T t) {
            this.a.invoke(((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite")).data);
        }
    }

    /* compiled from: GamePromotionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "T", "result", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V", "com/bytedance/android/livesdk/broadcast/game/GamePromotionManagerKt$simpleSubscribe$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<T> {
        final /* synthetic */ Function1 a;

        public d(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public final void accept(T t) {
            this.a.invoke(((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite")).data);
        }
    }

    /* compiled from: GamePromotionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "T", "result", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V", "com/bytedance/android/livesdk/broadcast/game/GamePromotionManagerKt$simpleSubscribe$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<T> {
        final /* synthetic */ Function1 a;

        public e(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public final void accept(T t) {
            this.a.invoke(((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite")).data);
        }
    }

    /* compiled from: GamePromotionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "T", "result", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V", "com/bytedance/android/livesdk/broadcast/game/GamePromotionManagerKt$simpleSubscribe$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j<T> implements Consumer<T> {
        final /* synthetic */ Function1 a;

        public j(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public final void accept(T t) {
            this.a.invoke(((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite")).data);
        }
    }

    /* compiled from: GamePromotionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "T", "result", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V", "com/bytedance/android/livesdk/broadcast/game/GamePromotionManagerKt$simpleSubscribe$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T> implements Consumer<T> {
        final /* synthetic */ Function1 a;

        public k(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public final void accept(T t) {
            this.a.invoke(((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite")).data);
        }
    }

    /* compiled from: GamePromotionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "T", "result", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V", "com/bytedance/android/livesdk/broadcast/game/GamePromotionManagerKt$simpleSubscribe$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l<T> implements Consumer<T> {
        final /* synthetic */ Function1 a;

        public l(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public final void accept(T t) {
            this.a.invoke(((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite")).data);
        }
    }

    /* compiled from: GamePromotionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "T", "result", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Object;)V", "com/bytedance/android/livesdk/broadcast/game/GamePromotionManagerKt$simpleSubscribe$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.b.a$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m<T> implements Consumer<T> {
        final /* synthetic */ Function1 a;

        public m(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public final void accept(T t) {
            this.a.invoke(((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(t, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite")).data);
        }
    }

    public final Disposable b(String str, String str2, Function1<? super BaseGamePlayResp, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "playId");
        kotlin.jvm.internal.l.d(str2, "userId");
        kotlin.jvm.internal.l.d(function12, "onResult");
        kotlin.jvm.internal.l.d(function22, "onFail");
        Observable observeOn = GamePlayRetrofitApi.a.a((GamePlayRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GamePlayRetrofitApi.class), GamePlayRetrofitApi.class, "com.byted.broadcast.lite"), str, str2, 0, 4, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        kotlin.jvm.internal.l.b(observeOn, "this\n    .subscribeOn(Sc…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new l(function12), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "this\n    .subscribeOn(Sc…nSuccess.invoke(result) }");
        return subscribe;
    }

    public final Disposable c(String str, String str2, Function1<? super BaseGamePlayResp, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "playId");
        kotlin.jvm.internal.l.d(str2, "userId");
        kotlin.jvm.internal.l.d(function12, "onResult");
        kotlin.jvm.internal.l.d(function22, "onFail");
        Observable observeOn = GamePlayRetrofitApi.a.b((GamePlayRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GamePlayRetrofitApi.class), GamePlayRetrofitApi.class, "com.byted.broadcast.lite"), str, str2, 0, 4, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        kotlin.jvm.internal.l.b(observeOn, "this\n    .subscribeOn(Sc…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new m(function12), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "this\n    .subscribeOn(Sc…nSuccess.invoke(result) }");
        return subscribe;
    }

    public final Disposable c(String str, Function1<? super BaseGamePlayResp, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "playId");
        kotlin.jvm.internal.l.d(function12, "onResult");
        kotlin.jvm.internal.l.d(function22, "onFail");
        Observable observeOn = GamePlayRetrofitApi.a.a((GamePlayRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GamePlayRetrofitApi.class), GamePlayRetrofitApi.class, "com.byted.broadcast.lite"), str, 0, 2, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        kotlin.jvm.internal.l.b(observeOn, "this\n    .subscribeOn(Sc…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(function12), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "this\n    .subscribeOn(Sc…nSuccess.invoke(result) }");
        return subscribe;
    }

    public final Disposable b(Function1<? super InteractionPlayConfigResp, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function12, "onResult");
        kotlin.jvm.internal.l.d(function22, "onFail");
        Observable observeOn = GamePlayRetrofitApi.a.a((GamePlayRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GamePlayRetrofitApi.class), GamePlayRetrofitApi.class, "com.byted.broadcast.lite"), a(), b(), 0, null, 12, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        kotlin.jvm.internal.l.b(observeOn, "this\n    .subscribeOn(Sc…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(function12), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "this\n    .subscribeOn(Sc…nSuccess.invoke(result) }");
        return subscribe;
    }

    public final Disposable d(String str, Function1<? super InteractionPlayOpenResp, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1<? super InteractionPlayOpenResp, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2<? super Integer, ? super String, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(str, "playInfoId");
        kotlin.jvm.internal.l.d(function12, "onResult");
        kotlin.jvm.internal.l.d(function22, "onFail");
        return a(b(), str, function12, function22);
    }

    private final Disposable a(long j2, String str, Function1<? super InteractionPlayOpenResp, ab> function1, Function2<? super Integer, ? super String, ab> function2) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function2 function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        Observable observeOn = GamePlayRetrofitApi.a.a((GamePlayRetrofitApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(GamePlayRetrofitApi.class), GamePlayRetrofitApi.class, "com.byted.broadcast.lite"), a(), j2, str, 0, (String) null, 0, 56, (Object) null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        kotlin.jvm.internal.l.b(observeOn, "this\n    .subscribeOn(Sc…dSchedulers.mainThread())");
        Disposable subscribe = com.bytedance.android.livesdk.broadcast.game.a.a(observeOn, (Function2<? super Integer, ? super String, ab>) function22).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new j(function12), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "this\n    .subscribeOn(Sc…nSuccess.invoke(result) }");
        return subscribe;
    }
}
