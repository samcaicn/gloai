package com.yunke.helper.ui.probe.frag;
final class PlatformArticleFragment$bindLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.probe.frag.PlatformArticleFragment a;

    PlatformArticleFragment$bindLiveData$1(com.yunke.helper.ui.probe.frag.PlatformArticleFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p5)
    {
        com.yunke.util.LogUtils v5_9;
        if (p5 != null) {
            v5_9 = com.yunke.helper.ui.probe.frag.PlatformArticleFragment$bindLiveData$1$WhenMappings.a[p5.ordinal()];
        } else {
            v5_9 = -1;
        }
        String v1 = 0;
        if (v5_9 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 RESET");
            com.yunke.helper.ui.probe.viewmodel.ArticleViewModel.d(com.yunke.helper.ui.probe.frag.PlatformArticleFragment.q(this.a), 0, 1, 0);
            return;
        } else {
            if (v5_9 == 2) {
                com.yunke.util.LogUtils.a.c("-----数据状态 START");
                return;
            } else {
                if (v5_9 == 3) {
                    com.yunke.util.LogUtils.a.c("-----数据状态 SUCCESS");
                    return;
                } else {
                    if (v5_9 == 4) {
                        com.yunke.util.LogUtils.a.c("-----数据状态 ERROR");
                        return;
                    } else {
                        if (v5_9 == 5) {
                            com.yunke.util.LogUtils v5_10 = com.yunke.helper.ui.probe.frag.PlatformArticleFragment.o(this.a);
                            if (v5_10 != null) {
                                v1 = v5_10;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v1.srlArticle.setRefreshing(0);
                            com.yunke.util.LogUtils.a.c("-----数据状态 COMPLETE");
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((com.yunke.helper.utils.LiveDataStatus) p1));
        return;
    }
}
