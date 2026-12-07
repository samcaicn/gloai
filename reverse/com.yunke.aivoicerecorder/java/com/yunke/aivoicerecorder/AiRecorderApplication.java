package com.yunke.aivoicerecorder;
public final class AiRecorderApplication extends android.app.Application implements l2.f, e4.b {
    public static final synthetic int g;
    public boolean d;
    public final c4.f e;
    public t3.u f;

    public AiRecorderApplication()
    {
        this.d = 0;
        this.e = new c4.f(new Y1.c(7, this));
        return;
    }

    public final l2.k a()
    {
        A5.Y v0_1 = new A5.Y(this);
        l2.k v12_1 = new java.util.ArrayList;
        v12_1();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        java.util.ArrayList v3_1 = new java.util.ArrayList();
        java.util.ArrayList v4_1 = new java.util.ArrayList();
        v4_1.add(new n2.q());
        v0_1.f = new l2.b(b5.k.I(v12_1), b5.k.I(v1_1), b5.k.I(v2_1), b5.k.I(v3_1), b5.k.I(v4_1));
        return v0_1.e();
    }

    public final void b()
    {
        if (!this.d) {
            this.d = 1;
            u3.K v0_7 = ((j3.g) ((j3.a) this.e.c()));
            this.f = ((t3.u) v0_7.c.get());
            v0_7.m.get();
        }
        super.onCreate();
        return;
    }

    public final Object c()
    {
        return this.e.c();
    }

    public final void onCreate()
    {
        this.b();
        S3.w v0_1 = S3.w.E.d(this);
        v0_1.q = new B3.I(new z4.t(), v0_1, this, 13);
        N3.F0 v4_1 = new N3.F0;
        v4_1(23);
        v0_1.r = v4_1;
        return;
    }
}
