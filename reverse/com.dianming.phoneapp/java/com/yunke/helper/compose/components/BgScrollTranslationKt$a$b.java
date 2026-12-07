package com.yunke.helper.compose.components;
final class BgScrollTranslationKt$a$b implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic androidx.compose.runtime.snapshots.SnapshotStateMap a;

    BgScrollTranslationKt$a$b(androidx.compose.runtime.snapshots.SnapshotStateMap p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(androidx.compose.foundation.lazy.LazyListLayoutInfo p3, kotlin.coroutines.Continuation p4)
    {
        p4 = this.a;
        kotlin.Unit v3_2 = p3.getVisibleItemsInfo().iterator();
        while (v3_2.hasNext()) {
            Integer v0_1 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v3_2.next());
            p4.put(kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_1.getIndex()), kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_1.getSize()));
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((androidx.compose.foundation.lazy.LazyListLayoutInfo) p1), p2);
    }
}
