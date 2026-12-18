package com.bytedance.bdinstall.f_;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.ah;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.au;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DeviceManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class m implements com.bytedance.bdinstall.b_.g {
    private static final AtomicBoolean n = new AtomicBoolean(true);
    private static final com.bytedance.bdinstall.l_.r<i> r = new com.bytedance.bdinstall.l_.r<i>() { // from class: com.bytedance.bdinstall.f_.m.1
        @Override // com.bytedance.bdinstall.l_.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public i create(Object... objArr) {
            return new i((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ai) ZeusTransformUtils.preCheckCast(objArr[1], ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.bytedance.bdinstall.r) ZeusTransformUtils.preCheckCast(objArr[2], com.bytedance.bdinstall.r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    };
    protected final Context a;
    protected final ai b;
    private final Map<Class<?>, d> c;
    private final Object d;
    private boolean e;
    private com.bytedance.bdinstall.r f;
    private final j g;
    private volatile boolean h;
    private JSONObject i;
    private com.bytedance.bdinstall.k_.i j;
    private boolean k;
    private boolean l;
    private final AtomicBoolean m;
    private com.bytedance.bdinstall.b_.b o;
    private com.bytedance.bdinstall.l_.b p;
    private com.bytedance.bdinstall.migrate.a q;
    private int s;

    public m(Context context, ai aiVar, com.bytedance.bdinstall.r rVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = new LinkedHashMap(32);
        this.d = new Object();
        this.e = false;
        this.h = false;
        this.m = new AtomicBoolean(false);
        this.p = null;
        this.s = 0;
        this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = rVar;
        this.b = aiVar;
        this.i = new JSONObject();
        this.g = new j(aiVar);
        this.j = a(context2, rVar);
        this.p = com.bytedance.bdinstall.j_.a(String.valueOf(aiVar.a())).c();
        com.bytedance.bdinstall.t.c(aiVar.b(), new Runnable() { // from class: com.bytedance.bdinstall.f_.m.2
            @Override // java.lang.Runnable
            public void run() {
                m.this.c();
            }
        });
    }

    private com.bytedance.bdinstall.k_.i a(Context context, com.bytedance.bdinstall.r rVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.bdinstall.j_.c cVar = (com.bytedance.bdinstall.j_.c) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j_.e.a(com.bytedance.bdinstall.j_.c.class, String.valueOf(this.b.a())), com.bytedance.bdinstall.j_.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.bdinstall.k_.j jVar = new com.bytedance.bdinstall.k_.j(context2, rVar.a(this.b), this.b);
        return cVar != null ? (com.bytedance.bdinstall.k_.i) ZeusTransformUtils.preCheckCast(cVar.a(com.bytedance.bdinstall.k_.i.class, jVar), com.bytedance.bdinstall.k_.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : jVar;
    }

    public void a() {
        if (this.m.getAndSet(true)) {
            return;
        }
        com.bytedance.bdinstall.k_.f.b(this.a, this.f, this.b);
    }

    public void a(com.bytedance.bdinstall.r rVar, boolean z) {
        this.f = rVar;
        this.j = a(this.a, rVar);
        com.bytedance.bdinstall.k_.f.b(this.a, rVar, this.b);
        synchronized (this.c) {
            this.c.put(y.class, new y(this.b, rVar));
            this.c.put(n.class, new n(this.a, this.b, rVar));
            this.c.put(g.class, new g(this.a, this.b, rVar));
            this.c.put(glide.class, new f(this.a, this.b));
        }
        a(rVar);
        if (z) {
            b();
        }
    }

    public void a(com.bytedance.bdinstall.b_.b bVar) {
        this.o = bVar;
    }

    public void b() {
        e();
        com.bytedance.bdinstall.b_.b bVar = this.o;
        if (bVar != null) {
            bVar.b(new com.bytedance.bdinstall.b_.a_.a(d()));
        }
        l();
    }

    private void a(com.bytedance.bdinstall.r rVar) {
        SharedPreferences a = rVar.a(this.b);
        if (a != null) {
            a.edit().putLong("register_time", 0L).apply();
        }
    }

    public void c() {
        boolean b;
        Context context = this.a;
        try {
            if (!this.b.T()) {
                com.bytedance.bdinstall.q.a("disable OneKeyMigrateDetect");
                b = false;
            } else {
                b = b(context, this.f);
            }
            if (!b) {
                v.a(context, this.f, this.b);
            }
            synchronized (this.d) {
                this.h = true;
                this.d.notifyAll();
            }
        } catch (Throwable th) {
            synchronized (this.d) {
                this.h = true;
                this.d.notifyAll();
                throw th;
            }
        }
    }

    private boolean b(Context context, com.bytedance.bdinstall.r rVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.bdinstall.migrate.a aVar = new com.bytedance.bdinstall.migrate.a(context2, this.b);
        this.q = aVar;
        boolean b = aVar.b();
        com.bytedance.bdinstall.q.a("is one key migrate：" + b);
        if (b) {
            com.bytedance.bdinstall.migrate.a.a(context2, this.b, g(), true);
            t.a(context2, this.b, rVar);
        }
        this.q.a();
        return b;
    }

    public JSONObject d() {
        return this.i;
    }

    private boolean a(d dVar) {
        boolean z = !au.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && dVar.d;
        if (com.bytedance.bdinstall.q.a()) {
            com.bytedance.bdinstall.q.a("needSyncFromSub " + dVar + " " + z);
        }
        return z;
    }

    public boolean e() {
        boolean z;
        boolean z2;
        synchronized (this.c) {
            if (!this.e) {
                this.e = true;
                this.c.put(g.class, new g(this.a, this.b, this.f));
                this.c.put(w.class, new w(this.a, this.b));
                this.c.put(y.class, new y(this.b, this.f));
                this.c.put(z.class, new z(this.a));
                this.c.put(glide.class, new f(this.a, this.b));
                this.c.put(c.class, new c(this.a, this.b));
                this.c.put(b.class, new b(this.a));
                this.c.put(h.class, new h(this.b));
                this.c.put(ab.class, new ab(this.a, this.b));
                this.c.put(l.class, new l(this.a, this.b));
            }
        }
        synchronized (m.class) {
            JSONObject d = d();
            JSONObject jSONObject = new JSONObject();
            au.a(jSONObject, d);
            com.bytedance.bdinstall.l_.r<i> rVar = r;
            if (((i) ZeusTransformUtils.preCheckCast(rVar.get(this.a, this.b, this.f), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a()) {
                au.a(jSONObject, ((i) ZeusTransformUtils.preCheckCast(rVar.get(this.a, this.b, this.f), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b());
                z = false;
            } else {
                z = true;
            }
            Iterator<d> it = this.c.values().iterator();
            boolean z3 = true;
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                d dVar = (d) ZeusTransformUtils.preCheckCast(it.next(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!dVar.a || dVar.c || a(dVar)) {
                    try {
                        try {
                            dVar.b(jSONObject);
                            dVar.a = dVar.a(jSONObject);
                        } catch (JSONException e) {
                            com.bytedance.bdinstall.q.a(e);
                        }
                    } catch (SecurityException e2) {
                        if (!dVar.b) {
                            i++;
                            com.bytedance.bdinstall.q.a("loadHeader, " + this.s, e2);
                            if (!dVar.a && this.s > 10) {
                                dVar.a = true;
                            }
                        }
                    }
                    if (!dVar.a && !dVar.b && z) {
                        i2++;
                    }
                }
                if (!dVar.a && !dVar.b && z) {
                    z2 = false;
                    z3 &= z2;
                }
                z2 = true;
                z3 &= z2;
            }
            this.i = jSONObject;
            this.k = z3;
            if (com.bytedance.bdinstall.q.a()) {
                com.bytedance.bdinstall.q.a("loadHeader, " + this.k + ", " + this.s + ", " + this.i);
            } else {
                com.bytedance.bdinstall.q.c("loadHeader, " + this.k + ", " + this.s, null);
            }
            if (i > 0 && i == i2) {
                this.s++;
                if (f() != 0) {
                    this.s += 10;
                }
            }
        }
        return this.k;
    }

    private String s() {
        return this.j.a(Api.KEY_SSID);
    }

    public int f() {
        String optString = d().optString(Api.KEY_DEVICE_ID, "");
        String optString2 = d().optString(Api.KEY_INSTALL_ID, "");
        String optString3 = d().optString("bd_did", "");
        if ((au.c(optString) || au.c(optString3)) && au.c(optString2)) {
            return com.bytedance.bdinstall.l_.j.a(this.a, this.b).getLong("dr_install_vc", 0L) == d().optLong(Api.KEY_VERSION_CODE, -1L) ? 1 : 2;
        }
        return 0;
    }

    public boolean a(String str, Object obj) {
        boolean z;
        Object opt = d().opt(str);
        if ((obj == null || obj.equals(opt)) && (obj != null || opt == null)) {
            z = false;
        } else {
            synchronized (m.class) {
                try {
                    JSONObject jSONObject = this.i;
                    JSONObject jSONObject2 = new JSONObject();
                    au.a(jSONObject2, jSONObject);
                    jSONObject2.put(str, obj);
                    this.i = jSONObject2;
                } catch (JSONException e) {
                    com.bytedance.bdinstall.q.a(e);
                }
            }
            z = true;
        }
        if (com.bytedance.bdinstall.q.a()) {
            com.bytedance.bdinstall.q.a("updateHeader, " + str + ", " + opt + ", " + obj);
        }
        return z;
    }

    public String g() {
        com.bytedance.bdinstall.j_.a aVar = (com.bytedance.bdinstall.j_.a) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j_.e.a(com.bytedance.bdinstall.j_.a.class, this.b.b()), com.bytedance.bdinstall.j_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar != null) {
            return aVar.b();
        }
        return this.j.f("", "");
    }

    private String t() {
        return this.j.a(Api.KEY_INSTALL_ID);
    }

    private String u() {
        return com.bytedance.bdinstall.l_.j.a(this.a, this.b).getString(Api.KEY_C_UDID, null);
    }

    private String v() {
        return com.bytedance.bdinstall.l_.j.a(this.a, this.b).getString(Api.KEY_OPEN_UDID, null);
    }

    public ah h() {
        synchronized (this.d) {
            w();
        }
        String g = g();
        String t = t();
        String v = v();
        String u = u();
        String s = s();
        ah ahVar = new ah();
        if (TextUtils.isEmpty(g)) {
            g = "";
        }
        ahVar.a(g);
        if (TextUtils.isEmpty(t)) {
            t = "";
        }
        ahVar.b(t);
        ahVar.d(u);
        ahVar.c(v);
        ahVar.e(s);
        return ahVar;
    }

    public JSONObject i() {
        if (this.k) {
            return d();
        }
        return null;
    }

    public boolean j() {
        return com.bytedance.bdinstall.l_.j.a(this.a, this.b).getLong("dr_install_vc", 0L) != d().optLong(Api.KEY_VERSION_CODE, 0L);
    }

    public void a(JSONObject jSONObject, com.bytedance.bdinstall.r rVar) {
        try {
            this.g.a(jSONObject, rVar);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void k() {
        com.bytedance.bdinstall.b_.b bVar;
        ah h = h();
        String d = h != null ? h.d() : null;
        String a = h != null ? h.a() : null;
        String e = h != null ? h.e() : null;
        com.bytedance.bdinstall.l_.b bVar2 = this.p;
        if (bVar2 != null) {
            bVar2.onIdLoaded(d, a, e);
        }
        if (h == null || TextUtils.isEmpty(h.d()) || TextUtils.isEmpty(h.a()) || (bVar = this.o) == null) {
            return;
        }
        bVar.b(new com.bytedance.bdinstall.b_.a_.b(h));
    }

    public void l() {
        com.bytedance.bdinstall.b_.b bVar;
        ah h = h();
        if (h == null || TextUtils.isEmpty(h.d()) || TextUtils.isEmpty(h.a()) || (bVar = this.o) == null) {
            return;
        }
        bVar.b(new com.bytedance.bdinstall.b_.a_.b(h));
    }

    private void w() {
        while (!this.h) {
            try {
                this.d.wait();
            } catch (InterruptedException e) {
                com.bytedance.bdinstall.q.a(e);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:5|(1:7)(1:115)|8|(1:10)|11|(17:12|13|(1:15)|16|(3:108|109|(1:111))|18|(1:20)|(4:22|(4:24|137|29|30)(1:106)|31|(3:33|(1:35)|36))(1:107)|37|(3:41|(2:43|(1:45))|46)|47|(1:99)(1:51)|52|(1:98)(1:56)|57|(1:97)(1:61)|(1:65))|(8:69|70|(1:72)|73|(2:(1:83)(1:78)|79)|(1:92)(1:86)|(1:90)|91)|93|94|95|96|70|(0)|73|(0)|(0)|92|(2:88|90)|91) */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0271, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0248 A[Catch: JSONException -> 0x0271, TryCatch #0 {JSONException -> 0x0271, blocks: (B:70:0x0244, B:72:0x0248, B:73:0x024e, B:76:0x0260, B:79:0x026d, B:96:0x0241), top: B:95:0x0241 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x027e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0285  */
    @Override // com.bytedance.bdinstall.b_.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(org.json.JSONObject r20, com.bytedance.bdinstall.r r21, com.bytedance.bdinstall.j_.a r22) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdinstall.f_.m.a(org.json.JSONObject, com.bytedance.bdinstall.r, com.bytedance.bdinstall.j_.a):boolean");
    }

    private void a(com.bytedance.bdinstall.j_.a aVar, String str, String str2) throws JSONException {
        com.bytedance.bdinstall.j_.a aVar2 = (com.bytedance.bdinstall.j_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.bdinstall.j_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String a = aVar2.a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("old_id", str2);
        jSONObject.put("new_id", str);
        if (!this.f.d()) {
            jSONObject.put(Api.KEY_OPEN_UDID, aVar2.a(true));
        }
        jSONObject.put(Api.KEY_C_UDID, a);
        com.bytedance.bdinstall.aa E = this.b.E();
        if (E != null) {
            E.onEvent("did_change", jSONObject);
        }
    }

    public boolean m() {
        return !TextUtils.equals(com.bytedance.bdinstall.l_.j.a(this.a, this.b).getString("dr_channel", null), this.b.k());
    }

    public boolean n() {
        return !TextUtils.equals(com.bytedance.bdinstall.l_.j.a(this.a, this.b).getString("dr_aid", null), String.valueOf(this.b.a()));
    }

    public JSONObject o() {
        JSONObject i = i();
        if (i != null) {
            return i;
        }
        a();
        e();
        return i();
    }

    @Deprecated
    public boolean p() {
        return this.l;
    }

    public void q() {
        com.bytedance.bdinstall.j_.a aVar = (com.bytedance.bdinstall.j_.a) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j_.e.a(com.bytedance.bdinstall.j_.a.class, String.valueOf(this.b.a())), com.bytedance.bdinstall.j_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar != null) {
            aVar.c();
        }
        com.bytedance.bdinstall.l_.a(this.a, this.b);
        com.bytedance.bdinstall.l_.o.b();
    }

    public com.bytedance.bdinstall.r r() {
        return this.f;
    }
}
