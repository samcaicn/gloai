package com.bytedance.android.livesdk.player.monitor;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.utils.a;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.log.ILivePlayerUniformLogger;
import com.bytedance.android.livesdkapi.log.IPlayerTrafficMonitor;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerTrafficMonitorConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.MagicNumber;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.exception.BytePatchException;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.z;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: PlayerTrafficMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017*\u0003\f\"%\u0018\u0000 U2\u00020\u0001:\u0001UB\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J&\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020 052\u0006\u00106\u001a\u00020 2\b\b\u0002\u00107\u001a\u00020\u0006H\u0002J\b\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u00020 H\u0002J\b\u0010;\u001a\u00020\u000fH\u0002J\u0010\u0010<\u001a\u00020 2\u0006\u0010=\u001a\u00020 H\u0002J\u0012\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010?H\u0002J\b\u0010A\u001a\u00020 H\u0016J\u0010\u0010B\u001a\u0002092\u0006\u0010C\u001a\u00020?H\u0016J\b\u0010D\u001a\u000209H\u0002J\b\u0010E\u001a\u000209H\u0016J\b\u0010F\u001a\u000209H\u0002J\u000e\u0010G\u001a\u0002092\u0006\u0010H\u001a\u00020 J\b\u0010I\u001a\u000209H\u0002J\b\u0010J\u001a\u000209H\u0002J \u0010K\u001a\u0002092\u0006\u00106\u001a\u00020 2\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020 H\u0002J\b\u0010N\u001a\u000209H\u0002J\b\u0010O\u001a\u000209H\u0002J \u0010P\u001a\u0002092\u0006\u0010Q\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u00122\u0006\u00106\u001a\u00020 H\u0002J\u0010\u0010S\u001a\u0002092\u0006\u00106\u001a\u00020 H\u0002J\b\u0010T\u001a\u000209H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#R\u0010\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0004\n\u0002\u0010&R\u000e\u0010'\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020\u00060)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060)X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/bytedance/android/livesdk/player/monitor/PlayerTrafficMonitor;", "Lcom/bytedance/android/livesdkapi/log/IPlayerTrafficMonitor;", "client", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Lcom/bytedance/android/livesdk/player/LivePlayerClient;)V", "appBackground", "", "getAppBackground", "()Z", "setAppBackground", "(Z)V", "appBackgroundListener", "com/bytedance/android/livesdk/player/monitor/PlayerTrafficMonitor$appBackgroundListener$1", "Lcom/bytedance/android/livesdk/player/monitor/PlayerTrafficMonitor$appBackgroundListener$1;", "appBgMobileTraffic", "", "appBgWifiTraffic", "backgroundType", "", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livesdkapi/model/PlayerTrafficMonitorConfig;", "fgMobileTraffic", "fgWifiTraffic", "isKeepAliveLaunched", "isNetworkReceiverRegistered", "keepAliveDisposable", "Lio/reactivex/disposables/Disposable;", "lastAlertTraffic", "lastKeepAliveTraffic", "lastTrafficState", "Lcom/bytedance/android/livesdk/player/monitor/TrafficState;", "network", "", "networkBroadcastReceiver", "com/bytedance/android/livesdk/player/monitor/PlayerTrafficMonitor$networkBroadcastReceiver$1", "Lcom/bytedance/android/livesdk/player/monitor/PlayerTrafficMonitor$networkBroadcastReceiver$1;", "networkChangedListener", "com/bytedance/android/livesdk/player/monitor/PlayerTrafficMonitor$networkChangedListener$1", "Lcom/bytedance/android/livesdk/player/monitor/PlayerTrafficMonitor$networkChangedListener$1;", "playerBackground", "playerBackgroundListener", "Landroidx/lifecycle/Observer;", "playerClient", "Ljava/lang/ref/WeakReference;", "playerConfig", "Lcom/bytedance/android/livesdkapi/model/PlayerConfig;", "playerForegroundListener", "playingListener", "releaseListener", "startPullObserver", "stoppedListener", "trafficSessionId", "calculateTrafficAndScene", "Lkotlin/Pair;", "eventType", "needReport", "disposeLogKeepALive", "", "getCurrentNetwork", "getCurrentTrafficAggregated", "getLiveStreamBaseInfo", Api.KEY_ENCRYPT_RESP_KEY, "getOrPutBasicTrafficData", "Lorg/json/JSONObject;", "extraData", "getTrafficId", "insertDataForTrafficEvent", "data", "internalRelease", Api.KEY_LAUNCH, "launchLogKeepALive", AppConstants.API_HOST_LOG_PREFIX, "msg", "registerNetworkBroadcastReceiver", "registerPlayerObserver", "reportTrafficData", "trafficToReport", "trafficScene", "unRegisterPlayerObserver", "unregisterNetworkBroadcastReceiver", "updateBackgroundState", "newBackground", "newBackgroundType", "updateLastTrafficState", "updateNetworkState", "Companion", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.monitor.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerTrafficMonitor implements IPlayerTrafficMonitor {
    public static final a a = new a(null);
    private final Observer<Boolean> A;
    private final Observer<Boolean> B;
    private final WeakReference<LivePlayerClient> b;
    private final PlayerTrafficMonitorConfig c;
    private final PlayerConfig d;
    private String e;
    private int f;
    private boolean g;
    private boolean h;
    private String i;
    private boolean j;
    private long k;
    private long l;
    private long m;
    private long n;
    private final TrafficState o;
    private Disposable p;
    private long q;
    private long r;
    private boolean s;
    private final PlayerTrafficMonitor$appBackgroundListener$1 t;
    private final Observer<Boolean> u;
    private final Observer<Boolean> v;
    private final d w;
    private final e x;
    private final Observer<Boolean> y;
    private final Observer<Boolean> z;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PlayerTrafficMonitor() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.monitor.PlayerTrafficMonitor.<init>():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerTrafficMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b<T> implements Consumer<Long> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Long l) {
            long d;
            String str;
            String str2;
            boolean z;
            LivePlayerLogger livePlayerLogger;
            ILivePlayerUniformLogger uniformLogger;
            LivePlayerLogger livePlayerLogger2;
            ILivePlayerVqosLogger vqosLogger;
            long h = PlayerTrafficMonitor.this.h();
            long j = h - PlayerTrafficMonitor.this.q;
            PlayerTrafficMonitor.this.q = h;
            JSONObject a = PlayerTrafficMonitor.this.a((JSONObject) null);
            a.put("keep_alive_traffic_from_last", j);
            a.put("event_type", "keep-alive");
            PlayerTrafficMonitor.this.a("[keep-alive]: traffic from last: " + j);
            LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(PlayerTrafficMonitor.this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerClient != null && (livePlayerLogger2 = livePlayerClient.getLivePlayerLogger()) != null && (vqosLogger = livePlayerLogger2.vqosLogger()) != null) {
                ILivePlayerVqosLogger.DefaultImpls.vqosMonitor$default(vqosLogger, "live_player_traffic_event", a, null, 4, null);
            }
            if (PlayerTrafficMonitor.this.o.getB()) {
                d = l.a(PlayerTrafficMonitor.this.o.getA(), "wifi") ^ true ? (PlayerTrafficMonitor.this.k + h) - PlayerTrafficMonitor.this.o.getD() : PlayerTrafficMonitor.this.k;
                float f = BytePatchException.ErrorCode.modifySameFile;
                if ((((float) d) / f) / f > ((float) PlayerTrafficMonitor.this.c.getMaxTrafficBeforeNotify())) {
                    str = "app_bg_mobile_exceed";
                    str2 = str;
                    z = true;
                }
                str2 = "";
                z = false;
            } else {
                d = l.a(PlayerTrafficMonitor.this.o.getA(), "wifi") ^ true ? (PlayerTrafficMonitor.this.l + h) - PlayerTrafficMonitor.this.o.getD() : PlayerTrafficMonitor.this.l;
                float f2 = BytePatchException.ErrorCode.modifySameFile;
                if ((((float) d) / f2) / f2 > ((float) PlayerTrafficMonitor.this.c.getMaxTrafficBeforeNotify())) {
                    str = "fg_mobile_exceed";
                    str2 = str;
                    z = true;
                }
                str2 = "";
                z = false;
            }
            if (!z || d == PlayerTrafficMonitor.this.r) {
                return;
            }
            PlayerTrafficMonitor.this.r = d;
            LivePlayerClient livePlayerClient2 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(PlayerTrafficMonitor.this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerClient2 == null || (livePlayerLogger = livePlayerClient2.getLivePlayerLogger()) == null || (uniformLogger = livePlayerLogger.uniformLogger()) == null) {
                return;
            }
            z zVar = z.a;
            float f3 = BytePatchException.ErrorCode.modifySameFile;
            String format = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf((((float) d) / f3) / f3)}, 1));
            l.c(format, "java.lang.String.format(format, *args)");
            ILivePlayerUniformLogger.DefaultImpls.logException$default(uniformLogger, "traffic_consumption", str2, ak.a(new n[]{t.a("traffic_mb", format), t.a("maxTrafficBeforeNotify_mb", String.valueOf(PlayerTrafficMonitor.this.c.getMaxTrafficBeforeNotify()))}), false, 8, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerTrafficMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            LivePlayerLogger livePlayerLogger;
            ILivePlayerSpmLogger d;
            LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(PlayerTrafficMonitor.this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerClient == null || (livePlayerLogger = livePlayerClient.getLivePlayerLogger()) == null || (d = livePlayerLogger.getD()) == null) {
                return;
            }
            ILivePlayerSpmLogger.DefaultImpls.logPlayerClient$default(d, "traffic consuming detect onError", null, false, null, 14, null);
        }
    }

    /* compiled from: PlayerTrafficMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_backgroundHandlerRunning", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.g$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f<T> implements Observer<Boolean> {
        f() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (!l.a(bool, true)) {
                return;
            }
            PlayerTrafficMonitor.this.a(true, 4, "player_bg");
        }
    }

    /* compiled from: PlayerTrafficMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_playingHandlerRunning", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.g$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class g<T> implements Observer<Boolean> {
        g() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if ((!l.a(bool, true)) || !PlayerTrafficMonitor.this.g) {
                return;
            }
            PlayerTrafficMonitor.this.a(false, -1, "player_fg");
        }
    }

    /* compiled from: PlayerTrafficMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_playing", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.g$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class h<T> implements Observer<Boolean> {
        h() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            PlayerTrafficMonitor.this.f();
        }
    }

    /* compiled from: PlayerTrafficMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_released", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.g$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class i<T> implements Observer<Boolean> {
        i() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (!l.a(bool, true)) {
                return;
            }
            PlayerTrafficMonitor.this.g();
            PlayerTrafficMonitor.this.k();
        }
    }

    /* compiled from: PlayerTrafficMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_startPullStream", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.g$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class j<T> implements Observer<Boolean> {
        j() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            String str;
            if (!l.a(bool, true)) {
                return;
            }
            PlayerTrafficMonitor playerTrafficMonitor = PlayerTrafficMonitor.this;
            StringBuilder sb = new StringBuilder();
            LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(PlayerTrafficMonitor.this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerClient == null || (str = String.valueOf(livePlayerClient.hashCode())) == null) {
                str = "";
            }
            sb.append(str);
            sb.append('_');
            sb.append(UUID.randomUUID());
            playerTrafficMonitor.e = sb.toString();
            PlayerTrafficMonitor.this.k = 0L;
            PlayerTrafficMonitor.this.l = 0L;
            PlayerTrafficMonitor.this.m = 0L;
            PlayerTrafficMonitor.this.n = 0L;
            PlayerTrafficMonitor playerTrafficMonitor2 = PlayerTrafficMonitor.this;
            playerTrafficMonitor2.i = playerTrafficMonitor2.j();
            PlayerTrafficMonitor.this.a(false);
            PlayerTrafficMonitor.this.g = false;
            PlayerTrafficMonitor.this.f = -1;
            PlayerTrafficMonitor.this.a("start_pull");
            TrafficState trafficState = PlayerTrafficMonitor.this.o;
            trafficState.a(PlayerTrafficMonitor.this.j());
            trafficState.a(PlayerTrafficMonitor.this.getH());
            trafficState.a(PlayerTrafficMonitor.this.f);
            trafficState.a(0L);
        }
    }

    /* compiled from: PlayerTrafficMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_stopped", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.g$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class k<T> implements Observer<Boolean> {
        k() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (!l.a(bool, true)) {
                return;
            }
            PlayerTrafficMonitor.this.g();
        }
    }

    /* JADX WARN: Type inference failed for: r9v11, types: [com.bytedance.android.livesdk.player.monitor.PlayerTrafficMonitor$appBackgroundListener$1] */
    public PlayerTrafficMonitor(LivePlayerClient livePlayerClient) {
        this.b = new WeakReference<>(livePlayerClient);
        this.c = (PlayerTrafficMonitorConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerTrafficMonitorConfig.class), PlayerTrafficMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = (PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = "";
        this.f = -1;
        this.i = "";
        this.o = new TrafficState("", false, -1, 0L);
        this.t = new LifecycleObserver() { // from class: com.bytedance.android.livesdk.player.monitor.PlayerTrafficMonitor$appBackgroundListener$1
            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onAppForeground() {
                IRoomEventHub eventHub;
                MutableLiveData<Boolean> startPullStream;
                LivePlayerClient livePlayerClient2 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(PlayerTrafficMonitor.this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!l.a((livePlayerClient2 == null || (eventHub = livePlayerClient2.getEventHub()) == null || (startPullStream = eventHub.getStartPullStream()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(startPullStream.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true)) {
                    return;
                }
                if (PlayerTrafficMonitor.this.g) {
                    PlayerTrafficMonitor.this.a(false, 4, "app_fg");
                } else {
                    PlayerTrafficMonitor.this.a(false, -1, "app_fg");
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onAppBackground() {
                IRoomEventHub eventHub;
                MutableLiveData<Boolean> startPullStream;
                LivePlayerClient livePlayerClient2 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(PlayerTrafficMonitor.this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!l.a((livePlayerClient2 == null || (eventHub = livePlayerClient2.getEventHub()) == null || (startPullStream = eventHub.getStartPullStream()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(startPullStream.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true)) {
                    return;
                }
                PlayerTrafficMonitor.this.a(true, 5, "app_bg");
            }
        };
        this.u = (Observer) ZeusTransformUtils.preCheckCast(new f(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.v = (Observer) ZeusTransformUtils.preCheckCast(new g(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.w = new d();
        this.x = new e();
        this.y = (Observer) ZeusTransformUtils.preCheckCast(new j(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.z = (Observer) ZeusTransformUtils.preCheckCast(new h(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.A = (Observer) ZeusTransformUtils.preCheckCast(new k(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.B = (Observer) ZeusTransformUtils.preCheckCast(new i(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public /* synthetic */ PlayerTrafficMonitor(LivePlayerClient livePlayerClient, int i2, kotlin.jvm.internal.g gVar) {
        this((i2 & 1) != 0 ? (LivePlayerClient) ZeusTransformUtils.preCheckCast((Object) null, LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : livePlayerClient);
    }

    /* compiled from: PlayerTrafficMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/player/monitor/PlayerTrafficMonitor$Companion;", "", "()V", "BACKGROUND_TYPE_APP", "", "BACKGROUND_TYPE_FOREGROUND", "BACKGROUND_TYPE_PLAYER", "VQOS_EVENT_KEY", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void a(boolean z) {
        this.h = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getH() {
        return this.h;
    }

    /* compiled from: PlayerTrafficMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/player/monitor/PlayerTrafficMonitor$networkBroadcastReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends PluginBroadcastReceiver {
        d() {
        }

        public void onReceive(Context context, Intent intent) {
            IRoomEventHub eventHub;
            MutableLiveData<Boolean> startPullStream;
            Boolean bool = null;
            if (l.a(intent != null ? intent.getAction() : null, "android.net.conn.CONNECTIVITY_CHANGE")) {
                LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(PlayerTrafficMonitor.this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (livePlayerClient != null && (eventHub = livePlayerClient.getEventHub()) != null && (startPullStream = eventHub.getStartPullStream()) != null) {
                    bool = (Boolean) ZeusTransformUtils.preCheckCast(startPullStream.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (!l.a(bool, true)) {
                    return;
                }
                PlayerTrafficMonitor.this.i();
            }
        }
    }

    /* compiled from: PlayerTrafficMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/player/monitor/PlayerTrafficMonitor$networkChangedListener$1", "Lcom/bytedance/android/livesdk/player/utils/INetworkListener$Stub;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.g$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e extends a.C0003a {
        e() {
        }

        @Override // com.bytedance.android.livesdk.player.utils.a.C0003a, com.bytedance.android.livesdk.player.utils.a
        public void a(Context context, Intent intent) {
            IRoomEventHub eventHub;
            MutableLiveData<Boolean> startPullStream;
            Boolean bool = null;
            if (l.a(intent != null ? intent.getAction() : null, "android.net.conn.CONNECTIVITY_CHANGE")) {
                LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(PlayerTrafficMonitor.this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (livePlayerClient != null && (eventHub = livePlayerClient.getEventHub()) != null && (startPullStream = eventHub.getStartPullStream()) != null) {
                    bool = (Boolean) ZeusTransformUtils.preCheckCast(startPullStream.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                if (!l.a(bool, true)) {
                    return;
                }
                PlayerTrafficMonitor.this.i();
            }
        }
    }

    private final void b() {
        Context context;
        if (this.j) {
            return;
        }
        if (this.d.getEnableNetworkUtilsOpt()) {
            com.bytedance.android.livesdk.player.utils.g.a((com.bytedance.android.livesdk.player.utils.a) ZeusTransformUtils.preCheckCast(this.x, com.bytedance.android.livesdk.player.utils.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
            ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
            if (hostService != null && (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                ZeusTransformUtils.registerReceiver(context, (PluginBroadcastReceiver) ZeusTransformUtils.preCheckCast(this.w, PluginBroadcastReceiver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), intentFilter, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        this.j = true;
    }

    private final void c() {
        Context context;
        if (this.j) {
            if (this.d.getEnableNetworkUtilsOpt()) {
                com.bytedance.android.livesdk.player.utils.g.b((com.bytedance.android.livesdk.player.utils.a) ZeusTransformUtils.preCheckCast(this.x, com.bytedance.android.livesdk.player.utils.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else {
                ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
                if (hostService != null && (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                    ZeusTransformUtils.unregisterReceiver(context, (PluginBroadcastReceiver) ZeusTransformUtils.preCheckCast(this.w, PluginBroadcastReceiver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
            }
            this.j = false;
        }
    }

    private final void d() {
        IRoomEventHub eventHub;
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient == null || (eventHub = livePlayerClient.getEventHub()) == null) {
            return;
        }
        eventHub.getStartPullStream().observeForever(this.y);
        eventHub.getPlaying().observeForever(this.z);
        eventHub.getStopped().observeForever(this.A);
        eventHub.getReleased().observeForever(this.B);
        eventHub.getBackgroundHandlerRunning().observeForever(this.u);
        eventHub.getPlayingHandlerRunning().observeForever(this.v);
    }

    private final void e() {
        IRoomEventHub eventHub;
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient == null || (eventHub = livePlayerClient.getEventHub()) == null) {
            return;
        }
        eventHub.getStartPullStream().removeObserver(this.y);
        eventHub.getPlaying().removeObserver(this.z);
        eventHub.getStopped().removeObserver(this.A);
        eventHub.getReleased().removeObserver(this.B);
        eventHub.getBackgroundHandlerRunning().removeObserver(this.u);
        eventHub.getPlayingHandlerRunning().removeObserver(this.v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        Disposable disposable;
        if (this.s) {
            return;
        }
        Disposable disposable2 = this.p;
        if (disposable2 != null && !disposable2.isDisposed()) {
            g();
        }
        this.q = 0L;
        this.r = 0L;
        if (this.c.getEnableAppLogKeepAlive()) {
            this.s = true;
            disposable = Observable.interval(this.c.getAppLogKeepAliveInterval(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            disposable = null;
        }
        this.p = disposable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        this.p = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.s = false;
    }

    static /* synthetic */ n a(PlayerTrafficMonitor playerTrafficMonitor, String str, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        return playerTrafficMonitor.a(str, z);
    }

    private final n<Long, String> a(String str, boolean z) {
        String str2;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> startPullStream;
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((!l.a((livePlayerClient == null || (eventHub = livePlayerClient.getEventHub()) == null || (startPullStream = eventHub.getStartPullStream()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(startPullStream.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true)) && (!l.a(str, "play_stop"))) {
            return new n<>(0L, "");
        }
        long h2 = h() - this.o.getD();
        if (this.o.getB()) {
            String a2 = this.o.getA();
            if (a2.hashCode() == 3649301 && a2.equals("wifi")) {
                this.m += h2;
                str2 = "app_bg_wifi";
            } else {
                this.k += h2;
                str2 = "app_bg_mobile";
            }
        } else {
            String a3 = this.o.getA();
            if (a3.hashCode() == 3649301 && a3.equals("wifi")) {
                this.n += h2;
                str2 = "fg_wifi";
            } else {
                this.l += h2;
                str2 = "fg_mobile";
            }
        }
        a('[' + str + "]: calculateTraffic trafficDelta: " + h2 + ", trafficScene: " + str2);
        if (z) {
            a(str, h2, str2);
        }
        b(str);
        return new n<>(Long.valueOf(h2), str2);
    }

    private final void b(String str) {
        TrafficState trafficState = this.o;
        trafficState.a(j());
        trafficState.a(this.h);
        trafficState.a(this.f);
        trafficState.a(h());
        a("[TrafficEvent]: " + str + ", updateTrafficState: (" + trafficState.getA() + ", " + trafficState.getB() + ", " + trafficState.getC() + ", " + trafficState.getD() + ')');
        StringBuilder sb = new StringBuilder();
        sb.append("[TrafficRecord]: mobile:(fg, bg)=(");
        sb.append(this.l);
        sb.append(", ");
        sb.append(this.k);
        sb.append("); wifi:(fg, bg)=(");
        sb.append(this.n);
        sb.append(", ");
        sb.append(this.m);
        sb.append(')');
        a(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long h() {
        Map<String, String> liveStreamBaseInfo;
        String str;
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient == null || (liveStreamBaseInfo = livePlayerClient.getLiveStreamBaseInfo()) == null || (str = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("download_size"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return 0L;
        }
        return Long.parseLong(str);
    }

    private final String c(String str) {
        Map<String, String> liveStreamBaseInfo;
        String str2;
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (livePlayerClient == null || (liveStreamBaseInfo = livePlayerClient.getLiveStreamBaseInfo()) == null || (str2 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        String j2 = j();
        if (l.a(j2, this.i)) {
            return;
        }
        this.i = j2;
        a(this, "nt_change", false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z, int i2, String str) {
        if (z == this.h && i2 == this.f) {
            return;
        }
        this.f = i2;
        if (z) {
            if (i2 == 4) {
                this.g = true;
            } else if (i2 == 5) {
                this.h = true;
            }
        } else if (i2 == -1) {
            this.g = false;
            this.h = false;
        } else if (i2 == 4) {
            this.h = false;
        }
        a(this, str, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String j() {
        Context context;
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        if (hostService != null && (context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            String d2 = com.bytedance.android.livesdk.player.utils.g.d(context);
            if (!(!l.a(d2, ""))) {
                d2 = null;
            }
            if (d2 == null) {
                d2 = MagicNumber.UNKNOWN;
            }
            if (d2 != null) {
                return d2;
            }
        }
        return "error_application";
    }

    private final void a(String str, long j2, String str2) {
        LivePlayerLogger livePlayerLogger;
        ILivePlayerVqosLogger vqosLogger;
        JSONObject a2 = a((JSONObject) null);
        a2.put("traffic_from_last", String.valueOf(j2));
        a2.put("traffic_cause_from_last", str2);
        a2.put("event_type", str);
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient == null || (livePlayerLogger = livePlayerClient.getLivePlayerLogger()) == null || (vqosLogger = livePlayerLogger.vqosLogger()) == null) {
            return;
        }
        ILivePlayerVqosLogger.DefaultImpls.vqosMonitor$default(vqosLogger, "live_player_traffic_event", a2, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0051, code lost:
    
        if (r0 != null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject a(org.json.JSONObject r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L4
            r0 = r5
            goto L28
        L4:
            java.lang.ref.WeakReference<com.bytedance.android.livesdk.player.LivePlayerClient> r0 = r4.b
            java.lang.Object r0 = r0.get()
            java.lang.Class<com.bytedance.android.livesdk.player.LivePlayerClient> r1 = com.bytedance.android.livesdk.player.LivePlayerClient.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            com.bytedance.android.livesdk.player.LivePlayerClient r0 = (com.bytedance.android.livesdk.player.LivePlayerClient) r0
            if (r0 == 0) goto L27
            com.bytedance.android.livesdk.player.monitor.b r0 = r0.getLivePlayerLogger()
            if (r0 == 0) goto L27
            com.bytedance.android.livesdk.player.monitor.c r0 = r0.getH()
            if (r0 == 0) goto L27
            org.json.JSONObject r0 = r0.assembleFullParamsJson()
            goto L28
        L27:
            r0 = 0
        L28:
            if (r0 == 0) goto L54
            java.lang.String r1 = r4.e
            java.lang.String r2 = "traffic_session_id"
            r0.put(r2, r1)
            java.lang.String r1 = r4.j()
            java.lang.String r2 = "traffic_state_nt"
            r0.put(r2, r1)
            boolean r1 = r4.h
            java.lang.String r2 = "traffic_state_bg"
            r0.put(r2, r1)
            int r1 = r4.f
            java.lang.String r2 = "traffic_state_type"
            r0.put(r2, r1)
            long r1 = r4.h()
            java.lang.String r3 = "traffic_state_total_traffic"
            r0.put(r3, r1)
            if (r0 == 0) goto L54
            goto L59
        L54:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        L59:
            if (r5 != 0) goto L6f
            java.lang.String r5 = "play_url"
            java.lang.String r5 = r4.c(r5)
            java.lang.String r1 = "cdn_play_url"
            r0.put(r1, r5)
            java.lang.String r5 = "live_vv_session_id"
            java.lang.String r1 = r4.c(r5)
            r0.put(r5, r1)
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.monitor.PlayerTrafficMonitor.a(org.json.JSONObject):org.json.JSONObject");
    }

    public final void a(String str) {
        LivePlayerLogger livePlayerLogger;
        ILivePlayerSpmLogger d2;
        l.e(str, "msg");
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.b.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient == null || (livePlayerLogger = livePlayerClient.getLivePlayerLogger()) == null || (d2 = livePlayerLogger.getD()) == null) {
            return;
        }
        ILivePlayerSpmLogger.DefaultImpls.logPlayerMonitor$default(d2, str, null, false, 6, null);
    }

    @Override // com.bytedance.android.livesdkapi.log.IPlayerTrafficMonitor
    public void launch() {
        d();
        LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.get();
        l.c(lifecycleOwner, "ProcessLifecycleOwner.get()");
        lifecycleOwner.getLifecycle().addObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(this.t, LifecycleObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        b();
    }

    @Override // com.bytedance.android.livesdkapi.log.IPlayerTrafficMonitor
    /* renamed from: getTrafficId, reason: from getter */
    public String getE() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdkapi.log.IPlayerTrafficMonitor
    public void insertDataForTrafficEvent(JSONObject data) {
        l.e(data, "data");
        if (l.a(data.opt("event_key"), "play_stop")) {
            n<Long, String> a2 = a("play_stop", false);
            long longValue = ((Number) ZeusTransformUtils.preCheckCast(a2.c(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue();
            String str = (String) ZeusTransformUtils.preCheckCast(a2.d(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            data.put("traffic_from_last", longValue);
            data.put("traffic_cause_from_last", str);
            a(data);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        c();
        LifecycleOwner lifecycleOwner = ProcessLifecycleOwner.get();
        l.c(lifecycleOwner, "ProcessLifecycleOwner.get()");
        lifecycleOwner.getLifecycle().removeObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(this.t, LifecycleObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        e();
    }
}
