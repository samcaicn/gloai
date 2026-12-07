package com.yunke.helper.assistreply.screen;
final class AssistPanelScreenKt$r extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic float c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic boolean e;

    AssistPanelScreenKt$r(float p1, kotlin.jvm.functions.Function0 p2, boolean p3, kotlin.coroutines.Continuation p4)
    {
        this.c = p1;
        this.d = p2;
        this.e = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p5, kotlin.coroutines.Continuation p6)
    {
        com.yunke.helper.assistreply.screen.AssistPanelScreenKt$r v0_1 = new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$r(this.c, this.d, this.e, p6);
        v0_1.b = p5;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.PointerInputScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.screen.AssistPanelScreenKt$r) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.PointerInputScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        float v1_1 = this.a;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p10);
            kotlin.Unit v10_6 = ((androidx.compose.ui.input.pointer.PointerInputScope) this.b);
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt$r$a v3_1 = new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$r$a(v10_6.toPx-0680j_4(com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$getSLIDE_TRIGGER_DISTANCE$p()), this.d, v10_6.toPx-0680j_4(this.c), this.e, 0);
            this.a = 1;
            if (v10_6.awaitPointerEventScope(v3_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
