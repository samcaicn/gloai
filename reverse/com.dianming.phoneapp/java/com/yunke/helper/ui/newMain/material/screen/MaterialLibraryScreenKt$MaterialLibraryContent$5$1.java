package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryContent$5$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.runtime.MutableState a;
    final synthetic kotlin.Pair b;
    final synthetic androidx.compose.runtime.snapshots.SnapshotStateMap c;
    final synthetic androidx.compose.runtime.snapshots.SnapshotStateMap d;

    MaterialLibraryScreenKt$MaterialLibraryContent$5$1(androidx.compose.runtime.MutableState p1, kotlin.Pair p2, androidx.compose.runtime.snapshots.SnapshotStateMap p3, androidx.compose.runtime.snapshots.SnapshotStateMap p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        androidx.compose.runtime.MutableState v0_2 = ((kotlin.Pair) this.a.getValue());
        if ((v0_2 != null) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_2, this.b))) {
            kotlin.Pair v1_1 = ((androidx.compose.foundation.lazy.LazyListState) this.c.get(v0_2));
            if ((v1_1 != null) && ((v1_1.getFirstVisibleItemIndex() > 0) || (v1_1.getFirstVisibleItemScrollOffset() != 0))) {
                this.d.put(v0_2, kotlin.TuplesKt.to(Integer.valueOf(v1_1.getFirstVisibleItemIndex()), Integer.valueOf(v1_1.getFirstVisibleItemScrollOffset())));
            }
        }
        this.a.setValue(this.b);
        return;
    }
}
