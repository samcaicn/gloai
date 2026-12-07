package com.yunke.home.ui.liveStream.quicklive;
public final class CameraUIHelper implements androidx.lifecycle.DefaultLifecycleObserver {
    public static final com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$Companion Companion;
    public final androidx.fragment.app.Fragment a;
    public int b;
    public final kotlin.c c;
    public androidx.camera.core.Camera d;
    public androidx.camera.lifecycle.ProcessCameraProvider e;
    public int f;
    public androidx.camera.core.Preview g;
    public int h;
    public int i;
    public androidx.camera.view.PreviewView j;
    public final com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$a k;

    static CameraUIHelper()
    {
        com.yunke.home.ui.liveStream.quicklive.CameraUIHelper.Companion = new com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$Companion(0);
        return;
    }

    public CameraUIHelper(androidx.fragment.app.Fragment p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "fragment");
        this.a = p3;
        this.b = 1;
        this.c = kotlin.d.a(new com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$displayManager$2(this));
        this.f = -1;
        this.i = 1;
        p3.getLifecycle().addObserver(this);
        this.k = new com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$a();
        return;
    }

    public static synthetic void a(com.yunke.home.ui.liveStream.quicklive.CameraUIHelper p0, androidx.camera.view.PreviewView p1)
    {
        com.yunke.home.ui.liveStream.quicklive.CameraUIHelper.l(p0, p1);
        return;
    }

    public static final synthetic androidx.fragment.app.Fragment b(com.yunke.home.ui.liveStream.quicklive.CameraUIHelper p0)
    {
        return p0.a;
    }

    public static final synthetic Object c(com.yunke.home.ui.liveStream.quicklive.CameraUIHelper p0, kotlin.coroutines.c p1)
    {
        return p0.j(p1);
    }

    public static final void l(com.yunke.home.ui.liveStream.quicklive.CameraUIHelper p6, androidx.camera.view.PreviewView p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "$preview");
        p6.f = p7.getDisplay().getDisplayId();
        p6.h = p7.getDisplay().getRotation();
        p6.i = p6.d(p7.getWidth(), p7.getHeight());
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p6.a), 0, 0, new com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$startPreview$1$1(p6, 0), 3, 0);
        return;
    }

    public final int d(int p5, int p6)
    {
        double v0_3 = (((double) Math.max(p5, p6)) / ((double) Math.min(p5, p6)));
        if (Math.abs((v0_3 - 4608683618675807573)) > Math.abs((v0_3 - 4610685218510194460))) {
            return 1;
        } else {
            return 0;
        }
    }

    public final void e()
    {
        String v1_0 = this.i;
        Object[] v2_1 = new StringBuilder();
        v2_1.append("Preview aspect ratio: ");
        v2_1.append(v1_0);
        androidx.fragment.app.Fragment v3_0 = new Object[0];
        timber.log.Timber.a.a(v2_1.toString(), v3_0);
        timber.log.Timber$a v0_1 = this.e;
        if (v0_1 == null) {
            int v6_1 = new IllegalStateException;
            v6_1("Camera initialization failed.");
            throw v6_1;
        } else {
            String v1_4 = new androidx.camera.core.CameraSelector$Builder().requireLensFacing(this.b).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "build(...)");
            this.g = new androidx.camera.core.Preview$Builder().setTargetAspectRatio(this.i).setTargetRotation(this.h).build();
            v0_1.unbindAll();
            androidx.fragment.app.Fragment v3_8 = this.a;
            androidx.camera.core.UseCase[] v5_1 = new androidx.camera.core.UseCase[1];
            v5_1[0] = this.g;
            this.d = v0_1.bindToLifecycle(v3_8, v1_4, v5_1);
            timber.log.Timber$a v0_4 = this.g;
            if (v0_4 != null) {
                int v6_3;
                int v6_2 = this.j;
                if (v6_2 == 0) {
                    v6_3 = 0;
                } else {
                    v6_3 = v6_2.getSurfaceProvider();
                }
                v0_4.setSurfaceProvider(v6_3);
            }
            return;
        }
    }

    public final androidx.camera.core.Camera f()
    {
        return this.d;
    }

    public final android.hardware.display.DisplayManager g()
    {
        return ((android.hardware.display.DisplayManager) this.c.getValue());
    }

    public final boolean h()
    {
        int v1_1 = this.e;
        if (v1_1 == 0) {
            return 0;
        } else {
            return v1_1.hasCamera(androidx.camera.core.CameraSelector.DEFAULT_BACK_CAMERA);
        }
    }

    public final boolean i()
    {
        int v1_1 = this.e;
        if (v1_1 == 0) {
            return 0;
        } else {
            return v1_1.hasCamera(androidx.camera.core.CameraSelector.DEFAULT_FRONT_CAMERA);
        }
    }

    public final Object j(kotlin.coroutines.c p6)
    {
        IllegalStateException v0_2;
        if (!(p6 instanceof com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$setUpCamera$1)) {
            v0_2 = new com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$setUpCamera$1(this, p6);
        } else {
            v0_2 = ((com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$setUpCamera$1) p6);
            Object v1_2 = ((com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$setUpCamera$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$setUpCamera$1) p6).label = (v1_2 - -2147483648);
            }
        }
        IllegalStateException v0_3;
        String v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$setUpCamera$2 v2_0 = v0_2.label;
        int v3_0 = 1;
        if (v2_0 == null) {
            kotlin.e.b(v6_1);
            String v6_2 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$setUpCamera$2 v2_2 = new com.yunke.home.ui.liveStream.quicklive.CameraUIHelper$setUpCamera$2(this, 0);
            v0_2.L$0 = this;
            v0_2.L$1 = this;
            v0_2.label = 1;
            v6_1 = kotlinx.coroutines.g.e(v6_2, v2_2, v0_2);
            if (v6_1 != v1_1) {
                v0_3 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                IllegalStateException v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                this = ((com.yunke.home.ui.liveStream.quicklive.CameraUIHelper) v0_2.L$1);
                v0_3 = ((com.yunke.home.ui.liveStream.quicklive.CameraUIHelper) v0_2.L$0);
                kotlin.e.b(v6_1);
            }
        }
        this.e = ((androidx.camera.lifecycle.ProcessCameraProvider) v6_1);
        if (!v0_3.h()) {
            if (!v0_3.i()) {
                IllegalStateException v5_5 = new IllegalStateException;
                v5_5("Back and front camera are unavailable");
                throw v5_5;
            } else {
                v3_0 = 0;
            }
        }
        v0_3.b = v3_0;
        v0_3.e();
        return kotlin.l.a;
    }

    public final void k(androidx.camera.view.PreviewView p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "preview");
        this.g().registerDisplayListener(this.k, 0);
        this.j = p4;
        p4.post(new com.yunke.home.ui.liveStream.quicklive.e(this, p4));
        return;
    }

    public final void m()
    {
        this.j = 0;
        android.hardware.display.DisplayManager v0_1 = this.e;
        if (v0_1 != null) {
            v0_1.unbindAll();
        }
        this.g().unregisterDisplayListener(this.k);
        return;
    }

    public void onDestroy(androidx.lifecycle.LifecycleOwner p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "owner");
        this.m();
        super.onDestroy(p2);
        this.g().unregisterDisplayListener(this.k);
        return;
    }
}
