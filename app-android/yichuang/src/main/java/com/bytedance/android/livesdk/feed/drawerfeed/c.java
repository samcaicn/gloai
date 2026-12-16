package com.bytedance.android.livesdk.feed.drawerfeed;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.e.a.b;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: DrawerFeedLiveAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends com.bytedance.android.livesdk.feed.adapter.a {
    private final FeedStyle b;

    public c(Map<Integer, com.bytedance.android.live.core.g.b> map, com.bytedance.android.livesdk.feed.c.b bVar, FeedStyle feedStyle) {
        super((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite"));
        this.b = feedStyle;
    }

    public RecyclerView.ViewHolder c(ViewGroup viewGroup, int i) {
        return new b.d(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_custom_rv_loading_end, "layout", "ttlive_custom_rv_loading_end"), viewGroup, false, "com.byted.broadcast.lite"));
    }

    public RecyclerView.ViewHolder b(ViewGroup viewGroup, int i) {
        return super.b(viewGroup, i);
    }

    @Override // com.bytedance.android.livesdk.feed.adapter.a
    public int c(int i) {
        if (i == 1) {
            if (this.b == FeedStyle.DOUBLE_LIST_X) {
                return ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_small_xg, "layout", "ttlive_item_feed_live_small_xg");
            }
            return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_drawer_feed_live_small, "layout", "ttlive_feed_item_drawer_feed_live_small");
        }
        if (i != 3) {
            if (i != 6) {
                switch (i) {
                    case 1001:
                        break;
                    case 1002:
                        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_rank, "layout", "ttlive_view_feed_live_rank");
                    case 1003:
                        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_feed_live_tab, "layout", "ttlive_view_feed_live_tab");
                    case 1004:
                        return ZeusTransformUtils.mapRes(R.layout.ttlive_item_follow_feed, "layout", "ttlive_item_follow_feed");
                    default:
                        return super.c(i);
                }
            }
            return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_view_drawer_banner, "layout", "ttlive_feed_view_drawer_banner");
        }
        return ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_ad, "layout", "ttlive_item_feed_ad");
    }

    public int a() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_loading_empty, "layout", "ttlive_feed_drawer_loading_empty");
    }
}
