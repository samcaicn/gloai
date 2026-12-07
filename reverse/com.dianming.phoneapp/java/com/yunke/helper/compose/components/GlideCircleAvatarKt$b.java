package com.yunke.helper.compose.components;
final class GlideCircleAvatarKt$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;
    final synthetic int b;
    final synthetic int c;
    final synthetic long d;

    GlideCircleAvatarKt$b(String p1, int p2, int p3, long p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(1);
        return;
    }

    public final void a(androidx.appcompat.widget.AppCompatImageView p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "iv");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p7.getTag(), this.a)) {
            p7.setTag(this.a);
            ((com.bumptech.glide.l) ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p7.getContext()).O(this.a).x0(this.b)).i()).L0(new com.yunke.common.f(p7.getContext(), this.c, androidx.compose.ui.graphics.ColorKt.toArgb-8_81llA(this.d)))).p1(p7);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((androidx.appcompat.widget.AppCompatImageView) p1));
        return kotlin.Unit.INSTANCE;
    }
}
