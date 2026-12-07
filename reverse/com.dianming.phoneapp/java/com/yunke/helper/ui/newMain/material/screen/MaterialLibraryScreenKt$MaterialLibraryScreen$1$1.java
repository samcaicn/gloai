package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryScreen$1$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlin.jvm.functions.Function1 a;

    MaterialLibraryScreenKt$MaterialLibraryScreen$1$1(kotlin.jvm.functions.Function1 p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(String p1, kotlin.coroutines.Continuation p2)
    {
        this.a.invoke(p1);
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((String) p1), p2);
    }
}
