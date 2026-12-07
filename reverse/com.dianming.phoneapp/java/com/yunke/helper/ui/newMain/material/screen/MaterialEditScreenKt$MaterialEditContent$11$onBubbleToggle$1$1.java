package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEditScreenKt$MaterialEditContent$11$onBubbleToggle$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.runtime.MutableState a;

    MaterialEditScreenKt$MaterialEditContent$11$onBubbleToggle$1$1(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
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
        int v3_1;
        androidx.compose.runtime.MutableState v0 = this.a;
        int v1_0 = com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.access$MaterialEditContent$lambda$40$lambda$27(v0);
        if ((v1_0 == 0) || (v1_0.intValue() != p3)) {
            v3_1 = Integer.valueOf(p3);
        } else {
            v3_1 = 0;
        }
        com.yunke.helper.ui.newMain.material.screen.MaterialEditScreenKt.access$MaterialEditContent$lambda$40$lambda$28(v0, v3_1);
        return;
    }
}
