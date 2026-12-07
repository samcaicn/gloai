package com.yunke.home.ui.newai.dataset;
public final class DatesetViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public DatesetViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.newai.dataset.DatesetViewModel$mRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.NewAiRepository a(com.yunke.home.ui.newai.dataset.DatesetViewModel p0)
    {
        return p0.h();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.newai.dataset.DatesetViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.newai.dataset.DatesetViewModel p0)
    {
        return p0.b;
    }

    public final void d(String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "description");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.dataset.DatesetViewModel$createDataset$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final Object e(String p1, kotlin.coroutines.c p2)
    {
        kotlin.l v0_2 = this.h().i(p1, p2);
        if (v0_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v0_2;
        }
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.b;
    }

    public final com.yunke.home.data.NewAiRepository h()
    {
        return ((com.yunke.home.data.NewAiRepository) this.a.getValue());
    }

    public final void i(int p7, int p8)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.dataset.DatesetViewModel$loadMoreDatasetList$1(this, p8, p7, 0), 3, 0);
        return;
    }

    public final void j()
    {
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.dataset.DatesetViewModel$refreshDatasetList$1(this, 0), 3, 0);
        return;
    }

    public final void k(String p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "description");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.newai.dataset.DatesetViewModel$updateDataset$1(this, p10, p11, p12, 0), 3, 0);
        return;
    }
}
