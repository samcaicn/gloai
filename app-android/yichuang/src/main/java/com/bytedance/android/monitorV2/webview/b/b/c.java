package com.bytedance.android.monitorV2.webview.b.b;

import android.text.TextUtils;
import com.bytedance.android.monitorV2.entity.ContainerInfo;
import com.bytedance.android.monitorV2.util.f;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: WebPerfReportData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends com.bytedance.android.monitorV2.webview.b.a.a {
    private com.bytedance.android.monitorV2.a.b a;
    private long b;
    private long c;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private boolean k;
    private boolean l;
    private JSONObject m;
    private Set<String> n;
    private ContainerInfo o;

    public c(b bVar, String str) {
        super(bVar, str, bVar.c);
        this.a = new com.bytedance.android.monitorV2.a.b("performance") { // from class: com.bytedance.android.monitorV2.webview.b.b.c.1
            @Override // com.bytedance.android.monitorV2.a.a
            public void a(JSONObject jSONObject) {
                f.a(jSONObject, "page_start", c.this.b);
                f.a(jSONObject, "page_finish", c.this.c);
                f.a(jSONObject, "page_progress_100", c.this.f);
                f.a(jSONObject, "show_start", c.this.h);
                f.a(jSONObject, "show_end", c.this.i);
                if (c.this.k) {
                    f.a(jSONObject, "init_time", c.this.j);
                }
                f.a(jSONObject, "inject_js_time", c.this.g);
                f.a(jSONObject, "event_counts", c.this.m);
                f.a(jSONObject, "load_start", c.this.d.c());
                f.a(jSONObject, "is_first_page_started", (Object) Boolean.valueOf(c.this.l));
            }
        };
        this.m = new JSONObject();
        this.n = new HashSet();
    }

    public com.bytedance.android.monitorV2.a.b a() {
        return this.a;
    }

    public void a(boolean z) {
        if (this.b == 0) {
            this.b = System.currentTimeMillis();
        }
        this.l = z;
    }

    public void b() {
        if (this.c == 0) {
            this.c = System.currentTimeMillis();
        }
    }

    public void a(long j) {
        this.g = j;
    }

    public void c() {
        this.h = System.currentTimeMillis();
    }

    public void d() {
        this.i = System.currentTimeMillis();
    }

    public void a(int i) {
        if (i == 100 && this.f == 0) {
            this.f = System.currentTimeMillis();
        }
    }

    public void a(ContainerInfo containerInfo) {
        this.o = containerInfo;
    }

    public void a(String str) {
        long j;
        if (this.d.c() != 0) {
            this.k = true;
            try {
                j = Long.parseLong(str);
            } catch (NumberFormatException e) {
                com.bytedance.android.monitorV2.util.c.a(e);
                j = 0;
            }
            long c = j - this.d.c();
            this.j = c;
            if (c < 0) {
                this.j = 0L;
            }
            com.bytedance.android.monitorV2.l.b.a("WebPerfReportData", " updateMonitorInitTimeData : " + this.j);
        }
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f.a(this.m, str, f.a(this.m, str) + 1);
        this.n.add(str);
        com.bytedance.android.monitorV2.l.b.a("WebPerfReportData", "addCount: " + str);
    }

    public long e() {
        return this.b;
    }
}
