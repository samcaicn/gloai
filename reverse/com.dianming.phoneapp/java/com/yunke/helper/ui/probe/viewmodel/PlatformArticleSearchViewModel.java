package com.yunke.helper.ui.probe.viewmodel;
public final class PlatformArticleSearchViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int d = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus a;
    private int b;
    private final int c;

    static PlatformArticleSearchViewModel()
    {
        return;
    }

    public PlatformArticleSearchViewModel()
    {
        this.a = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.b = 1;
        this.c = 10;
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.probe.viewmodel.PlatformArticleSearchViewModel p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        p0.b(p1, p2);
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus a()
    {
        return this.a;
    }

    public final void b(String p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keyWord");
        if (p3 == null) {
            this.b = (this.b + 1);
        } else {
            this.b = 1;
        }
        this.a.setStart();
        com.yunke.common.net.d.witchNewWxz().X1(new com.yunke.common.net.request.LabelIdBody().setPageNum(this.b).setPageSize(this.c).setTitle(p2)).enqueue(new com.yunke.helper.ui.probe.viewmodel.PlatformArticleSearchViewModel$loadSearch$1(this));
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

    public final void setPageNum(int p1)
    {
        this.b = p1;
        return;
    }
}
