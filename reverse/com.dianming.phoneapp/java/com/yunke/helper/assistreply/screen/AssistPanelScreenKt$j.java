package com.yunke.helper.assistreply.screen;
final class AssistPanelScreenKt$j extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic androidx.compose.foundation.ScrollState b;
    final synthetic float c;
    final synthetic androidx.compose.runtime.MutableState d;

    AssistPanelScreenKt$j(androidx.compose.foundation.ScrollState p1, float p2, androidx.compose.runtime.MutableState p3, kotlin.coroutines.Continuation p4)
    {
        this.b = p1;
        this.c = p2;
        this.d = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$j(this.b, this.c, this.d, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.screen.AssistPanelScreenKt$j) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p3);
            if ((!this.b.isScrollInProgress()) && (this.b.getMaxValue() > 0)) {
                int v0_6;
                if (((float) (this.b.getMaxValue() - this.b.getValue())) > this.c) {
                    v0_6 = 0;
                } else {
                    v0_6 = 1;
                }
                com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistSuggestionList$lambda$11(this.d, v0_6);
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
