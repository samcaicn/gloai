package com.yunke.home.ui.timbre;
public final class TimbreListViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.HomeRepository a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.LiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.LiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.LiveData g;
    public final androidx.lifecycle.MutableLiveData h;
    public final androidx.lifecycle.LiveData i;

    public TimbreListViewModel()
    {
        this.a = new com.yunke.home.data.HomeRepository();
        androidx.lifecycle.MutableLiveData v0_7 = new androidx.lifecycle.MutableLiveData();
        this.b = v0_7;
        this.c = v0_7;
        androidx.lifecycle.MutableLiveData v0_9 = new androidx.lifecycle.MutableLiveData();
        this.d = v0_9;
        this.e = v0_9;
        androidx.lifecycle.MutableLiveData v0_3 = new androidx.lifecycle.MutableLiveData(new com.yunke.home.ui.timbre.f(0, 0, 0, 0, 15, 0));
        this.f = v0_3;
        this.g = v0_3;
        androidx.lifecycle.MutableLiveData v0_5 = new androidx.lifecycle.MutableLiveData();
        this.h = v0_5;
        this.i = v0_5;
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.timbre.TimbreListViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.timbre.TimbreListViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.timbre.TimbreListViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.timbre.TimbreListViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.timbre.TimbreListViewModel p0)
    {
        return p0.h;
    }

    public final void f(com.yunke.home.ui.timbre.f p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "selection");
        this.f.setValue(p2);
        this.k();
        return;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.g;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData j()
    {
        return this.i;
    }

    public final void k()
    {
        this.b.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.timbre.TimbreListViewModel$loadList$1(this, 0), 3, 0);
        return;
    }

    public final void l()
    {
        if (!(this.d.getValue() instanceof p.a)) {
            this.d.setValue(com.android.lib.base.data.a.a);
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.timbre.TimbreListViewModel$loadSearchFields$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void m(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "speakId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.timbre.TimbreListViewModel$updateSpeak$1(this, p8, p9, 0), 3, 0);
        return;
    }
}
