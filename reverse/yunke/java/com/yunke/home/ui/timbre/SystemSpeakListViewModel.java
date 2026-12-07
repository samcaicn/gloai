package com.yunke.home.ui.timbre;
public final class SystemSpeakListViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.HomeRepository a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.LiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.LiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.LiveData g;

    public SystemSpeakListViewModel()
    {
        this.a = new com.yunke.home.data.HomeRepository();
        androidx.lifecycle.MutableLiveData v0_5 = new androidx.lifecycle.MutableLiveData();
        this.b = v0_5;
        this.c = v0_5;
        androidx.lifecycle.MutableLiveData v0_7 = new androidx.lifecycle.MutableLiveData();
        this.d = v0_7;
        this.e = v0_7;
        androidx.lifecycle.MutableLiveData v0_3 = new androidx.lifecycle.MutableLiveData(new com.yunke.home.ui.timbre.f(0, 0, 0, 0, 15, 0));
        this.f = v0_3;
        this.g = v0_3;
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.timbre.SystemSpeakListViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.timbre.SystemSpeakListViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.timbre.SystemSpeakListViewModel p0)
    {
        return p0.b;
    }

    public static synthetic void i(com.yunke.home.ui.timbre.SystemSpeakListViewModel p7, com.yunke.api.home.model.PublicVoiceListRequest p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            com.yunke.api.home.model.PublicVoiceListRequest v8_1 = ((com.yunke.home.ui.timbre.f) p7.f.getValue());
            if (v8_1 == null) {
                v8_1 = new com.yunke.home.ui.timbre.f(0, 0, 0, 0, 15, 0);
            }
            p8 = v8_1.g();
        }
        p7.h(p8);
        return;
    }

    public final void d(com.yunke.home.ui.timbre.f p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "selection");
        this.f.setValue(p2);
        this.h(p2.g());
        return;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.g;
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.c;
    }

    public final void h(com.yunke.api.home.model.PublicVoiceListRequest p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "request");
        this.b.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.timbre.SystemSpeakListViewModel$loadList$1(this, p9, 0), 3, 0);
        return;
    }

    public final void j()
    {
        if (!(this.d.getValue() instanceof p.a)) {
            this.d.setValue(com.android.lib.base.data.a.a);
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.timbre.SystemSpeakListViewModel$loadSearchFields$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }
}
