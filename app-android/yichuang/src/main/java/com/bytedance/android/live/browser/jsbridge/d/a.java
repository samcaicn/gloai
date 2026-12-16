package com.bytedance.android.live.browser.jsbridge.d;

import com.bytedance.android.live.core.monitor.e;
import com.bytedance.ies.web.a.d;
import com.bytedance.ies.web.a.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: LiveMonitorPageMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements d {

    /* renamed from: a, reason: collision with root package name */
    private WeakReference<InterfaceC0082a> f2561a;

    /* compiled from: LiveMonitorPageMethod.java */
    /* renamed from: com.bytedance.android.live.browser.jsbridge.d.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface InterfaceC0082a {
        void a(long j);

        void a(String str);

        void b(String str, Object obj);

        void f_();
    }

    public a(WeakReference<InterfaceC0082a> weakReference) {
        this.f2561a = weakReference;
    }

    public void call(h hVar, JSONObject jSONObject) throws Exception {
        if (hVar.d != null) {
            InterfaceC0082a interfaceC0082a = (InterfaceC0082a) ZeusTransformUtils.preCheckCast(this.f2561a.get(), InterfaceC0082a.class, "com.byted.broadcast.lite");
            String optString = hVar.d.optString("type");
            optString.hashCode();
            if (optString.equals("charge")) {
                interfaceC0082a.a(e.a("ttlive_charge_open_fe_detail"));
            } else if (optString.equals("cashdesk")) {
                interfaceC0082a.a(e.a("ttlive_charge_open_check_fe_detail"));
            }
            if (hVar.d.has("args")) {
                JSONObject optJSONObject = hVar.d.optJSONObject("args");
                if (optJSONObject.has("first_loaded")) {
                    interfaceC0082a.f_();
                }
                if (optJSONObject.has("blank_duration")) {
                    long optLong = optJSONObject.optLong("blank_duration");
                    interfaceC0082a.b("blank_duration", Long.valueOf(optLong));
                    interfaceC0082a.a(optLong);
                }
                if (optJSONObject.has("interactive_duration")) {
                    interfaceC0082a.b("interactive_duration", Long.valueOf(optJSONObject.optLong("interactive_duration")));
                }
                if (optJSONObject.has("finished_duration")) {
                    interfaceC0082a.b("finished_duration", Long.valueOf(optJSONObject.optLong("finished_duration")));
                }
            }
        }
    }
}
