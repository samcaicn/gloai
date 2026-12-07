package com.yunke.rpa.util;
final class ByAuto$gestures$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.accessibilityservice.GestureDescription$Builder $builder;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $result;
    Object L$0;
    Object L$1;
    int label;

    public ByAuto$gestures$1$1(kotlin.jvm.internal.Ref$BooleanRef p1, android.accessibilityservice.GestureDescription$Builder p2, kotlin.coroutines.c p3)
    {
        this.$result = p1;
        this.$builder = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.util.ByAuto$gestures$1$1(this.$result, this.$builder, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.util.ByAuto$gestures$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        Boolean v0_1;
        Boolean v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p8);
            Object v8_3 = this.$result;
            Object v1_3 = this.$builder;
            this.L$0 = v1_3;
            this.L$1 = v8_3;
            this.label = 1;
            kotlinx.coroutines.n v3_1 = new kotlinx.coroutines.n(kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.c(this), 1);
            v3_1.initCancellability();
            n3.d.c().b().c().dispatchGesture(v1_3.build(), new com.yunke.rpa.util.ByAuto$gestures$1$1$1$1(v3_1), new android.os.Handler(android.os.Looper.getMainLooper()));
            Object v1_2 = v3_1.getResult();
            if (v1_2 == kotlin.coroutines.intrinsics.a.e()) {
                d4.f.c(this);
            }
            if (v1_2 != v0_0) {
                v0_1 = v8_3;
                p8 = v1_2;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v7_1 = new IllegalStateException;
                v7_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_1;
            } else {
                v0_1 = ((kotlin.jvm.internal.Ref$BooleanRef) this.L$1);
                kotlin.e.b(p8);
            }
        }
        v0_1.element = ((Boolean) p8).booleanValue();
        return kotlin.l.a;
    }
}
