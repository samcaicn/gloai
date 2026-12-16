package com.lynx.tasm;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.inputmethod.InputMethodManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import com.lynx.jsbridge.LynxModuleManager;
import com.lynx.jsbridge.NetworkingModule;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceController;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.i;
import com.lynx.tasm.provider.CanvasProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxEnv {
    private static a H;
    private static volatile LynxEnv a;
    private List<com.lynx.tasm.behavior.a> A;
    private SharedPreferences K;
    private Application b;
    private com.lynx.tasm.provider.a c;
    private com.lynx.tasm.provider.j d;
    private com.lynx.tasm.provider.k e;
    private com.lynx.tasm.behavior.b f;
    private LynxModuleManager z;
    private final AtomicBoolean g = new AtomicBoolean(false);
    private final AtomicBoolean h = new AtomicBoolean(false);
    private boolean i = false;
    private boolean j = false;
    private boolean k = true;
    private boolean l = false;
    private boolean m = true;
    private boolean n = false;
    private boolean o = false;
    private boolean p = true;
    private boolean q = false;
    private boolean r = false;
    private Boolean s = null;

    @Deprecated
    private boolean t = false;

    @Deprecated
    private boolean u = true;

    @Deprecated
    private boolean v = true;

    @Deprecated
    private boolean w = false;
    private volatile boolean x = false;
    private boolean y = false;
    private final o B = new o();
    private com.lynx.tasm.behavior.ui.a.b C = null;
    private CanvasProvider D = null;
    private InputMethodManager E = null;
    private HashMap<String, Object> F = null;
    private boolean G = true;
    private volatile boolean I = false;
    private f J = null;
    private Map<String, com.lynx.tasm.provider.g> L = new HashMap();
    private String M = null;
    private Boolean N = false;
    private String O = null;

    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a();
    }

    public native boolean nativeGetEnv(String str, boolean z);

    public native void nativeSetEnv(String str, boolean z);

    public String y() {
        return "2.4.0-rc.2.5-bugfix";
    }

    static {
        com.lynx.tasm.behavior.utils.c.a();
    }

    private LynxEnv() {
    }

    public synchronized void a(Application application, f fVar, com.lynx.tasm.provider.a aVar, com.lynx.tasm.behavior.b bVar, d dVar) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.lynx.tasm.behavior.b bVar2 = (com.lynx.tasm.behavior.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.lynx.tasm.behavior.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.g.get()) {
            LLog.d("LynxEnv", "LynxEnv is already initialized");
            return;
        }
        LLog.c("LynxEnv", "LynxEnv start init");
        this.g.set(true);
        if (TraceEvent.a() && com.lynx.a.f.booleanValue()) {
            try {
                try {
                    LLog.b("LynxEnv", "open systrace for app");
                    ZeusTransformUtils.forName("android.os.Trace", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDeclaredMethod("setAppTracingAllowed", Boolean.TYPE).invoke(null, true);
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                } catch (NoSuchMethodException e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (ClassNotFoundException e3) {
                e = e3;
                e.printStackTrace();
            } catch (InvocationTargetException e4) {
                e4.printStackTrace();
            }
        }
        com.lynx.tasm.behavior.utils.d.a();
        this.b = application2;
        c().a(application2);
        SharedPreferences sharedPreferences = application2.getSharedPreferences("lynx_env_config", 0);
        this.K = sharedPreferences;
        this.n = sharedPreferences.getBoolean("enable_debug_mode", com.lynx.a.a.booleanValue());
        this.f = bVar2;
        this.c = aVar;
        C();
        b.a(this.A);
        if (com.lynx.a.d.booleanValue()) {
            try {
                ZeusTransformUtils.forName("java.com.lynx.tasm.loader.RenderkitLoader", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getMethod("initRenderkit", Context.class, f.class, com.lynx.tasm.provider.j.class).invoke(null, this.b, fVar2, h());
            } catch (Exception e5) {
                e5.printStackTrace();
                LLog.e("LynxEnv", "Reflective call RenderkitLoader.initRenderkit failed: " + e5);
            }
        }
        c().a(NetworkingModule.NAME, NetworkingModule.class, null);
        this.F = LynxSettingsManager.inst().initSettings(application2);
        if (l()) {
            D();
        }
        a(fVar2);
        try {
            TraceController.a().a(application2);
            TraceController.a().b();
        } catch (Exception e6) {
            e6.printStackTrace();
            LLog.e("LynxEnv", "trace controller init failed");
        }
    }

    public CanvasProvider a() {
        return this.D;
    }

    public synchronized void b() {
        if (!this.g.get() && !this.I) {
            i.a a2 = i.a();
            if (a2 != null) {
                this.I = true;
                a2.a();
            } else {
                if (H != null) {
                    this.I = true;
                    H.a();
                }
            }
        }
    }

    public LynxModuleManager c() {
        if (this.z == null) {
            this.z = new LynxModuleManager(this.b);
        }
        return this.z;
    }

    public Map<String, com.lynx.tasm.provider.g> d() {
        return this.L;
    }

    public void a(f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.x) {
            return;
        }
        try {
            if (fVar2 != null) {
                fVar2.loadLibrary("quick");
                fVar2.loadLibrary("lynx");
                this.J = fVar2;
            } else {
                System.loadLibrary("quick");
                System.loadLibrary("lynx");
            }
            this.x = true;
            LLog.a();
            LLog.c("LynxEnv", "Native Lynx Library load success ");
        } catch (UnsatisfiedLinkError e) {
            if (fVar2 == null) {
                LLog.e("LynxEnv", "Native Lynx Library load from system with error message " + e.getMessage());
            } else {
                LLog.e("LynxEnv", "Native Lynx Library load from " + fVar2.getClass().getName() + " with error message " + e.getMessage());
            }
            this.x = false;
        }
    }

    public static LynxEnv e() {
        if (a == null) {
            synchronized (LynxEnv.class) {
                if (a == null) {
                    a = new LynxEnv();
                }
            }
        }
        return a;
    }

    private void C() {
        ArrayList arrayList = new ArrayList();
        this.A = arrayList;
        arrayList.addAll(new com.lynx.tasm.behavior.d().create());
        if (e().j() != null) {
            this.A.addAll(e().j().create());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized List<com.lynx.tasm.behavior.a> f() {
        return this.A;
    }

    public com.lynx.tasm.provider.a g() {
        return this.c;
    }

    public com.lynx.tasm.provider.j h() {
        return this.d;
    }

    public com.lynx.tasm.provider.k i() {
        return this.e;
    }

    public com.lynx.tasm.behavior.b j() {
        return this.f;
    }

    public void a(String str) {
        this.O = str;
    }

    public boolean k() {
        return this.g.get();
    }

    private void D() {
        try {
            Class forName = ZeusTransformUtils.forName("com.lynx.devtool.LynxDevtoolEnv", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            forName.getMethod("init", Context.class).invoke(forName.getMethod("inst", new Class[0]).invoke(null, new Object[0]), this.b);
        } catch (Exception e) {
            LLog.e("LynxEnv", "initDevtoolEnv failed: " + e.toString());
        }
    }

    public void a(String str, boolean z) {
        if (u()) {
            try {
                Class forName = ZeusTransformUtils.forName("com.lynx.devtool.LynxDevtoolEnv", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                forName.getMethod("setDevtoolEnv", String.class, Boolean.class).invoke(forName.getMethod("inst", new Class[0]).invoke(null, new Object[0]), str, Boolean.valueOf(z));
            } catch (Exception e) {
                LLog.e("LynxEnv", "setDevtoolEnv failed: " + e.toString());
            }
        }
    }

    public boolean b(String str, boolean z) {
        if (!u()) {
            return z;
        }
        try {
            Class forName = ZeusTransformUtils.forName("com.lynx.devtool.LynxDevtoolEnv", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return ((Boolean) ZeusTransformUtils.preCheckCast(forName.getMethod("getDevtoolEnv", String.class, Boolean.class).invoke(forName.getMethod("inst", new Class[0]).invoke(null, new Object[0]), str, Boolean.valueOf(z)), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
        } catch (Exception e) {
            LLog.e("LynxEnv", "getDevtoolEnv failed: " + e.toString());
            return z;
        }
    }

    public boolean l() {
        if (!this.h.get()) {
            this.h.set(true);
            try {
                ZeusTransformUtils.forName("com.lynx.devtool.LynxDevtoolEnv", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.i = true;
            } catch (Throwable unused) {
                this.i = false;
            }
        }
        return this.i;
    }

    public void a(boolean z) {
        LLog.c("LynxEnv", z ? "enable lynx debug" : "disable lynx debug");
        this.i = z;
        if (!z || this.b == null) {
            return;
        }
        D();
    }

    public boolean m() {
        SharedPreferences sharedPreferences = this.K;
        if (sharedPreferences == null) {
            LLog.e("LynxEnv", "isDevtoolEnabled() must be called after init()");
            return false;
        }
        return sharedPreferences.getBoolean("enable_devtool", this.j);
    }

    public void b(boolean z) {
        LLog.c("LynxEnv", z ? "Turn on devtool" : "Turn off devtool");
        this.j = z;
        if (z) {
            LLog.a(2);
        } else {
            LLog.a(4);
        }
        a("enable_devtool", z);
    }

    public boolean n() {
        SharedPreferences sharedPreferences = this.K;
        if (sharedPreferences == null) {
            LLog.e("LynxEnv", "isRedBoxEnabled() must be called after init()");
            return false;
        }
        return sharedPreferences.getBoolean("enable_redbox", this.k);
    }

    public void c(boolean z) {
        LLog.c("LynxEnv", z ? "Turn on redbox" : "Turn off redbox");
        this.k = z;
        a("enable_redbox", z);
    }

    public boolean o() {
        return this.o;
    }

    public void d(boolean z) {
        LLog.c("LynxEnv", z ? "Turn on PerfMonitor" : "Turn off PerfMonitor");
        this.o = z;
        a("enable_perf_monitor_debug", z);
    }

    public boolean p() {
        return this.n;
    }

    public void e(boolean z) {
        LLog.c("LynxEnv", z ? "Turn on DebugMode" : "Turn off DebugMode");
        this.n = z;
        SharedPreferences sharedPreferences = this.K;
        if (sharedPreferences == null) {
            LLog.e("LynxEnv", "enableDebugMode() must be called after init()");
        } else {
            sharedPreferences.edit().putBoolean("enable_debug_mode", z).apply();
        }
    }

    public void f(boolean z) {
        LLog.c("LynxEnv", z ? "Turn on LayoutOnly" : "Turn off LayoutOnly");
        this.p = z;
    }

    public boolean q() {
        return this.p;
    }

    public boolean r() {
        return this.q;
    }

    public Boolean s() {
        return this.s;
    }

    public void g(boolean z) {
        this.s = Boolean.valueOf(z);
    }

    @Deprecated
    public void h(boolean z) {
        this.w = z;
    }

    @Deprecated
    public void i(boolean z) {
        b(z);
    }

    @Deprecated
    public boolean t() {
        return m();
    }

    public boolean u() {
        b();
        return this.x;
    }

    public Context v() {
        return this.b;
    }

    public InputMethodManager w() {
        if (this.E == null) {
            this.E = (InputMethodManager) ZeusTransformUtils.preCheckCast(this.b.getSystemService("input_method"), InputMethodManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return this.E;
    }

    public void a(com.lynx.tasm.behavior.ui.a.b bVar) {
        this.C = (com.lynx.tasm.behavior.ui.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.lynx.tasm.behavior.ui.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public com.lynx.tasm.behavior.ui.a.b x() {
        return this.C;
    }

    public String z() {
        if (this.M == null) {
            this.M = Locale.getDefault().getLanguage() + Constants.KEY_SEPARATOR + Locale.getDefault().getCountry();
        }
        return this.M;
    }

    public o A() {
        return this.B;
    }

    public void j(boolean z) {
        this.G = z;
    }

    public void a(HashMap<String, Object> hashMap) {
        synchronized (this) {
            this.F = hashMap;
            E();
        }
    }

    public boolean B() {
        return this.G;
    }

    private void a(Map<String, Object> map) {
        this.B.a((Map<String, Object>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static void reportPiperInvoked(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("module-name", str);
        hashMap.put("method-name", str2);
        hashMap.put("url", str4);
        if (!str3.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str3);
            hashMap.put(Api.COL_PARAM, arrayList);
        }
        e().a((Map<String, Object>) hashMap);
    }

    private void E() {
        Map map;
        Object obj;
        try {
            HashMap<String, Object> hashMap = this.F;
            if (hashMap != null && (map = (Map) ZeusTransformUtils.preCheckCast(hashMap.get("lynx_common"), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null && (obj = map.get("ANDROID_DISABLE_QUICKJS_CODE_CACHE")) != null) {
                boolean z = this.r;
                boolean equals = "true".equals(obj.toString());
                this.r = equals;
                if (z != equals) {
                    nativeSetEnv("force_disable_quickjs_cache", equals);
                }
            }
            LLog.c("LynxEnv", "parseSettingsForDisableQuickJsCache success: " + this.r);
        } catch (Throwable th) {
            LLog.d("LynxEnv", "parseSettingsForDisableQuickJsCache error " + th.toString());
        }
    }
}
