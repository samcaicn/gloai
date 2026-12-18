package com.ss.avframework.livestreamv2.c_.b_;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.ss.avframework.livestreamv2.c_.b_;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.ss.avframework.livestreamv2.c_.b_.e_.b;
import com.ss.avframework.livestreamv2.c_.b_.f_.b;
import com.ss.avframework.livestreamv2.c_.j;
import com.ss.avframework.livestreamv2.sdkparams.o;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: InteractEngineImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g implements com.ss.avframework.livestreamv2.c_.b_.e_.b.a, com.ss.avframework.livestreamv2.c_.h {

    /* renamed from: d, reason: collision with root package name */
    private static AtomicInteger f667d = new AtomicInteger(0);
    protected ArrayList<com.ss.avframework.livestreamv2.c_.b> com.ss.avframework.livestreamv2.c_.b_.e_.b;
    private f c;

    /* renamed from: e, reason: collision with root package name */
    private Map<String, Integer> f668e;

    /* renamed from: f, reason: collision with root package name */
    private com.ss.avframework.livestreamv2.c_.b_.e_.b f669f;

    /* renamed from: g, reason: collision with root package name */
    private Runnable f670g;
    private com.ss.avframework.livestreamv2.c_.b_.c_.a j;
    private String k;
    private com.ss.bytertc.engine.e_.c l;
    private com.ss.avframework.livestreamv2.c_.j p;
    private j.a.InterfaceC0031a q;
    private boolean h = false;
    private final Object i = new Object();
    private JSONObject m = null;
    private String n = "";
    private String o = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(com.ss.avframework.livestreamv2.c_.b bVar) {
    }

    public g(com.ss.avframework.livestreamv2.c_.j jVar) {
        this.p = jVar;
        com.ss.avframework.livestreamv2.c_.b_.g.a.a();
        this.c = new f(this.p);
        this.q = this.p.q().bS();
        this.j = new com.ss.avframework.livestreamv2.c_.b_.c_.a(this.p, this.c);
        h();
        this.f668e = new HashMap();
        this.b = new ArrayList<>();
        i();
    }

    private void h() {
        com.ss.bytertc.engine.e_.a(new com.ss.bytertc.engine.f_.b() { // from class: com.ss.avframework.livestreamv2.c_.b_.g.1
            @Override // com.ss.bytertc.engine.f_.b
            public boolean a(String str) {
                try {
                    boolean a2 = com.ss.avframework.utils.d.a(str);
                    AVLog.e("InteractEngineImpl", "RtcNativeLibraryLoader load(" + str + "): " + a2);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("loadLibraryPath", str);
                    jSONObject.put("loadResult", a2);
                    jSONObject.put("LibraryLoaderName", com.ss.avframework.utils.d.class.getSimpleName());
                    g.this.a("live_client_monitor_log", jSONObject);
                    return a2;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    AVLog.c(6, "InteractEngineImpl", "RtcNativeLibraryLoader load(" + str + ") error", e2);
                    return false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        AVLog.f("InteractEngineImpl", "joinChannel");
        com.ss.avframework.livestreamv2.c_.b_.c_.a aVar = this.j;
        if (aVar != null) {
            aVar.b();
        }
    }

    private void i() {
        try {
            Class forName = ZeusTransformUtils.forName("com.ss.video.rtc.engine.RtcEngine", "com.byted.broadcast.lite");
            Class<?> forName2 = ZeusTransformUtils.forName("com.ss.video.rtc.engine.utils.RtcEglContextChecker", "com.byted.broadcast.lite");
            Method method = forName.getMethod("setRtcEglContextChecker", forName2);
            if (method != null) {
                method.invoke(null, Proxy.newProxyInstance(g.class.getClassLoader(), new Class[]{forName2}, new a()));
            }
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(JSONObject jSONObject) {
        this.m = jSONObject;
    }

    com.ss.avframework.livestreamv2.d b() {
        com.ss.avframework.livestreamv2.c_.j jVar = this.p;
        if (jVar != null) {
            return jVar.n();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.f_.b.a
    public void a(final String str, final JSONObject jSONObject) {
        Handler c = com.ss.avframework.livestreamv2.c_.b_.g.a.c();
        if (c != null) {
            c.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.g.2
                @Override // java.lang.Runnable
                public void run() {
                    if (g.this.q != null) {
                        g.this.q.a(str, jSONObject);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: InteractEngineImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a implements InvocationHandler {
        private a() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            boolean z = false;
            if (objArr == null) {
                objArr = new Object[0];
            }
            if (objArr.length == 0 && method.getName().equals("EglContextDestoryStart")) {
                AVLog.b("InteractEngineImpl", "invoke method: " + method.getName());
                GLThreadManager.a();
                return obj;
            }
            if (objArr.length == 0 && method.getName().equals("EglContextDestoryEnd")) {
                AVLog.b("InteractEngineImpl", "invoke method: " + method.getName());
                GLThreadManager.b();
                return obj;
            }
            if (objArr.length == 0 && method.getName().equals("hashCode")) {
                return Integer.valueOf(hashCode());
            }
            if (objArr.length != 1 || !method.getName().equals("equals") || method.getParameterTypes()[0] != Object.class) {
                return (objArr.length == 0 && method.getName().equals("toString")) ? toString() : obj;
            }
            Object obj2 = objArr[0];
            if (obj2 == null) {
                return false;
            }
            if (obj == obj2) {
                return true;
            }
            if (a(obj2, obj.getClass()) && equals(Proxy.getInvocationHandler(obj2))) {
                z = true;
            }
            return Boolean.valueOf(z);
        }

        private boolean a(Object obj, Class<?> cls) {
            return ZeusTransformUtils.instanceOf(cls, obj) || (Proxy.isProxyClass(obj.getClass()) && Arrays.equals(obj.getClass().getInterfaces(), cls.getInterfaces()));
        }
    }

    private a.k b(int i, int i2) {
        if (i == 2) {
            return a.k.MAIN;
        }
        if (i2 == 2) {
            return a.k.MAIN;
        }
        if (i2 == 3) {
            return a.k.HIGH;
        }
        return a.k.BASELINE;
    }

    boolean c() {
        int currentTimeMillis = (int) (System.currentTimeMillis() % 100);
        try {
            JSONObject jSONObject = this.m;
            if (jSONObject == null || jSONObject.isNull("byte")) {
                return false;
            }
            return this.m.getJSONObject("byte").getInt(this.f669f.g().toString()) > currentTimeMillis;
        } catch (JSONException unused) {
            return false;
        }
    }

    private void j() {
        try {
            if (this.m != null) {
                AVLog.b(5, "InteractEngineImpl", "mixOnClient Params:" + this.m.toString(), null);
                boolean c = c();
                if (this.f669f.q() != a.g.NONE) {
                    if (c) {
                        if (this.c.g().k) {
                            this.f669f.a(a.g.RTC_CLIENT_MIX);
                        } else {
                            this.f669f.a(a.g.CLIENT_MIX);
                        }
                    } else {
                        this.f669f.a(a.g.SERVER_MIX);
                    }
                }
            }
        } catch (Exception unused) {
        }
        int f2 = com.ss.bytertc.engine.e_.c.f(this.f669f.u());
        if (f2 == 0 || f2 == 1) {
            this.f669f.a(f2 == 1 ? a.g.CLIENT_MIX : a.g.SERVER_MIX);
        }
    }

    private void k() {
        com.ss.avframework.livestreamv2.c_.b_.e_.b bVar = this.f669f;
        o g2 = this.c.g();
        if (bVar == null || g2 == null) {
            return;
        }
        boolean z = bVar.f() == a.d.ANCHOR;
        if (z && bVar.q() != a.g.NONE && bVar.v()) {
            this.m = g2.f850e;
            j();
        }
        bVar.c(5);
        bVar.b(true);
        bVar.f(false);
        bVar.g(g2.f851f);
        j.a q = this.c.a().q();
        if (z) {
            a.f r = bVar.r();
            r.a(q.V(), q.W()).c(bVar.F()).b(q.ae()).a(q.X() / 1000).a(q.U() == 2 ? a.j.BYTEVC1 : a.j.H264).a(b(q.U(), q.ac())).a(q.ag()).d(q.ak()).e(q.al()).a(q.an() == 2 ? a.EnumC0030a.HE : a.EnumC0030a.LC).f(q.aD() / 1000);
            String str = this.c.b;
            if (!TextUtils.isEmpty(bVar.D())) {
                str = bVar.D();
            }
            String a2 = com.ss.avframework.livestreamv2.k_.d.a(str);
            if (!TextUtils.isEmpty(a2)) {
                r.a(a2);
                r.b(this.c.a);
            } else {
                AVLog.h("InteractEngineImpl", "Live stream url is null....");
            }
        } else if (bVar.q() != a.g.NONE) {
            AVLog.g("InteractEngineImpl", "Guest doesn't need mix stream!");
            bVar.a(a.g.NONE);
        }
        this.c.a(bVar.q());
        this.c.a(q.bX() == 1);
        AVLog.c("InteractEngineImpl", "AdmType: " + q.bX());
        AVLog.g("InteractEngineImpl", "AdmType: " + q.bX());
        bVar.a(GLThreadManager.j());
        if (bVar.a() == null) {
            bVar.a(com.ss.avframework.livestreamv2.c_.b_.g.a.b());
        }
    }

    @Override // com.ss.avframework.livestreamv2.c_.h
    public com.ss.avframework.livestreamv2.c_.b a(final com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
        c(bVar);
        this.f669f = bVar;
        k();
        final com.ss.avframework.livestreamv2.c_.b[] bVarArr = new com.ss.avframework.livestreamv2.c_.b[1];
        Handler com.ss.avframework.livestreamv2.c_.b_.e_.b = com.ss.avframework.livestreamv2.c_.b_.g.a.b();
        if (b != null) {
            com.ss.avframework.utils.h.a(com.ss.avframework.livestreamv2.c_.b_.e_.b, new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$g$cAnKLiRK9_4m8ljX4zzcWf-uGLM
                @Override // java.lang.Runnable
                public final void run() {
                    g.this.a(bVarArr, bVar);
                }
            });
        }
        return bVarArr[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.ss.avframework.livestreamv2.c_.b[] bVarArr, com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
        bVarArr[0] = b(bVar);
        e(bVarArr[0]);
        AVLog.f("InteractEngineImpl", "Create interact client(" + bVar.f() + "," + this.c.b() + " mix with textureView " + (bVar.i() == a.m.TEXTURE_VIEW) + ") " + bVarArr[0]);
    }

    private void c(com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
        if (bVar.C() != null) {
            try {
                JSONObject jSONObject = new JSONObject(bVar.u());
                jSONObject.put("rtc.ab_label", bVar.C());
                bVar.g(jSONObject.toString());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (bVar.t() && !this.p.q().y()) {
            bVar.c(false);
        }
        this.p.b(bVar.F());
    }

    private void e(com.ss.avframework.livestreamv2.c_.b bVar) {
        com.ss.avframework.livestreamv2.c_.b bVar2 = (com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite");
        if (bVar2 == null) {
            return;
        }
        bVar2.a(new com.ss.avframework.livestreamv2.c_.b_.e_.b.d() { // from class: com.ss.avframework.livestreamv2.c_.b_.g.3
            @Override // com.ss.avframework.livestreamv2.c_.b_.d
            public void a(com.ss.avframework.livestreamv2.c_.b bVar3) {
                g.this.f();
            }

            @Override // com.ss.avframework.livestreamv2.c_.b_.d
            public void com.ss.avframework.livestreamv2.c_.b_.e_.b(com.ss.avframework.livestreamv2.c_.b bVar3) {
                g.this.g();
            }

            @Override // com.ss.avframework.livestreamv2.c_.b_.d
            public void a(com.ss.avframework.livestreamv2.c_.b bVar3, boolean z, int i, int i2) {
                j.a q;
                com.ss.avframework.livestreamv2.c_.j jVar = g.this.p;
                if (jVar == null || (q = jVar.q()) == null) {
                    return;
                }
                int V = q.V();
                int W = q.W();
                int max = Math.max(V / 2, i);
                int max2 = Math.max(W / 2, i2);
                int ae = q.ae();
                if (z) {
                    g.this.p.a(V, W, ae);
                } else {
                    g.this.p.a(max, max2, ae);
                }
            }
        });
        synchronized (this.b) {
            if (this.b.isEmpty()) {
                this.k = Log.getStackTraceString(new Exception());
            } else {
                AVLog.b(6, "InteractEngineImpl", "Created more than 1 clients.\nstack 1: " + this.k + "\nstack 2: " + Log.getStackTraceString(new Exception()), null);
            }
            this.b.add(bVar2);
        }
    }

    public f d() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(com.ss.avframework.livestreamv2.c_.b bVar) {
        com.ss.avframework.livestreamv2.c_.b bVar2 = (com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite");
        synchronized (this.b) {
            ArrayList<com.ss.avframework.livestreamv2.c_.b> arrayList = this.b;
            if (arrayList == null || arrayList.isEmpty() || bVar2 == null) {
                return false;
            }
            return this.b.remove(bVar2);
        }
    }

    private void l() {
        com.ss.bytertc.engine.e_.c cVar = this.l;
        if (cVar != null) {
            cVar.d();
            this.l = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void e() {
        ArrayList<com.ss.avframework.livestreamv2.c_.b> arrayList = this.b;
        if (arrayList != null && arrayList.size() == 0 && com.ss.avframework.livestreamv2.c_.b_.g.a.b() != null && !com.ss.avframework.livestreamv2.c_.b_.g.a.b().post(new Runnable() { // from class: com.ss.avframework.livestreamv2.c_.b_.-$$Lambda$g$sfWI0Cpkc4J4xPofSv-yph6iAyI
            @Override // java.lang.Runnable
            public final void run() {
                g.this.p();
            }
        })) {
            l();
            this.l = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        l();
        this.l = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(a.g gVar) {
        com.ss.avframework.livestreamv2.c_.j a2 = this.c.a();
        if (a2 == null || gVar == this.c.b()) {
            return;
        }
        if (gVar == a.g.SERVER_MIX) {
            this.c.a(a.g.SERVER_MIX);
            a2.a("app_data", (Object) null, -1);
            a2.a("canvas", (Object) null, -1);
            a2.a("source", (Object) null, -1);
            if (this.c.g().f852g) {
                return;
            }
            a2.a();
            return;
        }
        if (gVar == a.g.CLIENT_MIX) {
            this.c.a(a.g.CLIENT_MIX);
            List<String> o = a2.o();
            if (o == null || o.isEmpty()) {
                return;
            }
            a2.a(o);
            return;
        }
        if (gVar == a.g.RTC_CLIENT_MIX) {
            this.c.a(a.g.RTC_CLIENT_MIX);
            List<String> o2 = a2.o();
            if (o2 == null || o2.isEmpty()) {
                return;
            }
            a2.a(o2);
        }
    }

    void f() {
        com.ss.avframework.livestreamv2.c_.j jVar = this.p;
        if (jVar != null) {
            jVar.a(1, 0, new Object[0]);
        }
    }

    public void a(int i, int i2) {
        com.ss.avframework.livestreamv2.c_.j a2 = this.c.a();
        if (a2 != null) {
            a2.a(i, i2);
        }
    }

    void g() {
        com.ss.avframework.livestreamv2.d b = b();
        if (b != null) {
            b.a(VideoMixer.VideoMixerDescription.b().b(2));
        }
        com.ss.avframework.livestreamv2.c_.j jVar = this.p;
        if (jVar != null) {
            jVar.a(2, 0, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void com.ss.avframework.livestreamv2.c_.b_.e_.b(com.ss.avframework.livestreamv2.c_.b bVar) {
        AVLog.f("InteractEngineImpl", "Start client： " + ((com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite")) + "");
        m();
        com.ss.avframework.livestreamv2.c_.b_.c_.a aVar = this.j;
        if (aVar != null) {
            aVar.b();
        }
    }

    private void m() {
        n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(com.ss.avframework.livestreamv2.c_.b bVar) {
        AVLog.f("InteractEngineImpl", "startInteract at client: " + ((com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite")));
        n();
    }

    private void n() {
        AVLog.f("InteractEngineImpl", "Start RtcMixStream");
        com.ss.avframework.livestreamv2.c_.j a2 = this.c.a();
        if (a2 != null) {
            AVLog.f("InteractEngineImpl", "livecore switch audio mode to MODE_VOICE_COMMUNICATION");
            a2.a(7);
            if (this.c.b() == a.g.SERVER_MIX) {
                a2.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.ss.avframework.livestreamv2.c_.b bVar, com.ss.avframework.livestreamv2.c_.b_.e_.b bVar2, Runnable runnable) {
        List<String> o;
        com.ss.avframework.livestreamv2.c_.b bVar3 = (com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite");
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        AVLog.f("InteractEngineImpl", "Stop clientFactory at client: " + bVar3);
        synchronized (this.i) {
            this.f670g = runnable2;
        }
        com.ss.avframework.livestreamv2.c_.j a2 = this.c.a();
        if (a2 != null) {
            AVLog.f("InteractEngineImpl", "livecore switch audio mode to MODE_MIC");
            a2.a(1);
            if (this.c.b() != a.g.SERVER_MIX || (o = a2.o()) == null || o.isEmpty()) {
                return;
            }
            a2.b(true);
            a2.a(a2.o());
        }
    }

    public com.ss.avframework.livestreamv2.c_.b com.ss.avframework.livestreamv2.c_.b_.e_.b(com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
        e eVar;
        String str;
        if (this.l == null) {
            com.ss.bytertc.engine.e_.c.a(bVar.x());
            com.ss.bytertc.engine.e_.c.a(bVar.j());
            d(bVar);
            com.ss.bytertc.engine.e_.c cVar = new com.ss.bytertc.engine.e_.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(bVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bVar.u(), null, bVar.b(), null);
            this.l = cVar;
            this.n = cVar.p();
        }
        if (this.l != null && !this.n.equalsIgnoreCase(com.ss.bytertc.engine.e_.c.g(bVar.u()))) {
            this.l.d();
            com.ss.bytertc.engine.e_.c.a(bVar.j());
            com.ss.bytertc.engine.e_.c cVar2 = new com.ss.bytertc.engine.e_.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(bVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bVar.u(), null, bVar.b(), null);
            this.l = cVar2;
            this.n = cVar2.p();
        }
        c cVar3 = null;
        if (this.c.c()) {
            eVar = null;
        } else {
            cVar3 = this.j.f();
            eVar = this.j.d();
        }
        com.ss.avframework.livestreamv2.c_.b_.a aVar = new com.ss.avframework.livestreamv2.c_.b_.a(this.l, bVar, this.j.e(), this.j.c(), cVar3, eVar, this.j, this);
        com.ss.bytertc.engine.e_.c cVar4 = this.l;
        if (cVar4 != null && cVar4.k() != null) {
            String str2 = this.l.k().f967f;
            this.o = str2;
            this.j.a(str2);
        }
        com.ss.avframework.livestreamv2.c_.j jVar = this.p;
        if (jVar != null) {
            jVar.a(new j.e() { // from class: com.ss.avframework.livestreamv2.c_.b_.g.4
                @Override // com.ss.avframework.livestreamv2.c_.j.e
                public void a(int i, int i2, int i3) {
                    if (i == 2 || i == 15) {
                        g.this.o();
                        return;
                    }
                    if (i != 32 || g.this.b == null || g.this.b.isEmpty()) {
                        return;
                    }
                    synchronized (g.this.b) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("fps", i2);
                            JSONObject put = new JSONObject().put("PushBase", jSONObject);
                            Iterator<com.ss.avframework.livestreamv2.c_.b> it = g.this.b.iterator();
                            while (it.hasNext()) {
                                com.ss.avframework.livestreamv2.c_.b bVar2 = (com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite");
                                if (ZeusTransformUtils.instanceOf(bVar2, com.ss.avframework.livestreamv2.c_.b_.a_.class)) {
                                    bVar2.b(put.toString());
                                }
                            }
                        } catch (Throwable unused) {
                        }
                    }
                }

                @Override // com.ss.avframework.livestreamv2.c_.j.e
                public void a(String str3, Object obj) {
                    i e2 = g.this.j.e();
                    if (e2 != null) {
                        e2.a(str3, obj);
                    }
                }

                @Override // com.ss.avframework.livestreamv2.c_.j.e
                public void a(JSONObject jSONObject, j.b bVar2) {
                    b.a aVar2 = b.a.SEI;
                    int i = AnonymousClass5.a[bVar2.ordinal()];
                    if (i == 1) {
                        aVar2 = b.a.DEFAULT_OCCUPY;
                    } else if (i == 2) {
                        aVar2 = b.a.METADATA;
                    } else if (i == 3) {
                        aVar2 = b.a.SEI;
                    } else if (i == 4) {
                        aVar2 = b.a.METADATA_SEI;
                    }
                    if (g.this.b != null) {
                        Iterator<com.ss.avframework.livestreamv2.c_.b> it = g.this.b.iterator();
                        while (it.hasNext()) {
                            ((com.ss.avframework.livestreamv2.c_.b) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.c_.b_.class, "com.byted.broadcast.lite")).a(jSONObject, aVar2);
                        }
                    }
                }
            });
            com.ss.avframework.livestreamv2.d_.e i = this.p.i();
            if (i != null && (str = this.o) != null) {
                i.a(str);
            }
        }
        AVLog.f("InteractEngineImpl", "Create Interact Client " + aVar + " with mix type " + bVar.q() + ", AudioClientFactory " + eVar + ", AudioSinkFactory " + cVar3);
        return aVar;
    }

    /* compiled from: InteractEngineImpl.java */
    /* renamed from: com.ss.avframework.livestreamv2.c_.b_.g$5, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[j.b.values().length];
            a = iArr;
            try {
                iArr[j.b.DEFAULT_OCCUPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[j.b.METADATA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[j.b.SEI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[j.b.METADATA_SEI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void d(com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rtc.aid", bVar.c());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("app_version", bVar.d());
            jSONObject2.put("app_min_version", bVar.e());
            jSONObject2.put("app_channel", bVar.l());
            jSONObject.put("rtc.common_extra_info", jSONObject2.toString());
            b.a B = bVar.B();
            if (B != null) {
                JSONArray jSONArray = new JSONArray();
                String a2 = B.a("https://rtc-sg.tiktokv.com/");
                jSONArray.put(a2);
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject3.put("event_key", "rtc_url_dispatcher");
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("target_url", "https://rtc-sg.tiktokv.com/");
                jSONObject5.put("result_url", a2);
                jSONObject4.put("config_url", jSONObject5);
                JSONArray jSONArray2 = new JSONArray();
                String a3 = B.a("https://rtcpc-access-sg.tiktokv.com/");
                String a4 = B.a("https://rtc-access-sg.tiktokv.com/");
                jSONArray2.put(a3);
                jSONArray2.put(a4);
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("target_url", "https://rtcpc-access-sg.tiktokv.com/");
                jSONObject6.put("result_url", a3);
                jSONObject4.put("access_url_rtcpc", jSONObject6);
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("target_url", "https://rtc-access-sg.tiktokv.com/");
                jSONObject7.put("result_url", a4);
                jSONObject4.put("access_url_rtc", jSONObject7);
                String str = a(B.a("https://rtc-logger-va.tiktokv.com/")) + "report";
                JSONObject jSONObject8 = new JSONObject();
                jSONObject8.put("target_url", "https://rtc-logger-va.tiktokv.com/");
                jSONObject8.put("result_url", str);
                jSONObject4.put("log_report_url", jSONObject8);
                if (!TextUtils.isEmpty(jSONArray.toString())) {
                    jSONObject.put("config_hosts", jSONArray);
                }
                if (!TextUtils.isEmpty(jSONArray2.toString())) {
                    jSONObject.put("access_hosts", jSONArray2);
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("rtc.log_sdk_websocket_url", str);
                }
                jSONObject3.put("message", jSONObject4.toString());
                a("live_client_monitor_log", jSONObject3);
            }
            com.ss.bytertc.engine.e_.c.b(jSONObject.toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.contains("http://")) {
            return str.replace("http", "wss");
        }
        return str.contains("https://") ? str.replace("https", "wss") : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        synchronized (this.i) {
            Runnable runnable = this.f670g;
            if (runnable != null) {
                runnable.run();
            }
            this.f670g = null;
        }
    }
}
