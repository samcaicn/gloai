package com.yunke.helper.autoTask;
final class AiMoreAppInfoActivity$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.autoTask.AiMoreAppInfoActivity b;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef c;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef d;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef e;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef f;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef g;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef h;

    AiMoreAppInfoActivity$a(com.yunke.helper.autoTask.AiMoreAppInfoActivity p1, kotlin.jvm.internal.Ref$BooleanRef p2, kotlin.jvm.internal.Ref$BooleanRef p3, kotlin.jvm.internal.Ref$BooleanRef p4, kotlin.jvm.internal.Ref$BooleanRef p5, kotlin.jvm.internal.Ref$BooleanRef p6, kotlin.jvm.internal.Ref$BooleanRef p7, kotlin.coroutines.Continuation p8)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        this.e = p4;
        this.f = p5;
        this.g = p6;
        this.h = p7;
        super(2, p8);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p10, kotlin.coroutines.Continuation p11)
    {
        return new com.yunke.helper.autoTask.AiMoreAppInfoActivity$a(this.b, this.c, this.d, this.e, this.f, this.g, this.h, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiMoreAppInfoActivity$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.autoTask.AiMoreAppInfoActivity v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            com.yunke.helper.autoTask.AiMoreAppInfoActivity v1_1 = this.b;
            kotlin.Unit v10_6 = this.c.element;
            boolean v3_0 = this.d.element;
            boolean v4_1 = this.e.element;
            boolean v5_1 = this.f.element;
            boolean v6_1 = this.g.element;
            boolean v7_1 = this.h.element;
            this.a = 1;
            if (v1_1.R(v10_6, v3_0, v4_1, v5_1, v6_1, v7_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
