package com.yunke.rpa.capture;
public final class ScreenCaptureRequestActivity$Companion {

    private ScreenCaptureRequestActivity$Companion()
    {
        return;
    }

    public synthetic ScreenCaptureRequestActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final void a(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        android.content.Intent v0_2 = new android.content.Intent();
        v0_2.setClass(p4, com.yunke.rpa.capture.ScreenCaptureRequestActivity).addFlags(268435456);
        p4.startActivity(v0_2);
        return;
    }
}
