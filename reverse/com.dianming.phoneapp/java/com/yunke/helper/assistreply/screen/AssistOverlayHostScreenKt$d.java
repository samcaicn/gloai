package com.yunke.helper.assistreply.screen;
final class AssistOverlayHostScreenKt$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic androidx.compose.runtime.MutableState c;

    AssistOverlayHostScreenKt$d(androidx.compose.runtime.MutableState p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$d v0_1 = new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$d(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.PointerInputScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$d) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.PointerInputScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$d$a v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(p6);
            kotlin.Unit v6_6 = ((androidx.compose.ui.input.pointer.PointerInputScope) this.b);
            com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$d$a v1_0 = new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$d$a(this.c, 0);
            this.a = 1;
            if (v6_6.awaitPointerEventScope(v1_0, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
