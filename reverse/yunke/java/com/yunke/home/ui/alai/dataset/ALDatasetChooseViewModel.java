package com.yunke.home.ui.alai.dataset;
public final class ALDatasetChooseViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.LiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.LiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.LiveData g;
    public final java.util.List h;
    public int i;

    public ALDatasetChooseViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel$repository$2.INSTANCE);
        java.util.ArrayList v0_8 = new androidx.lifecycle.MutableLiveData();
        this.b = v0_8;
        this.c = v0_8;
        java.util.ArrayList v0_1 = new androidx.lifecycle.MutableLiveData(Boolean.TRUE);
        this.d = v0_1;
        this.e = v0_1;
        java.util.ArrayList v0_3 = new androidx.lifecycle.MutableLiveData(Boolean.FALSE);
        this.f = v0_3;
        this.g = v0_3;
        this.h = new java.util.ArrayList();
        return;
    }

    public static final synthetic java.util.List a(com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel p0)
    {
        return p0.h;
    }

    public static final synthetic int b(com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.home.data.ALRepository c(com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel p0)
    {
        return p0.j();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic void g(com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel p0, int p1)
    {
        p0.i = p1;
        return;
    }

    private final com.yunke.home.data.ALRepository j()
    {
        return ((com.yunke.home.data.ALRepository) this.a.getValue());
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData k()
    {
        return this.g;
    }

    public final void l()
    {
        this.i = 0;
        this.h.clear();
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        this.d.setValue(Boolean.TRUE);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel$loadDatasets$1(this, 0), 3, 0);
        return;
    }

    public final void m()
    {
        Boolean v1 = Boolean.TRUE;
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.f.getValue(), v1)) && (kotlin.jvm.internal.Intrinsics.areEqual(this.d.getValue(), v1))) {
            this.f.setValue(v1);
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel$loadMoreDatasets$1(this, 0), 3, 0);
        }
        return;
    }
}
