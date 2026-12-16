package com.bytedance.android.livesdk.player.statehandler;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.LivePlayerBuilder;
import com.bytedance.android.livesdk.player.LivePlayerContext;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine;
import com.bytedance.android.livesdk.player.PlayerLoggerMutableLiveData;
import com.bytedance.android.livesdk.player.PlayerLoggerNextLiveData;
import com.bytedance.android.livesdk.player.SideEffect;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdkapi.model.LiveStreamType;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerLivePlayerConfig;
import com.bytedance.android.livesdkapi.model.StreamSrConfig;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.e.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.t;

/* compiled from: PreparingStateHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\nH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/player/statehandler/PreparingStateHandler;", "Lcom/bytedance/android/livesdk/player/StateHandler;", "context", "Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "stateMachine", "Lcom/bytedance/android/livesdk/player/LivePlayerStateMachine;", "bindRenderViewHandler", "Lcom/bytedance/android/livesdk/player/statehandler/BindRenderViewStateHandler;", "(Lcom/bytedance/android/livesdk/player/LivePlayerContext;Lcom/bytedance/android/livesdk/player/LivePlayerStateMachine;Lcom/bytedance/android/livesdk/player/statehandler/BindRenderViewStateHandler;)V", "createLivePlayer", "", "handle", "effect", "Lcom/bytedance/android/livesdk/player/SideEffect;", "preparePlayer", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.d.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PreparingStateHandler {
    private LivePlayerContext a;
    private final LivePlayerStateMachine b;
    private final BindRenderViewStateHandler c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreparingStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/livesdk/player/statehandler/PreparingStateHandler$handle$4$3"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends m implements Function0<ab> {
        a() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            PlayerLoggerMutableLiveData<Boolean> l = PreparingStateHandler.this.a.getC().l();
            LiveRequest a = PreparingStateHandler.this.a.getA();
            l.setValue(Boolean.valueOf(a != null ? a.getMute() : false));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreparingStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends m implements Function0<ab> {
        b() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            PreparingStateHandler.this.a.getC().g().a((PlayerLoggerNextLiveData<Boolean>) false, "PreparingStateHandler handle");
            PlayerLoggerNextLiveData<Boolean> h = PreparingStateHandler.this.a.getC().h();
            if (!(!l.a((Boolean) ZeusTransformUtils.preCheckCast(h.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false))) {
                h = null;
            }
            if (h != null) {
                h.a((PlayerLoggerNextLiveData<Boolean>) false, "PreparingStateHandler handle");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreparingStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/livesdk/player/statehandler/PreparingStateHandler$preparePlayer$1$1"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends m implements Function0<ab> {
        c() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            PreparingStateHandler.this.a.getC().v().setValue(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreparingStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/livesdk/player/statehandler/PreparingStateHandler$preparePlayer$1$7"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends m implements Function0<ab> {
        d() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            e<Boolean> w = PreparingStateHandler.this.a.getC().w();
            LiveStreamData t = PreparingStateHandler.this.a.getT();
            w.setValue(Boolean.valueOf(t != null && t.b()));
        }
    }

    public PreparingStateHandler(LivePlayerContext livePlayerContext, LivePlayerStateMachine livePlayerStateMachine, BindRenderViewStateHandler bindRenderViewStateHandler) {
        l.e(livePlayerContext, "context");
        l.e(livePlayerStateMachine, "stateMachine");
        l.e(bindRenderViewStateHandler, "bindRenderViewHandler");
        this.a = livePlayerContext;
        this.b = livePlayerStateMachine;
        this.c = bindRenderViewStateHandler;
    }

    public void a(SideEffect sideEffect) {
        ITTLivePlayer j;
        ITTLivePlayer j2;
        l.e(sideEffect, "effect");
        if (ZeusTransformUtils.instanceOf(sideEffect, SideEffect.Preparing.class)) {
            this.a.a("PreparingStateHandler handle() " + sideEffect);
            if (((SideEffect.Preparing) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getReset()) {
                this.a.a("handle reset");
                this.a.b(true);
                com.bytedance.android.livesdk.player.utils.c.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 7, null);
                if (this.a.getJ() == null || ((j2 = this.a.getJ()) != null && j2.s())) {
                    b();
                }
                LiveRequest a2 = this.a.getA();
                if (a2 != null && (j = this.a.getJ()) != null) {
                    j.b(a2.getEnterLiveSource(), a2.getEnterType());
                }
                a();
            }
            if (((SideEffect.Preparing) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPreCreateSurface()) {
                LivePlayerContext livePlayerContext = this.a;
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((SideEffect.Preparing) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getActivity(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                livePlayerContext.a(context != null ? this.c.a(context) : false);
            }
            if (((SideEffect.Preparing) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRenderViewBound()) {
                this.c.a(sideEffect);
            }
            if (((SideEffect.Preparing) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPlayerPrepared()) {
                this.a.a("player prepared");
                ITTLivePlayer j3 = this.a.getJ();
                if (j3 != null) {
                    LiveRequest a3 = this.a.getA();
                    if (a3 != null) {
                        Long valueOf = Long.valueOf(a3.getAudioAddr());
                        if (!(((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() != -1)) {
                            valueOf = null;
                        }
                        if (valueOf != null) {
                            j3.a(((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue());
                        }
                    }
                    LiveRequest a4 = this.a.getA();
                    j3.a(a4 != null ? a4.getMute() : false);
                    if (((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableMixedAudioCheck()) {
                        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.a.getC().l().getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (!l.a(bool, this.a.getA() != null ? Boolean.valueOf(r6.getMute()) : null)) {
                            com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
                        }
                    }
                    if (ZeusTransformUtils.instanceOf(this.a.getA(), SurfaceRenderView.class)) {
                        SurfaceHolder r = this.a.getR();
                        if (r != null) {
                            this.a.a("surfaceView setDisplay when prepared");
                            j3.a(r);
                        }
                    } else {
                        Surface z = this.a.getZ();
                        if (z != null) {
                            j3.a(z);
                        }
                    }
                }
            }
            ((SideEffect.Preparing) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFirstFrame();
            SideEffect.Preparing preparing = (SideEffect.Preparing) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (preparing.getRenderViewBound() && preparing.getPlayerPrepared() && preparing.getSurfaceReady() && preparing.getFirstFrame()) {
                this.b.a((Event) ZeusTransformUtils.preCheckCast(new Event.Start(false, 1, null), Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    private final void a() {
        LiveRequest a2;
        ITTLivePlayer j = this.a.getJ();
        if (j == null || (a2 = this.a.getA()) == null) {
            return;
        }
        j.h(LivePlayerService.INSTANCE.clientIsPreviewUse(this.a.getD()));
        j.d(a2.getOpenSei());
        if (((PlayerLivePlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerLivePlayerConfig.class), PlayerLivePlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRtsPreload()) {
            ITTLivePlayer j2 = this.a.getJ();
            if (l.a(j2 != null ? j2.g() : null, false)) {
                j.d();
            }
        } else {
            j.d();
        }
        com.bytedance.android.livesdk.player.utils.c.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 7, null);
        if (!n.a((CharSequence) ZeusTransformUtils.preCheckCast(a2.getStreamData(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            this.a.a(new LiveStreamData(a2.getStreamData(), a2.getResolution()));
            j.a(a2.getStreamData(), a2.getResolution());
            this.a.a("setDataSource when prepare player");
        } else {
            LivePlayerContext livePlayerContext = this.a;
            LiveStreamData liveStreamData = new LiveStreamData("", null, 2, null);
            liveStreamData.a(a2.getVrLive());
            ab abVar = ab.a;
            livePlayerContext.a(liveStreamData);
            this.a.f(true);
            String a3 = ITTLivePlayer.Headers.INSTANCE.a();
            String legacySdkParams = a2.getLegacySdkParams();
            Map<String, String> a4 = ak.a(t.a(a3, legacySdkParams != null ? legacySdkParams : ""));
            String legacyPullUrl = a2.getLegacyPullUrl();
            if (legacyPullUrl != null) {
                j.a(legacyPullUrl, a4, LiveStreamType.INSTANCE.mapWithLiveModeEnumIndex(a2.getStreamType()));
            }
            StreamSrConfig legacySrConfig = a2.getLegacySrConfig();
            if (legacySrConfig != null) {
                j.a(legacySrConfig.getEnable(), legacySrConfig.getAntiAlias(), legacySrConfig.getStrength());
            }
            this.a.a("pull stream with legacy stream url!");
        }
        if (ZeusTransformUtils.instanceOf(this.a.getA(), SurfaceRenderView.class)) {
            SurfaceHolder r = this.a.getR();
            if (r != null) {
                this.a.a("surfaceView setDisplay when prepare player");
                j.a(r);
            }
        } else {
            Surface z = this.a.getZ();
            if (z != null) {
                j.a(z);
            }
        }
        com.bytedance.android.livesdk.player.utils.c.a(0L, false, false, (Function0) ZeusTransformUtils.preCheckCast(new d(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 7, null);
        this.a.a("prepare player " + j.hashCode());
        j.a();
    }

    private final void b() {
        ITTLivePlayer j;
        if (((PlayerLivePlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerLivePlayerConfig.class), PlayerLivePlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRtsPreload()) {
            if (this.a.getJ() == null) {
                LivePlayerContext livePlayerContext = this.a;
                LivePlayerBuilder x = livePlayerContext.getX();
                livePlayerContext.a(x != null ? x.a() : null);
            }
        } else {
            ITTLivePlayer j2 = this.a.getJ();
            if (j2 != null) {
                j2.f();
            }
            LivePlayerContext livePlayerContext2 = this.a;
            LivePlayerBuilder x2 = livePlayerContext2.getX();
            livePlayerContext2.a(x2 != null ? x2.a() : null);
        }
        LivePlayerContext livePlayerContext3 = this.a;
        StringBuilder sb = new StringBuilder();
        sb.append("create new player ");
        ITTLivePlayer j3 = this.a.getJ();
        sb.append(j3 != null ? Integer.valueOf(j3.hashCode()) : null);
        livePlayerContext3.a(sb.toString());
        LiveRequest a2 = this.a.getA();
        if (a2 == null || (j = this.a.getJ()) == null) {
            return;
        }
        j.h(a2.getPreview());
        if (ZeusTransformUtils.instanceOf(this.a.getA(), SurfaceRenderView.class)) {
            SurfaceHolder r = this.a.getR();
            if (r != null) {
                this.a.a("surfaceView setDisPlay when createPlayer");
                j.a(r);
                return;
            }
            return;
        }
        Surface z = this.a.getZ();
        if (z != null) {
            j.a(z);
        }
    }
}
