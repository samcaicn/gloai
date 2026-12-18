package com.bytedance.android.live.core.e.b_;

import androidx.lifecycle.MutableLiveData;
import androidx.paging.DataSource;
import androidx.paging.LivePagedListBuilder;
import androidx.paging.PagedList;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: LiveDataWithCacheBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d<CacheKey, V> implements a<V> {

    /* renamed from: a, reason: collision with root package name */
    private static final PagedList.Config f3342a = new PagedList.Config.Builder().setEnablePlaceholders(false).setPageSize(12).setPrefetchDistance(12).build();
    private CacheKey o;
    private com.bytedance.android.live.core.a_.b<CacheKey, V> p;
    private com.bytedance.android.live.core.a_.a<CacheKey, com.bytedance.android.live.base.model.feed.a> q;
    private com.bytedance.android.live.core.e.c_.b<V> s;

    /* renamed from: b, reason: collision with root package name */
    private MutableLiveData<com.bytedance.android.live.core.d.b> f3343b = new MutableLiveData<>();

    /* renamed from: c, reason: collision with root package name */
    private MutableLiveData<com.bytedance.android.live.core.d.b> f3344c = new MutableLiveData<>();
    private MutableLiveData<com.bytedance.android.live.core.d.b> d = new MutableLiveData<>();
    private MutableLiveData<Boolean> e = new MutableLiveData<>();
    private MutableLiveData<Boolean> f = new MutableLiveData<>();
    private PublishSubject<Object> g = PublishSubject.create();
    private PublishSubject<Object> h = PublishSubject.create();
    private PublishSubject<Object> i = PublishSubject.create();
    private volatile boolean j = false;
    private volatile boolean k = false;
    private volatile boolean l = false;
    private MutableLiveData<Integer> m = new MutableLiveData<>();
    private AtomicLong n = new AtomicLong(0);
    private PagedList.Config r = f3342a;

    public d<CacheKey, V> a(PagedList.Config config) {
        this.r = config;
        return this;
    }

    public d<CacheKey, V> a(com.bytedance.android.live.core.e.c_.b<V> bVar) {
        this.s = (com.bytedance.android.live.core.e.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.core.e.c_.b.class, "com.byted.broadcast.lite");
        return this;
    }

    public d<CacheKey, V> a(CacheKey cachekey) {
        this.o = cachekey;
        return this;
    }

    public d<CacheKey, V> a(com.bytedance.android.live.core.a_.b<CacheKey, V> bVar, com.bytedance.android.live.core.a_.a<CacheKey, com.bytedance.android.live.base.model.feed.a> aVar) {
        com.bytedance.android.live.core.a_.b<CacheKey, V> bVar2 = (com.bytedance.android.live.core.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.core.a_.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.core.a_.a<CacheKey, com.bytedance.android.live.base.model.feed.a> aVar2 = (com.bytedance.android.live.core.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.a_.a.class, "com.byted.broadcast.lite");
        this.p = bVar2;
        this.q = aVar2;
        return this;
    }

    public CacheKey i() {
        return this.o;
    }

    public com.bytedance.android.live.core.a_.b<CacheKey, V> j() {
        return this.p;
    }

    public com.bytedance.android.live.core.a_.a<CacheKey, com.bytedance.android.live.base.model.feed.a> k() {
        return this.q;
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public MutableLiveData<com.bytedance.android.live.core.d.b> a() {
        return this.f3343b;
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public MutableLiveData<com.bytedance.android.live.core.d.b> b() {
        return this.f3344c;
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public MutableLiveData<com.bytedance.android.live.core.d.b> c() {
        return this.d;
    }

    public boolean l() {
        return this.j;
    }

    public void a(boolean z) {
        this.j = z;
    }

    public void b(boolean z) {
        this.k = z;
    }

    public boolean m() {
        return this.k;
    }

    public void c(boolean z) {
        this.l = z;
    }

    public boolean n() {
        return this.l;
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public MutableLiveData<Boolean> d() {
        return this.e;
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public MutableLiveData<Boolean> e() {
        return this.f;
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public PublishSubject<Object> f() {
        return this.g;
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public PublishSubject<Object> g() {
        return this.h;
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public PublishSubject<Object> update() {
        return this.i;
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public MutableLiveData<Integer> h() {
        return this.m;
    }

    public com.bytedance.android.live.core.e.c_.b<V> o() {
        return this.s;
    }

    public long p() {
        return this.n.get();
    }

    public long q() {
        return this.n.incrementAndGet();
    }

    public com.bytedance.android.live.core.e.b<V> r() {
        DataSource.Factory<Long, V> factory = new DataSource.Factory<Long, V>() { // from class: com.bytedance.android.live.core.e.b_.d.1
            @Override // androidx.paging.DataSource.Factory
            public DataSource<Long, V> create() {
                return new com.bytedance.android.live.core.e.c_.a(d.this);
            }
        };
        return new com.bytedance.android.live.core.e.c(this, new LivePagedListBuilder(factory, this.r).setBoundaryCallback(new b(this.e, this.f)).build());
    }
}
