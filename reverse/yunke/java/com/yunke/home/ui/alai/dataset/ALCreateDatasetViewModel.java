package com.yunke.home.ui.alai.dataset;
public final class ALCreateDatasetViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;

    public ALCreateDatasetViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.alai.dataset.ALCreateDatasetViewModel$repository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.ALRepository a(com.yunke.home.ui.alai.dataset.ALCreateDatasetViewModel p0)
    {
        return p0.d();
    }

    public final void b(String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "description");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.alai.dataset.ALCreateDatasetViewModel$createDataset$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.b;
    }

    public final com.yunke.home.data.ALRepository d()
    {
        return ((com.yunke.home.data.ALRepository) this.a.getValue());
    }
}
