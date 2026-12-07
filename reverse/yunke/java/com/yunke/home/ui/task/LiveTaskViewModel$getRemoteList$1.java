package com.yunke.home.ui.task;
final class LiveTaskViewModel$getRemoteList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    final synthetic int $status;
    int label;
    final synthetic com.yunke.home.ui.task.LiveTaskViewModel this$0;

    public LiveTaskViewModel$getRemoteList$1(com.yunke.home.ui.task.LiveTaskViewModel p1, int p2, int p3, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$status = p2;
        this.$pageNum = p3;
        this.$pageSize = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.task.LiveTaskViewModel$getRemoteList$1(this.this$0, this.$status, this.$pageNum, this.$pageSize, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.task.LiveTaskViewModel$getRemoteList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        com.android.lib.base.data.Resource v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p7);
                androidx.lifecycle.MutableLiveData v7_12 = com.yunke.home.ui.task.LiveTaskViewModel.b(this.this$0);
                Object[] v1_0 = this.$status;
                int v4 = this.$pageNum;
                int v5 = this.$pageSize;
                this.label = 1;
                p7 = v7_12.H(v1_0, v4, v5, this);
                if (p7 != v0_0) {
                    com.android.lib.base.data.Resource v0_2 = new java.util.ArrayList();
                    Object[] v1_2 = ((com.yunke.home.model.response.PageData) p7).getList();
                    if ((v1_2 != null) && ((v1_2.isEmpty() ^ String v3_0) == 1)) {
                        v0_2.addAll(((com.yunke.home.model.response.PageData) p7).getList());
                    }
                    if (v0_2.isEmpty()) {
                        com.yunke.home.ui.task.LiveTaskViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
                    } else {
                        com.yunke.home.ui.task.LiveTaskViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v0_2));
                        com.android.lib.base.data.Resource v0_5 = com.blankj.utilcode.util.i.g(v0_2);
                        Object[] v1_8 = new StringBuilder();
                        v1_8.append("paster_get2--json");
                        v1_8.append(v0_5);
                        v1_8.append(" ");
                        Object[] v1_9 = new Object[0];
                        timber.log.Timber.a.a(v1_8.toString(), v1_9);
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v6_1 = new IllegalStateException;
                    v6_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_1;
                } else {
                    kotlin.e.b(p7);
                }
            }
        } catch (androidx.lifecycle.MutableLiveData v7_10) {
            com.yunke.home.ui.task.LiveTaskViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v7_10));
            Object[] v1_10 = new Object[0];
            timber.log.Timber.a.t(v7_10, "getLiveTaskList error", v1_10);
        }
        return kotlin.l.a;
    }
}
