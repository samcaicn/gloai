package com.yunke.helper.assistreply.screen;
final class AssistOverlayHostScreenKt$b extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic androidx.compose.animation.core.Animatable c;
    final synthetic androidx.compose.runtime.State d;

    AssistOverlayHostScreenKt$b(androidx.compose.animation.core.Animatable p1, androidx.compose.runtime.State p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$b(this.c, this.d, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$b) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p14)
    {
        Object v0_6;
        Object v8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.ResultKt.throwOnFailure(p14);
            com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest v12 = com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.access$AssistOverlayHostScreen$lambda$8(this.d);
            if (v12 != null) {
                long v2_0 = this.c;
                int v6_1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(1065353216);
                Object v0_3 = androidx.compose.animation.core.AnimationSpecKt.tween$default(200, 0, 0, 6, 0);
                this.a = v12;
                this.b = 2;
                if (androidx.compose.animation.core.Animatable.animateTo$default(v2_0, v6_1, v0_3, 0, 0, this, 12, 0) != v8) {
                    v0_6 = v12;
                    com.yunke.helper.assistreply.AssistOverlayCoordinator.a.r(v0_6.c());
                    Object v0_11 = this.c;
                    Float v1_5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(0);
                    this.a = 0;
                    this.b = 3;
                    if (v0_11.snapTo(v1_5, this) != v8) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        return v8;
                    }
                    kotlin.ResultKt.throwOnFailure(p14);
                }
            } else {
                int v6_3 = this.c;
                Float v1_2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(0);
                Object v0_7 = androidx.compose.animation.core.AnimationSpecKt.tween$default(200, 0, 0, 6, 0);
                this.b = 1;
                if (androidx.compose.animation.core.Animatable.animateTo$default(v6_3, v1_2, v0_7, 0, 0, this, 12, 0) == v8) {
                    return v8;
                }
            }
        } else {
            if (v0_2 != 1) {
                if (v0_2 == 2) {
                    v0_6 = ((com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest) this.a);
                    kotlin.ResultKt.throwOnFailure(p14);
                } else {
                    if (v0_2 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
