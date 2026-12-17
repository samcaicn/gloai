package com.bytedance.android.livesdk.player;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.livesdk.player.api.IPlayerAudioFocusController;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdkapi.model.PlayerExtraViewConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.LivePlayerExtraView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: LivePlayerContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\t\u0010\u0093\u0001\u001a\u00020VH\u0016J\u0011\u0010\u0094\u0001\u001a\u00030\u0095\u00012\u0007\u0010\u0096\u0001\u001a\u00020eJ\b\u0010\u0097\u0001\u001a\u00030\u0095\u0001R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00100\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000107X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010<\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010A\u001a\u0004\u0018\u00010BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001c\u0010G\u001a\u0004\u0018\u00010HX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001c\u0010M\u001a\u0004\u0018\u00010NX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001a\u0010S\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010%\"\u0004\bT\u0010'R\u0011\u0010U\u001a\u00020V¢\u0006\b\n\u0000\u001a\u0004\bW\u0010XR\u001c\u0010Y\u001a\u0004\u0018\u00010ZX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u001d\u0010c\u001a\u000e\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020e0d¢\u0006\b\n\u0000\u001a\u0004\bf\u0010gR\u001c\u0010h\u001a\u0004\u0018\u00010iX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\u001c\u0010r\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bw\u0010t\"\u0004\bx\u0010vR\u001a\u0010y\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010%\"\u0004\b{\u0010'R\u001e\u0010|\u001a\u0004\u0018\u00010}X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001d\u0010\u0082\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010%\"\u0005\b\u0084\u0001\u0010'R\u001f\u0010\u0085\u0001\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u00103\"\u0005\b\u0087\u0001\u00105R\u001f\u0010\u0088\u0001\u001a\u0004\u0018\u000107X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u00109\"\u0005\b\u008a\u0001\u0010;R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u0010>\"\u0005\b\u008c\u0001\u0010@R\u001d\u0010\u008d\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008e\u0001\u0010%\"\u0005\b\u008f\u0001\u0010'R\u001d\u0010\u0090\u0001\u001a\u00020#X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010%\"\u0005\b\u0092\u0001\u0010'¨\u0006\u0098\u0001"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerContext;", "Landroidx/lifecycle/LifecycleOwner;", "context", "Landroid/content/Context;", "playerBuilder", "Lcom/bytedance/android/livesdk/player/LivePlayerBuilder;", "surfaceTexture", "Landroid/graphics/SurfaceTexture;", "playerTextureSurface", "Landroid/view/Surface;", "liveRequest", "Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest;", "audioFocusController", "Lcom/bytedance/android/livesdk/player/api/IPlayerAudioFocusController;", "eventHub", "Lcom/bytedance/android/livesdk/player/PlayerEventHub;", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "(Landroid/content/Context;Lcom/bytedance/android/livesdk/player/LivePlayerBuilder;Landroid/graphics/SurfaceTexture;Landroid/view/Surface;Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest;Lcom/bytedance/android/livesdk/player/api/IPlayerAudioFocusController;Lcom/bytedance/android/livesdk/player/PlayerEventHub;Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;)V", "audioAddr", "", "getAudioAddr", "()Ljava/lang/Long;", "setAudioAddr", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getAudioFocusController", "()Lcom/bytedance/android/livesdk/player/api/IPlayerAudioFocusController;", "setAudioFocusController", "(Lcom/bytedance/android/livesdk/player/api/IPlayerAudioFocusController;)V", "getClient", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "getContext", "()Landroid/content/Context;", "enableBackgroundStop", "", "getEnableBackgroundStop", "()Z", "setEnableBackgroundStop", "(Z)V", "getEventHub", "()Lcom/bytedance/android/livesdk/player/PlayerEventHub;", "extraRenderView", "Landroid/view/View;", "getExtraRenderView", "()Landroid/view/View;", "setExtraRenderView", "(Landroid/view/View;)V", "extraSurfaceCallback", "Landroid/view/SurfaceHolder$Callback;", "getExtraSurfaceCallback", "()Landroid/view/SurfaceHolder$Callback;", "setExtraSurfaceCallback", "(Landroid/view/SurfaceHolder$Callback;)V", "extraSurfaceHolder", "Landroid/view/SurfaceHolder;", "getExtraSurfaceHolder", "()Landroid/view/SurfaceHolder;", "setExtraSurfaceHolder", "(Landroid/view/SurfaceHolder;)V", "extraSurfaceTexture", "getExtraSurfaceTexture", "()Landroid/graphics/SurfaceTexture;", "setExtraSurfaceTexture", "(Landroid/graphics/SurfaceTexture;)V", "extraView", "Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView;", "getExtraView", "()Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView;", "setExtraView", "(Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView;)V", "extraViewConfig", "Lcom/bytedance/android/livesdkapi/model/PlayerExtraViewConfig;", "getExtraViewConfig", "()Lcom/bytedance/android/livesdkapi/model/PlayerExtraViewConfig;", "setExtraViewConfig", "(Lcom/bytedance/android/livesdkapi/model/PlayerExtraViewConfig;)V", "extraViewListener", "Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView$Listener;", "getExtraViewListener", "()Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView$Listener;", "setExtraViewListener", "(Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView$Listener;)V", "isBlur", "setBlur", "lifecycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "getLifecycleRegistry", "()Landroid/arch/lifecycle/LifecycleRegistry;", "livePlayer", "Lcom/bytedance/android/livesdk/player/api/ITTLivePlayer;", "getLivePlayer", "()Lcom/bytedance/android/livesdk/player/api/ITTLivePlayer;", "setLivePlayer", "(Lcom/bytedance/android/livesdk/player/api/ITTLivePlayer;)V", "getLiveRequest", "()Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest;", "setLiveRequest", "(Lcom/bytedance/android/livesdkapi/roomplayer/LiveRequest;)V", "liveStreamBaseInfo", "", "", "getLiveStreamBaseInfo", "()Ljava/util/Map;", "liveStreamData", "Lcom/bytedance/android/livesdk/player/model/LiveStreamData;", "getLiveStreamData", "()Lcom/bytedance/android/livesdk/player/model/LiveStreamData;", "setLiveStreamData", "(Lcom/bytedance/android/livesdk/player/model/LiveStreamData;)V", "getPlayerBuilder", "()Lcom/bytedance/android/livesdk/player/LivePlayerBuilder;", "setPlayerBuilder", "(Lcom/bytedance/android/livesdk/player/LivePlayerBuilder;)V", "playerExtraTextureSurface", "getPlayerExtraTextureSurface", "()Landroid/view/Surface;", "setPlayerExtraTextureSurface", "(Landroid/view/Surface;)V", "getPlayerTextureSurface", "setPlayerTextureSurface", "preCreateSurfaceResult", "getPreCreateSurfaceResult", "setPreCreateSurfaceResult", "renderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "getRenderView", "()Lcom/bytedance/android/livesdkapi/view/IRenderView;", "setRenderView", "(Lcom/bytedance/android/livesdkapi/view/IRenderView;)V", "shouldDestroySurface", "getShouldDestroySurface", "setShouldDestroySurface", "surfaceCallback", "getSurfaceCallback", "setSurfaceCallback", "surfaceHolder", "getSurfaceHolder", "setSurfaceHolder", "getSurfaceTexture", "setSurfaceTexture", "useLegacyUrl", "getUseLegacyUrl", "setUseLegacyUrl", "videoSizeChangeIntercept", "getVideoSizeChangeIntercept", "setVideoSizeChangeIntercept", "getLifecycle", "logPlayerClient", "", "msg", "updateLiveStreamInfo", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerContext implements LifecycleOwner {
    private LiveRequest A;
    private IPlayerAudioFocusController B;
    private final PlayerEventHub C;
    private final ILivePlayerClient D;
    private IRenderView a;
    private LivePlayerExtraView b;
    private PlayerExtraViewConfig c;
    private LivePlayerExtraView.Listener d;
    private View e;
    private SurfaceTexture f;
    private Surface g;
    private SurfaceHolder.Callback h;
    private SurfaceHolder.Callback i;
    private ITTLivePlayer j;
    private boolean k;
    private boolean l;
    private boolean m;
    private final Map<String, String> n;
    private boolean o;
    private boolean p;
    private Long q;
    private SurfaceHolder r;
    private SurfaceHolder s;
    private LiveStreamData t;
    private boolean u;
    private final LifecycleRegistry v;
    private final Context w;
    private LivePlayerBuilder x;
    private SurfaceTexture y;
    private Surface z;

    public LivePlayerContext(Context context, LivePlayerBuilder livePlayerBuilder, SurfaceTexture surfaceTexture, Surface surface, LiveRequest liveRequest, IPlayerAudioFocusController iPlayerAudioFocusController, PlayerEventHub playerEventHub, ILivePlayerClient iLivePlayerClient) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IPlayerAudioFocusController iPlayerAudioFocusController2 = (IPlayerAudioFocusController) ZeusTransformUtils.wrapperContextForParams(iPlayerAudioFocusController, IPlayerAudioFocusController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(playerEventHub, "eventHub");
        kotlin.jvm.internal.l.e(iLivePlayerClient2, "client");
        this.w = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.x = livePlayerBuilder;
        this.y = surfaceTexture;
        this.z = surface;
        this.A = liveRequest;
        this.B = iPlayerAudioFocusController2;
        this.C = playerEventHub;
        this.D = iLivePlayerClient2;
        this.l = true;
        this.n = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LiveRequest liveRequest2 = this.A;
        this.p = liveRequest2 != null ? liveRequest2.getBlur() : false;
        LiveRequest liveRequest3 = this.A;
        this.q = liveRequest3 != null ? Long.valueOf(liveRequest3.getAudioAddr()) : null;
        this.v = new LifecycleRegistry((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public /* synthetic */ Lifecycle getLifecycle() {
        return (Lifecycle) ZeusTransformUtils.preCheckCast(u(), Lifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: getContext, reason: from getter */
    public final Context getW() {
        return this.w;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ LivePlayerContext(Context context, LivePlayerBuilder livePlayerBuilder, SurfaceTexture surfaceTexture, Surface surface, LiveRequest liveRequest, IPlayerAudioFocusController iPlayerAudioFocusController, PlayerEventHub playerEventHub, ILivePlayerClient iLivePlayerClient, int i, kotlin.jvm.internal.g gVar) {
        this(r3, (i & 2) != 0 ? (LivePlayerBuilder) ZeusTransformUtils.preCheckCast((Object) null, LivePlayerBuilder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : livePlayerBuilder, (i & 4) != 0 ? (SurfaceTexture) ZeusTransformUtils.preCheckCast((Object) null, SurfaceTexture.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : surfaceTexture, (i & 8) != 0 ? (Surface) ZeusTransformUtils.preCheckCast((Object) null, Surface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : surface, (i & 16) != 0 ? (LiveRequest) ZeusTransformUtils.preCheckCast((Object) null, LiveRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : liveRequest, (i & 32) != 0 ? (IPlayerAudioFocusController) ZeusTransformUtils.preCheckCast((Object) null, IPlayerAudioFocusController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : r0, playerEventHub, (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IPlayerAudioFocusController iPlayerAudioFocusController2 = (IPlayerAudioFocusController) ZeusTransformUtils.wrapperContextForParams(iPlayerAudioFocusController, IPlayerAudioFocusController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(LivePlayerBuilder livePlayerBuilder) {
        this.x = livePlayerBuilder;
    }

    /* renamed from: w, reason: from getter */
    public final LivePlayerBuilder getX() {
        return this.x;
    }

    public final void b(SurfaceTexture surfaceTexture) {
        this.y = surfaceTexture;
    }

    /* renamed from: x, reason: from getter */
    public final SurfaceTexture getY() {
        return this.y;
    }

    public final void b(Surface surface) {
        this.z = surface;
    }

    /* renamed from: y, reason: from getter */
    public final Surface getZ() {
        return this.z;
    }

    public final void a(LiveRequest liveRequest) {
        this.A = liveRequest;
    }

    /* renamed from: z, reason: from getter */
    public final LiveRequest getA() {
        return this.A;
    }

    /* renamed from: A, reason: from getter */
    public final IPlayerAudioFocusController getB() {
        return this.B;
    }

    public final void a(IPlayerAudioFocusController iPlayerAudioFocusController) {
        this.B = (IPlayerAudioFocusController) ZeusTransformUtils.wrapperContextForParams(iPlayerAudioFocusController, IPlayerAudioFocusController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: B, reason: from getter */
    public final PlayerEventHub getC() {
        return this.C;
    }

    /* renamed from: C, reason: from getter */
    public final ILivePlayerClient getD() {
        return this.D;
    }

    /* renamed from: a, reason: from getter */
    public final IRenderView getA() {
        return this.a;
    }

    public final void a(IRenderView iRenderView) {
        this.a = (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(LivePlayerExtraView livePlayerExtraView) {
        this.b = livePlayerExtraView;
    }

    /* renamed from: b, reason: from getter */
    public final LivePlayerExtraView getB() {
        return this.b;
    }

    public final void a(PlayerExtraViewConfig playerExtraViewConfig) {
        this.c = playerExtraViewConfig;
    }

    public final void a(LivePlayerExtraView.Listener listener) {
        this.d = (LivePlayerExtraView.Listener) ZeusTransformUtils.wrapperContextForParams(listener, LivePlayerExtraView.Listener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: c, reason: from getter */
    public final LivePlayerExtraView.Listener getD() {
        return this.d;
    }

    public final void a(View view) {
        this.e = view;
    }

    /* renamed from: d, reason: from getter */
    public final View getE() {
        return this.e;
    }

    public final void a(SurfaceTexture surfaceTexture) {
        this.f = surfaceTexture;
    }

    /* renamed from: e, reason: from getter */
    public final SurfaceTexture getF() {
        return this.f;
    }

    public final void a(Surface surface) {
        this.g = surface;
    }

    /* renamed from: f, reason: from getter */
    public final Surface getG() {
        return this.g;
    }

    public final void a(SurfaceHolder.Callback callback) {
        this.h = (SurfaceHolder.Callback) ZeusTransformUtils.wrapperContextForParams(callback, SurfaceHolder.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: g, reason: from getter */
    public final SurfaceHolder.Callback getH() {
        return this.h;
    }

    public final void b(SurfaceHolder.Callback callback) {
        this.i = (SurfaceHolder.Callback) ZeusTransformUtils.wrapperContextForParams(callback, SurfaceHolder.Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: h, reason: from getter */
    public final SurfaceHolder.Callback getI() {
        return this.i;
    }

    public final void a(ITTLivePlayer iTTLivePlayer) {
        this.j = (ITTLivePlayer) ZeusTransformUtils.wrapperContextForParams(iTTLivePlayer, ITTLivePlayer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: i, reason: from getter */
    public final ITTLivePlayer getJ() {
        return this.j;
    }

    public final void a(boolean z) {
        this.k = z;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getK() {
        return this.k;
    }

    public final void b(boolean z) {
        this.l = z;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getL() {
        return this.l;
    }

    public final void c(boolean z) {
        this.m = z;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getM() {
        return this.m;
    }

    public final Map<String, String> m() {
        return this.n;
    }

    public final void d(boolean z) {
        this.o = z;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getO() {
        return this.o;
    }

    public final void e(boolean z) {
        this.p = z;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getP() {
        return this.p;
    }

    public final void a(Long l) {
        this.q = l;
    }

    public final void a(SurfaceHolder surfaceHolder) {
        this.r = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: p, reason: from getter */
    public final SurfaceHolder getR() {
        return this.r;
    }

    public final void b(SurfaceHolder surfaceHolder) {
        this.s = (SurfaceHolder) ZeusTransformUtils.wrapperContextForParams(surfaceHolder, SurfaceHolder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: q, reason: from getter */
    public final SurfaceHolder getS() {
        return this.s;
    }

    public final void a(LiveStreamData liveStreamData) {
        this.t = liveStreamData;
    }

    /* renamed from: r, reason: from getter */
    public final LiveStreamData getT() {
        return this.t;
    }

    public final void f(boolean z) {
        this.u = z;
    }

    /* renamed from: s, reason: from getter */
    public final boolean getU() {
        return this.u;
    }

    /* renamed from: t, reason: from getter */
    public final LifecycleRegistry getV() {
        return this.v;
    }

    public LifecycleRegistry u() {
        return this.v;
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.e(str, "msg");
        IPlayerLogger logger = this.D.logger();
        if (logger != null) {
            ILivePlayerSpmLogger.DefaultImpls.logPlayerClient$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(logger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, null, false, null, 14, null);
        }
    }

    public final void v() {
        Map<String, String> p;
        ITTLivePlayer iTTLivePlayer = this.j;
        if (iTTLivePlayer == null || (p = iTTLivePlayer.p()) == null) {
            return;
        }
        this.n.putAll(p);
        Map<String, String> map = this.n;
        map.put("resolution", this.D.getCurrentResolution());
        map.put("stream_format", this.D.getStreamFormat());
        String nVar = this.D.getVideoSize().toString();
        if (nVar == null) {
            nVar = "";
        }
        map.put("video_size", nVar);
    }
}
