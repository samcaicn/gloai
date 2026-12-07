package com.yunke.helper.ui.home.viewmodel;
public final class MineViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int k = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final kotlin.Lazy c;
    private final kotlin.Lazy d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MediatorLiveData f;
    private final androidx.lifecycle.MutableLiveData g;
    private final androidx.lifecycle.MutableLiveData h;
    private final androidx.lifecycle.MutableLiveData i;
    private final androidx.lifecycle.MutableLiveData j;

    static MineViewModel()
    {
        return;
    }

    public MineViewModel()
    {
        Boolean v0_1 = new androidx.lifecycle.MutableLiveData();
        this.a = v0_1;
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = kotlin.LazyKt.lazy(com.yunke.helper.ui.home.viewmodel.MineViewModel$userIdentity$2.a);
        this.d = kotlin.LazyKt.lazy(com.yunke.helper.ui.home.viewmodel.MineViewModel$enterpriseIdentity$2.a);
        this.e = new androidx.lifecycle.MutableLiveData();
        String v1_5 = new androidx.lifecycle.MediatorLiveData();
        this.f = v1_5;
        androidx.lifecycle.MutableLiveData v2_1 = new androidx.lifecycle.MutableLiveData();
        this.g = v2_1;
        this.h = new androidx.lifecycle.MutableLiveData();
        this.i = new androidx.lifecycle.MutableLiveData();
        this.j = new androidx.lifecycle.MutableLiveData();
        v0_1.setValue(com.yunke.login.m1.a());
        this.f().setValue(Boolean.valueOf(com.yunke.login.l0.A().x()));
        int v4 = 1;
        this.b().setValue(Boolean.valueOf((com.yunke.helper.j.c().h() ^ 1)));
        v1_5.addSource(this.f(), new com.yunke.helper.ui.home.viewmodel.MineViewModel$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.home.viewmodel.MineViewModel$1(this)));
        v1_5.addSource(this.b(), new com.yunke.helper.ui.home.viewmodel.MineViewModel$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.home.viewmodel.MineViewModel$2(this)));
        Boolean v0_7 = com.yunke.common.utils.b0.h("key_make_money_setting", 0);
        if ((android.text.TextUtils.isEmpty(v0_7)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_7, "1"))) {
            v4 = 0;
        }
        if (!com.yunke.login.l0.A().x()) {
            v2_1.setValue(Boolean.TRUE);
            return;
        } else {
            v2_1.setValue(Boolean.valueOf(v4));
            return;
        }
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return ((androidx.lifecycle.MutableLiveData) this.d.getValue());
    }

    public final void c(boolean p4)
    {
        String v1_1 = new StringBuilder();
        v1_1.append("---switchEnterpriseState--getEnterpriseState---");
        v1_1.append(p4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        if (p4 == null) {
            com.yunke.common.net.d.F().g().enqueue(new com.yunke.helper.ui.home.viewmodel.MineViewModel$getEnterpriseState$1(this));
            return;
        } else {
            this.j.setValue(Boolean.FALSE);
            return;
        }
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.g;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.j;
    }

    public final androidx.lifecycle.MutableLiveData f()
    {
        return ((androidx.lifecycle.MutableLiveData) this.c.getValue());
    }

    public final androidx.lifecycle.MutableLiveData g()
    {
        return this.a;
    }

    public final void getVipInfo()
    {
        com.yunke.common.net.d.with().m0().enqueue(new com.yunke.helper.ui.home.viewmodel.MineViewModel$getVipInfo$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData i()
    {
        return this.i;
    }

    public final void j()
    {
        this.i.setValue(Integer.valueOf(2));
        com.yunke.common.net.d.with().y().enqueue(new com.yunke.helper.ui.home.viewmodel.MineViewModel$getVipVisible$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData k()
    {
        return this.h;
    }

    public final androidx.lifecycle.MediatorLiveData l()
    {
        return this.f;
    }

    public final void m()
    {
        com.yunke.common.net.d.C().e(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.EmptyBody()).enqueue(new com.yunke.helper.ui.home.viewmodel.MineViewModel$getbindCompanyState$1(this));
        return;
    }
}
