package com.bytedance.android.livesdk.feed.squarefeed.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.rank.a;
import com.bytedance.android.live.core.e.a_.b;
import com.bytedance.android.live.core.e.a_.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.feed.constant.FeedStyle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: OpenRankAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0014J\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0014J\u001a\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/feed/squarefeed/adapter/OpenRankAdapter;", "Lcom/bytedance/android/live/core/paging/adapter/SimplePagingAdapter;", "Lcom/bytedance/android/live/base/model/rank/FeedRankItem;", "factories", "", "", "Lcom/bytedance/android/live/core/viewholder/IViewHolderFactory;", "feedStyle", "Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;", "(Ljava/util/Map;Lcom/bytedance/android/livesdkapi/feed/constant/FeedStyle;)V", "createFooterViewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "viewType", "createLoadingViewHolder", "getNormalViewType", "position", "data", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenRankAdapter extends c<a> {
    private final FeedStyle a;

    public /* synthetic */ int a(int i, Object obj) {
        return a(i, (a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OpenRankAdapter(java.util.Map<java.lang.Integer, ? extends com.bytedance.android.live.core.g.b> r4, com.bytedance.android.livesdkapi.feed.constant.FeedStyle r5) {
        /*
            r3 = this;
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            java.util.Map r4 = (java.util.Map) r4
            java.lang.String r0 = "factories"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "feedStyle"
            kotlin.jvm.internal.l.d(r5, r0)
            com.bytedance.android.livesdk.feed.squarefeed.a.e r0 = new com.bytedance.android.livesdk.feed.squarefeed.a.e
            r0.<init>()
            java.lang.Class<androidx.recyclerview.widget.DiffUtil$ItemCallback> r2 = androidx.recyclerview.widget.DiffUtil.ItemCallback.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            androidx.recyclerview.widget.DiffUtil$ItemCallback r0 = (androidx.recyclerview.widget.DiffUtil.ItemCallback) r0
            r3.<init>(r0, r4)
            r3.a = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.squarefeed.adapter.OpenRankAdapter.<init>(java.util.Map, com.bytedance.android.livesdkapi.feed.constant.FeedStyle):void");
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

    public int a(int i, a aVar) {
        if (this.a == FeedStyle.SIMPLE_LIST) {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_feed_item_rank, "layout", "ttlive_feed_item_rank");
        }
        return super.a(i, aVar);
    }
}
