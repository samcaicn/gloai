package com.yunke.home.ui.task;
final class LiveTaskListFragment$adapter$2$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $it;
    int label;
    final synthetic com.yunke.home.ui.task.LiveTaskListFragment this$0;

    public LiveTaskListFragment$adapter$2$1$1(com.yunke.home.ui.task.LiveTaskListFragment p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$it = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.task.LiveTaskListFragment$adapter$2$1$1(this.this$0, this.$it, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.task.LiveTaskListFragment$adapter$2$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            String v2_3 = ((com.yunke.home.model.response.LiveTask) com.yunke.home.ui.task.LiveTaskListFragment.J(this.this$0).getItem(this.$it));
            if (v2_3 != null) {
                com.yunke.home.ui.task.LiveTaskListFragment.M(this.this$0, v2_3.getId(), this.$it);
                return kotlin.l.a;
            } else {
                return kotlin.l.a;
            }
        }
    }
}
