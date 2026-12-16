package com.bytedance.android.monitorV2.webview.util;

import com.bytedance.android.monitor.lynx.jsb.LynxMonitorModule;
import com.bytedance.android.monitorV2.entity.d;
import com.bytedance.android.monitorV2.entity.e;
import com.bytedance.android.monitorV2.util.f;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: EventTransUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007J?\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/monitorV2/webview/util/EventTransUtils;", "", "()V", "getJSBInfoJsonObj", "Lorg/json/JSONObject;", "jsbInfo", "Lcom/bytedance/android/monitorV2/entity/JSBInfo;", "getJsbErrorJsonObj", "jsbError", "Lcom/bytedance/android/monitorV2/entity/JSBError;", "getNativeErrorJsonObj", "url", "", "isMainFrame", "", LynxMonitorModule.ERROR_CODE, "", "message", "httpCode", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lorg/json/JSONObject;", "com.bytedance.android.hybrid.monitor.webview"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.webview.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class EventTransUtils {
    public static final EventTransUtils a = new EventTransUtils();

    private EventTransUtils() {
    }

    @JvmStatic
    public static final JSONObject a(String str, Boolean bool, Integer num, String str2, Integer num2) {
        JSONObject jSONObject = new JSONObject();
        f.a(jSONObject, "event_type", "nativeError");
        if (num != null) {
            ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            f.a(jSONObject, "error_code", num.intValue());
        }
        if (str2 != null) {
            f.a(jSONObject, "error_msg", str2);
        }
        if (bool == null) {
            f.a(jSONObject, "scene", "web_process_terminate");
        } else {
            f.a(jSONObject, "scene", bool.booleanValue() ? "main_frame" : "child_resource");
        }
        if (str != null) {
            f.a(jSONObject, "error_url", str);
        }
        if (num2 != null) {
            ((Number) ZeusTransformUtils.preCheckCast(num2, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
            f.a(jSONObject, "http_status", num2.intValue());
        }
        return jSONObject;
    }

    @JvmStatic
    public static final JSONObject a(d dVar) {
        l.d(dVar, "jsbError");
        JSONObject jSONObject = new JSONObject();
        f.a(jSONObject, "event_type", "jsbError");
        f.a(jSONObject, "bridge_name", dVar.c);
        f.a(jSONObject, "error_activity", dVar.g);
        f.a(jSONObject, "error_code", dVar.a);
        f.a(jSONObject, "error_message", dVar.b);
        f.a(jSONObject, "js_type", dVar.d);
        f.a(jSONObject, "error_url", dVar.f);
        f.a(jSONObject, "is_sync", dVar.e);
        return jSONObject;
    }

    @JvmStatic
    public static final JSONObject a(e eVar) {
        l.d(eVar, "jsbInfo");
        JSONObject jSONObject = new JSONObject();
        f.a(jSONObject, "event_type", "jsbPerf");
        f.a(jSONObject, "bridge_name", eVar.a);
        f.a(jSONObject, "status_code", eVar.b);
        f.a(jSONObject, "status_description", eVar.c);
        f.a(jSONObject, "protocol_version", eVar.d);
        f.a(jSONObject, "cost_time", eVar.e);
        f.a(jSONObject, "invoke_ts", eVar.f);
        f.a(jSONObject, "callback_ts", eVar.g);
        f.a(jSONObject, "fireEvent_ts", eVar.h);
        return jSONObject;
    }
}
