package com.bytedance.android.livesdk.player.statehandler;

import android.content.Context;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.LivePlayerContext;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine;
import com.bytedance.android.livesdk.player.SideEffect;
import com.bytedance.android.livesdk.player.api.IPlayerAudioFocusController;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.utils.c;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: BackgroundStateHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0006\u0010\r\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/player/statehandler/BackgroundStateHandler;", "Lcom/bytedance/android/livesdk/player/StateHandler;", "context", "Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "stateMachine", "Lcom/bytedance/android/livesdk/player/LivePlayerStateMachine;", "(Lcom/bytedance/android/livesdk/player/LivePlayerContext;Lcom/bytedance/android/livesdk/player/LivePlayerStateMachine;)V", "curIsMute", "", "handle", "", "effect", "Lcom/bytedance/android/livesdk/player/SideEffect;", "tryStopPlayerIn4G", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BackgroundStateHandler {
    private boolean a;
    private LivePlayerContext b;
    private final LivePlayerStateMachine c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BackgroundStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends m implements Function0<ab> {
        final /* synthetic */ SideEffect b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(SideEffect sideEffect) {
            super(0);
            this.b = sideEffect;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            BackgroundStateHandler.this.b.getC().l().setValue(Boolean.valueOf(((SideEffect.Background) ZeusTransformUtils.preCheckCast(this.b, SideEffect.Background.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMuted()));
        }
    }

    public BackgroundStateHandler(LivePlayerContext livePlayerContext, LivePlayerStateMachine livePlayerStateMachine) {
        l.e(livePlayerContext, "context");
        l.e(livePlayerStateMachine, "stateMachine");
        this.b = livePlayerContext;
        this.c = livePlayerStateMachine;
    }

    public void a(SideEffect sideEffect) {
        IPlayerAudioFocusController b;
        l.e(sideEffect, "effect");
        if (ZeusTransformUtils.instanceOf(sideEffect, SideEffect.Background.class)) {
            this.b.a("BackgroundStateHandler handle() " + sideEffect + " , enableBackgroundStop : " + this.b.getO());
            if (!sideEffect.getA()) {
                if (!((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAudioFocusRefactor() && (b = this.b.getB()) != null) {
                    IRenderView a2 = this.b.getA();
                    b.a(a2 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a2.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null, ((SideEffect.Background) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Background.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMuted());
                }
                IPlayerAudioFocusController b2 = this.b.getB();
                if (b2 != null) {
                    b2.a(true);
                }
                ITTLivePlayer j = this.b.getJ();
                if (j != null) {
                    j.f(false);
                }
                ITTLivePlayer j2 = this.b.getJ();
                if (j2 != null) {
                    j2.i(false);
                }
                ITTLivePlayer j3 = this.b.getJ();
                if (j3 != null) {
                    j3.g(true);
                }
            }
            this.a = ((SideEffect.Background) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Background.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMuted();
            ITTLivePlayer j4 = this.b.getJ();
            if (j4 != null) {
                j4.a(((SideEffect.Background) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Background.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMuted());
            }
            if (((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableMixedAudioCheck() && (!l.a((Boolean) ZeusTransformUtils.preCheckCast(this.b.getC().l().getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Boolean.valueOf(((SideEffect.Background) ZeusTransformUtils.preCheckCast(sideEffect, SideEffect.Background.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMuted())))) {
                c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new a(sideEffect), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
            }
            this.b.getC().t().setValue(true);
        }
    }

    public final void a() {
        LiveRequest a2 = this.b.getA();
        if (a2 == null || a2.getStreamType() == null || !this.b.getO()) {
            return;
        }
        this.b.a("stop player on background 4g");
        this.c.a((Event) ZeusTransformUtils.preCheckCast(Event.Stop.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.b.getD().getEventHub().getBackgroundStopIn4G().setValue(true);
    }
}
