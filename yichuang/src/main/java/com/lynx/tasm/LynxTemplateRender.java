package com.lynx.tasm;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livesdkapi.degrade.IDegradeManager;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.lynx.jsbridge.LynxIntersectionObserverModule;
import com.lynx.jsbridge.LynxModuleManager;
import com.lynx.jsbridge.LynxSetModule;
import com.lynx.jsbridge.LynxUIMethodModule;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.TemplateAssembler;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.LayoutContext;
import com.lynx.tasm.behavior.PaintingContext;
import com.lynx.tasm.behavior.b_.b;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.component.DynamicComponentLoader;
import com.lynx.tasm.core.ExternalSourceLoader;
import com.lynx.tasm.h;
import com.lynx.tasm.provider.CanvasProvider;
import com.lynx.tasm.provider.a;
import com.lynx.tasm.s;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxTemplateRender {
    static boolean a = true;
    private TemplateData A;
    private ExternalSourceLoader B;
    private long C;
    private Context D;
    private com.lynx.devtoolwrapper.e E;
    private long F;
    private long G;
    private List<e> H;
    private boolean I;
    private float J;
    private com.lynx.tasm.behavior.ui.b_.b K;
    private TemplateAssembler b;
    private com.lynx.tasm.behavior.m c;
    private com.lynx.tasm.behavior.o d;
    private b e;
    private com.lynx.tasm.behavior.shadow.p f;
    private int g;
    private int h;
    private com.lynx.tasm.behavior.j i;
    private String j;
    private boolean k;
    private boolean l;
    private boolean m;
    private r n;
    private final o o;
    private com.lynx.tasm.behavior.r p;
    private l q;
    private m r;
    private LynxModuleManager s;
    private com.lynx.tasm.behavior.l t;
    private boolean u;
    private boolean v;
    private LynxView w;
    private boolean x;
    private PaintingContext y;
    private com.lynx.tasm.f_.a z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(MotionEvent motionEvent) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(MotionEvent motionEvent) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LynxTemplateRender(Context context, LynxView lynxView, m mVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.k = false;
        this.l = false;
        this.o = new o();
        this.C = -1L;
        this.I = true;
        this.J = 1.0f;
        a(context2, lynxView, mVar);
    }

    void a(Context context, LynxView lynxView, m mVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TraceEvent.a("TemplateRender.init");
        this.F = System.currentTimeMillis();
        this.D = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.w = lynxView;
        this.q = mVar.d;
        r rVar = mVar.t;
        this.n = rVar;
        this.x = rVar == r.MULTI_THREADS;
        this.r = mVar;
        this.u = LynxEnv.e().u();
        this.J = mVar.y;
        DisplayMetricsHolder.a(context2, mVar.g);
        DisplayMetrics b2 = DisplayMetricsHolder.b();
        if (mVar.w != -1 && mVar.x != -1) {
            b2.widthPixels = mVar.w;
            b2.heightPixels = mVar.x;
        }
        com.lynx.tasm.behavior.j jVar = new com.lynx.tasm.behavior.j(this, context2, b2) { // from class: com.lynx.tasm.LynxTemplateRender.1
            final /* synthetic */ LynxTemplateRender a;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<android.content.Context> r0 = android.content.Context.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    android.content.Context r4 = (android.content.Context) r4
                    r2.a = r3
                    r2.<init>(r4, r5)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.LynxTemplateRender.AnonymousClass1.<init>(com.lynx.tasm.LynxTemplateRender, android.content.Context, android.util.DisplayMetrics):void");
            }

            @Override // com.lynx.tasm.behavior.j, com.lynx.tasm.behavior.e
            public void a(Exception exc) {
                this.a.a(-3, Constants.CheckUpdateRequestError.REQUEST_FAIL_INTERCEPT, (String) null, exc, (JSONObject) null);
            }

            @Override // com.lynx.tasm.behavior.j
            public void a(Exception exc, int i, JSONObject jSONObject) {
                this.a.a(-3, i, (String) null, exc, jSONObject);
            }
        };
        this.i = jVar;
        jVar.a(com.lynx.a.b.booleanValue());
        a(context2);
        c(mVar.u, mVar.v);
        this.o.a(LynxEnv.e().A());
        this.o.a(new c());
        CanvasProvider a2 = LynxEnv.e().a();
        if (a2 != null) {
            a2.a(context2);
        }
        this.G = System.currentTimeMillis();
        this.H = new ArrayList();
        TemplateAssembler templateAssembler = this.b;
        if (templateAssembler != null) {
            templateAssembler.a(this.F, this.G);
        }
        this.c.a.a("setup_create_lynx_start", this.F, (String) null);
        this.c.a.a("setup_create_lynx_end", this.G, (String) null);
        this.c.a.a = this.n;
        TraceEvent.b("TemplateRender.init");
    }

    void a(String str, int i) {
        com.lynx.devtoolwrapper.e eVar = this.E;
        if (eVar != null) {
            eVar.a(str, i);
        }
    }

    public com.lynx.tasm.behavior.j a() {
        return this.i;
    }

    public UIGroup<UIBody.a> b() {
        return this.c.i();
    }

    public com.lynx.devtoolwrapper.e c() {
        return this.E;
    }

    public void d() {
        a(true);
    }

    public void e() {
        b(true);
    }

    public void a(int i, int i2) {
        if (i == this.i.c().widthPixels && i2 == this.i.c().heightPixels) {
            return;
        }
        this.I = true;
        this.i.a(i, i2);
        this.b.c(i, i2);
        com.lynx.devtoolwrapper.e eVar = this.E;
        if (eVar != null) {
            eVar.a(i, i2, this.i.c().density);
        }
    }

    public void a(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (eVar2 != null) {
            this.H.add(eVar2);
        }
    }

    public void b(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (eVar2 != null) {
            this.H.remove(eVar2);
        }
    }

    public void a(n nVar) {
        if (nVar == null) {
            return;
        }
        this.o.a(nVar);
    }

    public void b(n nVar) {
        o oVar;
        if (nVar == null || (oVar = this.o) == null) {
            return;
        }
        oVar.b(nVar);
    }

    public void a(s.a aVar) {
        this.c.a.a(aVar);
    }

    public HashMap<String, Object> f() {
        return this.c.a.b();
    }

    public void a(com.lynx.tasm.behavior.f fVar) {
        this.i.a((com.lynx.tasm.behavior.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.lynx.tasm.behavior.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void b(com.lynx.tasm.behavior.f fVar) {
        this.i.b((com.lynx.tasm.behavior.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.lynx.tasm.behavior.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private void x() {
        if (this.l) {
            return;
        }
        if (this.k) {
            this.m = false;
            if (this.w != null && !com.lynx.a.d.booleanValue()) {
                if (com.lynx.tasm.utils.k.a()) {
                    this.w.removeAllViews();
                } else {
                    com.lynx.tasm.utils.k.a(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.2
                        @Override // java.lang.Runnable
                        public void run() {
                            LynxTemplateRender.this.w.removeAllViews();
                        }
                    });
                }
            }
            PaintingContext paintingContext = this.y;
            if (paintingContext != null) {
                paintingContext.a();
            }
            com.lynx.devtoolwrapper.e eVar = this.E;
            if (eVar != null) {
                eVar.g();
            }
            TemplateAssembler templateAssembler = this.b;
            if (templateAssembler != null) {
                templateAssembler.g();
                this.b = null;
            }
            TemplateData templateData = this.A;
            if (templateData != null) {
                this.A = templateData.e();
            }
            int i = this.g;
            int i2 = this.h;
            this.g = 0;
            this.h = 0;
            if (!com.lynx.a.d.booleanValue()) {
                this.c.j();
            }
            com.lynx.tasm.behavior.j jVar = this.i;
            if (jVar != null) {
                jVar.x();
            }
            y();
            c(i, i2);
            this.c.a.a("setup_create_lynx_start", this.F, (String) null);
            this.c.a.a("setup_create_lynx_end", this.G, (String) null);
            this.c.a.a = this.n;
            return;
        }
        this.k = true;
    }

    public String g() {
        TemplateAssembler templateAssembler = this.b;
        return templateAssembler == null ? "" : templateAssembler.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h h() {
        TemplateAssembler templateAssembler = this.b;
        if (templateAssembler == null) {
            return new h.a().a();
        }
        return templateAssembler.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.lynx.tasm.behavior.ui.b_.b i() {
        return this.K;
    }

    public void j() {
        this.c.a();
    }

    public void k() {
        this.c.b();
    }

    public LynxGetUIResult a(String str, String str2, boolean z, boolean z2) {
        TemplateAssembler templateAssembler = this.b;
        if (templateAssembler == null) {
            return null;
        }
        return templateAssembler.a(str, str2, z, z2);
    }

    private void y() {
        com.lynx.tasm.behavior.c_.a_.a aVar;
        com.lynx.tasm.behavior.shadow.f fVar;
        if (z()) {
            if (this.n == r.MULTI_THREADS) {
                aVar = new com.lynx.tasm.behavior.c_.a_.b(this.c);
            } else {
                aVar = new com.lynx.tasm.behavior.c_.a_.a(this.c, this.r.m);
            }
            if (this.n == r.ALL_ON_UI) {
                com.lynx.tasm.behavior.shadow.p pVar = new com.lynx.tasm.behavior.shadow.p(this.w);
                this.f = pVar;
                fVar = pVar;
            } else if (Build.VERSION.SDK_INT >= 16) {
                fVar = new com.lynx.tasm.behavior.shadow.c();
            } else {
                fVar = new com.lynx.tasm.behavior.shadow.d();
            }
            com.lynx.tasm.behavior.shadow.f fVar2 = fVar;
            this.e = new b(this, null);
            if (!com.lynx.a.d.booleanValue()) {
                this.y = new PaintingContext(this.c, aVar);
                com.lynx.tasm.behavior.o oVar = new com.lynx.tasm.behavior.o(this.i, this.r.b, this.y, fVar2, this.e);
                this.d = oVar;
                this.i.a(oVar);
                TemplateAssembler templateAssembler = new TemplateAssembler(this.y, this.d, new DynamicComponentLoader(this.r.h, this), this.q, this.n, this.r.e, this.r.k, this.r.l, this.r.p, this.r.q, this.r.r);
                this.b = templateAssembler;
                this.c.a(templateAssembler);
            } else {
                try {
                    this.b = new TemplateAssembler(this.w.getNativePaintingContextPtr(), this.i, (LayoutContext) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("com.lynx.tasm.behavior.LayoutContextRenderkit", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getConstructor(com.lynx.tasm.base.f.class).newInstance(this.e), LayoutContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new DynamicComponentLoader(this.r.h, this), this.q, this.n, this.r.e, this.r.k, this.r.q, this.r.r);
                } catch (Exception e) {
                    throw new RuntimeException("Fatal: find LayoutContextRenderkit error: " + e);
                }
            }
            this.i.a(new com.lynx.tasm.c(this.b));
            this.i.a(this.w);
            this.i.a(new g(this.b));
            com.lynx.devtoolwrapper.e eVar = this.E;
            if (eVar != null) {
                eVar.b(this.b.a());
            }
            com.lynx.tasm.provider.b bVar = new com.lynx.tasm.provider.b();
            Iterator<Map.Entry<String, com.lynx.tasm.provider.g>> it = LynxEnv.e().d().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                bVar.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.lynx.tasm.provider.g) ZeusTransformUtils.preCheckCast(entry.getValue(), com.lynx.tasm.provider.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            Iterator<Map.Entry<String, com.lynx.tasm.provider.g>> it2 = this.r.i.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                bVar.a((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.lynx.tasm.provider.g) ZeusTransformUtils.preCheckCast(entry2.getValue(), com.lynx.tasm.provider.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            this.i.a(bVar);
            this.b.a(this.i);
            LynxModuleManager lynxModuleManager = new LynxModuleManager(this.i);
            this.s = lynxModuleManager;
            lynxModuleManager.a(this.r.c);
            this.s.a(LynxIntersectionObserverModule.NAME, LynxIntersectionObserverModule.class, null);
            this.s.a(LynxUIMethodModule.NAME, LynxUIMethodModule.class, null);
            this.s.a(LynxSetModule.NAME, LynxSetModule.class, null);
            this.B = new ExternalSourceLoader((com.lynx.tasm.provider.g) ZeusTransformUtils.preCheckCast(this.r.i.get("EXTERNAL_JS_SOURCE"), com.lynx.tasm.provider.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.lynx.tasm.provider.g) ZeusTransformUtils.preCheckCast(this.r.i.get("DYNAMIC_COMPONENT"), com.lynx.tasm.provider.g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.r.h, this);
            if (this.K != null && B() && this.K.a() != null) {
                this.b.c(true);
                this.K.a(this, this.r.d, this.r.b);
            }
            this.b.a(this.s, this.B, this.r.s, this.r.f, this.r.o);
            com.lynx.devtoolwrapper.e eVar2 = this.E;
            if (eVar2 != null) {
                eVar2.a(this.s);
            }
            this.i.a(this.b.c());
            this.B.a(this.b.c());
            com.lynx.tasm.behavior.l lVar = new com.lynx.tasm.behavior.l(this.i, this.b.c());
            this.t = lVar;
            this.i.a(lVar);
            this.i.j().a(this.t);
            com.lynx.tasm.f_.a aVar2 = this.z;
            if (aVar2 != null) {
                this.b.a(aVar2);
            }
            TemplateData templateData = this.A;
            if (templateData != null) {
                this.b.a(templateData);
            }
            float f = this.J;
            if (f != 1.0f) {
                this.b.a(f);
            }
            if (this.E == null || this.i == null || !this.r.p) {
                return;
            }
            this.E.a(this.i.m().longValue());
        }
    }

    private void a(Context context) {
        this.k = false;
        this.m = false;
        this.l = false;
        this.i.a((com.lynx.tasm.behavior.f) this.o);
        this.i.a((n) this.o);
        if (B()) {
            com.lynx.tasm.behavior.ui.b_.b bVar = new com.lynx.tasm.behavior.ui.b_.b();
            this.K = bVar;
            this.i.a(bVar);
        }
        com.lynx.tasm.behavior.m mVar = new com.lynx.tasm.behavior.m(this.i, this.r.b, this.w);
        this.c = mVar;
        this.i.a(mVar);
        com.lynx.tasm.behavior.r rVar = new com.lynx.tasm.behavior.r(this.c);
        this.p = rVar;
        this.i.a(rVar);
        com.lynx.devtoolwrapper.e eVar = new com.lynx.devtoolwrapper.e(this.w, this);
        this.E = eVar;
        boolean A = A();
        l lVar = this.q;
        eVar.a(A, lVar != null ? lVar.b() : l.b);
        y();
    }

    public void a(String str, TemplateData templateData) {
        a(str, new a(str, templateData));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2) {
        a(str, new a(str, str2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, Map<String, Object> map) {
        a(str, new a(this, str, (Map<String, Object>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.lynx.jsbridge.b a(String str) {
        com.lynx.tasm.behavior.j jVar = this.i;
        if (jVar != null) {
            return jVar.a(str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, JavaOnlyArray javaOnlyArray) {
        com.lynx.tasm.behavior.j jVar;
        if (z() && (jVar = this.i) != null) {
            jVar.a(str, javaOnlyArray);
            return;
        }
        LLog.e("LynxTemplateRender", "sendGlobalEvent error, can't get GlobalEventEmitter in " + toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, List<Object> list) {
        TemplateAssembler templateAssembler;
        List<Object> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (z() && (templateAssembler = this.b) != null) {
            templateAssembler.a(str, list2);
            return;
        }
        LLog.e("LynxTemplateRender", "sendGlobalEventToLepus error, Env not prepared or mTemplateAssembler is null in " + toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str, List<Object> list) {
        TemplateAssembler templateAssembler;
        List<Object> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (z() && (templateAssembler = this.b) != null) {
            templateAssembler.b(str, list2);
            return;
        }
        LLog.e("LynxTemplateRender", "triggerEventBus error, Env not prepared or mTemplateAssembler is null in " + toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(TemplateData templateData) {
        TraceEvent.a("TemplateRender.setGlobalProps");
        if (z() && this.b != null && templateData != null) {
            if (this.A == null) {
                this.A = TemplateData.a(new HashMap());
            }
            this.A.a(templateData);
            this.b.a(this.A);
        }
        TraceEvent.b("TemplateRender.setGlobalProps");
    }

    private void a(String str, a aVar) {
        if (!z()) {
            a(100, "LynxEnv has not been prepared successfully!");
            return;
        }
        f(h(str)[0]);
        if (this.r.a == null || TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("LynxTemplateRender template url is null or TemplateProvider is not init");
        }
        g(this.j);
        this.c.a.a(System.currentTimeMillis());
        this.r.a.loadTemplate(this.j, aVar);
    }

    private boolean z() {
        return this.u;
    }

    private boolean A() {
        l lVar = this.q;
        return (lVar == null || !lVar.d() || this.q.e()) ? false : true;
    }

    private boolean B() {
        l lVar = this.q;
        return lVar != null && (lVar.d() || this.q.e());
    }

    public void a(byte[] bArr, TemplateData templateData, String str) {
        com.lynx.devtoolwrapper.e eVar = this.E;
        if (eVar != null) {
            eVar.a(bArr, templateData, str);
        }
        f(str);
        a(bArr, templateData);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(byte[] bArr, Map<String, Object> map, String str) {
        TemplateData a2 = TemplateData.a((Map<String, Object>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        com.lynx.devtoolwrapper.e eVar = this.E;
        if (eVar != null) {
            eVar.a(bArr, a2, str);
        }
        f(str);
        a(bArr, a2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(byte[] bArr, String str, String str2) {
        TemplateData a2 = TemplateData.a(str);
        com.lynx.devtoolwrapper.e eVar = this.E;
        if (eVar != null) {
            eVar.a(bArr, a2, str2);
        }
        f(str2);
        a(bArr, a2);
    }

    private void f(String str) {
        this.j = str;
        LynxEnv.e().a(this.j);
        com.lynx.tasm.behavior.j jVar = this.i;
        if (jVar != null) {
            jVar.e(this.j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(byte[] bArr, Map<String, Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((!this.x || this.k) && !com.lynx.tasm.utils.k.a()) {
            com.lynx.tasm.utils.k.a(new Runnable(this, bArr, map2) { // from class: com.lynx.tasm.LynxTemplateRender.3
                final /* synthetic */ byte[] a;
                final /* synthetic */ Map b;
                final /* synthetic */ LynxTemplateRender c;

                {
                    Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.c = this;
                    this.b = map3;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.c.a(this.a, this.b);
                }
            });
            return;
        }
        if (!z()) {
            a(100, "LynxEnv has not been prepared successfully!");
            return;
        }
        this.v = true;
        PaintingContext paintingContext = this.y;
        if (paintingContext != null) {
            paintingContext.b();
        }
        x();
        TemplateAssembler templateAssembler = this.b;
        if (templateAssembler != null) {
            templateAssembler.a(this.o);
            g(this.j);
            this.b.a(bArr, map2, l(), new d(this.b));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(final byte[] bArr, final TemplateData templateData) {
        if ((!this.x || this.k) && !com.lynx.tasm.utils.k.a()) {
            com.lynx.tasm.utils.k.a(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.4
                @Override // java.lang.Runnable
                public void run() {
                    LynxTemplateRender.this.a(bArr, templateData);
                }
            });
            return;
        }
        if (!z()) {
            a(100, "LynxEnv has not been prepared successfully!");
            return;
        }
        this.v = true;
        PaintingContext paintingContext = this.y;
        if (paintingContext != null) {
            paintingContext.b();
        }
        x();
        TemplateAssembler templateAssembler = this.b;
        if (templateAssembler != null) {
            templateAssembler.a(this.o);
            g(this.j);
            this.b.a(bArr, templateData, l(), new d(this.b));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final byte[] bArr, final String str) {
        if ((!this.x || this.k) && !com.lynx.tasm.utils.k.a()) {
            com.lynx.tasm.utils.k.a(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.5
                @Override // java.lang.Runnable
                public void run() {
                    LynxTemplateRender.this.a(bArr, str);
                }
            });
            return;
        }
        if (!z()) {
            a(100, "LynxEnv has not been prepared successfully!");
            return;
        }
        this.v = true;
        PaintingContext paintingContext = this.y;
        if (paintingContext != null) {
            paintingContext.b();
        }
        x();
        TemplateAssembler templateAssembler = this.b;
        if (templateAssembler != null) {
            templateAssembler.a(this.o);
            g(this.j);
            this.b.a(bArr, str, l(), new d(this.b));
        }
    }

    public void a(String str, byte[] bArr, int i) {
        TemplateAssembler templateAssembler = this.b;
        if (templateAssembler != null) {
            templateAssembler.a(str, bArr, i);
        }
    }

    public String l() {
        String str = this.j;
        return str == null ? "" : str;
    }

    private void C() {
        this.v = true;
        PaintingContext paintingContext = this.y;
        if (paintingContext != null) {
            paintingContext.b();
        }
        D();
    }

    public void a(com.lynx.tasm.f_.a aVar) {
        if (aVar == null) {
            return;
        }
        com.lynx.tasm.f_.a aVar2 = this.z;
        if (aVar2 == null) {
            this.z = aVar;
        } else {
            aVar2.a(aVar);
        }
        if (!z() || this.b == null) {
            return;
        }
        C();
        this.b.a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ByteBuffer byteBuffer) {
        if (!z() || this.b == null) {
            return;
        }
        C();
        this.b.a(byteBuffer);
    }

    public com.lynx.tasm.f_.a m() {
        return this.z;
    }

    private void D() {
        if (this.w != null && this.r.e && o() == r.PART_ON_LAYOUT) {
            this.w.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str, String str2) {
        TemplateData a2 = TemplateData.a(str);
        a2.b(str2);
        a2.f();
        b(a2);
    }

    private boolean e(TemplateData templateData) {
        if (!z() || this.b == null) {
            return false;
        }
        if (templateData == null) {
            LLog.e("LynxTemplateRender", "updateData with null TemplateData");
            return false;
        }
        templateData.b();
        if (templateData.a() == 0) {
            LLog.e("LynxTemplateRender", "updateData with TemplateData after flush is nullptr");
            return false;
        }
        com.lynx.devtoolwrapper.e eVar = this.E;
        if (eVar != null) {
            eVar.a(templateData);
        }
        this.v = true;
        PaintingContext paintingContext = this.y;
        if (paintingContext != null) {
            paintingContext.b();
        }
        D();
        return true;
    }

    public void b(TemplateData templateData) {
        if (e(templateData)) {
            this.b.b(templateData);
        }
    }

    public void c(TemplateData templateData) {
        if (e(templateData)) {
            this.b.c(templateData);
        }
    }

    public void d(TemplateData templateData) {
        if (e(templateData)) {
            this.b.d(templateData);
        }
    }

    public void a(k kVar) {
        TemplateAssembler templateAssembler;
        k kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!z() || (templateAssembler = this.b) == null) {
            kVar2.a("LynxView Not Initialized Yet");
        } else {
            templateAssembler.a(kVar2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updateData(Map<String, Object> map, String str) {
        TemplateData a2 = TemplateData.a((Map<String, Object>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        a2.b(str);
        a2.f();
        b(a2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int i, int i2) {
        int g;
        int h;
        TemplateAssembler templateAssembler;
        long currentTimeMillis = this.C == -1 ? System.currentTimeMillis() : 0L;
        TraceEvent.a(1L, "Platform.onMeasure");
        if (this.r.n) {
            v();
        }
        c(i, i2);
        if (this.n == r.PART_ON_LAYOUT && (templateAssembler = this.b) != null && this.v) {
            templateAssembler.h();
            this.v = false;
        }
        com.lynx.tasm.behavior.shadow.p pVar = this.f;
        if (pVar != null) {
            pVar.a();
        }
        this.c.e();
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            g = this.c.g();
        } else {
            g = View.MeasureSpec.getSize(i);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            h = this.c.h();
        } else {
            h = View.MeasureSpec.getSize(i2);
        }
        this.w.innerSetMeasuredDimension(g, h);
        TraceEvent.b(1L, "Platform.onMeasure");
        if (this.C == -1) {
            this.C = System.currentTimeMillis() - currentTimeMillis;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z, int i, int i2, int i3, int i4) {
        TraceEvent.a(1L, "Platform.onLayout");
        this.c.f();
        TraceEvent.b(1L, "Platform.onLayout");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(int i, int i2) {
        if (!z() || this.b == null) {
            return;
        }
        if (this.g == i && this.h == i2 && !this.I) {
            return;
        }
        if (this.I) {
            this.I = false;
        }
        int b2 = com.lynx.tasm.behavior.shadow.i.b(i);
        int size = View.MeasureSpec.getSize(i);
        int b3 = com.lynx.tasm.behavior.shadow.i.b(i2);
        this.b.a(size, b2, View.MeasureSpec.getSize(i2), b3);
        this.g = i;
        this.h = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(float f) {
        TemplateAssembler templateAssembler;
        if (!z() || (templateAssembler = this.b) == null) {
            return;
        }
        templateAssembler.b(f);
    }

    public void n() {
        E();
        TraceEvent.a("Client.onReportComponentInfo");
        this.o.a(this.c.k());
        TraceEvent.b("Client.onReportComponentInfo");
        this.c.d();
        this.d = null;
        if (this.i.r() != null) {
            this.i.r().a();
        }
        this.i = null;
        com.lynx.tasm.behavior.ui.b_.b bVar = this.K;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        E();
    }

    private void E() {
        LynxModuleManager lynxModuleManager = this.s;
        if (lynxModuleManager != null) {
            lynxModuleManager.a();
        }
        LLog.c("LynxTemplateRender", "destroyNative url " + l() + " in " + toString());
        com.lynx.devtoolwrapper.e eVar = this.E;
        if (eVar != null) {
            eVar.a();
            this.E = null;
        }
        TemplateAssembler templateAssembler = this.b;
        if (templateAssembler != null) {
            templateAssembler.g();
            this.b = null;
        }
        this.l = true;
    }

    public final r o() {
        return this.n;
    }

    private void g(String str) {
        LLog.c("LynxTemplateRender", "dispatchOnPageStart url " + str + " in " + toString());
        if (this.m || this.o == null) {
            return;
        }
        this.m = true;
        TraceEvent.a(1L, "StartLoad", "#4caf50");
        TraceEvent.a("Client.onPageStart");
        this.o.a(str);
        TraceEvent.b("Client.onPageStart");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        LLog.c("LynxTemplateRender", "dispatchLoadSuccess templateSize in " + toString());
        if (this.o == null) {
            return;
        }
        TraceEvent.a("Client.onLoadSuccess");
        this.o.a();
        TraceEvent.b("Client.onLoadSuccess");
        TraceEvent.a("Client.onReportLynxConfigInfo");
        this.o.a(h());
        TraceEvent.b("Client.onReportLynxConfigInfo");
    }

    public void a(int i, String str) {
        a(-3, i, str, (Throwable) null, (JSONObject) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, String str) {
        a(-1, i, str, (Throwable) null, (JSONObject) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, String str, Throwable th, JSONObject jSONObject) {
        boolean isEmpty = TextUtils.isEmpty(str);
        String str2 = PlayerMonitorEvent.LEVEL_ERROR;
        if (isEmpty) {
            if (th != null) {
                str = Log.getStackTraceString(th);
                if (str.length() > 900) {
                    str = str.substring(0, IDegradeManager.BUSINESS_OTHER_COMMON);
                }
                str2 = "throwable";
            } else {
                str = "Unknown error";
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("url", this.j);
            jSONObject2.put(str2, str);
            TemplateAssembler templateAssembler = this.b;
            if (templateAssembler != null) {
                jSONObject2.put("card_version", templateAssembler.d());
            }
            jSONObject2.put(HotsoonAd.AdType.TYPE_SDK, LynxEnv.e().y());
            if (jSONObject != null) {
                jSONObject2.put("user_define_info", jSONObject);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        a(i, new j(jSONObject2, i2));
        LLog.e("LynxTemplateRender", "LynxTemplateRender " + toString() + ": onErrorOccurred type " + i + ",errCode:" + i2 + ",detail:" + jSONObject2.toString());
        a(str, i2);
    }

    private void a(int i, j jVar) {
        TraceEvent.a("TemplateRender.dispatchError");
        int a2 = jVar.a();
        if (a2 == 100 || a2 == 103) {
            this.o.b(jVar.b());
        } else {
            this.o.d(jVar.b());
        }
        this.o.a(jVar);
        if (a2 == 201) {
            this.o.c(jVar);
        } else if (i == -1) {
            this.o.d(jVar);
        } else {
            this.o.b(jVar);
        }
        TraceEvent.b("TemplateRender.dispatchError");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a implements a.a {
        private TemplateData b;
        private String c;
        private String d;
        private Map<String, Object> e;

        public a(String str, String str2) {
            this.c = str2;
            this.d = str;
        }

        public a(String str, TemplateData templateData) {
            this.b = templateData;
            this.d = str;
        }

        public a(LynxTemplateRender lynxTemplateRender, String str, Map<String, Object> map) {
            Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            LynxTemplateRender.this = lynxTemplateRender;
            this.e = map2;
            this.d = str;
        }

        public void a(byte[] bArr) {
            b("onSuccess");
            if (bArr != null && bArr.length != 0) {
                String[] h = LynxTemplateRender.this.h(this.d);
                if (LynxTemplateRender.this.E != null) {
                    LynxTemplateRender.this.E.a(h[0], h[1], this.b, this.e, this.c);
                }
                LynxTemplateRender.this.c.a.b(System.currentTimeMillis());
                TemplateData templateData = this.b;
                if (templateData != null) {
                    LynxTemplateRender.this.a(bArr, templateData);
                    return;
                }
                Map<String, Object> map = this.e;
                if (map != null) {
                    LynxTemplateRender.this.a(bArr, map);
                    return;
                }
                LynxTemplateRender lynxTemplateRender = LynxTemplateRender.this;
                String str = this.c;
                if (str == null) {
                    str = "";
                }
                lynxTemplateRender.a(bArr, str);
                return;
            }
            a("Source is null!");
        }

        public void a(String str) {
            b("onFailed");
            LynxTemplateRender.this.a(RoomErrorKt.ERROR_CODE_NETWORK, str);
        }

        private void b(String str) {
            if (Thread.currentThread().equals(Looper.getMainLooper().getThread())) {
                return;
            }
            throw new IllegalThreadStateException("Callback " + str + "must be fired on main thread.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b implements com.lynx.tasm.base.f {
        private b() {
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        /* synthetic */ b(LynxTemplateRender lynxTemplateRender, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.lynx.tasm.base.f
        public void a() {
            LLog.c("LynxTemplateRender", "onFirstScreen");
            LynxTemplateRender.this.c.c();
            try {
                com.lynx.tasm.utils.k.a(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (LynxTemplateRender.this.b != null) {
                            LynxTemplateRender.this.b.i();
                        }
                        if (LynxTemplateRender.this.o != null) {
                            TraceEvent.a("Client.onFirstScreen");
                            LynxTemplateRender.this.o.b();
                            TraceEvent.b("Client.onFirstScreen");
                        }
                    }
                });
                if (LynxTemplateRender.this.E != null) {
                    LynxTemplateRender.this.E.h();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.lynx.tasm.base.f
        public void b() {
            try {
                LLog.c("LynxTemplateRender", "onPageUpdate");
                com.lynx.tasm.utils.k.a(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.b.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (LynxTemplateRender.this.o != null) {
                            TraceEvent.a("Client.onPageUpdate");
                            LynxTemplateRender.this.o.d();
                            TraceEvent.b("Client.onPageUpdate");
                        }
                    }
                });
                if (LynxTemplateRender.this.E != null) {
                    LynxTemplateRender.this.E.i();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.lynx.tasm.base.f
        public void c() {
            try {
                com.lynx.tasm.utils.k.a(new Runnable() { // from class: com.lynx.tasm.LynxTemplateRender.b.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (LynxTemplateRender.this.o != null) {
                            TraceEvent.a("Client.onUpdateDataWithoutChange");
                            LynxTemplateRender.this.o.e();
                            TraceEvent.b("Client.onUpdateDataWithoutChange");
                        }
                    }
                });
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(MotionEvent motionEvent) {
        return this.p.a(motionEvent, (UIGroup) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p() {
        return this.p.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q() {
        UIBody i;
        LLog.c("LynxTemplateRender", "lynxview onAttachedToWindow " + toString());
        TraceEvent.a(1L, "onAttachedToWindow", "#e6ee9c");
        a(false);
        com.lynx.tasm.behavior.m mVar = this.c;
        if (mVar == null || (i = mVar.i()) == null) {
            return;
        }
        i.onAttach();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        UIBody i;
        LLog.c("LynxTemplateRender", "lynxview onDetachedFromWindow " + toString());
        TraceEvent.a(1L, "onDetachedFromWindow", "#fff59d");
        TraceEvent.a("Client.onReportComponentInfo");
        this.o.a(this.c.k());
        TraceEvent.b("Client.onReportComponentInfo");
        com.lynx.tasm.behavior.m mVar = this.c;
        if (mVar != null && (i = mVar.i()) != null) {
            i.onDetach();
        }
        b(false);
    }

    private void a(boolean z) {
        com.lynx.devtoolwrapper.e eVar = this.E;
        if (eVar != null) {
            eVar.b();
        }
        TemplateAssembler templateAssembler = this.b;
        if (templateAssembler != null) {
            templateAssembler.a(z);
        }
        Iterator<e> it = this.H.iterator();
        while (it.hasNext()) {
            ((e) ZeusTransformUtils.preCheckCast(it.next(), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
    }

    private void b(boolean z) {
        com.lynx.devtoolwrapper.e eVar = this.E;
        if (eVar != null) {
            eVar.c();
        }
        TemplateAssembler templateAssembler = this.b;
        if (templateAssembler != null) {
            templateAssembler.b(z);
        }
        Iterator<e> it = this.H.iterator();
        while (it.hasNext()) {
            ((e) ZeusTransformUtils.preCheckCast(it.next(), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String[] h(String str) {
        ArrayList arrayList = new ArrayList();
        String[] split = str.split("=|&");
        String str2 = "";
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 < split.length) {
                if (split[i].equalsIgnoreCase("compile_path") || split[i].equalsIgnoreCase("compilePath")) {
                    str = split[i2];
                } else if (split[i].equalsIgnoreCase("post_url") || split[i].equalsIgnoreCase("postUrl")) {
                    str2 = split[i2];
                }
                i += 2;
            } else {
                arrayList.add(str);
                arrayList.add(str2);
                return (String[]) arrayList.toArray(new String[arrayList.size()]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View b(String str) {
        LynxBaseUI c2 = c(str);
        if (ZeusTransformUtils.instanceOf(c2, LynxUI.class)) {
            return ((LynxUI) ZeusTransformUtils.preCheckCast(c2, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
        }
        return null;
    }

    public LynxBaseUI c(String str) {
        return this.c.a(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View d(String str) {
        LynxBaseUI e = e(str);
        if (ZeusTransformUtils.instanceOf(e, LynxUI.class)) {
            return ((LynxUI) ZeusTransformUtils.preCheckCast(e, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
        }
        return null;
    }

    public LynxBaseUI e(String str) {
        return this.c.b(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long s() {
        return this.C;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class d implements TemplateAssembler.a {
        private TemplateAssembler b;

        public d(TemplateAssembler templateAssembler) {
            this.b = templateAssembler;
        }

        @Override // com.lynx.tasm.TemplateAssembler.a
        public void a() {
            com.lynx.tasm.behavior.b_.b.b().a(LynxTemplateRender.this.w, (b.InterfaceC0154b) null);
            if (LynxTemplateRender.this.o != null) {
                LynxTemplateRender.this.b(this.b.f());
            }
            if (LynxTemplateRender.this.E != null) {
                LynxTemplateRender.this.E.d();
            }
        }

        @Override // com.lynx.tasm.TemplateAssembler.a
        public void b() {
            if (LynxTemplateRender.this.o != null) {
                TraceEvent.a("Client.onRuntimeReady");
                LynxTemplateRender.this.o.c();
                TraceEvent.b("Client.onRuntimeReady");
            }
        }

        @Override // com.lynx.tasm.TemplateAssembler.a
        public void c() {
            if (LynxTemplateRender.this.o != null) {
                TraceEvent.a("Client.onDataUpdated");
                LynxTemplateRender.this.o.f();
                TraceEvent.b("Client.onDataUpdated");
            }
        }

        @Override // com.lynx.tasm.TemplateAssembler.a
        public void a(LynxPerfMetric lynxPerfMetric) {
            lynxPerfMetric.setInitTiming(LynxTemplateRender.this.F, LynxTemplateRender.this.G);
            lynxPerfMetric.setIsColdBoot(LynxTemplateRender.a);
            if (LynxTemplateRender.this.w != null && LynxTemplateRender.this.w.getLynxUIRoot() != null && LynxTemplateRender.this.w.getLynxUIRoot().getView() != 0) {
                lynxPerfMetric.correctFirstPageLayout(((UIBody.a) ZeusTransformUtils.preCheckCast(LynxTemplateRender.this.w.getLynxUIRoot().getView(), UIBody.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMeaningfulPaintTiming());
            }
            LynxTemplateRender.a = false;
            if (LynxTemplateRender.this.o != null) {
                TraceEvent.a("Client.onFirstLoadPerfReady");
                LynxTemplateRender.this.o.a(lynxPerfMetric);
                TraceEvent.b("Client.onFirstLoadPerfReady");
            }
        }

        @Override // com.lynx.tasm.TemplateAssembler.a
        public void b(LynxPerfMetric lynxPerfMetric) {
            if (LynxTemplateRender.this.o != null) {
                TraceEvent.a("Client.onUpdatePerfReady");
                LynxTemplateRender.this.o.b(lynxPerfMetric);
                TraceEvent.b("Client.onUpdatePerfReady");
            }
        }

        @Override // com.lynx.tasm.TemplateAssembler.a
        public void a(HashMap<String, Object> hashMap) {
            if (LynxTemplateRender.this.o != null) {
                TraceEvent.a("Client.onDynamicComponentPerf");
                LynxTemplateRender.this.o.a(hashMap);
                TraceEvent.b("Client.onDynamicComponentPerf");
            }
        }

        @Override // com.lynx.tasm.TemplateAssembler.a
        public void a(int i, String str) {
            LynxTemplateRender.this.b(i, str);
        }

        @Override // com.lynx.tasm.TemplateAssembler.a
        public void a(com.lynx.tasm.f_.a aVar) {
            if (aVar == null) {
                return;
            }
            if (LynxTemplateRender.this.z == null) {
                LynxTemplateRender.this.z = aVar;
            } else {
                LynxTemplateRender.this.z.a(aVar);
            }
        }

        @Override // com.lynx.tasm.TemplateAssembler.a
        public String a(String str, String str2) {
            com.lynx.tasm.provider.k i = LynxEnv.e().i();
            if (i != null) {
                if (str2 != null) {
                    try {
                        if (str2.isEmpty()) {
                            str2 = null;
                        }
                    } catch (Throwable th) {
                        LLog.b("LynxTemplateRender", "translateResourceForTheme exception " + th.toString());
                    }
                }
                return i.a(str, LynxTemplateRender.this.z, str2, LynxTemplateRender.this.w);
            }
            return null;
        }

        @Override // com.lynx.tasm.TemplateAssembler.a
        public void a(String str, String str2, int i) {
            if (LynxTemplateRender.this.o != null) {
                TraceEvent.a("Client.onModuleMethodInvoked");
                LynxTemplateRender.this.o.a(str, str2, i);
                TraceEvent.b("Client.onModuleMethodInvoked");
            }
        }

        @Override // com.lynx.tasm.TemplateAssembler.a
        public void a(p pVar) {
            if (LynxTemplateRender.this.p != null && pVar != null) {
                LynxTemplateRender.this.p.a(com.lynx.tasm.utils.l.a(pVar.p(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(LynxTemplateRender.this.a(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c()));
            }
            if (pVar != null) {
                LynxTemplateRender.this.c.i().a(pVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c extends n {
        private long a = 0;

        c() {
        }

        @Override // com.lynx.tasm.n
        public void a(String str) {
            this.a = System.currentTimeMillis();
        }

        @Override // com.lynx.tasm.n
        public void a() {
            LLog.b("LynxTemplateRender", "onLoadSuccess time: " + (System.currentTimeMillis() - this.a));
        }

        @Override // com.lynx.tasm.n
        public void b() {
            LLog.b("LynxTemplateRender", "onFirstScreen time: " + (System.currentTimeMillis() - this.a));
        }

        @Override // com.lynx.tasm.n
        public void d() {
            LLog.b("LynxTemplateRender", "onPageUpdate time:" + (System.currentTimeMillis() - this.a));
        }

        @Override // com.lynx.tasm.n
        public void f() {
            LLog.b("LynxTemplateRender", "onDataUpdated time:" + (System.currentTimeMillis() - this.a));
        }
    }

    public LynxBaseUI a(int i) {
        return this.c.d(i);
    }

    public void d(MotionEvent motionEvent) {
        com.lynx.devtoolwrapper.e eVar = this.E;
        if (eVar != null) {
            eVar.a(motionEvent);
        }
    }

    public boolean t() {
        TemplateAssembler templateAssembler = this.b;
        return templateAssembler != null && templateAssembler.j();
    }

    public boolean u() {
        return this.r.p;
    }

    public void v() {
        com.lynx.tasm.utils.k.b();
        if (!this.x || this.y == null) {
            return;
        }
        LLog.c("LynxTemplateRender", "syncFlush wait layout finish");
        PaintingContext paintingContext = this.y;
        if (paintingContext != null) {
            paintingContext.flush();
        }
    }

    public void c(String str, final String str2) {
        if (this.r.a != null) {
            this.r.a.loadTemplate(str, new a.a() { // from class: com.lynx.tasm.LynxTemplateRender.6
                public void a(byte[] bArr) {
                    if (LynxTemplateRender.this.b != null) {
                        LynxTemplateRender.this.b.a(bArr, str2);
                    }
                }

                public void a(String str3) {
                    LLog.e("LynxTemplateRender", "failed to load template: " + str3);
                }
            });
        }
    }

    public void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TemplateAssembler templateAssembler = this.b;
        if (templateAssembler == null) {
            return;
        }
        templateAssembler.a(runnable2);
    }

    public void w() {
        TemplateAssembler templateAssembler = this.b;
        if (templateAssembler != null) {
            templateAssembler.b();
        }
    }
}
