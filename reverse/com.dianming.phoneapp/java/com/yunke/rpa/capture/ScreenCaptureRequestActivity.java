package com.yunke.rpa.capture;
public final class ScreenCaptureRequestActivity extends androidx.appcompat.app.AppCompatActivity {
    public static final com.yunke.rpa.capture.ScreenCaptureRequestActivity$Companion a;

    static ScreenCaptureRequestActivity()
    {
        com.yunke.rpa.capture.ScreenCaptureRequestActivity.a = new com.yunke.rpa.capture.ScreenCaptureRequestActivity$Companion(0);
        return;
    }

    public ScreenCaptureRequestActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.rpa.capture.ScreenCaptureRequestActivity p0, com.yunke.rpa.capture.ScreenCaptureIntent p1)
    {
        com.yunke.rpa.capture.ScreenCaptureRequestActivity.K(p0, p1);
        return;
    }

    private static final void K(com.yunke.rpa.capture.ScreenCaptureRequestActivity p1, com.yunke.rpa.capture.ScreenCaptureIntent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        String v0_3 = com.yunke.rpa.capture.ScreenCaptureRequest.b.a();
        if (v0_3 != null) {
            v0_3.k(p2);
        }
        com.yunke.rpa.capture.k.p(p1).x(p2);
        p2.f();
        p2.e();
        com.demon.corektx.ActivityResultApiKt.finishResult(p1, new kotlin.Pair[] {kotlin.TuplesKt.to("resultCode", Integer.valueOf(p2.f()))}));
        return;
    }

    public static final void L(android.content.Context p1)
    {
        com.yunke.rpa.capture.ScreenCaptureRequestActivity.a.a(p1);
        return;
    }

    protected void onCreate(android.os.Bundle p4)
    {
        super.onCreate(p4);
        this.getWindow().addFlags(-2080374784);
        this.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        this.getWindow().setNavigationBarColor(this.getResources().getColor(com.yunke.rpa.R$color.white, 0));
        this.getWindow().getDecorView().setSystemUiVisibility(8192);
        com.yunke.util.g.f(this);
        android.content.Intent v4_6 = this.getSystemService("media_projection");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_6, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
        this.registerForActivityResult(new com.yunke.rpa.capture.ScreenCaptureRequestActivity$ScreenCaptureResultContract(this), new com.yunke.rpa.capture.l(this)).launch(((android.media.projection.MediaProjectionManager) v4_6).createScreenCaptureIntent());
        return;
    }
}
