package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$VideoContent$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic android.view.TextureView a;
    final synthetic android.media.MediaPlayer b;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic androidx.compose.runtime.MutableState e;
    final synthetic androidx.compose.runtime.MutableState f;

    MediaViewerKt$VideoContent$1(android.view.TextureView p1, android.media.MediaPlayer p2, com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p3, androidx.compose.runtime.MutableState p4, androidx.compose.runtime.MutableState p5, androidx.compose.runtime.MutableState p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        super(1);
        return;
    }

    public final androidx.compose.runtime.DisposableEffectResult invoke(androidx.compose.runtime.DisposableEffectScope p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$this$DisposableEffect");
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$1$listener$1 v1_1 = new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$1$listener$1(this.b, this.c, this.d, this.e, this.f);
        this.a.setSurfaceTextureListener(v1_1);
        android.media.MediaPlayer v8_2 = this.a.getSurfaceTexture();
        if (v8_2 != null) {
            v1_1.onSurfaceTextureAvailable(v8_2, 0, 0);
        }
        return new com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$1$invoke$$inlined$onDispose$1(this.b);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((androidx.compose.runtime.DisposableEffectScope) p1));
    }
}
