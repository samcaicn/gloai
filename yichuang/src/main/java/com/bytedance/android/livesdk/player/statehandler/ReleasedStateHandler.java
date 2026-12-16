package com.bytedance.android.livesdk.player.statehandler;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.livesdk.player.LivePlayerContext;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.PlayerEventHub;
import com.bytedance.android.livesdk.player.PlayerLoggerNextLiveData;
import com.bytedance.android.livesdk.player.SideEffect;
import com.bytedance.android.livesdk.player.api.IPlayerAudioFocusController;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.utils.c;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.RenderViewWrapper;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: ReleasedStateHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/player/statehandler/ReleasedStateHandler;", "Lcom/bytedance/android/livesdk/player/StateHandler;", "context", "Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "(Lcom/bytedance/android/livesdk/player/LivePlayerContext;)V", "handle", "", "effect", "Lcom/bytedance/android/livesdk/player/SideEffect;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.d.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ReleasedStateHandler {
    private LivePlayerContext a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ReleasedStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.f$a */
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
            PlayerEventHub c = ReleasedStateHandler.this.a.getC();
            c.b().a((PlayerLoggerNextLiveData<Boolean>) false, "ReleasedStateHandler handle");
            c.g().a((PlayerLoggerNextLiveData<Boolean>) false, "ReleasedStateHandler handle");
            PlayerLoggerNextLiveData<Boolean> h = c.h();
            if (!(!l.a((Boolean) ZeusTransformUtils.preCheckCast(h.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true))) {
                h = null;
            }
            if (h != null) {
                h.a((PlayerLoggerNextLiveData<Boolean>) true, "ReleasedStateHandler handle");
            }
            PlayerLoggerNextLiveData<Boolean> i = c.i();
            if (!(!l.a((Boolean) ZeusTransformUtils.preCheckCast(i.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true))) {
                i = null;
            }
            if (i != null) {
                i.a((PlayerLoggerNextLiveData<Boolean>) true, "ReleasedStateHandler handle");
            }
            ReleasedStateHandler.this.a.getC().v().a((PlayerLoggerNextLiveData<Boolean>) false, "ReleasedStateHandler handle");
            LifecycleRegistry v = ReleasedStateHandler.this.a.getV();
            LifecycleRegistry lifecycleRegistry = v.getCurrentState() != Lifecycle.State.INITIALIZED ? v : null;
            if (lifecycleRegistry != null) {
                lifecycleRegistry.markState(Lifecycle.State.DESTROYED);
            }
        }
    }

    public ReleasedStateHandler(LivePlayerContext livePlayerContext) {
        l.e(livePlayerContext, "context");
        this.a = livePlayerContext;
    }

    public void a(SideEffect sideEffect) {
        SurfaceHolder holder;
        l.e(sideEffect, "effect");
        if (ZeusTransformUtils.instanceOf(sideEffect, SideEffect.f.class)) {
            this.a.a("ReleasedStateHandler handle() " + sideEffect);
            this.a.b(true);
            IPlayerAudioFocusController b = this.a.getB();
            if (b != null) {
                b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getW(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            this.a.a((IPlayerAudioFocusController) ZeusTransformUtils.preCheckCast((Object) null, IPlayerAudioFocusController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.a.v();
            ITTLivePlayer j = this.a.getJ();
            if (j != null) {
                j.a((Surface) null);
                j.a((SurfaceHolder) null);
                j.e();
            }
            if (this.a.getJ() == null) {
                this.a.a("ReleasedStateHandler player release failed! cur not create player?");
                ab abVar = ab.a;
            }
            this.a.a((ITTLivePlayer) ZeusTransformUtils.preCheckCast((Object) null, ITTLivePlayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            IRenderView a2 = this.a.getA();
            if (!ZeusTransformUtils.instanceOf(a2, TextureRenderView.class)) {
                a2 = null;
            }
            TextureRenderView textureRenderView = (TextureRenderView) ZeusTransformUtils.preCheckCast(a2, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (textureRenderView != null) {
                textureRenderView.setSurfaceTextureListener((TextureView.SurfaceTextureListener) ZeusTransformUtils.preCheckCast((Object) null, TextureView.SurfaceTextureListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            IRenderView a3 = this.a.getA();
            if (!ZeusTransformUtils.instanceOf(a3, RenderViewWrapper.class)) {
                a3 = null;
            }
            RenderViewWrapper renderViewWrapper = (RenderViewWrapper) ZeusTransformUtils.preCheckCast(a3, RenderViewWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (renderViewWrapper != null) {
                renderViewWrapper.setSurfaceTextureListener(null);
            }
            IRenderView a4 = this.a.getA();
            if (!ZeusTransformUtils.instanceOf(a4, SurfaceRenderView.class)) {
                a4 = null;
            }
            SurfaceRenderView surfaceRenderView = (SurfaceRenderView) ZeusTransformUtils.preCheckCast(a4, SurfaceRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (surfaceRenderView != null && (holder = surfaceRenderView.getHolder()) != null) {
                holder.removeCallback(this.a.getH());
            }
            if (!((PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableV1()) {
                this.a.a((IRenderView) ZeusTransformUtils.preCheckCast((Object) null, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            Surface z = this.a.getZ();
            if (z != null) {
                z.release();
            }
            this.a.b((Surface) ZeusTransformUtils.preCheckCast((Object) null, Surface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.a.b((SurfaceTexture) ZeusTransformUtils.preCheckCast((Object) null, SurfaceTexture.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.a.a((SurfaceHolder) ZeusTransformUtils.preCheckCast((Object) null, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.a.a((SurfaceHolder.Callback) ZeusTransformUtils.preCheckCast((Object) null, SurfaceHolder.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            c.a(0L, true, false, (Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 5, null);
        }
    }
}
