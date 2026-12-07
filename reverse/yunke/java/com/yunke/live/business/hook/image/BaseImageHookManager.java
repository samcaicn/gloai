package com.yunke.live.business.hook.image;
public abstract class BaseImageHookManager implements android.hardware.CameraGlobalManager$HookImageListener {
    public static final com.yunke.live.business.hook.image.BaseImageHookManager$Companion o;
    public final android.content.Context a;
    public int b;
    public final kotlin.c c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public final com.yunke.live.business.hook.image.b h;
    public com.yunke.live.business.hook.image.a i;
    public long j;
    public long k;
    public long l;
    public long m;
    public byte[] n;

    static BaseImageHookManager()
    {
        com.yunke.live.business.hook.image.BaseImageHookManager.o = new com.yunke.live.business.hook.image.BaseImageHookManager$Companion(0);
        return;
    }

    public BaseImageHookManager(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        this.c = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, com.yunke.live.business.hook.image.BaseImageHookManager$handler$2.INSTANCE);
        this.h = new com.yunke.live.business.hook.image.b();
        return;
    }

    public final void a(oplus.hardware.ImageSdk p7, byte[] p8)
    {
        try {
            Throwable v8_1 = hardwarebuffer.HardwareBufferJni.getInstance().centerImageWithBlackBackground(p8, this.h.f(), this.h.d(), this.d, this.e);
            android.hardware.HardwareBuffer v7_1 = p7.getHardwareBuffer();
            try {
                Throwable v0_1 = hardwarebuffer.HardwareBufferJni.getInstance();
                int v1_1 = 1;
            } catch (Throwable v0_2) {
                int v6_2 = v0_2;
                try {
                    throw v6_2;
                } catch (Throwable v0_3) {
                    Throwable v8_2 = v0_3;
                    h4.a.a(v7_1, v6_2);
                    throw v8_2;
                }
            }
            if (this.f != 1) {
                v1_1 = 0;
            } else {
            }
            v0_1.replaceHardwareBufferWithNV12(v7_1, v8_1, v1_1, com.yunke.api.live.LiveConfig.a.j());
            h4.a.a(v7_1, 0);
            return;
        } catch (Exception) {
            return;
        }
    }

    public final boolean b(int p1, oplus.hardware.ImageSdk p2)
    {
        if (p1 != (((p2.getHardwareBuffer().getHeight() * p2.getHardwareBuffer().getWidth()) * 3) / 2)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final int c()
    {
        return this.f;
    }

    public final com.yunke.live.business.hook.image.b d()
    {
        return this.h;
    }

    public abstract void e(oplus.hardware.ImageSdk p0);

    public final boolean f()
    {
        return this.g;
    }

    public final boolean g()
    {
        int v2_6 = com.yunke.live.YKLiveService.Companion.getInstance().getDirectorController().h();
        if (v2_6 != 0) {
            int v2_1 = v2_6.getTaskInfo();
            if ((v2_1 != 0) && ((com.yunke.api.live.LiveConfig.a.p()) && ((v2_1.isLiveVideo()) || (v2_1.isLiveStudio())))) {
                return 1;
            }
        }
        return 0;
    }

    public final void h()
    {
        this.b = (this.b + 1);
        String v0_6 = android.os.SystemClock.elapsedRealtime();
        long v2_5 = this.l;
        this.l = v0_6;
        long v4 = (v0_6 - v2_5);
        if ((v2_5 > 0) && ((v4 > 2000) && ((v0_6 - this.m) > 30000))) {
            this.m = v0_6;
            timber.log.Timber$b v8_2 = timber.log.Timber.a.v("CameraImage");
            String v0_4 = new StringBuilder();
            v0_4.append("帧到达间隔异常 gapMs=");
            v0_4.append(v4);
            v0_4.append("（相机注入链路疑似停摆，阈值=2000ms）");
            Object[] v1_3 = new Object[0];
            v8_2.r(v0_4.toString(), v1_3);
        }
        return;
    }

    public void hookCloseCamera()
    {
        Object[] v0_2 = new Object[0];
        timber.log.Timber.a.v("CameraImage").k("hookCloseCamera", v0_2);
        return;
    }

    public void hookOpenCamera(int p4)
    {
        com.yunke.live.business.hook.image.a v0_2 = timber.log.Timber.a.v("CameraImage");
        String v1_3 = new StringBuilder();
        v1_3.append("hookOpenCamera:");
        v1_3.append(p4);
        Object[] v2_1 = new Object[0];
        v0_2.k(v1_3.toString(), v2_1);
        this.f = p4;
        com.yunke.live.business.hook.image.a v0_1 = this.i;
        if (v0_1 != null) {
            v0_1.d(p4);
        }
        com.yunke.live.business.hook.image.a v4_1 = this.i;
        if (v4_1 != null) {
            v4_1.g();
        }
        this.h.b();
        return;
    }

    public void hookPreviewImage(oplus.hardware.ImageSdk p6)
    {
        this.h();
        this.k(p6);
        if (p6 != null) {
            this.q(p6);
            if (this.f()) {
                boolean v0_8 = com.yunke.live.YKLiveService.Companion;
                com.yunke.live.business.hook.image.a v1_3 = v0_8.getInstance().getDirectorController().h();
                if (v1_3 != null) {
                    int v3 = 0;
                    if (!v1_3.getTaskInfo().isLiveStudio()) {
                        if (!v1_3.getTaskInfo().isLiveVideo()) {
                            if (!v1_3.getTaskInfo().isLiveGreen()) {
                                if (!v1_3.getTaskInfo().isLiveAction()) {
                                    if (!v1_3.getTaskInfo().isLiveMix()) {
                                        this.e(p6);
                                        com.yunke.live.business.hook.image.a v5_5 = this.i;
                                        if (v5_5 != null) {
                                            v5_5.g();
                                        }
                                        p6.close();
                                        return;
                                    } else {
                                        boolean v0_6 = this.i();
                                        if ((this.f == 1) || (p6.getCameraId() == 1)) {
                                            v3 = 1;
                                        }
                                        if (hardwarebuffer.HardwareBufferJni.getInstance().extractNV12FromHardwareBufferInto(p6.getHardwareBuffer(), v3, v0_6)) {
                                            com.yunke.live.business.hook.image.a v1_12 = this.i;
                                            if (v1_12 != null) {
                                                v1_12.b(v0_6);
                                            }
                                        }
                                        this.e(p6);
                                        com.yunke.live.business.hook.image.a v5_6 = this.i;
                                        if (v5_6 != null) {
                                            v5_6.g();
                                        }
                                        p6.close();
                                        return;
                                    }
                                } else {
                                    boolean v0_11 = v0_8.getInstance().getDirectorController().h();
                                    if (v0_11) {
                                        boolean v0_12 = v0_11.getTaskInfo();
                                        if ((v0_12) && (!v0_12.hasPaster())) {
                                            p6.close();
                                            return;
                                        }
                                    }
                                    boolean v0_14 = this.i();
                                    if ((this.f == 1) || (p6.getCameraId() == 1)) {
                                        v3 = 1;
                                    }
                                    if (hardwarebuffer.HardwareBufferJni.getInstance().extractNV12FromHardwareBufferInto(p6.getHardwareBuffer(), v3, v0_14)) {
                                        com.yunke.live.business.hook.image.a v1_0 = this.i;
                                        if (v1_0 != null) {
                                            v1_0.b(v0_14);
                                        }
                                    }
                                    this.e(p6);
                                    com.yunke.live.business.hook.image.a v5_1 = this.i;
                                    if (v5_1 != null) {
                                        v5_1.g();
                                    }
                                    p6.close();
                                    return;
                                }
                            } else {
                                this.e(p6);
                                com.yunke.live.business.hook.image.a v5_2 = this.i;
                                if (v5_2 != null) {
                                    v5_2.g();
                                }
                                p6.close();
                                return;
                            }
                        } else {
                            this.e(p6);
                            com.yunke.live.business.hook.image.a v5_3 = this.i;
                            if (v5_3 != null) {
                                v5_3.g();
                            }
                            p6.close();
                            return;
                        }
                    } else {
                        if (v1_3.hasCameraComponent()) {
                            boolean v0_1 = this.i();
                            if (this.f == 1) {
                                v3 = 1;
                            } else {
                                if (p6.getCameraId() == 1) {
                                }
                            }
                            if (hardwarebuffer.HardwareBufferJni.getInstance().extractNV12FromHardwareBufferInto(p6.getHardwareBuffer(), v3, v0_1)) {
                                com.yunke.live.business.hook.image.a v1_7 = this.i;
                                if (v1_7 != null) {
                                    v1_7.b(v0_1);
                                }
                            }
                        }
                        com.yunke.live.business.avsync.h.a.e();
                        boolean v0_3 = this.i;
                        if (v0_3) {
                            v0_3.g();
                        }
                        this.e(p6);
                        p6.close();
                        return;
                    }
                } else {
                    p6.close();
                    return;
                }
            } else {
                p6.close();
                return;
            }
        } else {
            return;
        }
    }

    public final byte[] i()
    {
        byte[] v0_0 = this.n;
        if ((v0_0 != null) && (v0_0.length >= 3110400)) {
            return v0_0;
        } else {
            byte[] v0_1 = new byte[3110400];
            this.n = v0_1;
            return v0_1;
        }
    }

    public final void j(String p5)
    {
        if ((System.currentTimeMillis() - this.k) >= 30000) {
            long v0_1 = timber.log.Timber.a.v("CameraImage");
            Object[] v1_1 = new StringBuilder();
            v1_1.append("error: ");
            v1_1.append(p5);
            Object[] v1_3 = new Object[0];
            v0_1.k(v1_1.toString(), v1_3);
            this.k = System.currentTimeMillis();
        }
        return;
    }

    public final void k(oplus.hardware.ImageSdk p10)
    {
        if ((System.currentTimeMillis() - this.j) >= 60000) {
            String v10_1;
            timber.log.Timber$b v0_1 = timber.log.Timber.a.v("CameraImage");
            if (p10 == null) {
                v10_1 = 0;
            } else {
                v10_1 = 1;
            }
            long v2_0 = this.f;
            int v3 = this.b;
            int v4 = (v3 / 60);
            int v5 = this.d;
            int v6 = this.e;
            StringBuilder v7_1 = new StringBuilder();
            v7_1.append("hookPreviewImage: hasImage:");
            v7_1.append(v10_1);
            v7_1.append(", cameraID=");
            v7_1.append(v2_0);
            v7_1.append(", frameCount60s=");
            v7_1.append(v3);
            v7_1.append("(≈");
            v7_1.append(v4);
            v7_1.append("fps), width=");
            v7_1.append(v5);
            v7_1.append(", height=");
            v7_1.append(v6);
            long v2_3 = new Object[0];
            v0_1.k(v7_1.toString(), v2_3);
            this.j = System.currentTimeMillis();
            this.b = 0;
        }
        return;
    }

    public final boolean l(oplus.hardware.ImageSdk p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "image");
        Throwable v2_7 = this.h.g();
        if (v2_7 != null) {
            android.hardware.HardwareBuffer v0_1 = p3.getHardwareBuffer();
            try {
                hardwarebuffer.HardwareBufferJni.getInstance().mixBitMapHardwareBufferARGB(p3.getHardwareBuffer(), v2_7.array());
                h4.a.a(v0_1, 0);
                return 1;
            } catch (Throwable v2_5) {
                try {
                    throw v2_5;
                } catch (Throwable v3_2) {
                    h4.a.a(v0_1, v2_5);
                    throw v3_2;
                }
            }
        } else {
            return 0;
        }
    }

    public final void m(oplus.hardware.ImageSdk p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "image");
        String v0_14 = this.h.c();
        if (v0_14 == null) {
            this.o(p15);
            return;
        } else {
            int v2_21;
            int v2_12 = com.yunke.live.YKLiveService.Companion.getInstance().getDirectorController().h();
            if (v2_12 == 0) {
                v2_21 = com.yunke.api.live.model.RatioType.RATIO_SOURCE;
            } else {
                int v2_15 = v2_12.getTaskInfo();
                if (v2_15 == 0) {
                } else {
                    v2_21 = v2_15.getRatioType();
                    if (v2_21 == 0) {
                    }
                }
            }
            if (this.b(v0_14.length, p15)) {
                if (!p15.getHardwareBuffer().isClosed()) {
                    com.yunke.live.business.avsync.h.a.g(this.h.e());
                    com.yunke.live.business.hook.image.e.a.a(v0_14, this.h.f(), this.h.d());
                    this.p(p15, v0_14, this.g());
                    return;
                } else {
                    int v3_25 = new Object[0];
                    timber.log.Timber.a.v("CameraImage").a("hardwareBuffer isClosed", v3_25);
                    return;
                }
            } else {
                if (v2_21 == com.yunke.api.live.model.RatioType.RATIO_SOURCE) {
                    if ((p15.getHardwareBuffer().getWidth() != 1920) || (p15.getHardwareBuffer().getHeight() != 1080)) {
                        if ((p15.getHardwareBuffer().getWidth() != 1280) || (p15.getHardwareBuffer().getHeight() != 720)) {
                            if ((p15.getHardwareBuffer().getWidth() < this.h.f()) || (p15.getHardwareBuffer().getHeight() < this.h.d())) {
                                if ((p15.getHardwareBuffer().getWidth() < 1920) || (p15.getHardwareBuffer().getHeight() < 1080)) {
                                    if ((p15.getHardwareBuffer().getWidth() >= 1280) && (p15.getHardwareBuffer().getHeight() >= 720)) {
                                        com.yunke.live.business.hook.image.a v6_0 = this.i;
                                        if (v6_0 != null) {
                                            com.yunke.live.business.hook.image.a$a.a(v6_0, com.yunke.api.live.model.DataSizeType.TYPE_720P, 0, 0, 6, 0);
                                        }
                                    }
                                } else {
                                    int v8_1 = this.i;
                                    if (v8_1 != 0) {
                                        com.yunke.live.business.hook.image.a$a.a(v8_1, com.yunke.api.live.model.DataSizeType.TYPE_1080P, 0, 0, 6, 0);
                                    }
                                }
                            }
                            try {
                                this.a(p15, v0_14);
                            } catch (Exception) {
                            }
                            return;
                        } else {
                            int v2_11 = timber.log.Timber.a.v("CameraImage");
                            String v0_1 = v0_14.length;
                            int v3_1 = new StringBuilder();
                            v3_1.append("切换动作=====通知输出720P，dataSize=");
                            v3_1.append(v0_1);
                            int v3_2 = new Object[0];
                            v2_11.a(v3_1.toString(), v3_2);
                            com.yunke.live.business.hook.image.a v4_0 = this.i;
                            if (v4_0 != null) {
                                com.yunke.live.business.hook.image.a$a.a(v4_0, com.yunke.api.live.model.DataSizeType.TYPE_720P, 0, 0, 6, 0);
                            }
                        }
                    } else {
                        int v2_14 = timber.log.Timber.a.v("CameraImage");
                        String v0_3 = v0_14.length;
                        int v3_4 = new StringBuilder();
                        v3_4.append("NV12数据大小不匹配，切换动作=====通知输出1080P，dataSize=");
                        v3_4.append(v0_3);
                        int v3_5 = new Object[0];
                        v2_14.a(v3_4.toString(), v3_5);
                        com.yunke.live.business.hook.image.a v4_1 = this.i;
                        if (v4_1 != null) {
                            com.yunke.live.business.hook.image.a$a.a(v4_1, com.yunke.api.live.model.DataSizeType.TYPE_1080P, 0, 0, 6, 0);
                            return;
                        }
                    }
                    return;
                } else {
                    int v3_7 = p15.getHardwareBuffer().getWidth();
                    int v9_5 = p15.getHardwareBuffer().getHeight();
                    int v10_2 = v0_14.length;
                    int v11_3 = new StringBuilder();
                    v11_3.append("固定比例，不允许切换输出分辨率,比例:");
                    v11_3.append(v2_21);
                    v11_3.append("，当前分辨率:");
                    v11_3.append(v3_7);
                    v11_3.append("x");
                    v11_3.append(v9_5);
                    v11_3.append("，dataSize=");
                    v11_3.append(v10_2);
                    this.j(v11_3.toString());
                    if ((p15.getHardwareBuffer().getWidth() != 1920) || (p15.getHardwareBuffer().getHeight() != 1080)) {
                        if ((p15.getHardwareBuffer().getWidth() != 1280) || (p15.getHardwareBuffer().getHeight() != 720)) {
                            int v2_30 = timber.log.Timber.a.v("CameraImage");
                            String v0_5 = v0_14.length;
                            int v3_9 = new StringBuilder();
                            v3_9.append("固定比例=====通知输出Full，dataSize=");
                            v3_9.append(v0_5);
                            int v3_10 = new Object[0];
                            v2_30.a(v3_9.toString(), v3_10);
                            String v0_7 = this.i;
                            if (v0_7 != null) {
                                v0_7.c(com.yunke.api.live.model.DataSizeType.TYPE_FULL, p15.getHardwareBuffer().getWidth(), p15.getHardwareBuffer().getHeight());
                            }
                        } else {
                            int v2_33 = timber.log.Timber.a.v("CameraImage");
                            String v0_8 = v0_14.length;
                            int v3_15 = new StringBuilder();
                            v3_15.append("固定比例=====通知输出720P，dataSize=");
                            v3_15.append(v0_8);
                            int v3_17 = new Object[0];
                            v2_33.a(v3_15.toString(), v3_17);
                            com.yunke.live.business.hook.image.a v4_4 = this.i;
                            if (v4_4 != null) {
                                com.yunke.live.business.hook.image.a$a.a(v4_4, com.yunke.api.live.model.DataSizeType.TYPE_720P, 0, 0, 6, 0);
                            }
                        }
                    } else {
                        int v2_35 = timber.log.Timber.a.v("CameraImage");
                        String v0_10 = v0_14.length;
                        int v3_19 = new StringBuilder();
                        v3_19.append("固定比例，切换动作=====通知输出1080P，dataSize=");
                        v3_19.append(v0_10);
                        int v3_20 = new Object[0];
                        v2_35.a(v3_19.toString(), v3_20);
                        com.yunke.live.business.hook.image.a v4_6 = this.i;
                        if (v4_6 != null) {
                            com.yunke.live.business.hook.image.a$a.a(v4_6, com.yunke.api.live.model.DataSizeType.TYPE_1080P, 0, 0, 6, 0);
                        }
                    }
                    this.o(p15);
                    return;
                }
            }
        }
    }

    public final void n()
    {
        this.n = 0;
        this.u();
        android.content.Context v1_2 = new Object[0];
        timber.log.Timber.a.k("registerHookListener", v1_2);
        this.g = 1;
        this.h.a();
        com.yunke.api.live.YKCameraImageManager.Companion.getInstance().c(this.a, this);
        return;
    }

    public final void o(oplus.hardware.ImageSdk p2)
    {
        this = p2.getHardwareBuffer();
        try {
            hardwarebuffer.HardwareBufferJni.getInstance().replaceHardwareBufferWithBlack(p2.getHardwareBuffer());
            h4.a.a(this, 0);
            return;
        } catch (Throwable v2_1) {
            try {
                throw v2_1;
            } catch (Throwable v0_0) {
                h4.a.a(this, v2_1);
                throw v0_0;
            }
        }
    }

    public final void p(oplus.hardware.ImageSdk p7, byte[] p8, boolean p9)
    {
        android.hardware.HardwareBuffer v1 = p7.getHardwareBuffer();
        try {
            hardwarebuffer.HardwareBufferJni.getInstance().replaceHardwareBufferWithNV12(v1, p8, 0, com.yunke.api.live.LiveConfig.a.j(), p9);
            h4.a.a(v1, 0);
            return;
        } catch (Throwable v0_0) {
            Throwable v6_1 = v0_0;
            try {
                throw v6_1;
            } catch (Throwable v0_1) {
                Throwable v7_1 = v0_1;
                h4.a.a(v1, v6_1);
                throw v7_1;
            }
        }
    }

    public final void q(oplus.hardware.ImageSdk p4)
    {
        if ((p4.getCameraId() != 1) && ((p4.getCameraId() != -1) || (this.f != 1))) {
            this.d = p4.getHardwareBuffer().getWidth();
            this.e = p4.getHardwareBuffer().getHeight();
            return;
        } else {
            this.h.j(p4.getHardwareBuffer().getWidth(), p4.getHardwareBuffer().getHeight());
            return;
        }
    }

    public final void r(com.yunke.live.business.hook.image.a p1)
    {
        this.i = p1;
        return;
    }

    public final void s(byte[] p1, int p2, int p3)
    {
        this.h.h(p1, p2, p3);
        return;
    }

    public final void t(android.graphics.Bitmap p2)
    {
        if (p2 != 0) {
            if (!this.f()) {
                this.n();
            }
            this.h.i(p2);
            return;
        } else {
            if (!com.yunke.live.YKLiveService.Companion.getInstance().isLiving()) {
                this.u();
            }
            this.h.i(0);
            return;
        }
    }

    public final void u()
    {
        Object[] v2 = new Object[0];
        timber.log.Timber.a.k("unregisterHookListener", v2);
        this.n = 0;
        this.g = 0;
        com.yunke.api.live.YKCameraImageManager.Companion.getInstance().d();
        this.h.a();
        return;
    }
}
