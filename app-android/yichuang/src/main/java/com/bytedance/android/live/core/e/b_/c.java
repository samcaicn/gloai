package com.bytedance.android.live.core.e.b_;

import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import com.bytedance.android.live.core.a_.e;
import com.bytedance.android.live.core.a_.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.PublishSubject;

/* compiled from: LiveDataBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c<V> implements a<V> {

    /* renamed from: a, reason: collision with root package name */
    private d<String, V> f3341a = new d<>();

    public c<V> a(PagedList.Config config) {
        this.f3341a.a(config);
        return this;
    }

    public c<V> a(com.bytedance.android.live.core.e.c_.b<V> bVar) {
        this.f3341a.a((com.bytedance.android.live.core.e.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.live.core.e.c_.b.class, "com.byted.broadcast.lite"));
        return this;
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public MutableLiveData<com.bytedance.android.live.core.d.b> a() {
        return this.f3341a.a();
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public MutableLiveData<com.bytedance.android.live.core.d.b> b() {
        return this.f3341a.b();
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public MutableLiveData<com.bytedance.android.live.core.d.b> c() {
        return this.f3341a.c();
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public MutableLiveData<Boolean> d() {
        return this.f3341a.d();
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public MutableLiveData<Boolean> e() {
        return this.f3341a.e();
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public PublishSubject<Object> f() {
        return this.f3341a.f();
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public PublishSubject<Object> g() {
        return this.f3341a.g();
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public PublishSubject<Object> update() {
        return this.f3341a.update();
    }

    @Override // com.bytedance.android.live.core.e.b_.a
    public MutableLiveData<Integer> h() {
        return this.f3341a.h();
    }

    public com.bytedance.android.live.core.e.b<V> i() {
        return this.f3341a.a((d<String, V>) h.b()).a(new h(), new e()).r();
    }
}
