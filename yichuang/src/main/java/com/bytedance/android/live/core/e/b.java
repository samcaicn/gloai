package com.bytedance.android.live.core.e;

import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import com.bytedance.android.live.core.a_.g;

/* compiled from: Listing.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface b<T> {
    LiveData<PagedList<T>> a();

    T a(g<T> gVar);

    void a(int i);

    void a(T t);

    int b(T t);

    LiveData<com.bytedance.android.live.core.d.b> b();

    T b(int i);

    LiveData<com.bytedance.android.live.core.d.b> c();

    LiveData<com.bytedance.android.live.core.d.b> d();

    LiveData<Boolean> e();

    LiveData<Boolean> f();

    void g();

    void h();

    LiveData<Integer> i();

    int j();

    void update();
}
