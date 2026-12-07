package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingFuncIconKt$HostingFuncIcon$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;
    final synthetic int b;

    HostingFuncIconKt$HostingFuncIcon$2$1(String p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(androidx.appcompat.widget.AppCompatImageView p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "iv");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getTag(), this.a)) {
            p3.setTag(this.a);
            ((com.bumptech.glide.l) ((com.bumptech.glide.l) com.bumptech.glide.b.F(p3.getContext()).O(this.a).x0(this.b)).i()).p1(p3);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((androidx.appcompat.widget.AppCompatImageView) p1));
        return kotlin.Unit.INSTANCE;
    }
}
