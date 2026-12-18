package com.bytedance.android.livesdk.feed.squarefeed.adapter;

import android.os.Handler;
import android.os.Looper;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.a_.b;
import com.bytedance.android.live.core.a_.g;
import com.bytedance.android.live.core.e.a_.c;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.utils.ab;
import com.bytedance.android.live.core.utils.at;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: BaseOpenFeedAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a extends c<FeedItem> {
    private Handler a;
    private com.bytedance.android.livesdk.feed.k_.c b;
    private b<com.bytedance.android.livesdk.feed.k_.c, FeedItem> c;
    private Map<String, Long> d;
    private Map<String, Long> e;
    private Map<String, Long> f;
    private PublishSubject<Pair<FeedItem, Long>> g;
    private PublishSubject<FeedItem> h;
    private PublishSubject<Object> i;
    private PublishSubject<Object> j;
    private PublishSubject<Boolean> k;
    private PublishSubject<Object> l;
    private boolean m;
    private boolean n;

    public /* synthetic */ int a(int i, Object obj) {
        return a(i, (FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"));
    }

    public a(Map<Integer, com.bytedance.android.live.core.g.b> map) {
        this(new C0109a(), (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public a(DiffUtil.ItemCallback<FeedItem> itemCallback, Map<Integer, com.bytedance.android.live.core.g.b> map) {
        super(itemCallback, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
        this.a = new Handler(Looper.getMainLooper());
        this.g = PublishSubject.create();
        this.h = PublishSubject.create();
        this.i = PublishSubject.create();
        this.j = PublishSubject.create();
        this.k = PublishSubject.create();
        this.l = PublishSubject.create();
        this.n = true;
        this.d = new HashMap();
        this.e = new HashMap();
        this.h.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.a.-$$Lambda$a$X4gxVaCJb3XUiHy3RzUPWG4foSI
            public final void accept(Object obj) {
                a.this.d((FeedItem) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.squarefeed.a.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(FeedItem feedItem) throws Exception {
        this.m = true;
    }

    public void a(com.bytedance.android.livesdk.feed.k_.c cVar, b<com.bytedance.android.livesdk.feed.k_.c, FeedItem> bVar) {
        b<com.bytedance.android.livesdk.feed.k_.c, FeedItem> bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        this.b = cVar;
        this.c = bVar2;
        a(new Object[]{this.h, this.i, this.j, this.k, this.l});
    }

    public final int a(int i, FeedItem feedItem) {
        return a(feedItem);
    }

    public int a(FeedItem feedItem) {
        return feedItem == null ? b() : c(feedItem.type);
    }

    public int c(int i) {
        return b();
    }

    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (this.m) {
            return;
        }
        int b = b(viewHolder.getAdapterPosition());
        if (b >= 0 && b < b(getItemCount())) {
            b((FeedItem) ZeusTransformUtils.preCheckCast(getItem(b), FeedItem.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.core.performance.c.a(c.a.a, com.bytedance.android.live.core.performance.c.a("viewholder", viewHolder.getClass().toString()));
        com.bytedance.android.live.core.performance.b.a().a(c.a.a.name());
    }

    private void b(FeedItem feedItem) {
        if (feedItem == null || feedItem.item == null) {
            return;
        }
        String mixId = feedItem.item.getMixId();
        if (this.n) {
            if (this.d.get(mixId) == null) {
                this.d.put(mixId, Long.valueOf(at.b()));
            }
        } else {
            if (this.f == null) {
                this.f = new HashMap();
            }
            this.f.put(mixId, -1L);
        }
    }

    private void c(FeedItem feedItem) {
        if (feedItem == null || feedItem.item == null) {
            return;
        }
        String mixId = feedItem.item.getMixId();
        if (this.d.get(mixId) != null) {
            long longValue = ((Long) ZeusTransformUtils.preCheckCast(this.d.get(mixId), Long.class, "com.byted.broadcast.lite")).longValue();
            Long l = (Long) ZeusTransformUtils.preCheckCast(this.e.get(mixId), Long.class, "com.byted.broadcast.lite");
            if (l == null) {
                l = 0L;
            }
            this.e.put(mixId, Long.valueOf(l.longValue() + (at.b() - longValue)));
            this.d.remove(mixId);
        }
    }

    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        int b = b(viewHolder.getAdapterPosition());
        if (b < 0 || b >= b(getItemCount())) {
            return;
        }
        c((FeedItem) ZeusTransformUtils.preCheckCast(getItem(b), FeedItem.class, "com.byted.broadcast.lite"));
    }

    public void n() {
        a(this.e, true);
    }

    public void o() {
        this.a.removeCallbacksAndMessages(null);
    }

    private void a(Map<String, Long> map, boolean z) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null || map2.size() == 0) {
            return;
        }
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
            long longValue = ((Long) ZeusTransformUtils.preCheckCast(entry.getValue(), Long.class, "com.byted.broadcast.lite")).longValue();
            if (!z && longValue > 0) {
                longValue = at.b() - longValue;
            }
            a(str, longValue);
        }
        map2.clear();
    }

    private void a(String str, long j) {
        FeedItem a;
        if (j > 0 && j >= 50 && (a = a(str)) != null) {
            this.g.onNext(new Pair(a, Long.valueOf(j)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(String str, FeedItem feedItem) throws Exception {
        return (feedItem == null || feedItem.item == null || !ab.a(feedItem.item.getMixId(), str)) ? false : true;
    }

    public FeedItem a(final String str) {
        return (FeedItem) ZeusTransformUtils.preCheckCast(this.c.a(this.b, new g() { // from class: com.bytedance.android.livesdk.feed.squarefeed.a.-$$Lambda$a$yGpCNgIqAJtrXP8-ym5yZgmRKwE
            public final boolean test(Object obj) {
                boolean a;
                a = a.a(str, (FeedItem) obj);
                return a;
            }
        }), FeedItem.class, "com.byted.broadcast.lite");
    }

    /* compiled from: BaseOpenFeedAdapter.java */
    /* renamed from: com.bytedance.android.livesdk.feed.squarefeed.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static class C0109a extends DiffUtil.ItemCallback<FeedItem> {
        private C0109a() {
        }

        public /* synthetic */ boolean areContentsTheSame(Object obj, Object obj2) {
            return b((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), (FeedItem) ZeusTransformUtils.preCheckCast(obj2, FeedItem.class, "com.byted.broadcast.lite"));
        }

        public /* synthetic */ boolean areItemsTheSame(Object obj, Object obj2) {
            return a((FeedItem) ZeusTransformUtils.preCheckCast(obj, FeedItem.class, "com.byted.broadcast.lite"), (FeedItem) ZeusTransformUtils.preCheckCast(obj2, FeedItem.class, "com.byted.broadcast.lite"));
        }

        public boolean a(FeedItem feedItem, FeedItem feedItem2) {
            return feedItem.type == feedItem2.type && feedItem.type == 1003;
        }

        public boolean b(FeedItem feedItem, FeedItem feedItem2) {
            return feedItem.type == feedItem2.type && feedItem.type == 1003;
        }
    }
}
