package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEditScreenKt$MaterialEditScreen$2$1 implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlin.jvm.functions.Function1 a;

    MaterialEditScreenKt$MaterialEditScreen$2$1(kotlin.jvm.functions.Function1 p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(boolean p1, kotlin.coroutines.Continuation p2)
    {
        this.a.invoke(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(p1));
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((Boolean) p1).booleanValue(), p2);
    }
}
