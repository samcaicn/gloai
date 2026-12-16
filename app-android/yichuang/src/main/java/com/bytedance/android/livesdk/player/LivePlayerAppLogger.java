package com.bytedance.android.livesdk.player;

import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.player.monitor.LivePlayerLogger;
import com.bytedance.android.livesdk.player.monitor.LivePlayerLoggerAssembler;
import com.bytedance.android.livesdk.player.utils.PlayerGsonHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.log.ILivePlayerAppLogger;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerClientContext;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: LivePlayerAppLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\u0003*\t\u0007\u000e\u0012\u0016\u001b (,0\u0018\u0000 C2\u00020\u0001:\u0001CB\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J,\u00103\u001a\u0002042\"\u00105\u001a\u001e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%06j\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%`7H\u0002J,\u00108\u001a\u0002042\"\u00105\u001a\u001e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%06j\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%`7H\u0002J\b\u00109\u001a\u00020%H\u0002J\u0010\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\fH\u0002J\b\u0010<\u001a\u000204H\u0016J\b\u0010=\u001a\u000204H\u0002J\b\u0010>\u001a\u000204H\u0002J\b\u0010?\u001a\u000204H\u0002J4\u0010@\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0018\u00010A2\u0006\u0010B\u001a\u00020%2\u0014\u00105\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0018\u00010AH\u0016R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u000e\u0010\"\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0004\n\u0002\u0010)R\u000e\u0010*\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u000e\u0010.\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0004\n\u0002\u00101R\u000e\u00102\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerAppLogger;", "Lcom/bytedance/android/livesdkapi/log/ILivePlayerAppLogger;", "clientRef", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Ljava/lang/ref/WeakReference;)V", "bindRenderViewObserver", "com/bytedance/android/livesdk/player/LivePlayerAppLogger$bindRenderViewObserver$1", "Lcom/bytedance/android/livesdk/player/LivePlayerAppLogger$bindRenderViewObserver$1;", "getClientRef", "()Ljava/lang/ref/WeakReference;", "firstFrameCost", "", "firstFrameObserver", "com/bytedance/android/livesdk/player/LivePlayerAppLogger$firstFrameObserver$1", "Lcom/bytedance/android/livesdk/player/LivePlayerAppLogger$firstFrameObserver$1;", "firstFrameTime", "playMonitorLogObserver", "com/bytedance/android/livesdk/player/LivePlayerAppLogger$playMonitorLogObserver$1", "Lcom/bytedance/android/livesdk/player/LivePlayerAppLogger$playMonitorLogObserver$1;", "playTotalCost", "playingObserver", "com/bytedance/android/livesdk/player/LivePlayerAppLogger$playingObserver$1", "Lcom/bytedance/android/livesdk/player/LivePlayerAppLogger$playingObserver$1;", "playingTime", "prepareCost", "prepareObserver", "com/bytedance/android/livesdk/player/LivePlayerAppLogger$prepareObserver$1", "Lcom/bytedance/android/livesdk/player/LivePlayerAppLogger$prepareObserver$1;", "prepareTime", "pullDuration", "releaseObserver", "com/bytedance/android/livesdk/player/LivePlayerAppLogger$releaseObserver$1", "Lcom/bytedance/android/livesdk/player/LivePlayerAppLogger$releaseObserver$1;", "renderCost", "renderViewBindTime", "renderViewType", "", "resolution", "startPullObserver", "com/bytedance/android/livesdk/player/LivePlayerAppLogger$startPullObserver$1", "Lcom/bytedance/android/livesdk/player/LivePlayerAppLogger$startPullObserver$1;", "startPullTime", "stopObserver", "com/bytedance/android/livesdk/player/LivePlayerAppLogger$stopObserver$1", "Lcom/bytedance/android/livesdk/player/LivePlayerAppLogger$stopObserver$1;", "streamFormat", "surfaceReadyObserver", "com/bytedance/android/livesdk/player/LivePlayerAppLogger$surfaceReadyObserver$1", "Lcom/bytedance/android/livesdk/player/LivePlayerAppLogger$surfaceReadyObserver$1;", "surfaceReadyTime", "buildBaseStreamParams", "", Api.COL_PARAM, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "buildTimeCostParams", "calculateFirstFrameCost", "checkCostTime", "time", Api.KEY_LAUNCH, "logPlayEnd", "logPlayStart", "startPullStream", "teaLog", "", "eventName", "Companion", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerAppLogger implements ILivePlayerAppLogger {
    public static final a a = new a(null);
    private String b;
    private String c;
    private String d;
    private volatile long e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;
    private long m;
    private long n;
    private long o;
    private final b p;
    private final j q;
    private final f r;
    private final c s;
    private final e t;
    private final i u;
    private final g v;
    private final h w;
    private final d x;
    private final WeakReference<LivePlayerClient> y;

    private final long a(long j2) {
        if (j2 < 0) {
            return 0L;
        }
        return j2;
    }

    public LivePlayerAppLogger(WeakReference<LivePlayerClient> weakReference) {
        kotlin.jvm.internal.l.e(weakReference, "clientRef");
        this.y = weakReference;
        this.b = "";
        this.c = "";
        this.d = "";
        this.p = new b();
        this.q = new j();
        this.r = new f();
        this.s = new c();
        this.t = new e();
        this.u = new i();
        this.v = new g();
        this.w = new h();
        this.x = new d();
    }

    public final WeakReference<LivePlayerClient> a() {
        return this.y;
    }

    /* compiled from: LivePlayerAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerAppLogger$Companion;", "", "()V", "EVENT_PLAY_END", "", "EVENT_PLAY_START", "FIRST_FRAME_FIRST_FRAME_RENDER", "FIRST_FRAME_FIRST_VIDEO_FRAME_DECODE", "FIRST_FRAME_FIRST_VIDEO_PACKAGE", "FIRST_FRAME_PLAYER_DNS_ANALYSIS", "FIRST_FRAME_SDK_DNS_ANALYSIS", "FIRST_FRAME_TCP_CONNECT", "FIRST_FRAME_TCP_FIRST_PACKAGE", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: LivePlayerAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerAppLogger$bindRenderViewObserver$1", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "onChanged", "", "view", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements Observer<IRenderView> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((IRenderView) ZeusTransformUtils.preCheckCast(obj, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(IRenderView iRenderView) {
            if (((IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                return;
            }
            LivePlayerAppLogger.this.f = SystemClock.elapsedRealtime();
        }
    }

    /* compiled from: LivePlayerAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerAppLogger$surfaceReadyObserver$1", "Landroidx/lifecycle/Observer;", "", "onChanged", "", "status", "(Ljava/lang/Boolean;)V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.g$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class j implements Observer<Boolean> {
        j() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(Boolean bool) {
            if (bool == null || kotlin.jvm.internal.l.a(bool, false)) {
                return;
            }
            LivePlayerAppLogger.this.g = SystemClock.elapsedRealtime();
        }
    }

    /* compiled from: LivePlayerAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerAppLogger$prepareObserver$1", "Landroidx/lifecycle/Observer;", "", "onChanged", "", "status", "(Ljava/lang/Boolean;)V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.g$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements Observer<Boolean> {
        f() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(Boolean bool) {
            if (bool == null || kotlin.jvm.internal.l.a(bool, false)) {
                return;
            }
            LivePlayerAppLogger.this.h = SystemClock.elapsedRealtime();
        }
    }

    /* compiled from: LivePlayerAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerAppLogger$firstFrameObserver$1", "Landroidx/lifecycle/Observer;", "", "onChanged", "", "status", "(Ljava/lang/Boolean;)V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements Observer<Boolean> {
        c() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(Boolean bool) {
            LivePlayerClient livePlayerClient;
            LivePlayerClientContext outerPlayerContext;
            if (bool == null || kotlin.jvm.internal.l.a(bool, false)) {
                return;
            }
            if (LivePlayerAppLogger.this.i == 0 || (livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(LivePlayerAppLogger.this.a().get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (outerPlayerContext = livePlayerClient.getOuterPlayerContext()) == null || !outerPlayerContext.isSharedClient()) {
                LivePlayerAppLogger.this.i = SystemClock.elapsedRealtime();
            }
        }
    }

    /* compiled from: LivePlayerAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerAppLogger$playingObserver$1", "Landroidx/lifecycle/Observer;", "", "onChanged", "", "status", "(Ljava/lang/Boolean;)V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.g$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements Observer<Boolean> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(Boolean bool) {
            String str;
            IRenderView renderView;
            String streamFormat;
            if (bool == null || kotlin.jvm.internal.l.a(bool, false)) {
                return;
            }
            LivePlayerAppLogger.this.j = SystemClock.elapsedRealtime();
            LivePlayerAppLogger livePlayerAppLogger = LivePlayerAppLogger.this;
            LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(livePlayerAppLogger.a().get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str2 = "";
            if (livePlayerClient == null || (str = livePlayerClient.getCurrentResolution()) == null) {
                str = "";
            }
            livePlayerAppLogger.c = str;
            LivePlayerAppLogger livePlayerAppLogger2 = LivePlayerAppLogger.this;
            LivePlayerClient livePlayerClient2 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(livePlayerAppLogger2.a().get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerClient2 != null && (streamFormat = livePlayerClient2.getStreamFormat()) != null) {
                str2 = streamFormat;
            }
            livePlayerAppLogger2.d = str2;
            LivePlayerClient livePlayerClient3 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(LivePlayerAppLogger.this.a().get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerClient3 == null || (renderView = livePlayerClient3.getRenderView()) == null) {
                return;
            }
            LivePlayerAppLogger.this.b = ZeusTransformUtils.instanceOf(renderView, SurfaceRenderView.class) ? "surface_view" : "texture_view";
        }
    }

    /* compiled from: LivePlayerAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerAppLogger$stopObserver$1", "Landroidx/lifecycle/Observer;", "", "onChanged", "", "status", "(Ljava/lang/Boolean;)V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.g$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i implements Observer<Boolean> {
        i() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(Boolean bool) {
            if (bool == null || kotlin.jvm.internal.l.a(bool, false)) {
                return;
            }
            LivePlayerAppLogger.this.c();
        }
    }

    /* compiled from: LivePlayerAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerAppLogger$releaseObserver$1", "Landroidx/lifecycle/Observer;", "", "onChanged", "", "status", "(Ljava/lang/Boolean;)V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.g$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g implements Observer<Boolean> {
        g() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(Boolean bool) {
            if (bool == null || kotlin.jvm.internal.l.a(bool, false)) {
                return;
            }
            LivePlayerAppLogger.this.c();
        }
    }

    /* compiled from: LivePlayerAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerAppLogger$startPullObserver$1", "Landroidx/lifecycle/Observer;", "", "onChanged", "", "status", "(Ljava/lang/Boolean;)V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.g$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h implements Observer<Boolean> {
        h() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(Boolean bool) {
            if (bool == null || kotlin.jvm.internal.l.a(bool, false)) {
                return;
            }
            LivePlayerAppLogger.this.b();
        }
    }

    /* compiled from: LivePlayerAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/player/LivePlayerAppLogger$playMonitorLogObserver$1", "Landroidx/lifecycle/Observer;", "Lorg/json/JSONObject;", "onChanged", "", Api.KEY_V1, "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements Observer<JSONObject> {
        d() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public void a(JSONObject jSONObject) {
            LivePlayerContext playerContext;
            if (jSONObject == null) {
                return;
            }
            Object opt = jSONObject.opt("event_key");
            if (kotlin.jvm.internal.l.a(opt, "first_frame")) {
                LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(LivePlayerAppLogger.this.a().get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (livePlayerClient == null || (playerContext = livePlayerClient.getPlayerContext()) == null) {
                    return;
                }
                playerContext.v();
                return;
            }
            kotlin.jvm.internal.l.a(opt, "play_stop");
        }
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerAppLogger
    public void launch() {
        IRoomEventHub eventHub;
        this.f = 0L;
        this.g = 0L;
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.y.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient == null || (eventHub = livePlayerClient.getEventHub()) == null) {
            return;
        }
        eventHub.getStartPullStream().observeForever((Observer) ZeusTransformUtils.preCheckCast(this.w, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getBindRenderView().observeForever((Observer) ZeusTransformUtils.preCheckCast(this.p, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getSurfaceReady().observeForever((Observer) ZeusTransformUtils.preCheckCast(this.q, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getPlayPrepared().observeForever((Observer) ZeusTransformUtils.preCheckCast(this.r, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getFirstFrame().observeForever((Observer) ZeusTransformUtils.preCheckCast(this.s, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getPlaying().observeForever((Observer) ZeusTransformUtils.preCheckCast(this.t, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getStopped().observeForever((Observer) ZeusTransformUtils.preCheckCast(this.u, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getReleased().observeForever((Observer) ZeusTransformUtils.preCheckCast(this.v, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        eventHub.getPlayMonitorLog().observeForever((Observer) ZeusTransformUtils.preCheckCast(this.x, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        if (this.e > 0) {
            return;
        }
        this.e = SystemClock.elapsedRealtime();
        this.h = 0L;
        this.i = 0L;
        this.j = 0L;
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        IPlayerLogger livePlayerOuterLogger;
        String str;
        if (this.e == 0) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        b((HashMap<String, String>) ZeusTransformUtils.preCheckCast(linkedHashMap, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Map<String, String> teaLog = teaLog("live_player_play_end", (Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.y.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null && (livePlayerOuterLogger = livePlayerClient.getLivePlayerOuterLogger()) != null) {
            ILivePlayerSpmLogger iLivePlayerSpmLogger = (ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(livePlayerOuterLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            HashMap hashMap = new HashMap();
            if (teaLog == null || (str = teaLog.toString()) == null) {
                str = "";
            }
            hashMap.put("play_end_info", str);
            kotlin.ab abVar = kotlin.ab.a;
            ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default(iLivePlayerSpmLogger, "report live_player_play_end", hashMap, false, 4, null);
        }
        this.e = 0L;
    }

    private final void d() {
        String str;
        String str2;
        LivePlayerContext playerContext;
        LiveRequest a2;
        String streamData;
        LivePlayerContext playerContext2;
        LiveRequest a3;
        LivePlayerContext playerContext3;
        LiveRequest a4;
        HashMap hashMap = new HashMap();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.y.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str3 = "false";
        if (livePlayerClient == null || (playerContext3 = livePlayerClient.getPlayerContext()) == null || (a4 = playerContext3.getA()) == null || (str = String.valueOf(a4.getMute())) == null) {
            str = "false";
        }
        map.put("is_mute_start", str);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LivePlayerClient livePlayerClient2 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.y.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient2 == null || (playerContext2 = livePlayerClient2.getPlayerContext()) == null || (a3 = playerContext2.getA()) == null || (str2 = String.valueOf(a3.getInBackground())) == null) {
            str2 = "false";
        }
        map2.put("is_background_start", str2);
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LivePlayerClient livePlayerClient3 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.y.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient3 != null && (playerContext = livePlayerClient3.getPlayerContext()) != null && (a2 = playerContext.getA()) != null && (streamData = a2.getStreamData()) != null) {
            str3 = streamData;
        }
        map3.put("stream_data", str3);
        teaLog("live_player_play_start", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerAppLogger
    public Map<String, String> teaLog(String eventName, Map<String, String> params) {
        LivePlayerLogger livePlayerLogger;
        LivePlayerLoggerAssembler h2;
        HashMap<String, String> assembleFullParams;
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(eventName, "eventName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        a((HashMap<String, String>) ZeusTransformUtils.preCheckCast(linkedHashMap, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.y.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (livePlayerClient != null && (livePlayerLogger = livePlayerClient.getLivePlayerLogger()) != null && (h2 = livePlayerLogger.getH()) != null && (assembleFullParams = h2.assembleFullParams()) != null) {
            linkedHashMap.putAll((Map) ZeusTransformUtils.preCheckCast(assembleFullParams, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        if (hostService != null) {
            hostService.teaLog(eventName, (Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return (Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final void a(HashMap<String, String> hashMap) {
        String str;
        IPlayerLogger livePlayerOuterLogger;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        IRoomEventHub eventHub;
        MutableLiveData<String> playerMediaError;
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.y.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str9 = (livePlayerClient == null || (eventHub = livePlayerClient.getEventHub()) == null || (playerMediaError = eventHub.getPlayerMediaError()) == null) ? null : (String) ZeusTransformUtils.preCheckCast(playerMediaError.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str10 = "";
        if (str9 != null) {
            try {
                Object fromJson = PlayerGsonHelper.a.a().fromJson(str9, (Class<Object>) new HashMap().getClass());
                kotlin.jvm.internal.l.c(fromJson, "PlayerGsonHelper.gson.fr…n(it, errorMap.javaClass)");
                str = (String) ZeusTransformUtils.preCheckCast(((HashMap) ZeusTransformUtils.preCheckCast(fromJson, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get("error_code"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } catch (Exception unused) {
                LivePlayerClient livePlayerClient2 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.y.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (livePlayerClient2 != null && (livePlayerOuterLogger = livePlayerClient2.getLivePlayerOuterLogger()) != null) {
                    ILivePlayerSpmLogger.DefaultImpls.logPlayerClient$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(livePlayerOuterLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "LivePlayerAppLogger.buildBaseStreamParams error", null, false, null, 14, null);
                }
                str = "";
            }
            if (str != null) {
                str10 = str;
            }
        }
        kotlin.jvm.internal.l.c(str10, "errorMsg?.let {\n        …        }\n        } ?: \"\"");
        map.put("error_code", str10);
        LivePlayerClient livePlayerClient3 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.y.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, String> liveStreamBaseInfo = livePlayerClient3 != null ? livePlayerClient3.getLiveStreamBaseInfo() : null;
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str11 = "-1";
        if (liveStreamBaseInfo == null || (str2 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("sdk_dns_analysis_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            str2 = "-1";
        }
        map2.put("sdk_dns_analysis_cost", str2);
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (liveStreamBaseInfo == null || (str3 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("player_dns_analysis_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            str3 = "-1";
        }
        map3.put("player_dns_analysis_cost", str3);
        Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (liveStreamBaseInfo == null || (str4 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("tcp_connect_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            str4 = "-1";
        }
        map4.put("tcp_connect_cost", str4);
        Map map5 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (liveStreamBaseInfo == null || (str5 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("tcp_first_package_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            str5 = "-1";
        }
        map5.put("tcp_first_package_cost", str5);
        Map map6 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (liveStreamBaseInfo == null || (str6 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("first_video_package_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            str6 = "-1";
        }
        map6.put("first_video_package_cost", str6);
        Map map7 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (liveStreamBaseInfo == null || (str7 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("first_video_frame_decode_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            str7 = "-1";
        }
        map7.put("first_video_frame_decode_cost", str7);
        Map map8 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (liveStreamBaseInfo != null && (str8 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("first_frame_render_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            str11 = str8;
        }
        map8.put("first_frame_render_cost", str11);
    }

    private final void b(HashMap<String, String> hashMap) {
        this.k = a(this.j - this.e);
        if (this.l == 0) {
            this.l = a(this.g - this.f);
        }
        this.m = a(this.h - this.e);
        this.n = a(this.i - this.e);
        this.o = a(SystemClock.elapsedRealtime() - this.e);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("render_cost", String.valueOf(this.l));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("prepare_cost", String.valueOf(this.m));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("play_total_cost", String.valueOf(this.k));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("first_frame_cost", e());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("pull_duration", String.valueOf(this.o));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("pull_stream_success", this.h > 0 ? "true" : "false");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put("play_success", this.j <= 0 ? "false" : "true");
    }

    private final String e() {
        String str;
        Long d2;
        String str2;
        Long d3;
        String str3;
        Long d4;
        String str4;
        Long d5;
        String str5;
        Long d6;
        String str6;
        Long d7;
        String str7;
        Long d8;
        if (this.n == 0) {
            return Room.USER_FROM_TIMELINE;
        }
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.y.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, String> liveStreamBaseInfo = livePlayerClient != null ? livePlayerClient.getLiveStreamBaseInfo() : null;
        long longValue = (liveStreamBaseInfo == null || (str7 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("sdk_dns_analysis_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (d8 = kotlin.e.n.d(str7)) == null) ? 0L : d8.longValue();
        long longValue2 = (liveStreamBaseInfo == null || (str6 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("player_dns_analysis_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (d7 = kotlin.e.n.d(str6)) == null) ? 0L : d7.longValue();
        long longValue3 = (liveStreamBaseInfo == null || (str5 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("tcp_connect_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (d6 = kotlin.e.n.d(str5)) == null) ? 0L : d6.longValue();
        long longValue4 = (liveStreamBaseInfo == null || (str4 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("tcp_first_package_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (d5 = kotlin.e.n.d(str4)) == null) ? 0L : d5.longValue();
        long longValue5 = longValue + longValue2 + longValue3 + longValue4 + ((liveStreamBaseInfo == null || (str3 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("first_video_package_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (d4 = kotlin.e.n.d(str3)) == null) ? 0L : d4.longValue()) + ((liveStreamBaseInfo == null || (str2 = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("first_video_frame_decode_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (d3 = kotlin.e.n.d(str2)) == null) ? 0L : d3.longValue()) + ((liveStreamBaseInfo == null || (str = (String) ZeusTransformUtils.preCheckCast(liveStreamBaseInfo.get("first_frame_render_cost"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (d2 = kotlin.e.n.d(str)) == null) ? 0L : d2.longValue());
        if (this.n - longValue5 > 50) {
            this.n = longValue5;
        }
        return String.valueOf(this.n);
    }
}
