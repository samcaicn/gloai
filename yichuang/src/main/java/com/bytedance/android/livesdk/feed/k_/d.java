package com.bytedance.android.livesdk.feed.k_;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: FollowFeedLivingList.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends FeedItem {
    public List<FeedItem> a;

    public d(List<FeedItem> list) {
        this.a = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }
}
