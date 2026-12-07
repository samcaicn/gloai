package com.yunke.home.ui.timbre;
public final class ChooseSpeakerViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.HomeRepository a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.LiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.LiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.LiveData g;
    public final androidx.lifecycle.MutableLiveData h;
    public final androidx.lifecycle.LiveData i;
    public final androidx.lifecycle.MutableLiveData j;
    public final androidx.lifecycle.LiveData k;
    public final androidx.lifecycle.MutableLiveData l;
    public final androidx.lifecycle.LiveData m;

    public ChooseSpeakerViewModel()
    {
        this.a = new com.yunke.home.data.HomeRepository();
        androidx.lifecycle.MutableLiveData v0_11 = new androidx.lifecycle.MutableLiveData();
        this.b = v0_11;
        this.c = v0_11;
        androidx.lifecycle.MutableLiveData v0_13 = new androidx.lifecycle.MutableLiveData();
        this.d = v0_13;
        this.e = v0_13;
        androidx.lifecycle.MutableLiveData v0_2 = new androidx.lifecycle.MutableLiveData();
        this.f = v0_2;
        this.g = v0_2;
        androidx.lifecycle.MutableLiveData v0_4 = new androidx.lifecycle.MutableLiveData();
        this.h = v0_4;
        this.i = v0_4;
        androidx.lifecycle.MutableLiveData v0_7 = new androidx.lifecycle.MutableLiveData(new com.yunke.home.ui.timbre.f(0, 0, 0, 0, 15, 0));
        this.j = v0_7;
        this.k = v0_7;
        androidx.lifecycle.MutableLiveData v0_9 = new androidx.lifecycle.MutableLiveData(0);
        this.l = v0_9;
        this.m = v0_9;
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.timbre.ChooseSpeakerViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.timbre.ChooseSpeakerViewModel p0)
    {
        return p0.j;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.timbre.ChooseSpeakerViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.timbre.ChooseSpeakerViewModel p0)
    {
        return p0.h;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.timbre.ChooseSpeakerViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.timbre.ChooseSpeakerViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.home.ui.timbre.f g(com.yunke.home.ui.timbre.ChooseSpeakerViewModel p0, com.yunke.home.ui.timbre.f p1)
    {
        return p0.u(p1);
    }

    public static synthetic void t(com.yunke.home.ui.timbre.ChooseSpeakerViewModel p7, com.yunke.api.home.model.PublicVoiceListRequest p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            com.yunke.api.home.model.PublicVoiceListRequest v8_1 = ((com.yunke.home.ui.timbre.f) p7.j.getValue());
            if (v8_1 == null) {
                v8_1 = new com.yunke.home.ui.timbre.f(0, 0, 0, 0, 15, 0);
            }
            p8 = v8_1.g();
        }
        p7.s(p8);
        return;
    }

    public final void h(com.yunke.home.ui.timbre.f p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "selection");
        this.j.setValue(p2);
        this.s(p2.g());
        return;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.k;
    }

    public final androidx.lifecycle.LiveData j()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData k()
    {
        return this.i;
    }

    public final androidx.lifecycle.LiveData l()
    {
        return this.m;
    }

    public final com.yunke.api.home.model.SpeakInfo m()
    {
        return ((com.yunke.api.home.model.SpeakInfo) this.l.getValue());
    }

    public final androidx.lifecycle.LiveData n()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData o()
    {
        return this.g;
    }

    public final void p()
    {
        this.b.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.timbre.ChooseSpeakerViewModel$loadList$1(this, 0), 3, 0);
        return;
    }

    public final void q()
    {
        this.d.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.timbre.ChooseSpeakerViewModel$loadMyList$1(this, 0), 3, 0);
        return;
    }

    public final void r()
    {
        if (!(this.h.getValue() instanceof p.a)) {
            this.h.setValue(com.android.lib.base.data.a.a);
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.timbre.ChooseSpeakerViewModel$loadSearchFields$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void s(com.yunke.api.home.model.PublicVoiceListRequest p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "request");
        this.f.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.timbre.ChooseSpeakerViewModel$loadSystemList$1(this, p9, 0), 3, 0);
        return;
    }

    public final com.yunke.home.ui.timbre.f u(com.yunke.home.ui.timbre.f p8)
    {
        if (p8 != null) {
            return p8;
        } else {
            return new com.yunke.home.ui.timbre.f(0, 0, 0, 0, 15, 0);
        }
    }

    public final void v(com.yunke.api.home.model.SpeakInfo p1)
    {
        this.l.setValue(p1);
        return;
    }
}
