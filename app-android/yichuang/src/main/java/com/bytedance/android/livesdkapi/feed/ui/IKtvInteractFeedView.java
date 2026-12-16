package com.bytedance.android.livesdkapi.feed.ui;

import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdkapi.feed.ui.IInteractFeedView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IKtvInteractFeedView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H\u0016J\b\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/ui/IKtvInteractFeedView;", "Lcom/bytedance/android/livesdkapi/feed/ui/IInteractFeedView;", "getKtvSeiModelStr", "", "onKtvRoomSeiModel", "", "sei", "resetKtvSeiModelStr", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IKtvInteractFeedView extends IInteractFeedView {

    /* compiled from: IKtvInteractFeedView.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static long getCurrentSingUserId(IKtvInteractFeedView iKtvInteractFeedView) {
            return IInteractFeedView.DefaultImpls.getCurrentSingUserId((IInteractFeedView) ZeusTransformUtils.preCheckCast((IKtvInteractFeedView) ZeusTransformUtils.wrapperContextForParams(iKtvInteractFeedView, IKtvInteractFeedView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), IInteractFeedView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public static String getKtvSeiModelStr(IKtvInteractFeedView iKtvInteractFeedView) {
            return "";
        }

        public static List<d> getOnlineList(IKtvInteractFeedView iKtvInteractFeedView) {
            return IInteractFeedView.DefaultImpls.getOnlineList((IInteractFeedView) ZeusTransformUtils.preCheckCast((IKtvInteractFeedView) ZeusTransformUtils.wrapperContextForParams(iKtvInteractFeedView, IKtvInteractFeedView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), IInteractFeedView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public static void onKtvRoomSeiModel(IKtvInteractFeedView iKtvInteractFeedView, String str) {
            l.d(str, "sei");
        }

        public static void resetKtvSeiModelStr(IKtvInteractFeedView iKtvInteractFeedView) {
        }
    }

    String getKtvSeiModelStr();

    void onKtvRoomSeiModel(String sei);

    void resetKtvSeiModelStr();
}
