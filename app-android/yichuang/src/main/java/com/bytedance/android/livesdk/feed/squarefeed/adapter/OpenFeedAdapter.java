package com.bytedance.android.livesdk.feed.squarefeed.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.e.a_.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: OpenFeedAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B!\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001a\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0014J\u001c\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0004H\u0014J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/feed/squarefeed/adapter/OpenFeedAdapter;", "Lcom/bytedance/android/livesdk/feed/squarefeed/adapter/BaseOpenFeedAdapter;", "factories", "", "", "Lcom/bytedance/android/live/core/viewholder/IViewHolderFactory;", "feedStyle", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;", "(Ljava/util/Map;Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;)V", "createFooterViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "createLoadingViewHolder", "getLayoutByType", "type", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenFeedAdapter extends a {
    private final FeedStyle a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OpenFeedAdapter(java.util.Map<java.lang.Integer, ? extends com.bytedance.android.live.core.g.b> r3, com.bytedance.android.livesdkapi.feed.constant.FeedStyle r4) {
        /*
            r2 = this;
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            java.util.Map r3 = (java.util.Map) r3
            java.lang.String r0 = "factories"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "feedStyle"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            r2.a = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.squarefeed.adapter.OpenFeedAdapter.<init>(java.util.Map, com.bytedance.android.livesdkapi.feed.constant.FeedStyle):void");
    }

    public RecyclerView.ViewHolder c(ViewGroup viewGroup, int i) {
        l.d(viewGroup, "parent");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_custom_rv_loading_end, "layout", "ttlive_custom_rv_loading_end"), viewGroup, false, "com.byted.broadcast.lite");
        l.b(inflate, "LayoutInflater.from(pare…ading_end, parent, false)");
        return (RecyclerView.ViewHolder) ZeusTransformUtils.preCheckCast(new b.d(inflate), RecyclerView.ViewHolder.class, "com.byted.broadcast.lite");
    }

    public RecyclerView.ViewHolder b(ViewGroup viewGroup, int i) {
        return super.b(viewGroup, i);
    }

    @Override // com.bytedance.android.livesdk.feed.squarefeed.adapter.a
    public int c(int i) {
        if (i == 1) {
            if (this.a == FeedStyle.SINGLE_LIST_X) {
                return ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_large_toutiao, "layout", "ttlive_item_feed_live_large_toutiao");
            }
            if (this.a == FeedStyle.SIMPLE_LIST) {
                return ZeusTransformUtils.mapRes(R.layout.ttlive_item_feed_live_simple, "layout", "ttlive_item_feed_live_simple");
            }
            return super.c(i);
        }
        return super.c(i);
    }
}
