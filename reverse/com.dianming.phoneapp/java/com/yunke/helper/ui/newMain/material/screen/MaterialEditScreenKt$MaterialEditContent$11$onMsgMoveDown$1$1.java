package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEditScreenKt$MaterialEditContent$11$onMsgMoveDown$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function2 a;
    final synthetic androidx.compose.runtime.MutableState b;

    MaterialEditScreenKt$MaterialEditContent$11$onMsgMoveDown$1$1(kotlin.jvm.functions.Function2 p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(int p3)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.access$MaterialEditContent$lambda$40$lambda$28(this.b, 0);
        this.a.invoke(Integer.valueOf(p3), Integer.valueOf(1));
        return;
    }
}
