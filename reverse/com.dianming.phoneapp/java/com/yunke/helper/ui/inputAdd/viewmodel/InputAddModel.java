package com.yunke.helper.ui.inputAdd.viewmodel;
public final class InputAddModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int j = 8;
    private int b;
    private final int c;
    private int d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MutableLiveData f;
    private int g;
    private int h;
    private final androidx.lifecycle.MutableLiveData i;

    static InputAddModel()
    {
        return;
    }

    public InputAddModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.c = 20;
        super.e = new androidx.lifecycle.MutableLiveData();
        super.f = new androidx.lifecycle.MutableLiveData();
        super.i = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static synthetic void h(com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.g(p1);
        return;
    }

    public static synthetic void j(com.yunke.helper.ui.inputAdd.viewmodel.InputAddModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.i(p1);
        return;
    }

    public final int a()
    {
        return this.h;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.f;
    }

    public final int c()
    {
        return this.d;
    }

    public final int d()
    {
        return this.g;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData f()
    {
        return this.i;
    }

    public final void g(boolean p5)
    {
        if (p5 == null) {
            this.d = (this.d + 1);
        } else {
            this.d = 0;
        }
        androidx.lifecycle.MutableLiveData v5_4 = this.f;
        java.util.List v0_1 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getInputAddDao();
        String v1_1 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getNotNullAPPUser().userId");
        int v2_1 = this.c;
        v5_4.setValue(v0_1.inputAddPersonQueryAddedState(v1_1, v2_1, (this.d * v2_1)));
        return;
    }

    public final int getPageNum()
    {
        return this.b;
    }

    public final int getPageSize()
    {
        return this.c;
    }

    public final void i(boolean p5)
    {
        if (p5 == null) {
            this.b = (this.b + 1);
        } else {
            this.b = 0;
        }
        androidx.lifecycle.MutableLiveData v5_7 = this.c;
        java.util.List v0_5 = this.b;
        String v1_4 = new StringBuilder();
        v1_4.append("显示内容");
        v1_4.append(v5_7);
        v1_4.append("--");
        v1_4.append(v0_5);
        com.yunke.util.j.a("手输号码内容", v1_4.toString());
        androidx.lifecycle.MutableLiveData v5_5 = this.e;
        java.util.List v0_3 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getInputAddDao();
        String v1_2 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getNotNullAPPUser().userId");
        int v2_2 = this.c;
        v5_5.setValue(v0_3.inputAddPersonQueryNotAddedState(v1_2, v2_2, (this.b * v2_2)));
        return;
    }

    public final void k(int p1)
    {
        this.h = p1;
        return;
    }

    public final void l(int p1)
    {
        this.d = p1;
        return;
    }

    public final void m(int p1)
    {
        this.g = p1;
        return;
    }

    public final void n(int p2)
    {
        this.i.setValue(Integer.valueOf(p2));
        return;
    }

    public final void setPageNum(int p1)
    {
        this.b = p1;
        return;
    }
}
