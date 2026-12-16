package com.bytedance.android.livesdk.player.room;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.player.utils.PlayerALogger;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.room.IRoomPlayer;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.PlayerClientType;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: RoomPlayerContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010 \u001a\u00020\u0012H\u0016J\u0010\u0010!\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\n\u0010\"\u001a\u0004\u0018\u00010\bH\u0016J\n\u0010#\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&H\u0016J\u001a\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u00052\b\b\u0002\u0010)\u001a\u00020\u001dH\u0002J\n\u0010*\u001a\u0004\u0018\u00010\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0018\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u001dH\u0016J\b\u0010\u0002\u001a\u00020\u0003H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006."}, d2 = {"Lcom/bytedance/android/livesdk/player/room/RoomPlayerContext;", "Lcom/bytedance/android/livesdk/player/room/IRoomPlayer;", "roomId", "", "playerContextIdentifier", "", "(JLjava/lang/String;)V", "curActivityContext", "Landroid/content/Context;", "livePlayerService", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerService;", "getLivePlayerService", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerService;", "livePlayerService$delegate", "Lkotlin/Lazy;", "livePlayerView", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerView;", "playerClient", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "playerConfig", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;", "getPlayerContextIdentifier", "()Ljava/lang/String;", "getRoomId", "()J", "bindActivityContext", "", "context", "canRemoveFromClientPool", "", "createLivePlayerView", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "createPlayer", "createPlayerConfig", "curBindActivityContext", "getLivePlayerView", "init", Api.COL_PARAM, "Lcom/bytedance/android/livesdk/player/room/IRoomPlayer$InitParams;", AppConstants.API_HOST_LOG_PREFIX, "msg", "isSimple", "player", "resetPlayer", "release", "isEndRoom", "live-player-business_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.room.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RoomPlayerContext implements IRoomPlayer {
    private ILivePlayerClient a;
    private Context b;
    private LivePlayerConfig c;
    private final g d;
    private LivePlayerView e;
    private final long f;
    private final String g;

    private final ILivePlayerService a() {
        return (ILivePlayerService) ZeusTransformUtils.preCheckCast(this.d.a(), ILivePlayerService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public RoomPlayerContext(long j, String str) {
        l.e(str, "playerContextIdentifier");
        this.f = j;
        this.g = str;
        this.d = h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a(this, "create room player context; identifier : " + str, false, 2, null);
    }

    /* compiled from: RoomPlayerContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerService;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.room.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<ILivePlayerService> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ILivePlayerService invoke() {
            return LivePlayer.playerService();
        }
    }

    @Override // com.bytedance.android.livesdk.player.room.IRoomPlayer
    public void init(IRoomPlayer.InitParams params) {
        l.e(params, Api.COL_PARAM);
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(params.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a(this, "init activity context : " + ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(params.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), false, 2, null);
    }

    @Override // com.bytedance.android.livesdk.player.room.IRoomPlayer
    /* renamed from: player, reason: from getter */
    public ILivePlayerClient getA() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.player.room.IRoomPlayer
    public ILivePlayerClient createPlayer() {
        ILivePlayerClient iLivePlayerClient = this.a;
        if (iLivePlayerClient != null) {
            l.a(iLivePlayerClient);
            return iLivePlayerClient;
        }
        ILivePlayerClient createClient = a().createClient(a(this.f));
        this.a = createClient;
        return createClient;
    }

    @Override // com.bytedance.android.livesdk.player.room.IRoomPlayer
    public void resetPlayer(boolean release, boolean isEndRoom) {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> reset;
        ILivePlayerClient iLivePlayerClient = this.a;
        if (iLivePlayerClient != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (reset = eventHub.getReset()) != null) {
            reset.setValue(Boolean.valueOf(release));
        }
        if (release) {
            LivePlayerView livePlayerView = this.e;
            if (livePlayerView != null) {
                livePlayerView.release();
            }
            this.a = (ILivePlayerClient) ZeusTransformUtils.preCheckCast((Object) null, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            ILivePlayerClient iLivePlayerClient2 = this.a;
            if (iLivePlayerClient2 != null) {
                iLivePlayerClient2.stop();
            }
        }
        a().checkAudioMixedEvent(this.a);
    }

    @Override // com.bytedance.android.livesdk.player.room.IRoomPlayer
    public boolean canRemoveFromClientPool(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.a == null) {
            return true;
        }
        if (context2 != null && (!l.a(context2, this.b))) {
            a(this, "remove player context failed! cur activity context : " + this.b + " ; fragment destroy context : " + context2, false, 2, null);
            return false;
        }
        ILivePlayerClient iLivePlayerClient = this.a;
        State currentState = iLivePlayerClient != null ? iLivePlayerClient.getCurrentState() : null;
        if (!ZeusTransformUtils.instanceOf(currentState, State.Released.class) && !ZeusTransformUtils.instanceOf(currentState, State.Stopped.class)) {
            a(this, "release player on fragment destroy", false, 2, null);
            resetPlayer(true, true);
        }
        a(this, "set player client as null on fragment destroy", false, 2, null);
        this.a = (ILivePlayerClient) ZeusTransformUtils.preCheckCast((Object) null, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return true;
    }

    @Override // com.bytedance.android.livesdk.player.room.IRoomPlayer
    /* renamed from: roomId, reason: from getter */
    public long getF() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdk.player.room.IRoomPlayer
    public void bindActivityContext(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!l.a(context2, this.b)) {
            a(this, "bind activity context : " + context2, false, 2, null);
        }
        this.b = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdk.player.room.IRoomPlayer
    /* renamed from: curBindActivityContext, reason: from getter */
    public Context getB() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.player.room.IRoomPlayer
    /* renamed from: playerConfig, reason: from getter */
    public LivePlayerConfig getC() {
        return this.c;
    }

    @Override // com.bytedance.android.livesdk.player.room.IRoomPlayer
    public AbsLivePlayerView createLivePlayerView(Context context, long roomId) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(context2, "context");
        LivePlayerConfig a2 = a(roomId);
        a2.setClient(createPlayer());
        a2.setReusePreSceneTextureRenderView(true);
        LivePlayerView livePlayerView = new LivePlayerView(context2, a2);
        this.e = livePlayerView;
        return (AbsLivePlayerView) ZeusTransformUtils.preCheckCast(livePlayerView, AbsLivePlayerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final LivePlayerConfig a(long j) {
        if (this.c == null) {
            this.c = new LivePlayerConfig(LivePlayerScene.INSTANCE.getINNER_DRAW(), String.valueOf(j), PlayerClientType.NORMAL, true, null, true, false, null, false, 0, false, 976, null);
        }
        IRenderView.RenderViewType renderViewType = IRenderView.RenderViewType.TEXTURE_VIEW;
        LivePlayerConfig livePlayerConfig = this.c;
        if (livePlayerConfig != null) {
            livePlayerConfig.setRenderViewType(renderViewType);
        }
        LivePlayerConfig livePlayerConfig2 = this.c;
        return livePlayerConfig2 != null ? livePlayerConfig2 : new LivePlayerConfig(LivePlayerScene.INSTANCE.getINNER_DRAW(), String.valueOf(j), PlayerClientType.NORMAL, true, null, true, false, renderViewType, false, 0, false, 848, null);
    }

    @Override // com.bytedance.android.livesdk.player.room.IRoomPlayer
    /* renamed from: getLivePlayerView, reason: from getter */
    public LivePlayerView getE() {
        return this.e;
    }

    static /* synthetic */ void a(RoomPlayerContext roomPlayerContext, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        roomPlayerContext.a(str, z);
    }

    private final void a(String str, boolean z) {
        IPlayerLogger logger;
        ILivePlayerClient iLivePlayerClient = this.a;
        if (iLivePlayerClient != null && (logger = iLivePlayerClient.logger()) != null) {
            ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(logger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "[player_context@" + logger.hashCode() + "]:" + str, null, z, 2, null);
            if (logger != null) {
                return;
            }
        }
        PlayerALogger.d(IRoomPlayer.TAG_LIFE_CYCLE, "[player_context@" + hashCode() + "][" + this.f + "]:" + str);
        ab abVar = ab.a;
    }
}
