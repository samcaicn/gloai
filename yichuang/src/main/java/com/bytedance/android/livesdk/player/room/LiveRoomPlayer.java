package com.bytedance.android.livesdk.player.room;

import android.content.Context;
import com.bytedance.android.live.player.utils.PlayerALogger;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LiveRoomPlayer.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0004H\u0002J\u001c\u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\nH\u0007J\b\u0010\u0019\u001a\u0004\u0018\u00010\u0012J\u001a\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\nH\u0007J&\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\n2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\nH\u0007J\u0018\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\nH\u0002J\"\u0010 \u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u0010#\u001a\u00020\u0006H\u0002J\u0012\u0010$\u001a\u00020!2\b\b\u0001\u0010%\u001a\u00020&H\u0007J\u0018\u0010'\u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\nH\u0007J\u0012\u0010)\u001a\u00020!2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\u001c\u0010)\u001a\u00020!2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010*\u001a\u0004\u0018\u00010\fH\u0007J \u0010)\u001a\u00020!2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0,H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/bytedance/android/livesdk/player/room/LiveRoomPlayer;", "", "()V", "DEFAULT_ROOM_ID", "", "DEFAULT_ROOM_PLAYER_CONTEXT", "", "ROOM_PLAYER_CONTEXT_PREFIX", "curRoomId", "curRoomIsPseudo", "", "currentClient", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "getCurrentClient$annotations", "getCurrentClient", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "playerMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/bytedance/android/livesdk/player/room/IRoomPlayer;", "createRoomPlayer", "Lcom/bytedance/android/livesdk/player/room/RoomPlayerContext;", "identifier", "roomId", "curPlayer", "isShadow", "curRoomPlayer", "destroyRoomPlayer", "context", "Landroid/content/Context;", "findRoomPlayer", "getPlayerContextIdentifier", "shadowPlayer", AppConstants.API_HOST_LOG_PREFIX, "", "playerContext", "msg", "safeCurrentClient", "client", "Lcom/bytedance/android/livesdk/player/room/SafeGetPlayerClient;", "setCurInfo", "pseudo", "stopOtherRoomPlayerClient", "nextClient", "filterClient", "", "live-player-business_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveRoomPlayer {
    private static final long DEFAULT_ROOM_ID = 0;
    private static final String DEFAULT_ROOM_PLAYER_CONTEXT = "default_room";
    private static final String ROOM_PLAYER_CONTEXT_PREFIX = "inner_room:";
    private static long curRoomId;
    private static boolean curRoomIsPseudo;
    public static final LiveRoomPlayer INSTANCE = new LiveRoomPlayer();
    private static final ConcurrentHashMap<String, IRoomPlayer> playerMap = new ConcurrentHashMap<>();

    @JvmStatic
    public static final ILivePlayerClient curPlayer(long j) {
        return curPlayer$default(j, false, 2, null);
    }

    @JvmStatic
    public static final boolean destroyRoomPlayer(long j) {
        return destroyRoomPlayer$default(j, false, null, 6, null);
    }

    @JvmStatic
    public static final boolean destroyRoomPlayer(long j, boolean z) {
        return destroyRoomPlayer$default(j, z, null, 4, null);
    }

    @JvmStatic
    public static final IRoomPlayer findRoomPlayer(long j) {
        return findRoomPlayer$default(j, false, 2, null);
    }

    @JvmStatic
    public static /* synthetic */ void getCurrentClient$annotations() {
    }

    private LiveRoomPlayer() {
    }

    @JvmStatic
    public static final void setCurInfo(long roomId, boolean pseudo) {
        curRoomId = roomId;
    }

    public static final ILivePlayerClient getCurrentClient() {
        return curRoomPlayer(curRoomId, curRoomIsPseudo).getA();
    }

    @JvmStatic
    public static final void safeCurrentClient(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(bVar2, "client");
        ILivePlayerClient currentClient = getCurrentClient();
        if (currentClient != null) {
            bVar2.a(currentClient);
        }
    }

    public final IRoomPlayer curRoomPlayer() {
        return findRoomPlayer(curRoomId, curRoomIsPseudo);
    }

    public static /* synthetic */ IRoomPlayer curRoomPlayer$default(long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return curRoomPlayer(j, z);
    }

    @JvmStatic
    public static final IRoomPlayer curRoomPlayer(long roomId, boolean isShadow) {
        LiveRoomPlayer liveRoomPlayer = INSTANCE;
        String playerContextIdentifier = liveRoomPlayer.getPlayerContextIdentifier(roomId, isShadow);
        IRoomPlayer iRoomPlayer = (IRoomPlayer) ZeusTransformUtils.preCheckCast(playerMap.get(playerContextIdentifier), IRoomPlayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return iRoomPlayer == null ? (IRoomPlayer) ZeusTransformUtils.preCheckCast(liveRoomPlayer.createRoomPlayer(playerContextIdentifier, roomId), IRoomPlayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : iRoomPlayer;
    }

    public static /* synthetic */ ILivePlayerClient curPlayer$default(long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return curPlayer(j, z);
    }

    @JvmStatic
    public static final ILivePlayerClient curPlayer(long roomId, boolean isShadow) {
        return curRoomPlayer(roomId, isShadow).getA();
    }

    public static /* synthetic */ boolean destroyRoomPlayer$default(long j, boolean z, Context context, int i, Object obj) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            context2 = (Context) ZeusTransformUtils.preCheckCast((Object) null, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return destroyRoomPlayer(j, z, context2);
    }

    @JvmStatic
    public static final boolean destroyRoomPlayer(long roomId, boolean isShadow, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LiveRoomPlayer liveRoomPlayer = INSTANCE;
        String playerContextIdentifier = liveRoomPlayer.getPlayerContextIdentifier(roomId, isShadow);
        ConcurrentHashMap<String, IRoomPlayer> concurrentHashMap = playerMap;
        IRoomPlayer iRoomPlayer = (IRoomPlayer) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(playerContextIdentifier), IRoomPlayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iRoomPlayer != null && iRoomPlayer.canRemoveFromClientPool(context2)) {
            liveRoomPlayer.log(roomId, iRoomPlayer, "success remove player context from pool");
            return concurrentHashMap.remove(playerContextIdentifier) != null;
        }
        liveRoomPlayer.log(roomId, iRoomPlayer, "failed remove player context from pool");
        return false;
    }

    public static /* synthetic */ IRoomPlayer findRoomPlayer$default(long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return findRoomPlayer(j, z);
    }

    @JvmStatic
    public static final IRoomPlayer findRoomPlayer(long roomId, boolean isShadow) {
        return (IRoomPlayer) ZeusTransformUtils.preCheckCast(playerMap.get(INSTANCE.getPlayerContextIdentifier(roomId, isShadow)), IRoomPlayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final RoomPlayerContext createRoomPlayer(String str, long j) {
        RoomPlayerContext roomPlayerContext = new RoomPlayerContext(j, str);
        ((Map) ZeusTransformUtils.preCheckCast(playerMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(str, roomPlayerContext);
        log(j, (IRoomPlayer) ZeusTransformUtils.preCheckCast(roomPlayerContext, IRoomPlayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "create room player context, identifier : " + str);
        return roomPlayerContext;
    }

    private final String getPlayerContextIdentifier(long roomId, boolean shadowPlayer) {
        if (roomId < 0) {
            return DEFAULT_ROOM_PLAYER_CONTEXT;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(shadowPlayer ? "shadow_" : "");
        sb.append(ROOM_PLAYER_CONTEXT_PREFIX);
        sb.append(roomId);
        return sb.toString();
    }

    @JvmStatic
    public static final void stopOtherRoomPlayerClient(ILivePlayerClient currentClient, ILivePlayerClient nextClient) {
        ILivePlayerClient a;
        ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(currentClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(nextClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Collection<IRoomPlayer> values = playerMap.values();
        l.c(values, "playerMap.values");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(values, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            IRoomPlayer iRoomPlayer = (IRoomPlayer) ZeusTransformUtils.preCheckCast(it.next(), IRoomPlayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if ((!l.a(iRoomPlayer.getA(), iLivePlayerClient)) && (!l.a(iRoomPlayer.getA(), iLivePlayerClient2)) && (a = iRoomPlayer.getA()) != null) {
                a.stop();
            }
        }
    }

    @JvmStatic
    public static final void stopOtherRoomPlayerClient(ILivePlayerClient currentClient, Set<? extends ILivePlayerClient> filterClient) {
        ILivePlayerClient a;
        ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(currentClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Set set = (Set) ZeusTransformUtils.wrapperContextForParams(filterClient, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(set, "filterClient");
        Collection<IRoomPlayer> values = playerMap.values();
        l.c(values, "playerMap.values");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(values, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            IRoomPlayer iRoomPlayer = (IRoomPlayer) ZeusTransformUtils.preCheckCast(it.next(), IRoomPlayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if ((!l.a(iRoomPlayer.getA(), iLivePlayerClient)) && !s.a((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), iRoomPlayer.getA()) && (a = iRoomPlayer.getA()) != null) {
                a.stop();
            }
        }
    }

    @JvmStatic
    public static final void stopOtherRoomPlayerClient(ILivePlayerClient currentClient) {
        ILivePlayerClient a;
        ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(currentClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Collection<IRoomPlayer> values = playerMap.values();
        l.c(values, "playerMap.values");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(values, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            IRoomPlayer iRoomPlayer = (IRoomPlayer) ZeusTransformUtils.preCheckCast(it.next(), IRoomPlayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if ((!l.a(iRoomPlayer.getA(), iLivePlayerClient)) && (a = iRoomPlayer.getA()) != null) {
                a.stop();
            }
        }
    }

    private final void log(long roomId, IRoomPlayer playerContext, String msg) {
        IRoomPlayer iRoomPlayer = (IRoomPlayer) ZeusTransformUtils.wrapperContextForParams(playerContext, IRoomPlayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        StringBuilder sb = new StringBuilder();
        sb.append("[player_context@");
        sb.append(iRoomPlayer != null ? iRoomPlayer.hashCode() : 0);
        sb.append("][");
        sb.append(roomId);
        sb.append("]:");
        sb.append(msg);
        PlayerALogger.d(IRoomPlayer.TAG_LIFE_CYCLE, sb.toString());
    }
}
