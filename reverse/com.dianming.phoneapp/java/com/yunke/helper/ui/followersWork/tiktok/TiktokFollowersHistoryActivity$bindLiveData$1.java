package com.yunke.helper.ui.followersWork.tiktok;
final class TiktokFollowersHistoryActivity$bindLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity a;

    TiktokFollowersHistoryActivity$bindLiveData$1(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p6)
    {
        com.yunke.view.PTRefresh v6_9;
        if (p6 != null) {
            v6_9 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity$bindLiveData$1$WhenMappings.a[p6.ordinal()];
        } else {
            v6_9 = -1;
        }
        if (v6_9 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 task RESET");
            com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.Q(this.a).f(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.P(this.a), 0, 1);
            return;
        } else {
            com.yunke.util.LogUtils v3 = 0;
            if (v6_9 == 2) {
                com.yunke.view.PTRefresh v6_4 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.M(this.a);
                if (v6_4 != null) {
                    v3 = v6_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v3.srlTokerRecord.setRefreshing(1);
                com.yunke.util.LogUtils.a.c("-----数据状态 task START");
                return;
            } else {
                if (v6_9 == 3) {
                    com.yunke.view.PTRefresh v6_10 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.M(this.a);
                    if (v6_10 != null) {
                        v3 = v6_10;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v3.srlTokerRecord.setRefreshing(0);
                    com.yunke.util.LogUtils.a.c("-----数据状态 task SUCCESS");
                    return;
                } else {
                    if (v6_9 == 4) {
                        com.yunke.view.PTRefresh v6_14 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.M(this.a);
                        if (v6_14 != null) {
                            v3 = v6_14;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v3.srlTokerRecord.setRefreshing(0);
                        com.yunke.util.LogUtils.a.c("-----数据状态 task ERROR");
                        return;
                    } else {
                        if (v6_9 == 5) {
                            com.yunke.view.PTRefresh v6_18 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.M(this.a);
                            if (v6_18 != null) {
                                v3 = v6_18;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v3.srlTokerRecord.setRefreshing(0);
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
