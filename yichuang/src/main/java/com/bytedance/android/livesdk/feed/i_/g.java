package com.bytedance.android.livesdk.feed.i_;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ViewFlipper;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveRankViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g extends com.bytedance.android.live.core.g.a<FeedItem> {
    ViewFlipper a;
    private boolean b;

    public /* synthetic */ void a(Object obj, int i) {
        a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), i);
    }

    public g(View view, boolean z) {
        super(view);
        if (z) {
            view.getLayoutParams().height = (int) bs.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 60.0f);
            view.setBackgroundResource(0);
        }
        this.a = (ViewFlipper) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.headlines_flipper, "id", "headlines_flipper")), ViewFlipper.class, "com.byted.broadcast.lite");
        this.b = z;
    }

    public void a(FeedItem feedItem, int i) {
        com.bytedance.android.livesdk.feed.banner.a aVar;
        com.bytedance.android.live.base.model.b_.c a = ((com.bytedance.android.livesdk.feed.k_.h) ZeusTransformUtils.preCheckCast(feedItem.item, com.bytedance.android.livesdk.feed.k_.h.class, "com.byted.broadcast.lite")).a();
        if (a == null || Lists.isEmpty(a.b)) {
            this.a.stopFlipping();
            this.a.setVisibility(8);
            return;
        }
        int i2 = 0;
        while (i2 < a.b.size()) {
            if (i2 >= this.a.getChildCount()) {
                View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.itemView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_item_banner_ranking, "layout", "ttlive_item_banner_ranking"), this.a, false, "com.byted.broadcast.lite");
                this.a.addView(inflate);
                aVar = new com.bytedance.android.livesdk.feed.banner.a(inflate, this.b);
                inflate.setTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_view_holder, "id", "ttlive_tag_view_holder"), aVar);
            } else {
                aVar = (com.bytedance.android.livesdk.feed.banner.a) ZeusTransformUtils.preCheckCast(this.a.getChildAt(i2).getTag(ZeusTransformUtils.mapRes(R.id.ttlive_tag_view_holder, "id", "ttlive_tag_view_holder")), com.bytedance.android.livesdk.feed.banner.a_.class, "com.byted.broadcast.lite");
            }
            aVar.a((com.bytedance.android.live.base.model.live.c) ZeusTransformUtils.preCheckCast(a.b.get(i2), com.bytedance.android.live.base.model.live.c.class, "com.byted.broadcast.lite"));
            i2++;
        }
        for (int childCount = this.a.getChildCount() - 1; childCount >= i2; childCount--) {
            this.a.removeViewAt(childCount);
        }
        this.a.setVisibility(0);
        if (this.a.getChildCount() <= 1) {
            this.a.stopFlipping();
        } else {
            this.a.setFlipInterval(a.a <= 0 ? 5000 : a.a * 1000);
            this.a.startFlipping();
        }
    }
}
