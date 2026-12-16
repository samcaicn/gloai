package com.bytedance.android.livesdk.player.statehandler;

import android.content.Context;
import android.view.Surface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.LivePlayerContext;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine;
import com.bytedance.android.livesdk.player.PlayerLoggerNextLiveData;
import com.bytedance.android.livesdk.player.SideEffect;
import com.bytedance.android.livesdk.player.api.IPlayerAudioFocusController;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.model.LiveDynamicSRConfig;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerExtraViewConfig;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.LivePlayerExtraView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: PlayingStateHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/player/statehandler/PlayingStateHandler;", "Lcom/bytedance/android/livesdk/player/StateHandler;", "context", "Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "livePlayerStateMachine", "Lcom/bytedance/android/livesdk/player/LivePlayerStateMachine;", "(Lcom/bytedance/android/livesdk/player/LivePlayerContext;Lcom/bytedance/android/livesdk/player/LivePlayerStateMachine;)V", "handle", "", "effect", "Lcom/bytedance/android/livesdk/player/SideEffect;", "observeEvent", "request", "Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest;", "setPlayerOptions", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.d.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayingStateHandler {
    private LivePlayerContext a;
    private final LivePlayerStateMachine b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayingStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0004"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/livesdk/player/statehandler/PlayingStateHandler$handle$1$1$3", "com/bytedance/android/livesdk/player/statehandler/PlayingStateHandler$$special$$inlined$run$lambda$1"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends m implements Function0<ab> {
        final /* synthetic */ LivePlayerContext a;
        final /* synthetic */ PlayingStateHandler b;
        final /* synthetic */ SideEffect c;
        final /* synthetic */ LiveRequest d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(LivePlayerContext livePlayerContext, PlayingStateHandler playingStateHandler, SideEffect sideEffect, LiveRequest liveRequest) {
            super(0);
            this.a = livePlayerContext;
            this.b = playingStateHandler;
            this.c = sideEffect;
            this.d = liveRequest;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            this.a.getC().l().setValue(Boolean.valueOf(((SideEffect.Playing) ZeusTransformUtils.preCheckCast(this.c, SideEffect.Playing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMuted()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayingStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/livesdk/player/statehandler/PlayingStateHandler$handle$1$2"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends m implements Function0<ab> {
        final /* synthetic */ LivePlayerContext a;
        final /* synthetic */ PlayingStateHandler b;
        final /* synthetic */ SideEffect c;
        final /* synthetic */ LiveRequest d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(LivePlayerContext livePlayerContext, PlayingStateHandler playingStateHandler, SideEffect sideEffect, LiveRequest liveRequest) {
            super(0);
            this.a = livePlayerContext;
            this.b = playingStateHandler;
            this.c = sideEffect;
            this.d = liveRequest;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            this.b.a(this.d);
            PlayerLoggerNextLiveData<Boolean> b = this.a.getC().b();
            if (!(!l.a((Boolean) ZeusTransformUtils.preCheckCast(b.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true))) {
                b = null;
            }
            if (b != null) {
                b.a((PlayerLoggerNextLiveData<Boolean>) true, "PlayingStateHandler handle");
            }
            PlayerLoggerNextLiveData<Boolean> g = this.a.getC().g();
            if (!(!l.a((Boolean) ZeusTransformUtils.preCheckCast(g.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true))) {
                g = null;
            }
            if (g != null) {
                g.a((PlayerLoggerNextLiveData<Boolean>) true, "PlayingStateHandler handle");
            }
            PlayerLoggerNextLiveData<Boolean> h = this.a.getC().h();
            PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData = true ^ l.a((Boolean) ZeusTransformUtils.preCheckCast(h.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false) ? h : null;
            if (playerLoggerNextLiveData != null) {
                playerLoggerNextLiveData.a((PlayerLoggerNextLiveData<Boolean>) false, "PlayingStateHandler handle");
            }
            this.a.getC().s().setValue(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlayingStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<T> implements Observer<Boolean> {
        final /* synthetic */ LiveRequest b;

        c(LiveRequest liveRequest) {
            this.b = liveRequest;
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Boolean bool) {
            if (bool != null) {
                PlayingStateHandler.this.b(this.b);
            }
        }
    }

    public PlayingStateHandler(LivePlayerContext livePlayerContext, LivePlayerStateMachine livePlayerStateMachine) {
        l.e(livePlayerContext, "context");
        l.e(livePlayerStateMachine, "livePlayerStateMachine");
        this.a = livePlayerContext;
        this.b = livePlayerStateMachine;
    }

    public void a(SideEffect sideEffect) {
        IPlayerAudioFocusController b2;
        PlayerExtraViewConfig config;
        PlayerExtraViewConfig config2;
        PlayerExtraViewConfig config3;
        PlayerExtraViewConfig config4;
        l.e(sideEffect, "effect");
        if (ZeusTransformUtils.instanceOf(sideEffect, SideEffect.Playing.class)) {
            this.a.a("PlayingStateHandler handle() " + sideEffect);
            LiveRequest a2 = this.a.getA();
            if (a2 != null) {
                LivePlayerContext livePlayerContext = this.a;
                if ((!((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAudioFocusRefactor() || !((SideEffect.Playing) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Playing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMuted()) && (b2 = livePlayerContext.getB()) != null) {
                    IRenderView a3 = livePlayerContext.getA();
                    b2.a(a3 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a3.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null, ((SideEffect.Playing) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Playing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMuted());
                }
                ITTLivePlayer j = livePlayerContext.getJ();
                if (j != null) {
                    Surface z = livePlayerContext.getZ();
                    if (z != null) {
                        j.a(z);
                    }
                    Surface g = livePlayerContext.getG();
                    if (g != null) {
                        j.b(g);
                        LivePlayerExtraView b3 = livePlayerContext.getB();
                        float x = (b3 == null || (config4 = b3.getConfig()) == null) ? 0.0f : config4.getX();
                        LivePlayerExtraView b4 = livePlayerContext.getB();
                        float y = (b4 == null || (config3 = b4.getConfig()) == null) ? 1.0f : config3.getY();
                        LivePlayerExtraView b5 = livePlayerContext.getB();
                        float width = (b5 == null || (config2 = b5.getConfig()) == null) ? 1.0f : config2.getWidth();
                        LivePlayerExtraView b6 = livePlayerContext.getB();
                        j.a(x, y, width, (b6 == null || (config = b6.getConfig()) == null) ? 1.0f : config.getHeight(), 1);
                    }
                    j.a(((SideEffect.Playing) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Playing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMuted());
                    if (((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableMixedAudioCheck() && (!l.a((Boolean) ZeusTransformUtils.preCheckCast(livePlayerContext.getC().l().getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Boolean.valueOf(((SideEffect.Playing) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Playing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMuted())))) {
                        com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new a(livePlayerContext, this, sideEffect, a2), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
                    }
                    j.b();
                    b(a2);
                } else {
                    livePlayerContext.a("play failed! player is null");
                }
                IPlayerAudioFocusController b7 = livePlayerContext.getB();
                if (b7 != null) {
                    b7.a(false);
                }
                com.bytedance.android.livesdk.player.utils.c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new b(livePlayerContext, this, sideEffect, a2), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
                LiveRequest a4 = this.a.getA();
                if (a4 == null || !a4.getInBackground()) {
                    return;
                }
                this.b.a((Event) ZeusTransformUtils.preCheckCast(Event.Background.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LiveRequest liveRequest) {
        liveRequest.isPortrait().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this.a, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Observer) ZeusTransformUtils.preCheckCast(new c(liveRequest), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(LiveRequest liveRequest) {
        ITTLivePlayer j;
        ITTLivePlayer j2;
        LiveDynamicSRConfig liveDynamicSRConfig = (LiveDynamicSRConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(LiveDynamicSRConfig.class), LiveDynamicSRConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (liveDynamicSRConfig.isFirstFrameDSREnable() && (j2 = this.a.getJ()) != null) {
            j2.e(liveDynamicSRConfig.getAiServiceSrEnable());
        }
        boolean z = true;
        boolean z2 = liveRequest.getStreamType() != LiveMode.AUDIO;
        ITTLivePlayer j3 = this.a.getJ();
        if (j3 != null) {
            j3.i(z2);
        }
        ITTLivePlayer j4 = this.a.getJ();
        if (j4 != null) {
            j4.g(false);
        }
        boolean clientIsPreviewUse = LivePlayerService.INSTANCE.clientIsPreviewUse(this.a.getD());
        if (liveRequest.getStreamType() == LiveMode.AUDIO || (clientIsPreviewUse && !liveDynamicSRConfig.getPreviewEnableSr())) {
            z = false;
        }
        if (liveDynamicSRConfig.isPlayingDSREnable() && (j = this.a.getJ()) != null) {
            j.e(false);
        }
        ITTLivePlayer j5 = this.a.getJ();
        if (j5 != null) {
            j5.f(z);
        }
    }
}
