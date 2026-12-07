package com.yunke.helper.ui.task;
final class HistoryTaskActivity$bindLiveData$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.task.HistoryTaskActivity a;

    HistoryTaskActivity$bindLiveData$1(com.yunke.helper.ui.task.HistoryTaskActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p6)
    {
        com.yunke.view.PTRefresh v6_14;
        if (p6 != null) {
            v6_14 = com.yunke.helper.ui.task.HistoryTaskActivity$bindLiveData$1$WhenMappings.a[p6.ordinal()];
        } else {
            v6_14 = -1;
        }
        com.yunke.view.PTRefresh v2 = 0;
        if (v6_14 == -1) {
            throw new kotlin.NotImplementedError(0, 1, 0);
        } else {
            if (v6_14 == 1) {
                com.yunke.helper.ui.task.viewmodel.HistoryTaskViewModel.e(this.a.R(), 0, 1, 0);
                return;
            } else {
                if (v6_14 == 2) {
                    com.yunke.view.PTRefresh v6_6 = com.yunke.helper.ui.task.HistoryTaskActivity.M(this.a);
                    if (v6_6 != null) {
                        v2 = v6_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2.srlTaskHistory.setRefreshing(1);
                    return;
                } else {
                    if (v6_14 == 3) {
                        com.yunke.view.PTRefresh v6_9 = com.yunke.helper.ui.task.HistoryTaskActivity.M(this.a);
                        if (v6_9 != null) {
                            v2 = v6_9;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2.srlTaskHistory.setRefreshing(0);
                        return;
                    } else {
                        if (v6_14 == 4) {
                            com.yunke.view.PTRefresh v6_13 = com.yunke.helper.ui.task.HistoryTaskActivity.M(this.a);
                            if (v6_13 != null) {
                                v2 = v6_13;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v2.srlTaskHistory.setRefreshing(0);
                            return;
                        } else {
                            if (v6_14 == 5) {
                                com.yunke.view.PTRefresh v6_17 = com.yunke.helper.ui.task.HistoryTaskActivity.M(this.a);
                                if (v6_17 != null) {
                                    v2 = v6_17;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                v2.srlTaskHistory.setRefreshing(0);
                                return;
                            } else {
                                return;
                            }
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
