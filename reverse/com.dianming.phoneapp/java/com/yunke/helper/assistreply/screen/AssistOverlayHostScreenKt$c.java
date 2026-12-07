package com.yunke.helper.assistreply.screen;
final class AssistOverlayHostScreenKt$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic float a;
    final synthetic androidx.compose.animation.core.Animatable b;
    final synthetic androidx.compose.animation.core.Animatable c;

    AssistOverlayHostScreenKt$c(float p1, androidx.compose.animation.core.Animatable p2, androidx.compose.animation.core.Animatable p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.GraphicsLayerScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.GraphicsLayerScope p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$this$graphicsLayer");
        p4.setAlpha(this.a);
        p4.setTranslationX(((((Number) this.b.getValue()).floatValue() + ((Number) this.c.getValue()).floatValue()) * androidx.compose.ui.geometry.Size.getWidth-impl(p4.getSize-NH-jbRc())));
        return;
    }
}
