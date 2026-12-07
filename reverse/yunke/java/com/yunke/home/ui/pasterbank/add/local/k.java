package com.yunke.home.ui.pasterbank.add.local;
public final class k {
    public final android.content.Context a;
    public final androidx.camera.view.PreviewView b;
    public final androidx.lifecycle.LifecycleOwner c;
    public int d;
    public com.google.common.util.concurrent.b0 e;
    public boolean f;

    public k(android.content.Context p2, androidx.camera.view.PreviewView p3, androidx.lifecycle.LifecycleOwner p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "previewView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "lifecycleOwner");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = 1;
        return;
    }

    public static synthetic void a(com.yunke.home.ui.pasterbank.add.local.k p0)
    {
        com.yunke.home.ui.pasterbank.add.local.k.h(p0);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.pasterbank.add.local.k p0)
    {
        com.yunke.home.ui.pasterbank.add.local.k.j(p0);
        return;
    }

    public static synthetic void c(com.yunke.home.ui.pasterbank.add.local.k p0)
    {
        com.yunke.home.ui.pasterbank.add.local.k.f(p0);
        return;
    }

    public static final void f(com.yunke.home.ui.pasterbank.add.local.k p1)
    {
        int v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v0_2 = p1.e;
        if (v0_2 == 0) {
            v0_3 = 0;
        } else {
            v0_3 = ((androidx.camera.lifecycle.ProcessCameraProvider) v0_2.get());
        }
        if (v0_3 != 0) {
            v0_3.unbindAll();
        }
        p1.f = 0;
        return;
    }

    public static final void h(com.yunke.home.ui.pasterbank.add.local.k p1)
    {
        int v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v0_1 = p1.e;
        if (v0_1 == 0) {
            v0_2 = 0;
        } else {
            v0_2 = ((androidx.camera.lifecycle.ProcessCameraProvider) v0_1.get());
        }
        p1.d(v0_2);
        p1.f = 1;
        return;
    }

    public static final void j(com.yunke.home.ui.pasterbank.add.local.k p1)
    {
        int v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v0_1 = p1.e;
        if (v0_1 == 0) {
            v0_2 = 0;
        } else {
            v0_2 = ((androidx.camera.lifecycle.ProcessCameraProvider) v0_1.get());
        }
        p1.d(v0_2);
        return;
    }

    public final void d(androidx.camera.lifecycle.ProcessCameraProvider p5)
    {
        androidx.camera.core.Preview v0_2 = new androidx.camera.core.Preview$Builder().build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "build(...)");
        androidx.camera.core.CameraSelector v2_1 = new androidx.camera.core.CameraSelector$Builder().requireLensFacing(this.d).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "build(...)");
        v0_2.setSurfaceProvider(this.b.getSurfaceProvider());
        try {
            if (p5 == null) {
                if (p5 != null) {
                    androidx.lifecycle.LifecycleOwner v4_1 = this.c;
                    androidx.camera.core.UseCase[] v1_3 = new androidx.camera.core.UseCase[1];
                    v1_3[0] = v0_2;
                    p5.bindToLifecycle(v4_1, v2_1, v1_3);
                }
            } else {
                p5.unbindAll();
            }
        } catch (Exception) {
        }
        return;
    }

    public final void e()
    {
        if (this.f) {
            com.google.common.util.concurrent.b0 v0_1 = this.e;
            if (v0_1 != null) {
                v0_1.addListener(new com.yunke.home.ui.pasterbank.add.local.h(this), androidx.core.content.ContextCompat.getMainExecutor(this.a));
            }
        }
        return;
    }

    public final void g()
    {
        if (!this.f) {
            com.google.common.util.concurrent.b0 v0_2 = androidx.camera.lifecycle.ProcessCameraProvider.getInstance(this.a);
            this.e = v0_2;
            if (v0_2 != null) {
                v0_2.addListener(new com.yunke.home.ui.pasterbank.add.local.i(this), androidx.core.content.ContextCompat.getMainExecutor(this.a));
            }
        }
        return;
    }

    public final void i()
    {
        com.yunke.home.ui.pasterbank.add.local.j v1_0 = 1;
        if (this.d == 1) {
            v1_0 = 0;
        }
        this.d = v1_0;
        com.google.common.util.concurrent.b0 v0_2 = androidx.camera.lifecycle.ProcessCameraProvider.getInstance(this.a);
        this.e = v0_2;
        if (v0_2 != null) {
            v0_2.addListener(new com.yunke.home.ui.pasterbank.add.local.j(this), androidx.core.content.ContextCompat.getMainExecutor(this.a));
        }
        return;
    }
}
