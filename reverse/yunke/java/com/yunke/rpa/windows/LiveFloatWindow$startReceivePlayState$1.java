package com.yunke.rpa.windows;
final class LiveFloatWindow$startReceivePlayState$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.live.databinding.FloatWindowBinding $binding;
    int label;

    public LiveFloatWindow$startReceivePlayState$1(com.yunke.live.databinding.FloatWindowBinding p1, kotlin.coroutines.c p2)
    {
        this.$binding = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.windows.LiveFloatWindow$startReceivePlayState$1(this.$binding, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.windows.LiveFloatWindow$startReceivePlayState$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.windows.a0 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p5);
            String v5_3 = h.a.b;
            com.yunke.rpa.windows.a0 v1_4 = new com.yunke.rpa.windows.LiveFloatWindow$startReceivePlayState$1$1(0);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of kotlinx.coroutines.flow.LintKt.catch>");
            String v5_1 = kotlinx.coroutines.flow.e.f(v5_3, v1_4);
            com.yunke.rpa.windows.a0 v1_1 = new com.yunke.rpa.windows.a0(this.$binding);
            this.label = 1;
            if (v5_1.collect(v1_1, this) == v0) {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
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
