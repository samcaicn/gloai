package com.bytedance.android.live.lynx.bridge;

import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.web.jsbridge2.x;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;
import org.json.JSONObject;

/* compiled from: LynxBridgeImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0007J\u001d\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u0017R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/lynx/bridge/LiveLynxBridgeModule;", "Lcom/lynx/jsbridge/LynxModule;", "context", "Landroid/content/Context;", "param", "", "(Landroid/content/Context;Ljava/lang/Object;)V", "bridgeImpl", "Lcom/bytedance/android/live/lynx/bridge/LynxBridgeImpl;", "callRegistry", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "Lcom/lynx/react/bridge/Callback;", "call", "", "func", "", "params", "Lcom/lynx/react/bridge/ReadableMap;", "callback", "invokeCallback", "data", "Lorg/json/JSONObject;", "invokeCallback$livehybrid_impl_release", "livehybrid-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveLynxBridgeModule extends LynxModule {
    private final LynxBridgeImpl bridgeImpl;
    private final ConcurrentHashMap<x, Callback> callRegistry;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveLynxBridgeModule(android.content.Context r3, java.lang.Object r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "param"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            java.util.concurrent.ConcurrentHashMap r3 = new java.util.concurrent.ConcurrentHashMap
            r3.<init>()
            r2.callRegistry = r3
            java.lang.Class<com.bytedance.android.live.lynx.bridge.c> r3 = com.bytedance.android.live.lynx.bridge.LynxBridgeImpl.class
            boolean r3 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r4, r3)
            if (r3 != 0) goto L27
            r4 = 0
        L27:
            java.lang.Class<com.bytedance.android.live.lynx.bridge.c> r3 = com.bytedance.android.live.lynx.bridge.LynxBridgeImpl.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r1)
            com.bytedance.android.live.lynx.bridge.c r3 = (com.bytedance.android.live.lynx.bridge.LynxBridgeImpl) r3
            r2.bridgeImpl = r3
            if (r3 == 0) goto L3e
            java.lang.Class<com.bytedance.android.live.lynx.bridge.LiveLynxBridgeModule> r4 = com.bytedance.android.live.lynx.bridge.LiveLynxBridgeModule.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)
            com.bytedance.android.live.lynx.bridge.LiveLynxBridgeModule r4 = (com.bytedance.android.live.lynx.bridge.LiveLynxBridgeModule) r4
            r3.a(r4)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.bridge.LiveLynxBridgeModule.<init>(android.content.Context, java.lang.Object):void");
    }

    @LynxMethod
    public final void call(String func, ReadableMap params, Callback callback) {
        x xVar;
        String str;
        ReadableMap readableMap = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(params, ReadableMap.class, "com.byted.broadcast.lite");
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        l.d(func, "func");
        l.d(readableMap, "params");
        l.d(callback2, "callback");
        try {
            o.a aVar = o.a;
            LiveLynxBridgeModule liveLynxBridgeModule = (LiveLynxBridgeModule) ZeusTransformUtils.preCheckCast(this, LiveLynxBridgeModule.class, "com.byted.broadcast.lite");
            JSONObject a = a.a(readableMap);
            LynxBridgeImpl lynxBridgeImpl = liveLynxBridgeModule.bridgeImpl;
            if (lynxBridgeImpl != null) {
                JSONObject optJSONObject = a.optJSONObject("data");
                if (optJSONObject == null || (str = optJSONObject.toString()) == null) {
                    str = "{}";
                }
                String optString = a.optString("namespace", "webcast");
                l.b(optString, "paramsObject.optString(\"namespace\", \"webcast\")");
                String optString2 = a.optString("eventId", IHostAction.IBeautyValueChangeService.GENDER_MALE);
                l.b(optString2, "paramsObject.optString(\"eventId\", \"0\")");
                xVar = lynxBridgeImpl.a(func, str, optString, optString2);
                if (xVar != null) {
                    ((Map) ZeusTransformUtils.preCheckCast(liveLynxBridgeModule.callRegistry, Map.class, "com.byted.broadcast.lite")).put(xVar, callback2);
                    o.f(xVar);
                }
            }
            xVar = null;
            o.f(xVar);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
    }

    public final void invokeCallback$livehybrid_impl_release(JSONObject jSONObject, x xVar) {
        l.d(jSONObject, "data");
        l.d(xVar, "call");
        try {
            o.a aVar = o.a;
            LiveLynxBridgeModule liveLynxBridgeModule = (LiveLynxBridgeModule) ZeusTransformUtils.preCheckCast(this, LiveLynxBridgeModule.class, "com.byted.broadcast.lite");
            Object remove = jSONObject.remove("__params");
            if (remove != null && ZeusTransformUtils.instanceOf(remove, JSONObject.class)) {
                ((JSONObject) ZeusTransformUtils.preCheckCast(remove, JSONObject.class, "com.byted.broadcast.lite")).remove("__data");
                ((JSONObject) ZeusTransformUtils.preCheckCast(remove, JSONObject.class, "com.byted.broadcast.lite")).remove("__msg_type");
                String optString = ((JSONObject) ZeusTransformUtils.preCheckCast(remove, JSONObject.class, "com.byted.broadcast.lite")).optString("__callback_id", IHostAction.IBeautyValueChangeService.GENDER_MALE);
                l.b(optString, "it.optString(\"__callback_id\", \"0\")");
                jSONObject.put("eventId", Long.parseLong(optString));
                jSONObject.put("code", ((JSONObject) ZeusTransformUtils.preCheckCast(remove, JSONObject.class, "com.byted.broadcast.lite")).remove("code"));
                jSONObject.put("data", remove);
            }
            WritableMap a = a.a(jSONObject);
            Callback callback = (Callback) ZeusTransformUtils.preCheckCast(liveLynxBridgeModule.callRegistry.remove(xVar), Callback.class, "com.byted.broadcast.lite");
            if (callback != null) {
                callback.invoke(new Object[]{a});
            }
            com.bytedance.android.live.browser.b.c.a(a.toString(), xVar);
            com.bytedance.android.live.core.b.a.c("LynxBridgeImpl", jSONObject.toString());
            o.f(ab.a);
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            o.f(p.a(th));
        }
    }
}
