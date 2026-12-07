package com.yunke.helper.assistreply.screen;
final class AssistOverlayHostScreenKt$e extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$e a;

    static AssistOverlayHostScreenKt$e()
    {
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$e.a = new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$e();
        return;
    }

    AssistOverlayHostScreenKt$e()
    {
        super(1);
        return;
    }

    public final androidx.compose.animation.ContentTransform invoke(androidx.compose.animation.AnimatedContentScope p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$this$AnimatedContent");
        return androidx.compose.animation.AnimatedContentKt.with(androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally(androidx.compose.animation.core.AnimationSpecKt.tween$default(200, 0, 0, 6, 0), com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$e$a.a).plus(androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(200, 0, int v1, 6, v1), 0, 2, 0)), androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally(androidx.compose.animation.core.AnimationSpecKt.tween$default(200, 0, 0, 6, 0), com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$e$b.a).plus(androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(androidx.compose.animation.core.AnimationSpecKt.tween$default(200, 0, v1, 6, v1), 0, 2, 0)));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((androidx.compose.animation.AnimatedContentScope) p1));
    }
}
