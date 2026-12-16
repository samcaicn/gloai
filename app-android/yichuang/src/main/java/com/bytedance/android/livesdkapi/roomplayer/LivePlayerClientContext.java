package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LivePlayerClientContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0016\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerClientContext;", "", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;", "client", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "(Lcom/bytedance/android/livesdkapi/roomplayer/LivePlayerConfig;Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;)V", "coldFirstPlayer", "", "getColdFirstPlayer", "()Z", "setColdFirstPlayer", "(Z)V", "createScene", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "getCreateScene", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;", "value", "useScene", "getUseScene", "setUseScene", "(Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerScene;)V", "isSharedClient", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerClientContext {
    private final ILivePlayerClient client;
    private boolean coldFirstPlayer;
    private final LivePlayerConfig config;
    private final ILivePlayerScene createScene;
    private ILivePlayerScene useScene;

    public LivePlayerClientContext(LivePlayerConfig livePlayerConfig, ILivePlayerClient iLivePlayerClient) {
        ILivePlayerClient iLivePlayerClient2 = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(livePlayerConfig, MetadataParser.ParserState.START_CONFIG);
        l.e(iLivePlayerClient2, "client");
        this.config = livePlayerConfig;
        this.client = iLivePlayerClient2;
        this.createScene = livePlayerConfig.getScene();
        this.useScene = livePlayerConfig.getScene();
    }

    public final ILivePlayerScene getCreateScene() {
        return this.createScene;
    }

    public final ILivePlayerScene getUseScene() {
        return this.useScene;
    }

    public final void setUseScene(ILivePlayerScene iLivePlayerScene) {
        l.e(iLivePlayerScene, "value");
        ILivePlayerScene iLivePlayerScene2 = this.useScene;
        this.useScene = iLivePlayerScene;
        if (!l.a(iLivePlayerScene2, iLivePlayerScene)) {
            this.client.getEventHub().getSceneChange().setValue(iLivePlayerScene);
            IPlayerLogger logger = this.client.logger();
            if (logger != null) {
                ILivePlayerSpmLogger.DefaultImpls.logLifeCycle$default((ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(logger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "scene change : " + iLivePlayerScene2 + " -> " + iLivePlayerScene, null, false, 6, null);
            }
        }
    }

    public final boolean getColdFirstPlayer() {
        return this.coldFirstPlayer;
    }

    public final void setColdFirstPlayer(boolean z) {
        this.coldFirstPlayer = z;
    }

    public final boolean isSharedClient() {
        return !l.a(this.createScene, this.useScene);
    }
}
