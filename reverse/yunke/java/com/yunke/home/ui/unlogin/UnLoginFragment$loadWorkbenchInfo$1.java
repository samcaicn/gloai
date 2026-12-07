package com.yunke.home.ui.unlogin;
final class UnLoginFragment$loadWorkbenchInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.unlogin.UnLoginFragment this$0;

    public UnLoginFragment$loadWorkbenchInfo$1(com.yunke.home.ui.unlogin.UnLoginFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.unlogin.UnLoginFragment$loadWorkbenchInfo$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.unlogin.UnLoginFragment$loadWorkbenchInfo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p5);
            com.yunke.base.model.UserInfo v5_3 = kotlinx.coroutines.x0.b();
            int v1_0 = new com.yunke.home.ui.unlogin.UnLoginFragment$loadWorkbenchInfo$1$info$1(0);
            this.label = 1;
            p5 = kotlinx.coroutines.g.e(v5_3, v1_0, this);
            if (p5 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                com.yunke.home.ui.unlogin.UnLoginFragment v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                kotlin.e.b(p5);
            }
        }
        if (this.this$0.isAdded()) {
            com.yunke.home.ui.unlogin.UnLoginFragment.N(this.this$0, ((com.yunke.base.model.UserInfo) p5));
            if (!com.yunke.base.data.d.a.t()) {
                if (((com.yunke.base.model.UserInfo) p5) == null) {
                    com.yunke.home.ui.unlogin.UnLoginFragment.S(this.this$0, 0);
                } else {
                    com.yunke.home.ui.unlogin.UnLoginFragment.Q(this.this$0);
                }
            } else {
                com.yunke.home.ui.unlogin.UnLoginFragment.S(this.this$0, 0);
            }
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }
}
