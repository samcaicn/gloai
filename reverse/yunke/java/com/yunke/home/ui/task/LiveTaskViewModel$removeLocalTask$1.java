package com.yunke.home.ui.task;
final class LiveTaskViewModel$removeLocalTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $position;
    final synthetic String $taskId;
    int label;
    final synthetic com.yunke.home.ui.task.LiveTaskViewModel this$0;

    public LiveTaskViewModel$removeLocalTask$1(com.yunke.home.ui.task.LiveTaskViewModel p1, String p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$taskId = p2;
        this.$position = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.task.LiveTaskViewModel$removeLocalTask$1(this.this$0, this.$taskId, this.$position, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.task.LiveTaskViewModel$removeLocalTask$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        kotlin.Pair v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p5);
                com.android.lib.base.data.Resource v5_11 = com.yunke.home.ui.task.LiveTaskViewModel.b(this.this$0);
                kotlin.Pair v1_0 = this.$taskId;
                this.label = 1;
                if (v5_11.w0(v1_0, 4, this) != v0_0) {
                    com.android.lib.base.data.Resource v5_3 = com.yunke.home.ui.task.LiveTaskViewModel.a(this.this$0);
                    kotlin.Pair v1_2 = this.$taskId;
                    this.label = 2;
                    if (v5_3.u(v1_2, this) != v0_0) {
                        com.yunke.home.ui.task.LiveTaskViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(kotlin.f.a(this.$taskId, d4.a.c(this.$position))));
                    } else {
                        return v0_0;
                    }
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 == 1) {
                    kotlin.e.b(p5);
                } else {
                    if (v1_1 != 2) {
                        kotlin.l v4_1 = new IllegalStateException;
                        v4_1("call to \'resume\' before \'invoke\' with coroutine");
                        throw v4_1;
                    } else {
                        kotlin.e.b(p5);
                    }
                }
            }
        } catch (com.android.lib.base.data.Resource v5_6) {
            timber.log.Timber.a.s(v5_6);
            com.yunke.home.ui.task.LiveTaskViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v5_6));
        }
        return kotlin.l.a;
    }
}
