package com.bytedance.android.monitorV2;

import android.app.Application;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.util.ReportDataUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.aa;
import f.ab;
import f.v;
import f.x;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ValidationReport.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0002J \u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J(\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0019H\u0002J&\u0010\"\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010#\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010$\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u0019R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/monitorV2/ValidationReport;", "", "()V", "TAG", "", "application", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "initConfig", "Lcom/bytedance/android/monitorV2/hybridSetting/entity/HybridSettingInitConfig;", "getInitConfig", "()Lcom/bytedance/android/monitorV2/hybridSetting/entity/HybridSettingInitConfig;", "setInitConfig", "(Lcom/bytedance/android/monitorV2/hybridSetting/entity/HybridSettingInitConfig;)V", "path", "translateMap", "", "doValidationReport", "", "jsonString", "extractInfoForKey", Api.KEY_ENCRYPT_RESP_KEY, "eventType", "result", "Lorg/json/JSONObject;", "generateBodyForClient", "bid", "containerType", "generateBodyForEvent", Api.KEY_V1, "Lcom/bytedance/android/monitorV2/event/HybridEvent;", "generateBodyForJs", "jsonObject", "validationReportForClient", "validationReportForEvent", "validationReportForJS", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ValidationReport {
    private static com.bytedance.android.monitorV2.hybridSetting.entity.c b;
    private static final Application d;
    private static final Map<String, String> e;
    public static final ValidationReport a = new ValidationReport();
    private static String c = "/monitor/data/validation";

    static {
        HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
        l.b(hybridMultiMonitor, "HybridMultiMonitor.getInstance()");
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hybridMultiMonitor.getApplication(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        d = application;
        n[] nVarArr = new n[9];
        nVarArr[0] = t.a(HybridEvent.a.EVENT_CREATE.name(), application != null ? application.getString(ZeusTransformUtils.mapRes(R.string.event_create, "string", "event_create")) : null);
        nVarArr[1] = t.a(HybridEvent.a.EVENT_UPLOAD.name(), application != null ? application.getString(ZeusTransformUtils.mapRes(R.string.event_upload, "string", "event_upload")) : null);
        nVarArr[2] = t.a(HybridEvent.a.SAMPLE_THROW.name(), application != null ? application.getString(ZeusTransformUtils.mapRes(R.string.sample_throw, "string", "sample_throw")) : null);
        nVarArr[3] = t.a(HybridEvent.a.EVENT_TERMINATED.name(), application != null ? application.getString(ZeusTransformUtils.mapRes(R.string.event_terminated, "string", "event_terminated")) : null);
        nVarArr[4] = t.a(HybridEvent.c.SWITCH_OFF.name(), application != null ? application.getString(ZeusTransformUtils.mapRes(R.string.switch_off, "string", "switch_off")) : null);
        nVarArr[5] = t.a(HybridEvent.c.PARAM_EXCEPTION.name(), application != null ? application.getString(ZeusTransformUtils.mapRes(R.string.param_exception, "string", "param_exception")) : null);
        nVarArr[6] = t.a(HybridEvent.c.CATCH_EXCEPTION.name(), application != null ? application.getString(ZeusTransformUtils.mapRes(R.string.catch_exception, "string", "catch_exception")) : null);
        nVarArr[7] = t.a(HybridEvent.c.EVENT_REPEATED.name(), application != null ? application.getString(ZeusTransformUtils.mapRes(R.string.event_repeated, "string", "event_repeated")) : null);
        nVarArr[8] = t.a(HybridEvent.c.INVALID_CASE.name(), application != null ? application.getString(ZeusTransformUtils.mapRes(R.string.invalid_case, "string", "invalid_case")) : null);
        e = (Map) ZeusTransformUtils.preCheckCast(ak.c(nVarArr), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private ValidationReport() {
    }

    public final void a(com.bytedance.android.monitorV2.hybridSetting.entity.c cVar) {
        b = cVar;
    }

    public final void a(JSONObject jSONObject) {
        l.d(jSONObject, "jsonObject");
        a(b(jSONObject));
    }

    public final void a(HybridEvent hybridEvent) {
        l.d(hybridEvent, Api.KEY_V1);
        a(b(hybridEvent));
    }

    private final void a(String str) {
        x a2 = new x().z().a();
        ab create = ab.create(v.a("application/json"), str);
        l.b(create, "RequestBody.create(mediaType, jsonString)");
        aa.a aVar = new aa.a();
        com.bytedance.android.monitorV2.hybridSetting.entity.c cVar = b;
        aa c2 = aVar.a(l.a(cVar != null ? cVar.b() : null, c)).a("POST", create).b(UrlUtils.CONTENT_TYPE, "application/json").c();
        l.b(c2, "Request.Builder()\n      …on\")\n            .build()");
        try {
            com.bytedance.android.monitorV2.l.b.a("Validation", "report code " + a2.a(c2).b().c());
        } catch (IOException e2) {
            com.bytedance.android.monitorV2.util.c.a((Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private final String b(JSONObject jSONObject) {
        com.bytedance.android.monitorV2.hybridSetting.entity.c cVar = b;
        com.bytedance.android.monitorV2.util.f.a(jSONObject, Api.KEY_DEVICE_ID, cVar != null ? cVar.f() : null);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "timestamp", System.currentTimeMillis());
        String jSONObject2 = jSONObject.toString();
        l.b(jSONObject2, "jsonObject.toString()");
        return jSONObject2;
    }

    private final String b(HybridEvent hybridEvent) {
        String str = null;
        JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (ZeusTransformUtils.instanceOf(hybridEvent, CommonEvent.class)) {
            jSONObject = ReportDataUtils.a.a((CommonEvent) ZeusTransformUtils.preCheckCast(hybridEvent, CommonEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else if (ZeusTransformUtils.instanceOf(hybridEvent, CustomEvent.class)) {
            jSONObject = ReportDataUtils.a.a((CustomEvent) ZeusTransformUtils.preCheckCast(hybridEvent, CustomEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        JSONObject put = new JSONObject().put("extra", jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "module", "monitor");
        if (HybridEvent.a.EVENT_UPLOAD == hybridEvent.getState().getA() || HybridEvent.a.SAMPLE_THROW == hybridEvent.getState().getA()) {
            com.bytedance.android.monitorV2.util.f.a(jSONObject2, "body", put);
        } else {
            com.bytedance.android.monitorV2.util.f.a(jSONObject2, "body", new JSONObject());
        }
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "ev_type", hybridEvent.getEventType());
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "timestamp", System.currentTimeMillis());
        int i = 1;
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "hit_sample", (Object) Boolean.valueOf(HybridEvent.a.SAMPLE_THROW != hybridEvent.getState().getA()));
        com.bytedance.android.monitorV2.hybridSetting.entity.c cVar = b;
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, Api.KEY_DEVICE_ID, cVar != null ? cVar.f() : null);
        com.bytedance.android.monitorV2.hybridSetting.entity.c cVar2 = b;
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "os", cVar2 != null ? cVar2.c() : null);
        String eventType = hybridEvent.getEventType();
        l.b(put, "body");
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "container_name", a("container_name", eventType, put));
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "container_type", hybridEvent.getD().c);
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "url", a("url", hybridEvent.getEventType(), put));
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "bid", ReportDataUtils.a.a(hybridEvent));
        com.bytedance.android.monitorV2.hybridSetting.entity.c cVar3 = b;
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, Api.KEY_AID, cVar3 != null ? cVar3.a() : null);
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, Api.KEY_SDK_VERSION, "1.5.3-rc.10");
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "sdk_name", "Android Hybrid Monitor");
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "trace_id", hybridEvent.getEventId());
        if (HybridEvent.a.EVENT_UPLOAD != hybridEvent.getState().getA() && HybridEvent.a.EVENT_CREATE != hybridEvent.getState().getA()) {
            i = 0;
        }
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "trace_type", i);
        if (HybridEvent.a.EVENT_TERMINATED == hybridEvent.getState().getA()) {
            HybridEvent.c b2 = hybridEvent.getState().getB();
            if (b2 != null) {
                str = b2.name();
            }
        } else {
            HybridEvent.a a2 = hybridEvent.getState().getA();
            if (a2 != null) {
                str = a2.name();
            }
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(e.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str2 != null) {
            str = str2;
        }
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "trace_content", str);
        String jSONObject3 = jSONObject2.toString();
        l.b(jSONObject3, "jsonObject.toString()");
        return jSONObject3;
    }

    private final String a(String str, String str2, JSONObject jSONObject) {
        String string;
        try {
            if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("url", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("custom", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    string = jSONObject.getJSONObject("extra").getString("url");
                    l.b(string, "result.getJSONObject(\"extra\").getString(\"url\")");
                } else {
                    string = jSONObject.getJSONObject("extra").getJSONObject("nativeBase").getString(str);
                    l.b(string, "result.getJSONObject(\"ex…tiveBase\").getString(key)");
                }
            } else {
                if (!TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("container_name", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                    return "";
                }
                string = jSONObject.getJSONObject("extra").getJSONObject("containerBase").getString(str);
                l.b(string, "result.getJSONObject(\"ex…inerBase\").getString(key)");
            }
            return string;
        } catch (JSONException e2) {
            com.bytedance.android.monitorV2.util.c.a((Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return "";
        }
    }
}
