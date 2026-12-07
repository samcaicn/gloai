package com.yunke.api.live;
public final class CameraStateManager {
    public static final com.yunke.api.live.CameraStateManager a;
    public static volatile boolean b;
    public static volatile boolean c;
    public static final kotlin.c d;

    static CameraStateManager()
    {
        com.yunke.api.live.CameraStateManager.a = new com.yunke.api.live.CameraStateManager();
        com.yunke.api.live.CameraStateManager.d = kotlin.d.a(com.yunke.api.live.CameraStateManager$callback$2.INSTANCE);
        return;
    }

    private CameraStateManager()
    {
        return;
    }

    public static final synthetic boolean a()
    {
        return com.yunke.api.live.CameraStateManager.c;
    }

    public static final synthetic boolean b()
    {
        return com.yunke.api.live.CameraStateManager.b;
    }

    public static final synthetic void c(boolean p0)
    {
        com.yunke.api.live.CameraStateManager.c = p0;
        return;
    }

    public static final synthetic void d(boolean p0)
    {
        com.yunke.api.live.CameraStateManager.b = p0;
        return;
    }

    public final android.hardware.camera2.CameraManager$AvailabilityCallback e()
    {
        return ((android.hardware.camera2.CameraManager$AvailabilityCallback) com.yunke.api.live.CameraStateManager.d.getValue());
    }

    public final boolean f()
    {
        return com.yunke.api.live.CameraStateManager.b;
    }

    public final void g(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.hardware.camera2.CameraManager v2_1 = p2.getSystemService("camera");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        ((android.hardware.camera2.CameraManager) v2_1).registerAvailabilityCallback(this.e(), 0);
        return;
    }
}
