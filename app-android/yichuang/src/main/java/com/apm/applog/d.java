package com.apm.applog;

import android.accounts.Account;
import android.text.TextUtils;
import android.util.Log;
import ca.da.ca.f;
import ca.da.da.t;
import com.apm.applog.network.INetworkClient;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: InitConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {
    public Account A;
    public boolean B;
    public INetworkClient C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public String K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public String T;
    public boolean U;

    /* renamed from: a, reason: collision with root package name */
    public String f500a;

    /* renamed from: b, reason: collision with root package name */
    public String f501b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f502c;
    public String d;
    public String e;
    public String f;
    public String g;
    public c h;
    public String i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;
    public String n;
    public boolean o;
    public String p;
    public e q;
    public String r;
    public String s;
    public int t;
    public int u;
    public int v;
    public String w;
    public String x;
    public String y;
    public Map<String, String> z;

    /* compiled from: InitConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
    }

    public d(String str, String str2) {
        this.f502c = true;
        this.k = false;
        this.m = 0;
        this.C = new ca.da.ca.ja.c();
        this.D = true;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = true;
        this.J = true;
        this.L = null;
        this.M = false;
        this.N = false;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.T = null;
        this.U = false;
        this.f500a = str;
        this.d = str2;
        if (TextUtils.isEmpty(str2)) {
            Log.e("InitConfig", "channel is empty, please check!!!");
        }
    }

    public int A() {
        return this.v;
    }

    public String B() {
        return this.x;
    }

    public String C() {
        return this.y;
    }

    public boolean D() {
        return this.E;
    }

    public boolean E() {
        return this.D;
    }

    public boolean F() {
        return this.F;
    }

    public boolean G() {
        return this.I;
    }

    public boolean H() {
        return this.J;
    }

    public String I() {
        String str = this.K;
        if (str != null) {
            return str;
        }
        StringBuilder a2 = ca.ca.ca.ca.a.a("bd_tea_agent_");
        a2.append(h());
        return a2.toString();
    }

    public String J() {
        String str = this.L;
        if (str != null) {
            return str;
        }
        StringBuilder a2 = ca.ca.ca.ca.a.a("applog_stats_");
        a2.append(this.f500a);
        return a2.toString();
    }

    public t K() {
        return null;
    }

    public boolean L() {
        return this.R;
    }

    public boolean M() {
        return this.S;
    }

    public a N() {
        return null;
    }

    public boolean O() {
        return this.U;
    }

    public d a(int i) {
        this.m = i;
        return this;
    }

    public d a(String str) {
        this.T = str;
        return this;
    }

    public d a(Map<String, String> map) {
        this.z = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        return this;
    }

    public String a() {
        return this.T;
    }

    public void a(boolean z) {
        this.U = z;
    }

    public c b() {
        return this.h;
    }

    public d b(int i) {
        this.t = i;
        return this;
    }

    public void b(String str) {
        this.d = str;
    }

    public d c(int i) {
        this.u = i;
        return this;
    }

    public d c(String str) {
        this.r = str;
        return this;
    }

    public boolean c() {
        return this.f502c;
    }

    public d d(String str) {
        this.w = str;
        return this;
    }

    public String d() {
        return this.n;
    }

    public d e(String str) {
        this.x = str;
        return this;
    }

    public boolean e() {
        return this.o;
    }

    public Map<String, String> f() {
        return this.z;
    }

    public boolean g() {
        return this.l;
    }

    public String h() {
        return this.f500a;
    }

    public String i() {
        return this.f501b;
    }

    public String j() {
        return this.d;
    }

    public String k() {
        return this.f;
    }

    public String l() {
        return this.g;
    }

    public String m() {
        return this.i;
    }

    public int n() {
        return this.m;
    }

    public f o() {
        return null;
    }

    public e p() {
        return this.q;
    }

    public boolean q() {
        return this.j;
    }

    public boolean r() {
        return this.k;
    }

    public Account s() {
        return this.A;
    }

    public boolean t() {
        return this.B;
    }

    public String u() {
        return this.e;
    }

    public String v() {
        return this.p;
    }

    public String w() {
        return this.r;
    }

    public String x() {
        return this.s;
    }

    public int y() {
        return this.t;
    }

    public int z() {
        return this.u;
    }

    public d a(e eVar) {
        this.q = eVar;
        return this;
    }

    public d(String str, String str2, String str3) {
        this(str, str3);
        this.f501b = str2;
        if (TextUtils.isEmpty(str2)) {
            Log.e("InitConfig", "token is empty, please check!!!");
        }
    }
}
