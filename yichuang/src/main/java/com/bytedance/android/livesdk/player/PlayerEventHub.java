package com.bytedance.android.livesdk.player;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: PlayerEventHub.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J,\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020`2\u001a\u0010a\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00180bH\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\tR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\tR(\u0010\u0017\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00180\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000eR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\f0!X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\tR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u000eR\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\f0!X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010#R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00190\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u000eR\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\f0!X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001eR\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u000eR\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u001eR\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u001eR\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u001eR\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00190\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u000eR\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\f0\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\tR\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\tR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00190\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u000eR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\f0\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\tR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\f0\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\tR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u001eR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u001eR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\f0\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\tR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u000eR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bS\u0010\tR&\u0010T\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070U0\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bV\u0010\u001eR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010\u000eR \u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020[0Z0\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010\t¨\u0006c"}, d2 = {"Lcom/bytedance/android/livesdk/player/PlayerEventHub;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "playerLog", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSpmLogger;", "(Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSpmLogger;)V", "audioRenderStall", "Landroidx/lifecycle/MutableLiveData;", "", "getAudioRenderStall", "()Landroid/arch/lifecycle/MutableLiveData;", "backgroundHandlerRunning", "Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "", "getBackgroundHandlerRunning", "()Lcom/bytedance/ies/sdk/widgets/NextLiveData;", "backgroundStopIn4G", "getBackgroundStopIn4G", "binarySeiUpdate", "Ljava/nio/ByteBuffer;", "getBinarySeiUpdate", "bindRenderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "getBindRenderView", "exceptionEvent", "", "", "getExceptionEvent$live_player_impl_saasCnRelease", "firstFrame", "Lcom/bytedance/android/livesdk/player/PlayerLoggerNextLiveData;", "getFirstFrame", "()Lcom/bytedance/android/livesdk/player/PlayerLoggerNextLiveData;", "isSeiCropping", "liveEnd", "Lcom/bytedance/android/livesdk/player/PlayerLoggerMutableLiveData;", "getLiveEnd", "()Lcom/bytedance/android/livesdk/player/PlayerLoggerMutableLiveData;", "playComplete", "getPlayComplete", "playMonitorLog", "Lorg/json/JSONObject;", "getPlayMonitorLog", "playPrepared", "getPlayPrepared", "playResume", "getPlayResume", "playerBlur", "getPlayerBlur", "playerMediaError", "getPlayerMediaError", "playerMute", "getPlayerMute", "playing", "getPlaying", "playingHandlerRunning", "getPlayingHandlerRunning", "released", "getReleased", "renderViewChanged", "getRenderViewChanged", "reset", "getReset", "resolutionDegrade", "getResolutionDegrade", "roomFinish", "getRoomFinish", "sceneChange", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "getSceneChange", "seiUpdate", "getSeiUpdate", "stallEnd", "getStallEnd", "stallStart", "getStallStart", "startPullStream", "getStartPullStream", "stopped", "getStopped", "surfaceReady", "getSurfaceReady", "switchResolutionError", "getSwitchResolutionError", "videoRenderStall", "getVideoRenderStall", "videoSizeChanged", "Lkotlin/Pair;", "getVideoSizeChanged", "vrLive", "getVrLive", "vrViewAngleChange", "", "", "getVrViewAngleChange", "observeException", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "observer", "Landroidx/lifecycle/Observer;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.aa, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PlayerEventHub implements IRoomEventHub {
    private final MutableLiveData<ILivePlayerScene> A;
    private final PlayerLoggerNextLiveData<Boolean> B;
    private final MutableLiveData<IRenderView> C;
    private final MutableLiveData<Boolean> D;
    private final MutableLiveData<Boolean> E;
    private final com.bytedance.ies.sdk.widgets.e<Boolean> F;
    private final MutableLiveData<List<Float>> G;
    private final MutableLiveData<Boolean> H;
    private final com.bytedance.ies.sdk.widgets.e<Map<String, String>> I;
    private final com.bytedance.ies.sdk.widgets.e<Boolean> a;
    private final PlayerLoggerNextLiveData<Boolean> b;
    private final PlayerLoggerNextLiveData<kotlin.n<Integer, Integer>> c;
    private final com.bytedance.ies.sdk.widgets.e<String> d;
    private final com.bytedance.ies.sdk.widgets.e<ByteBuffer> e;
    private final com.bytedance.ies.sdk.widgets.e<String> f;
    private final PlayerLoggerNextLiveData<Boolean> g;
    private final PlayerLoggerNextLiveData<Boolean> h;
    private final PlayerLoggerNextLiveData<Boolean> i;
    private final PlayerLoggerNextLiveData<Boolean> j;
    private final PlayerLoggerNextLiveData<Boolean> k;
    private final PlayerLoggerMutableLiveData<Boolean> l;
    private final PlayerLoggerMutableLiveData<Boolean> m;
    private final PlayerLoggerNextLiveData<Boolean> n;
    private final com.bytedance.ies.sdk.widgets.e<Boolean> o;
    private final PlayerLoggerMutableLiveData<Boolean> p;
    private final MutableLiveData<Boolean> q;
    private final MutableLiveData<Boolean> r;
    private final MutableLiveData<Integer> s;
    private final MutableLiveData<Integer> t;
    private final MutableLiveData<JSONObject> u;
    private final com.bytedance.ies.sdk.widgets.e<Boolean> v;
    private final com.bytedance.ies.sdk.widgets.e<String> w;
    private final com.bytedance.ies.sdk.widgets.e<Boolean> x;
    private final com.bytedance.ies.sdk.widgets.e<Boolean> y;
    private final PlayerLoggerNextLiveData<Boolean> z;

    public PlayerEventHub(ILivePlayerSpmLogger iLivePlayerSpmLogger) {
        ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.ies.sdk.widgets.e<Boolean> eVar = new com.bytedance.ies.sdk.widgets.e<>();
        eVar.setValue(false);
        kotlin.ab abVar = kotlin.ab.a;
        this.a = eVar;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData = new PlayerLoggerNextLiveData<>(iLivePlayerSpmLogger2, "firstFrame");
        playerLoggerNextLiveData.setValue(false);
        kotlin.ab abVar2 = kotlin.ab.a;
        this.b = playerLoggerNextLiveData;
        this.c = new PlayerLoggerNextLiveData<>(iLivePlayerSpmLogger2, "videoSizeChanged");
        this.d = new com.bytedance.ies.sdk.widgets.e<>();
        this.e = new com.bytedance.ies.sdk.widgets.e<>();
        this.f = new com.bytedance.ies.sdk.widgets.e<>();
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData2 = new PlayerLoggerNextLiveData<>(iLivePlayerSpmLogger2, "playing");
        playerLoggerNextLiveData2.setValue(false);
        kotlin.ab abVar3 = kotlin.ab.a;
        this.g = playerLoggerNextLiveData2;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData3 = new PlayerLoggerNextLiveData<>(iLivePlayerSpmLogger2, "stopped");
        playerLoggerNextLiveData3.setValue(false);
        kotlin.ab abVar4 = kotlin.ab.a;
        this.h = playerLoggerNextLiveData3;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData4 = new PlayerLoggerNextLiveData<>(iLivePlayerSpmLogger2, "released");
        playerLoggerNextLiveData4.setValue(false);
        kotlin.ab abVar5 = kotlin.ab.a;
        this.i = playerLoggerNextLiveData4;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData5 = new PlayerLoggerNextLiveData<>(iLivePlayerSpmLogger2, "playComplete");
        playerLoggerNextLiveData5.setValue(false);
        kotlin.ab abVar6 = kotlin.ab.a;
        this.j = playerLoggerNextLiveData5;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData6 = new PlayerLoggerNextLiveData<>(iLivePlayerSpmLogger2, "playResume");
        playerLoggerNextLiveData6.setValue(false);
        kotlin.ab abVar7 = kotlin.ab.a;
        this.k = playerLoggerNextLiveData6;
        PlayerLoggerMutableLiveData<Boolean> playerLoggerMutableLiveData = new PlayerLoggerMutableLiveData<>(iLivePlayerSpmLogger2, "playerMute");
        playerLoggerMutableLiveData.setValue(false);
        kotlin.ab abVar8 = kotlin.ab.a;
        this.l = playerLoggerMutableLiveData;
        PlayerLoggerMutableLiveData<Boolean> playerLoggerMutableLiveData2 = new PlayerLoggerMutableLiveData<>(iLivePlayerSpmLogger2, "playerBlur");
        playerLoggerMutableLiveData2.setValue(false);
        kotlin.ab abVar9 = kotlin.ab.a;
        this.m = playerLoggerMutableLiveData2;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData7 = new PlayerLoggerNextLiveData<>(iLivePlayerSpmLogger2, "renderViewChanged");
        playerLoggerNextLiveData7.setValue(false);
        kotlin.ab abVar10 = kotlin.ab.a;
        this.n = playerLoggerNextLiveData7;
        com.bytedance.ies.sdk.widgets.e<Boolean> eVar2 = new com.bytedance.ies.sdk.widgets.e<>();
        eVar2.setValue(false);
        kotlin.ab abVar11 = kotlin.ab.a;
        this.o = eVar2;
        PlayerLoggerMutableLiveData<Boolean> playerLoggerMutableLiveData3 = new PlayerLoggerMutableLiveData<>(iLivePlayerSpmLogger2, "liveEnd");
        playerLoggerMutableLiveData3.setValue(false);
        kotlin.ab abVar12 = kotlin.ab.a;
        this.p = playerLoggerMutableLiveData3;
        this.q = new MutableLiveData<>();
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.t = new MutableLiveData<>();
        this.u = new MutableLiveData<>();
        com.bytedance.ies.sdk.widgets.e<Boolean> eVar3 = new com.bytedance.ies.sdk.widgets.e<>();
        eVar3.setValue(false);
        kotlin.ab abVar13 = kotlin.ab.a;
        this.v = eVar3;
        this.w = new com.bytedance.ies.sdk.widgets.e<>();
        com.bytedance.ies.sdk.widgets.e<Boolean> eVar4 = new com.bytedance.ies.sdk.widgets.e<>();
        eVar4.setValue(false);
        kotlin.ab abVar14 = kotlin.ab.a;
        this.x = eVar4;
        com.bytedance.ies.sdk.widgets.e<Boolean> eVar5 = new com.bytedance.ies.sdk.widgets.e<>();
        eVar5.setValue(false);
        kotlin.ab abVar15 = kotlin.ab.a;
        this.y = eVar5;
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData8 = new PlayerLoggerNextLiveData<>(iLivePlayerSpmLogger2, "reset");
        playerLoggerNextLiveData8.setValue(false);
        kotlin.ab abVar16 = kotlin.ab.a;
        this.z = playerLoggerNextLiveData8;
        this.A = new MutableLiveData<>();
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData9 = new PlayerLoggerNextLiveData<>(iLivePlayerSpmLogger2, "startPullStream");
        playerLoggerNextLiveData9.setValue(false);
        kotlin.ab abVar17 = kotlin.ab.a;
        this.B = playerLoggerNextLiveData9;
        this.C = new MutableLiveData<>();
        this.D = new MutableLiveData<>();
        this.E = new MutableLiveData<>();
        com.bytedance.ies.sdk.widgets.e<Boolean> eVar6 = new com.bytedance.ies.sdk.widgets.e<>();
        eVar6.setValue(false);
        kotlin.ab abVar18 = kotlin.ab.a;
        this.F = eVar6;
        this.G = (MutableLiveData) ZeusTransformUtils.preCheckCast(new com.bytedance.ies.sdk.widgets.e(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.H = new MutableLiveData<>();
        com.bytedance.ies.sdk.widgets.e<Map<String, String>> eVar7 = new com.bytedance.ies.sdk.widgets.e<>();
        eVar7.setValue(null);
        kotlin.ab abVar19 = kotlin.ab.a;
        this.I = eVar7;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getBackgroundHandlerRunning() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(t(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getBinarySeiUpdate() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(e(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getFirstFrame() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(b(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getLiveEnd() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(p(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getPlayComplete() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(j(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getPlayPrepared() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(a(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getPlayResume() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(k(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getPlayerBlur() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(m(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getPlayerMediaError() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(f(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getPlayerMute() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(l(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getPlaying() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(g(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getPlayingHandlerRunning() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(s(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getReleased() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(i(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getRenderViewChanged() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(n(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getReset() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(u(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getResolutionDegrade() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(r(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getSeiUpdate() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(d(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getStartPullStream() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(v(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getStopped() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(h(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getSwitchResolutionError() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(q(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData getVideoSizeChanged() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(c(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController.VREvent
    public /* synthetic */ MutableLiveData getVrLive() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(w(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public /* synthetic */ MutableLiveData isSeiCropping() {
        return (MutableLiveData) ZeusTransformUtils.preCheckCast(o(), MutableLiveData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public com.bytedance.ies.sdk.widgets.e<Boolean> a() {
        return this.a;
    }

    public PlayerLoggerNextLiveData<Boolean> b() {
        return this.b;
    }

    public PlayerLoggerNextLiveData<kotlin.n<Integer, Integer>> c() {
        return this.c;
    }

    public com.bytedance.ies.sdk.widgets.e<String> d() {
        return this.d;
    }

    public com.bytedance.ies.sdk.widgets.e<ByteBuffer> e() {
        return this.e;
    }

    public com.bytedance.ies.sdk.widgets.e<String> f() {
        return this.f;
    }

    public PlayerLoggerNextLiveData<Boolean> g() {
        return this.g;
    }

    public PlayerLoggerNextLiveData<Boolean> h() {
        return this.h;
    }

    public PlayerLoggerNextLiveData<Boolean> i() {
        return this.i;
    }

    public PlayerLoggerNextLiveData<Boolean> j() {
        return this.j;
    }

    public PlayerLoggerNextLiveData<Boolean> k() {
        return this.k;
    }

    public PlayerLoggerMutableLiveData<Boolean> l() {
        return this.l;
    }

    public PlayerLoggerMutableLiveData<Boolean> m() {
        return this.m;
    }

    public PlayerLoggerNextLiveData<Boolean> n() {
        return this.n;
    }

    public com.bytedance.ies.sdk.widgets.e<Boolean> o() {
        return this.o;
    }

    public PlayerLoggerMutableLiveData<Boolean> p() {
        return this.p;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public MutableLiveData<Boolean> getStallStart() {
        return this.q;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public MutableLiveData<Boolean> getStallEnd() {
        return this.r;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public MutableLiveData<Integer> getVideoRenderStall() {
        return this.s;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public MutableLiveData<Integer> getAudioRenderStall() {
        return this.t;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public MutableLiveData<JSONObject> getPlayMonitorLog() {
        return this.u;
    }

    public com.bytedance.ies.sdk.widgets.e<Boolean> q() {
        return this.v;
    }

    public com.bytedance.ies.sdk.widgets.e<String> r() {
        return this.w;
    }

    public com.bytedance.ies.sdk.widgets.e<Boolean> s() {
        return this.x;
    }

    public com.bytedance.ies.sdk.widgets.e<Boolean> t() {
        return this.y;
    }

    public PlayerLoggerNextLiveData<Boolean> u() {
        return this.z;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public MutableLiveData<ILivePlayerScene> getSceneChange() {
        return this.A;
    }

    public PlayerLoggerNextLiveData<Boolean> v() {
        return this.B;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public MutableLiveData<IRenderView> getBindRenderView() {
        return this.C;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public MutableLiveData<Boolean> getSurfaceReady() {
        return this.D;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public MutableLiveData<Boolean> getBackgroundStopIn4G() {
        return this.E;
    }

    public com.bytedance.ies.sdk.widgets.e<Boolean> w() {
        return this.F;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController.VREvent
    public MutableLiveData<List<Float>> getVrViewAngleChange() {
        return this.G;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub
    public MutableLiveData<Boolean> getRoomFinish() {
        return this.H;
    }

    public final com.bytedance.ies.sdk.widgets.e<Map<String, String>> x() {
        return this.I;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerException.Observers
    public void observeException(LifecycleOwner lifecycleOwner, Observer<Map<String, String>> observer) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Observer<Map<String, String>> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(lifecycleOwner2, "lifecycleOwner");
        kotlin.jvm.internal.l.e(observer2, "observer");
        this.I.observe(lifecycleOwner2, observer2);
    }
}
