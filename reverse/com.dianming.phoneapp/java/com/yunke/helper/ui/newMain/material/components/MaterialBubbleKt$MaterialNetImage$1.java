package com.yunke.helper.ui.newMain.material.components;
final class MaterialBubbleKt$MaterialNetImage$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialNetImage$1 a;

    static MaterialBubbleKt$MaterialNetImage$1()
    {
        com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialNetImage$1.a = new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialNetImage$1();
        return;
    }

    MaterialBubbleKt$MaterialNetImage$1()
    {
        super(1);
        return;
    }

    public final androidx.appcompat.widget.AppCompatImageView a(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "ctx");
        androidx.appcompat.widget.AppCompatImageView v0_2 = new androidx.appcompat.widget.AppCompatImageView(p2);
        v0_2.setScaleType(android.widget.ImageView$ScaleType.CENTER_CROP);
        return v0_2;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((android.content.Context) p1));
    }
}
