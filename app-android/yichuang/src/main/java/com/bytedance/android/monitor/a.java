package com.bytedance.android.monitor;

import android.os.Looper;
import com.bytedance.android.monitor.entity.c;
import com.bytedance.android.monitor.executor.MonitorExecutor;
import com.bytedance.android.monitor.webview.h;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: CustomMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private com.bytedance.android.monitor.webview.a a = new h();

    public void a(com.bytedance.android.monitor.webview.a aVar) {
        this.a = (com.bytedance.android.monitor.webview.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public com.bytedance.android.monitor.webview.a a() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z) {
        a(str, str2, str3, jSONObject, jSONObject2, jSONObject3, jSONObject4, z, this.a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, boolean z, com.bytedance.android.monitor.webview.a aVar) {
        a(new c.a(str3).a(str).b(str2).a(jSONObject).b(jSONObject2).c(jSONObject3).e(jSONObject4).a(z).a((com.bytedance.android.monitor.webview.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.monitor.webview.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(final com.bytedance.android.monitor.entity.c cVar) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            MonitorExecutor.a.a().submit(new Runnable() { // from class: com.bytedance.android.monitor.a.1
                @Override // java.lang.Runnable
                public void run() {
                    b.a(cVar);
                }
            });
        } else {
            b.a(cVar);
        }
    }
}
