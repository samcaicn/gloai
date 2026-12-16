package com.bytedance.android.monitor.webview.a;

import android.net.Uri;
import android.webkit.WebView;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.util.e;
import com.bytedance.android.monitor.webview.i;
import org.json.JSONObject;

/* compiled from: AbData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private long a;

    public void a(String str) {
        if (HybridMonitor.getInstance().isAbTestEnable()) {
            this.a = System.currentTimeMillis();
        }
    }

    public void a(WebView webView, String str) {
        if (HybridMonitor.getInstance().isAbTestEnable()) {
            long j = this.a;
            if (j != 0) {
                long currentTimeMillis = System.currentTimeMillis() - j;
                if (currentTimeMillis > 0) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        Uri parse = Uri.parse(str);
                        e.a(jSONObject, "url", parse.toString());
                        e.a(jSONObject, "host", parse.getHost());
                        e.a(jSONObject, "path", parse.getPath());
                        e.a(jSONObject, "hybrid_monitor_switch", "false");
                        e.a(jSONObject, "js_inject_switch", "false");
                        e.a(jSONObject, "container_type", HotsoonAd.AdType.TYPE_WEB);
                        JSONObject jSONObject2 = new JSONObject();
                        e.a(jSONObject2, "web_page_cost", currentTimeMillis);
                        i.a().a(webView, str, "performance_test", jSONObject.toString(), jSONObject2.toString(), null, Room.USER_FROM_TIMELINE);
                        i.a().a(webView);
                        this.a = 0L;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
}
