package com.yunke.home.ui.pasterbank.add.remote;
public final class RemotePasterTabViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public RemotePasterTabViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel$homeRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel p0)
    {
        return p0.f();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel p0)
    {
        return p0.c;
    }

    private final com.yunke.home.data.HomeRepository f()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public final void d()
    {
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.b;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.c;
    }

    public final void h(String p9, int p10)
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel$getVideoListByGroupId$1(this, p9, p10, 0), 3, 0);
        return;
    }
}
