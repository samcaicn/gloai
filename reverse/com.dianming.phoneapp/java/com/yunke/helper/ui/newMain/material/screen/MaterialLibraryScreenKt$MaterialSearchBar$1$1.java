package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialSearchBar$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function0 a;
    final synthetic androidx.compose.ui.focus.FocusManager b;

    MaterialLibraryScreenKt$MaterialSearchBar$1$1(kotlin.jvm.functions.Function0 p1, androidx.compose.ui.focus.FocusManager p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.foundation.text.KeyboardActionScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.text.KeyboardActionScope p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$this$$receiver");
        this.a.invoke();
        androidx.compose.ui.focus.FocusManager.clearFocus$default(this.b, 0, 1, 0);
        return;
    }
}
