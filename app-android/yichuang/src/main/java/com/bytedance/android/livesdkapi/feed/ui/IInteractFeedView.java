package com.bytedance.android.livesdkapi.feed.ui;

import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: IInteractFeedView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\b\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\bH&J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH&J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H&J,\u0010\u0013\u001a\u00020\b2\"\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015j\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017`\u0018H&¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdkapi/feed/ui/IInteractFeedView;", "", "getCurrentSingUserId", "", "getOnlineList", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "onOnlineListChanged", "", "onSeiUpdated", "appData", "Lorg/json/JSONObject;", "reset", "setLivePlayerView", "renderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "updateRoom", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "updateTalkState", "talkStateMap", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IInteractFeedView {
    long getCurrentSingUserId();

    List<d> getOnlineList();

    void onOnlineListChanged();

    void onSeiUpdated(JSONObject appData);

    void reset();

    void setLivePlayerView(IRenderView renderView);

    void updateRoom(Room room);

    void updateTalkState(HashMap<String, Boolean> talkStateMap);

    /* compiled from: IInteractFeedView.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static long getCurrentSingUserId(IInteractFeedView iInteractFeedView) {
            return 0L;
        }

        public static List<d> getOnlineList(IInteractFeedView iInteractFeedView) {
            return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
