package com.yunke.helper.ui.newMain.screen;
final class TaskRecordScreenKt$TaskRecordScreen$10$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.foundation.lazy.LazyListState a;

    TaskRecordScreenKt$TaskRecordScreen$10$1$1(androidx.compose.foundation.lazy.LazyListState p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Integer invoke()
    {
        Integer v0_1 = this.a.getLayoutInfo();
        int v1_6 = v0_1.getVisibleItemsInfo().iterator();
        while (v1_6.hasNext()) {
            long v2_0 = v1_6.next();
            if (kotlin.jvm.internal.Intrinsics.areEqual(((androidx.compose.foundation.lazy.LazyListItemInfo) v2_0).getKey(), "calendar")) {
            }
            int v1_3;
            long v2_1 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v2_0);
            int v1_2 = ((androidx.compose.foundation.lazy.LazyListItemInfo) kotlin.collections.CollectionsKt.lastOrNull(v0_1.getVisibleItemsInfo()));
            if (v1_2 == 0) {
                v1_3 = 0;
            } else {
                v1_3 = v1_2.getKey();
            }
            int v1_4 = kotlin.jvm.internal.Intrinsics.areEqual(v1_3, "sticky_fill");
            java.util.ListIterator v5_1 = v0_1.getVisibleItemsInfo();
            java.util.ListIterator v5_2 = v5_1.listIterator(v5_1.size());
            while (v5_2.hasPrevious()) {
                androidx.compose.foundation.lazy.LazyListItemInfo v6_2 = v5_2.previous();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((androidx.compose.foundation.lazy.LazyListItemInfo) v6_2).getKey(), "sticky_fill")) {
                }
                androidx.compose.foundation.lazy.LazyListItemInfo v6_3 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v6_2);
                int v4_7 = ((v0_1.getTotalItemsCount() - 1) - v1_4);
                if ((v2_1 != 0) && ((v6_3 != null) && (v6_3.getIndex() == v4_7))) {
                    return Integer.valueOf((((v2_1.getOffset() - (v6_3.getOffset() + v6_3.getSize())) - v0_1.getAfterContentPadding()) + androidx.compose.ui.unit.IntSize.getHeight-impl(v0_1.getViewportSize-YbymL2g())));
                } else {
                    return 0;
                }
            }
            v6_2 = 0;
        }
        v2_0 = 0;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
