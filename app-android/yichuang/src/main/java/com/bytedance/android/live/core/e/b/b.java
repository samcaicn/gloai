package com.bytedance.android.live.core.e.b;

import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;

/* compiled from: DefaultBoundaryCallback.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b<V> extends PagedList.BoundaryCallback<V> {

    /* renamed from: a, reason: collision with root package name */
    private MutableLiveData<Boolean> f3339a;

    /* renamed from: b, reason: collision with root package name */
    private MutableLiveData<Boolean> f3340b;

    public b(MutableLiveData<Boolean> mutableLiveData, MutableLiveData<Boolean> mutableLiveData2) {
        this.f3339a = new MutableLiveData<>();
        this.f3340b = new MutableLiveData<>();
        this.f3339a = mutableLiveData;
        this.f3340b = mutableLiveData2;
    }

    @Override // androidx.paging.PagedList.BoundaryCallback
    public void onZeroItemsLoaded() {
        super.onZeroItemsLoaded();
        this.f3340b.postValue(true);
    }

    @Override // androidx.paging.PagedList.BoundaryCallback
    public void onItemAtEndLoaded(V v) {
        super.onItemAtEndLoaded(v);
        this.f3339a.postValue(false);
    }
}
