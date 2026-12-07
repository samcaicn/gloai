package com.yunke.helper.compose.components;
final class ScriptLibraryKeyWordsItemKt$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int a;

    ScriptLibraryKeyWordsItemKt$a(int p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.compose.components.ScriptLibraryKeyWordsItemKt.access$ScriptLibraryKeyItem(p1, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.a | 1)));
        return;
    }
}
