package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingWheelPickerKt$HostingWheelPicker$2$1$2 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic androidx.compose.foundation.lazy.LazyListState a;
    final synthetic int b;
    final synthetic int c;

    HostingWheelPickerKt$HostingWheelPicker$2$1$2(androidx.compose.foundation.lazy.LazyListState p1, int p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final Object a(boolean p4, kotlin.coroutines.Continuation p5)
    {
        if (p4 == null) {
            kotlin.Unit v4_5 = this.a.getFirstVisibleItemIndex();
            int v1 = this.c;
            int v0_4 = ((v4_5 - this.b) / v1);
            if (v0_4 != 0) {
                androidx.compose.foundation.lazy.LazyListState v2 = this.a;
                kotlin.Unit v4_3 = v2.scrollToItem((v4_5 - (v0_4 * v1)), v2.getFirstVisibleItemScrollOffset(), p5);
                if (v4_3 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    return v4_3;
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((Boolean) p1).booleanValue(), p2);
    }
}
