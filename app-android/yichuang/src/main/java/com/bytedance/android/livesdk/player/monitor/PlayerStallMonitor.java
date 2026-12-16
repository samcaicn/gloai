package com.bytedance.android.livesdk.player.monitor;

import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.utils.PlayerPerformanceUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.log.ILivePlayerUniformLogger;
import com.bytedance.android.livesdkapi.log.IPlayerStallMonitor;
import com.bytedance.android.livesdkapi.model.PlayerStallMonitorConfig;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: PlayerStallMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0002R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/player/monitor/PlayerStallMonitor;", "Lcom/bytedance/android/livesdkapi/log/IPlayerStallMonitor;", "client", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Lcom/bytedance/android/livesdk/player/LivePlayerClient;)V", "clientRef", "Ljava/lang/ref/WeakReference;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livesdkapi/model/PlayerStallMonitorConfig;", "detectCount", "", "playerEventHub", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "releasedListener", "Landroidx/lifecycle/Observer;", "", "startPullListener", Api.KEY_LAUNCH, "", "registerPlayerObserver", "stallDetectFromStreamTrace", Api.KEY_V1, "Lorg/json/JSONObject;", "unRegisterPlayerObserver", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.monitor.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerStallMonitor implements IPlayerStallMonitor {
    private final WeakReference<LivePlayerClient> a;
    private int b;
    private IRoomEventHub c;
    private PlayerStallMonitorConfig d;
    private final Observer<Boolean> e;
    private final Observer<Boolean> f;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PlayerStallMonitor() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.monitor.PlayerStallMonitor.<init>():void");
    }

    /* compiled from: PlayerStallMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_released", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a<T> implements Observer<Boolean> {
        a() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (!l.a(bool, true)) {
                return;
            }
            PlayerStallMonitor.this.b();
        }
    }

    /* compiled from: PlayerStallMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_startPullStream", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T> implements Observer<Boolean> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            PlayerStallMonitor.this.b = 0;
        }
    }

    public PlayerStallMonitor(LivePlayerClient livePlayerClient) {
        this.a = new WeakReference<>(livePlayerClient);
        this.d = (PlayerStallMonitorConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerStallMonitorConfig.class), PlayerStallMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = (Observer) ZeusTransformUtils.preCheckCast(new a(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public /* synthetic */ PlayerStallMonitor(LivePlayerClient livePlayerClient, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (LivePlayerClient) ZeusTransformUtils.preCheckCast((Object) null, LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : livePlayerClient);
    }

    private final void a() {
        IRoomEventHub iRoomEventHub = this.c;
        if (iRoomEventHub != null) {
            iRoomEventHub.getStartPullStream().observeForever(this.e);
            iRoomEventHub.getReleased().observeForever(this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        IRoomEventHub iRoomEventHub = this.c;
        if (iRoomEventHub != null) {
            iRoomEventHub.getStartPullStream().removeObserver(this.e);
            iRoomEventHub.getReleased().removeObserver(this.f);
        }
    }

    @Override // com.bytedance.android.livesdkapi.log.IPlayerStallMonitor
    public void launch() {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = livePlayerClient != null ? livePlayerClient.getEventHub() : null;
        a();
    }

    @Override // com.bytedance.android.livesdkapi.log.IPlayerStallMonitor
    public void stallDetectFromStreamTrace(JSONObject event) {
        LivePlayerClient livePlayerClient;
        LivePlayerLogger livePlayerLogger;
        ILivePlayerUniformLogger uniformLogger;
        String str;
        l.e(event, Api.KEY_V1);
        Object opt = event.opt("event_key");
        String str2 = "";
        if (opt != null) {
            if (l.a(opt, "decode_stall")) {
                str2 = "decode_stall";
            } else if (l.a(opt, "demux_stall")) {
                str2 = "demux_stall";
            } else {
                if (!l.a(opt, "render_stall")) {
                    return;
                }
                Object obj = event.get("type");
                if (!l.a(obj, "video")) {
                    str = l.a(obj, LiveMode.SCENE_AUDIO) ? "audio_render_stall" : "video_render_stall";
                }
                str2 = str;
            }
            ab abVar = ab.a;
        }
        if ((((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0 ? str2 : null) != null) {
            ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
            Map<String, String> a2 = hostService != null ? PlayerPerformanceUtils.a.a(hostService) : null;
            int i = this.b + 1;
            this.b = i;
            if (i % this.d.getStallReportFrequent() != 0 || (livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (livePlayerLogger = livePlayerClient.getLivePlayerLogger()) == null || (uniformLogger = livePlayerLogger.uniformLogger()) == null) {
                return;
            }
            uniformLogger.logException("stall", str2, a2, false);
        }
    }
}
