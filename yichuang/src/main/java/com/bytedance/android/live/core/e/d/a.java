package com.bytedance.android.live.core.e.d;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.paging.PagedList;
import com.bytedance.android.live.core.a_.g;
import com.bytedance.android.live.core.e.b_;
import com.bytedance.android.live.core.rxutils.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PagingViewModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a<T> extends n {
    private b<T> h;

    /* renamed from: a, reason: collision with root package name */
    private MutableLiveData<com.bytedance.android.live.core.d.b> f3351a = new MutableLiveData<>();

    /* renamed from: b, reason: collision with root package name */
    private MutableLiveData<com.bytedance.android.live.core.d.b> f3352b = new MutableLiveData<>();

    /* renamed from: c, reason: collision with root package name */
    private MutableLiveData<com.bytedance.android.live.core.d.b> f3353c = new MutableLiveData<>();
    private MutableLiveData<Boolean> d = new MutableLiveData<>();
    private MutableLiveData<Boolean> e = new MutableLiveData<>();
    private MutableLiveData<Integer> f = new MutableLiveData<>();
    private MutableLiveData<PagedList<T>> g = new MutableLiveData<>();
    private final Observer<com.bytedance.android.live.core.d.b> i = new Observer() { // from class: com.bytedance.android.live.core.e.d.-$$Lambda$a$m0iirn0wEvjNzMHvLmxdWJYDbCs
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            a.this.c((com.bytedance.android.live.core.d.b) obj);
        }
    };
    private final Observer<com.bytedance.android.live.core.d.b> j = new Observer() { // from class: com.bytedance.android.live.core.e.d.-$$Lambda$a$Hb53bRJMRngHK3ndr4MBgNE6Mvw
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            a.this.b((com.bytedance.android.live.core.d.b) obj);
        }
    };
    private final Observer<com.bytedance.android.live.core.d.b> k = new Observer() { // from class: com.bytedance.android.live.core.e.d.-$$Lambda$a$omQAzmJso1YnDKmZ2f13LveqLa4
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            a.this.a((com.bytedance.android.live.core.d.b) obj);
        }
    };
    private final Observer<PagedList<T>> l = new Observer() { // from class: com.bytedance.android.live.core.e.d.-$$Lambda$a$kOVwUDPD61LDovhVf874fD0Xzfw
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            a.this.a((PagedList) obj);
        }
    };
    private final Observer<Boolean> m = new Observer() { // from class: com.bytedance.android.live.core.e.d.-$$Lambda$a$nobL_B-zChpFs7irS0pIGLH0Dko
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            a.this.b((Boolean) obj);
        }
    };
    private final Observer<Boolean> n = new Observer() { // from class: com.bytedance.android.live.core.e.d.-$$Lambda$a$dyBwcJm4d6qKH5Bms9kIxvSXWKE
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            a.this.a((Boolean) obj);
        }
    };
    private final Observer<Integer> o = new Observer() { // from class: com.bytedance.android.live.core.e.d.-$$Lambda$a$7X1cYKdqsNqhCtdIqwgsYSYr4Dc
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            a.this.a((Integer) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(com.bytedance.android.live.core.d.b bVar) {
        this.f3351a.postValue(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.bytedance.android.live.core.d.b bVar) {
        this.f3352b.postValue(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.core.d.b bVar) {
        this.f3353c.postValue(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(PagedList pagedList) {
        this.g.postValue(pagedList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Boolean bool) {
        this.d.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) {
        this.e.postValue(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Integer num) {
        this.f.setValue(num);
    }

    public void a(b<T> bVar) {
        b<T> bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        b<T> bVar3 = this.h;
        if (bVar3 != null) {
            bVar3.b().removeObserver(this.i);
            this.h.c().removeObserver(this.j);
            this.h.d().removeObserver(this.k);
            this.h.a().removeObserver(this.l);
            this.h.f().removeObserver(this.m);
            this.h.e().removeObserver(this.n);
            this.h.i().removeObserver(this.o);
        }
        this.h = bVar2;
        if (bVar2 != null) {
            bVar2.b().observeForever(this.i);
            this.h.c().observeForever(this.j);
            this.h.d().observeForever(this.k);
            this.h.a().observeForever(this.l);
            this.h.f().observeForever(this.m);
            this.h.e().observeForever(this.n);
            this.h.i().observeForever(this.o);
        }
    }

    public LiveData<PagedList<T>> a() {
        return this.g;
    }

    public LiveData<com.bytedance.android.live.core.d.b> b() {
        return this.f3351a;
    }

    public LiveData<com.bytedance.android.live.core.d.b> c() {
        return this.f3352b;
    }

    public LiveData<com.bytedance.android.live.core.d.b> d() {
        return this.f3353c;
    }

    public b<T> e() {
        return this.h;
    }

    public void update() {
        b<T> bVar = this.h;
        if (bVar != null) {
            bVar.update();
        }
    }

    public boolean f() {
        b<T> bVar;
        if ((this.f3352b.getValue() != null && ((com.bytedance.android.live.core.d.b) ZeusTransformUtils.preCheckCast(this.f3352b.getValue(), com.bytedance.android.live.core.d.b.class, "com.byted.broadcast.lite")).a()) || (bVar = this.h) == null) {
            return false;
        }
        bVar.g();
        return true;
    }

    public void g() {
        b<T> bVar = this.h;
        if (bVar != null) {
            bVar.h();
        }
    }

    public LiveData<Boolean> h() {
        return this.d;
    }

    public LiveData<Boolean> i() {
        return this.e;
    }

    public LiveData<Integer> j() {
        return this.f;
    }

    public void a(T t) {
        if (e() == null || t == null) {
            return;
        }
        e().a((b<T>) t);
    }

    public T a(int i) {
        if (e() != null) {
            return e().b(i);
        }
        return null;
    }

    public T a(g<T> gVar) {
        g<T> gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, "com.byted.broadcast.lite");
        if (e() != null) {
            return e().a((g) gVar2);
        }
        return null;
    }
}
