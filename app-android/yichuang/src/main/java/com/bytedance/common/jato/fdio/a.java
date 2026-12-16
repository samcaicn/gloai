package com.bytedance.common.jato.fdio;

import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.e;
import org.json.JSONObject;

/* compiled from: FDIOMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static void a(final String str) {
        e.b().execute(new Runnable() { // from class: com.bytedance.common.jato.fdio.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (Jato.isDebug()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("collect_or_preload", str);
                    e.a().monitorDuration("fdio_monitor_3", jSONObject, null);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static void b(final String str) {
        e.b().execute(new Runnable() { // from class: com.bytedance.common.jato.fdio.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (Jato.isDebug()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("collect_reason", str);
                    e.a().monitorDuration("fdio_monitor_3", jSONObject, null);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static void a(final int i, final int i2) {
        e.b().execute(new Runnable() { // from class: com.bytedance.common.jato.fdio.a.3
            @Override // java.lang.Runnable
            public void run() {
                if (Jato.isDebug()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("collect_sample_page_size", i);
                    jSONObject.put("collect_all_page_size", i2);
                    e.a().monitorDuration("fdio_monitor_3", jSONObject, null);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static void b(final int i, final int i2) {
        e.b().execute(new Runnable() { // from class: com.bytedance.common.jato.fdio.a.4
            @Override // java.lang.Runnable
            public void run() {
                if (Jato.isDebug()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("preload_sample_page_size", i);
                    jSONObject.put("preload_all_page_size", i2);
                    e.a().monitorDuration("fdio_monitor_3", jSONObject, null);
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static void a(final int i) {
        e.b().execute(new Runnable() { // from class: com.bytedance.common.jato.fdio.a.5
            @Override // java.lang.Runnable
            public void run() {
                if (!Jato.isDebug() && i >= 0) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("preload_time_cost", i);
                        e.a().monitorDuration("fdio_monitor_3", jSONObject, null);
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    public static void b(final int i) {
        e.b().execute(new Runnable() { // from class: com.bytedance.common.jato.fdio.a.6
            @Override // java.lang.Runnable
            public void run() {
                if (Jato.isDebug()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("is_mincore_valid", i);
                    e.a().monitorDuration("fdio_monitor_3", jSONObject, null);
                } catch (Throwable unused) {
                }
            }
        });
    }
}
