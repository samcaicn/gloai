package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingWheelPickerKt$HostingWheelPicker$3$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.List a;
    final synthetic float b;
    final synthetic androidx.compose.runtime.State c;

    HostingWheelPickerKt$HostingWheelPicker$3$1(java.util.List p1, float p2, androidx.compose.runtime.State p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyListScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyListScope p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$this$LazyColumn");
        androidx.compose.foundation.lazy.LazyListScope.items$default(p9, this.a.size(), com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$3$1$1.a, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(175496364, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingWheelPickerKt$HostingWheelPicker$3$1$2(this.a, this.b, this.c)), 4, 0);
        return;
    }
}
