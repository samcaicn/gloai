package com.bytedance.android.monitorV2.j;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.monitorV2.constant.MonitorGlobalSp;
import com.bytedance.common.utility.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AbsRestoreRequestService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a implements h {
    protected com.bytedance.android.monitorV2.hybridSetting.entity.c b;
    protected String a = "ISettingRequestService";
    private long c = 0;

    public a(com.bytedance.android.monitorV2.hybridSetting.entity.c cVar) {
        this.b = cVar;
    }

    @Override // com.bytedance.android.monitorV2.j.h
    public com.bytedance.android.monitorV2.hybridSetting.entity.d a() {
        String a = MonitorGlobalSp.a("monitor_setting_response", "");
        this.c = MonitorGlobalSp.a("monitor_setting_response_fetch_time", 0L);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        return com.bytedance.android.monitorV2.util.b.a(a);
    }

    @Override // com.bytedance.android.monitorV2.j.h
    public long b() {
        return this.c;
    }

    public com.bytedance.android.monitorV2.hybridSetting.entity.d a(String str) {
        try {
            if (a(new JSONObject(str))) {
                com.bytedance.android.monitorV2.l.b.a(this.a, "monitor setting request: succeeded");
                com.bytedance.android.monitorV2.hybridSetting.entity.d a = com.bytedance.android.monitorV2.util.b.a(str);
                MonitorGlobalSp.b("monitor_setting_response", str);
                String f = this.b.f();
                if (!TextUtils.isEmpty(f) && !Room.USER_FROM_TIMELINE.equals(f)) {
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    this.c = currentTimeMillis;
                    MonitorGlobalSp.b("monitor_setting_response_fetch_time", currentTimeMillis);
                }
                return a;
            }
            com.bytedance.android.monitorV2.l.b.a(this.a, "monitor setting request: failed, checking sp...");
            String a2 = MonitorGlobalSp.a("monitor_setting_response", "");
            if (StringUtils.isEmpty(a2)) {
                return null;
            }
            return com.bytedance.android.monitorV2.util.b.a(a2);
        } catch (JSONException e) {
            com.bytedance.android.monitorV2.util.c.a(e);
            com.bytedance.android.monitorV2.l.b.a(this.a, "monitor setting request: failed, checking sp...");
            String a3 = MonitorGlobalSp.a("monitor_setting_response", "");
            if (StringUtils.isEmpty(a3)) {
                return null;
            }
            return com.bytedance.android.monitorV2.util.b.a(a3);
        }
    }

    private static boolean a(JSONObject jSONObject) {
        return jSONObject != null && com.bytedance.android.monitorV2.util.f.a(jSONObject, "errno") == 200;
    }
}
