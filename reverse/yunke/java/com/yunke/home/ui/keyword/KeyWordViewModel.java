package com.yunke.home.ui.keyword;
public final class KeyWordViewModel extends androidx.lifecycle.ViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final com.android.lib.base.utils.common.SingleLiveData b;

    public KeyWordViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData a(com.yunke.home.ui.keyword.KeyWordViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.keyword.KeyWordViewModel p0)
    {
        return p0.a;
    }

    public final void c(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.keyword.KeyWordViewModel$addKeyWord$1(p9, this, 0), 3, 0);
        return;
    }

    public final void d(com.yunke.home.model.db.table.KeywordEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "entity");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.x0.b(), 0, new com.yunke.home.ui.keyword.KeyWordViewModel$deleteKeyword$1(p8, 0), 2, 0);
        return;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.b;
    }

    public final void f()
    {
        this.a.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.keyword.KeyWordViewModel$getAll$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.a;
    }
}
