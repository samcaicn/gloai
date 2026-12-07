package com.yunke.helper.ui.newMain.material.screen;
final class MaterialEditScreenKt$MaterialEditScreen$onAddVoiceMessage$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel a;

    MaterialEditScreenKt$MaterialEditScreen$onAddVoiceMessage$1$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialEditViewModel p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((String) p1), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "duration");
        this.a.o(p2, p3);
        return;
    }
}
