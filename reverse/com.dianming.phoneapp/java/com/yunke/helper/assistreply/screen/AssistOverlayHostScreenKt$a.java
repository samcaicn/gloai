package com.yunke.helper.assistreply.screen;
final class AssistOverlayHostScreenKt$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic androidx.compose.animation.core.Animatable b;

    AssistOverlayHostScreenKt$a(androidx.compose.animation.core.Animatable p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p10)
    {
        String v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        androidx.compose.animation.core.Animatable v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p10);
            androidx.compose.animation.core.Animatable v1_1 = this.b;
            kotlin.Unit v10_6 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(0);
            androidx.compose.animation.core.TweenSpec v3_1 = androidx.compose.animation.core.AnimationSpecKt.tween$default(200, 0, 0, 6, 0);
            this.a = 1;
            if (androidx.compose.animation.core.Animatable.animateTo$default(v1_1, v10_6, v3_1, 0, 0, this, 12, 0) == v0_0) {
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
