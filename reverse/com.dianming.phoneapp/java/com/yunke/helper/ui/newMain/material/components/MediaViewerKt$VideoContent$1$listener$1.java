package com.yunke.helper.ui.newMain.material.components;
public final class MediaViewerKt$VideoContent$1$listener$1 implements android.view.TextureView$SurfaceTextureListener {
    final synthetic android.media.MediaPlayer a;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel b;
    final synthetic androidx.compose.runtime.MutableState c;
    final synthetic androidx.compose.runtime.MutableState d;
    final synthetic androidx.compose.runtime.MutableState e;

    MediaViewerKt$VideoContent$1$listener$1(android.media.MediaPlayer p1, com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p2, androidx.compose.runtime.MutableState p3, androidx.compose.runtime.MutableState p4, androidx.compose.runtime.MutableState p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        return;
    }

    public static synthetic void a(androidx.compose.runtime.MutableState p0, android.media.MediaPlayer p1)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$1$listener$1.d(p0, p1);
        return;
    }

    public static synthetic void b(androidx.compose.runtime.MutableState p0, androidx.compose.runtime.MutableState p1, androidx.compose.runtime.MutableState p2, android.media.MediaPlayer p3)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$1$listener$1.c(p0, p1, p2, p3);
        return;
    }

    private static final void c(androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3, androidx.compose.runtime.MutableState p4, android.media.MediaPlayer p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$durationMs$delegate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$aspectRatio$delegate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$isPlaying$delegate");
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$22(p2, ((long) p5.getDuration()));
        if ((p5.getVideoWidth() > 0) && (p5.getVideoHeight() > 0)) {
            com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$13(p3, (((float) p5.getVideoWidth()) / ((float) p5.getVideoHeight())));
        }
        p5.start();
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$16(p4, 1);
        return;
    }

    private static final void d(androidx.compose.runtime.MutableState p0, android.media.MediaPlayer p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$isPlaying$delegate");
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt.access$VideoContent$lambda$16(p0, 0);
        return;
    }

    public void onSurfaceTextureAvailable(android.graphics.SurfaceTexture p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "surface");
        try {
            this.a.setSurface(new android.view.Surface(p3));
            this.a.setDataSource(this.b.d());
            this.a.setScreenOnWhilePlaying(1);
            this.a.setOnPreparedListener(new com.yunke.helper.ui.newMain.material.components.a(this.c, this.d, this.e));
            this.a.setOnCompletionListener(new com.yunke.helper.ui.newMain.material.components.b(this.e));
            this.a.prepareAsync();
        } catch (Exception) {
        }
        return;
    }

    public boolean onSurfaceTextureDestroyed(android.graphics.SurfaceTexture p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "surface");
        return 1;
    }

    public void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture p1, int p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "surface");
        return;
    }

    public void onSurfaceTextureUpdated(android.graphics.SurfaceTexture p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "surface");
        return;
    }
}
