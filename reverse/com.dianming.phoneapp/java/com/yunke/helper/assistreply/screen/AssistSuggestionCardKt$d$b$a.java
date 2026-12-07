package com.yunke.helper.assistreply.screen;
final class AssistSuggestionCardKt$d$b$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic androidx.compose.runtime.MutableState b;
    final synthetic com.yunke.helper.assistreply.timeline.Suggestion c;
    final synthetic kotlin.jvm.functions.Function1 d;

    AssistSuggestionCardKt$d$b$a(androidx.compose.runtime.MutableState p1, com.yunke.helper.assistreply.timeline.Suggestion p2, kotlin.jvm.functions.Function1 p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$d$b$a(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$d$b$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.jvm.functions.Function1 v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.ResultKt.throwOnFailure(p4);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(350, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$AssistScriptCard$lambda$11(this.b, 0);
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.access$AssistScriptCard$fireSingleTap(this.c, this.d);
        return kotlin.Unit.INSTANCE;
    }
}
