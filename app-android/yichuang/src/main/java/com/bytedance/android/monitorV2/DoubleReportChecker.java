package com.bytedance.android.monitorV2;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.monitorV2.entity.ContainerCommon;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.apm.ApmAgent;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: DoubleReportChecker.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u001e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013J\u001e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0018\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/monitorV2/DoubleReportChecker;", "", "()V", "method", "Ljava/lang/reflect/Method;", "getMethod", "()Ljava/lang/reflect/Method;", "setMethod", "(Ljava/lang/reflect/Method;)V", "reportAllCase", "", "eventName", "", "bid", "reportAllCaseBeforeSample", "reportPvCase", "data", "Lcom/bytedance/android/monitorV2/base/IReportData;", "hitSample", "", "reportPvEventCase", "Lcom/bytedance/android/monitorV2/event/CommonEvent;", "reportSampleCase", "reportSampleCaseBeforeSend", "reportSlardar", "reportTea", Api.COL_PARAM, "Lorg/json/JSONObject;", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DoubleReportChecker {
    public static final DoubleReportChecker a = new DoubleReportChecker();
    private static Method b;

    static {
        try {
            b = ZeusTransformUtils.forName("com.ss.android.common.lib.AppLogNewUtils", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getMethod("onEventV3", String.class, JSONObject.class);
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    private DoubleReportChecker() {
    }

    public final void a(CommonEvent commonEvent, String str, boolean z) {
        String c;
        l.d(commonEvent, "data");
        l.d(str, "bid");
        HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
        l.b(hybridMultiMonitor, "HybridMultiMonitor.getInstance()");
        com.bytedance.android.monitorV2.j.g hybridSettingManager = hybridMultiMonitor.getHybridSettingManager();
        l.b(hybridSettingManager, "HybridMultiMonitor.getIn…ce().hybridSettingManager");
        com.bytedance.android.monitorV2.hybridSetting.entity.e c2 = hybridSettingManager.c();
        l.b(c2, "HybridMultiMonitor.getIn…bridSettingManager.switch");
        if (c2.g() && l.a("navigationStart", commonEvent.getEventType())) {
            JSONObject jSONObject = new JSONObject();
            if (commonEvent.getD() == null || commonEvent.getF() == null) {
                return;
            }
            JSONObject a2 = commonEvent.getD().a();
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "url", com.bytedance.android.monitorV2.util.f.c(a2, "url"));
            String c3 = com.bytedance.android.monitorV2.util.f.c(a2, "container_type");
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "engine_type", c3);
            if (l.a("lynx", c3)) {
                c = com.bytedance.android.monitorV2.util.f.c(a2, "lynx_version");
            } else {
                c = l.a(HotsoonAd.AdType.TYPE_WEB, c3) ? com.bytedance.android.monitorV2.util.f.c(a2, "web_version") : "";
            }
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "engine_version", c);
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "native_page", com.bytedance.android.monitorV2.util.f.c(a2, "native_page"));
            com.bytedance.android.monitorV2.util.f.a(jSONObject, Api.KEY_SDK_VERSION, com.bytedance.android.monitorV2.util.f.c(a2, Api.KEY_SDK_VERSION));
            ContainerCommon i = commonEvent.getF();
            JSONObject a3 = i != null ? i.a() : null;
            com.bytedance.android.monitorV2.util.f.a(jSONObject, ILiveRoomPlayFragment.ENTER_ROOM_SCHEME, com.bytedance.android.monitorV2.util.f.c(a3, ILiveRoomPlayFragment.ENTER_ROOM_SCHEME));
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "container_name", com.bytedance.android.monitorV2.util.f.c(a3, "container_name"));
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "container_version", com.bytedance.android.monitorV2.util.f.c(a3, "container_version"));
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "bid", str);
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "is_hybrid_sample", z ? 1 : 0);
            HybridMultiMonitor hybridMultiMonitor2 = HybridMultiMonitor.getInstance();
            l.b(hybridMultiMonitor2, "HybridMultiMonitor.getInstance()");
            com.bytedance.android.monitorV2.j.g hybridSettingManager2 = hybridMultiMonitor2.getHybridSettingManager();
            l.b(hybridSettingManager2, "HybridMultiMonitor.getIn…ce().hybridSettingManager");
            com.bytedance.android.monitorV2.hybridSetting.entity.c f = hybridSettingManager2.f();
            if (f != null) {
                com.bytedance.android.monitorV2.util.f.a(jSONObject, "origin_appid", f.a());
            }
            a("bd_hybrid_monitor_pv", jSONObject);
        }
    }

    public final void a(String str, String str2) {
        l.d(str, "eventName");
        l.d(str2, "bid");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && com.bytedance.android.monitorV2.util.b.c(str2)) {
            JSONObject jSONObject = new JSONObject();
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "event_name", str);
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "bid", str2);
            a("hybridmonitor_report_all", jSONObject);
            d(str, str2);
        }
    }

    public final void b(String str, String str2) {
        l.d(str, "eventName");
        l.d(str2, "bid");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && com.bytedance.android.monitorV2.util.b.c(str2)) {
            JSONObject jSONObject = new JSONObject();
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "event_name", str);
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "bid", str2);
            a("hybridmonitor_report_sample", jSONObject);
        }
    }

    public final void c(String str, String str2) {
        l.d(str, "eventName");
        l.d(str2, "bid");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && com.bytedance.android.monitorV2.util.b.c(str2)) {
            JSONObject jSONObject = new JSONObject();
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "event_name", str);
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "bid", str2);
            a("hybridmonitor_report_sample_before_send", jSONObject);
        }
    }

    private final void d(String str, String str2) {
        ApmAgent.monitorEvent("bd_hybrid_monitor_service_all_in_one", (JSONObject) null, (JSONObject) null, new JSONObject("{\"extra\":{\"client_category\":{\"bid\":\"" + str2 + "\",\"event_type\":\"" + str + "\"},\"client_extra\":{\"event_name\":\"hybridmonitor_report_all\"},\"ev_type\":\"custom\"}}"));
    }

    private final void a(String str, JSONObject jSONObject) {
        Method method = b;
        if (method == null || method == null) {
            return;
        }
        try {
            method.invoke(null, str, jSONObject);
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }
}
