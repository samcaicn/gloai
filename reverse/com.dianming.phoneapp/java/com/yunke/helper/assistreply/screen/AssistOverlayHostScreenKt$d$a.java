package com.yunke.helper.assistreply.screen;
final class AssistOverlayHostScreenKt$d$a extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic androidx.compose.runtime.MutableState c;

    AssistOverlayHostScreenKt$d$a(androidx.compose.runtime.MutableState p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$d$a v0_1 = new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$d$a(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.AwaitPointerEventScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$d$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.AwaitPointerEventScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p11)
    {
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$d$a v7;
        androidx.compose.ui.input.pointer.AwaitPointerEventScope v4;
        int v1_1;
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_2 = this.a;
        if (v1_2 == 0) {
            kotlin.ResultKt.throwOnFailure(p11);
            v4 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.b);
            this.b = v4;
            this.a = 1;
            v7 = this;
            if (androidx.compose.foundation.gestures.TapGestureDetectorKt.awaitFirstDown$default(v4, 0, 0, this, 2, 0) != v0_0) {
                v1_1 = v4;
                com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.access$AssistOverlayHostScreen$lambda$5(v7.c, 1);
                v7.b = v1_1;
                v7.a = 2;
                if (androidx.compose.foundation.gestures.TapGestureDetectorKt.waitForUpOrCancellation$default(v1_1, 0, this, 1, 0) == v0_0) {
                }
            }
        } else {
            if (v1_2 == 1) {
                v1_1 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.b);
                kotlin.ResultKt.throwOnFailure(p11);
                v7 = this;
            } else {
                if (v1_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_1 = ((androidx.compose.ui.input.pointer.AwaitPointerEventScope) this.b);
                    kotlin.ResultKt.throwOnFailure(p11);
                    v7 = this;
                    v4 = v1_1;
                    com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.access$AssistOverlayHostScreen$lambda$5(v7.c, 0);
                }
            }
        }
        return v0_0;
    }
}
