package com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel;
public final class ScriptLibraryGroupViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int e = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private int c;
    private int d;

    static ScriptLibraryGroupViewModel()
    {
        return;
    }

    public ScriptLibraryGroupViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = 1;
        this.d = 10;
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryGroupViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.c(p1);
        return;
    }

    public final void a(int p3)
    {
        com.yunke.common.net.d.witchNewWxz().h1(new com.yunke.common.net.request.MaterialInfoBody().setId(p3)).enqueue(new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryGroupViewModel$deleteGroup$1(this, p3));
        return;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.b;
    }

    public final void c(boolean p3)
    {
        if (p3 == null) {
            this.c = (this.c + 1);
        } else {
            this.c = 1;
        }
        com.yunke.common.net.d.witchNewWxz().E(new com.yunke.common.net.request.IsPagingBody().pageNum(this.c).pageSize(this.d).isPage(Boolean.TRUE)).enqueue(new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryGroupViewModel$getGroupData$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.a;
    }

    public final void f(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        com.yunke.common.net.d.witchNewWxz().t0(new com.yunke.common.net.request.ScriptGroupUpdateBody().setId(Integer.valueOf(Integer.parseInt(p3))).setName(p4)).enqueue(new com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryGroupViewModel$updateLabel$1());
        return;
    }

    public final int getPageNum()
    {
        return this.c;
    }

    public final int getPageSize()
    {
        return this.d;
    }

    public final void setPageNum(int p1)
    {
        this.c = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.d = p1;
        return;
    }
}
