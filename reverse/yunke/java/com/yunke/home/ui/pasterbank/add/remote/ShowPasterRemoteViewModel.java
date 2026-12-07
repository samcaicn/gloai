package com.yunke.home.ui.pasterbank.add.remote;
public final class ShowPasterRemoteViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public ShowPasterRemoteViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel$homeRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel p0)
    {
        return p0.d();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteViewModel p0)
    {
        return p0.b;
    }

    private final com.yunke.home.data.HomeRepository d()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }
}
