package com.yunke.helper.ui.newMain.material.components;
public final synthetic class b implements android.media.MediaPlayer$OnCompletionListener {
    public final synthetic androidx.compose.runtime.MutableState a;

    public synthetic b(androidx.compose.runtime.MutableState p1)
    {
        this.a = p1;
        return;
    }

    public final void onCompletion(android.media.MediaPlayer p2)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$1$listener$1.a(this.a, p2);
        return;
    }
}
