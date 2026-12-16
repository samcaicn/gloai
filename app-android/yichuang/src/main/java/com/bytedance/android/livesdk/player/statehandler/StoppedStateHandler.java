package com.bytedance.android.livesdk.player.statehandler;

import android.content.Context;
import android.view.Surface;
import com.bytedance.android.livesdk.player.LivePlayerContext;
import com.bytedance.android.livesdk.player.PlayerLoggerNextLiveData;
import com.bytedance.android.livesdk.player.SideEffect;
import com.bytedance.android.livesdk.player.api.IPlayerAudioFocusController;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.utils.c;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: StoppedStateHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/player/statehandler/StoppedStateHandler;", "Lcom/bytedance/android/livesdk/player/StateHandler;", "context", "Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "(Lcom/bytedance/android/livesdk/player/LivePlayerContext;)V", "handle", "", "effect", "Lcom/bytedance/android/livesdk/player/SideEffect;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.d.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class StoppedStateHandler {
    private LivePlayerContext a;

    /* compiled from: StoppedStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<ab> {
        a() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            StoppedStateHandler.this.a.getC().b().a((PlayerLoggerNextLiveData<Boolean>) false, "StoppedStateHandler handle()");
            StoppedStateHandler.this.a.getC().g().a((PlayerLoggerNextLiveData<Boolean>) false, "StoppedStateHandler handle()");
            StoppedStateHandler.this.a.getC().v().a((PlayerLoggerNextLiveData<Boolean>) false, "StoppedStateHandler handle()");
            PlayerLoggerNextLiveData<Boolean> h = StoppedStateHandler.this.a.getC().h();
            if (!(!l.a((Boolean) ZeusTransformUtils.preCheckCast(h.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true))) {
                h = null;
            }
            if (h != null) {
                h.a((PlayerLoggerNextLiveData<Boolean>) true, "StoppedStateHandler handle()");
            }
        }
    }

    public StoppedStateHandler(LivePlayerContext livePlayerContext) {
        l.e(livePlayerContext, "context");
        this.a = livePlayerContext;
    }

    public void a(SideEffect sideEffect) {
        l.e(sideEffect, "effect");
        if (ZeusTransformUtils.instanceOf(sideEffect, SideEffect.g.class)) {
            this.a.a("StoppedStateHandler handle() " + sideEffect);
            this.a.b(true);
            IPlayerAudioFocusController b = this.a.getB();
            if (b != null) {
                b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getW(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            this.a.a((IPlayerAudioFocusController) ZeusTransformUtils.preCheckCast((Object) null, IPlayerAudioFocusController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.a.v();
            ITTLivePlayer j = this.a.getJ();
            if (j != null) {
                this.a.a("StoppedStateHandler release player");
                j.a((Surface) null);
                j.e();
            }
            if (this.a.getJ() == null) {
                this.a.a("StoppedStateHandler  release player failed ! cur player is null!");
                ab abVar = ab.a;
            }
            this.a.a((ITTLivePlayer) ZeusTransformUtils.preCheckCast((Object) null, ITTLivePlayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
        }
    }
}
