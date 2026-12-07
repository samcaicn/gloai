package com.yunke.helper.compose.components;
final class BgScrollTranslationKt$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.foundation.lazy.LazyListState a;
    final synthetic androidx.compose.runtime.snapshots.SnapshotStateMap b;

    BgScrollTranslationKt$c(androidx.compose.foundation.lazy.LazyListState p1, androidx.compose.runtime.snapshots.SnapshotStateMap p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public final Integer invoke()
    {
        Integer v0_2 = this.a.getFirstVisibleItemIndex();
        int v2 = 0;
        int v3_1 = 0;
        while (v2 < v0_2) {
            int v4_3;
            int v4_2 = ((Integer) this.b.get(Integer.valueOf(v2)));
            if (v4_2 == 0) {
                v4_3 = 0;
            } else {
                v4_3 = v4_2.intValue();
            }
            v3_1 += v4_3;
            v2++;
        }
        return Integer.valueOf((v3_1 + this.a.getFirstVisibleItemScrollOffset()));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
