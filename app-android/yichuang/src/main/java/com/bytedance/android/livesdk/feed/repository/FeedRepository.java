package com.bytedance.android.livesdk.feed.repository;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import androidx.lifecycle.Observer;
import androidx.paging.PagedList;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.media.IPlayable;
import com.bytedance.android.live.core.a_.g;
import com.bytedance.android.live.core.e.b_.d;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.ab;
import com.bytedance.android.livesdk.feed.a;
import com.bytedance.android.livesdk.feed.k_.c;
import com.bytedance.android.livesdk.feed.repository.FeedRepository;
import com.bytedance.android.livesdk.feed.repository.IFeedRepository;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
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
public class FeedRepository extends BaseFeedRepository implements com.bytedance.android.livesdk.feed.a, IFeedRepository {
    protected final FeedApi a;
    protected final com.bytedance.android.live.core.a_.a<c, com.bytedance.android.live.base.model.feed.a> b;
    protected IFeedRepository.a c;
    protected com.bytedance.android.livesdk.feed.k_.a<com.bytedance.android.live.core.e.b<FeedItem>, com.bytedance.android.livesdk.feed.k_.b> d;
    protected PublishSubject<Object> e;
    protected PublishSubject<String> f;
    protected PublishSubject<List<ImageModel>> g;
    protected PublishSubject<Pair<String, String>> h;
    protected PublishSubject<String> i;
    protected final com.bytedance.android.livesdk.feed.g_.a j;
    protected com.bytedance.android.live.core.e.b<FeedItem> k;
    protected int l;
    protected final com.bytedance.android.live.core.a_.a<Long, Integer> m;
    protected com.bytedance.android.livesdk.feed.c_.b n;
    private a r;
    private com.bytedance.android.livesdk.feed.d_.a s;
    private String t;
    private boolean u;

    public void a(List<FeedItem> list, boolean z) {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FeedRepository(com.bytedance.android.livesdk.feed.c_.b r3, com.bytedance.android.live.core.feed.FeedApi r4, com.bytedance.android.live.core.a_.a<com.bytedance.android.livesdk.feed.k_.c, com.bytedance.android.live.base.model.feed.a> r5, com.bytedance.android.live.core.a_.b<com.bytedance.android.livesdk.feed.k_.c, com.bytedance.android.live.base.model.feed.FeedItem> r6, com.bytedance.android.live.core.a_.a<java.lang.Long, java.lang.Integer> r7, com.bytedance.android.livesdk.feed.g_.a r8, com.bytedance.android.livesdk.feed.l_.b r9, com.bytedance.android.livesdk.feed.d_.a r10) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.feed.c_.b> r0 = com.bytedance.android.livesdk.feed.c_.b.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdk.feed.c_.b r3 = (com.bytedance.android.livesdk.feed.c_.b) r3
            java.lang.Class<com.bytedance.android.live.core.feed.FeedApi> r0 = com.bytedance.android.live.core.feed.FeedApi.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.live.core.feed.FeedApi r4 = (com.bytedance.android.live.core.feed.FeedApi) r4
            java.lang.Class<com.bytedance.android.live.core.a_.a> r0 = com.bytedance.android.live.core.a_.a.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.bytedance.android.live.core.a_.a r5 = (com.bytedance.android.live.core.a_.a) r5
            java.lang.Class<com.bytedance.android.live.core.a_.b> r0 = com.bytedance.android.live.core.a_.b.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.bytedance.android.live.core.a_.b r6 = (com.bytedance.android.live.core.a_.b) r6
            java.lang.Class<com.bytedance.android.live.core.a_.a> r0 = com.bytedance.android.live.core.a_.a.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            com.bytedance.android.live.core.a_.a r7 = (com.bytedance.android.live.core.a_.a) r7
            java.lang.Class<com.bytedance.android.livesdk.feed.g_.a> r0 = com.bytedance.android.livesdk.feed.g_.a.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            com.bytedance.android.livesdk.feed.g_.a r8 = (com.bytedance.android.livesdk.feed.g_.a) r8
            java.lang.Class<com.bytedance.android.livesdk.feed.l_.b> r0 = com.bytedance.android.livesdk.feed.l_.b.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            com.bytedance.android.livesdk.feed.l_.b r9 = (com.bytedance.android.livesdk.feed.l_.b) r9
            java.lang.Class<com.bytedance.android.livesdk.feed.d_.a> r0 = com.bytedance.android.livesdk.feed.d_.a.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            com.bytedance.android.livesdk.feed.d_.a r10 = (com.bytedance.android.livesdk.feed.d_.a) r10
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
            r2.s = r10
            com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$CT9ThuMmknM8K1UpHW7gjHiqgl4 r3 = new com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$CT9ThuMmknM8K1UpHW7gjHiqgl4
            r3.<init>()
            com.bytedance.android.livesdk.feed.repository.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ r4 = com.bytedance.android.livesdk.feed.repository.$$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE
            io.reactivex.disposables.Disposable r3 = r6.subscribe(r3, r4)
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.repository.FeedRepository.<init>(com.bytedance.android.livesdk.feed.c_.b, com.bytedance.android.live.core.feed.FeedApi, com.bytedance.android.live.core.a_.a, com.bytedance.android.live.core.a_.b, com.bytedance.android.live.core.a_.a, com.bytedance.android.livesdk.feed.g_.a, com.bytedance.android.livesdk.feed.l_.b, com.bytedance.android.livesdk.feed.d_.a):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(String str) throws Exception {
        this.t = str;
    }

    @Override // com.bytedance.android.livesdk.feed.repository.IFeedRepository
    public com.bytedance.android.livesdk.feed.k_.a<com.bytedance.android.live.core.e.b<FeedItem>, com.bytedance.android.livesdk.feed.k_.b> a(String str, Map<String, Object> map) {
        this.r = new a(str, this.a, this.j, this.n, this.h, this, this.i, this.f, o(), new a.InterfaceC0108a() { // from class: com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$kAPzoCfnKCYoz5ez4eqE8b-J0Bc
            @Override // com.bytedance.android.livesdk.feed.repository.FeedRepository.a.InterfaceC0108a
            public final void onItemGet(List list, boolean z) {
                FeedRepository.this.b(list, z);
            }
        }, this.s, this.c.a(), this.g, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.core.e.b<FeedItem> r = new d().a(this.r).a(this.c.a()).a(this.p, this.b).a(new PagedList.Config.Builder().setEnablePlaceholders(false).setPageSize(c()).setInitialLoadSizeHint(c()).setPrefetchDistance(d()).build()).r();
        this.d = new com.bytedance.android.livesdk.feed.k_.a<>(r, new com.bytedance.android.livesdk.feed.k_.b());
        this.k = r;
        r.c().observeForever(new Observer() { // from class: com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$9WGU7bUq3om_MZAwvI4gIqdaaiY
            public final void onChanged(Object obj) {
                FeedRepository.this.a((com.bytedance.android.live.core.d.b) obj);
            }
        });
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(List list, boolean z) {
        a((List<FeedItem>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), z);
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
    public com.bytedance.android.livesdk.feed.k_.a<com.bytedance.android.live.core.e.b<FeedItem>, com.bytedance.android.livesdk.feed.k_.b> query() {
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
        FeedItem b = b(str);
        if (b != null) {
            this.p.delete(j(), b);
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
        return (FeedItem) ZeusTransformUtils.preCheckCast(this.p.a(j(), new g() { // from class: com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$iNhGnmCdyllOXr2e6ERprkSIl7I
            public final boolean test(Object obj) {
                boolean a2;
                a2 = FeedRepository.a(str, (FeedItem) obj);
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
    public com.bytedance.android.livesdk.feed.c_.b h() {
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

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a implements com.bytedance.android.live.core.e.c_.b<FeedItem> {
        PublishSubject<String> a;
        PublishSubject<String> b;
        private int c;
        private String d;
        private Map<String, Object> e;
        private FeedApi f;
        private String g;
        private String h;
        private com.bytedance.android.livesdk.feed.g_.a i;
        private InterfaceC0108a j;
        private com.bytedance.android.livesdk.feed.c_.b k;
        private long l;
        private com.bytedance.android.livesdk.feed.d_.a m;
        private c n;
        private com.bytedance.android.livesdk.feed.a o;
        private PublishSubject<List<ImageModel>> p;
        private final CompositeDisposable q;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.bytedance.android.livesdk.feed.repository.FeedRepository$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public interface InterfaceC0108a {
            void onItemGet(List<FeedItem> list, boolean z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(Throwable th) throws Exception {
        }

        a(String str, FeedApi feedApi, com.bytedance.android.livesdk.feed.g_.a aVar, com.bytedance.android.livesdk.feed.c_.b bVar, PublishSubject<Pair<String, String>> publishSubject, com.bytedance.android.livesdk.feed.a aVar2, PublishSubject<String> publishSubject2, PublishSubject<String> publishSubject3, String str2, InterfaceC0108a interfaceC0108a, com.bytedance.android.livesdk.feed.d_.a aVar3, c cVar, PublishSubject<List<ImageModel>> publishSubject4, Map<String, Object> map) {
            FeedApi feedApi2 = (FeedApi) ZeusTransformUtils.wrapperContextForParams(feedApi, FeedApi.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.g_.a aVar4 = (com.bytedance.android.livesdk.feed.g_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.feed.g_.a.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.c_.b bVar2 = (com.bytedance.android.livesdk.feed.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.livesdk.feed.c_.b.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.a aVar5 = (com.bytedance.android.livesdk.feed.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.bytedance.android.livesdk.feed.a.class, "com.byted.broadcast.lite");
            InterfaceC0108a interfaceC0108a2 = (InterfaceC0108a) ZeusTransformUtils.wrapperContextForParams(interfaceC0108a, InterfaceC0108a.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.feed.d_.a aVar6 = (com.bytedance.android.livesdk.feed.d_.a) ZeusTransformUtils.wrapperContextForParams(aVar3, com.bytedance.android.livesdk.feed.d_.a.class, "com.byted.broadcast.lite");
            Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            this.g = "enter_auto";
            this.h = "feed_loadmore";
            this.q = new CompositeDisposable();
            this.d = str;
            this.f = feedApi2;
            this.j = interfaceC0108a2;
            this.k = bVar2;
            this.i = aVar4;
            this.m = aVar6;
            this.n = cVar;
            this.a = publishSubject2;
            this.o = aVar5;
            this.b = publishSubject3;
            this.g = str2;
            this.e = map2;
            a(publishSubject.subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$a$kcPZSYn7Q011ObsuJYRisey24wU
                public final void accept(Object obj) {
                    FeedRepository.a.this.e((Pair) obj);
                }
            }, $$Lambda$lWHeFLNpgoRF5McqX9gHqhQJaQ.INSTANCE));
            this.p = publishSubject4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(Pair pair) throws Exception {
            if (pair.first != null) {
                this.g = (String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite");
            }
            if (pair.second != null) {
                this.h = (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, "com.byted.broadcast.lite");
            }
        }

        public Observable<Pair<List<FeedItem>, com.bytedance.android.live.base.model.feed.a>> a(final boolean z, Long l, int i) {
            String str;
            Observable feed;
            a(Observable.just(1).delay(3000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$a$Z_liT_U2jj619ehQm8WjZxsNAlo
                public final void accept(Object obj) {
                    FeedRepository.a.this.a((Integer) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$a$L3cPDwkDFFtk58x2n-OI3tluNOs
                public final void accept(Object obj) {
                    FeedRepository.a.a((Throwable) obj);
                }
            }));
            i a = h.a().a(s.class);
            str = "";
            if (a != null) {
                str = (a.a().containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite") : "") + "-" + (a.a().containsKey("enter_method") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("enter_method"), String.class, "com.byted.broadcast.lite") : "");
            }
            String str2 = str;
            if (z) {
                this.o.a(a.EnumC0094a.REFRESH, this.g);
                if (this.l > 0) {
                    feed = this.f.feed(this.d, 0L, "push", str2, this.e);
                } else {
                    if (((Boolean) ZeusTransformUtils.preCheckCast(LiveFeedSettings.REFRESH_SHOW_SANDBOX_ROOM.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && k.a()) {
                        this.g = "feed_refresh_local_test";
                    }
                    feed = this.f.feed(this.d, 0L, this.g, str2, this.e);
                }
                this.a.onNext(this.g);
            } else {
                this.o.a(a.EnumC0094a.LOAD_MORE, this.h);
                feed = this.f.feed(this.d, l.longValue(), this.h, str2, this.e);
                this.a.onNext(this.h);
                this.b.onNext(this.h);
            }
            return feed.map(new Function() { // from class: com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$a$KQJ2r6FaBIC9L2vY-IkRZZyuI7s
                public final Object apply(Object obj) {
                    Pair a2;
                    a2 = FeedRepository.a.this.a(z, (com.bytedance.android.live.network.response.a) obj);
                    return a2;
                }
            }).doOnNext(new Consumer() { // from class: com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$a$os2CkaywnWws7woWROu0srVfWpo
                public final void accept(Object obj) {
                    FeedRepository.a.this.d((Pair) obj);
                }
            }).doOnNext(new Consumer() { // from class: com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$a$9v4A7Cko-hvERCWuujq1yDzALzU
                public final void accept(Object obj) {
                    FeedRepository.a.this.c((Pair) obj);
                }
            }).doOnNext(new Consumer() { // from class: com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$a$w7fqWEx7dx_O83yEWE9UFvk5FbE
                public final void accept(Object obj) {
                    FeedRepository.a.b((Pair) obj);
                }
            }).doOnNext(new Consumer() { // from class: com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$a$QSsYeGQ45g4ImojVCUVMIZXHiG4
                public final void accept(Object obj) {
                    FeedRepository.a.this.a((Pair) obj);
                }
            }).doOnError(new Consumer() { // from class: com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$a$pMIWW98j9VZLMBfYdizuLVtoriY
                public final void accept(Object obj) {
                    FeedRepository.a.this.a(z, (Throwable) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(Integer num) throws Exception {
            this.k.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Pair a(boolean z, com.bytedance.android.live.network.response.a aVar) throws Exception {
            ArrayList arrayList = new ArrayList(aVar.b);
            if (this.l != 0 && !arrayList.isEmpty()) {
                FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(arrayList.get(0), FeedItem.class, "com.byted.broadcast.lite");
                if (feedItem.item != null && feedItem.item.getId() == this.l) {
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
            InterfaceC0108a interfaceC0108a = this.j;
            if (interfaceC0108a != null) {
                interfaceC0108a.onItemGet(arrayList, z);
            }
            this.k.a(this.d, arrayList, aVar2, z);
            if (z) {
                this.c = arrayList.size();
            } else {
                this.c += arrayList.size();
            }
            this.o.a(z ? a.EnumC0094a.REFRESH : a.EnumC0094a.LOAD_MORE, z ? this.g : this.h, aVar2);
            return Pair.create(arrayList, aVar.c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(Pair pair) throws Exception {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.android.livesdk.feed.repository.-$$Lambda$FeedRepository$a$CoSwzqOJNpWdaPAmxPf1roZJRoQ
                @Override // java.lang.Runnable
                public final void run() {
                    FeedRepository.a.this.b();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            this.k.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(Pair pair) throws Exception {
            this.l = 0L;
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
            this.p.onNext(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(boolean z, Throwable th) throws Exception {
            this.o.a(z ? a.EnumC0094a.REFRESH : a.EnumC0094a.LOAD_MORE, z ? this.g : this.h, th);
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
            this.q.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
        }

        public void a() {
            this.q.clear();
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
