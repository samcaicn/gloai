package com.yunke.helper.ui.home.viewmodel;
public final class HomeArticleViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int b = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus a;

    static HomeArticleViewModel()
    {
        return;
    }

    public HomeArticleViewModel()
    {
        this.a = new com.yunke.helper.utils.MutableLiveDataStatus();
        return;
    }

    public static final synthetic boolean a(com.yunke.helper.ui.home.viewmodel.HomeArticleViewModel p0, java.util.ArrayList p1, java.util.ArrayList p2)
    {
        return p0.b(p1, p2);
    }

    private final boolean b(java.util.ArrayList p7, java.util.ArrayList p8)
    {
        if (p7.size() == p8.size()) {
            int v0_1 = p7.size();
            int v1_0 = 0;
            int v3 = 0;
            while (v1_0 < v0_1) {
                if (!((com.yunke.common.net.entity.NameIdEntity) p7.get(v1_0)).getName().equals(((com.yunke.common.net.entity.NameIdEntity) p8.get(v1_0)).getName())) {
                    v3 = 1;
                }
                v1_0++;
            }
            return v3;
        } else {
            return 1;
        }
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus c()
    {
        return this.a;
    }

    public final void d()
    {
        this.a.setStart();
        com.yunke.common.net.d.witchNewWxz().V1().enqueue(new com.yunke.helper.ui.home.viewmodel.HomeArticleViewModel$loadArticleTitleData$1(this));
        return;
    }
}
