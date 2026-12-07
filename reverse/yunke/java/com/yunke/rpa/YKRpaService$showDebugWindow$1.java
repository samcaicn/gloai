package com.yunke.rpa;
final class YKRpaService$showDebugWindow$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $isShow;
    int label;
    final synthetic com.yunke.rpa.YKRpaService this$0;

    public YKRpaService$showDebugWindow$1(boolean p1, com.yunke.rpa.YKRpaService p2, kotlin.coroutines.c p3)
    {
        this.$isShow = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.YKRpaService$showDebugWindow$1(this.$isShow, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.YKRpaService$showDebugWindow$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            kotlinx.coroutines.flow.q v6_9 = kotlinx.coroutines.x0.c();
            String v1_0 = new com.yunke.rpa.YKRpaService$showDebugWindow$1$1(this.$isShow, 0);
            this.label = 1;
            if (kotlinx.coroutines.g.e(v6_9, v1_0, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putBoolean("app_show_float_window", this.$isShow);
        com.yunke.rpa.YKRpaService.access$get_debugWindowFlow$p(this.this$0).setValue(d4.a.a(this.$isShow));
        return kotlin.l.a;
    }
}
