package com.bytedance.android.latch.internal.jsb;

import com.bytedance.ies.web.jsbridge2.x;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.subjects.MaybeSubject;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: MethodListenerStore.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\u0005H\u0086\u0002J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eR \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/latch/internal/jsb/MethodListenerStore;", "", "()V", "bridgeRegistry", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lio/reactivex/subjects/MaybeSubject;", "Lorg/json/JSONObject;", "get", "callbackId", "handleJsbCallback", "", "result", "js2JavaCall", "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "onJsbCall", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.internal.jsb.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MethodListenerStore {

    /* renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, MaybeSubject<JSONObject>> f2121a = new ConcurrentHashMap<>();

    public final MaybeSubject<JSONObject> a(String str) {
        l.d(str, "callbackId");
        MaybeSubject<JSONObject> maybeSubject = this.f2121a.get(str);
        if (maybeSubject != null) {
            return (MaybeSubject) ZeusTransformUtils.preCheckCast(maybeSubject, MaybeSubject.class, "com.byted.broadcast.lite");
        }
        throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException(("failed to find call with __callback_id: " + str).toString()), Throwable.class, "com.byted.broadcast.lite"));
    }

    public final void a(x xVar) {
        l.d(xVar, "js2JavaCall");
        Map map = (Map) ZeusTransformUtils.preCheckCast(this.f2121a, Map.class, "com.byted.broadcast.lite");
        String str = xVar.f;
        l.b(str, "js2JavaCall.callbackId");
        MaybeSubject create = MaybeSubject.create();
        l.b(create, "MaybeSubject.create()");
        map.put(str, create);
    }

    public final void a(JSONObject jSONObject, x xVar) {
        JSONObject jSONObject2;
        l.d(jSONObject, "result");
        l.d(xVar, "js2JavaCall");
        String str = xVar.f;
        l.b(str, "js2JavaCall.callbackId");
        MaybeSubject<JSONObject> a2 = a(str);
        JSONObject optJSONObject = jSONObject.optJSONObject("__params");
        if (optJSONObject == null || (jSONObject2 = com.bytedance.android.latch.internal.util.b.a((n<String, ? extends Object>[]) new n[]{t.a("result", optJSONObject), t.a("__callback_id", xVar.f), t.a("__type", "jsb")})) == null) {
            jSONObject2 = new JSONObject();
        }
        a2.onSuccess(jSONObject2);
    }
}
