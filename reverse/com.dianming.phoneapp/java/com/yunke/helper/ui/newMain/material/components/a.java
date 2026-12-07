package com.yunke.helper.ui.newMain.material.components;
public final synthetic class a implements android.media.MediaPlayer$OnPreparedListener {
    public final synthetic androidx.compose.runtime.MutableState a;
    public final synthetic androidx.compose.runtime.MutableState b;
    public final synthetic androidx.compose.runtime.MutableState c;

    public synthetic a(androidx.compose.runtime.MutableState p1, androidx.compose.runtime.MutableState p2, androidx.compose.runtime.MutableState p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onPrepared(android.media.MediaPlayer p4)
    {
        com.yunke.helper.ui.newMain.material.components.MediaViewerKt$VideoContent$1$listener$1.b(this.a, this.b, this.c, p4);
        return;
    }
}
