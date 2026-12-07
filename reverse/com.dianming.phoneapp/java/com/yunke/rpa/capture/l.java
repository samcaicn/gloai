package com.yunke.rpa.capture;
public final synthetic class l implements androidx.activity.result.ActivityResultCallback {
    public final synthetic com.yunke.rpa.capture.ScreenCaptureRequestActivity a;

    public synthetic l(com.yunke.rpa.capture.ScreenCaptureRequestActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void onActivityResult(Object p2)
    {
        com.yunke.rpa.capture.ScreenCaptureRequestActivity.J(this.a, ((com.yunke.rpa.capture.ScreenCaptureIntent) p2));
        return;
    }
}
