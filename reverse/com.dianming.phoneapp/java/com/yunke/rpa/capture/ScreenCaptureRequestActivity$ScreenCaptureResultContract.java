package com.yunke.rpa.capture;
public final class ScreenCaptureRequestActivity$ScreenCaptureResultContract extends androidx.activity.result.contract.ActivityResultContract {
    final synthetic com.yunke.rpa.capture.ScreenCaptureRequestActivity a;

    public ScreenCaptureRequestActivity$ScreenCaptureResultContract(com.yunke.rpa.capture.ScreenCaptureRequestActivity p1)
    {
        this.a = p1;
        return;
    }

    public com.yunke.rpa.capture.ScreenCaptureIntent a(int p2, android.content.Intent p3)
    {
        this.a.getResources().getDisplayMetrics();
        return new com.yunke.rpa.capture.ScreenCaptureIntent(p3, p2);
    }

    public android.content.Intent createIntent(android.content.Context p2, android.content.Intent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "intent");
        return p3;
    }

    public bridge synthetic android.content.Intent createIntent(android.content.Context p1, Object p2)
    {
        return this.createIntent(p1, ((android.content.Intent) p2));
    }

    public bridge synthetic Object parseResult(int p1, android.content.Intent p2)
    {
        return this.a(p1, p2);
    }
}
