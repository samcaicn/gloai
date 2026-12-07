package com.yunke.rpa.business;
final class RPAManager$showDebugWindowIfNeed$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public RPAManager$showDebugWindowIfNeed$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.rpa.business.RPAManager$showDebugWindowIfNeed$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.RPAManager$showDebugWindowIfNeed$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.RPAManager$showDebugWindowIfNeed$1$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p5);
            if (com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().getBoolean("app_show_float_window", 0)) {
                kotlinx.coroutines.a2 v5_4 = kotlinx.coroutines.x0.c();
                com.yunke.rpa.business.RPAManager$showDebugWindowIfNeed$1$1 v1_3 = new com.yunke.rpa.business.RPAManager$showDebugWindowIfNeed$1$1(0);
                this.label = 1;
                if (kotlinx.coroutines.g.e(v5_4, v1_3, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
            }
        }
        return kotlin.l.a;
    }
}
