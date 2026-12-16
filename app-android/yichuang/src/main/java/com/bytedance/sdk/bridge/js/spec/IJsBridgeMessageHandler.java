package com.bytedance.sdk.bridge.js.spec;

import com.bytedance.applog.server.Api;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: IJsBridgeMessageHandler.kt */
@Deprecated(message = "")
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&¨\u0006\t"}, d2 = {"Lcom/bytedance/sdk/bridge/js/spec/IJsBridgeMessageHandler;", "", "handleJsBridgeMessage", "", "bridgeMethod", "", Api.COL_PARAM, "Lorg/json/JSONObject;", "callBackId", "js-bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.js.spec.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IJsBridgeMessageHandler {
    boolean a(String str, JSONObject jSONObject, String str2);
}
