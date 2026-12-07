package com.yunke.home.ui.liveStream.quicklive;
final class CameraUIHelper$displayManager$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.liveStream.quicklive.CameraUIHelper this$0;

    public CameraUIHelper$displayManager$2(com.yunke.home.ui.liveStream.quicklive.CameraUIHelper p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final android.hardware.display.DisplayManager invoke()
    {
        android.hardware.display.DisplayManager v1_5 = com.yunke.home.ui.liveStream.quicklive.CameraUIHelper.b(this.this$0).requireContext().getSystemService("display");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        return ((android.hardware.display.DisplayManager) v1_5);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
