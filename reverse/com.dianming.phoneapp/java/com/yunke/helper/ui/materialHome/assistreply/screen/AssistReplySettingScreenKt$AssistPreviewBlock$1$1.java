package com.yunke.helper.ui.materialHome.assistreply.screen;
final class AssistReplySettingScreenKt$AssistPreviewBlock$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function0 a;

    AssistReplySettingScreenKt$AssistPreviewBlock$1$1(kotlin.jvm.functions.Function0 p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.graphics.GraphicsLayerScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.graphics.GraphicsLayerScope p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$this$graphicsLayer");
        p2.setAlpha(((Number) this.a.invoke()).floatValue());
        return;
    }
}
