package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingWheelPickerKt$HostingWheelPicker$2$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.foundation.lazy.LazyListState a;

    HostingWheelPickerKt$HostingWheelPicker$2$1$1(androidx.compose.foundation.lazy.LazyListState p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(this.a.isScrollInProgress());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
