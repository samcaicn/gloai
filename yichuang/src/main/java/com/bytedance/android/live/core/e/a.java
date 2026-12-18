package com.bytedance.android.live.core.e;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import com.bytedance.android.live.core.a_.g;
import com.bytedance.android.live.core.rxutils.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;

/* compiled from: DefaultListing.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a<T> implements b<T> {

    /* renamed from: a, reason: collision with root package name */
    private LiveData<PagedList<T>> f3320a;

    /* renamed from: b, reason: collision with root package name */
    private MutableLiveData<com.bytedance.android.live.core.d.b> f3321b;

    /* renamed from: c, reason: collision with root package name */
    private MutableLiveData<com.bytedance.android.live.core.d.b> f3322c;
    private MutableLiveData<com.bytedance.android.live.core.d.b> d;
    private MutableLiveData<Boolean> e;
    private PublishSubject<Object> f;
    private PublishSubject<Object> g;
    private PublishSubject<Object> h;
    private MutableLiveData<Integer> i;
    private MutableLiveData<Boolean> j;

    public a(com.bytedance.android.live.core.e.b_.a<T> aVar, LiveData<PagedList<T>> liveData) {
        com.bytedance.android.live.core.e.b_.a aVar2 = (com.bytedance.android.live.core.e.b_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.core.e.b_.a.class, "com.byted.broadcast.lite");
        this.f3321b = aVar2.a();
        this.f3322c = aVar2.b();
        this.d = aVar2.c();
        this.j = aVar2.d();
        this.f = aVar2.f();
        this.g = aVar2.g();
        this.h = aVar2.update();
        this.f3320a = liveData;
        this.e = aVar2.e();
        this.i = aVar2.h();
    }

    @Override // com.bytedance.android.live.core.e.b
    public LiveData<PagedList<T>> a() {
        return this.f3320a;
    }

    @Override // com.bytedance.android.live.core.e.b
    public LiveData<com.bytedance.android.live.core.d.b> b() {
        return this.f3321b;
    }

    @Override // com.bytedance.android.live.core.e.b
    public LiveData<com.bytedance.android.live.core.d.b> c() {
        return this.f3322c;
    }

    @Override // com.bytedance.android.live.core.e.b
    public LiveData<com.bytedance.android.live.core.d.b> d() {
        return this.d;
    }

    @Override // com.bytedance.android.live.core.e.b
    public LiveData<Boolean> e() {
        return this.j;
    }

    @Override // com.bytedance.android.live.core.e.b
    public LiveData<Boolean> f() {
        return this.e;
    }

    @Override // com.bytedance.android.live.core.e.b
    public void g() {
        this.f.onNext(j.f3489a);
    }

    @Override // com.bytedance.android.live.core.e.b
    public void h() {
        this.g.onNext(j.f3489a);
    }

    @Override // com.bytedance.android.live.core.e.b
    public void update() {
        this.h.onNext(j.f3489a);
    }

    @Override // com.bytedance.android.live.core.e.b
    public void a(int i) {
        this.i.setValue(Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.core.e.b
    public LiveData<Integer> i() {
        return this.i;
    }

    @Override // com.bytedance.android.live.core.e.b
    public void a(T t) {
        throw new RuntimeException("unsupported operation");
    }

    @Override // com.bytedance.android.live.core.e.b
    public T b(int i) {
        throw new RuntimeException("unsupported operation");
    }

    @Override // com.bytedance.android.live.core.e.b
    public int b(T t) {
        throw new RuntimeException("unsupported operation");
    }

    @Override // com.bytedance.android.live.core.e.b
    public T a(g<T> gVar) {
        throw new RuntimeException("unsupported operation");
    }

    @Override // com.bytedance.android.live.core.e.b
    public int j() {
        throw new RuntimeException("unsupported operation");
    }
}
