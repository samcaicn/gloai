package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingWheelPickerKt$HostingWheelPicker$1$1$2 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic int b;

    HostingWheelPickerKt$HostingWheelPicker$1$1$2(kotlin.jvm.functions.Function1 p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final Object a(int p2, kotlin.coroutines.Continuation p3)
    {
        this.a.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt((p2 % this.b)));
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((Number) p1).intValue(), p2);
    }
}
