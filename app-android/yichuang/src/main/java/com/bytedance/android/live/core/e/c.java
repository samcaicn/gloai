package com.bytedance.android.live.core.e;

import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import com.bytedance.android.live.core.a_.g;
import com.bytedance.android.live.core.e.b_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MutableListing.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c<CacheKey, T> extends a<T> {

    /* renamed from: a, reason: collision with root package name */
    private com.bytedance.android.live.core.a_.b<CacheKey, T> f3346a;

    /* renamed from: b, reason: collision with root package name */
    private CacheKey f3347b;

    public c(d<CacheKey, T> dVar, LiveData<PagedList<T>> liveData) {
        super(dVar, liveData);
        this.f3347b = dVar.i();
        this.f3346a = dVar.j();
    }

    @Override // com.bytedance.android.live.core.e.a, com.bytedance.android.live.core.e.b
    public void a(T t) {
        this.f3346a.delete((com.bytedance.android.live.core.a_.b<CacheKey, T>) this.f3347b, (CacheKey) t);
        update();
    }

    @Override // com.bytedance.android.live.core.e.a, com.bytedance.android.live.core.e.b
    public T b(int i) {
        return this.f3346a.a((com.bytedance.android.live.core.a_.b<CacheKey, T>) this.f3347b, i);
    }

    @Override // com.bytedance.android.live.core.e.a, com.bytedance.android.live.core.e.b
    public int b(T t) {
        return this.f3346a.a((com.bytedance.android.live.core.a_.b<CacheKey, T>) this.f3347b, (CacheKey) t);
    }

    @Override // com.bytedance.android.live.core.e.a, com.bytedance.android.live.core.e.b
    public T a(g<T> gVar) {
        return this.f3346a.a((com.bytedance.android.live.core.a_.b<CacheKey, T>) this.f3347b, (g<T>) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.core.e.a, com.bytedance.android.live.core.e.b
    public int j() {
        return this.f3346a.b(this.f3347b);
    }
}
