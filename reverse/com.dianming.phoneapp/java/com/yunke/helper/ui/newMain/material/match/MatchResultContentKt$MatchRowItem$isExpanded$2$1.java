package com.yunke.helper.ui.newMain.material.match;
final class MatchResultContentKt$MatchRowItem$isExpanded$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel a;
    final synthetic androidx.compose.runtime.State b;

    MatchResultContentKt$MatchRowItem$isExpanded$2$1(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p1, androidx.compose.runtime.State p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(this.a.m(), ((com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState) this.b.getValue()).f()));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
