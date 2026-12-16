package com.bytedance.android.monitorV2.hybridSetting.entity;

import com.bytedance.android.monitorV2.l.b;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: BidInfo.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static String a = "__hybrid_default";
    public Map<String, C0027a> b = new HashMap();
    public List<BidRegex> c = new ArrayList();

    public C0027a a(String str) {
        if (this.b.containsKey(str)) {
            return (C0027a) ZeusTransformUtils.preCheckCast(this.b.get(str), C0027a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (this.b.containsKey(a)) {
            b.b("BidInfo", "Not found bidConfig for " + str + ", use " + a);
            return (C0027a) ZeusTransformUtils.preCheckCast(this.b.get(a), C0027a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        b.b("BidInfo", "Not found bidConfig for " + str + ", use " + a);
        return new C0027a(a);
    }

    public Map<String, Integer> b(String str) {
        return a(str).d;
    }

    public String toString() {
        return "BidInfo{bidInfoMap=" + this.b + ", regexList=" + this.c + '}';
    }

    /* compiled from: BidInfo.java */
    /* renamed from: com.bytedance.android.monitorV2.j.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0027a {
        public boolean A;
        public boolean B;
        public boolean C;
        public boolean D;
        public boolean E;
        public boolean F;
        public boolean G;
        public boolean H;
        public boolean I;
        public boolean J;
        public boolean K;
        public boolean L;
        public boolean M;
        public boolean N;
        public boolean O;
        public boolean P;
        public boolean Q;
        public boolean R;
        public boolean S;
        public boolean T;
        public boolean U;
        public boolean V;
        public boolean W;
        public boolean X;
        public String a;
        public long b;
        public long c;
        public Map<String, Integer> d;
        public boolean e;
        public boolean f;
        public boolean g;
        public boolean h;
        public boolean i;
        public boolean j;
        public boolean k;
        public boolean l;
        public boolean m;
        public boolean n;
        public boolean o;
        public boolean p;
        public boolean q;
        public boolean r;
        public boolean s;
        public boolean t;
        public boolean u;
        public boolean v;
        public boolean w;
        public boolean x;
        public boolean y;
        public boolean z;

        public C0027a() {
            this.a = a.a;
            this.b = 0L;
            this.c = 0L;
            this.d = new HashMap();
            this.e = false;
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
            this.k = false;
            this.l = false;
            this.m = false;
            this.n = false;
            this.o = false;
            this.p = false;
            this.q = false;
            this.r = false;
            this.s = false;
            this.t = false;
            this.u = false;
            this.v = false;
            this.w = false;
            this.x = false;
            this.y = false;
            this.z = false;
            this.A = false;
            this.B = false;
            this.C = false;
            this.D = false;
            this.E = false;
            this.F = false;
            this.G = false;
            this.H = false;
            this.I = false;
            this.J = false;
            this.K = false;
            this.L = false;
            this.M = false;
            this.N = false;
            this.O = false;
            this.P = false;
            this.Q = false;
            this.R = false;
            this.S = false;
            this.T = false;
            this.U = false;
            this.V = false;
            this.W = false;
            this.X = false;
        }

        public C0027a(String str) {
            this.a = a.a;
            this.b = 0L;
            this.c = 0L;
            this.d = new HashMap();
            this.e = false;
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
            this.k = false;
            this.l = false;
            this.m = false;
            this.n = false;
            this.o = false;
            this.p = false;
            this.q = false;
            this.r = false;
            this.s = false;
            this.t = false;
            this.u = false;
            this.v = false;
            this.w = false;
            this.x = false;
            this.y = false;
            this.z = false;
            this.A = false;
            this.B = false;
            this.C = false;
            this.D = false;
            this.E = false;
            this.F = false;
            this.G = false;
            this.H = false;
            this.I = false;
            this.J = false;
            this.K = false;
            this.L = false;
            this.M = false;
            this.N = false;
            this.O = false;
            this.P = false;
            this.Q = false;
            this.R = false;
            this.S = false;
            this.T = false;
            this.U = false;
            this.V = false;
            this.W = false;
            this.X = false;
            if (str.isEmpty()) {
                return;
            }
            this.a = str;
        }

        public String toString() {
            return "BidConfig{, hitSample=" + this.b + ", settingId=" + this.c + ", custom_p0=" + this.e + ", custom_p1=" + this.f + ", custom_p2=" + this.g + ", custom_p3=" + this.h + ", custom_p4=" + this.i + ", custom_p5=" + this.j + ", custom_p6=" + this.k + ", custom_p7=" + this.l + ", custom_p8=" + this.m + ", perf_web=" + this.n + ", ajax_web=" + this.o + ", static_perf_web=" + this.p + ", static_error_web=" + this.q + ", js_exception_web=" + this.r + ", blank_web=" + this.s + ", fetch_error_web=" + this.t + ", jsb_error_web=" + this.u + ", jsb_perf_web=" + this.v + ", falcon_perf_web=" + this.w + ", native_error_web=" + this.x + ", navigation_start_web=" + this.y + ", performance_lynx=" + this.A + ", blank_lynx=" + this.B + ", fetch_error_lynx=" + this.C + ", jsb_error_lynx=" + this.D + ", jsb_perf_lynx=" + this.E + ", native_error_lynx=" + this.F + ", navigation_start_lynx=" + this.G + ", performance_reactnative=" + this.H + ", blank_reactnative=" + this.I + ", fetch_error_reactnative=" + this.J + ", jsb_error_reactnative=" + this.K + ", native_error_reactnative=" + this.L + ", container_error=" + this.M + ", js_exception_lynx=" + this.N + ", static_error_lynx=" + this.O + ", tea_switch=" + this.P + ", res_loader_perf_web=" + this.Q + ", res_loader_error_web=" + this.R + ", res_loader_perf_template_web=" + this.S + ", res_loader_error_template_web=" + this.T + ", res_loader_perf_lynx=" + this.U + ", res_loader_error_lynx=" + this.V + ", res_loader_perf_template_lynx=" + this.W + ", res_loader_error_template_lynx=" + this.X + '}';
        }
    }
}
