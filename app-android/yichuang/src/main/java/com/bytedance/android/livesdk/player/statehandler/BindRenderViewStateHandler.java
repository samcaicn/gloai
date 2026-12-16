package com.bytedance.android.livesdk.player.statehandler;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.LivePlayerContext;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.LivePlayerStateMachine;
import com.bytedance.android.livesdk.player.PlayerLoggerNextLiveData;
import com.bytedance.android.livesdk.player.SideEffect;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.model.PlayerSurfaceRenderConfig;
import com.bytedance.android.livesdkapi.roomplayer.IFrameCallback;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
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

/* compiled from: BindRenderViewStateHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0002\u000b\u0012\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\bH\u0002J\u0012\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u000e\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020!J\b\u0010\"\u001a\u00020\u0015H\u0002J\b\u0010#\u001a\u00020\u0015H\u0002J\b\u0010$\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/player/statehandler/BindRenderViewStateHandler;", "Lcom/bytedance/android/livesdk/player/StateHandler;", "context", "Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "stateMachine", "Lcom/bytedance/android/livesdk/player/LivePlayerStateMachine;", "(Lcom/bytedance/android/livesdk/player/LivePlayerContext;Lcom/bytedance/android/livesdk/player/LivePlayerStateMachine;)V", "postBindPreCreatedSurface", "", "postReleasePreCreatedSurface", "preCreateTextureListener", "com/bytedance/android/livesdk/player/statehandler/BindRenderViewStateHandler$preCreateTextureListener$1", "Lcom/bytedance/android/livesdk/player/statehandler/BindRenderViewStateHandler$preCreateTextureListener$1;", "preCreatedRenderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "surfaceHolderListener", "Landroid/view/SurfaceHolder$Callback;", "textureListener", "com/bytedance/android/livesdk/player/statehandler/BindRenderViewStateHandler$textureListener$1", "Lcom/bytedance/android/livesdk/player/statehandler/BindRenderViewStateHandler$textureListener$1;", "checkSurfaceHolderReady", "", "holder", "Landroid/view/SurfaceHolder;", "forceReSet", "checkTextureSurfaceReady", "texture", "Landroid/graphics/SurfaceTexture;", "handle", "effect", "Lcom/bytedance/android/livesdk/player/SideEffect;", "preCreateSurface", "activity", "Landroid/content/Context;", "releaseOtherSurfaceTexture", "releasePreCreatedSurface", "tryUsePreCreatedSurface", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.d.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BindRenderViewStateHandler {
    private IRenderView a;
    private boolean b;
    private boolean c;
    private final f d;
    private final b e;
    private final SurfaceHolder.Callback f;
    private LivePlayerContext g;
    private final LivePlayerStateMachine h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BindRenderViewStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"release", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.b$c */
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
            IRenderView iRenderView = BindRenderViewStateHandler.this.a;
            if (iRenderView != null) {
                ViewParent parent = iRenderView.getParent();
                if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                    parent = null;
                }
                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (viewGroup != null) {
                    viewGroup.removeView(iRenderView.getSelfView());
                }
                LivePlayerContext livePlayerContext = BindRenderViewStateHandler.this.g;
                StringBuilder sb = new StringBuilder();
                sb.append("releasePreCreatedSurface() release renderView : ");
                IRenderView iRenderView2 = BindRenderViewStateHandler.this.a;
                sb.append(iRenderView2 != null ? Integer.valueOf(iRenderView2.hashCode()) : null);
                livePlayerContext.a(sb.toString());
            }
            BindRenderViewStateHandler.a(BindRenderViewStateHandler.this, (IRenderView) ZeusTransformUtils.preCheckCast((Object) null, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            BindRenderViewStateHandler.this.b = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BindRenderViewStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d extends m implements Function0<ab> {
        final /* synthetic */ c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(c cVar) {
            super(0);
            this.a = cVar;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            this.a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BindRenderViewStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"useSurface", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g extends m implements Function0<ab> {
        g() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            SurfaceTexture surfaceTexture;
            BindRenderViewStateHandler.this.c = false;
            IRenderView a = BindRenderViewStateHandler.this.g.getA();
            if ((a != null ? a.getSurfaceTexture() : null) != null) {
                BindRenderViewStateHandler.this.c();
                return;
            }
            IRenderView iRenderView = BindRenderViewStateHandler.this.a;
            if (iRenderView == null || (surfaceTexture = iRenderView.getSurfaceTexture()) == null) {
                return;
            }
            BindRenderViewStateHandler.this.a(surfaceTexture);
            IRenderView a2 = BindRenderViewStateHandler.this.g.getA();
            TextureRenderView textureRenderView = (TextureRenderView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a2, TextureRenderView.class) ? a2 : null, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (textureRenderView != null) {
                if (!l.a(textureRenderView.getSurfaceTexture(), surfaceTexture)) {
                    BindRenderViewStateHandler.this.g.a("tryUsePreCreatedSurface() renderView : " + surfaceTexture.hashCode());
                    textureRenderView.setSurfaceTexture(surfaceTexture);
                }
                BindRenderViewStateHandler.this.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BindRenderViewStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h extends m implements Function0<ab> {
        final /* synthetic */ g a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(g gVar) {
            super(0);
            this.a = gVar;
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            this.a.a();
        }
    }

    public BindRenderViewStateHandler(LivePlayerContext livePlayerContext, LivePlayerStateMachine livePlayerStateMachine) {
        l.e(livePlayerContext, "context");
        l.e(livePlayerStateMachine, "stateMachine");
        this.g = livePlayerContext;
        this.h = livePlayerStateMachine;
        this.d = new f();
        this.e = new b();
        SurfaceHolder.Callback callback = (SurfaceHolder.Callback) ZeusTransformUtils.preCheckCast(new e(), SurfaceHolder.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = callback;
        this.g.a(callback);
    }

    public static final /* synthetic */ void a(BindRenderViewStateHandler bindRenderViewStateHandler, IRenderView iRenderView) {
        bindRenderViewStateHandler.a = (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: BindRenderViewStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\"\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/player/statehandler/BindRenderViewStateHandler$textureListener$1", "Landroid/view/TextureView$SurfaceTextureListener;", "onSurfaceTextureAvailable", "", "surface", "Landroid/graphics/SurfaceTexture;", "width", "", "height", "onSurfaceTextureDestroyed", "", "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements TextureView.SurfaceTextureListener {
        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        }

        f() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            LivePlayerContext livePlayerContext = BindRenderViewStateHandler.this.g;
            StringBuilder sb = new StringBuilder();
            sb.append("textureListener onSurfaceTextureDestroyed() surface : ");
            sb.append(surface != null ? Integer.valueOf(surface.hashCode()) : null);
            sb.append(" shouldDestroySurface : ");
            sb.append(BindRenderViewStateHandler.this.g.getL());
            livePlayerContext.a(sb.toString());
            ITTLivePlayer j = BindRenderViewStateHandler.this.g.getJ();
            if (j != null) {
                j.a((Surface) null);
            }
            return BindRenderViewStateHandler.this.g.getL();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
            LivePlayerContext livePlayerContext = BindRenderViewStateHandler.this.g;
            StringBuilder sb = new StringBuilder();
            sb.append("textureListener onSurfaceTextureAvailable ");
            sb.append(surface != null ? Integer.valueOf(surface.hashCode()) : null);
            livePlayerContext.a(sb.toString());
            IRenderView iRenderView = BindRenderViewStateHandler.this.a;
            if (!ZeusTransformUtils.instanceOf(iRenderView, TextureRenderView.class)) {
                iRenderView = null;
            }
            TextureRenderView textureRenderView = (TextureRenderView) ZeusTransformUtils.preCheckCast(iRenderView, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (textureRenderView != null) {
                textureRenderView.setSurfaceTextureListener((TextureView.SurfaceTextureListener) ZeusTransformUtils.preCheckCast((Object) null, TextureView.SurfaceTextureListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            BindRenderViewStateHandler.this.b = true;
            BindRenderViewStateHandler.this.c = false;
            BindRenderViewStateHandler.this.c();
            BindRenderViewStateHandler.this.a(surface);
        }
    }

    /* compiled from: BindRenderViewStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/player/statehandler/BindRenderViewStateHandler$preCreateTextureListener$1", "Landroid/view/TextureView$SurfaceTextureListener;", "onSurfaceTextureAvailable", "", "surface", "Landroid/graphics/SurfaceTexture;", "width", "", "height", "onSurfaceTextureDestroyed", "", "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements TextureView.SurfaceTextureListener {
        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            l.e(surface, "surface");
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
            l.e(surface, "surface");
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
            l.e(surface, "surface");
        }

        b() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
            l.e(surface, "surface");
            BindRenderViewStateHandler.this.g.a("preCreateTextureListener onSurfaceTextureAvailable() " + surface.hashCode() + ' ');
            BindRenderViewStateHandler bindRenderViewStateHandler = BindRenderViewStateHandler.this;
            bindRenderViewStateHandler.c = bindRenderViewStateHandler.g.getA() != null;
            BindRenderViewStateHandler.this.a(surface);
        }
    }

    /* compiled from: BindRenderViewStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/livesdk/player/statehandler/BindRenderViewStateHandler$surfaceHolderListener$1", "Landroid/view/SurfaceHolder$Callback;", "surfaceChanged", "", "holder", "Landroid/view/SurfaceHolder;", "format", "", "width", "height", "surfaceCreated", "surfaceDestroyed", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e implements SurfaceHolder.Callback {
        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
            l.e((SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(holder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "holder");
        }

        e() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder holder) {
            SurfaceHolder surfaceHolder = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(holder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.e(surfaceHolder, "holder");
            LivePlayerContext livePlayerContext = BindRenderViewStateHandler.this.g;
            StringBuilder sb = new StringBuilder();
            sb.append("SurfaceView surfaceCreated, surface : ");
            Surface surface = surfaceHolder.getSurface();
            sb.append(surface != null ? Integer.valueOf(surface.hashCode()) : null);
            livePlayerContext.a(sb.toString());
            if (ZeusTransformUtils.instanceOf(BindRenderViewStateHandler.this.g.getA(), SurfaceRenderView.class)) {
                BindRenderViewStateHandler.this.a();
                BindRenderViewStateHandler.a(BindRenderViewStateHandler.this, surfaceHolder, false, 2, null);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder holder) {
            SurfaceHolder surfaceHolder = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(holder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.e(surfaceHolder, "holder");
            LivePlayerContext livePlayerContext = BindRenderViewStateHandler.this.g;
            StringBuilder sb = new StringBuilder();
            sb.append("surfaceDestroyed , surface : ");
            Surface surface = surfaceHolder.getSurface();
            sb.append(surface != null ? Integer.valueOf(surface.hashCode()) : null);
            livePlayerContext.a(sb.toString());
            if (l.a(BindRenderViewStateHandler.this.g.getR(), surfaceHolder) && ZeusTransformUtils.instanceOf(BindRenderViewStateHandler.this.g.getA(), SurfaceRenderView.class)) {
                BindRenderViewStateHandler.this.g.a((SurfaceHolder) ZeusTransformUtils.preCheckCast((Object) null, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    public void a(SideEffect sideEffect) {
        SurfaceHolder holder;
        IRenderView renderView;
        l.e(sideEffect, "effect");
        LivePlayerContext livePlayerContext = this.g;
        StringBuilder sb = new StringBuilder();
        sb.append("BindRenderViewStateHandler handle, cur render view : ");
        ILivePlayerClient d2 = this.g.getD();
        sb.append((d2 == null || (renderView = d2.getRenderView()) == null) ? null : Integer.valueOf(renderView.hashCode()));
        livePlayerContext.a(sb.toString());
        b();
        IRenderView a2 = this.g.getA();
        a(a2 != null ? a2.getSurfaceTexture() : null);
        IRenderView a3 = this.g.getA();
        if (!ZeusTransformUtils.instanceOf(a3, TextureRenderView.class)) {
            a3 = null;
        }
        TextureRenderView textureRenderView = (TextureRenderView) ZeusTransformUtils.preCheckCast(a3, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (textureRenderView != null) {
            textureRenderView.setSurfaceTextureListener((TextureView.SurfaceTextureListener) ZeusTransformUtils.preCheckCast(this.d, TextureView.SurfaceTextureListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        IRenderView a4 = this.g.getA();
        if (!ZeusTransformUtils.instanceOf(a4, RenderViewWrapper.class)) {
            a4 = null;
        }
        RenderViewWrapper renderViewWrapper = (RenderViewWrapper) ZeusTransformUtils.preCheckCast(a4, RenderViewWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (renderViewWrapper != null) {
            renderViewWrapper.setSurfaceTextureListener((TextureView.SurfaceTextureListener) ZeusTransformUtils.preCheckCast(this.d, TextureView.SurfaceTextureListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        IRenderView a5 = this.g.getA();
        SurfaceRenderView surfaceRenderView = (SurfaceRenderView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a5, SurfaceRenderView.class) ? a5 : null, SurfaceRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (surfaceRenderView == null || (holder = surfaceRenderView.getHolder()) == null) {
            return;
        }
        holder.removeCallback(this.f);
        holder.addCallback(this.f);
        this.g.a("set surfaceholder listener " + this.f.hashCode());
        if (holder.getSurface() != null) {
            Surface surface = holder.getSurface();
            l.c(surface, "surface");
            if (surface.isValid()) {
                a();
                a(holder, ZeusTransformUtils.instanceOf(sideEffect, SideEffect.b.class));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(SurfaceTexture surfaceTexture) {
        if (surfaceTexture == null) {
            return;
        }
        boolean a2 = l.a(surfaceTexture, this.g.getY());
        State b2 = this.h.b();
        if (!ZeusTransformUtils.instanceOf(b2, State.Preparing.class)) {
            b2 = null;
        }
        State.Preparing preparing = (State.Preparing) ZeusTransformUtils.preCheckCast(b2, State.Preparing.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        boolean z = (preparing != null && preparing.getSurfaceReady()) || ZeusTransformUtils.instanceOf(this.h.b(), State.Playing.class);
        if (((PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableV2() && a2) {
            return;
        }
        if (!((PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableV2() && a2 && z) {
            return;
        }
        Surface z2 = this.g.getZ();
        if (z2 != null) {
            z2.release();
        }
        this.g.b(surfaceTexture);
        this.g.b(new Surface(surfaceTexture));
        ITTLivePlayer j = this.g.getJ();
        if (j != null) {
            j.a(this.g.getZ());
        }
        LivePlayerContext livePlayerContext = this.g;
        StringBuilder sb = new StringBuilder();
        sb.append("player use texture view surface : ");
        Surface z3 = this.g.getZ();
        sb.append(z3 != null ? Integer.valueOf(z3.hashCode()) : null);
        sb.append(",  surfaceTexture : ");
        SurfaceTexture y = this.g.getY();
        sb.append(y != null ? Integer.valueOf(y.hashCode()) : null);
        livePlayerContext.a(sb.toString());
        this.h.a((Event) ZeusTransformUtils.preCheckCast(Event.Prepare.SurfaceReady.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.g.getC().getSurfaceReady().setValue(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        this.g.a("releaseOtherSurfaceTexture");
        c();
        Surface z = this.g.getZ();
        if (z != null) {
            z.release();
        }
        SurfaceTexture y = this.g.getY();
        if (y != null) {
            y.release();
        }
        this.g.b((Surface) ZeusTransformUtils.preCheckCast((Object) null, Surface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.g.b((SurfaceTexture) ZeusTransformUtils.preCheckCast((Object) null, SurfaceTexture.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ void a(BindRenderViewStateHandler bindRenderViewStateHandler, SurfaceHolder surfaceHolder, boolean z, int i, Object obj) {
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            z = false;
        }
        bindRenderViewStateHandler.a(surfaceHolder2, z);
    }

    private final void a(SurfaceHolder surfaceHolder, boolean z) {
        Surface surface;
        ILivePlayerClient d2;
        SurfaceHolder surfaceHolder2 = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!l.a(surfaceHolder2, this.g.getR()) || z) {
            this.g.a(surfaceHolder2);
            if (((PlayerSurfaceRenderConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerSurfaceRenderConfig.class), PlayerSurfaceRenderConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableFeed() && (d2 = this.g.getD()) != null) {
                d2.setFrameCallback((IFrameCallback) ZeusTransformUtils.preCheckCast(new a(), IFrameCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            ITTLivePlayer j = this.g.getJ();
            if (j != null) {
                j.a(surfaceHolder2);
            }
            LivePlayerContext livePlayerContext = this.g;
            StringBuilder sb = new StringBuilder();
            sb.append("player use surface view surface : ");
            sb.append((surfaceHolder2 == null || (surface = surfaceHolder2.getSurface()) == null) ? null : Integer.valueOf(surface.hashCode()));
            sb.append(",  surfaceHolder : ");
            SurfaceHolder r = this.g.getR();
            sb.append(r != null ? Integer.valueOf(r.hashCode()) : null);
            livePlayerContext.a(sb.toString());
            this.h.a((Event) ZeusTransformUtils.preCheckCast(Event.Prepare.SurfaceReady.INSTANCE, Event.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.g.getC().getSurfaceReady().setValue(true);
        }
    }

    /* compiled from: BindRenderViewStateHandler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/player/statehandler/BindRenderViewStateHandler$checkSurfaceHolderReady$1", "Lcom/bytedance/android/livesdkapi/roomplayer/IFrameCallback;", "onFrame", "", "surface", "Landroid/view/Surface;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.d.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements IFrameCallback {
        a() {
        }

        @Override // com.bytedance.android.livesdkapi.roomplayer.IFrameCallback
        public void onFrame(Surface surface) {
            SurfaceHolder r = BindRenderViewStateHandler.this.g.getR();
            if (l.a(surface, r != null ? r.getSurface() : null)) {
                ILivePlayerClient d = BindRenderViewStateHandler.this.g.getD();
                if (d != null) {
                    d.setFrameCallback(null);
                }
                BindRenderViewStateHandler.this.g.getC().n().a((PlayerLoggerNextLiveData<Boolean>) true, "BindRenderViewStateHandler surfaceReady first render");
            }
        }
    }

    private final void b() {
        g gVar = new g();
        if (this.c) {
            com.bytedance.android.livesdk.player.utils.c.a(0L, true, true, (Function0) ZeusTransformUtils.preCheckCast(new h(gVar), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1, null);
        } else {
            gVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        c cVar = new c();
        if (this.b) {
            com.bytedance.android.livesdk.player.utils.c.a(0L, true, true, (Function0) ZeusTransformUtils.preCheckCast(new d(cVar), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 1, null);
        } else {
            cVar.a();
        }
    }

    public final boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(context2, "activity");
        if (!((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPreCreateSurface() || ((PlayerSurfaceRenderConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerSurfaceRenderConfig.class), PlayerSurfaceRenderConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableClick() || !ZeusTransformUtils.instanceOf(context2, Activity.class) || ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isFinishing() || ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) == null) {
            return false;
        }
        if ((Build.VERSION.SDK_INT >= 17 && ((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isDestroyed()) || this.a != null) {
            return false;
        }
        Window window = ZeusTransformUtils.getWindow((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.c(window, "activity.window");
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(window.getDecorView().findViewById(R.id.content), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TextureRenderView textureRenderView = new TextureRenderView(context2);
        textureRenderView.setSurfaceTextureListener((TextureView.SurfaceTextureListener) ZeusTransformUtils.preCheckCast(this.e, TextureView.SurfaceTextureListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        viewGroup.addView((View) ZeusTransformUtils.preCheckCast(textureRenderView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new ViewGroup.LayoutParams(1, 1));
        this.a = (IRenderView) ZeusTransformUtils.preCheckCast(textureRenderView, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.g.a("preCreateSurface renderView : " + textureRenderView.hashCode());
        return true;
    }
}
