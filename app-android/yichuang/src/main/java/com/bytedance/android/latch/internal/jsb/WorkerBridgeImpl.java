package com.bytedance.android.latch.internal.jsb;

import android.content.Context;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.latch.LatchOptions;
import com.bytedance.android.latch.internal.jsb.module.WorkerBridgeModule;
import com.bytedance.android.latch.misc.LatchView;
import com.bytedance.ies.web.jsbridge2.x;
import com.bytedance.vmsdk.worker.JsWorker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: WorkerBridgeImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u00010B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJL\u0010\u0019\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001a2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u00072\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\"0!H\u0080\b¢\u0006\u0002\b#J\u0012\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020\u0007H\u0016J\u0012\u0010(\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0010\u0010)\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u0007H\u0016J\u0012\u0010)\u001a\u00020\"2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u001a\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020+2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010.\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u000e\u0010/\u001a\u00020\"*\u0004\u0018\u00010+H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u00061"}, d2 = {"Lcom/bytedance/android/latch/internal/jsb/WorkerBridgeImpl;", "Lcom/bytedance/ies/web/jsbridge2/AbstractBridge;", "androidContext", "Landroid/content/Context;", "options", "Lcom/bytedance/android/latch/LatchOptions;", "url", "", "methodListenerStore", "Lcom/bytedance/android/latch/internal/jsb/MethodListenerStore;", "(Landroid/content/Context;Lcom/bytedance/android/latch/LatchOptions;Ljava/lang/String;Lcom/bytedance/android/latch/internal/jsb/MethodListenerStore;)V", "_hybridView", "Lcom/bytedance/android/latch/internal/jsb/WorkerBridgeImpl$LatchViewImpl;", "jsWorker", "Lcom/bytedance/vmsdk/worker/JsWorker;", "getJsWorker", "()Lcom/bytedance/vmsdk/worker/JsWorker;", "setJsWorker", "(Lcom/bytedance/vmsdk/worker/JsWorker;)V", "workerBridgeModule", "Lcom/bytedance/android/latch/internal/jsb/module/WorkerBridgeModule;", "getWorkerBridgeModule", "()Lcom/bytedance/android/latch/internal/jsb/module/WorkerBridgeModule;", "setWorkerBridgeModule", "(Lcom/bytedance/android/latch/internal/jsb/module/WorkerBridgeModule;)V", NotificationCompat.CATEGORY_CALL, "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "kotlin.jvm.PlatformType", "methodName", "params", "callbackId", "namespace", "beforeInvoke", "Lkotlin/Function1;", "", "call$lib_release", "getContext", "environment", "Lcom/bytedance/ies/web/jsbridge2/Environment;", "getUrl", "init", "invokeJs", "jsonObject", "Lorg/json/JSONObject;", "invokeJsCallback", "data", "invokeMethod", "modifyJsEventParamsAndSend", "LatchViewImpl", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.internal.jsb.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WorkerBridgeImpl extends com.bytedance.ies.web.jsbridge2.b {

    /* renamed from: a, reason: collision with root package name */
    public WorkerBridgeModule f2122a;

    /* renamed from: b, reason: collision with root package name */
    public JsWorker f2123b;

    /* renamed from: c, reason: collision with root package name */
    private final a f2124c;
    private final Context m;
    private final LatchOptions n;
    private final String o;
    private final MethodListenerStore p;

    public WorkerBridgeImpl(Context context, LatchOptions latchOptions, String str, MethodListenerStore methodListenerStore) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "androidContext");
        l.d(latchOptions, "options");
        l.d(str, "url");
        l.d(methodListenerStore, "methodListenerStore");
        Context wrapperContext = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.m = wrapperContext;
        this.n = latchOptions;
        this.o = str;
        this.p = methodListenerStore;
        a aVar = new a(wrapperContext);
        aVar.setUrl(str);
        this.f2124c = aVar;
    }

    public final void a(WorkerBridgeModule workerBridgeModule) {
        l.d(workerBridgeModule, "<set-?>");
        this.f2122a = workerBridgeModule;
    }

    public final void a(JsWorker jsWorker) {
        l.d(jsWorker, "<set-?>");
        this.f2123b = jsWorker;
    }

    /* renamed from: b, reason: from getter */
    public String getO() {
        return this.o;
    }

    public Context getContext(com.bytedance.ies.web.jsbridge2.l lVar) {
        return this.m;
    }

    /* compiled from: WorkerBridgeImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0014¨\u0006\u0004"}, d2 = {"com/bytedance/android/latch/internal/jsb/WorkerBridgeImpl$init$1", "Lcom/bytedance/ies/web/jsbridge2/AbsHybridViewLazy;", "getViewOnce", "Landroid/view/View;", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.jsb.h$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends com.bytedance.ies.web.jsbridge2.a {
        b() {
        }

        public View a() {
            return (View) ZeusTransformUtils.preCheckCast(WorkerBridgeImpl.this.f2124c, View.class, "com.byted.broadcast.lite");
        }
    }

    public void a(com.bytedance.ies.web.jsbridge2.l lVar) {
        this.j = (com.bytedance.ies.web.jsbridge2.a) ZeusTransformUtils.preCheckCast(new b(), com.bytedance.ies.web.jsbridge2.a.class, "com.byted.broadcast.lite");
    }

    public void a(String str) {
        l.d(str, "params");
        b(new JSONObject(str));
    }

    public void a(JSONObject jSONObject) {
        b(jSONObject);
    }

    public void a(x xVar) {
        l.d(xVar, NotificationCompat.CATEGORY_CALL);
        if (this.i) {
            return;
        }
        this.p.a(xVar);
        if (this.n.d().contains(xVar.d)) {
            b(xVar);
        } else {
            super.a(xVar);
        }
    }

    public void a(String str, x xVar) {
        l.d(str, "data");
        a(new JSONObject(str), xVar);
    }

    public void a(JSONObject jSONObject, x xVar) {
        l.d(jSONObject, "data");
        if (xVar != null) {
            this.p.a(jSONObject, xVar);
            WorkerBridgeModule workerBridgeModule = this.f2122a;
            if (workerBridgeModule == null) {
                l.c("workerBridgeModule");
            }
            workerBridgeModule.invokeCallback$lib_release(jSONObject, xVar);
        }
    }

    private final void b(JSONObject jSONObject) {
        Object remove;
        if (jSONObject != null) {
            Object remove2 = jSONObject.remove("__event_id");
            if (!ZeusTransformUtils.instanceOf(remove2, String.class)) {
                remove2 = null;
            }
            String str = (String) ZeusTransformUtils.preCheckCast(remove2, String.class, "com.byted.broadcast.lite");
            if (str == null || (remove = jSONObject.remove("__params")) == null) {
                return;
            }
            JsWorker jsWorker = this.f2123b;
            if (jsWorker == null) {
                l.c("jsWorker");
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("name", str);
            jSONObject2.put("code", 1);
            jSONObject2.put("data", remove);
            jsWorker.postMessage(jSONObject2.toString());
        }
    }

    /* compiled from: WorkerBridgeImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/latch/internal/jsb/WorkerBridgeImpl$LatchViewImpl;", "Landroid/view/View;", "Lcom/bytedance/android/latch/misc/LatchView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "androidContext", "getAndroidContext", "()Landroid/content/Context;", "url", "", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.jsb.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends View implements LatchView {

        /* renamed from: a, reason: collision with root package name */
        private String f2125a;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(android.content.Context r3) {
            /*
                r2 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                android.content.Context r3 = (android.content.Context) r3
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.d(r3, r0)
                r2.<init>(r3)
                java.lang.String r3 = ""
                r2.f2125a = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.latch.internal.jsb.WorkerBridgeImpl.a.<init>(android.content.Context):void");
        }

        public Context getAndroidContext() {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "context");
            return context;
        }

        @Override // com.bytedance.android.latch.misc.LatchView
        /* renamed from: getUrl, reason: from getter */
        public String getF2125a() {
            return this.f2125a;
        }

        public void setUrl(String str) {
            l.d(str, "<set-?>");
            this.f2125a = str;
        }
    }
}
