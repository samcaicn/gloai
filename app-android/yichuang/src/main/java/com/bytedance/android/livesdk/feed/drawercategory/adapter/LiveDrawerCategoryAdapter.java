package com.bytedance.android.livesdk.feed.drawercategory.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.e.a.b;
import com.bytedance.android.live.core.g.b;
import com.bytedance.android.livesdk.feed.drawercategory.ui.LiveDrawerFeedCategoryFragment;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveDrawerCategoryAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u001bB3\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0004H\u0014J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0004H\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0004J\b\u0010\u0018\u001a\u00020\u0004H\u0014J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/adapter/LiveDrawerCategoryAdapter;", "Lcom/bytedance/android/livesdk/feed/adapter/BaseFeedAdapter;", "factories", "", "", "Lcom/bytedance/android/live/core/viewholder/IViewHolderFactory;", "feedDataManager", "Lcom/bytedance/android/livesdk/feed/datamanager/IFeedDataManager;", "fragment", "Lcom/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment;", "(Ljava/util/Map;Lcom/bytedance/android/livesdk/feed/datamanager/IFeedDataManager;Lcom/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment;)V", "getFragment", "()Lcom/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment;", "setFragment", "(Lcom/bytedance/android/livesdk/feed/drawercategory/ui/LiveDrawerFeedCategoryFragment;)V", "createFooterViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "createLoadingViewHolder", "getDrawerFeedItem", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "position", "getEmptyResId", "getLayoutByType", "type", "ErrorViewHolder", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveDrawerCategoryAdapter extends com.bytedance.android.livesdk.feed.adapter.a {
    private LiveDrawerFeedCategoryFragment b;

    public LiveDrawerCategoryAdapter(Map<Integer, ? extends b> map, com.bytedance.android.livesdk.feed.c.b bVar, LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment) {
        super((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite"));
        this.b = liveDrawerFeedCategoryFragment;
    }

    public RecyclerView.ViewHolder c(ViewGroup viewGroup, int i) {
        l.d(viewGroup, "parent");
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new b.d(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_custom_rv_loading_end, "layout", "ttlive_custom_rv_loading_end"), viewGroup, false, "com.byted.broadcast.lite")), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public RecyclerView.ViewHolder b(ViewGroup viewGroup, int i) {
        if (i == -1091576149) {
            if (viewGroup == null) {
                l.a();
            }
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_loading_error, "layout", "ttlive_feed_drawer_loading_error"), viewGroup, false, "com.byted.broadcast.lite");
            l.b(inflate, "LayoutInflater.from(pare…ing_error, parent, false)");
            com.bytedance.android.live.core.e.d.a m = m();
            l.b(m, "viewModel");
            return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new a(inflate, m), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
        }
        return super.b(viewGroup, i);
    }

    @Override // com.bytedance.android.livesdk.feed.adapter.a
    public int c(int i) {
        if (i == 1) {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_drawer_feed_live_small, "layout", "ttlive_feed_item_drawer_feed_live_small");
        }
        if (i != 3) {
            if (i != 6) {
                switch (i) {
                    case 11:
                        return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_place_holder, "layout", "ttlive_feed_drawer_place_holder");
                    case DailyRankMessage.TYPE_RANK_V2 /* 12 */:
                        return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_follow_layout, "layout", "ttlive_feed_drawer_follow_layout");
                    case 13:
                        return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_notice_switcher_layout, "layout", "ttlive_feed_drawer_notice_switcher_layout");
                    default:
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
            }
            return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_view_drawer_banner, "layout", "ttlive_feed_view_drawer_banner");
        }
        return ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_ad, "layout", "ttlive_item_feed_ad");
    }

    public int a() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_drawer_loading_empty, "layout", "ttlive_feed_drawer_loading_empty");
    }

    /* compiled from: LiveDrawerCategoryAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/feed/drawercategory/adapter/LiveDrawerCategoryAdapter$ErrorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "viewModel", "Lcom/bytedance/android/live/core/paging/viewmodel/PagingViewModel;", "(Landroid/view/View;Lcom/bytedance/android/live/core/paging/viewmodel/PagingViewModel;)V", "retryView", "bind", "", "isEmpty", "", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.drawercategory.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends RecyclerView.ViewHolder {
        private final View a;
        private final com.bytedance.android.live.core.e.d.a<?> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, com.bytedance.android.live.core.e.d.a<?> aVar) {
            super(view);
            l.d(view, "itemView");
            l.d(aVar, "viewModel");
            this.b = aVar;
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.error_retry, "id", "error_retry"));
            l.b(findViewById, "itemView.findViewById(R.id.error_retry)");
            this.a = findViewById;
        }
    }

    public final FeedItem e(int i) {
        return (FeedItem) ZeusTransformUtils.preCheckCast(super.getItem(i), FeedItem.class, "com.byted.broadcast.lite");
    }
}
