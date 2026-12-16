package com.bytedance.bdinstall;

import android.accounts.Account;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InstallServiceImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class aj implements com.bytedance.bdinstall.j.b {
    private static final AtomicBoolean a = new AtomicBoolean(false);
    private volatile ai b;
    private volatile ag c;
    private volatile com.bytedance.bdinstall.f.m d;
    private volatile com.bytedance.bdinstall.b.b e;
    private final AtomicBoolean f;
    private w g;

    @Override // com.bytedance.bdinstall.j.b
    public void a(ah ahVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public aj(w wVar) {
        w wVar2 = (w) ZeusTransformUtils.wrapperContextForParams(wVar, w.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = new AtomicBoolean(false);
        this.g = wVar2;
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a(ai aiVar, r rVar) {
        long currentTimeMillis = System.currentTimeMillis();
        q.a("main process install#init：aid: " + aiVar.a());
        synchronized (this) {
            if (this.c == null) {
                this.b = aiVar;
                if (TextUtils.equals(aiVar.k(), AppConstants.CHANNEL_LOCAL_TEST)) {
                    try {
                        com.bytedance.bdinstall.j.e.a(com.bytedance.bdinstall.j.c.class, (com.bytedance.bdinstall.j.c) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.bytedance.bdinstall.nu.NUModeServiceImpl", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getConstructor(ai.class).newInstance(aiVar), com.bytedance.bdinstall.j.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), String.valueOf(aiVar.a()));
                    } catch (Throwable unused) {
                        q.c("not find new user mode impl ,ignore");
                    }
                }
                this.d = new com.bytedance.bdinstall.f.r((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aiVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), aiVar, rVar);
                this.d.a(this.e);
                this.c = new ag(aiVar, this.d, BDInstall.getAppLifeCycleListener(), rVar);
                this.c.a(this.e);
                com.bytedance.bdinstall.j.e.a(o.class, new p(aiVar, rVar), String.valueOf(aiVar.a()));
            }
        }
        q.a("init ：" + (System.currentTimeMillis() - currentTimeMillis));
    }

    public void a(com.bytedance.bdinstall.b.b bVar) {
        this.e = bVar;
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a() {
        if (!i() || this.b == null) {
            throw new RuntimeException("please init first");
        }
        q.a("install#start aid : " + this.b.a());
        t.c(this.b.b(), new Runnable() { // from class: com.bytedance.bdinstall.aj.1
            @Override // java.lang.Runnable
            public void run() {
                aj.this.a(false);
            }
        });
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (com.bytedance.bdinstall.l.j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.b).getBoolean("_install_started_v2", false)) {
            return;
        }
        com.bytedance.bdinstall.l.j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.b).edit().putBoolean("_install_started_v2", true).apply();
    }

    public void a(Application application) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (application2 != null && a.compareAndSet(false, true)) {
            BDInstall.registerLifeCycleListener(application2);
        }
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a(final r rVar) {
        q.a("install#clearInstallInfoWhenSwitchChildMode");
        if (this.c != null && this.b != null && this.d != null) {
            q.a("clearInstallInfoWhenSwitchChildMode " + rVar);
            t.c(this.b.b(), new Runnable() { // from class: com.bytedance.bdinstall.aj.2
                @Override // java.lang.Runnable
                public void run() {
                    aj.this.c.a(rVar, false);
                    aj.this.d.q();
                    aj.this.d.b();
                }
            });
            return;
        }
        q.a(new RuntimeException("not init yet"));
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a(Context context, final r rVar, long j, am amVar) {
        am amVar2 = (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        q.a("install#resetInstallInfoWhenSwitchChildMode");
        if (this.c != null) {
            q.a("resetInstallInfoWhenSwitchChildMode " + rVar);
            com.bytedance.bdinstall.l.v vVar = new com.bytedance.bdinstall.l.v(j, amVar2, this.b);
            this.g.a(false, (ac) vVar);
            vVar.a();
            if (this.b != null) {
                t.c(this.b.b(), new Runnable() { // from class: com.bytedance.bdinstall.aj.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (aj.this.f.get()) {
                            aj.this.c.a(rVar, true, false);
                            return;
                        }
                        q.a("not start yet,start it " + rVar);
                        aj.this.c.a(rVar, false);
                        aj.this.a(true);
                        aj.this.h();
                    }
                });
                return;
            }
            return;
        }
        q.a(new RuntimeException("not init yet"));
    }

    @Override // com.bytedance.bdinstall.j.b
    public void b(final r rVar) {
        q.a("install#changeUriRuntimeAndReInstall");
        if (this.c != null && this.b != null) {
            q.a("changeUriRuntimeAndReInstall " + rVar);
            t.c(this.b.b(), new Runnable() { // from class: com.bytedance.bdinstall.aj.4
                @Override // java.lang.Runnable
                public void run() {
                    if (aj.this.f.get()) {
                        aj.this.c.a(rVar, false, true);
                        return;
                    }
                    q.a("not start yet,start it " + rVar);
                    aj.this.c.a(rVar, true);
                    aj.this.a(true);
                    aj.this.h();
                }
            });
            return;
        }
        q.a(new RuntimeException("not init yet"));
    }

    @Override // com.bytedance.bdinstall.j.b
    public ah b() {
        if (this.d == null) {
            return null;
        }
        return this.d.h();
    }

    @Override // com.bytedance.bdinstall.j.b
    public String c() {
        if (this.d == null) {
            return null;
        }
        return this.d.g();
    }

    private boolean i() {
        return this.c != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (!i() || this.b == null) {
            throw new RuntimeException("please init first");
        }
        if (this.f.getAndSet(true)) {
            return;
        }
        com.bytedance.bdinstall.j.c cVar = (com.bytedance.bdinstall.j.c) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j.e.a(com.bytedance.bdinstall.j.c.class, this.b.b()), com.bytedance.bdinstall.j.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar != null) {
            cVar.b();
        }
        this.d.a();
        this.c.a(z);
        an anVar = new an((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.b.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        anVar.a(this.b);
        anVar.a();
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a(Context context, Map<String, Object> map) {
        boolean z;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.d != null) {
            Iterator it = map2.entrySet().iterator();
            loop0: while (true) {
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    z = this.d.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue()) || z;
                }
            }
            if (!z || this.e == null) {
                return;
            }
            this.e.b(new com.bytedance.bdinstall.b.a.a(this.d.d()));
        }
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a(Context context, Map<String, String> map, boolean z, boolean z2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SharedPreferences.Editor edit = z ? com.bytedance.bdinstall.l.j.a(context2, this.b).edit() : null;
        boolean z3 = false;
        if (this.d != null) {
            Iterator it = map2.entrySet().iterator();
            boolean z4 = false;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                z4 = this.d.a(str, str2) || z4;
                if (edit != null) {
                    edit.putString(str, str2);
                }
            }
            if (edit != null) {
                edit.apply();
            }
            z3 = z4;
        }
        if (z3 && z2 && this.c != null) {
            this.c.b();
        }
        if (!z3 || this.e == null) {
            return;
        }
        this.e.b(new com.bytedance.bdinstall.b.a.a(this.d.d()));
    }

    @Override // com.bytedance.bdinstall.j.b
    public boolean d() {
        q.a("install#activeManually");
        if (!i() || this.b == null) {
            return false;
        }
        t.c(this.b.b(), new Runnable() { // from class: com.bytedance.bdinstall.aj.5
            @Override // java.lang.Runnable
            public void run() {
                ag agVar = aj.this.c;
                if (agVar != null) {
                    agVar.a();
                } else {
                    q.a(new RuntimeException("active failed"));
                }
            }
        });
        return true;
    }

    @Override // com.bytedance.bdinstall.j.b
    public void a(final Account account) {
        if (this.b == null) {
            return;
        }
        t.c(this.b.b(), new Runnable() { // from class: com.bytedance.bdinstall.aj.6
            @Override // java.lang.Runnable
            public void run() {
                if (aj.this.b != null) {
                    aj.this.b.a(account);
                }
                com.bytedance.bdinstall.j.a aVar = (com.bytedance.bdinstall.j.a) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j.e.a(com.bytedance.bdinstall.j.a.class, String.valueOf(aj.this.b.a())), com.bytedance.bdinstall.j.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (aVar != null) {
                    aVar.a(account);
                }
            }
        });
    }

    @Override // com.bytedance.bdinstall.j.b
    public JSONObject e() {
        if (!i() || this.d == null) {
            return null;
        }
        JSONObject o = this.d.o();
        JSONObject jSONObject = new JSONObject();
        au.a(jSONObject, o);
        return jSONObject;
    }

    @Override // com.bytedance.bdinstall.j.b
    public boolean a(JSONObject jSONObject) {
        JSONObject i;
        if (this.d == null || (i = this.d.i()) == null) {
            return false;
        }
        au.a(jSONObject, i);
        return true;
    }

    @Override // com.bytedance.bdinstall.j.b
    public boolean f() {
        if (this.d != null) {
            return this.d.p();
        }
        return false;
    }

    @Override // com.bytedance.bdinstall.j.b
    public r g() {
        if (this.d == null) {
            return null;
        }
        return this.d.r();
    }
}
