package com.yunke.helper.newScript.core;
final class ScriptStep$Loop$Companion$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef b;
    final synthetic java.util.List c;

    ScriptStep$Loop$Companion$b(kotlin.jvm.internal.Ref$BooleanRef p1, java.util.List p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.newScript.core.ScriptStep$Loop$Companion$b(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.core.ScriptStep$Loop$Companion$b) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            com.yunke.helper.newScript.core.LoopBatch v4_7 = this.b;
            if (!v4_7.element) {
                v4_7.element = 1;
                java.util.List v0_2 = this.c;
                return new com.yunke.helper.newScript.core.LoopBatch(v0_2, 0, kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_2.size()));
            } else {
                return new com.yunke.helper.newScript.core.LoopBatch(kotlin.collections.CollectionsKt.emptyList(), 0, kotlin.coroutines.jvm.internal.Boxing.boxInt(this.c.size()));
            }
        }
    }
}
