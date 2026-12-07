package com.yunke.helper.ui.newMain.material.components;
public final class MediaViewerKt$VideoContent$1$invoke$$inlined$onDispose$1 implements androidx.compose.runtime.DisposableEffectResult {
    final synthetic android.media.MediaPlayer a;

    public MediaViewerKt$VideoContent$1$invoke$$inlined$onDispose$1(android.media.MediaPlayer p1)
    {
        this.a = p1;
        return;
    }

    public void dispose()
    {
        this.a.release();
        return;
    }
}
