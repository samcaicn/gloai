package com.bytedance.android.livesdk.feed.banner.a_;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.feed.l_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: BannerPageAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends com.bytedance.android.live.uikit.viewpager.a {
    private List<com.bytedance.android.live.base.model.b_.a> d;
    private String e;
    private l f;

    public int getItemPosition(Object obj) {
        return -2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(android.content.Context r3, android.view.LayoutInflater r4, java.lang.String r5, com.bytedance.android.livesdk.feed.l r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<com.bytedance.android.livesdk.feed.l> r0 = com.bytedance.android.livesdk.feed.l_.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.bytedance.android.livesdk.feed.l r6 = (com.bytedance.android.livesdk.feed.l) r6
            r2.<init>(r3, r4)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2.d = r3
            r2.e = r5
            r2.f = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.banner.a_.b.<init>(android.content.Context, android.view.LayoutInflater, java.lang.String, com.bytedance.android.livesdk.feed.l):void");
    }

    public void a(List<com.bytedance.android.live.base.model.b_.a> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.d.clear();
        if (list2 != null) {
            this.d.addAll(list2);
        }
        notifyDataSetChanged();
    }

    @Override // com.bytedance.android.live.uikit.viewpager.a
    public View a(int i, View view, ViewGroup viewGroup) {
        a aVar;
        if (view == null) {
            view = ZeusTransformUtils.inflate(this.b, ZeusTransformUtils.mapRes(R.layout.ttlive_item_banner, "layout", "ttlive_item_banner"), viewGroup, false, "com.byted.broadcast.lite");
            aVar = new a(view, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.e, this.f);
            view.setTag(aVar);
        } else {
            aVar = (a) ZeusTransformUtils.preCheckCast(view.getTag(), a.class, "com.byted.broadcast.lite");
        }
        List<com.bytedance.android.live.base.model.b_.a> list = this.d;
        if (list != null && !list.isEmpty()) {
            List<com.bytedance.android.live.base.model.b_.a> list2 = this.d;
            aVar.a((com.bytedance.android.live.base.model.b_.a) ZeusTransformUtils.preCheckCast(list2.get(i % list2.size()), com.bytedance.android.live.base.model.b_.a.class, "com.byted.broadcast.lite"));
        }
        return view;
    }

    @Override // com.bytedance.android.live.uikit.viewpager.a
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (obj == null) {
            return;
        }
        View view = (View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite");
        viewGroup.removeView(view);
        if (this.a.size() < this.d.size()) {
            this.a.add(view);
        }
        a(view);
    }

    public int getCount() {
        List<com.bytedance.android.live.base.model.b_.a> list = this.d;
        if (list == null) {
            return 0;
        }
        if (list.size() > 1) {
            return Integer.MAX_VALUE;
        }
        return this.d.size();
    }

    public com.bytedance.android.live.base.model.b_.a a(int i) {
        List<com.bytedance.android.live.base.model.b_.a> list = this.d;
        if (list == null || list.isEmpty() || i < 0) {
            return null;
        }
        return (com.bytedance.android.live.base.model.b_.a) ZeusTransformUtils.preCheckCast(this.d.get(i % this.d.size()), com.bytedance.android.live.base.model.b_.a.class, "com.byted.broadcast.lite");
    }
}
