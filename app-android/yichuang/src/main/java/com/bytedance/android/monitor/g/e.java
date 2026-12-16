package com.bytedance.android.monitor.g;

import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: HybridMonitorMappingService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class e extends b implements com.bytedance.android.monitor.a.d {
    private static Map<String, String> b;
    private static volatile com.bytedance.android.monitor.a.d c;
    private String a;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        hashMap.put("pv", String.format("tt%s_webview_timing_monitor_pv_service", "live"));
        b.put("overview", String.format("tt%s_webview_timing_monitor_overview_service", "live"));
        b.put("performance", String.format("tt%s_webview_timing_monitor_performance_service", "live"));
        b.put("resource", String.format("tt%s_webview_timing_monitor_resource_service", "live"));
        b.put(PlayerMonitorEvent.LEVEL_ERROR, String.format("tt%s_webview_timing_monitor_error_service", "live"));
        b.put("diff", String.format("tt%s_webview_timing_monitor_diff_service", "live"));
        b.put("custom", String.format("tt%s_webview_timing_monitor_custom_service", "live"));
        b.put("newcustom", String.format("bd%s_hybrid_monitor_custom_service", "live"));
    }

    private e() {
    }

    public static com.bytedance.android.monitor.a.d b() {
        if (c == null) {
            synchronized (e.class) {
                if (c == null) {
                    c = new e();
                }
            }
        }
        return c;
    }

    @Override // com.bytedance.android.monitor.a.d
    public void a(String str) {
        this.a = str;
        c();
    }

    private void c() {
        b.clear();
        b.put("pv", String.format("tt%s_webview_timing_monitor_pv_service", this.a));
        b.put("overview", String.format("tt%s_webview_timing_monitor_overview_service", this.a));
        b.put("performance", String.format("tt%s_webview_timing_monitor_performance_service", this.a));
        b.put("resource", String.format("tt%s_webview_timing_monitor_resource_service", this.a));
        b.put(PlayerMonitorEvent.LEVEL_ERROR, String.format("tt%s_webview_timing_monitor_error_service", this.a));
        b.put("diff", String.format("tt%s_webview_timing_monitor_diff_service", this.a));
        b.put("custom", String.format("tt%s_webview_timing_monitor_custom_service", this.a));
        b.put("newcustom", String.format("bd%s_hybrid_monitor_custom_service", this.a));
    }

    @Override // com.bytedance.android.monitor.a.d
    public String b(String str) {
        String str2 = (String) ZeusTransformUtils.preCheckCast(b.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return (str2 == null || str2.length() == 0) ? str : str2;
    }
}
