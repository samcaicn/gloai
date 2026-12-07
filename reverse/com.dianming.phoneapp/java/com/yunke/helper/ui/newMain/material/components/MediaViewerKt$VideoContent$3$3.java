package com.yunke.helper.ui.newMain.material.components;
final class MediaViewerKt$VideoContent$3$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic androidx.compose.foundation.layout.ColumnScope a;
    final synthetic android.media.MediaPlayer b;
    final synthetic androidx.compose.runtime.MutableState c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic androidx.compose.runtime.MutableState e;
    final synthetic androidx.compose.runtime.MutableState f;

    MediaViewerKt$VideoContent$3$3(androidx.compose.foundation.layout.ColumnScope p1, android.media.MediaPlayer p2, androidx.compose.runtime.MutableState p3, androidx.compose.runtime.MutableState p4, androidx.compose.runtime.MutableState p5, androidx.compose.runtime.MutableState p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        int v1_0 = this.c;
        androidx.compose.runtime.MutableState v3 = this.e;
        if (com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$21(v1_0) <= 0) {
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } else {
            int v1_2 = ((int) (com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$27(this.d) * ((float) com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$21(v1_0))));
            this.b.seekTo(v1_2);
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$19(v3, ((long) v1_2));
        }
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$25(this.f, 0);
        return;
    }
}
