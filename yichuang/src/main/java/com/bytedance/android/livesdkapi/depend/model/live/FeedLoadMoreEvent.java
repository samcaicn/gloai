package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class FeedLoadMoreEvent {
    public List<LiveSwipeData> mLiveSwipeData;

    public FeedLoadMoreEvent(List<LiveSwipeData> list) {
        this.mLiveSwipeData = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
