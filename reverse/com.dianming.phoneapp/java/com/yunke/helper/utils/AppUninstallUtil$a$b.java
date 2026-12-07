package com.yunke.helper.utils;
final class AppUninstallUtil$a$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic kotlin.jvm.functions.Function2 b;
    final synthetic boolean c;
    final synthetic java.util.List d;

    AppUninstallUtil$a$b(kotlin.jvm.functions.Function2 p1, boolean p2, java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.utils.AppUninstallUtil$a$b(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.utils.AppUninstallUtil$a$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p3);
            int v3_5 = this.b;
            if (v3_5 == 0) {
                return 0;
            } else {
                v3_5.invoke(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(this.c), this.d);
                return kotlin.Unit.INSTANCE;
            }
        }
    }
}
