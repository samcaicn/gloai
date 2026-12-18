package com.bytedance.bdinstall;

import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.manager.ConfigManager;
import com.bytedance.bdinstall.z;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: InstallOptions.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ai {
    private final com.bytedance.bdinstall.e_.b A;
    private final com.bytedance.bdinstall.e_.c B;
    private final com.bytedance.bdinstall.e_.a C;
    private final ab D;
    private final boolean E;
    private final boolean F;
    private final boolean G;
    private Account H;
    private final x I;
    private final boolean J;
    private final boolean K;
    private final boolean L;
    private final boolean M;
    private final aa N;
    private final boolean O;
    private final ap P;
    private final boolean Q;
    private final boolean R;
    private final boolean S;
    private final boolean T;
    private final boolean U;
    private final boolean V;
    private final boolean W;
    private final com.bytedance.bdinstall.l_.c X;
    private final com.bytedance.bdinstall.i_.b Y;
    private final com.bytedance.bdinstall.i_.b Z;
    TelephonyManager a;
    private SharedPreferences aa = null;
    boolean b;
    private final int c;
    private final ae d;
    private final Context e;
    private final String f;
    private final String g;
    private final String h;
    private final String i;
    private final String j;
    private final String k;
    private final v l;
    private final String m;
    private final String n;
    private final String o;
    private final String p;
    private final JSONObject q;
    private final Map<String, Object> r;
    private final boolean s;
    private final h t;
    private final boolean u;
    private final ad v;
    private final z w;
    private final boolean x;
    private final af y;
    private final boolean z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ai(k kVar) {
        this.e = ZeusTransformUtils.wrapperContext(kVar.n, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = kVar.l;
        this.d = kVar.m != null ? kVar.m : new n();
        this.f = TextUtils.isEmpty(kVar.o) ? ConfigManager.SP_FILE : kVar.o;
        this.g = kVar.p;
        this.h = kVar.v;
        this.i = kVar.w;
        this.j = kVar.x;
        this.k = kVar.y;
        this.l = kVar.z;
        this.m = kVar.A;
        this.n = kVar.B;
        this.o = kVar.C;
        this.p = kVar.D;
        this.q = kVar.E;
        this.r = kVar.F;
        this.I = kVar.j;
        this.J = kVar.k;
        this.K = kVar.i;
        this.s = kVar.h;
        this.L = kVar.g;
        this.M = kVar.f;
        this.N = kVar.e;
        this.O = kVar.d;
        this.P = kVar.c;
        this.t = new h(kVar);
        this.H = kVar.G;
        this.u = kVar.H;
        this.v = kVar.I;
        this.w = kVar.J != null ? kVar.J : new z.a();
        this.x = kVar.K;
        this.y = kVar.L;
        this.z = kVar.M;
        this.A = kVar.N;
        this.Q = kVar.b;
        this.R = kVar.a;
        this.B = kVar.O;
        this.C = kVar.P;
        this.D = kVar.Q;
        this.E = kVar.R;
        this.F = kVar.S;
        this.G = kVar.T;
        this.S = kVar.U;
        this.T = kVar.W;
        this.U = kVar.X;
        this.V = kVar.Y;
        this.X = kVar.Z;
        com.bytedance.bdinstall.i_.b bVar = kVar.aa;
        this.Y = bVar;
        this.W = kVar.ac;
        this.a = kVar.ab;
        if (bVar != null) {
            this.Z = bVar;
            bVar.a(this);
        } else {
            com.bytedance.bdinstall.i_.b bVar2 = new com.bytedance.bdinstall.i_.b();
            this.Z = bVar2;
            bVar2.a(this);
        }
    }

    public int a() {
        return this.c;
    }

    public String b() {
        return String.valueOf(this.c);
    }

    public ae c() {
        return this.d;
    }

    public Context getContext() {
        return this.e;
    }

    public String d() {
        return this.g;
    }

    public String e() {
        return this.t.a();
    }

    public String f() {
        return this.t.b();
    }

    public long g() {
        return this.t.c();
    }

    public long h() {
        return this.t.d();
    }

    public long i() {
        return this.t.e();
    }

    public String j() {
        return this.h;
    }

    public String k() {
        return this.i;
    }

    public String l() {
        return this.j;
    }

    public String m() {
        return this.k;
    }

    public v n() {
        return this.l;
    }

    public boolean o() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.b = z;
    }

    public String p() {
        if (!TextUtils.isEmpty(this.m)) {
            return this.m;
        }
        return com.bytedance.bdinstall.l_.j.a(this.e, this).getString("user_agent", null);
    }

    public String q() {
        if (!TextUtils.isEmpty(this.o)) {
            return this.o;
        }
        return com.bytedance.bdinstall.l_.j.a(this.e, this).getString("app_language", null);
    }

    public String r() {
        if (!TextUtils.isEmpty(this.p)) {
            return this.p;
        }
        return com.bytedance.bdinstall.l_.j.a(this.e, this).getString("app_region", null);
    }

    public JSONObject s() {
        JSONObject jSONObject = this.q;
        if (jSONObject != null) {
            return jSONObject;
        }
        String string = com.bytedance.bdinstall.l_.j.a(this.e, this).getString("app_track", null);
        if (string != null) {
            try {
                return new JSONObject(string);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public Map<String, Object> t() {
        return this.r;
    }

    public String u() {
        v vVar = this.l;
        if (vVar != null) {
            return vVar.j();
        }
        return null;
    }

    public SharedPreferences v() {
        String str;
        if (this.aa == null) {
            if (this.b) {
                str = this.f;
            } else {
                str = this.f + "_" + this.c;
            }
            this.aa = this.e.getSharedPreferences(str, 0);
        }
        return this.aa;
    }

    public String w() {
        return v().getString("app_language", null);
    }

    public String x() {
        return v().getString("app_region", null);
    }

    public boolean y() {
        return this.L;
    }

    public boolean z() {
        return this.M;
    }

    public Map<String, Object> A() {
        x xVar = this.I;
        if (xVar != null) {
            return xVar.getExtraParams();
        }
        return null;
    }

    public boolean B() {
        if (I()) {
            return this.J;
        }
        return true;
    }

    public boolean C() {
        return this.K;
    }

    public boolean D() {
        return this.s;
    }

    public aa E() {
        return this.N;
    }

    public boolean F() {
        return this.O;
    }

    public ap G() {
        return this.P;
    }

    public Account H() {
        return this.H;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Account account) {
        this.H = account;
    }

    public boolean I() {
        return this.u;
    }

    public boolean J() {
        return this.T;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z K() {
        return this.w;
    }

    public void a(SharedPreferences.Editor editor) {
        SharedPreferences.Editor editor2 = (SharedPreferences.Editor) ZeusTransformUtils.wrapperContextForParams(editor, SharedPreferences.Editor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String q = q();
        String r = r();
        if (!TextUtils.isEmpty(q)) {
            editor2.putString("app_language", q);
        }
        if (TextUtils.isEmpty(r)) {
            return;
        }
        editor2.putString("app_region", r);
    }

    public af L() {
        return this.y;
    }

    public boolean M() {
        return this.z;
    }

    public com.bytedance.bdinstall.e_.b N() {
        return this.A;
    }

    public boolean O() {
        return this.Q;
    }

    public boolean P() {
        return this.R;
    }

    public com.bytedance.bdinstall.e_.a Q() {
        return this.C;
    }

    public com.bytedance.bdinstall.e_.c R() {
        return this.B;
    }

    public ab S() {
        return this.D;
    }

    public boolean T() {
        return this.E;
    }

    public boolean U() {
        return this.F;
    }

    public boolean V() {
        return this.G;
    }

    public boolean W() {
        return this.S;
    }

    public boolean X() {
        return this.U;
    }

    public boolean Y() {
        return this.V;
    }

    public String Z() {
        com.bytedance.bdinstall.l_.c cVar = this.X;
        if (cVar != null) {
            return cVar.a();
        }
        return null;
    }

    public com.bytedance.bdinstall.i_.b aa() {
        return this.Z;
    }

    public TelephonyManager ab() {
        return this.a;
    }

    public boolean ac() {
        return this.W;
    }
}
