package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$previewRow$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$previewRow$1 a;

    static MaterialPanelContentKt$previewRow$1()
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$previewRow$1.a = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$previewRow$1();
        return;
    }

    MaterialPanelContentKt$previewRow$1()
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
