package com.bytedance.android.monitor.webview.c.b;

import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.util.e;
import com.bytedance.android.monitor.webview.i;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: WebPerfReportData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends com.bytedance.android.monitor.webview.c.a.c {
    private com.bytedance.android.monitor.webview.c.a.a a;
    private long b;
    private long c;
    private long e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private boolean k;
    private JSONObject l;
    private Set<String> m;

    public c(b bVar, String str) {
        super(bVar, str, bVar.c);
        this.a = new com.bytedance.android.monitor.webview.c.a.a("performance") { // from class: com.bytedance.android.monitor.webview.c.b.c.1
            {
                d();
            }

            @Override // com.bytedance.android.monitor.webview.c.a.a
            public void b() {
                e();
            }

            @Override // com.bytedance.android.monitor.b.a
            public void a(JSONObject jSONObject) {
                e.a(jSONObject, "page_start", c.this.b);
                e.a(jSONObject, "page_finish", c.this.c);
                e.a(jSONObject, "page_progress_100", c.this.e);
                e.a(jSONObject, "show_start", c.this.h);
                e.a(jSONObject, "show_end", c.this.i);
                if (c.this.k) {
                    e.a(jSONObject, "init_time", c.this.j);
                }
                e.a(jSONObject, "inject_js_time", c.this.g);
                e.a(jSONObject, "event_counts", c.this.l);
                e.a(jSONObject, "load_start", c.this.d.e());
            }
        };
        this.l = new JSONObject();
        this.m = new HashSet();
    }

    public Set<String> l() {
        return this.m;
    }

    @Override // com.bytedance.android.monitor.webview.c.a.c, com.bytedance.android.monitor.b.g
    /* renamed from: k */
    public com.bytedance.android.monitor.webview.c.a.a getC() {
        return this.a;
    }

    public void m() {
        if (this.b == 0) {
            this.b = System.currentTimeMillis();
        }
    }

    public void n() {
        if (this.c == 0) {
            long currentTimeMillis = System.currentTimeMillis();
            this.c = currentTimeMillis;
            long j = currentTimeMillis - this.b;
            this.f = j;
            if (j < 0) {
                this.f = 0L;
            }
            if (HybridMonitor.getInstance().isAbTestEnable()) {
                i.a().b((WebView) ZeusTransformUtils.preCheckCast(this.d.b().get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.f);
            }
        }
    }

    public void a(long j) {
        this.g = j;
    }

    public void o() {
        this.h = System.currentTimeMillis();
    }

    public void p() {
        this.i = System.currentTimeMillis();
    }

    public void a(int i) {
        if (i == 100 && this.e == 0) {
            this.e = System.currentTimeMillis();
        }
    }

    public void a(String str) {
        if (this.d.e() != 0) {
            this.k = true;
            long parseLong = Long.parseLong(str) - this.d.e();
            this.j = parseLong;
            if (parseLong < 0) {
                this.j = 0L;
            }
            com.bytedance.android.monitor.h.b.a("WebPerfReportData", " updateMonitorInitTimeData : " + this.j);
        }
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        e.a(this.l, str, e.a(this.l, str) + 1);
        this.m.add(str);
        com.bytedance.android.monitor.h.b.a("WebPerfReportData", "addCount: " + str);
    }
}
