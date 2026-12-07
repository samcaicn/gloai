package com.yunke.home.ui.liveStream.quicklive;
final class CameraUIHelper$observeCameraState$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.CameraUIHelper this$0;

    public CameraUIHelper$observeCameraState$1(com.yunke.home.ui.liveStream.quicklive.CameraUIHelper p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.camera.core.CameraState) p1));
        return kotlin.l.a;
    }

    public final void invoke(androidx.camera.core.CameraState p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(com.yunke.home.ui.liveStream.quicklive.CameraUIHelper.b(this.this$0).requireContext(), "requireContext(...)");
        timber.log.Timber$a v3_3 = com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$observeCameraState$1$a.a[p4.getType().ordinal()];
        if (v3_3 == 1) {
            Object[] v2_0 = new Object[0];
            timber.log.Timber.a.a("CameraState: Pending Open", v2_0);
        } else {
            if (v3_3 == 2) {
                Object[] v2_1 = new Object[0];
                timber.log.Timber.a.a("CameraState: Opening", v2_1);
            } else {
                if (v3_3 == 3) {
                    Object[] v2_2 = new Object[0];
                    timber.log.Timber.a.a("CameraState: Open", v2_2);
                } else {
                    if (v3_3 == 4) {
                        Object[] v2_3 = new Object[0];
                        timber.log.Timber.a.a("CameraState: Closing", v2_3);
                    } else {
                        if (v3_3 == 5) {
                            Object[] v2_4 = new Object[0];
                            timber.log.Timber.a.a("CameraState: Closed", v2_4);
                        }
                    }
                }
            }
        }
        timber.log.Timber$a v3_11 = p4.getError();
        if (v3_11 != null) {
            switch (v3_11.getCode()) {
                case 1:
                    String v0_17 = new Object[0];
                    timber.log.Timber.a.a("Max cameras in use", v0_17);
                    break;
                case 2:
                    String v0_16 = new Object[0];
                    timber.log.Timber.a.a("Camera in use", v0_16);
                    return;
                case 3:
                    String v0_15 = new Object[0];
                    timber.log.Timber.a.a("Other recoverable error", v0_15);
                    return;
                case 4:
                    String v0_14 = new Object[0];
                    timber.log.Timber.a.a("Stream config error", v0_14);
                    return;
                case 5:
                    String v0_13 = new Object[0];
                    timber.log.Timber.a.a("Camera disabled", v0_13);
                    return;
                case 6:
                    String v0_12 = new Object[0];
                    timber.log.Timber.a.a("Fatal error", v0_12);
                    return;
                case 7:
                    String v0_11 = new Object[0];
                    timber.log.Timber.a.a("Do not disturb mode enabled", v0_11);
                    return;
                default:
            }
        }
        return;
    }
}
