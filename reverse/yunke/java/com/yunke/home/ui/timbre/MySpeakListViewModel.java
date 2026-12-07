package com.yunke.home.ui.timbre;
public final class MySpeakListViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.HomeRepository a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.LiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.LiveData e;

    public MySpeakListViewModel()
    {
        this.a = new com.yunke.home.data.HomeRepository();
        androidx.lifecycle.MutableLiveData v0_3 = new androidx.lifecycle.MutableLiveData();
        this.b = v0_3;
        this.c = v0_3;
        androidx.lifecycle.MutableLiveData v0_5 = new androidx.lifecycle.MutableLiveData();
        this.d = v0_5;
        this.e = v0_5;
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.timbre.MySpeakListViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.timbre.MySpeakListViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.timbre.MySpeakListViewModel p0)
    {
        return p0.d;
    }

    public final androidx.lifecycle.LiveData d()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.e;
    }

    public final void f()
    {
        this.b.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.timbre.MySpeakListViewModel$loadList$1(this, 0), 3, 0);
        return;
    }

    public final void g(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "speakId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.timbre.MySpeakListViewModel$updateSpeak$1(this, p8, p9, 0), 3, 0);
        return;
    }
}
