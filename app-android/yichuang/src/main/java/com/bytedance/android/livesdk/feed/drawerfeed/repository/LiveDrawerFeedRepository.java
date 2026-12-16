package com.bytedance.android.livesdk.feed.drawerfeed.repository;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import androidx.lifecycle.Observer;
import androidx.paging.PagedList;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.media.IPlayable;
import com.bytedance.android.live.core.a.g;
import com.bytedance.android.live.core.d.b;
import com.bytedance.android.live.core.e.b.d;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.ab;
import com.bytedance.android.livesdk.feed.a;
import com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository;
import com.bytedance.android.livesdk.feed.k.c;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.android.livesdk.feed.repository.IFeedRepository;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.u.b.i;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveDrawerFeedRepository extends BaseFeedRepository implements com.bytedance.android.livesdk.feed.a, IFeedRepository {
    protected final FeedApi a;
    protected final com.bytedance.android.live.core.a.a<c, com.bytedance.android.live.base.model.feed.a> b;
    protected IFeedRepository.a c;
    protected com.bytedance.android.livesdk.feed.k.a<com.bytedance.android.live.core.e.b<FeedItem>, com.bytedance.android.livesdk.feed.k.b> d;
    protected PublishSubject<Object> e;
    protected PublishSubject<String> f;
    protected PublishSubject<List<ImageModel>> g;
    protected PublishSubject<Pair<String, String>> h;
    protected PublishSubject<String> i;
    protected final com.bytedance.android.livesdk.feed.g.a j;
    protected com.bytedance.android.live.core.e.b<FeedItem> k;
    protected int l;
    protected final com.bytedance.android.live.core.a.a<Long, Integer> m;
    protected com.bytedance.android.livesdk.feed.c.b n;
    private a r;
    private com.bytedance.android.livesdk.feed.d.a s;
    private String t;
    private boolean u;
    private b v;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        String a(String str);
    }

    public void a(List<FeedItem> list, boolean z) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveDrawerFeedRepository(com.bytedance.android.livesdk.feed.c.b r3, com.bytedance.android.live.core.feed.FeedApi r4, com.bytedance.android.live.core.a.a<com.bytedance.android.livesdk.feed.k.c, com.bytedance.android.live.base.model.feed.a> r5, com.bytedance.android.live.core.a.b<com.bytedance.android.livesdk.feed.k.c, com.bytedance.android.live.base.model.feed.FeedItem> r6, com.bytedance.android.live.core.a.a<java.lang.Long, java.lang.Integer> r7, com.bytedance.android.livesdk.feed.g.a r8, com.bytedance.android.livesdk.feed.l.b r9, com.bytedance.android.livesdk.feed.d.a r10, com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository.b r11) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.feed.c.b> r0 = com.bytedance.android.livesdk.feed.c.b.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdk.feed.c.b r3 = (com.bytedance.android.livesdk.feed.c.b) r3
            java.lang.Class<com.bytedance.android.live.core.feed.FeedApi> r0 = com.bytedance.android.live.core.feed.FeedApi.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.live.core.feed.FeedApi r4 = (com.bytedance.android.live.core.feed.FeedApi) r4
            java.lang.Class<com.bytedance.android.live.core.a.a> r0 = com.bytedance.android.live.core.a.a.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.bytedance.android.live.core.a.a r5 = (com.bytedance.android.live.core.a.a) r5
            java.lang.Class<com.bytedance.android.live.core.a.b> r0 = com.bytedance.android.live.core.a.b.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.bytedance.android.live.core.a.b r6 = (com.bytedance.android.live.core.a.b) r6
            java.lang.Class<com.bytedance.android.live.core.a.a> r0 = com.bytedance.android.live.core.a.a.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            com.bytedance.android.live.core.a.a r7 = (com.bytedance.android.live.core.a.a) r7
            java.lang.Class<com.bytedance.android.livesdk.feed.g.a> r0 = com.bytedance.android.livesdk.feed.g.a.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            com.bytedance.android.livesdk.feed.g.a r8 = (com.bytedance.android.livesdk.feed.g.a) r8
            java.lang.Class<com.bytedance.android.livesdk.feed.l.b> r0 = com.bytedance.android.livesdk.feed.l.b.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            com.bytedance.android.livesdk.feed.l.b r9 = (com.bytedance.android.livesdk.feed.l.b) r9
            java.lang.Class<com.bytedance.android.livesdk.feed.d.a> r0 = com.bytedance.android.livesdk.feed.d.a.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            com.bytedance.android.livesdk.feed.d.a r10 = (com.bytedance.android.livesdk.feed.d.a) r10
            java.lang.Class<com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository$b> r0 = com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository.b.class
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r0, r1)
            com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository$b r11 = (com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository.b) r11
            r2.<init>(r3, r9, r6)
            io.reactivex.subjects.PublishSubject r6 = io.reactivex.subjects.PublishSubject.create()
            r2.e = r6
            io.reactivex.subjects.PublishSubject r6 = io.reactivex.subjects.PublishSubject.create()
            r2.f = r6
            io.reactivex.subjects.PublishSubject r6 = io.reactivex.subjects.PublishSubject.create()
            r2.g = r6
            io.reactivex.subjects.PublishSubject r6 = io.reactivex.subjects.PublishSubject.create()
            r2.h = r6
            io.reactivex.subjects.PublishSubject r6 = io.reactivex.subjects.PublishSubject.create()
            r2.i = r6
            r9 = -1
            r2.l = r9
            r9 = 0
            r2.u = r9
            r2.n = r3
            r2.a = r4
            r2.b = r5
            r2.m = r7
            r2.j = r8
            r2.v = r11
            r2.s = r10
            com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$AkJ-nC6kUnnr2aJhBPZCRjpxikQ r3 = new com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$AkJ-nC6kUnnr2aJhBPZCRjpxikQ
            r3.<init>()
            com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ r4 = com.bytedance.android.livesdk.feed.drawerfeed.repository.$$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE
            io.reactivex.disposables.Disposable r3 = r6.subscribe(r3, r4)
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository.<init>(com.bytedance.android.livesdk.feed.c.b, com.bytedance.android.live.core.feed.FeedApi, com.bytedance.android.live.core.a.a, com.bytedance.android.live.core.a.b, com.bytedance.android.live.core.a.a, com.bytedance.android.livesdk.feed.g.a, com.bytedance.android.livesdk.feed.l.b, com.bytedance.android.livesdk.feed.d.a, com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository$b):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(String str) throws Exception {
        this.t = str;
    }

    @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository
    public com.bytedance.android.livesdk.feed.k.a<com.bytedance.android.live.core.e.b<FeedItem>, com.bytedance.android.livesdk.feed.k.b> a(String str, Map<String, Object> map) {
        this.r = new a(str, this.a, this.j, this.n, this.h, this, this.i, this.f, o(), new a.InterfaceC0101a() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository.1
            @Override // com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository.a.InterfaceC0101a
            public void a(List<FeedItem> list, boolean z) {
                LiveDrawerFeedRepository.this.a((List<FeedItem>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), z);
            }

            @Override // com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository.a.InterfaceC0101a
            public String a(String str2) {
                return LiveDrawerFeedRepository.this.v != null ? LiveDrawerFeedRepository.this.v.a(str2) : str2;
            }
        }, this.s, this.c.a(), this.g);
        com.bytedance.android.live.core.e.b<FeedItem> r = new d().a(this.r).a(this.c.a()).a(this.p, this.b).a(new PagedList.Config.Builder().setEnablePlaceholders(false).setPageSize(c()).setInitialLoadSizeHint(c()).setPrefetchDistance(d()).build()).r();
        this.d = new com.bytedance.android.livesdk.feed.k.a<>(r, new com.bytedance.android.livesdk.feed.k.b());
        this.k = r;
        r.c().observeForever(new Observer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$ZIFt03_0zgPCTkQ5laiJx4vQDIw
            public final void onChanged(Object obj) {
                LiveDrawerFeedRepository.this.a((b) obj);
            }
        });
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.core.d.b bVar) {
        PublishSubject<Object> publishSubject;
        if (bVar == null || !bVar.c() || (publishSubject = this.e) == null) {
            return;
        }
        publishSubject.onNext(j.a);
    }

    @Override // com.bytedance.android.livesdk.feed.repository.BaseFeedRepository, com.bytedance.android.livesdk.feed.repository.IFeedRepository
    public com.bytedance.android.livesdk.feed.k.a<com.bytedance.android.live.core.e.b<FeedItem>, com.bytedance.android.livesdk.feed.k.b> query() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository
    public PublishSubject<Object> a() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository
    public Observable<String> b() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdk.feed.repository.b
    public void update(String str) {
        if (this.k == null) {
            return;
        }
        this.k.a(c(str));
    }

    public int c() {
        IFeedRepository.a aVar = this.c;
        if (aVar == null || aVar.b() <= 0) {
            return 12;
        }
        return this.c.b();
    }

    public int d() {
        IFeedRepository.a aVar = this.c;
        if (aVar == null || aVar.c() <= 0) {
            return 4;
        }
        return this.c.c();
    }

    @Override // com.bytedance.android.livesdk.feed.repository.b
    public void a(String str) {
        FeedItem b2 = b(str);
        if (b2 != null) {
            this.p.delete(j(), b2);
        }
        com.bytedance.android.live.core.e.b<FeedItem> bVar = this.k;
        if (bVar != null) {
            bVar.update();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.repository.b
    public void e() {
        this.p.c(j());
        a aVar = this.r;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(String str, FeedItem feedItem) throws Exception {
        return (feedItem == null || feedItem.item == null || !ab.a(feedItem.item.getMixId(), str)) ? false : true;
    }

    @Override // com.bytedance.android.livesdk.feed.repository.b
    public FeedItem b(final String str) {
        return (FeedItem) ZeusTransformUtils.preCheckCast(this.p.a(j(), new g() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$h4wMFQ0apoWJoGvy1ggD-0kbtqM
            public final boolean test(Object obj) {
                boolean a2;
                a2 = LiveDrawerFeedRepository.a(str, (FeedItem) obj);
                return a2;
            }
        }), FeedItem.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.repository.b
    public List<FeedItem> f() {
        return this.p.a(j());
    }

    public int c(String str) {
        return this.p.a(j(), b(str));
    }

    @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository
    public void a(IFeedRepository.a aVar) {
        this.c = (IFeedRepository.a) ZeusTransformUtils.wrapperContextForParams(aVar, IFeedRepository.a.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository
    public void a(String str, String str2) {
        this.h.onNext(new Pair(str, str2));
    }

    @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository
    public void g() {
        if (this.o != null) {
            String str = this.o.a() ? "skip" : "leave_app";
            this.o.a(j().a(), 2, str, 500L, TextUtils.equals(this.t, "enter_auto"), 0L);
            this.o.a(j().a(), 2, str, 500L, 0L);
        }
    }

    @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository
    public com.bytedance.android.livesdk.feed.c.b h() {
        return this.n;
    }

    @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository
    public void a(boolean z) {
        this.u = z;
    }

    @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository
    public void i() {
        if (this.p != null) {
            this.p.a();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.repository.BaseFeedRepository
    public c j() {
        IFeedRepository.a aVar = this.c;
        if (aVar == null) {
            throw new IllegalStateException("not call init() or params be null");
        }
        return aVar.a();
    }

    @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository
    public Observable<List<ImageModel>> k() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a implements com.bytedance.android.live.core.e.c.b<FeedItem> {
        PublishSubject<String> a;
        PublishSubject<String> b;
        private int c;
        private String d;
        private FeedApi e;
        private String f;
        private String g;
        private com.bytedance.android.livesdk.feed.g.a h;
        private InterfaceC0101a i;
        private com.bytedance.android.livesdk.feed.c.b j;
        private long k;
        private com.bytedance.android.livesdk.feed.d.a l;
        private c m;
        private com.bytedance.android.livesdk.feed.a n;
        private PublishSubject<List<ImageModel>> o;
        private final CompositeDisposable p;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bytedance.android.livesdk.feed.drawerfeed.repository.LiveDrawerFeedRepository$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public interface InterfaceC0101a {
            String a(String str);

            void a(List<FeedItem> list, boolean z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(Throwable th) throws Exception {
        }

        a(String str, FeedApi feedApi, com.bytedance.android.livesdk.feed.g.a aVar, com.bytedance.android.livesdk.feed.c.b bVar, PublishSubject<Pair<String, String>> publishSubject, com.bytedance.android.livesdk.feed.a aVar2, PublishSubject<String> publishSubject2, PublishSubject<String> publishSubject3, String str2, InterfaceC0101a interfaceC0101a, com.bytedance.android.livesdk.feed.d.a aVar3, c cVar, PublishSubject<List<ImageModel>> publishSubject4) {
            FeedApi feedApi2 = (FeedApi) ZeusTransformUtils.wrapperContextForParams(feedApi, FeedApi.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.g.a aVar4 = (com.bytedance.android.livesdk.feed.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.feed.g.a.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.c.b bVar2 = (com.bytedance.android.livesdk.feed.c.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c.b.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.a aVar5 = (com.bytedance.android.livesdk.feed.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.a.class, "com.byted.broadcast.lite");
            InterfaceC0101a interfaceC0101a2 = (InterfaceC0101a) ZeusTransformUtils.wrapperContextForParams(interfaceC0101a, InterfaceC0101a.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.d.a aVar6 = (com.bytedance.android.livesdk.feed.d.a) ZeusTransformUtils.wrapperContextForParams(aVar3, com.bytedance.android.livesdk.feed.d.a.class, "com.byted.broadcast.lite");
            this.f = "enter_auto";
            this.g = "feed_loadmore";
            this.p = new CompositeDisposable();
            this.d = str;
            this.e = feedApi2;
            this.i = interfaceC0101a2;
            this.j = bVar2;
            this.h = aVar4;
            this.l = aVar6;
            this.m = cVar;
            this.a = publishSubject2;
            this.n = aVar5;
            this.b = publishSubject3;
            this.f = str2;
            a(publishSubject.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$a$byem2135gq8e0oZN5FbD8uzt21c
                public final void accept(Object obj) {
                    LiveDrawerFeedRepository.a.this.e((Pair) obj);
                }
            }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE));
            this.o = publishSubject4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(Pair pair) throws Exception {
            if (pair.first != null) {
                this.f = (String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite");
            }
            if (pair.second != null) {
                this.g = (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, "com.byted.broadcast.lite");
            }
        }

        public Observable<Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a>> a(final boolean z, Long l, int i) {
            String str;
            Observable feed;
            a(Observable.just(1).delay(3000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$a$qld3YZyBS3G0BpMgwiN6avbfn2s
                public final void accept(Object obj) {
                    LiveDrawerFeedRepository.a.this.a((Integer) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$a$y4xU_v1RXfEIJFmyuAKI2Hi16_8
                public final void accept(Object obj) {
                    LiveDrawerFeedRepository.a.a((Throwable) obj);
                }
            }));
            i a = h.a().a(s.class);
            str = "";
            if (a != null) {
                str = (a.a().containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite") : "") + "-" + (a.a().containsKey("enter_method") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("enter_method"), String.class, "com.byted.broadcast.lite") : "");
            }
            String str2 = str;
            if (z) {
                this.n.a(a.EnumC0094a.REFRESH, this.f);
                if (this.k > 0) {
                    feed = this.e.feed(this.d, 0L, "push", str2);
                } else {
                    if (((Boolean) ZeusTransformUtils.preCheckCast(LiveFeedSettings.REFRESH_SHOW_SANDBOX_ROOM.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && k.a()) {
                        this.f = "feed_refresh_local_test";
                    }
                    feed = this.e.feed(this.d, 0L, this.f, str2);
                }
                this.a.onNext(this.f);
            } else {
                this.n.a(a.EnumC0094a.LOAD_MORE, this.g);
                feed = this.e.feed(this.i.a(this.d), l.longValue(), this.g, str2);
                this.a.onNext(this.g);
                this.b.onNext(this.g);
            }
            return feed.map(new Function() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$a$_P-wiWjHYKrtcomFiiGDYZW9dkM
                public final Object apply(Object obj) {
                    Pair a2;
                    a2 = LiveDrawerFeedRepository.a.this.a(z, (com.bytedance.android.live.network.response.a) obj);
                    return a2;
                }
            }).doOnNext(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$a$S_bnAKfFXG0ac0P2mXjOE3KS9VI
                public final void accept(Object obj) {
                    LiveDrawerFeedRepository.a.this.d((Pair) obj);
                }
            }).doOnNext(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$a$At7pgky7wYpgjQF1WyF3ckoOIOM
                public final void accept(Object obj) {
                    LiveDrawerFeedRepository.a.this.c((Pair) obj);
                }
            }).doOnNext(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$a$38Mx0jwuIPJDyn83iXkv1Fy2F4w
                public final void accept(Object obj) {
                    LiveDrawerFeedRepository.a.b((Pair) obj);
                }
            }).doOnNext(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$a$LUcWx7KoOpqbXc0o27XI88Yftvc
                public final void accept(Object obj) {
                    LiveDrawerFeedRepository.a.this.a((Pair) obj);
                }
            }).doOnError(new Consumer() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$a$ZRtSsxYvzu6qGIOERFR-027BroA
                public final void accept(Object obj) {
                    LiveDrawerFeedRepository.a.this.a(z, (Throwable) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Integer num) throws Exception {
            this.j.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Pair a(boolean z, com.bytedance.android.live.network.response.a aVar) throws Exception {
            ArrayList arrayList = new ArrayList(aVar.b);
            if (this.k != 0 && !arrayList.isEmpty()) {
                FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(arrayList.get(0), FeedItem.class, "com.byted.broadcast.lite");
                if (feedItem.item != null && feedItem.item.getId() == this.k) {
                    feedItem.repeatDisable = true;
                }
            }
            com.bytedance.android.live.base.model.feed.a aVar2 = (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(aVar.c, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite");
            if (!Lists.isEmpty(arrayList)) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    FeedItem feedItem2 = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
                    a(feedItem2, aVar2);
                    b(feedItem2, aVar2);
                }
            }
            InterfaceC0101a interfaceC0101a = this.i;
            if (interfaceC0101a != null) {
                interfaceC0101a.a(arrayList, z);
            }
            this.j.a(this.d, arrayList, aVar2, z);
            if (z) {
                this.c = arrayList.size();
            } else {
                this.c += arrayList.size();
            }
            this.n.a(z ? a.EnumC0094a.REFRESH : a.EnumC0094a.LOAD_MORE, z ? this.f : this.g, aVar2);
            return Pair.create(arrayList, aVar.c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(Pair pair) throws Exception {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.android.livesdk.feed.drawerfeed.repository.-$$Lambda$LiveDrawerFeedRepository$a$8NwN1FiQh_vqBY09m3otuSxd8DI
                @Override // java.lang.Runnable
                public final void run() {
                    LiveDrawerFeedRepository.a.this.b();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            this.j.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(Pair pair) throws Exception {
            this.k = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(Pair pair) throws Exception {
            if (pair == null || Lists.isEmpty((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite"))) {
                return;
            }
            Iterator it = ((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
                if (((com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite")).a() != null) {
                    feedItem.logPb = ((com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite")).a().toString();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Pair pair) throws Exception {
            if (pair == null || Lists.isEmpty((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite"))) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
                if (feedItem != null && feedItem.item != null && ZeusTransformUtils.instanceOf(feedItem.item, IPlayable.class) && ((IPlayable) ZeusTransformUtils.preCheckCast(feedItem.item, IPlayable.class, "com.byted.broadcast.lite")).getVideoModel() != null && ((IPlayable) ZeusTransformUtils.preCheckCast(feedItem.item, IPlayable.class, "com.byted.broadcast.lite")).getVideoModel().getCoverModel() != null) {
                    arrayList.add(((IPlayable) ZeusTransformUtils.preCheckCast(feedItem.item, IPlayable.class, "com.byted.broadcast.lite")).getVideoModel().getCoverModel());
                }
            }
            this.o.onNext(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(boolean z, Throwable th) throws Exception {
            this.n.a(z ? a.EnumC0094a.REFRESH : a.EnumC0094a.LOAD_MORE, z ? this.f : this.g, th);
        }

        private void a(FeedItem feedItem, com.bytedance.android.live.base.model.feed.a aVar) {
            if (feedItem != null && aVar != null && (feedItem.type == 1 || feedItem.type == 2)) {
                Room room = (Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite");
                if (aVar.a() != null) {
                    room.setLog_pb(aVar.a().toString());
                    if (room.getOwner() != null) {
                        room.getOwner().setLogPb(aVar.a().toString());
                    }
                }
                room.setRequestId(feedItem.resId);
            }
            if (feedItem != null && feedItem.type == 1 && ZeusTransformUtils.instanceOf(feedItem.item, Room.class)) {
                Room room2 = (Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite");
                room2.isFromRecommendCard = feedItem.isRecommendCard;
                room2.liveReason = feedItem.liveReason;
            }
        }

        private void b(FeedItem feedItem, com.bytedance.android.live.base.model.feed.a aVar) {
            if (feedItem == null || aVar == null || feedItem.type != 3) {
                return;
            }
            HotsoonAd hotsoonAd = (HotsoonAd) ZeusTransformUtils.preCheckCast(feedItem.item, HotsoonAd.class, "com.byted.broadcast.lite");
            if (aVar.a() != null) {
                hotsoonAd.setLog_pb(aVar.a().toString());
            }
            hotsoonAd.setRequestId(feedItem.resId);
        }

        public final void a(Disposable disposable) {
            this.p.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
        }

        public void a() {
            this.p.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.repository.BaseFeedRepository
    public com.bytedance.android.live.core.e.b<FeedItem> l() {
        return this.k;
    }

    private String o() {
        return this.u ? "enter_auto_from_room" : "enter_auto";
    }
}
