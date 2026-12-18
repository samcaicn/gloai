package com.bytedance.android.livesdk.feed.i_;

import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feed.ui.LiveTabIndicator;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: LiveTabViewHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class h extends com.bytedance.android.live.core.g.a<FeedItem> {
    LiveTabIndicator a;
    private final com.bytedance.android.livesdk.feed.squarefeed.d b;

    public boolean b() {
        return true;
    }

    public /* synthetic */ void a(Object obj, int i) {
        a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), i);
    }

    public h(View view, com.bytedance.android.livesdk.feed.squarefeed.d dVar) {
        super(view);
        this.a = (LiveTabIndicator) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_tab_indicator, "id", "ttlive_tab_indicator")), LiveTabIndicator.class, "com.byted.broadcast.lite");
        this.b = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.bytedance.android.livesdk.feed.k_.f fVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("event_belong", "live");
        hashMap.put("event_page", "live");
        hashMap.put("event_type", "click");
        hashMap.put("event_module", "live_" + fVar.f());
        com.bytedance.android.livesdk.feed.log.b.a().a("subtab_click", hashMap);
        this.b.a(fVar);
    }

    public void a(FeedItem feedItem, int i) {
        com.bytedance.android.livesdk.feed.k_.i iVar = (com.bytedance.android.livesdk.feed.k_.i) ZeusTransformUtils.preCheckCast(feedItem.item, com.bytedance.android.livesdk.feed.k_.i.class, "com.byted.broadcast.lite");
        this.a.setTitles(iVar.a());
        this.a.setOnTabClickListener(new LiveTabIndicator.a() { // from class: com.bytedance.android.livesdk.feed.i_.-$$Lambda$h$kJhRkXcBw-oetBTioWzaJ0YVpzM
            @Override // com.bytedance.android.livesdk.feed.ui.LiveTabIndicator.a
            public final void onTabClick(com.bytedance.android.livesdk.feed.k_.f fVar) {
                h.this.a(fVar);
            }
        });
        HashMap hashMap = new HashMap();
        hashMap.put("event_belong", "live");
        hashMap.put("event_page", "live");
        hashMap.put("event_type", "show");
        Iterator<com.bytedance.android.livesdk.feed.k_.f> it = iVar.a().iterator();
        while (it.hasNext()) {
            com.bytedance.android.livesdk.feed.k_.f fVar = (com.bytedance.android.livesdk.feed.k_.f) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.feed.k_.f.class, "com.byted.broadcast.lite");
            if (fVar.m()) {
                this.a.a(fVar);
                String f = fVar.f();
                if (f != null) {
                    hashMap.put("enter_from_merge", "live_" + f);
                }
            }
        }
        com.bytedance.android.livesdk.feed.log.b.a().a("subtab_show", hashMap);
    }
}
