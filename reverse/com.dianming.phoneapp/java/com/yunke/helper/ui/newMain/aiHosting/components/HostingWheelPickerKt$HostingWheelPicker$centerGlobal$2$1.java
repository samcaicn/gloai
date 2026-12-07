package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingWheelPickerKt$HostingWheelPicker$centerGlobal$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.foundation.lazy.LazyListState a;

    HostingWheelPickerKt$HostingWheelPicker$centerGlobal$2$1(androidx.compose.foundation.lazy.LazyListState p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Integer invoke()
    {
        Integer v0_4;
        Integer v0_3 = this.a.getLayoutInfo();
        int v1_2 = ((v0_3.getViewportStartOffset() + v0_3.getViewportEndOffset()) / 2);
        Integer v0_2 = v0_3.getVisibleItemsInfo().iterator();
        if (v0_2.hasNext()) {
            Object v2_1 = v0_2.next();
            if (v0_2.hasNext()) {
                int v3_2 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v2_1);
                int v3_5 = Math.abs(((v3_2.getOffset() + (v3_2.getSize() / 2)) - v1_2));
                do {
                    boolean v4_3 = v0_2.next();
                    int v5_1 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v4_3);
                    int v5_4 = Math.abs(((v5_1.getOffset() + (v5_1.getSize() / 2)) - v1_2));
                    if (v3_5 > v5_4) {
                        v2_1 = v4_3;
                        v3_5 = v5_4;
                    }
                } while(v0_2.hasNext());
            }
            v0_4 = v2_1;
        } else {
            v0_4 = 0;
        }
        Integer v0_6;
        Integer v0_5 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v0_4);
        if (v0_5 == null) {
            v0_6 = 0;
        } else {
            v0_6 = v0_5.getIndex();
        }
        return Integer.valueOf(v0_6);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
