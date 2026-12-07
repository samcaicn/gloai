package com.yunke.api.live;
public final class YKCameraImageManager implements android.hardware.CameraGlobalManager$HookImageListener {
    public static final com.yunke.api.live.YKCameraImageManager$Companion Companion;
    public static final com.yunke.api.live.YKCameraImageManager b;
    public android.hardware.CameraGlobalManager$HookImageListener a;

    static YKCameraImageManager()
    {
        com.yunke.api.live.YKCameraImageManager.Companion = new com.yunke.api.live.YKCameraImageManager$Companion(0);
        com.yunke.api.live.YKCameraImageManager.b = com.yunke.api.live.YKCameraImageManager$a.a.a();
        return;
    }

    private YKCameraImageManager()
    {
        return;
    }

    public synthetic YKCameraImageManager(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic com.yunke.api.live.YKCameraImageManager a()
    {
        return com.yunke.api.live.YKCameraImageManager.b;
    }

    public final boolean b()
    {
        if (this.a == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void c(android.content.Context p2, android.hardware.CameraGlobalManager$HookImageListener p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "hookImageListener");
        if (!com.yunke.base.utils.DeviceBrandUtil.a.f()) {
            this.a = p3;
            return;
        } else {
            android.hardware.CameraGlobalManager.get().registerHookListener(p2, p3);
            return;
        }
    }

    public final void d()
    {
        if (!com.yunke.base.utils.DeviceBrandUtil.a.f()) {
            this.a = 0;
            return;
        } else {
            android.hardware.CameraGlobalManager.get().unRegisterHookListener();
            return;
        }
    }

    public void hookCloseCamera()
    {
        android.hardware.CameraGlobalManager$HookImageListener v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.hookCloseCamera();
        }
        return;
    }

    public void hookOpenCamera(int p1)
    {
        android.hardware.CameraGlobalManager$HookImageListener v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.hookOpenCamera(p1);
        }
        return;
    }

    public void hookPreviewImage(oplus.hardware.ImageSdk p1)
    {
        android.hardware.CameraGlobalManager$HookImageListener v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.hookPreviewImage(p1);
        }
        return;
    }
}
