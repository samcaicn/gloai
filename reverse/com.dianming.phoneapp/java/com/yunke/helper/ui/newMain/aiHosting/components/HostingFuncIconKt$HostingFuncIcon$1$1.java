package com.yunke.helper.ui.newMain.aiHosting.components;
final class HostingFuncIconKt$HostingFuncIcon$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic int a;

    HostingFuncIconKt$HostingFuncIcon$1$1(int p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final androidx.appcompat.widget.AppCompatImageView a(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "ctx");
        androidx.appcompat.widget.AppCompatImageView v0_2 = new androidx.appcompat.widget.AppCompatImageView(p3);
        v0_2.setLayoutParams(new android.view.ViewGroup$LayoutParams(this.a, this.a));
        v0_2.setScaleType(android.widget.ImageView$ScaleType.CENTER_CROP);
        return v0_2;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((android.content.Context) p1));
    }
}
