package glide.d_.a;

import android.accounts.Account;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import e.b.a.h;
import e.b.b.u;
import java.util.Map;

/* compiled from: InitConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public String F;
    public String G;
    public boolean H;
    public boolean I;
    public String J;
    public boolean K;
    public String a;
    public String b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f842c;

    /* renamed from: d, reason: collision with root package name */
    public String f843d;

    /* renamed from: e, reason: collision with root package name */
    public String f844e;

    /* renamed from: f, reason: collision with root package name */
    public String f845f;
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
    public Map<String, String> y;
    public Account z;

    /* compiled from: InitConfig.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public interface a {
    }

    public d(@NonNull String str, @NonNull String str2) {
        this.f842c = true;
        this.k = false;
        this.m = 0;
        this.B = true;
        this.D = true;
        this.E = true;
        this.G = null;
        this.H = false;
        this.J = null;
        this.K = false;
        this.a = str;
        this.f843d = str2;
        if (TextUtils.isEmpty(str2)) {
            Log.e("InitConfig", "channel is empty, please check!!!");
        }
    }

    public int A() {
        return this.u;
    }

    public e B() {
        return this.q;
    }

    public String C() {
        return this.r;
    }

    public int D() {
        return this.t;
    }

    public String E() {
        return this.w;
    }

    public String F() {
        return this.x;
    }

    public boolean G() {
        return this.B;
    }

    public boolean H() {
        return this.H;
    }

    public boolean I() {
        return this.A;
    }

    public boolean J() {
        return this.E;
    }

    public boolean K() {
        return this.K;
    }

    public boolean L() {
        return this.I;
    }

    public boolean M() {
        return this.l;
    }

    public boolean N() {
        return this.C;
    }

    public d O(Map<String, String> map) {
        this.y = map;
        return this;
    }

    public void P(@NonNull String str) {
        this.f843d = str;
    }

    public void Q(boolean z) {
        this.K = z;
    }

    public d R(String str) {
        this.J = str;
        return this;
    }

    public d S(String str) {
        return this;
    }

    @NonNull
    public d T(int i) {
        this.m = i;
        return this;
    }

    public d U(int i) {
        this.u = i;
        return this;
    }

    public d V(e eVar) {
        this.q = eVar;
        return this;
    }

    public d W(String str) {
        this.r = str;
        return this;
    }

    public d X(int i) {
        this.t = i;
        return this;
    }

    public d Y(String str) {
        this.w = str;
        return this;
    }

    public boolean a() {
        return this.D;
    }

    public boolean b() {
        return this.f842c;
    }

    public Account c() {
        return this.z;
    }

    public String d() {
        return this.a;
    }

    public boolean e() {
        return this.j;
    }

    public String f() {
        return this.p;
    }

    public String g() {
        return this.f843d;
    }

    public String h() {
        return this.f844e;
    }

    public Map<String, String> i() {
        return this.y;
    }

    public String j() {
        String str = this.F;
        if (str != null) {
            return str;
        }
        StringBuilder b = e.a.a.a.a_.b("bd_tea_agent_");
        b.append(d());
        return b.toString();
    }

    public String k() {
        return this.J;
    }

    public String l() {
        return this.f845f;
    }

    public a m() {
        return null;
    }

    public String n() {
        return this.g;
    }

    public boolean o() {
        return this.k;
    }

    public c p() {
        return this.h;
    }

    public int q() {
        return this.v;
    }

    public boolean r() {
        return this.o;
    }

    public h s() {
        return null;
    }

    public u t() {
        return null;
    }

    public int u() {
        return this.m;
    }

    public String v() {
        return this.i;
    }

    public String w() {
        return this.n;
    }

    public String x() {
        String str = this.G;
        if (str != null) {
            return str;
        }
        StringBuilder b = e.a.a.a.a_.b("applog_stats_");
        b.append(this.a);
        return b.toString();
    }

    public String y() {
        return this.b;
    }

    public String z() {
        return this.s;
    }

    public d(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        this(str, str3);
        this.b = str2;
        if (TextUtils.isEmpty(str2)) {
            Log.e("InitConfig", "token is empty, please check!!!");
        }
    }
}
