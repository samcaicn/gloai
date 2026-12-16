package com.bytedance.android.monitor.util;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: MonitorUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\"\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/monitor/util/MonitorUtils;", "", "()V", "isCustomService", "", "eventType", "", "mapService", "containerType", "biz", "outputFile", "", "data", "Lorg/json/JSONObject;", "com.bytedance.android.livesdk.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.k.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MonitorUtils {
    public static final MonitorUtils a = new MonitorUtils();

    private MonitorUtils() {
    }

    @JvmStatic
    public static final String a(String str, String str2, String str3) {
        l.d(str, "eventType");
        l.d(str2, "containerType");
        if (str3 == null) {
            str3 = "";
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return str;
        }
        switch (str.hashCode()) {
            case -1349088399:
                if (str.equals("custom")) {
                    return "tt" + str3 + "_webview_timing_monitor_custom_service";
                }
                break;
            case -136676079:
                if (str.equals("newcustom")) {
                    return "bd" + str3 + "_hybrid_monitor_custom_service";
                }
                break;
            case 571840923:
                if (str.equals("samplecustom")) {
                    return "bd" + str3 + "_hybrid_monitor_custom_sample_service";
                }
                break;
            case 831602183:
                if (str.equals("containerError")) {
                    return "bd_hybrid_monitor_service_containerError_" + str3;
                }
                break;
        }
        return "bd_hybrid_monitor_service_" + str + '_' + str2 + '_' + str3;
    }

    private final boolean a(String str) {
        return l.a("samplecustom", str) || l.a("newcustom", str) || l.a("custom", str);
    }

    @JvmStatic
    public static final void a(String str, JSONObject jSONObject) {
        l.d(str, "eventType");
        l.d(jSONObject, "data");
        if (a.a(str)) {
            try {
                String optString = jSONObject.getJSONObject("extra").optString("url", "");
                HybridMonitor hybridMonitor = HybridMonitor.getInstance();
                l.b(hybridMonitor, "HybridMonitor.getInstance()");
                File a2 = d.a((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hybridMonitor.getApplication(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "monitor_data_debug");
                if (a2 == null || !a2.exists()) {
                    return;
                }
                d.a(new File(a2, "custom_with_" + Uri.parse(optString).getQueryParameter("bytest_case_id")).getAbsolutePath(), n.a("\n     " + jSONObject + "\n     \n     "), true);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("extra").getJSONObject("nativeBase");
            String string = jSONObject2.getString("navigation_id");
            String optString2 = jSONObject2.optString("url", "");
            HybridMonitor hybridMonitor2 = HybridMonitor.getInstance();
            l.b(hybridMonitor2, "HybridMonitor.getInstance()");
            File a3 = d.a((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hybridMonitor2.getApplication(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "monitor_data_debug");
            if (a3 == null || !a3.exists()) {
                return;
            }
            d.a(new File(a3, string + "_with_" + Uri.parse(optString2).getQueryParameter("bytest_case_id")).getAbsolutePath(), n.a("\n     " + jSONObject + "\n     \n     "), true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
