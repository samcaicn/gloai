package com.bytedance.android.livesdkapi.roomplayer;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.player.api.ILivePlayerControl;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.KeepSurfaceTextureRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: LivePlayerView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001Bk\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f¢\u0006\u0002\u0010\u0011BK\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\u0016B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0002\u0010\u0019B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u001aB-\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u0018¢\u0006\u0002\u0010\u001cJ\b\u0010B\u001a\u00020CH\u0002J\b\u0010D\u001a\u00020CH\u0016J\u0006\u0010E\u001a\u00020CJ\u0010\u0010F\u001a\u0002052\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010G\u001a\u00020CH\u0016J\u0006\u0010H\u001a\u00020CJ\u0006\u0010I\u001a\u00020CJ\b\u0010J\u001a\u0004\u0018\u00010KJ\u001a\u0010L\u001a\u00020C2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010M\u001a\u00020CH\u0014J\b\u0010N\u001a\u00020CH\u0014J\u0006\u0010O\u001a\u00020CJ-\u0010P\u001a\u00020C2%\b\u0002\u0010Q\u001a\u001f\u0012\u0013\u0012\u00110S¢\u0006\f\bT\u0012\b\bU\u0012\u0004\b\b(V\u0012\u0004\u0012\u00020C\u0018\u00010RJ-\u0010W\u001a\u00020C2#\u0010X\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010K¢\u0006\f\bT\u0012\b\bU\u0012\u0004\b\b(Y\u0012\u0004\u0012\u00020C0RH\u0016J\u000e\u0010Z\u001a\u00020C2\u0006\u0010[\u001a\u00020\\J\u0006\u0010]\u001a\u00020CJ\u000e\u0010^\u001a\u00020\f2\u0006\u0010_\u001a\u00020\u001eR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u00020%X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u0010.\u001a\u00020/8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b0\u00101R$\u00106\u001a\u0002052\u0006\u00104\u001a\u000205@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010;\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u00078V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u000e\u0010@\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerView;", "Lcom/bytedance/android/livesdkapi/roomplayer/AbsLivePlayerView;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "defStyle", "", "roomId", "", "userId", "useSurface", "", "sharePlayer", "pseudoLiving", "firstShow", "reusePlayerClient", "(Landroid/content/Context;Landroid/util/AttributeSet;IJJZZZZZ)V", "clientType", "Lcom/bytedance/android/livesdkapi/roomplayer/PlayerClientType;", "clientScene", "Lcom/bytedance/android/livesdkapi/roomplayer/PlayerClientScene;", "(Landroid/content/Context;Landroid/util/AttributeSet;IJLcom/bytedance/android/livesdkapi/roomplayer/PlayerClientType;Lcom/bytedance/android/livesdkapi/roomplayer/PlayerClientScene;Z)V", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;", "(Landroid/content/Context;Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "_Config", "(Landroid/content/Context;Landroid/util/AttributeSet;ILcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;)V", "TAG", "", "TYPE_NPRMAL", "TYPE_VS_FIRST_SHOW", "VIEW_TYPE_KEEP_TEXTURE", "VIEW_TYPE_SURFACE", "VIEW_TYPE_TEXTURE", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "getClient", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "setClient", "(Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;)V", "getConfig", "()Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;", "setConfig", "(Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;)V", "livePlayerService", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerService;", "getLivePlayerService", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerService;", "livePlayerService$delegate", "Lkotlin/Lazy;", "value", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "renderView", "getRenderView", "()Lcom/bytedance/android/livesdkapi/view/IRenderView;", "setRenderView", "(Lcom/bytedance/android/livesdkapi/view/IRenderView;)V", "scaleType", "getScaleType", "()I", "setScaleType", "(I)V", "sharePlayerController", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController;", "attachRenderView", "", "attachSurfaceView", "cancelRunningDelayStopOrRelease", "createRenderView", "detachSurfaceView", "directRunningDelayStopOrRelease", "disableDelayStopOrRelease", "getPreSceneRenderBitmap", "Landroid/graphics/Bitmap;", "initXmlAttrs", "onAttachedToWindow", "onDetachedFromWindow", "release", "resumePlay", "eventListener", "Lkotlin/Function1;", "Landroidx/lifecycle/LifecycleOwner;", "Lkotlin/ParameterName;", "name", "lifecycleOwner", "saveFrame", "callback", "bitmap", "start", "request", "Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest;", "stop", "updateIdentifier", "identifier", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerView extends AbsLivePlayerView {
    private final String TAG;
    private final int TYPE_NPRMAL;
    private final int TYPE_VS_FIRST_SHOW;
    private final int VIEW_TYPE_KEEP_TEXTURE;
    private final int VIEW_TYPE_SURFACE;
    private final int VIEW_TYPE_TEXTURE;
    private ILivePlayerClient client;
    private LivePlayerConfig config;
    private final g livePlayerService$delegate;
    private IRenderView renderView;
    private LivePlayerShareController sharePlayerController;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IRenderView.RenderViewType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW.ordinal()] = 1;
            iArr[IRenderView.RenderViewType.SURFACE_VIEW.ordinal()] = 2;
        }
    }

    public final ILivePlayerService getLivePlayerService() {
        return (ILivePlayerService) ZeusTransformUtils.preCheckCast(this.livePlayerService$delegate.a(), ILivePlayerService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final LivePlayerConfig getConfig() {
        return this.config;
    }

    public final void setConfig(LivePlayerConfig livePlayerConfig) {
        l.e(livePlayerConfig, "<set-?>");
        this.config = livePlayerConfig;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public ILivePlayerClient getClient() {
        return this.client;
    }

    public void setClient(ILivePlayerClient iLivePlayerClient) {
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(iLivePlayerClient2, "<set-?>");
        this.client = iLivePlayerClient2;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public IRenderView getRenderView() {
        return this.renderView;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public void setRenderView(IRenderView iRenderView) {
        IRenderView iRenderView2 = (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(iRenderView2, "value");
        this.renderView = iRenderView2;
        getClient().bindRenderView(iRenderView2);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public int getScaleType() {
        return getRenderView().getScaleType();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public void setScaleType(int i) {
        getRenderView().setScaleType(i);
    }

    public /* synthetic */ LivePlayerView(Context context, AttributeSet attributeSet, int i, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? 0L : j, (i2 & 16) == 0 ? j2 : 0L, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? false : z2, (i2 & RoomErrorKt.ERROR_CODE_TEEN_MODE) != 0 ? false : z3, (i2 & 256) != 0 ? false : z4, (i2 & Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O) == 0 ? z5 : false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @kotlin.Deprecated(message = "兼容旧的API")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LivePlayerView(android.content.Context r18, android.util.AttributeSet r19, int r20, long r21, long r23, boolean r25, boolean r26, boolean r27, boolean r28, boolean r29) {
        /*
            r17 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = r18
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            android.content.Context r0 = (android.content.Context) r0
            java.lang.Class<android.util.AttributeSet> r2 = android.util.AttributeSet.class
            r3 = r19
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r2, r1)
            android.util.AttributeSet r1 = (android.util.AttributeSet) r1
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.e(r0, r2)
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig r2 = new com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene$Companion r3 = com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene.INSTANCE
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene r4 = r3.preview()
            java.lang.String r5 = java.lang.String.valueOf(r21)
            if (r28 == 0) goto L2c
            com.bytedance.android.livesdkapi.roomplayer.PlayerClientType r3 = com.bytedance.android.livesdkapi.roomplayer.PlayerClientType.FIRST_SHOW
            goto L2e
        L2c:
            com.bytedance.android.livesdkapi.roomplayer.PlayerClientType r3 = com.bytedance.android.livesdkapi.roomplayer.PlayerClientType.NORMAL
        L2e:
            r6 = r3
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 2040(0x7f8, float:2.859E-42)
            r16 = 0
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r3 = r17
            r4 = r20
            r3.<init>(r0, r1, r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.roomplayer.LivePlayerView.<init>(android.content.Context, android.util.AttributeSet, int, long, long, boolean, boolean, boolean, boolean, boolean):void");
    }

    public /* synthetic */ LivePlayerView(Context context, AttributeSet attributeSet, int i, long j, PlayerClientType playerClientType, PlayerClientScene playerClientScene, boolean z, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 4) != 0 ? 0 : i, j, (i2 & 16) != 0 ? PlayerClientType.NORMAL : playerClientType, (i2 & 32) != 0 ? PlayerClientScene.PREVIEW : playerClientScene, (i2 & 64) != 0 ? false : z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @kotlin.Deprecated(message = "兼容旧的API")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LivePlayerView(android.content.Context r18, android.util.AttributeSet r19, int r20, long r21, com.bytedance.android.livesdkapi.roomplayer.PlayerClientType r23, com.bytedance.android.livesdkapi.roomplayer.PlayerClientScene r24, boolean r25) {
        /*
            r17 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = r18
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            android.content.Context r0 = (android.content.Context) r0
            java.lang.Class<android.util.AttributeSet> r2 = android.util.AttributeSet.class
            r3 = r19
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r2, r1)
            android.util.AttributeSet r1 = (android.util.AttributeSet) r1
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.e(r0, r2)
            java.lang.String r2 = "clientType"
            r6 = r23
            kotlin.jvm.internal.l.e(r6, r2)
            java.lang.String r2 = "clientScene"
            r3 = r24
            kotlin.jvm.internal.l.e(r3, r2)
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig r2 = new com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene$Companion r4 = com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene.INSTANCE
            java.lang.String r3 = r24.getScene()
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene r4 = r4.scene(r3)
            java.lang.String r5 = java.lang.String.valueOf(r21)
            if (r25 == 0) goto L3e
            com.bytedance.android.livesdkapi.view.IRenderView$RenderViewType r3 = com.bytedance.android.livesdkapi.view.IRenderView.RenderViewType.SURFACE_VIEW
            goto L40
        L3e:
            com.bytedance.android.livesdkapi.view.IRenderView$RenderViewType r3 = com.bytedance.android.livesdkapi.view.IRenderView.RenderViewType.TEXTURE_VIEW
        L40:
            r11 = r3
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 1912(0x778, float:2.679E-42)
            r16 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r3 = r2
            r6 = r23
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r3 = r17
            r4 = r20
            r3.<init>(r0, r1, r4, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.roomplayer.LivePlayerView.<init>(android.content.Context, android.util.AttributeSet, int, long, com.bytedance.android.livesdkapi.roomplayer.PlayerClientType, com.bytedance.android.livesdkapi.roomplayer.PlayerClientScene, boolean):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LivePlayerView(android.content.Context r8, com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig r9) {
        /*
            r7 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            r1 = r8
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r8 = "context"
            kotlin.jvm.internal.l.e(r1, r8)
            java.lang.String r8 = "config"
            kotlin.jvm.internal.l.e(r9, r8)
            r2 = 0
            r3 = 0
            r5 = 6
            r6 = 0
            r0 = r7
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.roomplayer.LivePlayerView.<init>(android.content.Context, com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LivePlayerView(android.content.Context r20, android.util.AttributeSet r21) {
        /*
            r19 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = r20
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            r3 = r0
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            r2 = r21
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r2, r0, r1)
            r4 = r0
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.e(r3, r0)
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig r0 = new com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene$Companion r1 = com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene.INSTANCE
            java.lang.String r2 = "xml"
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerScene r6 = r1.scene(r2)
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 2046(0x7fe, float:2.867E-42)
            r18 = 0
            r5 = r0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r5 = 0
            r7 = 4
            r2 = r19
            r6 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.roomplayer.LivePlayerView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public /* synthetic */ LivePlayerView(Context context, AttributeSet attributeSet, int i, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public /* synthetic */ LivePlayerView(Context context, AttributeSet attributeSet, int i, LivePlayerConfig livePlayerConfig, int i2, kotlin.jvm.internal.g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 4) != 0 ? 0 : i, livePlayerConfig);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LivePlayerView(android.content.Context r21, android.util.AttributeSet r22, int r23, com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig r24) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdkapi.roomplayer.LivePlayerView.<init>(android.content.Context, android.util.AttributeSet, int, com.bytedance.android.livesdkapi.roomplayer.LivePlayerConfig):void");
    }

    private final void attachRenderView() {
        View selfView = getRenderView().getSelfView();
        l.c(selfView, "renderView.selfView");
        if (selfView.getId() == -1) {
            View selfView2 = getRenderView().getSelfView();
            l.c(selfView2, "renderView.selfView");
            selfView2.setId(ZeusTransformUtils.mapRes(R.id.ttlive_player_render_view, "id", "ttlive_player_render_view"));
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = this.config.getRenderViewGravity();
        addView(getRenderView().getSelfView(), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final IRenderView createRenderView(Context context) {
        IRenderView iRenderView;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int i = WhenMappings.$EnumSwitchMapping$0[this.config.getRenderViewType().ordinal()];
        if (i == 1) {
            iRenderView = (IRenderView) ZeusTransformUtils.preCheckCast(new KeepSurfaceTextureRenderView(context2), IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else if (i == 2) {
            iRenderView = (IRenderView) ZeusTransformUtils.preCheckCast(new SurfaceRenderView(context2), IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            iRenderView = (IRenderView) ZeusTransformUtils.preCheckCast(new TextureRenderView(context2), IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        iRenderView.setPlayerLogger(getClient().getLivePlayerOuterLogger());
        return iRenderView;
    }

    private final void initXmlAttrs(AttributeSet attr, Context context) {
        IRenderView.RenderViewType renderViewType;
        AttributeSet attributeSet = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attr, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (attributeSet != null) {
            try {
                TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R.styleable.LivePlayerView);
                try {
                    String string = obtainStyledAttributes.getString(ZeusTransformUtils.mapRes(R.styleable.LivePlayerView_ttlive_player_scene, "styleable", "LivePlayerView_ttlive_player_scene"));
                    if (string != null) {
                        this.config.setScene(ILivePlayerScene.INSTANCE.scene(string));
                    }
                    int i = obtainStyledAttributes.getInt(ZeusTransformUtils.mapRes(R.styleable.LivePlayerView_ttlive_player_type, "styleable", "LivePlayerView_ttlive_player_type"), this.TYPE_NPRMAL);
                    if (i == this.TYPE_NPRMAL) {
                        this.config.setType(PlayerClientType.NORMAL);
                    } else if (i == this.TYPE_VS_FIRST_SHOW) {
                        this.config.setType(PlayerClientType.FIRST_SHOW);
                    }
                    int i2 = obtainStyledAttributes.getInt(ZeusTransformUtils.mapRes(R.styleable.LivePlayerView_ttlive_player_renderview_type, "styleable", "LivePlayerView_ttlive_player_renderview_type"), this.VIEW_TYPE_TEXTURE);
                    LivePlayerConfig livePlayerConfig = this.config;
                    if (i2 == this.VIEW_TYPE_SURFACE) {
                        renderViewType = IRenderView.RenderViewType.SURFACE_VIEW;
                    } else {
                        renderViewType = i2 == this.VIEW_TYPE_KEEP_TEXTURE ? IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW : IRenderView.RenderViewType.TEXTURE_VIEW;
                    }
                    livePlayerConfig.setRenderViewType(renderViewType);
                    this.config.setShareToOther(obtainStyledAttributes.getBoolean(ZeusTransformUtils.mapRes(R.styleable.LivePlayerView_share_to_other, "styleable", "LivePlayerView_share_to_other"), false));
                    this.config.setShareFromOther(obtainStyledAttributes.getBoolean(ZeusTransformUtils.mapRes(R.styleable.LivePlayerView_share_from_other, "styleable", "LivePlayerView_share_from_other"), false));
                    obtainStyledAttributes.recycle();
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
            } catch (Exception e) {
                Log.e(this.TAG, "initXmlAttrs", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    public static /* synthetic */ void resumePlay$default(LivePlayerView livePlayerView, Function1 function1, int i, Object obj) {
        Function1<? super LifecycleOwner, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 1) != 0) {
            function12 = (Function1) ZeusTransformUtils.preCheckCast((Object) null, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        livePlayerView.resumePlay(function12);
    }

    public final void resumePlay(Function1<? super LifecycleOwner, ab> eventListener) {
        this.sharePlayerController.resumePlay((Function1) ZeusTransformUtils.wrapperContextForParams(eventListener, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void start(LiveRequest request) {
        l.e(request, "request");
        ILivePlayerControl.DefaultImpls.stream$default((ILivePlayerControl) ZeusTransformUtils.preCheckCast(getClient(), ILivePlayerControl.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), request, (Function1) null, 2, (Object) null);
    }

    public final void stop() {
        PlayerModularizationConfig playerModularizationConfig;
        ILivePlayerHostService hostService = getLivePlayerService().hostService();
        if (hostService != null && (playerModularizationConfig = (PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(hostService.getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && playerModularizationConfig.getEnableV2()) {
            if (l.a(getClient().context().getUseScene(), this.config.getScene())) {
                getClient().stop();
                return;
            }
            IPlayerLogger livePlayerOuterLogger = getClient().getLivePlayerOuterLogger();
            if (livePlayerOuterLogger != null) {
                ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(livePlayerOuterLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "scene[" + this.config.getScene() + "] != use_scene[" + getClient().context().getUseScene() + "]! stop failed!", null, false, 6, null);
                return;
            }
            return;
        }
        getClient().stop();
    }

    public final void release() {
        PlayerModularizationConfig playerModularizationConfig;
        ILivePlayerHostService hostService = getLivePlayerService().hostService();
        if (hostService != null && (playerModularizationConfig = (PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(hostService.getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && playerModularizationConfig.getEnableV2()) {
            if (l.a(getClient().context().getUseScene(), this.config.getScene())) {
                getClient().release();
                return;
            }
            IPlayerLogger livePlayerOuterLogger = getClient().getLivePlayerOuterLogger();
            if (livePlayerOuterLogger != null) {
                ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(livePlayerOuterLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "scene[" + this.config.getScene() + "] != use_scene[" + getClient().context().getUseScene() + "]! release failed!", null, false, 6, null);
                return;
            }
            return;
        }
        getClient().release();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public void detachSurfaceView() {
        if (ZeusTransformUtils.instanceOf(getRenderView(), SurfaceView.class)) {
            l.c(Resources.getSystem(), "Resources.getSystem()");
            setTranslationX(r0.getDisplayMetrics().heightPixels * 2.0f);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public void attachSurfaceView() {
        if (ZeusTransformUtils.instanceOf(getRenderView(), SurfaceView.class)) {
            setTranslationX(0.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        PlayerModularizationConfig playerModularizationConfig;
        super.onAttachedToWindow();
        ILivePlayerHostService hostService = getLivePlayerService().hostService();
        if (hostService == null || (playerModularizationConfig = (PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(hostService.getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || !playerModularizationConfig.getEnableV1()) {
            return;
        }
        getClient().bindRenderView(getRenderView());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getLivePlayerService().checkAudioMixedEvent(getClient());
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public void saveFrame(Function1<? super Bitmap, ab> callback) {
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(callback, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(function1, "callback");
        getClient().saveFrame(function1);
    }

    public final Bitmap getPreSceneRenderBitmap() {
        return this.sharePlayerController.getPreSceneLastRenderFrameBitmap();
    }

    public final boolean updateIdentifier(String identifier) {
        l.e(identifier, "identifier");
        return getLivePlayerService().updatePlayerIdentifier(getClient(), identifier);
    }

    public final void disableDelayStopOrRelease() {
        this.sharePlayerController.disableDelayStopOrRelease();
    }

    public final void cancelRunningDelayStopOrRelease() {
        this.sharePlayerController.cancelRunningDelayStopOrRelease();
    }

    public final void directRunningDelayStopOrRelease() {
        this.sharePlayerController.directRunningDelayStopOrRelease();
    }
}
