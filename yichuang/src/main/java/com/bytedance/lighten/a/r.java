package com.bytedance.lighten.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;

/* compiled from: LightenImageRequest.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class r {
    private String A;
    private Executor B;
    private d C;
    private k D;
    private ImageView E;
    private com.bytedance.lighten.a.c_.i F;
    private com.bytedance.lighten.a.c_.j G;
    private com.bytedance.lighten.a.c_.l H;
    private boolean I;
    private boolean J;
    private int K;
    private t L;
    private com.bytedance.lighten.a.a_.a M;
    private com.bytedance.lighten.a.c_.d N;
    private Uri a;
    private Context b;
    private boolean c;
    private int d;
    private boolean e;
    private boolean f;
    private int g;
    private boolean h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private Drawable o;
    private t p;
    private int q;
    private t r;
    private Drawable s;
    private Bitmap.Config t;
    private t u;
    private final e v;
    private final b w;
    private final f x;
    private final u y;
    private final o z;

    public r(s sVar) {
        this.a = sVar.c();
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(sVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = sVar.d();
        this.e = sVar.g();
        this.f = sVar.h();
        this.g = sVar.i();
        this.h = sVar.j();
        this.i = sVar.k();
        this.j = sVar.l();
        this.m = sVar.o();
        this.n = sVar.p();
        this.o = sVar.q();
        this.p = sVar.K();
        this.q = sVar.r();
        this.r = sVar.L();
        this.s = sVar.s();
        this.t = sVar.t();
        this.u = sVar.u();
        this.v = sVar.v();
        this.w = sVar.w();
        this.x = sVar.x();
        this.y = sVar.z();
        this.z = sVar.y();
        this.A = sVar.A();
        this.B = sVar.B();
        this.C = sVar.C();
        this.D = sVar.G();
        this.E = sVar.H();
        this.F = sVar.D();
        this.G = sVar.E();
        this.H = sVar.F();
        this.I = sVar.I();
        this.J = sVar.J();
        this.K = sVar.M();
        this.L = sVar.N();
        this.k = sVar.m();
        this.l = sVar.n();
        this.M = sVar.O();
        this.d = sVar.e();
        this.N = sVar.f();
    }

    public Uri a() {
        return this.a;
    }

    public Context getContext() {
        return this.b;
    }

    public boolean b() {
        return this.c;
    }

    public boolean c() {
        return this.e;
    }

    public boolean d() {
        return this.f;
    }

    public int e() {
        return this.g;
    }

    public boolean f() {
        return this.h;
    }

    public int g() {
        return this.i;
    }

    public int h() {
        return this.j;
    }

    public int i() {
        return this.m;
    }

    public int j() {
        return this.n;
    }

    public Drawable k() {
        return this.o;
    }

    public int l() {
        return this.q;
    }

    public Drawable m() {
        return this.s;
    }

    public Bitmap.Config n() {
        return this.t;
    }

    public t o() {
        return this.u;
    }

    public e p() {
        return this.v;
    }

    public f q() {
        return this.x;
    }

    public o r() {
        return this.z;
    }

    public u s() {
        return this.y;
    }

    public String t() {
        return this.A;
    }

    public Executor u() {
        return this.B;
    }

    public d v() {
        return this.C;
    }

    public k w() {
        return this.D;
    }

    public ImageView x() {
        return this.E;
    }

    public com.bytedance.lighten.a.c_.i y() {
        return this.F;
    }

    public void a(com.bytedance.lighten.a.c_.i iVar) {
        this.F = (com.bytedance.lighten.a.c_.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.bytedance.lighten.a.c_.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public com.bytedance.lighten.a.c_.j z() {
        return this.G;
    }

    public com.bytedance.lighten.a.c_.l A() {
        return this.H;
    }

    public boolean B() {
        return this.I;
    }

    public boolean C() {
        return this.J;
    }

    public t D() {
        return this.p;
    }

    public t E() {
        return this.r;
    }

    public int F() {
        return this.K;
    }

    public t G() {
        return this.L;
    }

    public int H() {
        return this.k;
    }

    public int I() {
        return this.l;
    }

    public com.bytedance.lighten.a.a_.a J() {
        return this.M;
    }

    public int K() {
        return this.d;
    }

    public com.bytedance.lighten.a.c_.d L() {
        return this.N;
    }
}
