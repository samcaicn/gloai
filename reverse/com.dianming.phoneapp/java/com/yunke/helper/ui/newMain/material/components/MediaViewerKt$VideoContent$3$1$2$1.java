package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$VideoContent$3$1$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.ui.input.pointer.PointerInputScope a;
    final synthetic android.media.MediaPlayer b;
    final synthetic androidx.compose.runtime.MutableState c;

    MediaViewerKt$VideoContent$3$1$2$1(androidx.compose.ui.input.pointer.PointerInputScope p1, android.media.MediaPlayer p2, androidx.compose.runtime.MutableState p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p3)
    {
        this.invoke-k-4lQ0M(((androidx.compose.ui.geometry.Offset) p3).unbox-impl());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke-k-4lQ0M(long p2)
    {
        kotlin.Unit v2_0 = this.b;
        kotlin.Result$Companion v3 = this.c;
        if (!v2_0.isPlaying()) {
            v2_0.start();
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$16(v3, 1);
        } else {
            v2_0.pause();
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$16(v3, 0);
        }
        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        return;
    }
}
