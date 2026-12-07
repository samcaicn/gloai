package com.yunke.capture;
public class ScreenCaptureRequestActivity extends android.app.Activity {
    private com.yunke.capture.a$b a;
    private com.yunke.capture.b b;
    private com.yunke.capture.b$c c;

    public ScreenCaptureRequestActivity()
    {
        this.a = new com.yunke.capture.a$b();
        return;
    }

    public static void a(android.content.Context p1, com.yunke.capture.b$c p2)
    {
        p1.startActivity(new android.content.Intent(p1, com.yunke.capture.ScreenCaptureRequestActivity).addFlags(268435456));
        return;
    }

    protected void onActivityResult(int p2, int p3, android.content.Intent p4)
    {
        this.a.b(p2, p3, p4);
        this.finish();
        return;
    }

    protected void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        com.yunke.capture.b v2_2 = new com.yunke.capture.b$b(this.a, this);
        this.b = v2_2;
        v2_2.a(this.c);
        this.b.request();
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        this.c = 0;
        com.yunke.capture.b v1 = this.b;
        if (v1 != null) {
            v1.cancel();
            this.b = 0;
            return;
        } else {
            return;
        }
    }
}
