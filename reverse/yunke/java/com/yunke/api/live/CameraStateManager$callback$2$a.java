package com.yunke.api.live;
public final class CameraStateManager$callback$2$a extends android.hardware.camera2.CameraManager$AvailabilityCallback {

    public CameraStateManager$callback$2$a()
    {
        return;
    }

    public void onCameraAvailable(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "cameraId");
        super.onCameraAvailable(p6);
        timber.log.Timber$b v5_1 = timber.log.Timber.a;
        StringBuilder v1_5 = v5_1.v("CameraMonitor");
        String v2_3 = new StringBuilder();
        v2_3.append("摄像头可用（可能已关闭）: ");
        v2_3.append(p6);
        Object[] v4 = new Object[0];
        v1_5.a(v2_3.toString(), v4);
        if (kotlin.jvm.internal.Intrinsics.areEqual(p6, "0")) {
            com.yunke.api.live.CameraStateManager.c(0);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(p6, "1")) {
            com.yunke.api.live.CameraStateManager.d(0);
        }
        timber.log.Timber$b v5_0 = v5_1.v("CameraMonitor");
        String v6_2 = com.yunke.api.live.CameraStateManager.b();
        Object[] v0_1 = com.yunke.api.live.CameraStateManager.a();
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append("(");
        v1_4.append(v6_2);
        v1_4.append(", ");
        v1_4.append(v0_1);
        v1_4.append(")");
        Object[] v0_3 = new Object[0];
        v5_0.a(v1_4.toString(), v0_3);
        return;
    }

    public void onCameraUnavailable(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "cameraId");
        super.onCameraUnavailable(p6);
        timber.log.Timber$b v5_1 = timber.log.Timber.a;
        StringBuilder v1_5 = v5_1.v("CameraMonitor");
        String v2_4 = new StringBuilder();
        v2_4.append("摄像头不可用（可能正被使用): ");
        v2_4.append(p6);
        Object[] v4 = new Object[0];
        v1_5.a(v2_4.toString(), v4);
        if (kotlin.jvm.internal.Intrinsics.areEqual(p6, "0")) {
            com.yunke.api.live.CameraStateManager.c(1);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(p6, "1")) {
            com.yunke.api.live.CameraStateManager.d(1);
        }
        timber.log.Timber$b v5_0 = v5_1.v("CameraMonitor");
        String v6_2 = com.yunke.api.live.CameraStateManager.b();
        Object[] v0_1 = com.yunke.api.live.CameraStateManager.a();
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append("(front = ");
        v1_4.append(v6_2);
        v1_4.append(", back = ");
        v1_4.append(v0_1);
        v1_4.append(")");
        Object[] v0_3 = new Object[0];
        v5_0.a(v1_4.toString(), v0_3);
        return;
    }
}
