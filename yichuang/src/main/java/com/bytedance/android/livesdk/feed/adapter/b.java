package com.bytedance.android.livesdk.feed.adapter;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.util.Pair;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.media.Media;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.utils.am;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.feed.api.a;
import com.bytedance.android.livesdk.feed.i_;
import com.bytedance.android.livesdk.feed.k_.c;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdk.feed.ui.BannerSwipeRefreshLayout;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;

/* compiled from: FeedOwnerAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    private com.bytedance.android.livesdk.feed.adapter.a a;
    private RecyclerView b;
    private com.bytedance.android.livesdk.feed.q.a c;
    private RecyclerView.LayoutManager d;
    private RecyclerView.ItemDecoration e;
    private LifecycleOwner f;
    private i g;
    private boolean h;
    private InterfaceC0096b i;
    private BannerSwipeRefreshLayout.a j;
    private Bundle k;
    private boolean l;
    private a.InterfaceC0097a m;

    /* compiled from: FeedOwnerAdapter.java */
    /* renamed from: com.bytedance.android.livesdk.feed.a.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0096b {
        void onEnterDetail(FeedItem feedItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(Pair pair) throws Exception {
        return pair != null;
    }

    static /* synthetic */ InterfaceC0096b a(b bVar, InterfaceC0096b interfaceC0096b) {
        InterfaceC0096b interfaceC0096b2 = (InterfaceC0096b) ZeusTransformUtils.wrapperContextForParams(interfaceC0096b, InterfaceC0096b.class, "com.byted.broadcast.lite");
        bVar.i = interfaceC0096b2;
        return interfaceC0096b2;
    }

    static /* synthetic */ i a(b bVar, i iVar) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite");
        bVar.g = iVar2;
        return iVar2;
    }

    static /* synthetic */ BannerSwipeRefreshLayout.a a(b bVar, BannerSwipeRefreshLayout.a aVar) {
        BannerSwipeRefreshLayout.a aVar2 = (BannerSwipeRefreshLayout.a) ZeusTransformUtils.wrapperContextForParams(aVar, BannerSwipeRefreshLayout.a.class, "com.byted.broadcast.lite");
        bVar.j = aVar2;
        return aVar2;
    }

    public com.bytedance.android.livesdk.feed.q.a a() {
        return this.c;
    }

    private b() {
    }

    private b(LifecycleOwner lifecycleOwner, com.bytedance.android.livesdk.feed.adapter.a aVar, RecyclerView recyclerView, com.bytedance.android.livesdk.feed.q.a aVar2) {
        this.f = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        this.a = aVar;
        this.b = recyclerView;
        this.c = aVar2;
    }

    public void b() {
        c();
    }

    void c() {
        this.a.a(new d() { // from class: com.bytedance.android.livesdk.feed.a.b.1
            @Override // com.bytedance.android.livesdk.feed.adapter.d
            public c a() {
                return b.this.c.q();
            }

            @Override // com.bytedance.android.livesdk.feed.adapter.d
            public BannerSwipeRefreshLayout.a b() {
                return b.this.j;
            }
        });
        this.b.setAdapter(this.a);
        this.b.setLayoutManager(this.d);
        this.b.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.bytedance.android.livesdk.feed.a.b.2
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i == 0) {
                    b.this.a.n();
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (ZeusTransformUtils.instanceOf(layoutManager, StaggeredGridLayoutManager.class)) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, StaggeredGridLayoutManager.class, "com.byted.broadcast.lite");
                        int[] findFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions((int[]) null);
                        if (findFirstVisibleItemPositions[0] < 0 || findFirstVisibleItemPositions[0] >= 3) {
                            return;
                        }
                        staggeredGridLayoutManager.invalidateSpanAssignments();
                        return;
                    }
                    return;
                }
                b.this.a.o();
            }

            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (i > 0 || i2 > 0) {
                    b.this.a.o();
                }
            }
        });
        RecyclerView.ItemDecoration itemDecoration = this.e;
        if (itemDecoration != null) {
            this.b.addItemDecoration(itemDecoration);
        }
        this.a.a(this.c);
        this.a.u().filter(new Predicate() { // from class: com.bytedance.android.livesdk.feed.a.-$$Lambda$b$kCwBQ-T3IBjpGyuKGo-0AAaHKdg
            public final boolean test(Object obj) {
                boolean b;
                b = b.b((Pair) obj);
                return b;
            }
        }).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.a.-$$Lambda$b$XfUIS4dJwull5ZldMgTEFD1DJCE
            public final void accept(Object obj) {
                b.this.a((Pair) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.a.-$$Lambda$b$KxO_x4qerFZTnqUc6nOmYSePkmk
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        });
        this.a.v().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.a.-$$Lambda$b$WWMYgs0Z5H5HEI0GBNirzXWemVQ
            public final void accept(Object obj) {
                b.this.a((FeedItem) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.a.-$$Lambda$b$elwcukPujStyz9qg6Ak67_75Ybw
            public final void accept(Object obj) {
                b.b((Throwable) obj);
            }
        });
        this.a.w().subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.a.-$$Lambda$b$gR815Z9pDjb11kcytPvkdiGOdO0
            public final void accept(Object obj) {
                b.this.a(obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.a.-$$Lambda$b$dTi6P5UYabvEhghxDjXgFsl23oY
            public final void accept(Object obj) {
                b.a((Throwable) obj);
            }
        });
        this.c.l();
        this.c.t().a(this.f);
        this.c.s().observeForever(new Observer() { // from class: com.bytedance.android.livesdk.feed.a.-$$Lambda$b$MIIVAi6Gdm_5Lh16QJA6HZKjEAA
            public final void onChanged(Object obj) {
                b.this.a((Integer) obj);
            }
        });
        this.c.u().observe(this.f, new Observer() { // from class: com.bytedance.android.livesdk.feed.a.-$$Lambda$b$9TReE35ha-Sh21AV-3HFhhdunY4
            public final void onChanged(Object obj) {
                b.this.a((h.a) obj);
            }
        });
        this.c.x().observe(this.f, new Observer() { // from class: com.bytedance.android.livesdk.feed.a.-$$Lambda$b$gEdF0ShYV7ucWg5Jdp7N88Xyzo8
            public final void onChanged(Object obj) {
                b.this.a((BaseFeedRepository.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Pair pair) throws Exception {
        i iVar = this.g;
        if (iVar != null) {
            iVar.a((FeedItem) ZeusTransformUtils.preCheckCast(pair.first, FeedItem.class, "com.byted.broadcast.lite"), ((Long) ZeusTransformUtils.preCheckCast(pair.second, Long.class, "com.byted.broadcast.lite")).longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(FeedItem feedItem) throws Exception {
        this.l = true;
        if (feedItem != null && ZeusTransformUtils.instanceOf(feedItem.item, Media.class)) {
            this.a.r();
        }
        InterfaceC0096b interfaceC0096b = this.i;
        if (interfaceC0096b != null) {
            interfaceC0096b.onEnterDetail(feedItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Object obj) throws Exception {
        d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Integer num) {
        RecyclerView recyclerView;
        if (num == null || (recyclerView = this.b) == null) {
            return;
        }
        am.a(recyclerView, 0);
        if (this.c.w()) {
            am.a(this.b, num.intValue());
        } else {
            this.b.scrollToPosition(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(h.a aVar) {
        if (this.h && !this.l) {
            this.c.a("enter_auto");
        }
        if (aVar != h.a.a || this.l) {
            return;
        }
        com.bytedance.android.live.core.d.b bVar = (com.bytedance.android.live.core.d.b) ZeusTransformUtils.preCheckCast(this.c.b().getValue(), com.bytedance.android.live.core.d.b.class, "com.byted.broadcast.lite");
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.c.h().getValue(), Boolean.class, "com.byted.broadcast.lite");
        boolean z = true;
        boolean z2 = bVar != null && bVar.b();
        if (bool != null && !bool.booleanValue()) {
            z = false;
        }
        if (z2 && z) {
            this.c.a("enter_auto");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BaseFeedRepository.a aVar) {
        if (aVar == BaseFeedRepository.a.START) {
            this.a.p();
        }
        if (aVar == BaseFeedRepository.a.SUCCESS) {
            this.a.q();
            this.b.scrollToPosition(0);
        }
        a.InterfaceC0097a interfaceC0097a = this.m;
        if (interfaceC0097a == null || aVar == null) {
            return;
        }
        interfaceC0097a.a(aVar.ordinal());
    }

    private void d() {
        this.l = false;
        if (this.c != null) {
            String str = "";
            String reqFrom = e.a(m.class) != null ? ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getLiveOntologyRecord().getReqFrom() : "";
            if (!TextUtils.isEmpty(reqFrom)) {
                str = reqFrom + "_";
            }
            this.c.b(null, str + "feed_loadmore");
        }
    }

    /* compiled from: FeedOwnerAdapter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        private com.bytedance.android.livesdk.feed.adapter.a a;
        private RecyclerView b;
        private com.bytedance.android.livesdk.feed.q.a c;
        private RecyclerView.LayoutManager d;
        private int e = 2;
        private RecyclerView.ItemDecoration f;
        private LifecycleOwner g;
        private boolean h;
        private i i;
        private InterfaceC0096b j;
        private BannerSwipeRefreshLayout.a k;
        private Bundle l;

        public a() {
            StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, 1);
            staggeredGridLayoutManager.setGapStrategy(0);
            this.d = staggeredGridLayoutManager;
        }

        public a a(com.bytedance.android.livesdk.feed.adapter.a aVar) {
            this.a = aVar;
            return this;
        }

        public a a(RecyclerView recyclerView) {
            this.b = recyclerView;
            return this;
        }

        public a a(com.bytedance.android.livesdk.feed.q.a aVar) {
            this.c = aVar;
            return this;
        }

        public a a(LifecycleOwner lifecycleOwner) {
            this.g = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(RecyclerView.ItemDecoration itemDecoration) {
            this.f = itemDecoration;
            return this;
        }

        public a a(RecyclerView.LayoutManager layoutManager) {
            this.d = layoutManager;
            return this;
        }

        public a a(boolean z) {
            this.h = z;
            return this;
        }

        public a a(int i) {
            this.e = i;
            return this;
        }

        public a a(i iVar) {
            this.i = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(InterfaceC0096b interfaceC0096b) {
            this.j = (InterfaceC0096b) ZeusTransformUtils.wrapperContextForParams(interfaceC0096b, InterfaceC0096b.class, "com.byted.broadcast.lite");
            return this;
        }

        public a a(BannerSwipeRefreshLayout.a aVar) {
            this.k = (BannerSwipeRefreshLayout.a) ZeusTransformUtils.wrapperContextForParams(aVar, BannerSwipeRefreshLayout.a.class, "com.byted.broadcast.lite");
            return this;
        }

        public b a() {
            RecyclerView recyclerView = this.b;
            if (recyclerView == null) {
                throw new IllegalStateException("recyclerView must not be null");
            }
            recyclerView.setItemAnimator((RecyclerView.ItemAnimator) null);
            com.bytedance.android.livesdk.feed.adapter.a aVar = this.a;
            if (aVar == null) {
                throw new IllegalStateException("adapter must not be null");
            }
            com.bytedance.android.livesdk.feed.q.a aVar2 = this.c;
            if (aVar2 == null) {
                throw new IllegalStateException("viewModel must not be null");
            }
            LifecycleOwner lifecycleOwner = this.g;
            if (lifecycleOwner == null) {
                throw new IllegalStateException("lifecycleOwner must not be null");
            }
            b bVar = new b(lifecycleOwner, aVar, this.b, aVar2);
            bVar.d = this.d;
            if (ZeusTransformUtils.instanceOf(this.d, StaggeredGridLayoutManager.class)) {
                ((StaggeredGridLayoutManager) ZeusTransformUtils.preCheckCast(this.d, StaggeredGridLayoutManager.class, "com.byted.broadcast.lite")).setSpanCount(this.e);
            }
            b.a(bVar, this.j);
            bVar.e = this.f;
            bVar.h = this.h;
            b.a(bVar, this.i);
            b.a(bVar, this.k);
            bVar.k = this.l;
            return bVar;
        }
    }
}
