package com.bytedance.android.annie.bridge.method;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.websocket.SocketRequest;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: ConnectSocketMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/SocketCallback;", "Lcom/bytedance/android/annie/websocket/SocketRequest$Callback;", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "(Lcom/bytedance/ies/web/jsbridge2/CallContext;)V", "getContext", "()Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onStateChanged", "", "requestState", "Lcom/bytedance/android/annie/websocket/SocketRequest$RequestState;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.af, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SocketCallback implements SocketRequest.a {

    /* renamed from: a, reason: collision with root package name */
    private final com.bytedance.ies.web.jsbridge2.g f1114a;

    public SocketCallback(com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(gVar, "context");
        this.f1114a = gVar;
    }

    /* renamed from: getContext, reason: from getter */
    public final com.bytedance.ies.web.jsbridge2.g getF1114a() {
        return this.f1114a;
    }

    @Override // com.bytedance.android.annie.websocket.SocketRequest.a
    public void a(SocketRequest.b bVar) {
        kotlin.jvm.internal.l.d(bVar, "requestState");
        String str = bVar.f1617a;
        switch (str.hashCode()) {
            case -1987107780:
                if (str.equals("onMessaged")) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("socketTaskID", bVar.f1618b);
                    String str2 = bVar.d;
                    if (str2 != null) {
                        jSONObject.put("data", str2);
                    }
                    String str3 = bVar.f;
                    if (str3 != null) {
                        jSONObject.put("dataType", str3);
                    }
                    this.f1114a.a("socketDataReceived", jSONObject);
                    return;
                }
                return;
            case -1357520532:
                if (str.equals("closed")) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(NotificationCompat.CATEGORY_STATUS, "closed");
                    jSONObject2.put("socketTaskID", bVar.f1618b);
                    this.f1114a.a("socketStatusChanged", jSONObject2);
                    return;
                }
                return;
            case -1281977283:
                if (str.equals("failed")) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(NotificationCompat.CATEGORY_STATUS, "failed");
                    jSONObject3.put("message", bVar.f1619c);
                    jSONObject3.put("socketTaskID", bVar.f1618b);
                    this.f1114a.a("socketStatusChanged", jSONObject3);
                    return;
                }
                return;
            case -579210487:
                if (str.equals("connected")) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put(NotificationCompat.CATEGORY_STATUS, "connected");
                    jSONObject4.put("socketTaskID", bVar.f1618b);
                    this.f1114a.a("socketStatusChanged", jSONObject4);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
