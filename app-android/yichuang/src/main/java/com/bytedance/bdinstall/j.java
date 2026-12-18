package com.bytedance.bdinstall;

import android.accounts.Account;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.bdinstall.e_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: BdInstallInstance.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j implements w {
    private static Map<String, j> b = new ConcurrentHashMap();
    private static final AtomicInteger c = new AtomicInteger(0);
    public final com.bytedance.bdinstall.b_.b a;
    private volatile g e;
    private volatile com.bytedance.bdinstall.e_.c f;
    private f l;
    private com.bytedance.bdinstall.l_.b m;
    private volatile ai d = null;
    private volatile com.bytedance.bdinstall.e_.a g = new a.C0040a();
    private final al h = new al();
    private final AtomicBoolean i = new AtomicBoolean(false);
    private final AtomicBoolean j = new AtomicBoolean(false);
    private final com.bytedance.bdinstall.l_.i<com.bytedance.bdinstall.j_.b> k = new com.bytedance.bdinstall.l_.i<com.bytedance.bdinstall.j_.b>() { // from class: com.bytedance.bdinstall.j_.1
        @Override // com.bytedance.bdinstall.l_.i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.bytedance.bdinstall.j_.b b(Object... objArr) {
            if (au.b((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                aj ajVar = new aj(j.this);
                ajVar.a((Application) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(au.c((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                ajVar.a(j.this.a);
                return ajVar;
            }
            ao aoVar = new ao(j.this);
            aoVar.a(j.this.a);
            return aoVar;
        }
    };
    private final com.bytedance.bdinstall.l_.r<ah> n = new com.bytedance.bdinstall.l_.r<ah>() { // from class: com.bytedance.bdinstall.j_.2
        @Override // com.bytedance.bdinstall.l_.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ah create(Object... objArr) {
            return new an((Context) ZeusTransformUtils.preCheckCast(objArr[0], Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
    };

    @Override // com.bytedance.bdinstall.w
    public void b(Context context, r rVar, long j, am amVar) {
    }

    @Override // com.bytedance.bdinstall.w
    public void c(r rVar) {
    }

    public static j a(String str) {
        return (j) ZeusTransformUtils.preCheckCast(b.get(str), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public al a() {
        return this.h;
    }

    public f b() {
        return this.l;
    }

    public com.bytedance.bdinstall.l_.b c() {
        return this.m;
    }

    public j() {
        c.incrementAndGet();
        this.l = new f(this);
        this.m = new com.bytedance.bdinstall.l_.b();
        this.a = new com.bytedance.bdinstall.b_.b();
    }

    private boolean t() {
        return BDInstall.isMainInstance(this) || this.d != null;
    }

    @Override // com.bytedance.bdinstall.w
    public void a(ai aiVar, r rVar) {
        synchronized (this) {
            try {
                if (aiVar == null) {
                    throw new IllegalStateException("options must not be null!");
                }
                if (!b.containsKey(String.valueOf(aiVar.a()))) {
                    q.a("instance init " + aiVar.a());
                    b.put(String.valueOf(aiVar.a()), this);
                    aiVar.a(BDInstall.isMainInstance(this));
                    this.d = aiVar;
                    this.a.a(this.d.b());
                    com.bytedance.bdinstall.e_.c R = aiVar.R();
                    if (R != null) {
                        this.f = R;
                    }
                    if (aiVar.Q() != null) {
                        this.g = aiVar.Q();
                    }
                    af L = aiVar.L();
                    if (L != null) {
                        as.a(String.valueOf(aiVar.a()), L);
                    }
                    if (aiVar.Y()) {
                        this.l.a(com.bytedance.bdinstall.l_.m.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aiVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                        com.bytedance.bdinstall.l_.m.b();
                    }
                    ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(aiVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(aiVar, rVar);
                    this.i.set(true);
                    if (this.j.get()) {
                        k();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bytedance.bdinstall.w
    public Map<String, String> d() {
        o oVar;
        if (!t() || this.d == null || (oVar = (o) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j_.e.a(o.class, String.valueOf(this.d.a())), o.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return null;
        }
        return oVar.a();
    }

    @Override // com.bytedance.bdinstall.w
    public void e() {
        if (this.d == null) {
            return;
        }
        ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        com.bytedance.bdinstall.h.j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.d);
        com.bytedance.bdinstall.h.j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.a);
        com.bytedance.bdinstall.h.j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
    }

    @Override // com.bytedance.bdinstall.w
    public r f() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null) {
            return null;
        }
        return ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).g();
    }

    @Override // com.bytedance.bdinstall.w
    public void a(r rVar) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null) {
            return;
        }
        ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(rVar);
    }

    @Override // com.bytedance.bdinstall.w
    public void a(s sVar, String str) {
        t.a(str, sVar);
    }

    @Override // com.bytedance.bdinstall.w
    public String a(Context context, String str, boolean z, Level level) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new StringBuilder(str), z, level);
    }

    @Override // com.bytedance.bdinstall.w
    public String a(Context context, StringBuilder sb, boolean z, Level level) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (t()) {
            return this.l.a(context2, sb, (String) null, z, level);
        }
        return null;
    }

    @Override // com.bytedance.bdinstall.w
    public String a(Context context, StringBuilder sb, String str, boolean z, Level level) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (t()) {
            return this.l.a(context2, sb, str, z, level);
        }
        return null;
    }

    @Override // com.bytedance.bdinstall.w
    public void a(Context context, Map<String, String> map, boolean z, Level level) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (t()) {
            this.l.a(context2, z, (String) null, map2, level);
        }
    }

    @Override // com.bytedance.bdinstall.w
    public void a(ab abVar) {
        ab abVar2 = (ab) ZeusTransformUtils.wrapperContextForParams(abVar, ab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (t()) {
            this.l.a(abVar2);
        }
    }

    @Override // com.bytedance.bdinstall.w
    public void a(String str, String str2, Level level) {
        if (t()) {
            this.l.a(str, str2, level);
        }
    }

    @Override // com.bytedance.bdinstall.w
    public void a(String str, Level level) {
        if (t()) {
            this.l.a(str, level);
        }
    }

    @Override // com.bytedance.bdinstall.w
    public void a(boolean z, ac acVar) {
        ac acVar2 = (ac) ZeusTransformUtils.wrapperContextForParams(acVar, ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (acVar2 == null) {
            return;
        }
        this.a.a(z, new com.bytedance.bdinstall.b_.e(acVar2));
    }

    @Override // com.bytedance.bdinstall.w
    public void a(ac acVar) {
        this.a.a((ac) ZeusTransformUtils.wrapperContextForParams(acVar, ac.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.bdinstall.w
    public void a(boolean z, u uVar) {
        u uVar2 = (u) ZeusTransformUtils.wrapperContextForParams(uVar, u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (uVar2 == null) {
            return;
        }
        this.a.a(z, new com.bytedance.bdinstall.b_.d(uVar2));
    }

    @Override // com.bytedance.bdinstall.w
    public void a(u uVar) {
        this.a.a((u) ZeusTransformUtils.wrapperContextForParams(uVar, u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.bdinstall.w
    public void a(boolean z, IOaidObserver iOaidObserver) {
        IOaidObserver iOaidObserver2 = (IOaidObserver) ZeusTransformUtils.wrapperContextForParams(iOaidObserver, IOaidObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iOaidObserver2 == null) {
            return;
        }
        this.a.a(z, new com.bytedance.bdinstall.b_.f(iOaidObserver2));
    }

    @Override // com.bytedance.bdinstall.w
    public void a(IOaidObserver iOaidObserver) {
        this.a.a((IOaidObserver) ZeusTransformUtils.wrapperContextForParams(iOaidObserver, IOaidObserver.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.bdinstall.w
    public void a(y yVar) {
        this.m.a((y) ZeusTransformUtils.wrapperContextForParams(yVar, y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.bdinstall.w
    public void b(y yVar) {
        this.m.b((y) ZeusTransformUtils.wrapperContextForParams(yVar, y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.bdinstall.w
    public void a(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        hashMap.put(Api.KEY_USER_UNIQUE_ID, str);
        ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context2), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(context2, (Map<String, String>) hashMap, true, true);
    }

    @Override // com.bytedance.bdinstall.w
    public void a(Context context, JSONObject jSONObject) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        hashMap.put("custom", jSONObject);
        ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context2), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(context2, hashMap);
    }

    @Override // com.bytedance.bdinstall.w
    public void a(Context context, String str, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        HashMap hashMap = new HashMap();
        hashMap.put("app_language", str);
        hashMap.put("app_region", str2);
        ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context2), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(context2, (Map<String, String>) hashMap, true, true);
    }

    @Override // com.bytedance.bdinstall.w
    public void b(Context context, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            q.c("context is null when setUserAgent");
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("user_agent", str);
        ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context2), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(context2, (Map<String, String>) hashMap, true, false);
    }

    @Override // com.bytedance.bdinstall.w
    public void b(Context context, JSONObject jSONObject) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context2 == null) {
            q.c("context is null when setAppTrack");
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("app_track", jSONObject == null ? null : jSONObject.toString());
        ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context2), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(context2, (Map<String, String>) hashMap, true, false);
    }

    @Override // com.bytedance.bdinstall.w
    public void a(Account account) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null) {
            return;
        }
        ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(account);
    }

    @Override // com.bytedance.bdinstall.w
    public JSONObject g() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null) {
            return null;
        }
        return ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
    }

    @Override // com.bytedance.bdinstall.w
    public boolean a(JSONObject jSONObject) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null) {
            return false;
        }
        try {
            return ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(jSONObject);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.bytedance.bdinstall.w
    public void a(Map<String, String> map) {
        ah h;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || (h = h()) == null) {
            return;
        }
        String d = h.d();
        if (!TextUtils.isEmpty(d)) {
            map2.put(Api.KEY_DEVICE_ID, d);
        }
        String a = h.a();
        if (!TextUtils.isEmpty(a)) {
            map2.put(Api.KEY_INSTALL_ID, a);
        }
        String b2 = h.b();
        if (!TextUtils.isEmpty(b2)) {
            map2.put(Api.KEY_OPEN_UDID, b2);
        }
        String c2 = h.c();
        if (TextUtils.isEmpty(c2)) {
            return;
        }
        map2.put(Api.KEY_C_UDID, c2);
    }

    @Override // com.bytedance.bdinstall.w
    public ah h() {
        if (this.d != null && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            return ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
        q.c("BDInstall#getInstallInfo error, not init yet!");
        return a(s());
    }

    @Override // com.bytedance.bdinstall.w
    public String i() {
        if (this.d != null && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            return ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        }
        q.c("BDInstall#getDid error, not init yet!");
        ah a = a(s());
        if (a == null) {
            return null;
        }
        return a.d();
    }

    @Override // com.bytedance.bdinstall.w
    public void a(ah ahVar) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null) {
            return;
        }
        ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(ahVar);
    }

    @Override // com.bytedance.bdinstall.w
    public ah a(g gVar) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null) {
            return null;
        }
        return (ah) ZeusTransformUtils.preCheckCast(this.n.get(context), ah.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.bdinstall.w
    public ah a(long j) throws InterruptedException {
        Integer u = u();
        ah h = h();
        if (u == null || !(h == null || TextUtils.isEmpty(h.d()) || TextUtils.isEmpty(h.a()))) {
            return h;
        }
        this.h.a(j, u);
        return h();
    }

    @Override // com.bytedance.bdinstall.w
    public ah j() {
        Integer u = u();
        ah h = h();
        if (u == null || !(h == null || TextUtils.isEmpty(h.d()) || TextUtils.isEmpty(h.a()))) {
            return h;
        }
        this.h.a(u);
        return h();
    }

    @Override // com.bytedance.bdinstall.w
    public boolean k() {
        if (!this.i.get()) {
            this.j.set(true);
            return false;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null) {
            return false;
        }
        return ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
    }

    @Override // com.bytedance.bdinstall.w
    public com.bytedance.bdinstall.j_.d l() {
        com.bytedance.bdinstall.j_.c cVar;
        Integer u = u();
        if (u == null || (cVar = (com.bytedance.bdinstall.j_.c) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j_.e.a(com.bytedance.bdinstall.j_.c.class, String.valueOf(u)), com.bytedance.bdinstall.j_.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return null;
        }
        return cVar.c();
    }

    @Override // com.bytedance.bdinstall.w
    public boolean m() {
        com.bytedance.bdinstall.j_.c cVar;
        Integer u = u();
        if (u == null || (cVar = (com.bytedance.bdinstall.j_.c) ZeusTransformUtils.preCheckCast(com.bytedance.bdinstall.j_.e.a(com.bytedance.bdinstall.j_.c.class, String.valueOf(u)), com.bytedance.bdinstall.j_.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return false;
        }
        return cVar.a();
    }

    @Override // com.bytedance.bdinstall.w
    public boolean n() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null) {
            return false;
        }
        return ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f();
    }

    @Override // com.bytedance.bdinstall.w
    public boolean o() {
        try {
            return ZeusTransformUtils.forName("com.bytedance.bdinstall.nu.NUModeServiceImpl", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) != null;
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.bytedance.bdinstall.w
    public com.bytedance.bdinstall.e_.c p() {
        return this.f;
    }

    @Override // com.bytedance.bdinstall.w
    public void a(com.bytedance.bdinstall.e_.c cVar) {
        this.f = (com.bytedance.bdinstall.e_.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.bdinstall.e_.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.bdinstall.w
    public void a(com.bytedance.bdinstall.e_.a aVar) {
        com.bytedance.bdinstall.e_.a aVar2 = (com.bytedance.bdinstall.e_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.bdinstall.e_.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            return;
        }
        this.g = aVar2;
    }

    @Override // com.bytedance.bdinstall.w
    public com.bytedance.bdinstall.e_.a q() {
        return this.g;
    }

    @Override // com.bytedance.bdinstall.w
    public ai r() {
        return this.d;
    }

    @Override // com.bytedance.bdinstall.w
    public void b(g gVar) {
        this.e = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.bdinstall.w
    public g s() {
        return this.e;
    }

    @Override // com.bytedance.bdinstall.w
    public void b(r rVar) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null) {
            return;
        }
        ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(rVar);
    }

    @Override // com.bytedance.bdinstall.w
    public void a(Context context, r rVar, long j, am amVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        am amVar2 = (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context3 == null) {
            return;
        }
        ((com.bytedance.bdinstall.j_.b) ZeusTransformUtils.preCheckCast(this.k.c(context3), com.bytedance.bdinstall.j_.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(context2, rVar, j, amVar2);
    }

    @Override // com.bytedance.bdinstall.w
    public void a(Context context) {
        if (com.bytedance.bdinstall.l_.m.a() != null) {
            com.bytedance.bdinstall.l_.m.a().d();
        }
    }

    private Context getContext() {
        if (this.d != null && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.d.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (this.e != null && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.e.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.e.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDInstallProvider.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private Integer u() {
        if (this.d != null) {
            return Integer.valueOf(this.d.a());
        }
        if (this.e != null) {
            return Integer.valueOf(this.e.h());
        }
        return null;
    }
}
