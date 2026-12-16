package com.bytedance.android.livesdk.player.dns;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.live.player.utils.PlayerALogger;
import com.bytedance.android.live.player.utils.PlayerRequestHelper;
import com.bytedance.android.live.room.IDnsOptimizer;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerDnsOptimizeConfig;
import com.bytedance.android.livesdkapi.model.PlayerLivePlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger;
import com.bytedance.android.livesdkapi.roomplayer.PlayerCall;
import com.bytedance.android.livesdkapi.roomplayer.PlayerHttpResponse;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.optimizer.live.sdk.a.c;
import com.ss.videoarch.live.d;
import com.ss.videoarch.live.e;
import com.ss.videoarch.live.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.collections.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: DnsOptimizerImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0002J\u0010\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/player/dns/DnsOptimizerImpl;", "Lcom/bytedance/android/live/room/IDnsOptimizer;", "()V", "dns", "Lcom/ss/optimizer/live/sdk/dns/IDns;", "handler", "Landroid/os/Handler;", "value", "iDns", "getIDns", "()Lcom/ss/optimizer/live/sdk/dns/IDns;", "setIDns", "(Lcom/ss/optimizer/live/sdk/dns/IDns;)V", "livePlayerLog", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVqosLogger;", "initDns", "", "initLiveIOListener", "setLiveIoSoLoader", "setupLiveIO", "startLiveIo", "sync", "force", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DnsOptimizerImpl implements IDnsOptimizer {
    private com.ss.optimizer.live.sdk.dns.e a;
    private final Handler b = new Handler(Looper.getMainLooper());
    private final ILivePlayerVqosLogger c = LivePlayerService.INSTANCE.vqosLogger();

    public DnsOptimizerImpl() {
        PlayerALogger.d("instance DnsOptimizerImpl");
    }

    /* renamed from: getIDns, reason: from getter */
    public com.ss.optimizer.live.sdk.dns.e getA() {
        return this.a;
    }

    public void setIDns(com.ss.optimizer.live.sdk.dns.e eVar) {
        this.a = (com.ss.optimizer.live.sdk.dns.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.optimizer.live.sdk.dns.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void sync(boolean force) {
        try {
            ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
            if (!ToolUtils.isMainProcess(hostService != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null)) {
                PlayerALogger.d("init DnsOptimizer error! must init in main process!");
                return;
            }
        } catch (Throwable th) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            l.c(stackTrace, "throwable.stackTrace");
            PlayerALogger.d(j.a(stackTrace, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        }
        ILivePlayerHostService hostService2 = LivePlayerService.INSTANCE.hostService();
        if (hostService2 != null) {
            PlayerDnsOptimizeConfig playerDnsOptimizeConfig = (PlayerDnsOptimizeConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerDnsOptimizeConfig.class), PlayerDnsOptimizeConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!playerDnsOptimizeConfig.getEnable()) {
                PlayerALogger.d("dns optimizer disable");
                return;
            }
            if ((!hostService2.isFreeFlow() || playerDnsOptimizeConfig.getFreeFlowEnable() || NetworkUtils.isWifi((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService2.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) && LivePlayerService.INSTANCE.dnsOptimizer().getIDns() == null) {
                long dnsDelayLoadTime = hostService2.dnsDelayLoadTime("video_live_qos_v2_ipSettings");
                if (dnsDelayLoadTime != 0) {
                    this.b.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new g(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), dnsDelayLoadTime);
                } else {
                    a();
                }
            }
        }
    }

    /* compiled from: DnsOptimizerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.a.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            DnsOptimizerImpl.this.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        PlayerALogger.d("start init dns optimizer");
        b bVar = new b();
        PlayerLivePlayerConfig playerLivePlayerConfig = (PlayerLivePlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerLivePlayerConfig.class), PlayerLivePlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int launchType = bVar.launchType();
        boolean equals = Boolean.valueOf(bVar.markAsNewUser()).equals(true);
        Map a2 = ak.a(new n("x-tt-request-tag", "s=" + String.valueOf(launchType) + ";t=" + String.valueOf(bVar.a()) + ";n=" + String.valueOf(equals ? 1 : 0) + ";p=1"));
        c.a a3 = new c.a().a("https://i.snssdk.com");
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        com.ss.optimizer.live.sdk.a.d.a().a(a3.a(hostService != null ? hostService.updateVersionCode() : 0).a(playerLivePlayerConfig.getTfoPreConnect()).a(ak.a(new n[]{t.a("request_retry_interval", Integer.valueOf(playerLivePlayerConfig.getDnsRequestRetryInterval())), t.a("request_max_retry_times", Integer.valueOf(playerLivePlayerConfig.getDnsRequestMaxRetryTimes()))})).a((com.ss.optimizer.live.sdk.a.b) ZeusTransformUtils.preCheckCast(new c(a2), com.ss.optimizer.live.sdk.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
        ILivePlayerHostService hostService2 = LivePlayerService.INSTANCE.hostService();
        com.ss.optimizer.live.sdk.dns.a aVar = new com.ss.optimizer.live.sdk.dns.a(hostService2 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService2.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null);
        aVar.a((com.ss.optimizer.live.sdk.dns.d) ZeusTransformUtils.preCheckCast(new a(), com.ss.optimizer.live.sdk.dns.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        LivePlayerService.INSTANCE.dnsOptimizer().setIDns((com.ss.optimizer.live.sdk.dns.e) ZeusTransformUtils.preCheckCast(aVar, com.ss.optimizer.live.sdk.dns.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        aVar.a();
        PlayerALogger.d("init dns optimizer success");
    }

    /* compiled from: DnsOptimizerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/player/dns/DnsOptimizerImpl$initDns$adapter$1", "Lcom/ss/android/ugc/quota/BDNetworkTagContextProviderAdapter;", "triggerType", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends BDNetworkTagContextProviderAdapter {
        public int a() {
            return 0;
        }

        b() {
        }
    }

    /* compiled from: DnsOptimizerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J(\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/player/dns/DnsOptimizerImpl$initDns$newConfig$1", "Lcom/ss/optimizer/live/sdk/base/IHttpExecutor;", "executeGet", "", "url", "executePost", "data", "", "contentEncoding", "contentType", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.a.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements com.ss.optimizer.live.sdk.a.b {
        final /* synthetic */ Map a;

        c(Map map) {
            this.a = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public String a(String str) {
            byte[] bArr;
            PlayerHttpResponse playerHttpResponse;
            l.e(str, "url");
            PlayerCall playerCall = PlayerRequestHelper.get(str, this.a);
            if (playerCall == null || (playerHttpResponse = (PlayerHttpResponse) ZeusTransformUtils.preCheckCast(playerCall.execute(), PlayerHttpResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (bArr = playerHttpResponse.getBody()) == null) {
                bArr = new byte[0];
            }
            return new String(bArr, kotlin.e.d.b);
        }

        public String a(String str, byte[] bArr, String str2, String str3) {
            byte[] bArr2;
            PlayerHttpResponse playerHttpResponse;
            l.e(str, "url");
            l.e(bArr, "data");
            l.e(str2, "contentEncoding");
            l.e(str3, "contentType");
            PlayerCall post = PlayerRequestHelper.post(str, this.a, str3, bArr);
            if (post == null || (playerHttpResponse = (PlayerHttpResponse) ZeusTransformUtils.preCheckCast(post.execute(), PlayerHttpResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (bArr2 = playerHttpResponse.getBody()) == null) {
                bArr2 = new byte[0];
            }
            return new String(bArr2, kotlin.e.d.b);
        }
    }

    /* compiled from: DnsOptimizerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\u0002\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u0002H\u0003H\u0016¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/player/dns/DnsOptimizerImpl$initDns$1", "Lcom/ss/optimizer/live/sdk/dns/IAppInfoBundle;", "getAppInfoForKey", "T", "", Api.KEY_ENCRYPT_RESP_KEY, "", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements com.ss.optimizer.live.sdk.dns.d {
        a() {
        }

        public <T> T a(String str, T t) {
            l.e(t, "defaultValue");
            if (l.a(str, "TTNet_NQE_INFO")) {
                String jSONObject = PlayerNQECommonParams.a().toString();
                if (!ZeusTransformUtils.instanceOf(jSONObject, Object.class)) {
                    jSONObject = null;
                }
                T t2 = (T) ZeusTransformUtils.preCheckCast(jSONObject, Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return t2 != null ? t2 : t;
            }
            ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
            if (hostService == null) {
                return t;
            }
            if (str == null) {
                str = "";
            }
            T t3 = (T) hostService.getSettingsValueForKey(str, t);
            return t3 != null ? t3 : t;
        }
    }

    public void setupLiveIO() {
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        if (hostService == null || !hostService.enableLiveIO()) {
            return;
        }
        PlayerALogger.d("init liveIo");
        b();
        c();
        d();
    }

    /* compiled from: DnsOptimizerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/livesdk/player/dns/DnsOptimizerImpl$initLiveIOListener$1", "Lcom/ss/videoarch/live/ILiveIOListener;", "OnLiveIOMonitorLog", "", "tag", "", "logJson", "Lorg/json/JSONObject;", "OnLiveIOReportALog", "loglevel", "", AppConstants.API_HOST_LOG_PREFIX, "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.a.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements com.ss.videoarch.live.a {
        d() {
        }

        public void a(String str, JSONObject jSONObject) {
            DnsOptimizerImpl.this.c.asyncSendLiveLogV2(jSONObject, str);
        }

        public void a(int i, String str) {
            ILivePlayerALogger alog;
            ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
            if (hostService == null || (alog = hostService.alog()) == null) {
                return;
            }
            alog.d("ttlive_player_sdk", str);
        }
    }

    private final void b() {
        h.a().a((com.ss.videoarch.live.a) ZeusTransformUtils.preCheckCast(new d(), com.ss.videoarch.live.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: DnsOptimizerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/player/dns/DnsOptimizerImpl$setLiveIoSoLoader$1", "Lcom/ss/videoarch/live/LiveIOLibraryLoader$Loader;", "loadLibrary", "", "shortName", "", "loadLibraryFromPath", "absolutionPath", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.a.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements e.a {
        e() {
        }

        public int a(String str) {
            l.e(str, "shortName");
            ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
            int loadLibrary = hostService != null ? hostService.loadLibrary(str) : -1;
            StringBuilder sb = new StringBuilder();
            sb.append("live io load ");
            sb.append(str);
            sb.append(" so ");
            sb.append(loadLibrary == 0 ? "success" : "failed");
            PlayerALogger.d(sb.toString());
            return loadLibrary;
        }
    }

    private final void c() {
        com.ss.videoarch.live.e.a((e.a) ZeusTransformUtils.preCheckCast(new e(), e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final void d() {
        File externalCacheDir;
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        if (hostService != null) {
            String str = null;
            if (hostService != null) {
                try {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (context != null && (externalCacheDir = context.getExternalCacheDir()) != null) {
                        str = externalCacheDir.getAbsolutePath();
                    }
                } catch (Exception unused) {
                }
            }
            d.a b2 = new d.a().a(str).a(hostService.appId()).b(hostService.appLogServerDeviceID());
            ILivePlayerHostService hostService2 = LivePlayerService.INSTANCE.hostService();
            h.a().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.ss.videoarch.live.b) ZeusTransformUtils.preCheckCast(new f(), com.ss.videoarch.live.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), b2.a(hostService2 != null ? hostService2.deviceScore() : 1.0f).a());
            PlayerALogger.d("start liveIo");
        }
    }

    /* compiled from: DnsOptimizerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\u0002\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u0002H\u0003H\u0016¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/player/dns/DnsOptimizerImpl$startLiveIo$1", "Lcom/ss/videoarch/live/ILiveIOSettingBundle;", "getSettingsValueForKey", "T", "", Api.KEY_ENCRYPT_RESP_KEY, "", "defaultValue", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.a.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements com.ss.videoarch.live.b {
        f() {
        }

        public <T> T a(String str, T t) {
            l.e(t, "defaultValue");
            if (l.a(str, "network_type")) {
                ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
                Context context = hostService != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
                if (context != null) {
                    String d = com.bytedance.android.livesdk.player.utils.g.d(context);
                    T t2 = (T) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(d, Object.class) ? d : null, Object.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    return t2 != null ? t2 : t;
                }
            }
            ILivePlayerHostService hostService2 = LivePlayerService.INSTANCE.hostService();
            if (hostService2 == null) {
                return t;
            }
            if (str == null) {
                str = "";
            }
            T t3 = (T) hostService2.getSettingsValueForKey(str, t);
            return t3 != null ? t3 : t;
        }
    }
}
