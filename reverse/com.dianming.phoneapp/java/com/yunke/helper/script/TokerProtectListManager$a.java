package com.yunke.helper.script;
final class TokerProtectListManager$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic int b;
    final synthetic int c;
    final synthetic int d;

    TokerProtectListManager$a(int p1, int p2, int p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.script.TokerProtectListManager$a(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.TokerProtectListManager$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        int v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(1500, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        if ((this.b == com.yunke.helper.script.TokerProtectListManager.b()) && (com.yunke.helper.script.TokerProtectListManager.c())) {
            com.yunke.helper.script.TokerProtectListManager.d(com.yunke.helper.script.TokerProtectListManager.a, this.c, (this.d + 1), this.b);
        }
        return kotlin.Unit.INSTANCE;
    }
}
