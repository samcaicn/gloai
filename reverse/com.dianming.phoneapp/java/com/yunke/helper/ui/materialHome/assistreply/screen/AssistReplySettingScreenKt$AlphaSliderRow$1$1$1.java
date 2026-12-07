package com.yunke.helper.ui.materialHome.assistreply.screen;
final class AssistReplySettingScreenKt$AlphaSliderRow$1$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic androidx.compose.runtime.MutableState d;

    AssistReplySettingScreenKt$AlphaSliderRow$1$1$1(kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.MutableState p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public static final synthetic float a(androidx.compose.ui.input.pointer.PointerInputScope p0, float p1)
    {
        return com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$1$1.b(p0, p1);
    }

    private static final float b(androidx.compose.ui.input.pointer.PointerInputScope p3, float p4)
    {
        float v0_2 = p3.toPx-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.k7());
        return kotlin.ranges.RangesKt.coerceIn(((((p4 - v0_2) / kotlin.ranges.RangesKt.coerceAtLeast((((float) androidx.compose.ui.unit.IntSize.getWidth-impl(p3.getSize-YbymL2g())) - (((float) 2) * v0_2)), 1065353216)) * 1060320051) + 1050253722), 1050253722, 1065353216);
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$1$1 v0_1 = new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$1$1(this.c, this.d, p5);
        v0_1.b = p4;
        return v0_1;
    }

    public final Object invoke(androidx.compose.ui.input.pointer.PointerInputScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$1$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((androidx.compose.ui.input.pointer.PointerInputScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.a;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p10);
            androidx.compose.ui.input.pointer.PointerInputScope v7_1 = ((androidx.compose.ui.input.pointer.PointerInputScope) this.b);
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$1$1$1 v3_1 = new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$1$1$1(v7_1.getViewConfiguration().getTouchSlop(), this.c, this.d, v7_1, 0);
            this.a = 1;
            if (androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(v7_1, v3_1, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p10);
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
