package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$ZoomableImage$3$3$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel b;

    MediaViewerKt$ZoomableImage$3$3$1(String p1, com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(androidx.appcompat.widget.AppCompatImageView p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "iv");
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p3.getTag(), this.a)) && (this.a.length() > 0)) {
            p3.setTag(this.a);
            ((com.bumptech.glide.l) com.bumptech.glide.b.F(p3.getContext()).O(this.b.d()).B()).p1(p3);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((androidx.appcompat.widget.AppCompatImageView) p1));
        return kotlin.Unit.INSTANCE;
    }
}
