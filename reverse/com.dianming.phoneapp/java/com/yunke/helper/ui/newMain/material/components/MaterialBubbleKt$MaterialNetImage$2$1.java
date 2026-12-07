package com.yunke.helper.ui.newMain.material.components;
final class MaterialBubbleKt$MaterialNetImage$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;
    final synthetic int b;

    MaterialBubbleKt$MaterialNetImage$2$1(String p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(androidx.appcompat.widget.AppCompatImageView p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "iv");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.getTag(), this.a)) {
            p4.setTag(this.a);
            com.bumptech.glide.l v0_4 = com.bumptech.glide.b.F(p4.getContext()).O(this.a).i();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "with(iv.context)\n       …            .centerCrop()");
            com.bumptech.glide.l v0_5 = ((com.bumptech.glide.l) v0_4);
            com.bumptech.glide.l v1_2 = this.b;
            if (v1_2 != null) {
                ((com.bumptech.glide.l) v0_5.x0(v1_2)).x(this.b);
            }
            v0_5.p1(p4);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((androidx.appcompat.widget.AppCompatImageView) p1));
        return kotlin.Unit.INSTANCE;
    }
}
