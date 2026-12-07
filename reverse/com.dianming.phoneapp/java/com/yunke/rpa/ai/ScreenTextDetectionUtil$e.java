package com.yunke.rpa.ai;
final class ScreenTextDetectionUtil$e extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;
    final synthetic String c;
    final synthetic String d;
    final synthetic com.yunke.repository.model.ScreenQueryRegion e;
    final synthetic boolean f;
    final synthetic String g;
    final synthetic boolean h;
    final synthetic com.yunke.rpa.ai.TextMatchMode i;
    final synthetic String j;

    ScreenTextDetectionUtil$e(String p1, String p2, String p3, com.yunke.repository.model.ScreenQueryRegion p4, boolean p5, String p6, boolean p7, com.yunke.rpa.ai.TextMatchMode p8, String p9, kotlin.coroutines.Continuation p10)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        this.g = p6;
        this.h = p7;
        this.i = p8;
        this.j = p9;
        super(2, p10);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p12, kotlin.coroutines.Continuation p13)
    {
        return new com.yunke.rpa.ai.ScreenTextDetectionUtil$e(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, p13);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.rpa.ai.ScreenTextDetectionUtil$e) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p15)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p15);
            IllegalStateException v15_4 = kotlinx.coroutines.Dispatchers.getIO();
            com.yunke.rpa.ai.ScreenTextDetectionUtil$e$a v3_0 = new com.yunke.rpa.ai.ScreenTextDetectionUtil$e$a(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, 0);
            this.a = 1;
            IllegalStateException v15_1 = kotlinx.coroutines.BuildersKt.withContext(v15_4, v3_0, this);
            if (v15_1 != v0_0) {
                return v15_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p15);
                return p15;
            }
        }
    }
}
