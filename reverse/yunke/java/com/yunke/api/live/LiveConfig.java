package com.yunke.api.live;
public final class LiveConfig {
    public static int A;
    public static double B;
    public static boolean C;
    public static boolean D;
    public static boolean E;
    public static boolean F;
    public static long G;
    public static long H;
    public static final com.yunke.api.live.LiveConfig a;
    public static boolean b;
    public static boolean c;
    public static int d;
    public static int e;
    public static boolean f;
    public static int g;
    public static boolean h;
    public static boolean i;
    public static boolean j;
    public static boolean k;
    public static float l;
    public static boolean m;
    public static long n;
    public static boolean o;
    public static int p;
    public static float q;
    public static float r;
    public static int s;
    public static boolean t;
    public static boolean u;
    public static float v;
    public static int w;
    public static int x;
    public static int y;
    public static boolean z;

    static LiveConfig()
    {
        com.yunke.api.live.LiveConfig.a = new com.yunke.api.live.LiveConfig();
        com.yunke.api.live.LiveConfig.c = 1;
        com.yunke.api.live.LiveConfig.d = 100;
        com.yunke.api.live.LiveConfig.f = 1;
        com.yunke.api.live.LiveConfig.g = -2147483648;
        com.yunke.api.live.LiveConfig.i = 1;
        com.yunke.api.live.LiveConfig.l = 1065353216;
        com.yunke.api.live.LiveConfig.p = 90;
        com.yunke.api.live.LiveConfig.q = 1058642330;
        com.yunke.api.live.LiveConfig.r = 1045220557;
        com.yunke.api.live.LiveConfig.s = 110;
        com.yunke.api.live.LiveConfig.u = 1;
        com.yunke.api.live.LiveConfig.v = 1065353216;
        com.yunke.api.live.LiveConfig.w = 30;
        com.yunke.api.live.LiveConfig.x = 250;
        com.yunke.api.live.LiveConfig.y = 40;
        com.yunke.api.live.LiveConfig.B = 4609434218613702656;
        com.yunke.api.live.LiveConfig.C = 1;
        com.yunke.api.live.LiveConfig.E = 1;
        com.yunke.api.live.LiveConfig.G = 5000;
        com.yunke.api.live.LiveConfig.H = 60000;
        return;
    }

    private LiveConfig()
    {
        return;
    }

    public static synthetic void V(com.yunke.api.live.LiveConfig p6, boolean p7, long p8, long p10, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = com.yunke.api.live.LiveConfig.G;
        }
        if ((p12 & 4) != 0) {
            p10 = com.yunke.api.live.LiveConfig.H;
        }
        p6.U(p7, p8, p10);
        return;
    }

    public final boolean A()
    {
        return com.yunke.api.live.LiveConfig.h;
    }

    public final void A0(boolean p1)
    {
        com.yunke.api.live.LiveConfig.C = p1;
        return;
    }

    public final boolean B()
    {
        return com.yunke.api.home.e.a.o();
    }

    public final void B0(boolean p1)
    {
        com.yunke.api.live.LiveConfig.u = p1;
        return;
    }

    public final boolean C()
    {
        return com.yunke.api.live.LiveConfig.i;
    }

    public final long C0(boolean p5)
    {
        long v0;
        if (!p5) {
            v0 = 4607182418800017408;
        } else {
            v0 = 4609434218613702656;
        }
        return ((long) (((double) (((long) this.e()) * 1000)) * v0));
    }

    public final boolean D()
    {
        return com.yunke.api.live.LiveConfig.t;
    }

    public final void D0(boolean p2)
    {
        com.yunke.api.live.LiveConfig.D = p2;
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putBoolean("app_allow_direct_play_mode", p2);
        return;
    }

    public final boolean E()
    {
        return com.yunke.api.live.LiveConfig.C;
    }

    public final void E0(boolean p2)
    {
        com.yunke.api.live.LiveConfig.k = p2;
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c().putBoolean("app_allow_use_remote_url", p2);
        return;
    }

    public final boolean F()
    {
        return com.yunke.api.live.LiveConfig.u;
    }

    public final void F0(boolean p2)
    {
        com.yunke.api.live.LiveConfig.C = p2;
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putBoolean("app_use_portraitor_first", p2);
        return;
    }

    public final void G()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.api.live.LiveConfig$initLiveConfig$1(0), 3, 0);
        return;
    }

    public final boolean H()
    {
        return com.yunke.api.live.LiveConfig.D;
    }

    public final boolean I()
    {
        return com.yunke.api.live.LiveConfig.E;
    }

    public final boolean J()
    {
        boolean v3_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
        int v1_2 = new StringBuilder();
        v1_2.append("app_avsync_anchor_pending_");
        v1_2.append(android.os.Build.MODEL);
        return v3_4.getBoolean(v1_2.toString(), 0);
    }

    public final boolean K()
    {
        return com.yunke.api.live.LiveConfig.b;
    }

    public final void L()
    {
        y.d v3_3 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
        int v1_2 = new StringBuilder();
        v1_2.append("app_avsync_anchor_pending_");
        v1_2.append(android.os.Build.MODEL);
        v3_3.putBoolean(v1_2.toString(), 1);
        return;
    }

    public final void M(int p4)
    {
        com.yunke.api.live.LiveConfig.g = p4;
        y.d v3_3 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
        int v0_1 = android.os.Build.MODEL;
        String v1_0 = new StringBuilder();
        v1_0.append("app_avsync_anchor_");
        v1_0.append(v0_1);
        v3_3.putInt(v1_0.toString(), p4);
        String v4_2 = new StringBuilder();
        v4_2.append("app_avsync_anchor_pending_");
        v4_2.append(v0_1);
        v3_3.putBoolean(v4_2.toString(), 0);
        return;
    }

    public final void N(int p4)
    {
        com.yunke.api.live.LiveConfig.d = kotlin.ranges.a.l(p4, 0, 1000);
        y.d v3_5 = com.yunke.base.YKAppContext.Companion;
        String v4_1 = v3_5.getContext().getStorageManager().c();
        int v0_1 = android.os.Build.MODEL;
        String v1_1 = new StringBuilder();
        v1_1.append("app_avsync_baseline_");
        v1_1.append(v0_1);
        v4_1.putInt(v1_1.toString(), com.yunke.api.live.LiveConfig.d);
        y.d v3_3 = v3_5.getContext().getStorageManager().c();
        String v4_3 = new StringBuilder();
        v4_3.append("app_avsync_anchor_pending_");
        v4_3.append(v0_1);
        v3_3.putBoolean(v4_3.toString(), 1);
        return;
    }

    public final void O(int p2)
    {
        int v1_1 = kotlin.ranges.a.h(p2, 100);
        com.yunke.api.live.LiveConfig.r = (((float) v1_1) / 1120403456);
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putInt("app_bg_music_volume", v1_1);
        return;
    }

    public final void P(boolean p2)
    {
        com.yunke.api.live.LiveConfig.o = p2;
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putBoolean("app_dy_test_live", com.yunke.api.live.LiveConfig.o);
        return;
    }

    public final void Q(int p2)
    {
        com.yunke.api.live.LiveConfig.s = p2;
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putInt("app_dy_verify_timeout", com.yunke.api.live.LiveConfig.s);
        return;
    }

    public final void R(boolean p2)
    {
        com.yunke.api.live.LiveConfig.z = p2;
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putBoolean("app_enable_resolution_hook", p2);
        return;
    }

    public final void S(boolean p2)
    {
        com.yunke.api.live.LiveConfig.m = p2;
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putBoolean("app_enable_enhance", com.yunke.api.live.LiveConfig.m);
        return;
    }

    public final void T(int p3, int p4, int p5)
    {
        com.yunke.api.live.LiveConfig.w = p4;
        com.yunke.api.live.LiveConfig.x = p5;
        com.yunke.api.live.LiveConfig.y = p3;
        y.d v2_3 = com.yunke.base.YKAppContext.Companion;
        v2_3.getContext().getStorageManager().h().putInt("app_green_min", p4);
        v2_3.getContext().getStorageManager().h().putInt("app_green_max", p5);
        v2_3.getContext().getStorageManager().h().putInt("app_green_level", p3);
        return;
    }

    public final void U(boolean p1, long p2, long p4)
    {
        com.yunke.api.live.LiveConfig.F = p1;
        com.yunke.api.live.LiveConfig.G = p2;
        com.yunke.api.live.LiveConfig.H = p4;
        this = com.yunke.base.probe.k.a;
        this.f(p1);
        this.g(p2, p4);
        return;
    }

    public final void W(int p2)
    {
        int v1_1 = kotlin.ranges.a.h(p2, 100);
        com.yunke.api.live.LiveConfig.q = (((float) v1_1) / 1120403456);
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putInt("app_main_channel_volume_when_interaction", v1_1);
        return;
    }

    public final void X(int p1)
    {
        int v0_1 = kotlin.ranges.a.d(p1, 40);
        com.yunke.api.live.LiveConfig.p = v0_1;
        com.yunke.api.home.e.a.z(v0_1);
        return;
    }

    public final void Y(boolean p1)
    {
        com.yunke.api.live.LiveConfig.D = p1;
        return;
    }

    public final void Z(boolean p1)
    {
        com.yunke.api.live.LiveConfig.E = p1;
        return;
    }

    public final void a(int p3)
    {
        y.d v2_0 = com.yunke.api.live.LiveConfig.g;
        if (v2_0 != -2147483648) {
            com.yunke.api.live.LiveConfig.g = kotlin.ranges.a.l((v2_0 + p3), -100000, 100000);
            y.d v2_3 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
            int v0_2 = new StringBuilder();
            v0_2.append("app_avsync_anchor_");
            v0_2.append(android.os.Build.MODEL);
            v2_3.putInt(v0_2.toString(), com.yunke.api.live.LiveConfig.g);
            return;
        } else {
            return;
        }
    }

    public final void a0(int p1)
    {
        com.yunke.api.live.LiveConfig.g = p1;
        return;
    }

    public final void b(int p3)
    {
        com.yunke.api.live.LiveConfig.d = kotlin.ranges.a.l(p3, 0, 1000);
        y.d v2_1 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
        int v0_2 = new StringBuilder();
        v0_2.append("app_avsync_baseline_");
        v0_2.append(android.os.Build.MODEL);
        v2_1.putInt(v0_2.toString(), com.yunke.api.live.LiveConfig.d);
        return;
    }

    public final void b0(int p1)
    {
        com.yunke.api.live.LiveConfig.d = p1;
        return;
    }

    public final void c()
    {
        com.yunke.api.live.LiveConfig.g = -2147483648;
        y.d v0_3 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
        int v1_1 = android.os.Build.MODEL;
        String v2_1 = new StringBuilder();
        v2_1.append("app_avsync_anchor_");
        v2_1.append(v1_1);
        v0_3.putInt(v2_1.toString(), -2147483648);
        String v4_1 = new StringBuilder;
        v4_1();
        v4_1.append("app_avsync_anchor_pending_");
        v4_1.append(v1_1);
        v0_3.putBoolean(v4_1.toString(), 0);
        return;
    }

    public final void c0(int p1)
    {
        com.yunke.api.live.LiveConfig.e = p1;
        return;
    }

    public final void d()
    {
        com.yunke.api.live.LiveConfig.d = 100;
        y.d v1_3 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("app_avsync_baseline_");
        v3_1.append(android.os.Build.MODEL);
        v1_3.putInt(v3_1.toString(), 100);
        this.c();
        return;
    }

    public final void d0(float p1)
    {
        com.yunke.api.live.LiveConfig.r = p1;
        return;
    }

    public final int e()
    {
        int v0_1 = com.yunke.api.home.e.a.h();
        com.yunke.api.live.LiveConfig.p = v0_1;
        return v0_1;
    }

    public final void e0(float p1)
    {
        com.yunke.api.live.LiveConfig.l = p1;
        return;
    }

    public final int f()
    {
        return com.yunke.api.live.LiveConfig.g;
    }

    public final void f0(boolean p1)
    {
        com.yunke.api.live.LiveConfig.o = p1;
        return;
    }

    public final int g()
    {
        return com.yunke.api.live.LiveConfig.d;
    }

    public final void g0(int p1)
    {
        com.yunke.api.live.LiveConfig.s = p1;
        return;
    }

    public final int h()
    {
        return com.yunke.api.live.LiveConfig.e;
    }

    public final void h0(boolean p1)
    {
        com.yunke.api.live.LiveConfig.c = p1;
        return;
    }

    public final float i()
    {
        return com.yunke.api.live.LiveConfig.r;
    }

    public final void i0(boolean p1)
    {
        com.yunke.api.live.LiveConfig.f = p1;
        return;
    }

    public final float j()
    {
        return com.yunke.api.live.LiveConfig.l;
    }

    public final void j0(boolean p1)
    {
        com.yunke.api.live.LiveConfig.z = p1;
        return;
    }

    public final boolean k()
    {
        return com.yunke.api.live.LiveConfig.o;
    }

    public final void k0(boolean p1)
    {
        com.yunke.api.live.LiveConfig.F = p1;
        return;
    }

    public final int l()
    {
        return com.yunke.api.live.LiveConfig.s;
    }

    public final void l0(int p1)
    {
        com.yunke.api.live.LiveConfig.y = p1;
        return;
    }

    public final boolean m()
    {
        return com.yunke.api.live.LiveConfig.c;
    }

    public final void m0(int p1)
    {
        com.yunke.api.live.LiveConfig.x = p1;
        return;
    }

    public final boolean n()
    {
        return com.yunke.api.live.LiveConfig.f;
    }

    public final void n0(int p1)
    {
        com.yunke.api.live.LiveConfig.w = p1;
        return;
    }

    public final boolean o()
    {
        return com.yunke.api.live.LiveConfig.z;
    }

    public final void o0(int p1)
    {
        com.yunke.api.live.LiveConfig.A = p1;
        return;
    }

    public final boolean p()
    {
        return com.yunke.api.live.LiveConfig.m;
    }

    public final void p0(long p1)
    {
        com.yunke.api.live.LiveConfig.n = p1;
        return;
    }

    public final boolean q()
    {
        return com.yunke.api.live.LiveConfig.F;
    }

    public final void q0(long p1)
    {
        com.yunke.api.live.LiveConfig.G = p1;
        return;
    }

    public final int r()
    {
        return com.yunke.api.live.LiveConfig.y;
    }

    public final void r0(long p1)
    {
        com.yunke.api.live.LiveConfig.H = p1;
        return;
    }

    public final int s()
    {
        return com.yunke.api.live.LiveConfig.x;
    }

    public final void s0(float p1)
    {
        com.yunke.api.live.LiveConfig.q = p1;
        return;
    }

    public final int t()
    {
        return com.yunke.api.live.LiveConfig.w;
    }

    public final void t0(double p1)
    {
        com.yunke.api.live.LiveConfig.B = p1;
        return;
    }

    public final int u()
    {
        return com.yunke.api.live.LiveConfig.A;
    }

    public final void u0(float p1)
    {
        com.yunke.api.live.LiveConfig.v = p1;
        return;
    }

    public final long v()
    {
        return com.yunke.api.live.LiveConfig.n;
    }

    public final void v0(boolean p1)
    {
        com.yunke.api.live.LiveConfig.k = p1;
        return;
    }

    public final float w()
    {
        return com.yunke.api.live.LiveConfig.q;
    }

    public final void w0(boolean p1)
    {
        com.yunke.api.live.LiveConfig.b = p1;
        return;
    }

    public final float x()
    {
        return com.yunke.api.live.LiveConfig.v;
    }

    public final void x0(boolean p1)
    {
        com.yunke.api.live.LiveConfig.h = p1;
        return;
    }

    public final boolean y()
    {
        return com.yunke.api.live.LiveConfig.k;
    }

    public final void y0(boolean p1)
    {
        com.yunke.api.live.LiveConfig.j = p1;
        return;
    }

    public final int z()
    {
        return com.yunke.api.live.LiveConfig.p;
    }

    public final void z0(boolean p1)
    {
        com.yunke.api.live.LiveConfig.t = p1;
        return;
    }
}
