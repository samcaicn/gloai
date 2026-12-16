package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.bytedance.geckox.exception.BytePatchException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LivePlayerConfig.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b$\u0018\u0000 52\u00020\u0001:\u00015Bu\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t¢\u0006\u0002\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0013\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\r\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010(R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010\f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010(R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010(R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;", "", "scene", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "identifier", "", "type", "Lcom/bytedance/android/livesdkapi/roomplayer/PlayerClientType;", "shareToOther", "", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "shareFromOther", "reusePreSceneTextureRenderView", "renderViewType", "Lcom/bytedance/android/livesdkapi/view/IRenderView$RenderViewType;", "autoSaveLastRenderFrame", "renderViewGravity", "", "observerLiveStatus", "(Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;Ljava/lang/String;Lcom/bytedance/android/livesdkapi/roomplayer/PlayerClientType;ZLcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;ZZLcom/bytedance/android/livesdkapi/view/IRenderView$RenderViewType;ZIZ)V", "getAutoSaveLastRenderFrame", "()Z", "getClient", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "setClient", "(Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;)V", "getIdentifier", "()Ljava/lang/String;", "setIdentifier", "(Ljava/lang/String;)V", "getObserverLiveStatus", "getRenderViewGravity", "()I", "getRenderViewType", "()Lcom/bytedance/android/livesdkapi/view/IRenderView$RenderViewType;", "setRenderViewType", "(Lcom/bytedance/android/livesdkapi/view/IRenderView$RenderViewType;)V", "getReusePreSceneTextureRenderView", "setReusePreSceneTextureRenderView", "(Z)V", "getScene", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "setScene", "(Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;)V", "getShareFromOther", "setShareFromOther", "getShareToOther", "setShareToOther", "getType", "()Lcom/bytedance/android/livesdkapi/roomplayer/PlayerClientType;", "setType", "(Lcom/bytedance/android/livesdkapi/roomplayer/PlayerClientType;)V", "Companion", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerConfig {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean autoSaveLastRenderFrame;
    private ILivePlayerClient client;
    private String identifier;
    private final boolean observerLiveStatus;
    private final int renderViewGravity;
    private IRenderView.RenderViewType renderViewType;
    private boolean reusePreSceneTextureRenderView;
    private ILivePlayerScene scene;
    private boolean shareFromOther;
    private boolean shareToOther;
    private PlayerClientType type;

    public LivePlayerConfig(ILivePlayerScene iLivePlayerScene) {
        this(iLivePlayerScene, null, null, false, null, false, false, null, false, 0, false, 2046, null);
    }

    public LivePlayerConfig(ILivePlayerScene iLivePlayerScene, String str) {
        this(iLivePlayerScene, str, null, false, null, false, false, null, false, 0, false, 2044, null);
    }

    public LivePlayerConfig(ILivePlayerScene iLivePlayerScene, String str, PlayerClientType playerClientType) {
        this(iLivePlayerScene, str, playerClientType, false, null, false, false, null, false, 0, false, 2040, null);
    }

    public LivePlayerConfig(ILivePlayerScene iLivePlayerScene, String str, PlayerClientType playerClientType, boolean z) {
        this(iLivePlayerScene, str, playerClientType, z, null, false, false, null, false, 0, false, 2032, null);
    }

    public LivePlayerConfig(ILivePlayerScene iLivePlayerScene, String str, PlayerClientType playerClientType, boolean z, ILivePlayerClient iLivePlayerClient) {
        this(iLivePlayerScene, str, playerClientType, z, (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, false, null, false, 0, false, 2016, null);
    }

    public LivePlayerConfig(ILivePlayerScene iLivePlayerScene, String str, PlayerClientType playerClientType, boolean z, ILivePlayerClient iLivePlayerClient, boolean z2) {
        this(iLivePlayerScene, str, playerClientType, z, (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z2, false, null, false, 0, false, 1984, null);
    }

    public LivePlayerConfig(ILivePlayerScene iLivePlayerScene, String str, PlayerClientType playerClientType, boolean z, ILivePlayerClient iLivePlayerClient, boolean z2, boolean z3) {
        this(iLivePlayerScene, str, playerClientType, z, (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z2, z3, null, false, 0, false, 1920, null);
    }

    public LivePlayerConfig(ILivePlayerScene iLivePlayerScene, String str, PlayerClientType playerClientType, boolean z, ILivePlayerClient iLivePlayerClient, boolean z2, boolean z3, IRenderView.RenderViewType renderViewType) {
        this(iLivePlayerScene, str, playerClientType, z, (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z2, z3, renderViewType, false, 0, false, 1792, null);
    }

    public LivePlayerConfig(ILivePlayerScene iLivePlayerScene, String str, PlayerClientType playerClientType, boolean z, ILivePlayerClient iLivePlayerClient, boolean z2, boolean z3, IRenderView.RenderViewType renderViewType, boolean z4) {
        this(iLivePlayerScene, str, playerClientType, z, (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z2, z3, renderViewType, z4, 0, false, 1536, null);
    }

    public LivePlayerConfig(ILivePlayerScene iLivePlayerScene, String str, PlayerClientType playerClientType, boolean z, ILivePlayerClient iLivePlayerClient, boolean z2, boolean z3, IRenderView.RenderViewType renderViewType, boolean z4, int i) {
        this(iLivePlayerScene, str, playerClientType, z, (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z2, z3, renderViewType, z4, i, false, BytePatchException.ErrorCode.modifySameFile, null);
    }

    @JvmStatic
    public static final LivePlayerConfig buildWith(ILivePlayerScene iLivePlayerScene) {
        return INSTANCE.buildWith(iLivePlayerScene);
    }

    @JvmStatic
    public static final LivePlayerConfig buildWith(ILivePlayerScene iLivePlayerScene, long j) {
        return INSTANCE.buildWith(iLivePlayerScene, j);
    }

    @JvmStatic
    public static final LivePlayerConfig buildWith(ILivePlayerScene iLivePlayerScene, String str) {
        return INSTANCE.buildWith(iLivePlayerScene, str);
    }

    @JvmStatic
    public static final LivePlayerConfig buildWith(ILivePlayerScene iLivePlayerScene, String str, boolean z) {
        return INSTANCE.buildWith(iLivePlayerScene, str, z);
    }

    @JvmStatic
    public static final LivePlayerConfig buildWith(ILivePlayerScene iLivePlayerScene, String str, boolean z, boolean z2) {
        return INSTANCE.buildWith(iLivePlayerScene, str, z, z2);
    }

    @JvmStatic
    public static final LivePlayerConfig buildWithSurface(ILivePlayerScene iLivePlayerScene, String str, boolean z) {
        return INSTANCE.buildWithSurface(iLivePlayerScene, str, z);
    }

    public LivePlayerConfig(ILivePlayerScene iLivePlayerScene, String str, PlayerClientType playerClientType, boolean z, ILivePlayerClient iLivePlayerClient, boolean z2, boolean z3, IRenderView.RenderViewType renderViewType, boolean z4, int i, boolean z5) {
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(iLivePlayerScene, "scene");
        l.e(str, "identifier");
        l.e(playerClientType, "type");
        l.e(renderViewType, "renderViewType");
        this.scene = iLivePlayerScene;
        this.identifier = str;
        this.type = playerClientType;
        this.shareToOther = z;
        this.client = iLivePlayerClient2;
        this.shareFromOther = z2;
        this.reusePreSceneTextureRenderView = z3;
        this.renderViewType = renderViewType;
        this.autoSaveLastRenderFrame = z4;
        this.renderViewGravity = i;
        this.observerLiveStatus = z5;
        if ((((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) || l.a(this.identifier, Room.USER_FROM_TIMELINE)) {
            this.identifier = String.valueOf(hashCode());
        }
    }

    public final ILivePlayerScene getScene() {
        return this.scene;
    }

    public final void setScene(ILivePlayerScene iLivePlayerScene) {
        l.e(iLivePlayerScene, "<set-?>");
        this.scene = iLivePlayerScene;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final void setIdentifier(String str) {
        l.e(str, "<set-?>");
        this.identifier = str;
    }

    public /* synthetic */ LivePlayerConfig(ILivePlayerScene iLivePlayerScene, String str, PlayerClientType playerClientType, boolean z, ILivePlayerClient iLivePlayerClient, boolean z2, boolean z3, IRenderView.RenderViewType renderViewType, boolean z4, int i, boolean z5, int i2, g gVar) {
        this(iLivePlayerScene, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? PlayerClientType.NORMAL : playerClientType, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? (ILivePlayerClient) ZeusTransformUtils.preCheckCast((Object) null, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i2 & 32) != 0 ? false : z2, (i2 & 64) == 0 ? z3 : false, (i2 & RoomErrorKt.ERROR_CODE_TEEN_MODE) != 0 ? IRenderView.RenderViewType.TEXTURE_VIEW : renderViewType, (i2 & 256) != 0 ? true : z4, (i2 & Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O) != 0 ? 17 : i, (i2 & BytePatchException.ErrorCode.modifySameFile) == 0 ? z5 : true);
    }

    public final PlayerClientType getType() {
        return this.type;
    }

    public final void setType(PlayerClientType playerClientType) {
        l.e(playerClientType, "<set-?>");
        this.type = playerClientType;
    }

    public final boolean getShareToOther() {
        return this.shareToOther;
    }

    public final void setShareToOther(boolean z) {
        this.shareToOther = z;
    }

    public final ILivePlayerClient getClient() {
        return this.client;
    }

    public final void setClient(ILivePlayerClient iLivePlayerClient) {
        this.client = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final boolean getShareFromOther() {
        return this.shareFromOther;
    }

    public final void setShareFromOther(boolean z) {
        this.shareFromOther = z;
    }

    public final boolean getReusePreSceneTextureRenderView() {
        return this.reusePreSceneTextureRenderView;
    }

    public final void setReusePreSceneTextureRenderView(boolean z) {
        this.reusePreSceneTextureRenderView = z;
    }

    public final IRenderView.RenderViewType getRenderViewType() {
        return this.renderViewType;
    }

    public final void setRenderViewType(IRenderView.RenderViewType renderViewType) {
        l.e(renderViewType, "<set-?>");
        this.renderViewType = renderViewType;
    }

    public final boolean getAutoSaveLastRenderFrame() {
        return this.autoSaveLastRenderFrame;
    }

    public final int getRenderViewGravity() {
        return this.renderViewGravity;
    }

    public final boolean getObserverLiveStatus() {
        return this.observerLiveStatus;
    }

    /* compiled from: LivePlayerConfig.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\tH\u0007J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0007J \u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH\u0007¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig$Companion;", "", "()V", "buildWith", "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;", "_scene", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "roomId", "", "", "_shareFromOther", "", "_sharToOther", "buildWithSurface", "_useSurface", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final LivePlayerConfig buildWith(ILivePlayerScene _scene) {
            l.e(_scene, "_scene");
            return new LivePlayerConfig(_scene, null, null, false, null, false, false, null, false, 0, false, 2046, null);
        }

        @JvmStatic
        public final LivePlayerConfig buildWith(ILivePlayerScene _scene, long roomId) {
            l.e(_scene, "_scene");
            return ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).buildWith(_scene, String.valueOf(roomId));
        }

        @JvmStatic
        public final LivePlayerConfig buildWith(ILivePlayerScene _scene, String roomId) {
            l.e(_scene, "_scene");
            l.e(roomId, "roomId");
            return new LivePlayerConfig(_scene, roomId, null, false, null, false, false, null, false, 0, false, 2044, null);
        }

        @JvmStatic
        public final LivePlayerConfig buildWith(ILivePlayerScene _scene, String roomId, boolean _shareFromOther) {
            l.e(_scene, "_scene");
            l.e(roomId, "roomId");
            return new LivePlayerConfig(_scene, roomId, null, false, null, _shareFromOther, false, null, false, 0, false, 2012, null);
        }

        @JvmStatic
        public final LivePlayerConfig buildWith(ILivePlayerScene _scene, String roomId, boolean _shareFromOther, boolean _sharToOther) {
            l.e(_scene, "_scene");
            l.e(roomId, "roomId");
            return new LivePlayerConfig(_scene, roomId, null, _sharToOther, null, _shareFromOther, false, null, false, 0, false, AppConstants.ERROR_LOCK_REGISTER_BIND, null);
        }

        @JvmStatic
        public final LivePlayerConfig buildWithSurface(ILivePlayerScene _scene, String roomId, boolean _useSurface) {
            l.e(_scene, "_scene");
            l.e(roomId, "roomId");
            return new LivePlayerConfig(_scene, roomId, null, false, null, false, false, _useSurface ? IRenderView.RenderViewType.SURFACE_VIEW : IRenderView.RenderViewType.TEXTURE_VIEW, false, 0, false, 1916, null);
        }
    }
}
