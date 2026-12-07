package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupCreateSheetKt$MaterialGroupCreateSheet$1$submitCreate$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic String a;
    final synthetic com.yunke.helper.compose.components.ThrottleState b;
    final synthetic kotlin.jvm.functions.Function1 c;

    MaterialGroupCreateSheetKt$MaterialGroupCreateSheet$1$submitCreate$1(String p1, com.yunke.helper.compose.components.ThrottleState p2, kotlin.jvm.functions.Function1 p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        if ((this.a.length() > 0) && (com.yunke.helper.compose.components.ThrottleState.d(this.b, 0, 1, 0))) {
            this.c.invoke(this.a);
        }
        return;
    }
}
