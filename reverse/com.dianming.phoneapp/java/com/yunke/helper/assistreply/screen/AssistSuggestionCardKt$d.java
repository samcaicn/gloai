package com.yunke.helper.assistreply.screen;
final class AssistSuggestionCardKt$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.assistreply.timeline.Suggestion c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic boolean e;
    final synthetic androidx.compose.runtime.MutableState f;
    final synthetic kotlinx.coroutines.CoroutineScope g;

    AssistSuggestionCardKt$d(com.yunke.helper.assistreply.timeline.Suggestion p1, kotlin.jvm.functions.Function1 p2, boolean p3, androidx.compose.runtime.MutableState p4, kotlinx.coroutines.CoroutineScope p5, kotlin.coroutines.Continuation p6)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        this.f = p4;
        this.g = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$d v0_1 = new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$d(this.c, this.d, this.e, this.f, this.g, p9);
        v0_1.b = p8;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.PointerInputScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$d) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.PointerInputScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p12)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.jvm.functions.Function1 v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p12);
            androidx.compose.ui.input.pointer.PointerInputScope v3_1 = ((androidx.compose.ui.input.pointer.PointerInputScope) this.b);
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$d$a v5_0 = new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$d$a(this.c, this.d, this.e, this.f);
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$d$b v7_1 = new com.yunke.helper.assistreply.screen.AssistSuggestionCardKt$d$b(this.c, this.d, this.g, this.f);
            this.a = 1;
            if (androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapGestures$default(v3_1, 0, v5_0, 0, v7_1, this, 5, 0) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p12);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
