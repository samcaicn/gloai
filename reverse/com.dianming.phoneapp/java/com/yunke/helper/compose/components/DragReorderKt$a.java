package com.yunke.helper.compose.components;
final class DragReorderKt$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.compose.components.DragReorderState c;

    DragReorderKt$a(com.yunke.helper.compose.components.DragReorderState p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.compose.components.DragReorderKt$a v0_1 = new com.yunke.helper.compose.components.DragReorderKt$a(this.c, p4);
        v0_1.b = p3;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.PointerInputScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.compose.components.DragReorderKt$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.PointerInputScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        float v1_2 = this.a;
        if (v1_2 == 0) {
            kotlin.ResultKt.throwOnFailure(p10);
            kotlin.Unit v10_6 = ((androidx.compose.ui.input.pointer.PointerInputScope) this.b);
            com.yunke.helper.compose.components.DragReorderKt$a$a v3_1 = new com.yunke.helper.compose.components.DragReorderKt$a$a(v10_6.getViewConfiguration().getLongPressTimeoutMillis(), this.c, v10_6.toPx-0680j_4(this.c.g()), 0);
            this.a = 1;
            if (androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(v10_6, v3_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
