package com.bytedance.android.livesdkapi.view;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdkapi.model.PlayerExtraViewConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: LivePlayerExtraView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001+B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010!\u001a\u00020\"2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\b\u0010#\u001a\u0004\u0018\u00010$J\u000e\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020$J\u000e\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView;", "", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livesdkapi/model/PlayerExtraViewConfig;", "renderView", "Landroid/view/View;", "(Lcom/bytedance/android/livesdkapi/model/PlayerExtraViewConfig;Landroid/view/View;)V", "getConfig", "()Lcom/bytedance/android/livesdkapi/model/PlayerExtraViewConfig;", "listener", "Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView$Listener;", "getListener", "()Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView$Listener;", "setListener", "(Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView$Listener;)V", "logger", "Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerLogger;", "getLogger", "()Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerLogger;", "setLogger", "(Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerLogger;)V", "mainRenderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "getMainRenderView", "()Lcom/bytedance/android/livesdkapi/view/IRenderView;", "setMainRenderView", "(Lcom/bytedance/android/livesdkapi/view/IRenderView;)V", "mainRenderViewLayoutListener", "Lcom/bytedance/android/livesdkapi/view/IRenderView$LayoutListener;", "getMainRenderViewLayoutListener", "()Lcom/bytedance/android/livesdkapi/view/IRenderView$LayoutListener;", "mainRenderViewLayoutListener$delegate", "Lkotlin/Lazy;", "bindToMainRenderView", "", "getLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "setLayoutParams", Api.COL_PARAM, "setVisibility", "visibility", "", "unBindToMainRenderView", "Listener", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerExtraView {
    private final PlayerExtraViewConfig config;
    private Listener listener;
    private IPlayerLogger logger;
    private IRenderView mainRenderView;
    private final g mainRenderViewLayoutListener$delegate;
    private final View renderView;

    /* compiled from: LivePlayerExtraView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView$Listener;", "", "onAvailable", "", "onCreate", "onDestroyed", "onUnavailable", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface Listener {
        void onAvailable();

        void onCreate();

        void onDestroyed();

        void onUnavailable();
    }

    public final IRenderView.LayoutListener getMainRenderViewLayoutListener() {
        return (IRenderView.LayoutListener) ZeusTransformUtils.preCheckCast(this.mainRenderViewLayoutListener$delegate.a(), IRenderView.LayoutListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public LivePlayerExtraView(PlayerExtraViewConfig playerExtraViewConfig, View view) {
        l.e(playerExtraViewConfig, MetadataParser.ParserState.START_CONFIG);
        this.config = playerExtraViewConfig;
        this.renderView = view;
        this.mainRenderViewLayoutListener$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(new LivePlayerExtraView$mainRenderViewLayoutListener$2(this), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public /* synthetic */ LivePlayerExtraView(PlayerExtraViewConfig playerExtraViewConfig, View view, int i, kotlin.jvm.internal.g gVar) {
        this(playerExtraViewConfig, (i & 2) != 0 ? (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : view);
    }

    public final PlayerExtraViewConfig getConfig() {
        return this.config;
    }

    public final Listener getListener() {
        return this.listener;
    }

    public final void setListener(Listener listener) {
        this.listener = (Listener) ZeusTransformUtils.wrapperContextForParams(listener, Listener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final IPlayerLogger getLogger() {
        return this.logger;
    }

    public final void setLogger(IPlayerLogger iPlayerLogger) {
        this.logger = (IPlayerLogger) ZeusTransformUtils.wrapperContextForParams(iPlayerLogger, IPlayerLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final IRenderView getMainRenderView() {
        return this.mainRenderView;
    }

    public final void setMainRenderView(IRenderView iRenderView) {
        this.mainRenderView = (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final ViewGroup.LayoutParams getLayoutParams() {
        View view = this.renderView;
        if (view != null) {
            return view.getLayoutParams();
        }
        return null;
    }

    public final void setLayoutParams(ViewGroup.LayoutParams params) {
        l.e(params, Api.COL_PARAM);
        if (ZeusTransformUtils.instanceOf(params, ViewGroup.MarginLayoutParams.class)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(params, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            IPlayerLogger iPlayerLogger = this.logger;
            if (iPlayerLogger != null) {
                ILivePlayerSpmLogger.DefaultImpls.logPlayerClient$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(iPlayerLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "[LivePlayerExtraView]: MarginLayoutParams: (width, hight, left_margin, top_margin, right_margin, bottom_margin): (" + marginLayoutParams.width + ", " + marginLayoutParams.height + marginLayoutParams.leftMargin + ", " + marginLayoutParams.topMargin + marginLayoutParams.rightMargin + ", " + marginLayoutParams.bottomMargin + ')', null, false, null, 14, null);
            }
        } else {
            IPlayerLogger iPlayerLogger2 = this.logger;
            if (iPlayerLogger2 != null) {
                ILivePlayerSpmLogger.DefaultImpls.logPlayerClient$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(iPlayerLogger2, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "[LivePlayerExtraView]: MarginLayoutParams: (width, hight): (" + params.width + ", " + params.height + ')', null, false, null, 14, null);
            }
        }
        View view = this.renderView;
        if (view != null) {
            view.setLayoutParams(params);
        }
    }

    public final void setVisibility(int visibility) {
        IPlayerLogger iPlayerLogger = this.logger;
        if (iPlayerLogger != null) {
            ILivePlayerSpmLogger.DefaultImpls.logPlayerClient$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(iPlayerLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "[LivePlayerExtraView]: setVisibility: " + visibility, null, false, null, 14, null);
        }
        View view = this.renderView;
        if (view != null) {
            view.setVisibility(visibility);
        }
    }

    public final void bindToMainRenderView(IRenderView mainRenderView) {
        IRenderView iRenderView = (IRenderView) ZeusTransformUtils.wrapperContextForParams(mainRenderView, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mainRenderView = iRenderView;
        if (ZeusTransformUtils.instanceOf(iRenderView, SurfaceRenderView.class)) {
            IRenderView iRenderView2 = this.mainRenderView;
            SurfaceRenderView surfaceRenderView = (SurfaceRenderView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(iRenderView2, SurfaceRenderView.class) ? iRenderView2 : null, SurfaceRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (surfaceRenderView != null) {
                surfaceRenderView.addRenderViewLayoutListener(getMainRenderViewLayoutListener());
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(iRenderView, TextureRenderView.class)) {
            IRenderView iRenderView3 = this.mainRenderView;
            TextureRenderView textureRenderView = (TextureRenderView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(iRenderView3, TextureRenderView.class) ? iRenderView3 : null, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (textureRenderView != null) {
                textureRenderView.addRenderViewLayoutListener(getMainRenderViewLayoutListener());
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(iRenderView, KeepSurfaceTextureRenderView.class)) {
            IRenderView iRenderView4 = this.mainRenderView;
            KeepSurfaceTextureRenderView keepSurfaceTextureRenderView = (KeepSurfaceTextureRenderView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(iRenderView4, KeepSurfaceTextureRenderView.class) ? iRenderView4 : null, KeepSurfaceTextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (keepSurfaceTextureRenderView != null) {
                keepSurfaceTextureRenderView.addRenderViewLayoutListener(getMainRenderViewLayoutListener());
            }
        }
    }

    public final void unBindToMainRenderView() {
        IRenderView iRenderView = this.mainRenderView;
        if (ZeusTransformUtils.instanceOf(iRenderView, SurfaceRenderView.class)) {
            IRenderView iRenderView2 = this.mainRenderView;
            if (!ZeusTransformUtils.instanceOf(iRenderView2, SurfaceRenderView.class)) {
                iRenderView2 = null;
            }
            SurfaceRenderView surfaceRenderView = (SurfaceRenderView) ZeusTransformUtils.preCheckCast(iRenderView2, SurfaceRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (surfaceRenderView != null) {
                surfaceRenderView.removeRenderViewLayoutListener(getMainRenderViewLayoutListener());
            }
        } else if (ZeusTransformUtils.instanceOf(iRenderView, TextureRenderView.class)) {
            IRenderView iRenderView3 = this.mainRenderView;
            if (!ZeusTransformUtils.instanceOf(iRenderView3, TextureRenderView.class)) {
                iRenderView3 = null;
            }
            TextureRenderView textureRenderView = (TextureRenderView) ZeusTransformUtils.preCheckCast(iRenderView3, TextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (textureRenderView != null) {
                textureRenderView.removeRenderViewLayoutListener(getMainRenderViewLayoutListener());
            }
        } else if (ZeusTransformUtils.instanceOf(iRenderView, KeepSurfaceTextureRenderView.class)) {
            IRenderView iRenderView4 = this.mainRenderView;
            if (!ZeusTransformUtils.instanceOf(iRenderView4, KeepSurfaceTextureRenderView.class)) {
                iRenderView4 = null;
            }
            KeepSurfaceTextureRenderView keepSurfaceTextureRenderView = (KeepSurfaceTextureRenderView) ZeusTransformUtils.preCheckCast(iRenderView4, KeepSurfaceTextureRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (keepSurfaceTextureRenderView != null) {
                keepSurfaceTextureRenderView.removeRenderViewLayoutListener(getMainRenderViewLayoutListener());
            }
        }
        this.mainRenderView = (IRenderView) ZeusTransformUtils.preCheckCast((Object) null, IRenderView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
