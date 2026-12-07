package com.yunke.rpa.util;
final class ByAuto$gestures$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.accessibilityservice.GestureDescription$Builder $builder;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $result;
    private synthetic Object L$0;
    int label;

    public ByAuto$gestures$1(kotlin.jvm.internal.Ref$BooleanRef p1, android.accessibilityservice.GestureDescription$Builder p2, kotlin.coroutines.c p3)
    {
        this.$result = p1;
        this.$builder = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        com.yunke.rpa.util.ByAuto$gestures$1 v0_1 = new com.yunke.rpa.util.ByAuto$gestures$1(this.$result, this.$builder, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.util.ByAuto$gestures$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v6_3 = new IllegalStateException;
            v6_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v6_3;
        } else {
            kotlin.e.b(p7);
            return kotlinx.coroutines.g.b(((kotlinx.coroutines.m0) this.L$0), 0, 0, new com.yunke.rpa.util.ByAuto$gestures$1$1(this.$result, this.$builder, 0), 3, 0);
        }
    }
}
