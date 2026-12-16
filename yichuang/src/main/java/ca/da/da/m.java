package ca.da.da;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import ca.da.ca.e;
import ca.da.da.h;
import ca.da.da.n;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.wrapper.model.BroadcastPrivacyConfigWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import me.ele.lancet.base.annotations.ImplementedInterface;
import me.ele.lancet.base.annotations.Proxy;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Oaid.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class m {
    public static final String i;
    public static final String j;
    public static final List<ca.da.ca.e> k;
    public static String l;

    /* renamed from: a, reason: collision with root package name */
    public final ReentrantLock f413a;

    /* renamed from: b, reason: collision with root package name */
    public final n f414b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f415c;
    public final p d;
    public final Context e;
    public final AtomicBoolean f;
    public Map<String, String> g;
    public Long h;

    /* compiled from: Oaid.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m.this.b();
        }
    }

    static {
        String str = m.class.getSimpleName() + "#";
        i = str;
        j = str;
        k = new ArrayList();
    }

    public m(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f413a = new ReentrantLock();
        this.f = new AtomicBoolean(false);
        this.e = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        n nVar = null;
        if (ca.da.ca.ja.p.c()) {
            nVar = new r(new w());
        } else if (w.a()) {
            nVar = new w();
        } else if (q.a()) {
            nVar = new q();
        } else if (!ca.da.ca.ja.p.b().toUpperCase().contains("HUAWEI") && !ca.da.ca.ja.p.e()) {
            if ("OnePlus".equalsIgnoreCase(Build.MANUFACTURER)) {
                nVar = new r(null);
            } else {
                String str = Build.BRAND;
                if (str == null ? false : str.toLowerCase(Locale.ENGLISH).contains("meizu")) {
                    nVar = new k();
                } else if (Build.VERSION.SDK_INT > 28) {
                    boolean z = true;
                    if ("samsung".equalsIgnoreCase(Build.BRAND) || "samsung".equalsIgnoreCase(Build.MANUFACTURER)) {
                        nVar = new u();
                    } else if (ca.da.ca.ja.p.b().toUpperCase().contains("NUBIA")) {
                        nVar = new l();
                    } else {
                        String str2 = Build.FINGERPRINT;
                        if (!TextUtils.isEmpty(str2)) {
                            z = str2.contains("VIBEUI_V2");
                        } else {
                            String a2 = ca.da.ca.ja.p.a("ro.build.version.incremental");
                            if (TextUtils.isEmpty(a2) || !a2.contains("VIBEUI_V2")) {
                                z = false;
                            }
                        }
                        if (z) {
                            nVar = new j();
                        } else if (ca.da.ca.ja.p.b().toUpperCase().contains("ASUS")) {
                            nVar = new ca.da.da.a();
                        } else {
                            nVar = new e();
                        }
                    }
                } else if (!ca.da.ca.ja.p.f() && h.c(context2)) {
                    nVar = new h();
                }
            }
        } else {
            nVar = new h();
        }
        this.f414b = nVar;
        if (nVar != null) {
            this.f415c = INVOKEINTERFACE_ca_da_da_m_com_bytedance_android_openbroadcast_plugin_PrivacyHookUtils_supportOAID1(nVar, context2);
        } else {
            this.f415c = false;
        }
        this.d = new p(context2);
    }

    public static void b(ca.da.ca.e eVar) {
        ca.da.ca.e eVar2 = (ca.da.ca.e) ZeusTransformUtils.wrapperContextForParams(eVar, ca.da.ca.e.class, "com.byted.broadcast.lite");
        List<ca.da.ca.e> list = k;
        synchronized (list) {
            list.add(eVar2);
        }
        String str = l;
        if (str != null) {
            a(new e.a(str), new Object[]{eVar2});
        }
    }

    public static Object[] c() {
        Object[] array;
        List<ca.da.ca.e> list = k;
        synchronized (list) {
            array = list.size() > 0 ? list.toArray() : null;
        }
        return array;
    }

    public static void a(ca.da.ca.e eVar) {
        ca.da.ca.e eVar2 = (ca.da.ca.e) ZeusTransformUtils.wrapperContextForParams(eVar, ca.da.ca.e.class, "com.byted.broadcast.lite");
        List<ca.da.ca.e> list = k;
        synchronized (list) {
            list.remove(eVar2);
        }
    }

    public static void a(e.a aVar, Object[] objArr) {
        if (aVar == null || objArr == null) {
            return;
        }
        for (Object obj : objArr) {
            ((ca.da.ca.e) ZeusTransformUtils.preCheckCast(obj, ca.da.ca.e.class, "com.byted.broadcast.lite")).a(aVar);
        }
    }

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

    public final void b() {
        String str;
        Boolean bool;
        n.a a2;
        try {
            this.f413a.lock();
            o a3 = this.d.a();
            String str2 = "Oaid#initOaid fetch=" + a3;
            if (a3 != null) {
                l = a3.f419a;
                this.g = a3.a();
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Context context = this.e;
            n nVar = this.f414b;
            o oVar = null;
            String str3 = null;
            if (nVar == null || (a2 = nVar.a(context)) == null) {
                str = null;
                bool = null;
            } else {
                str = a2.f417a;
                bool = Boolean.valueOf(a2.f418b);
                if (ZeusTransformUtils.instanceOf(a2, h.b.class)) {
                    this.h = Long.valueOf(((h.b) ZeusTransformUtils.preCheckCast(a2, h.b.class, "com.byted.broadcast.lite")).f411c);
                }
            }
            Pair pair = new Pair(str, bool);
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            if (pair.first != null) {
                int i2 = -1;
                int i3 = 1;
                if (a3 != null) {
                    str3 = a3.f420b;
                    i2 = a3.f.intValue() + 1;
                }
                if (TextUtils.isEmpty(str3)) {
                    str3 = UUID.randomUUID().toString();
                }
                if (i2 > 0) {
                    i3 = i2;
                }
                o oVar2 = new o((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite"), str3, (Boolean) ZeusTransformUtils.preCheckCast(pair.second, Boolean.class, "com.byted.broadcast.lite"), Long.valueOf(elapsedRealtime2), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i3), this.h);
                this.d.a(oVar2);
                oVar = oVar2;
            }
            if (oVar != null) {
                l = oVar.f419a;
                this.g = oVar.a();
            }
            String str4 = "Oaid#initOaid oaidModel=" + oVar;
        } finally {
            this.f413a.unlock();
            a(new e.a(l), c());
        }
    }

    public static <K, V> void a(Map<K, V> map, K k2, V v) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (k2 == null || v == null) {
            return;
        }
        map2.put(k2, v);
    }

    public void a() {
        if (this.f.compareAndSet(false, true)) {
            a aVar = new a();
            String a2 = ca.ca.ca.ca.a.a(new StringBuilder(), j, "-query");
            if (TextUtils.isEmpty(a2)) {
                a2 = "TrackerDr";
            }
            new Thread(new g(aVar, a2), a2).start();
        }
    }

    @Proxy("b")
    @ImplementedInterface(scope = me.ele.lancet.base.b.ALL_SELF, value = {"ca.da.da.n"})
    public static boolean INVOKEINTERFACE_ca_da_da_m_com_bytedance_android_openbroadcast_plugin_PrivacyHookUtils_supportOAID1(n nVar, Context context) {
        n nVar2 = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(context2, "context");
        BroadcastPrivacyConfigWrapper privacyConfig = BroadcastPluginInitEntrance.INSTANCE.getBroadcastInitConfig().getPrivacyConfig();
        if (privacyConfig == null || privacyConfig.isCanUseOaId()) {
            Boolean valueOf = Boolean.valueOf(nVar2.b(context2));
            kotlin.jvm.internal.l.a(valueOf, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) ZeusTransformUtils.preCheckCast(valueOf, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
