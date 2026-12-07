package com.yunke.aivoicerecorder;
public final class MainActivity extends b.l implements e4.b {
    public static final synthetic int C;
    public O3.c A;
    public final K0.p B;
    public J2.c w;
    public volatile c4.b x;
    public final Object y;
    public boolean z;

    public MainActivity()
    {
        this.y = new Object();
        this.z = 0;
        j3.l v0_6 = new j3.j(this);
        K0.p v1_4 = this.e;
        v1_4.getClass();
        z4.e v2_0 = v1_4.b;
        if (v2_0 != null) {
            v0_6.a(v2_0);
        }
        v1_4.a.add(v0_6);
        j3.l v0_2 = new j3.l(this, 0);
        z4.e v2_2 = z4.v.a(P3.r);
        j3.l v3_1 = new j3.l(this, 1);
        j3.l v4_2 = new j3.l(this, 2);
        K0.p v1_3 = new K0.p();
        v1_3.e = v2_2;
        v1_3.f = v3_1;
        v1_3.g = v0_2;
        v1_3.h = v4_2;
        this.B = v1_3;
        return;
    }

    public final Object c()
    {
        return this.l().c();
    }

    public final androidx.lifecycle.W d()
    {
        androidx.lifecycle.W v0 = super.d();
        b4.f v5_5 = ((j3.b) ((b4.a) L4.m.w(b4.a, this)));
        f4.c v1_1 = v5_5.a();
        V1.a v2_0 = new V1.a(v5_5.a, 11, v5_5.b);
        b4.f v5_2 = new b4.f;
        v0.getClass();
        v5_2(v1_1, v0, v2_0);
        return v5_2;
    }

    public final c4.b l()
    {
        if (this.x == null) {
            if (this.x == null) {
                this.x = new c4.b(this, 0);
            }
        }
        return this.x;
    }

    public final void m(android.os.Bundle p4)
    {
        super.onCreate(p4);
        String v4_10 = ((c4.b) this.l().g);
        boolean v0_6 = v4_10.e;
        String v1_0 = new b4.c(1, ((com.yunke.aivoicerecorder.MainActivity) v4_10.g));
        String v4_1 = v0_6.f();
        boolean v0_0 = v0_6.e();
        z4.j.f("defaultCreationExtras", v0_0);
        A.n0 v2_2 = new A.n0(v4_1, v1_0, v0_0);
        String v4_4 = z4.v.a(c4.d);
        boolean v0_1 = v4_4.b();
        if (!v0_1) {
            IllegalStateException v3_1 = new IllegalArgumentException;
            v3_1("Local and anonymous classes can not be ViewModels");
            throw v3_1;
        } else {
            String v4_9 = ((c4.d) v2_2.z(v4_4, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(v0_1))).c;
            this.w = v4_9;
            if (((N1.c) v4_9.b) != null) {
                return;
            } else {
                IllegalStateException v3_2 = this.e();
                if (!v4_9.a) {
                    IllegalStateException v3_3 = new IllegalStateException;
                    v3_3("setExtras should only be called for an Activity that extends ComponentActivity");
                    throw v3_3;
                } else {
                    v4_9.b = ((N1.c) v3_2);
                    return;
                }
            }
        }
    }

    public final void onCreate(android.os.Bundle p9)
    {
        this.m(p9);
        P3.r v9_1 = b.D.f;
        Z.a v1_3 = new b.E(0, 0, v9_1);
        int v2_0 = new b.E(b.n.a, b.n.b, v9_1);
        android.view.View v4 = this.getWindow().getDecorView();
        z4.j.e("window.decorView", v4);
        int v0_2 = v4.getResources();
        z4.j.e("view.resources", v0_2);
        boolean v5 = ((Boolean) v9_1.i(v0_2)).booleanValue();
        int v0_5 = v4.getResources();
        z4.j.e("view.resources", v0_5);
        boolean v6 = ((Boolean) v9_1.i(v0_5)).booleanValue();
        int v0_7 = new b.r();
        android.view.Window v3_1 = this.getWindow();
        z4.j.e("window", v3_1);
        v0_7.a(v1_3, v2_0, v3_1, v4, v5, v6);
        Z.a v1_1 = this.getWindow();
        z4.j.e("window", v1_1);
        v0_7.b(v1_1);
        P3.r v9_5 = this.getIntent();
        if ((v9_5 != null) && (v9_5.getBooleanExtra("extra_open_record_entry", 0) == 1)) {
            ((P3.r) this.B.getValue()).g();
        }
        c.c.a(this, new Z.a(-2088512161, 1, new j3.k(this, 0)));
        return;
    }

    public final void onDestroy()
    {
        super.onDestroy();
        J2.c v1_1 = this.w;
        if (v1_1 != null) {
            v1_1.b = 0;
        }
        return;
    }

    public final void onNewIntent(android.content.Intent p3)
    {
        z4.j.f("intent", p3);
        super.onNewIntent(p3);
        this.setIntent(p3);
        if (p3.getBooleanExtra("extra_open_record_entry", 0) == 1) {
            ((P3.r) this.B.getValue()).g();
        }
        return;
    }
}
