package com.apmplus.sdk.cloudmessage.a.b_;

import android.text.TextUtils;
import com.apmplus.sdk.cloudmessage.SDKCloudManager;
import com.apmplus.sdk.cloudmessage.b.d;
import com.apmplus.sdk.cloudmessage.b.f;
import com.monitor.cloudmessage.f.b_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AlogUploadService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a {

    /* compiled from: AlogUploadService.java */
    /* renamed from: com.apmplus.sdk.cloudmessage.a.b_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface InterfaceC0050a {
        void a(boolean z, int i, Exception exc, JSONObject jSONObject);
    }

    public static boolean a(String str, String str2, String str3, List<String> list, JSONObject jSONObject, InterfaceC0050a interfaceC0050a) {
        d a2;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        InterfaceC0050a interfaceC0050a2 = (InterfaceC0050a) ZeusTransformUtils.wrapperContextForParams(interfaceC0050a, InterfaceC0050a.class, "com.byted.broadcast.lite");
        try {
            SDKCloudManager.getInstance();
            f a3 = SDKCloudManager.getSDKCloud(str).getCloudMessageManager().f.a((String) ZeusTransformUtils.preCheckCast(b.a(str).c.getCloudUserUploadUrls().get(0), String.class, "com.byted.broadcast.lite"), "UTF-8");
            a3.a("aid", str);
            a3.a("device_id", str2);
            if (b.a(str).c.getDynamicParams() != null) {
                a3.a("user_id", b.a(str).c.getDynamicParams().getUserId());
            }
            a3.a("os", "Android");
            a3.a("process_name", str3);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                File file = new File((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
                if (file.exists()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("logtype", "alog");
                    hashMap.put("env", "params.txt");
                    a3.a(file.getName(), file, (String) null, "binary", hashMap);
                }
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("filetype", "common_params");
            hashMap2.put("logtype", "env");
            String jSONObject2 = jSONObject == null ? null : jSONObject.toString();
            if (TextUtils.isEmpty(jSONObject2)) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("defaultData", "none commonParams");
                } catch (JSONException unused) {
                }
                jSONObject2 = jSONObject3.toString();
            }
            a3.a("params.txt", jSONObject2, "text/plain", hashMap2);
            a2 = a3.a();
            try {
            } catch (JSONException e) {
                interfaceC0050a2.a(false, 7, e, null);
            }
        } catch (IOException e2) {
            interfaceC0050a2.a(false, 8, e2, null);
        } catch (Exception e3) {
            interfaceC0050a2.a(false, 13, e3, null);
        }
        if (a2.f915c == null) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("ALOG_UPLOAD_RESPONSE", "null");
            jSONObject4.put("ALOG_UPLOAD_STATUS", a2.f913a);
            interfaceC0050a2.a(false, 11, null, jSONObject4);
            return false;
        }
        JSONObject jSONObject5 = new JSONObject(new String(a2.f915c));
        int optInt = jSONObject5.optInt("errno", -1);
        if (optInt == 200) {
            interfaceC0050a2.a(true, -1, null, jSONObject5);
            return true;
        }
        JSONObject jSONObject6 = new JSONObject();
        jSONObject6.put("info", optInt);
        interfaceC0050a2.a(false, 6, null, jSONObject6);
        return false;
    }
}
