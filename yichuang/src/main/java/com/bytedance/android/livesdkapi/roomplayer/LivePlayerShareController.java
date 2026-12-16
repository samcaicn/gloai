package com.bytedance.android.livesdkapi.roomplayer;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$attachStateListener$2;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$sceneChangeObserver$2;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$stopAndReleaseIntercept$2;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: LivePlayerShareController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0003\u0006\u001a!\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020&J\u0006\u0010(\u001a\u00020&J-\u0010)\u001a\u00020&2#\u0010*\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020&0+H\u0002J\u0010\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u0010H\u0002J\u0010\u00101\u001a\u00020&2\u0006\u00102\u001a\u000203H\u0002J-\u00104\u001a\u00020&2%\b\u0002\u00105\u001a\u001f\u0012\u0013\u0012\u001106¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020&\u0018\u00010+J\u0012\u00108\u001a\u0004\u0018\u00010\u00132\u0006\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u0004\u0018\u00010:R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\n\u001a\u0004\b\"\u0010#¨\u0006<"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController;", "Landroidx/lifecycle/LifecycleObserver;", "livePlayerView", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerView;", "(Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerView;)V", "attachStateListener", "com/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController$attachStateListener$2$1", "getAttachStateListener", "()Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController$attachStateListener$2$1;", "attachStateListener$delegate", "Lkotlin/Lazy;", "delayStopOrReleaseDisposable", "Lio/reactivex/disposables/Disposable;", "getLivePlayerView", "()Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerView;", "modularizationV2Enable", "", "noNeedInterceptStopOrRelease", "preSceneLastRenderFrameBitmap", "Landroid/graphics/Bitmap;", "getPreSceneLastRenderFrameBitmap", "()Landroid/graphics/Bitmap;", "setPreSceneLastRenderFrameBitmap", "(Landroid/graphics/Bitmap;)V", "release", "sceneChangeObserver", "com/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController$sceneChangeObserver$2$1", "getSceneChangeObserver", "()Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController$sceneChangeObserver$2$1;", "sceneChangeObserver$delegate", "shareConfig", "Lcom/bytedance/android/livesdkapi/model/PlayerShareConfig;", "stopAndReleaseIntercept", "com/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController$stopAndReleaseIntercept$2$1", "getStopAndReleaseIntercept", "()Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerShareController$stopAndReleaseIntercept$2$1;", "stopAndReleaseIntercept$delegate", "cancelRunningDelayStopOrRelease", "", "directRunningDelayStopOrRelease", "disableDelayStopOrRelease", "grabBitmapAsync", "callback", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "bitmap", "innerInterceptStopOrRelease", "isRelease", AppConstants.API_HOST_LOG_PREFIX, "msg", "", "resumePlay", "eventListener", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "saveCurRenderBitmap", "renderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "usePreSceneTextureRenderView", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerShareController implements LifecycleObserver {
    private final g attachStateListener$delegate;
    private Disposable delayStopOrReleaseDisposable;
    private final LivePlayerView livePlayerView;
    private final boolean modularizationV2Enable;
    private boolean noNeedInterceptStopOrRelease;
    private Bitmap preSceneLastRenderFrameBitmap;
    private boolean release;
    private final g sceneChangeObserver$delegate;
    private final PlayerShareConfig shareConfig;
    private final g stopAndReleaseIntercept$delegate;

    private final LivePlayerShareController$attachStateListener$2.AnonymousClass1 getAttachStateListener() {
        return (LivePlayerShareController$attachStateListener$2.AnonymousClass1) ZeusTransformUtils.preCheckCast(this.attachStateListener$delegate.a(), LivePlayerShareController$attachStateListener$2.AnonymousClass1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LivePlayerShareController$sceneChangeObserver$2.AnonymousClass1 getSceneChangeObserver() {
        return (LivePlayerShareController$sceneChangeObserver$2.AnonymousClass1) ZeusTransformUtils.preCheckCast(this.sceneChangeObserver$delegate.a(), LivePlayerShareController$sceneChangeObserver$2.AnonymousClass1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final LivePlayerShareController$stopAndReleaseIntercept$2.AnonymousClass1 getStopAndReleaseIntercept() {
        return (LivePlayerShareController$stopAndReleaseIntercept$2.AnonymousClass1) ZeusTransformUtils.preCheckCast(this.stopAndReleaseIntercept$delegate.a(), LivePlayerShareController$stopAndReleaseIntercept$2.AnonymousClass1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public LivePlayerShareController(LivePlayerView livePlayerView) {
        PlayerShareConfig playerShareConfig;
        PlayerModularizationConfig playerModularizationConfig;
        l.e(livePlayerView, "livePlayerView");
        this.livePlayerView = livePlayerView;
        ILivePlayerHostService hostService = livePlayerView.getLivePlayerService().hostService();
        boolean z = (hostService == null || (playerModularizationConfig = (PlayerModularizationConfig) ZeusTransformUtils.preCheckCast(hostService.getConfig(PlayerModularizationConfig.class), PlayerModularizationConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || !playerModularizationConfig.getEnableV2()) ? false : true;
        this.modularizationV2Enable = z;
        ILivePlayerHostService hostService2 = livePlayerView.getLivePlayerService().hostService();
        this.shareConfig = (hostService2 == null || (playerShareConfig = (PlayerShareConfig) ZeusTransformUtils.preCheckCast(hostService2.getConfig(PlayerShareConfig.class), PlayerShareConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? new PlayerShareConfig(false, 0, null, 0L, false, null, null, false, null, false, false, 2047, null) : playerShareConfig;
        this.stopAndReleaseIntercept$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(new LivePlayerShareController$stopAndReleaseIntercept$2(this), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.sceneChangeObserver$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(new LivePlayerShareController$sceneChangeObserver$2(this), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.attachStateListener$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(new LivePlayerShareController$attachStateListener$2(this), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (z) {
            PlayerShareConfig playerShareConfig2 = (PlayerShareConfig) ZeusTransformUtils.preCheckCast(LivePlayer.playerService().getConfig(PlayerShareConfig.class), PlayerShareConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            List<String> disableDelayStopOrReleaseScenes = playerShareConfig2 != null ? playerShareConfig2.getDisableDelayStopOrReleaseScenes() : null;
            if (!livePlayerView.getConfig().getShareToOther() || disableDelayStopOrReleaseScenes == null || disableDelayStopOrReleaseScenes.contains(livePlayerView.getConfig().getScene().toString())) {
                return;
            }
            livePlayerView.getClient().addSharePlayerController((ILivePlayerClient.ISharePlayerController) ZeusTransformUtils.preCheckCast(getStopAndReleaseIntercept(), ILivePlayerClient.ISharePlayerController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            livePlayerView.getClient().getEventHub().getSceneChange().observeForever((Observer) ZeusTransformUtils.preCheckCast(getSceneChangeObserver(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            livePlayerView.addOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(getAttachStateListener(), View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public final LivePlayerView getLivePlayerView() {
        return this.livePlayerView;
    }

    public final Bitmap getPreSceneLastRenderFrameBitmap() {
        return this.preSceneLastRenderFrameBitmap;
    }

    public final void setPreSceneLastRenderFrameBitmap(Bitmap bitmap) {
        this.preSceneLastRenderFrameBitmap = bitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean innerInterceptStopOrRelease(final boolean isRelease) {
        if (this.delayStopOrReleaseDisposable != null) {
            return true;
        }
        this.release = isRelease;
        final ILivePlayerClient client = this.livePlayerView.getClient();
        StringBuilder sb = new StringBuilder();
        sb.append("delay ");
        sb.append(isRelease ? "release" : "stop");
        sb.append(' ');
        log(sb.toString());
        PlayerShareConfig playerShareConfig = this.shareConfig;
        long longValue = (playerShareConfig != null ? Long.valueOf(playerShareConfig.getDelayStopOrReleaseInterval()) : null).longValue();
        this.noNeedInterceptStopOrRelease = false;
        this.delayStopOrReleaseDisposable = Observable.timer(longValue, TimeUnit.MICROSECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally((Action) ZeusTransformUtils.preCheckCast(new Action() { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$innerInterceptStopOrRelease$1
            public final void run() {
                LivePlayerShareController livePlayerShareController = LivePlayerShareController.this;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("finish delay ");
                sb2.append(isRelease ? "release" : "stop");
                sb2.append(" operation");
                livePlayerShareController.log(sb2.toString());
                LivePlayerShareController.this.delayStopOrReleaseDisposable = (Disposable) ZeusTransformUtils.wrapperContextForParams((Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }, Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>(this, client, isRelease) { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$innerInterceptStopOrRelease$2
            final /* synthetic */ boolean $isRelease;
            final /* synthetic */ ILivePlayerClient $sharedClient;
            final /* synthetic */ LivePlayerShareController this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(client, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.$sharedClient = iLivePlayerClient;
                this.$isRelease = isRelease;
            }

            public /* synthetic */ void accept(Object obj) {
                accept((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final void accept(Long l) {
                if (l.a(this.$sharedClient.context().getUseScene(), this.this$0.getLivePlayerView().getConfig().getScene())) {
                    this.this$0.noNeedInterceptStopOrRelease = true;
                    if (this.$isRelease) {
                        this.$sharedClient.release();
                        return;
                    } else {
                        this.$sharedClient.stop();
                        return;
                    }
                }
                LivePlayerShareController livePlayerShareController = this.this$0;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("find player shared! cancel ");
                sb2.append(this.$isRelease ? "release" : "stop");
                livePlayerShareController.log(sb2.toString());
            }
        }, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Throwable>() { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$innerInterceptStopOrRelease$3
            public /* synthetic */ void accept(Object obj) {
                accept((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final void accept(Throwable th) {
                th.printStackTrace();
            }
        }, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        return true;
    }

    public final IRenderView usePreSceneTextureRenderView() {
        IRenderView renderView;
        ILivePlayerClient client = this.livePlayerView.getClient();
        if (ZeusTransformUtils.instanceOf(client.getRenderView(), SurfaceRenderView.class) || (renderView = client.getRenderView()) == null) {
            return null;
        }
        this.preSceneLastRenderFrameBitmap = saveCurRenderBitmap(renderView);
        if (this.livePlayerView.getConfig().getRenderViewType() == IRenderView.RenderViewType.SURFACE_VIEW) {
            return null;
        }
        ViewParent parent = renderView.getParent();
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent, ViewGroup.class) ? parent : null, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (viewGroup != null) {
            viewGroup.removeView(renderView.getSelfView());
            this.livePlayerView.getConfig().setReusePreSceneTextureRenderView(false);
        }
        return renderView;
    }

    private final Bitmap saveCurRenderBitmap(IRenderView renderView) {
        Bitmap createBitmap;
        IRenderView iRenderView = (IRenderView) ZeusTransformUtils.wrapperContextForParams(renderView, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(iRenderView, TextureRenderView.class)) {
            int width = ((TextureRenderView) ZeusTransformUtils.preCheckCast(iRenderView, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getWidth();
            int height = ((TextureRenderView) ZeusTransformUtils.preCheckCast(iRenderView, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getHeight();
            if (width > 0 && height > 0 && ((TextureRenderView) ZeusTransformUtils.preCheckCast(iRenderView, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isAvailable()) {
                View selfView = ((TextureRenderView) ZeusTransformUtils.preCheckCast(iRenderView, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSelfView();
                l.c(selfView, "renderView.selfView");
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(selfView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && Build.VERSION.SDK_INT > 17) {
                    View selfView2 = ((TextureRenderView) ZeusTransformUtils.preCheckCast(iRenderView, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSelfView();
                    l.c(selfView2, "renderView.selfView");
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(selfView2.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.c(context, "renderView.selfView.context");
                    Resources resources = ZeusTransformUtils.getResources(context, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    l.c(resources, "renderView.selfView.context.resources");
                    createBitmap = Bitmap.createBitmap(resources.getDisplayMetrics(), width, height, Bitmap.Config.RGB_565);
                } else {
                    createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
                }
                this.preSceneLastRenderFrameBitmap = createBitmap;
            }
            return ((TextureRenderView) ZeusTransformUtils.preCheckCast(iRenderView, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBitmap(this.preSceneLastRenderFrameBitmap);
        }
        return this.livePlayerView.getClient().getBitmap();
    }

    public static /* synthetic */ void resumePlay$default(LivePlayerShareController livePlayerShareController, Function1 function1, int i, Object obj) {
        Function1<? super LifecycleOwner, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 1) != 0) {
            function12 = (Function1) ZeusTransformUtils.preCheckCast((Object) null, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        livePlayerShareController.resumePlay(function12);
    }

    public final void resumePlay(Function1<? super LifecycleOwner, ab> eventListener) {
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(eventListener, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.modularizationV2Enable) {
            ILivePlayerClient client = this.livePlayerView.getClient();
            if (client.context().isSharedClient()) {
                IRenderView renderView = client.getRenderView();
                if (l.a(renderView, this.livePlayerView.getRenderView())) {
                    View selfView = renderView.getSelfView();
                    if (selfView != null) {
                        if (!(!l.a(selfView.getParent(), this.livePlayerView))) {
                            selfView = null;
                        }
                        if (selfView != null) {
                            ViewParent parent = selfView.getParent();
                            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent, ViewGroup.class) ? parent : null, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (viewGroup != null) {
                                viewGroup.removeView(selfView);
                            }
                            this.livePlayerView.addView(selfView);
                            log("restore render view to " + this.livePlayerView.getConfig().getScene());
                        }
                    }
                } else {
                    View selfView2 = this.livePlayerView.getRenderView().getSelfView();
                    if (selfView2 != null) {
                        if (!(!l.a(selfView2.getParent(), this.livePlayerView))) {
                            selfView2 = null;
                        }
                        if (selfView2 != null) {
                            ViewParent parent2 = selfView2.getParent();
                            ViewGroup viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(parent2, ViewGroup.class) ? parent2 : null, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(selfView2);
                            }
                            this.livePlayerView.addView(selfView2);
                        }
                    }
                    client.bindRenderView(this.livePlayerView.getRenderView());
                    log(this.livePlayerView.getConfig().getScene() + " rebind render view");
                }
                client.context().setUseScene(this.livePlayerView.getConfig().getScene());
                if (function1 != null) {
                }
                client.notifyEventForSharePlayer(function1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String msg) {
        IPlayerLogger livePlayerOuterLogger = this.livePlayerView.getClient().getLivePlayerOuterLogger();
        if (livePlayerOuterLogger != null) {
            ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(livePlayerOuterLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "[live_player_view@" + this.livePlayerView.hashCode() + "][" + this.livePlayerView.getConfig().getScene() + "] " + msg, null, false, 6, null);
        }
    }

    private final void grabBitmapAsync(Function1<? super Bitmap, ab> callback) {
        final Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(callback, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IRenderView renderView = this.livePlayerView.getRenderView();
        if (ZeusTransformUtils.instanceOf(renderView, SurfaceView.class) && Build.VERSION.SDK_INT >= 24) {
            SurfaceView surfaceView = (SurfaceView) ZeusTransformUtils.preCheckCast(renderView, SurfaceView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SurfaceHolder holder = surfaceView.getHolder();
            if (holder != null && holder.getSurface() != null) {
                Surface surface = holder.getSurface();
                l.c(surface, "surfaceHolder.surface");
                if (surface.isValid()) {
                    int width = surfaceView.getWidth();
                    int height = surfaceView.getHeight();
                    if (width <= 0 || height <= 0) {
                        return;
                    }
                    final Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.RGB_565);
                    PixelCopy.request(holder.getSurface(), createBitmap, (PixelCopy.OnPixelCopyFinishedListener) ZeusTransformUtils.preCheckCast(new PixelCopy.OnPixelCopyFinishedListener(function1, createBitmap) { // from class: com.bytedance.android.livesdkapi.roomplayer.LivePlayerShareController$grabBitmapAsync$1
                        final /* synthetic */ Bitmap $bitmap;
                        final /* synthetic */ Function1 $callback;

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.$callback = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            this.$bitmap = createBitmap;
                        }

                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i) {
                            this.$callback.invoke(this.$bitmap);
                        }
                    }, PixelCopy.OnPixelCopyFinishedListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new Handler(Looper.getMainLooper()));
                    return;
                }
            }
            function1.invoke((Object) null);
            return;
        }
        if (!ZeusTransformUtils.instanceOf(renderView, TextureView.class)) {
            renderView = null;
        }
        TextureView textureView = (TextureView) ZeusTransformUtils.preCheckCast(renderView, TextureView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        function1.invoke(textureView != null ? textureView.getBitmap() : null);
    }

    public final void disableDelayStopOrRelease() {
        Lifecycle lifecycle;
        if (this.modularizationV2Enable) {
            ILivePlayerClient client = this.livePlayerView.getClient();
            client.removeSharePlayerController((ILivePlayerClient.ISharePlayerController) ZeusTransformUtils.preCheckCast(getStopAndReleaseIntercept(), ILivePlayerClient.ISharePlayerController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            client.getEventHub().getSceneChange().removeObserver((Observer) ZeusTransformUtils.preCheckCast(getSceneChangeObserver(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.livePlayerView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!ZeusTransformUtils.instanceOf(context, LifecycleOwner.class)) {
                context = null;
            }
            LifecycleOwner lifecycleOwner = (LifecycleOwner) ZeusTransformUtils.preCheckCast(context, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver((LifecycleObserver) ZeusTransformUtils.preCheckCast(this, LifecycleObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            IPlayerLogger livePlayerOuterLogger = client.getLivePlayerOuterLogger();
            if (livePlayerOuterLogger != null) {
                ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(livePlayerOuterLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "disableDelayStopOrRelease : " + this.livePlayerView.getConfig().getScene(), null, false, 6, null);
            }
        }
    }

    public final void cancelRunningDelayStopOrRelease() {
        Disposable disposable;
        if (!this.modularizationV2Enable || (disposable = this.delayStopOrReleaseDisposable) == null || disposable == null || disposable.isDisposed()) {
            return;
        }
        log("cancelRunningDelayStopOrRelease");
        Disposable disposable2 = this.delayStopOrReleaseDisposable;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void directRunningDelayStopOrRelease() {
        Disposable disposable = this.delayStopOrReleaseDisposable;
        if (disposable == null || disposable == null || disposable.isDisposed()) {
            return;
        }
        if (l.a(this.livePlayerView.getClient().context().getUseScene(), this.livePlayerView.getConfig().getScene())) {
            log("directRunningDelayStopOrRelease()");
            this.noNeedInterceptStopOrRelease = true;
            if (this.release) {
                this.livePlayerView.getClient().release();
            } else {
                this.livePlayerView.getClient().stop();
            }
            Disposable disposable2 = this.delayStopOrReleaseDisposable;
            if (disposable2 != null) {
                disposable2.dispose();
                return;
            }
            return;
        }
        log("directRunStopOrRelease run failed!");
    }
}
