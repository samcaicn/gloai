package com.yunke.helper.ui.newMain.material.match;
final class MatchResultContentKt$MatchClosePreviewOverlay$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic androidx.compose.foundation.layout.BoxScope a;
    final synthetic int b;

    MatchResultContentKt$MatchClosePreviewOverlay$3(androidx.compose.foundation.layout.BoxScope p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.access$MatchClosePreviewOverlay(this.a, p2, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.b | 1)));
        return;
    }
}
