package com.bytedance.android.live.lynx.callback;

import com.bytedance.android.live.lynx.components.LynxLifecycleCallback;
import com.bytedance.android.live.lynx.monitor.LynxMonitor;
import com.bytedance.android.live.lynx.monitor.hostmonitor.HostLynxMonitorHelper;
import com.bytedance.android.live.lynx.monitor.hostmonitor.IHostLynxMonitorDelegate;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.j;
import com.lynx.tasm.m;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: LynxMonitorCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JK\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00162.\u0010\u0018\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001a0\u0019\"\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001aH\u0002¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J \u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001a\u0010#\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010%\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010&\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0016J\u001a\u0010(\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010)\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0016J\u001a\u0010*\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u001a\u0010*\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\b\u0010-\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010.\u001a\u00020\u001dH\u0016J\u0010\u0010/\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"H\u0016J\u0018\u00100\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u00101\u001a\u00020\nH\u0016J\u001a\u00102\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\u0004H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/bytedance/android/live/lynx/callback/LynxMonitorCallback;", "Lcom/bytedance/android/live/lynx/components/LynxLifecycleCallback;", "()V", "firstMetric", "Lcom/lynx/tasm/LynxPerfMetric;", "firstScreenTime", "", "lastMetric", "loadEndTime", "loadSuccess", "", "lynxMonitorHelper", "Lcom/bytedance/android/live/lynx/monitor/hostmonitor/IHostLynxMonitorDelegate$RegisterLynxModuleHelper;", "offLine", "", "pageStartTime", "path", "", "renderCount", "renderStartTime", IHostAction.BUNDLE_URL, "getMonitorParam", "", "", "pairs", "", "Lkotlin/Pair;", "([Lkotlin/Pair;)Ljava/util/Map;", "onBeforeLynxInstanceCreated", "", "builder", "Lcom/lynx/tasm/LynxViewBuilder;", "onBeforeTemplateRender", "lynxView", "Lcom/lynx/tasm/LynxView;", "onFirstLoadPerfReady", "metric", "onFirstScreen", "onLoadSuccess", "onLynxInstanceCreated", "onPageStart", "onPageUpdate", "onReceivedError", "error", "Lcom/lynx/tasm/LynxError;", "info", "onRelease", "onRuntimeReady", "onTemplateLoaded", "isOffline", "onUpdatePerfReady", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.lynx.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LynxMonitorCallback extends LynxLifecycleCallback {
    private String b = "";
    private String c = "";
    private long d;
    private long e;
    private long f;
    private long g;
    private int h;
    private int i;
    private boolean j;
    private LynxPerfMetric k;
    private LynxPerfMetric l;
    private IHostLynxMonitorDelegate.a m;

    @Override // com.bytedance.android.live.lynx.components.LynxLifecycleCallback
    public void a(m mVar) {
        l.d(mVar, "builder");
        super.a(mVar);
        this.m = HostLynxMonitorHelper.a.a().a(mVar);
    }

    @Override // com.bytedance.android.live.lynx.components.LynxLifecycleCallback
    public void a(LynxView lynxView) {
        l.d(lynxView, "lynxView");
        super.a(lynxView);
        HostLynxMonitorHelper.a.a().a(lynxView);
        IHostLynxMonitorDelegate.a aVar = this.m;
        if (aVar != null) {
            aVar.a(lynxView);
        }
    }

    @Override // com.bytedance.android.live.lynx.components.LynxLifecycleCallback
    public void a(LynxView lynxView, String str, String str2) {
        l.d(lynxView, "lynxView");
        l.d(str, IHostAction.BUNDLE_URL);
        l.d(str2, "path");
        super.a(lynxView, str, str2);
        this.h++;
        this.d = System.currentTimeMillis();
        this.b = str;
        this.c = str2;
    }

    @Override // com.bytedance.android.live.lynx.components.LynxLifecycleCallback
    public void a(LynxView lynxView, boolean z) {
        l.d(lynxView, "lynxView");
        super.a(lynxView, z);
        this.i = z ? 1 : 0;
        LynxMonitor.a.a(this.i == 1 ? 0 : 1, a(new n[0]));
        LynxMonitor.a.b(this.i, a(new n[0]));
    }

    @Override // com.bytedance.android.live.lynx.components.LynxLifecycleCallback
    public void a(LynxView lynxView, String str) {
        l.d(lynxView, "lynxView");
        super.a(lynxView, str);
        HostLynxMonitorHelper.a.a().a(str, lynxView);
        this.e = System.currentTimeMillis();
        LynxMonitor.a.a(0, System.currentTimeMillis() - this.d, a(new n[0]));
    }

    @Override // com.bytedance.android.live.lynx.components.LynxLifecycleCallback
    public void b(LynxView lynxView) {
        l.d(lynxView, "lynxView");
        super.b(lynxView);
        HostLynxMonitorHelper.a.a().b(lynxView);
    }

    @Override // com.bytedance.android.live.lynx.components.LynxLifecycleCallback
    public void c(LynxView lynxView) {
        l.d(lynxView, "lynxView");
        super.c(lynxView);
        HostLynxMonitorHelper.a.a().c(lynxView);
        this.j = true;
        this.g = System.currentTimeMillis();
        LynxMonitor.a.b(0, System.currentTimeMillis() - this.e, a(new n[0]));
    }

    @Override // com.bytedance.android.live.lynx.components.LynxLifecycleCallback
    public void d(LynxView lynxView) {
        l.d(lynxView, "lynxView");
        super.d(lynxView);
        HostLynxMonitorHelper.a.a().d(lynxView);
        this.f = System.currentTimeMillis();
        LynxMonitor lynxMonitor = LynxMonitor.a;
        long j = this.f - this.e;
        n<String, ? extends Object>[] nVarArr = new n[2];
        nVarArr[0] = t.a("ev_type", "performance");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("initStart", this.d);
        jSONObject2.put("pageStart", this.e);
        jSONObject2.put("loadEnd", this.g);
        jSONObject2.put("firstScreen", this.f);
        jSONObject.put("navigation", jSONObject2);
        LynxPerfMetric lynxPerfMetric = this.l;
        if (lynxPerfMetric != null) {
            jSONObject.put("performance", lynxPerfMetric.toJSONObject());
        }
        nVarArr[1] = t.a("event", jSONObject);
        lynxMonitor.d(0, j, a(nVarArr));
    }

    @Override // com.bytedance.android.live.lynx.components.LynxLifecycleCallback
    public void a(LynxView lynxView, LynxPerfMetric lynxPerfMetric) {
        l.d(lynxView, "lynxView");
        super.a(lynxView, lynxPerfMetric);
        this.l = lynxPerfMetric;
        HostLynxMonitorHelper.a.a().a(lynxPerfMetric, lynxView);
    }

    @Override // com.bytedance.android.live.lynx.components.LynxLifecycleCallback
    public void b(LynxView lynxView, LynxPerfMetric lynxPerfMetric) {
        l.d(lynxView, "lynxView");
        super.b(lynxView, lynxPerfMetric);
        this.k = lynxPerfMetric;
        LynxMonitor lynxMonitor = LynxMonitor.a;
        n<String, ? extends Object>[] nVarArr = new n[2];
        nVarArr[0] = t.a("ev_type", "performance");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("initStart", this.d);
        jSONObject2.put("pageStart", this.e);
        jSONObject2.put("loadEnd", this.g);
        jSONObject2.put("firstScreen", this.f);
        jSONObject.put("navigation", jSONObject2);
        jSONObject.put("performance", lynxPerfMetric != null ? lynxPerfMetric.toJSONObject() : null);
        nVarArr[1] = t.a("event", jSONObject);
        lynxMonitor.c(0, a(nVarArr));
    }

    @Override // com.bytedance.android.live.lynx.components.LynxLifecycleCallback
    public void a(LynxView lynxView, j jVar) {
        String str;
        LynxMonitor.a aVar;
        l.d(lynxView, "lynxView");
        super.a(lynxView, jVar);
        int a = jVar != null ? jVar.a() : 0;
        if (jVar == null || (str = jVar.b()) == null) {
            str = "";
        }
        if (a == 100 || a == 103) {
            this.j = false;
            this.g = System.currentTimeMillis();
            LynxMonitor.a.b(1, System.currentTimeMillis() - this.e, a(t.a("err_msg", str)));
            LynxMonitor.a.c(1, System.currentTimeMillis() - this.e, a(t.a("err_code", Integer.valueOf(a)), t.a("err_msg", str), t.a("type", 2)));
            LynxMonitor lynxMonitor = LynxMonitor.a;
            if (!LynxEnv.e().k()) {
                aVar = LynxMonitor.a.INIT_FAILED;
            } else {
                aVar = LynxMonitor.a.LOAD_FAILED;
            }
            lynxMonitor.a(aVar, str, this.c, a);
        }
    }

    @Override // com.bytedance.android.live.lynx.components.LynxLifecycleCallback
    public void b(LynxView lynxView, String str) {
        l.d(lynxView, "lynxView");
        super.b(lynxView, str);
        HostLynxMonitorHelper.a.a().b(str, lynxView);
        LynxMonitor.a.d(0, a(t.a("err_log", str)));
    }

    @Override // com.bytedance.android.live.lynx.components.LynxLifecycleCallback
    public void a() {
        super.a();
        LynxMonitor lynxMonitor = LynxMonitor.a;
        int i = !this.j ? 1 : 0;
        n<String, ? extends Object>[] nVarArr = new n[2];
        nVarArr[0] = t.a("ev_type", "performance");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("initStart", this.d);
        jSONObject2.put("pageStart", this.e);
        jSONObject2.put("loadEnd", this.g);
        jSONObject2.put("firstScreen", this.f);
        jSONObject.put("navigation", jSONObject2);
        LynxPerfMetric lynxPerfMetric = this.k;
        jSONObject.put("performance", lynxPerfMetric != null ? lynxPerfMetric.toJSONObject() : null);
        nVarArr[1] = t.a("event", jSONObject);
        lynxMonitor.e(i, a(nVarArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Map<String, Object> a(n<String, ? extends Object>... nVarArr) {
        n[] nVarArr2 = new n[5];
        nVarArr2[0] = t.a("ts", Long.valueOf(System.currentTimeMillis()));
        nVarArr2[1] = t.a("isFirstTime", Boolean.valueOf(this.h < 2));
        nVarArr2[2] = t.a("offline", Integer.valueOf(this.i));
        nVarArr2[3] = t.a("template_url", this.b);
        nVarArr2[4] = t.a("path", this.c);
        Map<String, Object> b = ak.b(nVarArr2);
        for (n<String, ? extends Object> nVar : nVarArr) {
            b.put(nVar.a(), nVar.b());
        }
        return b;
    }
}
