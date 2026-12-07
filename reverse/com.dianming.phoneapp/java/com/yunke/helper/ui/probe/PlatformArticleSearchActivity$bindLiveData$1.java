package com.yunke.helper.ui.probe;
final class PlatformArticleSearchActivity$bindLiveData$1 implements androidx.lifecycle.Observer {
    public static final com.yunke.helper.ui.probe.PlatformArticleSearchActivity$bindLiveData$1 a;

    static PlatformArticleSearchActivity$bindLiveData$1()
    {
        com.yunke.helper.ui.probe.PlatformArticleSearchActivity$bindLiveData$1.a = new com.yunke.helper.ui.probe.PlatformArticleSearchActivity$bindLiveData$1();
        return;
    }

    PlatformArticleSearchActivity$bindLiveData$1()
    {
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p2)
    {
        com.yunke.util.LogUtils v2_6;
        if (p2 != null) {
            v2_6 = com.yunke.helper.ui.probe.PlatformArticleSearchActivity$bindLiveData$1$WhenMappings.a[p2.ordinal()];
        } else {
            v2_6 = -1;
        }
        if (v2_6 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 RESET");
            return;
        } else {
            if (v2_6 == 2) {
                com.yunke.util.LogUtils.a.c("-----数据状态 START");
                return;
            } else {
                if (v2_6 == 3) {
                    com.yunke.util.LogUtils.a.c("-----数据状态 SUCCESS");
                    return;
                } else {
                    if (v2_6 == 4) {
                        com.yunke.util.LogUtils.a.c("-----数据状态 ERROR");
                        return;
                    } else {
                        if (v2_6 == 5) {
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
