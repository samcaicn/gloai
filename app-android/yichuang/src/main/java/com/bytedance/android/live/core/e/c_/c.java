package com.bytedance.android.live.core.e.c_;

import android.util.Log;
import android.util.Pair;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.DataSource;
import androidx.paging.PageKeyedDataSource;
import com.bytedance.android.live.core.e.b_.d;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RxCacheDataSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class c<DataKey, V, CacheKey> extends PageKeyedDataSource<DataKey, V> implements DataSource.InvalidatedCallback {

    /* renamed from: a, reason: collision with root package name */
    protected CacheKey f3348a;

    /* renamed from: b, reason: collision with root package name */
    protected com.bytedance.android.live.core.a_.b<CacheKey, V> f3349b;

    /* renamed from: c, reason: collision with root package name */
    protected com.bytedance.android.live.core.a_.a<CacheKey, com.bytedance.android.live.base.model.feed.a> f3350c;
    protected MutableLiveData<com.bytedance.android.live.core.d.b> d;
    protected MutableLiveData<com.bytedance.android.live.core.d.b> e;
    protected MutableLiveData<com.bytedance.android.live.core.d.b> f;
    protected MutableLiveData<Boolean> g;
    protected MutableLiveData<Boolean> h;
    private final d<CacheKey, V> i;
    private long j;
    private Runnable k;
    private final CompositeDisposable l = new CompositeDisposable();

    public abstract Observable<Pair<List<V>, com.bytedance.android.live.base.model.feed.a>> a(boolean z, DataKey datakey, int i);

    public abstract DataKey b(com.bytedance.android.live.base.model.feed.a aVar);

    @Override // androidx.paging.PageKeyedDataSource
    public void loadBefore(PageKeyedDataSource.LoadParams<DataKey> loadParams, PageKeyedDataSource.LoadCallback<DataKey, V> loadCallback) {
    }

    public void a(Disposable disposable) {
        this.l.add((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }

    public c(final d<CacheKey, V> dVar) {
        this.f3348a = dVar.i();
        this.f3349b = dVar.j();
        this.f3350c = dVar.k();
        this.e = dVar.b();
        this.d = dVar.a();
        this.f = dVar.c();
        this.g = dVar.d();
        this.h = dVar.e();
        this.i = dVar;
        this.j = dVar.q();
        a(dVar.g().subscribe(new Consumer() { // from class: com.bytedance.android.live.core.e.c_.-$$Lambda$c$xZ-s-R0hgkfiO_BL6TEmBmoy7YY
            public final void accept(Object obj) {
                c.this.a(obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.core.e.c_.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        }));
        a(dVar.f().observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.core.e.c_.-$$Lambda$c$VAWmsMJHdAsJzWtl0CjwB1-9oS8
            public final void accept(Object obj) {
                c.this.b(dVar, obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.core.e.c_.-$$Lambda$lWHeFLNpgoRF5Mc-qX9gHqhQJaQ
            public final void accept(Object obj) {
                ((Throwable) obj).printStackTrace();
            }
        }));
        a(dVar.update().subscribe(new Consumer() { // from class: com.bytedance.android.live.core.e.c_.-$$Lambda$c$dBg5ygeBf61d4b2hyP7HuLci2_U
            public final void accept(Object obj) {
                c.this.a(dVar, obj);
            }
        }));
        addInvalidatedCallback(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Object obj) throws Exception {
        Runnable runnable = this.k;
        if (runnable != null) {
            runnable.run();
            this.k = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(d dVar, Object obj) throws Exception {
        if (d()) {
            return;
        }
        if (dVar.m()) {
            Log.d("RxCacheDataSource", "called refresh, but paging not rebuild data source");
        }
        dVar.b(true);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar, Object obj) throws Exception {
        if (e()) {
            return;
        }
        dVar.c(true);
        invalidate();
    }

    @Override // androidx.paging.DataSource.InvalidatedCallback
    public void onInvalidated() {
        this.l.clear();
        removeInvalidatedCallback(this);
    }

    @Override // androidx.paging.PageKeyedDataSource
    /* renamed from: loadInitial, reason: merged with bridge method [inline-methods] */
    public void a(PageKeyedDataSource.LoadInitialParams<DataKey> loadInitialParams, PageKeyedDataSource.LoadInitialCallback<DataKey, V> loadInitialCallback) {
        if (!c()) {
            Log.d("RxCacheDataSource", "load initial not my generation ");
            return;
        }
        if (this.i.m()) {
            this.i.b(false);
            this.i.a(true);
        }
        boolean n = this.i.n();
        if (n) {
            this.f.postValue(com.bytedance.android.live.core.d.b.f3314c);
        } else {
            this.e.postValue(com.bytedance.android.live.core.d.b.f3314c);
        }
        this.d.postValue(com.bytedance.android.live.core.d.b.f3314c);
        this.g.postValue(true);
        this.k = null;
        List<V> a2 = this.f3349b.a(this.f3348a);
        if (!Lists.isEmpty(a2)) {
            com.bytedance.android.live.base.model.feed.a aVar = (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(this.f3350c.a(this.f3348a), com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite");
            loadInitialCallback.onResult(new ArrayList(a2), null, b(aVar));
            if (d()) {
                a(a(true, (boolean) null, loadInitialParams.requestedLoadSize), loadInitialParams, loadInitialCallback);
            } else {
                this.h.postValue(false);
                this.g.postValue(Boolean.valueOf(b(aVar) != null));
                if (n) {
                    this.f.postValue(com.bytedance.android.live.core.d.b.d);
                } else {
                    this.e.postValue(com.bytedance.android.live.core.d.b.d);
                }
                this.d.postValue(com.bytedance.android.live.core.d.b.d);
            }
        } else {
            a(a(true, (boolean) null, loadInitialParams.requestedLoadSize), loadInitialParams, loadInitialCallback);
        }
        if (n) {
            this.i.c(false);
        }
    }

    private void a(Observable<Pair<List<V>, com.bytedance.android.live.base.model.feed.a>> observable, final PageKeyedDataSource.LoadInitialParams<DataKey> loadInitialParams, final PageKeyedDataSource.LoadInitialCallback<DataKey, V> loadInitialCallback) {
        if (observable == null) {
            this.e.postValue(com.bytedance.android.live.core.d.b.d);
            this.d.postValue(com.bytedance.android.live.core.d.b.d);
        } else {
            a(observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.core.e.c_.-$$Lambda$c$hyxGpNntY874cswjG8pr6WNSrkY
                public final void accept(Object obj) {
                    c.this.a(loadInitialCallback, (Pair) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.core.e.c_.-$$Lambda$c$jkakdpAGzaqI9o2Em82xKOXUaVU
                public final void accept(Object obj) {
                    c.this.a(loadInitialParams, loadInitialCallback, (Throwable) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PageKeyedDataSource.LoadInitialCallback loadInitialCallback, Pair pair) throws Exception {
        this.e.postValue(com.bytedance.android.live.core.d.b.d);
        this.d.postValue(com.bytedance.android.live.core.d.b.d);
        if (!c()) {
            Log.d("RxCacheDataSource", "on data not my generation ");
            if (d()) {
                this.i.a(false);
                return;
            }
            return;
        }
        DataKey b2 = b((com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite"));
        this.g.postValue(Boolean.valueOf(b2 != null));
        boolean z = Lists.isEmpty(this.f3349b.a(this.f3348a)) && Lists.isEmpty((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite"));
        if (d() && !z) {
            a();
            a((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite"));
            invalidate();
            this.h.postValue(false);
            return;
        }
        if (!Lists.isEmpty((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite"))) {
            b();
        }
        List<V> a2 = a((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite"));
        this.h.postValue(Boolean.valueOf(Lists.isEmpty(a2)));
        loadInitialCallback.onResult(a2, null, b2);
        this.i.a(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(final PageKeyedDataSource.LoadInitialParams loadInitialParams, final PageKeyedDataSource.LoadInitialCallback loadInitialCallback, Throwable th) throws Exception {
        this.i.a(false);
        this.e.postValue(com.bytedance.android.live.core.d.b.a(th));
        this.d.postValue(com.bytedance.android.live.core.d.b.a(th));
        j.b().a("ttlive_feed_error", "feed 刷新失败", th);
        if (!c()) {
            Log.d("RxCacheDataSource", "exception not my generation " + th.getMessage());
            th.printStackTrace();
            return;
        }
        if (d()) {
            a();
            this.k = new Runnable() { // from class: com.bytedance.android.live.core.e.c_.-$$Lambda$NmJupUP_19hDvDKyypH-A9LtEIA
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.invalidate();
                }
            };
        } else {
            this.k = new Runnable() { // from class: com.bytedance.android.live.core.e.c_.-$$Lambda$c$4sW4dor1Jm8yh-FNI3NnoCR8fmc
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.a(loadInitialParams, loadInitialCallback);
                }
            };
        }
    }

    private void a() {
        if (d()) {
            b();
            this.i.a(false);
        }
    }

    private void b() {
        this.f3349b.c(this.f3348a);
        this.f3350c.delete(this.f3348a);
    }

    private boolean c() {
        boolean z;
        synchronized (this.i) {
            z = this.j == this.i.p();
        }
        return z;
    }

    private boolean d() {
        return this.i.l();
    }

    private boolean e() {
        return this.d.getValue() != null && this.d.getValue() == com.bytedance.android.live.core.d.b.f3314c;
    }

    @Override // androidx.paging.PageKeyedDataSource
    /* renamed from: loadAfter, reason: merged with bridge method [inline-methods] */
    public void a(final PageKeyedDataSource.LoadParams<DataKey> loadParams, final PageKeyedDataSource.LoadCallback<DataKey, V> loadCallback) {
        if (d()) {
            return;
        }
        this.d.postValue(com.bytedance.android.live.core.d.b.f3314c);
        this.k = null;
        a(a(false, (boolean) loadParams.key, loadParams.requestedLoadSize).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.core.e.c_.-$$Lambda$c$81JzEaDyPshzbjzsB_N2BP3pYng
            public final void accept(Object obj) {
                c.this.a(loadCallback, (Pair) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.core.e.c_.-$$Lambda$c$JoTOi7n1EmfjiQvPJTVlx_DJg5M
            public final void accept(Object obj) {
                c.this.a(loadParams, loadCallback, (Throwable) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PageKeyedDataSource.LoadCallback loadCallback, Pair pair) throws Exception {
        DataKey b2 = b((com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite"));
        this.g.postValue(Boolean.valueOf(b2 != null));
        loadCallback.onResult(a((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite")), b2);
        this.d.postValue(com.bytedance.android.live.core.d.b.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(final PageKeyedDataSource.LoadParams loadParams, final PageKeyedDataSource.LoadCallback loadCallback, Throwable th) throws Exception {
        j.b().a("ttlive_feed_error", "feed loadmore失败", th);
        this.d.postValue(com.bytedance.android.live.core.d.b.a(th));
        this.k = new Runnable() { // from class: com.bytedance.android.live.core.e.c_.-$$Lambda$c$k_dB6dkx3tclcKypppPc7NFk8Kg
            @Override // java.lang.Runnable
            public final void run() {
                c.this.a(loadParams, loadCallback);
            }
        };
    }

    public List<V> a(List<V> list, com.bytedance.android.live.base.model.feed.a aVar) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.f3350c.a(this.f3348a, aVar);
        return this.f3349b.a((com.bytedance.android.live.core.a_.b<CacheKey, V>) this.f3348a, (List) new ArrayList(list2));
    }
}
