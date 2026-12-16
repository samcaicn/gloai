package com.bytedance.android.livesdk.player.monitor;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerContext;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.log.ILivePlayerUniformLogger;
import com.bytedance.android.livesdkapi.log.IPlayerBlackScreenMonitor;
import com.bytedance.android.livesdkapi.model.PlayerBlackScreenMonitorConfig;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PlayerBlackScreenMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000e*\u0002!&\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\b\u0010.\u001a\u00020/H\u0002J\u000e\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000fJ\b\u00102\u001a\u00020/H\u0002J\b\u00103\u001a\u00020/H\u0002J\b\u00104\u001a\u00020/H\u0002J\u0010\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\nH\u0002J\b\u00107\u001a\u00020/H\u0016J\b\u00108\u001a\u00020/H\u0002J\u0010\u00109\u001a\u00020/2\u0006\u00106\u001a\u00020\nH\u0002J\b\u0010:\u001a\u00020/H\u0002J\b\u0010;\u001a\u00020/H\u0002J\b\u0010<\u001a\u00020/H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"R\u000e\u0010#\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0004\n\u0002\u0010'R\u000e\u0010(\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/bytedance/android/livesdk/player/monitor/PlayerBlackScreenMonitor;", "Lcom/bytedance/android/livesdkapi/log/IPlayerBlackScreenMonitor;", "client", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Lcom/bytedance/android/livesdk/player/LivePlayerClient;)V", "bindRenderViewListener", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "checkPointMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livesdkapi/model/PlayerBlackScreenMonitorConfig;", "correctRenderViewParent", "", "curBoundRenderView", "detectCount", "firstFrame", "firstFrameListener", "firstPullStream", "keepAliveDisposable", "Lio/reactivex/disposables/Disposable;", "playPreparedListener", "playerClientRef", "Ljava/lang/ref/WeakReference;", "playerEventHub", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEventHub;", "playerPrepared", "playerViewIsAttached", "playerViewIsVisible", "releasedListener", "renderViewAttachStateListener", "com/bytedance/android/livesdk/player/monitor/PlayerBlackScreenMonitor$renderViewAttachStateListener$1", "Lcom/bytedance/android/livesdk/player/monitor/PlayerBlackScreenMonitor$renderViewAttachStateListener$1;", "renderViewIsAttached", "renderViewIsVisible", "renderViewVisibilityChangeListener", "com/bytedance/android/livesdk/player/monitor/PlayerBlackScreenMonitor$renderViewVisibilityChangeListener$1", "Lcom/bytedance/android/livesdk/player/monitor/PlayerBlackScreenMonitor$renderViewVisibilityChangeListener$1;", "sameSurface", "startPullListener", "stoppedListener", "surfaceReady", "surfaceReadyListener", "surfaceValid", "addViewListeners", "", "blackScreenDetect", "notify", "checkRenderView", "checkSurface", "disposeKeepAliveDetect", "doNormalStopOrReleaseCheck", "checkPoint", Api.KEY_LAUNCH, "launchKeepAliveDetect", "markCheckPoint", "registerPlayerObserver", "removeViewListeners", "unRegisterPlayerObserver", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.monitor.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerBlackScreenMonitor implements IPlayerBlackScreenMonitor {
    private final WeakReference<LivePlayerClient> a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private ConcurrentHashMap<Integer, Long> m;
    private PlayerBlackScreenMonitorConfig n;
    private IRoomEventHub o;
    private Disposable p;
    private int q;
    private final g r;
    private final h s;
    private final Observer<IRenderView> t;
    private final Observer<Boolean> u;
    private final Observer<Boolean> v;
    private final Observer<Boolean> w;
    private final Observer<Boolean> x;
    private final Observer<Boolean> y;
    private final Observer<Boolean> z;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PlayerBlackScreenMonitor() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.monitor.PlayerBlackScreenMonitor.<init>():void");
    }

    /* compiled from: PlayerBlackScreenMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "_renderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "onChanged"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a<T> implements Observer<IRenderView> {
        public static final a a = new a();

        a() {
        }

        public final void a(IRenderView iRenderView) {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((IRenderView) ZeusTransformUtils.preCheckCast(obj, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: PlayerBlackScreenMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_firstFrame", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T> implements Observer<Boolean> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            LivePlayerClient livePlayerClient;
            LivePlayerContext playerContext;
            if ((true ^ l.a(bool, true)) || (livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(PlayerBlackScreenMonitor.this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (playerContext = livePlayerClient.getPlayerContext()) == null || playerContext.getJ() == null) {
                return;
            }
            PlayerBlackScreenMonitor.this.c = bool.booleanValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerBlackScreenMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<T> implements Consumer<Long> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Long l) {
            if (PlayerBlackScreenMonitor.this.q > PlayerBlackScreenMonitor.this.n.getBlackScreenMaxKeepAliveDetectCount() || PlayerBlackScreenMonitor.this.a(true)) {
                PlayerBlackScreenMonitor.this.d();
            }
            PlayerBlackScreenMonitor.this.q++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayerBlackScreenMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            IPlayerLogger livePlayerOuterLogger;
            LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(PlayerBlackScreenMonitor.this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerClient == null || (livePlayerOuterLogger = livePlayerClient.getLivePlayerOuterLogger()) == null) {
                return;
            }
            ILivePlayerSpmLogger.DefaultImpls.logPlayerClient$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(livePlayerOuterLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "black screen detect onError", null, false, null, 14, null);
        }
    }

    /* compiled from: PlayerBlackScreenMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_playerPrepared", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e<T> implements Observer<Boolean> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (bool != null) {
                PlayerBlackScreenMonitor.this.b = bool.booleanValue();
            }
        }
    }

    /* compiled from: PlayerBlackScreenMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_released", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.e$f */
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
            PlayerBlackScreenMonitor.this.l = true;
            PlayerBlackScreenMonitor.this.d();
            PlayerBlackScreenMonitor.this.b();
        }
    }

    /* compiled from: PlayerBlackScreenMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_startPullStream", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.e$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class i<T> implements Observer<Boolean> {
        i() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (bool != null && bool.booleanValue() && PlayerBlackScreenMonitor.this.l) {
                PlayerBlackScreenMonitor.this.l = false;
                PlayerBlackScreenMonitor.this.b = false;
                PlayerBlackScreenMonitor.this.c = false;
                PlayerBlackScreenMonitor.this.e = false;
                PlayerBlackScreenMonitor.this.f = false;
                PlayerBlackScreenMonitor.this.g = false;
                PlayerBlackScreenMonitor.this.i = false;
                PlayerBlackScreenMonitor.this.h = false;
                PlayerBlackScreenMonitor.this.q = 0;
                PlayerBlackScreenMonitor.this.c();
            }
        }
    }

    /* compiled from: PlayerBlackScreenMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_stopped", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.e$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class j<T> implements Observer<Boolean> {
        j() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (!l.a(bool, true)) {
                return;
            }
            PlayerBlackScreenMonitor.this.l = true;
            PlayerBlackScreenMonitor.this.d();
        }
    }

    /* compiled from: PlayerBlackScreenMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "_surfaceReady", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.e$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class k<T> implements Observer<Boolean> {
        k() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (bool != null) {
                PlayerBlackScreenMonitor.this.d = bool.booleanValue();
            }
        }
    }

    public PlayerBlackScreenMonitor(LivePlayerClient livePlayerClient) {
        this.a = new WeakReference<>(livePlayerClient);
        this.l = true;
        this.m = new ConcurrentHashMap<>();
        this.n = (PlayerBlackScreenMonitorConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerBlackScreenMonitorConfig.class), PlayerBlackScreenMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.r = new g();
        this.s = new h();
        this.t = (Observer) ZeusTransformUtils.preCheckCast(a.a, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.u = (Observer) ZeusTransformUtils.preCheckCast(new i(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.v = (Observer) ZeusTransformUtils.preCheckCast(new e(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.w = (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.x = (Observer) ZeusTransformUtils.preCheckCast(new k(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.y = (Observer) ZeusTransformUtils.preCheckCast(new j(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.z = (Observer) ZeusTransformUtils.preCheckCast(new f(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public /* synthetic */ PlayerBlackScreenMonitor(LivePlayerClient livePlayerClient, int i2, kotlin.jvm.internal.g gVar) {
        this((i2 & 1) != 0 ? (LivePlayerClient) ZeusTransformUtils.preCheckCast((Object) null, LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : livePlayerClient);
    }

    /* compiled from: PlayerBlackScreenMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/player/monitor/PlayerBlackScreenMonitor$renderViewAttachStateListener$1", "Landroid/view/View$OnAttachStateChangeListener;", "onViewAttachedToWindow", "", "v", "Landroid/view/View;", "onViewDetachedFromWindow", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.e$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g implements View.OnAttachStateChangeListener {
        g() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v) {
            LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(PlayerBlackScreenMonitor.this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (v == (livePlayerClient != null ? livePlayerClient.getRenderView() : null)) {
                PlayerBlackScreenMonitor.this.h = true;
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v) {
            LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(PlayerBlackScreenMonitor.this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (v == (livePlayerClient != null ? livePlayerClient.getRenderView() : null)) {
                PlayerBlackScreenMonitor.this.h = false;
                PlayerBlackScreenMonitor.this.a(1);
            }
        }
    }

    /* compiled from: PlayerBlackScreenMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/player/monitor/PlayerBlackScreenMonitor$renderViewVisibilityChangeListener$1", "Lcom/bytedance/android/livesdkapi/view/IRenderView$VisibilityChangeListener;", "onVisibilityChange", "", "view", "Landroid/view/View;", "visibility", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.e$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h implements IRenderView.VisibilityChangeListener {
        h() {
        }

        @Override // com.bytedance.android.livesdkapi.view.IRenderView.VisibilityChangeListener
        public void onVisibilityChange(View view, int visibility) {
            LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(PlayerBlackScreenMonitor.this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            IRenderView renderView = livePlayerClient != null ? livePlayerClient.getRenderView() : null;
            if (ZeusTransformUtils.instanceOf(view, AbsLivePlayerView.class)) {
                if (visibility != 0) {
                    if ((renderView != null ? renderView.getParent() : null) == view) {
                        PlayerBlackScreenMonitor.this.a(2);
                        return;
                    }
                    return;
                }
                return;
            }
            if (ZeusTransformUtils.instanceOf(view, IRenderView.class) && visibility != 0 && renderView == view) {
                PlayerBlackScreenMonitor.this.a(3);
            }
        }
    }

    private final void a() {
        IRoomEventHub iRoomEventHub = this.o;
        if (iRoomEventHub != null) {
            iRoomEventHub.getBindRenderView().observeForever(this.t);
            iRoomEventHub.getStartPullStream().observeForever(this.u);
            iRoomEventHub.getPlayPrepared().observeForever(this.v);
            iRoomEventHub.getFirstFrame().observeForever(this.w);
            iRoomEventHub.getSurfaceReady().observeForever(this.x);
            iRoomEventHub.getStopped().observeForever(this.y);
            iRoomEventHub.getReleased().observeForever(this.z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        IRoomEventHub iRoomEventHub = this.o;
        if (iRoomEventHub != null) {
            iRoomEventHub.getBindRenderView().removeObserver(this.t);
            iRoomEventHub.getStartPullStream().removeObserver(this.u);
            iRoomEventHub.getPlayPrepared().removeObserver(this.v);
            iRoomEventHub.getFirstFrame().removeObserver(this.w);
            iRoomEventHub.getSurfaceReady().removeObserver(this.x);
            iRoomEventHub.getStopped().removeObserver(this.y);
            iRoomEventHub.getReleased().removeObserver(this.z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        Disposable disposable = this.p;
        if (disposable != null && disposable != null) {
            disposable.dispose();
        }
        this.p = Observable.interval(this.n.getBlackScreenKeepAliveInterval(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        Disposable disposable = this.p;
        if (disposable == null) {
            return;
        }
        if (disposable != null) {
            disposable.dispose();
        }
        this.p = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.log.IPlayerBlackScreenMonitor
    public void launch() {
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.o = livePlayerClient != null ? livePlayerClient.getEventHub() : null;
        a();
    }

    private final void e() {
        View selfView;
        IRenderView renderView;
        View selfView2;
        IRenderView renderView2;
        View selfView3;
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean instanceOf = ZeusTransformUtils.instanceOf((livePlayerClient == null || (renderView2 = livePlayerClient.getRenderView()) == null || (selfView3 = renderView2.getSelfView()) == null) ? null : selfView3.getParent(), AbsLivePlayerView.class);
        this.e = instanceOf;
        if (instanceOf) {
            LivePlayerClient livePlayerClient2 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ViewParent parent = (livePlayerClient2 == null || (renderView = livePlayerClient2.getRenderView()) == null || (selfView2 = renderView.getSelfView()) == null) ? null : selfView2.getParent();
            if (!ZeusTransformUtils.instanceOf(parent, AbsLivePlayerView.class)) {
                parent = null;
            }
            AbsLivePlayerView absLivePlayerView = (AbsLivePlayerView) ZeusTransformUtils.preCheckCast(parent, AbsLivePlayerView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LivePlayerClient livePlayerClient3 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            IRenderView renderView3 = livePlayerClient3 != null ? livePlayerClient3.getRenderView() : null;
            boolean z = false;
            this.i = absLivePlayerView != null ? absLivePlayerView.isAttachedToWindow() : false;
            this.h = (renderView3 == null || (selfView = renderView3.getSelfView()) == null) ? false : selfView.isAttachedToWindow();
            this.f = renderView3 != null && renderView3.getVisibility() == 0;
            if (absLivePlayerView != null && absLivePlayerView.getVisibility() == 0) {
                z = true;
            }
            this.g = z;
        }
    }

    private final void f() {
        boolean z;
        String name;
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        LivePlayerContext playerContext;
        IRenderView a2;
        SurfaceHolder r;
        IRenderView renderView;
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Surface playerSurface = livePlayerClient != null ? livePlayerClient.getPlayerSurface() : null;
        LivePlayerClient livePlayerClient2 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        View selfView = (livePlayerClient2 == null || (renderView = livePlayerClient2.getRenderView()) == null) ? null : renderView.getSelfView();
        LivePlayerClient livePlayerClient3 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LivePlayerContext playerContext2 = livePlayerClient3 != null ? livePlayerClient3.getPlayerContext() : null;
        boolean z2 = false;
        if (ZeusTransformUtils.instanceOf(selfView, SurfaceView.class)) {
            z = l.a((playerContext2 == null || (r = playerContext2.getR()) == null) ? null : r.getSurface(), playerSurface);
        } else {
            if (ZeusTransformUtils.instanceOf(selfView, TextureView.class)) {
                SurfaceTexture y = playerContext2 != null ? playerContext2.getY() : null;
                LivePlayerClient livePlayerClient4 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (l.a(y, livePlayerClient4 != null ? livePlayerClient4.getViewSurfaceTexture() : null)) {
                    Surface z3 = playerContext2 != null ? playerContext2.getZ() : null;
                    LivePlayerClient livePlayerClient5 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (l.a(z3, livePlayerClient5 != null ? livePlayerClient5.getViewSurface() : null)) {
                        z = true;
                    }
                }
            }
            z = false;
        }
        this.k = z;
        if (z) {
            LivePlayerClient livePlayerClient6 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ViewParent parent = (livePlayerClient6 == null || (playerContext = livePlayerClient6.getPlayerContext()) == null || (a2 = playerContext.getA()) == null) ? null : a2.getParent();
            if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Context context = viewGroup != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
            LifecycleOwner lifecycleOwner = (LifecycleOwner) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(context, LifecycleOwner.class) ? context : null, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null || (currentState = lifecycle.getCurrentState()) == null || (name = currentState.name()) == null) {
                LifecycleOwner lifecycleOwner2 = ProcessLifecycleOwner.get();
                l.c(lifecycleOwner2, "ProcessLifecycleOwner.get()");
                Lifecycle lifecycle2 = lifecycleOwner2.getLifecycle();
                l.c(lifecycle2, "ProcessLifecycleOwner.get().lifecycle");
                name = lifecycle2.getCurrentState().name();
            }
            if ((ZeusTransformUtils.instanceOf(selfView, SurfaceView.class) && (!l.a(name, Lifecycle.State.STARTED.name())) && (!l.a(name, Lifecycle.State.RESUMED.name())) && playerSurface == null) || (playerSurface != null && playerSurface.isValid())) {
                z2 = true;
            }
            this.j = z2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        ((Map) ZeusTransformUtils.preCheckCast(this.m, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(Integer.valueOf(i2), Long.valueOf(System.currentTimeMillis()));
    }

    public final boolean a(boolean z) {
        String str;
        LivePlayerLogger livePlayerLogger;
        ILivePlayerUniformLogger uniformLogger;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> startPullStream;
        LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z2 = false;
        if (!l.a((livePlayerClient == null || (eventHub = livePlayerClient.getEventHub()) == null || (startPullStream = eventHub.getStartPullStream()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(startPullStream.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true)) {
            return false;
        }
        e();
        f();
        LivePlayerClient livePlayerClient2 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z3 = (livePlayerClient2 != null ? livePlayerClient2.getRenderView() : null) != null;
        if (z3 && this.b && this.c && this.d && this.e && this.h && this.i && this.f && this.g && this.j && this.k) {
            z2 = true;
        }
        if (!z2) {
            if (!z3) {
                str = "render_view_not_bound";
            } else if (!this.d) {
                str = "surface_not_ready";
            } else if (!this.b) {
                str = "player_not_prepared";
            } else if (!this.c) {
                str = "no_first_frame";
            } else if (!this.e) {
                str = "render_view_parent_not_correct";
            } else if (!this.i) {
                str = "player_view_is_not_attached";
            } else if (!this.h) {
                str = "render_view_is_not_attached";
            } else if (!this.g) {
                str = "player_view_is_not_visible";
            } else if (!this.f) {
                str = "render_view_is_not_visible";
            } else if (this.k) {
                str = !this.j ? "surface_is_not_valid" : "";
            } else {
                str = "surface_is_not_same";
            }
            String str2 = str;
            LivePlayerClient livePlayerClient3 = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.a.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (livePlayerClient3 != null && (livePlayerLogger = livePlayerClient3.getLivePlayerLogger()) != null && (uniformLogger = livePlayerLogger.uniformLogger()) != null) {
                ILivePlayerUniformLogger.DefaultImpls.logException$default(uniformLogger, "black_screen", str2, null, false, 8, null);
            }
        }
        return !z2;
    }
}
