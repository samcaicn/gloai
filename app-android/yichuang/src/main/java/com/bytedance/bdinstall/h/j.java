package com.bytedance.bdinstall.h;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.wrapper.model.BroadcastPrivacyConfigWrapper;
import com.bytedance.bdinstall.IOaidObserver;
import com.bytedance.bdinstall.ai;
import com.bytedance.bdinstall.h.e;
import com.bytedance.bdinstall.h.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import me.ele.lancet.base.annotations.ImplementedInterface;
import me.ele.lancet.base.annotations.Proxy;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Oaid.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class j {
    private static volatile j c;
    private final k a;
    private final o b;
    private final boolean d;
    private final Context e;
    private final AtomicBoolean f;
    private Runnable g;
    private Future<m> h;
    private m i;
    private com.bytedance.bdinstall.b.b j;
    private ai k;

    static /* synthetic */ Runnable a(j jVar, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        jVar.g = runnable2;
        return runnable2;
    }

    public static j a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (c == null) {
            synchronized (j.class) {
                if (c == null) {
                    c = new j(context2);
                }
            }
        }
        return c;
    }

    public void a(com.bytedance.bdinstall.b.b bVar) {
        this.j = bVar;
    }

    public void a(ai aiVar) {
        this.k = aiVar;
    }

    private j(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = new AtomicBoolean(false);
        Context wrapperContext = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = wrapperContext;
        k a = l.a(context2);
        this.a = a;
        if (a != null) {
            this.d = a(a, context2);
        } else {
            this.d = false;
        }
        this.b = new o(wrapperContext);
    }

    public void a() {
        if (this.f.compareAndSet(false, true)) {
            n.a();
            this.h = com.bytedance.bdinstall.t.a(new Callable<m>() { // from class: com.bytedance.bdinstall.h.j.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public m call() {
                    return j.this.g();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m g() {
        com.bytedance.bdinstall.q.a("Oaid#initOaid");
        n.b();
        try {
            com.bytedance.bdinstall.q.a("Oaid#initOaid exec");
            m a = this.b.a();
            com.bytedance.bdinstall.q.a("Oaid#initOaid fetch=" + a);
            if (a != null) {
                this.i = a;
            }
            n.c();
            m a2 = a(this.e, a);
            n.d();
            if (a2 != null) {
                this.b.a(a2);
            }
            if (a2 != null) {
                this.i = a2;
            }
            com.bytedance.bdinstall.q.a("Oaid#initOaid oaidModel=" + a2);
            return a2;
        } finally {
            n.e();
            this.g = new Runnable() { // from class: com.bytedance.bdinstall.h.j.2
                @Override // java.lang.Runnable
                public void run() {
                    if (com.bytedance.bdinstall.l.j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(j.this.e, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.this.k).getBoolean("_install_started_v2", false)) {
                        String str = j.this.i != null ? j.this.i.a : null;
                        if (j.this.j != null) {
                            j.this.j.b(new com.bytedance.bdinstall.b.a.d(new IOaidObserver.Oaid(str, j.this.d)));
                        }
                        j.a(j.this, (Runnable) null);
                    }
                }
            };
            h();
        }
    }

    private synchronized void h() {
        Runnable runnable = this.g;
        if (runnable != null) {
            runnable.run();
        }
    }

    public void b() {
        h();
    }

    public Map<String, String> a(long j) {
        com.bytedance.bdinstall.c.b b;
        Map<String, String> map = null;
        if (!this.d) {
            return null;
        }
        a();
        m mVar = this.i;
        if (mVar == null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                if (ZeusTransformUtils.instanceOf(this.a, f.class)) {
                    j += 100;
                }
                com.bytedance.bdinstall.q.b("Oaid#getOaid timeoutMills=" + j);
                m mVar2 = (m) ZeusTransformUtils.preCheckCast(this.h.get(j, TimeUnit.MILLISECONDS), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                com.bytedance.bdinstall.q.a("Oaid#getOaid  took " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                mVar = mVar2;
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    com.bytedance.bdinstall.q.a("Oaid#getOaid  took " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                }
            }
        }
        if (mVar == null) {
            mVar = this.i;
        }
        if (mVar != null) {
            map = mVar.a();
            if (this.k != null && (b = com.bytedance.bdinstall.l.e.a().b(this.k.a())) != null) {
                if (mVar.c == null || !mVar.c.booleanValue()) {
                    b.c(0);
                } else {
                    b.c(1);
                }
                b.b(!TextUtils.isEmpty(mVar.a) ? 1 : 0);
                b.a(1);
                b.a(n.k() - n.j());
            }
        }
        ai aiVar = this.k;
        if (aiVar != null) {
            com.bytedance.bdinstall.l.e.a(aiVar);
        }
        com.bytedance.bdinstall.q.b("Oaid#getOaid return apiMap=" + map);
        return map;
    }

    public String c() {
        a();
        m mVar = this.i;
        String str = mVar != null ? mVar.a : null;
        com.bytedance.bdinstall.q.b("Oaid#getOaidId sOaidId=" + str);
        return str;
    }

    public boolean d() {
        a();
        return this.d;
    }

    private m a(Context context, m mVar) {
        k.a c2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        k kVar = this.a;
        String str = null;
        if (kVar == null || (c2 = kVar.c(context2)) == null) {
            return null;
        }
        int i = -1;
        if (mVar != null) {
            str = mVar.b;
            i = (mVar.f == null ? 0 : mVar.f.intValue()) + 1;
        }
        if (TextUtils.isEmpty(str)) {
            str = UUID.randomUUID().toString();
        }
        return new m(c2.b, str, Boolean.valueOf(c2.c), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i > 0 ? i : 1), Long.valueOf(ZeusTransformUtils.instanceOf(c2, e.a.class) ? ((e.a) ZeusTransformUtils.preCheckCast(c2, e.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a : 0L));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(JSONObject jSONObject, String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <K, V> void a(Map<K, V> map, K k, V v) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (k == null || v == null) {
            return;
        }
        map2.put(k, v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(Context context, String str) {
        try {
            return ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageManager().getPackageInfo(str, RoomErrorKt.ERROR_CODE_TEEN_MODE) != null;
        } catch (Throwable unused) {
            return false;
        }
    }

    public String e() {
        k kVar = this.a;
        if (kVar == null) {
            return null;
        }
        return kVar.b();
    }

    public void f() {
        this.b.b();
    }

    @Proxy("support")
    @ImplementedInterface(scope = me.ele.lancet.base.b.ALL_SELF, value = {"com.bytedance.bdinstall.oaid.OaidApi"})
    public static boolean a(k kVar, Context context) {
        k kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(context2, "context");
        BroadcastPrivacyConfigWrapper privacyConfig = BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getPrivacyConfig();
        if (privacyConfig == null || privacyConfig.getIsCanUseOaId()) {
            Boolean valueOf = Boolean.valueOf(kVar2.b(context2));
            kotlin.jvm.internal.l.a(valueOf, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) ZeusTransformUtils.preCheckCast(valueOf, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
