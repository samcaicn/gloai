package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.livesdkapi.model.PlayerExtraViewConfig;
import com.bytedance.android.livesdkapi.view.LivePlayerExtraView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ILivePlayerExtraRenderController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&J2\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u000bH&J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerExtraRenderController;", "", "createExtraView", "Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livesdkapi/model/PlayerExtraViewConfig;", "listener", "Lcom/bytedance/android/livesdkapi/view/LivePlayerExtraView$Listener;", "useSurfaceView", "", "cropRenderView", "", "x", "", "y", "width", "height", "type", "", "destroyExtraView", "getExtraView", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILivePlayerExtraRenderController {
    LivePlayerExtraView createExtraView(PlayerExtraViewConfig config, LivePlayerExtraView.Listener listener, boolean useSurfaceView);

    void cropRenderView(float x, float y, float width, float height, int type);

    void destroyExtraView();

    LivePlayerExtraView getExtraView();

    /* compiled from: ILivePlayerExtraRenderController.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void cropRenderView$default(ILivePlayerExtraRenderController iLivePlayerExtraRenderController, float f, float f2, float f3, float f4, int i, int i2, Object obj) {
            ILivePlayerExtraRenderController iLivePlayerExtraRenderController2 = (ILivePlayerExtraRenderController) ZeusTransformUtils.wrapperContextForParams(iLivePlayerExtraRenderController, ILivePlayerExtraRenderController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cropRenderView");
            }
            iLivePlayerExtraRenderController2.cropRenderView(f, f2, f3, f4, (i2 & 16) != 0 ? 0 : i);
        }

        public static /* synthetic */ LivePlayerExtraView createExtraView$default(ILivePlayerExtraRenderController iLivePlayerExtraRenderController, PlayerExtraViewConfig playerExtraViewConfig, LivePlayerExtraView.Listener listener, boolean z, int i, Object obj) {
            ILivePlayerExtraRenderController iLivePlayerExtraRenderController2 = (ILivePlayerExtraRenderController) ZeusTransformUtils.wrapperContextForParams(iLivePlayerExtraRenderController, ILivePlayerExtraRenderController.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LivePlayerExtraView.Listener listener2 = (LivePlayerExtraView.Listener) ZeusTransformUtils.wrapperContextForParams(listener, LivePlayerExtraView.Listener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createExtraView");
            }
            if ((i & 2) != 0) {
                listener2 = (LivePlayerExtraView.Listener) ZeusTransformUtils.preCheckCast((Object) null, LivePlayerExtraView.Listener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            if ((i & 4) != 0) {
                z = false;
            }
            return iLivePlayerExtraRenderController2.createExtraView(playerExtraViewConfig, listener2, z);
        }
    }
}
