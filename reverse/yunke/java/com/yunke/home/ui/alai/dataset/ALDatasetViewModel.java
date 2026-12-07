package com.yunke.home.ui.alai.dataset;
public final class ALDatasetViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;

    public ALDatasetViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.alai.dataset.ALDatasetViewModel$repository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.ALRepository a(com.yunke.home.ui.alai.dataset.ALDatasetViewModel p0)
    {
        return p0.e();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.alai.dataset.ALDatasetViewModel p0)
    {
        return p0.b;
    }

    private final com.yunke.home.data.ALRepository e()
    {
        return ((com.yunke.home.data.ALRepository) this.a.getValue());
    }

    public final Object c(String p1, kotlin.coroutines.c p2)
    {
        kotlin.l v0_2 = this.e().k(p1, p2);
        if (v0_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v0_2;
        }
    }

    public final androidx.lifecycle.LiveData d()
    {
        return this.b;
    }

    public final void f(int p7, int p8)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.alai.dataset.ALDatasetViewModel$loadMoreDatasetList$1(this, p8, p7, 0), 3, 0);
        return;
    }

    public final void g()
    {
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.alai.dataset.ALDatasetViewModel$refreshDatasetList$1(this, 0), 3, 0);
        return;
    }
}
