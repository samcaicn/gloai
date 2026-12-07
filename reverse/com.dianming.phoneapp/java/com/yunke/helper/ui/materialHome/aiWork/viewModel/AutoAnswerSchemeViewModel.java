package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AutoAnswerSchemeViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int f = 8;
    private androidx.lifecycle.MutableLiveData b;
    private final String c;
    private int d;
    private int e;

    static AutoAnswerSchemeViewModel()
    {
        return;
    }

    public AutoAnswerSchemeViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.b = new androidx.lifecycle.MutableLiveData();
        int v2_5 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "getNotNullAPPUser().userId");
        super.c = v2_5;
        super.d = 10;
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoAnswerSchemeViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.c(p1);
        return;
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.b;
    }

    public final String b()
    {
        return this.c;
    }

    public final void c(boolean p4)
    {
        if (p4 == null) {
            this.e = (this.e + 1);
        } else {
            this.e = 0;
        }
        this.b.postValue(com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getAutoReplyGroupDao().autoReplyGroupQueryScheme(this.c, (this.e * 10), this.d));
        return;
    }

    public final void e(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void f(boolean p4, int p5)
    {
        com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getAutoReplyGroupDao().autoReplyGroupQueryGroupUpdateSwitch(p4, new java.util.Date(), p5, this.c);
        return;
    }

    public final int getPageNum()
    {
        return this.e;
    }

    public final int getPageSize()
    {
        return this.d;
    }

    public final void setPageNum(int p1)
    {
        this.e = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.d = p1;
        return;
    }
}
