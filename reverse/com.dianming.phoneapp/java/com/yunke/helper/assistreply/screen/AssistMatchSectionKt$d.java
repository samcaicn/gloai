package com.yunke.helper.assistreply.screen;
final class AssistMatchSectionKt$d extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;

    AssistMatchSectionKt$d(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p1, kotlin.jvm.functions.Function0 p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt.access$AssistMatchExpandedCard(this.a, this.b, p3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.c | 1)));
        return;
    }
}
