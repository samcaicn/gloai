package com.yunke.home.ui.pasterbank.add.local;
public final class n {
    public final android.content.Context a;
    public final androidx.camera.view.PreviewView b;
    public final androidx.lifecycle.LifecycleOwner c;
    public int d;
    public com.google.common.util.concurrent.b0 e;

    public n(android.content.Context p2, androidx.camera.view.PreviewView p3, androidx.lifecycle.LifecycleOwner p4)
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

    public static synthetic void a(com.yunke.home.ui.pasterbank.add.local.n p0)
    {
        com.yunke.home.ui.pasterbank.add.local.n.e(p0);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.pasterbank.add.local.n p0)
    {
        com.yunke.home.ui.pasterbank.add.local.n.g(p0);
        return;
    }

    public static final void e(com.yunke.home.ui.pasterbank.add.local.n p1)
    {
        int v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v1_1 = p1.e;
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = ((androidx.camera.lifecycle.ProcessCameraProvider) v1_1.get());
        }
        if (v1_2 != 0) {
            v1_2.unbindAll();
        }
        return;
    }

    public static final void g(com.yunke.home.ui.pasterbank.add.local.n p1)
    {
        int v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v0_1 = p1.e;
        if (v0_1 == 0) {
            v0_2 = 0;
        } else {
            v0_2 = ((androidx.camera.lifecycle.ProcessCameraProvider) v0_1.get());
        }
        p1.c(v0_2);
        return;
    }

    public final void c(androidx.camera.lifecycle.ProcessCameraProvider p5)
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

    public final void d()
    {
        com.google.common.util.concurrent.b0 v0 = this.e;
        if (v0 != null) {
            v0.addListener(new com.yunke.home.ui.pasterbank.add.local.m(this), androidx.core.content.ContextCompat.getMainExecutor(this.a));
        }
        return;
    }

    public final void f()
    {
        com.google.common.util.concurrent.b0 v0_1 = androidx.camera.lifecycle.ProcessCameraProvider.getInstance(this.a);
        this.e = v0_1;
        if (v0_1 != null) {
            v0_1.addListener(new com.yunke.home.ui.pasterbank.add.local.l(this), androidx.core.content.ContextCompat.getMainExecutor(this.a));
        }
        return;
    }
}
