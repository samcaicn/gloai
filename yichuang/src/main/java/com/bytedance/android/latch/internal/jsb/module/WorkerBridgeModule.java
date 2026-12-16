package com.bytedance.android.latch.internal.jsb.module;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.latch.internal.LatchStateHolder;
import com.bytedance.android.latch.internal.jsb.WorkerBridgeImpl;
import com.bytedance.android.latch.internal.jsb.e;
import com.bytedance.ies.web.jsbridge2.x;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.WritableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.p;
import org.json.JSONObject;

/* compiled from: WorkerBridgeModule.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001bB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\nH\u0007J\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\tH\u0000¢\u0006\u0002\b\u001aR\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/latch/internal/jsb/module/WorkerBridgeModule;", "Lcom/bytedance/vmsdk/jsbridge/JSModule;", "context", "Landroid/content/Context;", "params", "", "(Landroid/content/Context;Ljava/lang/Object;)V", "callbackRegistry", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "Lcom/bytedance/vmsdk/jsbridge/utils/Callback;", "jsFunctionReturned", "", "stateHolder", "Lcom/bytedance/android/latch/internal/LatchStateHolder;", "workerBridgeImpl", "Lcom/bytedance/android/latch/internal/jsb/WorkerBridgeImpl;", NotificationCompat.CATEGORY_CALL, "", "functionName", "", "Lcom/bytedance/vmsdk/jsbridge/utils/ReadableMap;", "callback", "invokeCallback", "data", "Lorg/json/JSONObject;", "invokeCallback$lib_release", "Params", "lib_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WorkerBridgeModule extends JSModule {
    private final ConcurrentHashMap<x, Callback> callbackRegistry;
    private boolean jsFunctionReturned;
    private final LatchStateHolder stateHolder;
    private final WorkerBridgeImpl workerBridgeImpl;

    /* compiled from: WorkerBridgeModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/latch/internal/jsb/module/WorkerBridgeModule$2$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<ab> {
        a() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            WorkerBridgeModule.this.jsFunctionReturned = true;
        }
    }

    /* compiled from: WorkerBridgeModule.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/latch/internal/jsb/module/WorkerBridgeModule$Params;", "", "workerBridgeImpl", "Lcom/bytedance/android/latch/internal/jsb/WorkerBridgeImpl;", "stateHolder", "Lcom/bytedance/android/latch/internal/LatchStateHolder;", "(Lcom/bytedance/android/latch/internal/jsb/WorkerBridgeImpl;Lcom/bytedance/android/latch/internal/LatchStateHolder;)V", "getStateHolder", "()Lcom/bytedance/android/latch/internal/LatchStateHolder;", "getWorkerBridgeImpl", "()Lcom/bytedance/android/latch/internal/jsb/WorkerBridgeImpl;", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final WorkerBridgeImpl f2137a;

        /* renamed from: b, reason: collision with root package name */
        private final LatchStateHolder f2138b;

        public b(WorkerBridgeImpl workerBridgeImpl, LatchStateHolder latchStateHolder) {
            l.d(workerBridgeImpl, "workerBridgeImpl");
            l.d(latchStateHolder, "stateHolder");
            this.f2137a = workerBridgeImpl;
            this.f2138b = latchStateHolder;
        }

        /* renamed from: a, reason: from getter */
        public final WorkerBridgeImpl getF2137a() {
            return this.f2137a;
        }

        /* renamed from: b, reason: from getter */
        public final LatchStateHolder getF2138b() {
            return this.f2138b;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WorkerBridgeModule(android.content.Context r3, java.lang.Object r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
            r2.callbackRegistry = r3
            java.lang.Class<com.bytedance.android.latch.internal.jsb.module.WorkerBridgeModule$b> r3 = com.bytedance.android.latch.internal.jsb.module.WorkerBridgeModule.b.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r1)
            com.bytedance.android.latch.internal.jsb.module.WorkerBridgeModule$b r3 = (com.bytedance.android.latch.internal.jsb.module.WorkerBridgeModule.b) r3
            com.bytedance.android.latch.internal.jsb.h r4 = r3.getF2137a()
            java.lang.Class<com.bytedance.android.latch.internal.jsb.module.WorkerBridgeModule> r0 = com.bytedance.android.latch.internal.jsb.module.WorkerBridgeModule.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r0, r1)
            com.bytedance.android.latch.internal.jsb.module.WorkerBridgeModule r0 = (com.bytedance.android.latch.internal.jsb.module.WorkerBridgeModule) r0
            r4.a(r0)
            r2.workerBridgeImpl = r4
            com.bytedance.android.latch.internal.d r3 = r3.getF2138b()
            com.bytedance.android.latch.internal.jsb.module.WorkerBridgeModule$a r4 = new com.bytedance.android.latch.internal.jsb.module.WorkerBridgeModule$a
            r4.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r3.a(r4)
            r2.stateHolder = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.latch.internal.jsb.module.WorkerBridgeModule.<init>(android.content.Context, java.lang.Object):void");
    }

    @JSMethod
    public final void call(String functionName, ReadableMap params, Callback callback) {
        Object f;
        String str;
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, "com.byted.broadcast.lite");
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        l.d(functionName, "functionName");
        l.d(readableMap, "params");
        l.d(callback2, "callback");
        try {
            o.a aVar = o.a;
            f = o.f(e.a(readableMap));
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        if (o.b(f)) {
            f = null;
        }
        JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(f, JSONObject.class, "com.byted.broadcast.lite");
        if (jSONObject != null) {
            WorkerBridgeImpl workerBridgeImpl = this.workerBridgeImpl;
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null || (str = optJSONObject.toString()) == null) {
                str = "{}";
            }
            String optString = jSONObject.optString("namespace");
            l.b(optString, "it");
            String str2 = ((CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, "com.byted.broadcast.lite")).length() > 0 ? optString : null;
            String optString2 = jSONObject.optString("__callback_id", "0");
            l.b(optString2, "paramsObject.optString(\"__callback_id\", \"0\")");
            x a2 = x.a().c(functionName).d(str).e(optString2).f(str2).a();
            l.b(a2, "it");
            ((Map) ZeusTransformUtils.preCheckCast(this.callbackRegistry, Map.class, "com.byted.broadcast.lite")).put(a2, callback2);
            workerBridgeImpl.a(a2);
        }
    }

    public final void invokeCallback$lib_release(JSONObject jSONObject, x xVar) {
        Object f;
        l.d(jSONObject, "data");
        l.d(xVar, NotificationCompat.CATEGORY_CALL);
        Callback callback = (Callback) ZeusTransformUtils.preCheckCast(this.callbackRegistry.remove(xVar), Callback.class, "com.byted.broadcast.lite");
        if (this.jsFunctionReturned) {
            return;
        }
        try {
            o.a aVar = o.a;
            Object remove = jSONObject.remove("__params");
            if (remove != null && ZeusTransformUtils.instanceOf(remove, JSONObject.class)) {
                ((JSONObject) ZeusTransformUtils.preCheckCast(remove, JSONObject.class, "com.byted.broadcast.lite")).remove("__data");
                ((JSONObject) ZeusTransformUtils.preCheckCast(remove, JSONObject.class, "com.byted.broadcast.lite")).remove("__msg_type");
                String optString = ((JSONObject) ZeusTransformUtils.preCheckCast(remove, JSONObject.class, "com.byted.broadcast.lite")).optString("__callback_id", "0");
                l.b(optString, "it.optString(\"__callback_id\", \"0\")");
                jSONObject.put("eventId", Long.parseLong(optString));
                jSONObject.put("data", remove);
                jSONObject.put("code", ((JSONObject) ZeusTransformUtils.preCheckCast(remove, JSONObject.class, "com.byted.broadcast.lite")).optInt("code"));
            }
            f = o.f(e.a(jSONObject));
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        if (o.b(f)) {
            f = null;
        }
        WritableMap writableMap = (WritableMap) ZeusTransformUtils.preCheckCast(f, WritableMap.class, "com.byted.broadcast.lite");
        if (writableMap == null || callback == null) {
            return;
        }
        callback.invoke(new Object[]{writableMap});
    }
}
