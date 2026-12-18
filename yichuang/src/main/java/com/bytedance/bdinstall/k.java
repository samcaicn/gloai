package com.bytedance.bdinstall;

import android.accounts.Account;
import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.e_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Builder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class k {
    String A;
    String B;
    String C;
    String D;
    JSONObject E;
    Map<String, Object> F;
    Account G;
    ad I;
    z J;
    af L;
    boolean M;
    com.bytedance.bdinstall.e_.b N;
    com.bytedance.bdinstall.e_.c O;
    ab Q;
    boolean W;
    com.bytedance.bdinstall.l_.c Z;
    com.bytedance.bdinstall.i_.b aa;
    TelephonyManager ab;
    ap c;
    boolean d;
    aa e;
    boolean g;
    boolean h;
    boolean i;
    x j;
    boolean k;
    int l;
    ae m;
    Context n;
    String o;
    String p;
    String q;
    String r;
    long s;
    long t;
    long u;
    String v;
    String w;
    String x;
    String y;
    v z;
    boolean a = true;
    boolean b = false;
    boolean f = true;
    boolean H = false;
    boolean K = true;
    com.bytedance.bdinstall.e_.a P = new a.C0040a();
    boolean R = true;
    boolean S = false;
    boolean T = false;
    boolean U = true;
    boolean V = false;
    boolean X = true;
    public boolean Y = false;
    boolean ac = true;

    @Deprecated
    public k h(boolean z) {
        return this;
    }

    public k a(Context context) {
        this.n = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public k a(int i) {
        this.l = i;
        return this;
    }

    public k a(String str) {
        this.v = str;
        return this;
    }

    public k a(boolean z) {
        this.h = z;
        return this;
    }

    public k a(ae aeVar) {
        this.m = (ae) ZeusTransformUtils.wrapperContextForParams(aeVar, ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public k a(aa aaVar) {
        this.e = (aa) ZeusTransformUtils.wrapperContextForParams(aaVar, aa.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public k b(String str) {
        this.w = str;
        return this;
    }

    public k b(boolean z) {
        this.d = z;
        return this;
    }

    public k c(String str) {
        this.r = str;
        return this;
    }

    public k a(long j) {
        this.t = j;
        return this;
    }

    public k d(String str) {
        this.y = str;
        return this;
    }

    public k a(v vVar) {
        this.z = (v) ZeusTransformUtils.wrapperContextForParams(vVar, v.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public k c(boolean z) {
        this.H = z;
        return this;
    }

    public k e(String str) {
        this.A = str;
        return this;
    }

    public k a(Account account) {
        this.G = account;
        return this;
    }

    public k f(String str) {
        this.q = str;
        return this;
    }

    public k b(long j) {
        this.s = j;
        return this;
    }

    public k c(long j) {
        this.u = j;
        return this;
    }

    public k a(ap apVar) {
        this.c = (ap) ZeusTransformUtils.wrapperContextForParams(apVar, ap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    @Deprecated
    public k g(String str) {
        this.x = str;
        return this;
    }

    public k d(boolean z) {
        au.a(z);
        return this;
    }

    public k h(String str) {
        this.C = str;
        return this;
    }

    public k i(String str) {
        this.D = str;
        return this;
    }

    public k a(JSONObject jSONObject) {
        this.E = jSONObject;
        return this;
    }

    public k j(String str) {
        this.o = str;
        return this;
    }

    public k k(String str) {
        this.p = str;
        return this;
    }

    public k a(z zVar) {
        this.J = (z) ZeusTransformUtils.wrapperContextForParams(zVar, z.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public k a(Map<String, Object> map) {
        this.F = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public k a(x xVar) {
        this.j = (x) ZeusTransformUtils.wrapperContextForParams(xVar, x.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public k e(boolean z) {
        this.k = z;
        return this;
    }

    public k f(boolean z) {
        this.i = z;
        return this;
    }

    public k g(boolean z) {
        this.g = z;
        return this;
    }

    public k a(ad adVar) {
        this.I = (ad) ZeusTransformUtils.wrapperContextForParams(adVar, ad.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public k a(af afVar) {
        this.L = (af) ZeusTransformUtils.wrapperContextForParams(afVar, af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public k a(com.bytedance.bdinstall.e_.b bVar) {
        this.N = (com.bytedance.bdinstall.e_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.bdinstall.e_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public k i(boolean z) {
        this.M = z;
        return this;
    }

    public k j(boolean z) {
        this.R = z;
        return this;
    }

    public k k(boolean z) {
        this.S = z;
        return this;
    }

    public k l(boolean z) {
        this.U = z;
        return this;
    }

    public k m(boolean z) {
        this.Y = z;
        return this;
    }

    public k a(com.bytedance.bdinstall.l_.c cVar) {
        this.Z = cVar;
        return this;
    }

    public k a(com.bytedance.bdinstall.i_.b bVar) {
        this.aa = bVar;
        return this;
    }

    public k n(boolean z) {
        this.ac = z;
        return this;
    }

    public ai a() {
        if (this.n == null || this.l <= 0 || TextUtils.isEmpty(this.w)) {
            StringBuilder sb = new StringBuilder();
            sb.append("parameters error:");
            sb.append(this.n == null);
            sb.append(", ");
            sb.append(this.l);
            sb.append(", ");
            sb.append(this.w);
            throw new IllegalArgumentException(sb.toString());
        }
        if (TextUtils.isEmpty(this.v)) {
            throw new IllegalArgumentException("appName is empty");
        }
        if (!q.a()) {
            if (this.m == null) {
                throw new IllegalArgumentException("please set network client");
            }
            if (this.e == null) {
                throw new IllegalArgumentException("please set event depend");
            }
        }
        if (TextUtils.isEmpty(this.x)) {
            this.x = this.w;
        }
        if (this.ab == null) {
            this.ab = (TelephonyManager) ZeusTransformUtils.preCheckCast(this.n.getSystemService("phone"), TelephonyManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        com.bytedance.bdinstall.l_.e.a().a(this.l);
        return new ai(this);
    }
}
