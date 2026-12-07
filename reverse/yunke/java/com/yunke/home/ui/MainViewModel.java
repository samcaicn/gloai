package com.yunke.home.ui;
public final class MainViewModel extends androidx.lifecycle.ViewModel {
    public static final com.yunke.home.ui.MainViewModel$Companion o;
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final com.android.lib.base.utils.common.SingleLiveData e;
    public final com.android.lib.base.utils.common.SingleLiveData f;
    public final com.android.lib.base.utils.common.SingleLiveData g;
    public final androidx.lifecycle.MutableLiveData h;
    public com.yunke.home.model.response.VersionInfo i;
    public long j;
    public long k;
    public boolean l;
    public boolean m;
    public boolean n;

    static MainViewModel()
    {
        com.yunke.home.ui.MainViewModel.o = new com.yunke.home.ui.MainViewModel$Companion(0);
        return;
    }

    public MainViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.MainViewModel$homeRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new com.android.lib.base.utils.common.SingleLiveData();
        this.f = new com.android.lib.base.utils.common.SingleLiveData();
        this.g = new com.android.lib.base.utils.common.SingleLiveData();
        this.h = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static synthetic void G(com.yunke.home.ui.MainViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.F(p1);
        return;
    }

    public static final synthetic com.yunke.home.model.response.VersionInfo a(com.yunke.home.ui.MainViewModel p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.home.data.HomeRepository b(com.yunke.home.ui.MainViewModel p0)
    {
        return p0.y();
    }

    public static final synthetic long c(com.yunke.home.ui.MainViewModel p2)
    {
        return p2.k;
    }

    public static final synthetic boolean d(com.yunke.home.ui.MainViewModel p0)
    {
        return p0.n;
    }

    public static final synthetic boolean e(com.yunke.home.ui.MainViewModel p0)
    {
        return p0.l;
    }

    public static final synthetic long f(com.yunke.home.ui.MainViewModel p2)
    {
        return p2.j;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData g(com.yunke.home.ui.MainViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData h(com.yunke.home.ui.MainViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData i(com.yunke.home.ui.MainViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData j(com.yunke.home.ui.MainViewModel p0)
    {
        return p0.h;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData k(com.yunke.home.ui.MainViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData l(com.yunke.home.ui.MainViewModel p0)
    {
        return p0.g;
    }

    public static final synthetic void m(com.yunke.home.ui.MainViewModel p0, com.yunke.home.model.response.VersionInfo p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void n(com.yunke.home.ui.MainViewModel p0, long p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void o(com.yunke.home.ui.MainViewModel p0, boolean p1)
    {
        p0.n = p1;
        return;
    }

    public static final synthetic void p(com.yunke.home.ui.MainViewModel p0, boolean p1)
    {
        p0.m = p1;
        return;
    }

    public static final synthetic void q(com.yunke.home.ui.MainViewModel p0, boolean p1)
    {
        p0.l = p1;
        return;
    }

    public static final synthetic void r(com.yunke.home.ui.MainViewModel p0, long p1)
    {
        p0.j = p1;
        return;
    }

    private final com.yunke.home.data.HomeRepository y()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public final androidx.lifecycle.LiveData A()
    {
        return this.c;
    }

    public final void B()
    {
        this.h.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.MainViewModel$getPreAndExecutedTaskCount$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData C()
    {
        return this.h;
    }

    public final androidx.lifecycle.LiveData D()
    {
        return this.f;
    }

    public final androidx.lifecycle.LiveData E()
    {
        return this.g;
    }

    public final void F(boolean p9)
    {
        if (p9) {
            this.m = 0;
        }
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.MainViewModel$login$1(this, p9, 0), 3, 0);
        return;
    }

    public final void H()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.MainViewModel$logout$1(this, 0), 3, 0);
        return;
    }

    public final void I(String p3)
    {
        this.k = 0;
        if (p3 == null) {
            p3 = "账号不可用，请联系管理员";
        } else {
            if (kotlin.text.StringsKt__StringsKt.W(p3)) {
                p3 = 0;
            }
            if (p3 == null) {
            }
        }
        this.d.setValue(p3);
        this.b.setValue(com.android.lib.base.data.Resource.Companion.success(Boolean.FALSE));
        return;
    }

    public final void J()
    {
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.d.setValue(0);
        this.b.setValue(com.android.lib.base.data.Resource.Companion.success(Boolean.TRUE));
        j2.a.a.j(com.yunke.base.YKAppContext.Companion.getContext());
        this.s();
        return;
    }

    public final void K(String p9)
    {
        this.k = 0;
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.MainViewModel$onTokenInvalid$1(this, p9, 0), 3, 0);
        return;
    }

    public final void L(com.yunke.home.ui.MainViewModel$a p1)
    {
        this.c.setValue(p1);
        return;
    }

    public final void s()
    {
        if (!this.m) {
            this.m = 1;
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.MainViewModel$bindSessionIfNeeded$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void t(boolean p7)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.MainViewModel$checkNewVersion$1(p7, this, 0), 3, 0);
        return;
    }

    public final void u()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.MainViewModel$checkNewVersionFromMine$1(this, 0), 3, 0);
        return;
    }

    public final void v()
    {
        this.i = 0;
        this.j = 0;
        return;
    }

    public final androidx.lifecycle.LiveData w()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData x()
    {
        return this.d;
    }

    public final androidx.lifecycle.LiveData z()
    {
        return this.b;
    }
}
