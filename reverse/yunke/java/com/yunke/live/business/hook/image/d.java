package com.yunke.live.business.hook.image;
public final class d extends com.yunke.live.business.hook.image.BaseImageHookManager {

    public d(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    private final void v(oplus.hardware.ImageSdk p1)
    {
        this.m(p1);
        return;
    }

    private final void w(oplus.hardware.ImageSdk p2)
    {
        if (this.d().g() == null) {
            if (this.x()) {
                this.m(p2);
                return;
            } else {
                return;
            }
        } else {
            this.l(p2);
            return;
        }
    }

    private final boolean x()
    {
        int v1_1;
        int v1_6 = com.yunke.live.YKLiveService.Companion.getInstance().getDirectorController().h();
        if (v1_6 == 0) {
            v1_1 = 0;
        } else {
            int v1_7 = v1_6.getTaskInfo();
            if (v1_7 == 0) {
            } else {
                v1_1 = v1_7.getLivePlatform();
            }
        }
        if (v1_1 != 0) {
            v1_1.ordinal();
        }
        return 0;
    }

    public void e(oplus.hardware.ImageSdk p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "image");
        if (p3.getCameraId() != 1) {
            this.v(p3);
            return;
        } else {
            this.w(p3);
            return;
        }
    }
}
