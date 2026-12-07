package com.yunke.capture;
public final synthetic class c implements android.media.ImageReader$OnImageAvailableListener {
    public final synthetic com.yunke.capture.e a;

    public synthetic c(com.yunke.capture.e p1)
    {
        this.a = p1;
        return;
    }

    public final void onImageAvailable(android.media.ImageReader p2)
    {
        com.yunke.capture.e.a(this.a, p2);
        return;
    }
}
