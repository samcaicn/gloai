package com.yunke.helper.ui.newMain.material.model;
final class MaterialUiModelsKt$toLibraryRow$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt$toLibraryRow$2 a;

    static MaterialUiModelsKt$toLibraryRow$2()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt$toLibraryRow$2.a = new com.yunke.helper.ui.newMain.material.model.MaterialUiModelsKt$toLibraryRow$2();
        return;
    }

    MaterialUiModelsKt$toLibraryRow$2()
    {
        super(1);
        return;
    }

    public final CharSequence invoke(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "it");
        if (!kotlin.text.StringsKt.startsWith$default(p5, "#", 0, 2, 0)) {
            StringBuilder v0_1 = new StringBuilder();
            v0_1.append("#");
            v0_1.append(p5);
            return v0_1.toString();
        } else {
            return p5;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((String) p1));
    }
}
