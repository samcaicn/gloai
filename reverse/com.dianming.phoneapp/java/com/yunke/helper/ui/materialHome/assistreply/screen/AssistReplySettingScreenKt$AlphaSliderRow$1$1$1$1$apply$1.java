package com.yunke.helper.ui.materialHome.assistreply.screen;
final class AssistReplySettingScreenKt$AlphaSliderRow$1$1$1$1$apply$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic androidx.compose.runtime.MutableState b;

    AssistReplySettingScreenKt$AlphaSliderRow$1$1$1$1$apply$1(kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).floatValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(float p3)
    {
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.access$AlphaSliderRow$lambda$14(this.b, p3);
        this.a.invoke(Integer.valueOf(kotlin.math.MathKt.roundToInt((p3 * ((float) 100)))));
        return;
    }
}
