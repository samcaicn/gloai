package com.yunke.capture;
public class b$b extends com.yunke.capture.b$a implements com.yunke.capture.b, com.yunke.capture.a {
    private static final int e = 17777;
    private com.yunke.capture.a$b c;
    private android.app.Activity d;

    public b$b(com.yunke.capture.a$b p1, android.app.Activity p2)
    {
        this.c = p1;
        this.d = p2;
        p1.a(17777, this);
        return;
    }

    public void b(int p1, int p2, android.content.Intent p3)
    {
        this.b = p3;
        this.c.d(this);
        this.c(p2, p3);
        return;
    }

    public void request()
    {
        android.app.Activity v0 = this.d;
        v0.startActivityForResult(((android.media.projection.MediaProjectionManager) v0.getSystemService("media_projection")).createScreenCaptureIntent(), 17777);
        return;
    }
}
