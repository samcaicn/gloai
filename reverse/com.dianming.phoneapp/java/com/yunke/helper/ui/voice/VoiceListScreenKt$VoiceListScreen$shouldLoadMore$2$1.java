package com.yunke.helper.ui.voice;
final class VoiceListScreenKt$VoiceListScreen$shouldLoadMore$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.foundation.lazy.LazyListState a;

    VoiceListScreenKt$VoiceListScreen$shouldLoadMore$2$1(androidx.compose.foundation.lazy.LazyListState p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        int v1_0;
        Boolean v0_3 = this.a.getLayoutInfo();
        int v1_3 = ((androidx.compose.foundation.lazy.LazyListItemInfo) kotlin.collections.CollectionsKt.lastOrNull(v0_3.getVisibleItemsInfo()));
        int v2 = 0;
        if (v1_3 == 0) {
            v1_0 = 0;
        } else {
            v1_0 = v1_3.getIndex();
        }
        if ((v0_3.getTotalItemsCount() > 0) && (v1_0 >= (v0_3.getTotalItemsCount() - 3))) {
            v2 = 1;
        }
        return Boolean.valueOf(v2);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
