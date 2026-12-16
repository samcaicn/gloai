package com.bytedance.sdk.bridge.js.delegate;

import com.bytedance.applog.server.Api;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: JsBridgeRequest.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/bytedance/sdk/bridge/js/delegate/JsBridgeRequest;", "", "msg", "Lorg/json/JSONObject;", "bridgeName", "", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "callbackId", "getCallbackId", "()Ljava/lang/String;", "setCallbackId", "(Ljava/lang/String;)V", "currentUrl", "getCurrentUrl", "function", "getFunction", "setFunction", Api.COL_PARAM, "getParams", "()Lorg/json/JSONObject;", "setParams", "(Lorg/json/JSONObject;)V", "type", "getType", "setType", "version", "", "getVersion", "()I", "setVersion", "(I)V", "js-bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.js.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class JsBridgeRequest {
    private String a;
    private String b;
    private String c;
    private int d;
    private JSONObject e;
    private final String f;

    public JsBridgeRequest(JSONObject jSONObject, String str) {
        l.d(jSONObject, "msg");
        l.d(str, "bridgeName");
        this.d = jSONObject.optInt("JSSDK", 0);
        String optString = jSONObject.optString("__msg_type");
        l.b(optString, "msg.optString(\"__msg_type\")");
        this.a = optString;
        String optString2 = jSONObject.optString("__callback_id", "");
        l.b(optString2, "msg.optString(\"__callback_id\",\"\")");
        this.b = optString2;
        this.c = str;
        this.e = jSONObject.optJSONObject(Api.COL_PARAM);
        String optString3 = jSONObject.optString("currentUrl", "");
        l.b(optString3, "msg.optString(\"currentUrl\",\"\")");
        this.f = optString3;
    }

    /* renamed from: getType, reason: from getter */
    public final String getA() {
        return this.a;
    }

    /* renamed from: a, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* renamed from: b, reason: from getter */
    public final String getC() {
        return this.c;
    }

    /* renamed from: c, reason: from getter */
    public final JSONObject getE() {
        return this.e;
    }

    /* renamed from: d, reason: from getter */
    public final String getF() {
        return this.f;
    }
}
