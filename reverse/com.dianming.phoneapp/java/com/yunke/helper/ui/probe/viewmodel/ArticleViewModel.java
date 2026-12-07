package com.yunke.helper.ui.probe.viewmodel;
public final class ArticleViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int e = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus a;
    private String b;
    private int c;
    private int d;

    static ArticleViewModel()
    {
        return;
    }

    public ArticleViewModel()
    {
        this.a = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.b = "";
        this.c = 1;
        this.d = 10;
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.probe.viewmodel.ArticleViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.c(p1);
        return;
    }

    public final String a()
    {
        return this.b;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus b()
    {
        return this.a;
    }

    public final void c(boolean p2)
    {
        if (p2 == null) {
            this.c = (this.c + 1);
        } else {
            this.c = 1;
        }
        this.a.setStart();
        retrofit2.Call v2_2 = new com.yunke.common.net.request.LabelIdBody().setPageNum(this.c).setPageSize(this.d);
        if (!android.text.TextUtils.isEmpty(this.b)) {
            v2_2.setLabelId(this.b);
        }
        com.yunke.common.net.d.witchNewWxz().X1(v2_2).enqueue(new com.yunke.helper.ui.probe.viewmodel.ArticleViewModel$loadArticleData$1(this));
        return;
    }

    public final void e(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public void extras(android.os.Bundle p2)
    {
        super.extras(p2);
        if (p2 != null) {
            String v2_4;
            String v2_3 = ((com.yunke.common.net.entity.NameIdEntity) p2.getParcelable("articleItem"));
            if (v2_3 == null) {
                v2_4 = 0;
            } else {
                v2_4 = v2_3.getId();
            }
            this.b = String.valueOf(v2_4);
        }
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
