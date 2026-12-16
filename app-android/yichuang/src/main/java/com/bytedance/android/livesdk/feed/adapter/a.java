package com.bytedance.android.livesdk.feed.adapter;

import android.os.Handler;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.e.a.c;
import com.bytedance.android.live.core.performance.c;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.at;
import com.bytedance.android.livesdk.feed.c.b;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: BaseFeedAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a extends c<FeedItem> {
    protected b a;
    private Handler b;
    private com.bytedance.android.livesdk.feed.k.c c;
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

    public a(Map<Integer, com.bytedance.android.live.core.g.b> map, b bVar) {
        this(new C0095a(), (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(androidx.recyclerview.widget.DiffUtil.ItemCallback<com.bytedance.android.live.base.model.feed.FeedItem> r3, java.util.Map<java.lang.Integer, com.bytedance.android.live.core.g.b> r4, com.bytedance.android.livesdk.feed.c.b r5) {
        /*
            r2 = this;
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Class<com.bytedance.android.livesdk.feed.c.b> r0 = com.bytedance.android.livesdk.feed.c.b.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.bytedance.android.livesdk.feed.c.b r5 = (com.bytedance.android.livesdk.feed.c.b) r5
            r2.<init>(r3, r4)
            android.os.Handler r3 = new android.os.Handler
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            r3.<init>(r4)
            r2.b = r3
            io.reactivex.subjects.PublishSubject r3 = io.reactivex.subjects.PublishSubject.create()
            r2.g = r3
            io.reactivex.subjects.PublishSubject r3 = io.reactivex.subjects.PublishSubject.create()
            r2.h = r3
            io.reactivex.subjects.PublishSubject r3 = io.reactivex.subjects.PublishSubject.create()
            r2.i = r3
            io.reactivex.subjects.PublishSubject r3 = io.reactivex.subjects.PublishSubject.create()
            r2.j = r3
            io.reactivex.subjects.PublishSubject r3 = io.reactivex.subjects.PublishSubject.create()
            r2.k = r3
            io.reactivex.subjects.PublishSubject r3 = io.reactivex.subjects.PublishSubject.create()
            r2.l = r3
            r3 = 1
            r2.n = r3
            r2.a = r5
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.d = r3
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r2.e = r3
            io.reactivex.subjects.PublishSubject<com.bytedance.android.live.base.model.feed.FeedItem> r3 = r2.h
            com.bytedance.android.livesdk.feed.a.-$$Lambda$a$gHSY7Bb6-3GUA7rP0AlihPBZEtU r4 = new com.bytedance.android.livesdk.feed.a.-$$Lambda$a$gHSY7Bb6-3GUA7rP0AlihPBZEtU
            r4.<init>()
            com.bytedance.android.livesdk.feed.a.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ r5 = new io.reactivex.functions.Consumer() { // from class: com.bytedance.android.livesdk.feed.a.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
                static {
                    /*
                        com.bytedance.android.livesdk.feed.a.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ r0 = new com.bytedance.android.livesdk.feed.a.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:com.bytedance.android.livesdk.feed.a.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ) com.bytedance.android.livesdk.feed.a.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ.INSTANCE com.bytedance.android.livesdk.feed.a.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.adapter.$$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.adapter.$$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.<init>():void");
                }

                public final void accept(java.lang.Object r1) {
                    /*
                        r0 = this;
                        java.lang.Throwable r1 = (java.lang.Throwable) r1
                        r1.printStackTrace()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.adapter.$$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.accept(java.lang.Object):void");
                }
            }
            r3.subscribe(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.adapter.a.<init>(androidx.recyclerview.widget.DiffUtil$ItemCallback, java.util.Map, com.bytedance.android.livesdk.feed.c.b):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(FeedItem feedItem) throws Exception {
        this.m = true;
    }

    public void a(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        this.c = dVar2.a();
        a(new Object[]{dVar2, this.h, this.i, this.j, this.k, this.l});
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
        if (com.bytedance.android.livesdk.feed.b.a && ((Boolean) ZeusTransformUtils.preCheckCast(LiveFeedSettings.I18N_ZHIBOZHONG_ANIMATION_TAG.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.l.onNext(j.a);
        }
    }

    public void o() {
        this.b.removeCallbacksAndMessages(null);
        if (com.bytedance.android.livesdk.feed.b.a && ((Boolean) ZeusTransformUtils.preCheckCast(LiveFeedSettings.I18N_ZHIBOZHONG_ANIMATION_TAG.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.l.onNext(j.a);
        }
    }

    public void p() {
        Map<String, Long> map = this.d;
        if (map == null || map.size() == 0) {
        }
    }

    public void q() {
        a(this.d, false);
    }

    public void c(boolean z) {
        this.n = z;
        if (!z) {
            a(this.d, false);
        } else {
            Map<String, Long> map = this.f;
            if (map != null && map.size() != 0) {
                long b = at.b();
                Iterator<Map.Entry<String, Long>> it = this.f.entrySet().iterator();
                while (it.hasNext()) {
                    this.d.put((String) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getKey(), String.class, "com.byted.broadcast.lite"), Long.valueOf(b));
                }
                this.f.clear();
                this.f = null;
            }
        }
        this.k.onNext(Boolean.valueOf(z));
    }

    public void r() {
        a(this.d, false);
    }

    public void s() {
        this.i.onNext(j.a);
        this.m = false;
    }

    public void t() {
        this.j.onNext(j.a);
        this.b.removeCallbacksAndMessages(null);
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

    public Observable<Pair<FeedItem, Long>> u() {
        return this.g;
    }

    public Observable<FeedItem> v() {
        return this.h;
    }

    public Observable<Object> w() {
        return this.i;
    }

    private void a(String str, long j) {
        FeedItem a;
        if (j > 0 && j >= 50 && (a = this.a.a(this.c, str)) != null) {
            this.g.onNext(new Pair(a, Long.valueOf(j)));
        }
    }

    public List<FeedItem> x() {
        return this.a.a(this.c).f();
    }

    public FeedItem d(int i) {
        com.bytedance.android.livesdk.feed.repository.b a = this.a.a(this.c);
        if (a == null || Lists.isEmpty(a.f()) || i < 0 || i >= a.f().size() || ((FeedItem) ZeusTransformUtils.preCheckCast(x().get(i), FeedItem.class, "com.byted.broadcast.lite")).item == null) {
            return null;
        }
        return a.b(((FeedItem) ZeusTransformUtils.preCheckCast(x().get(i), FeedItem.class, "com.byted.broadcast.lite")).item.getMixId());
    }

    /* compiled from: BaseFeedAdapter.java */
    /* renamed from: com.bytedance.android.livesdk.feed.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static class C0095a extends DiffUtil.ItemCallback<FeedItem> {
        private C0095a() {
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
