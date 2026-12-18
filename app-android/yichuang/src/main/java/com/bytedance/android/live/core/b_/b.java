package com.bytedance.android.live.core.b_;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: TraceLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class b {
    public abstract JSONObject a();

    public void a(String str, Map<String, ?> map) {
        Map<String, ?> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str) || map2 == null) {
            return;
        }
        a(str, a(map2));
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        a.c(str, str2);
    }

    public void a(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        a.c(str, a(str, jSONObject, (JSONObject) null));
    }

    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        a.b(str, str2);
    }

    public void b(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        a.b(str, a(str, jSONObject, (JSONObject) null));
    }

    public void b(String str, Map<String, ?> map) {
        Map<String, ?> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str) || map2 == null) {
            return;
        }
        a.b(str, a(str, a(map2), (JSONObject) null));
    }

    public void c(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        a.e(str, str2);
    }

    public void c(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        a.e(str, a(str, jSONObject, (JSONObject) null));
    }

    public void c(String str, Map<String, ?> map) {
        Map<String, ?> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str) || map2 == null) {
            return;
        }
        a.e(str, a(str, a(map2), (JSONObject) null));
    }

    public void a(String str, Throwable th) {
        if (TextUtils.isEmpty(str) || th == null) {
            return;
        }
        a.b(str, th);
    }

    public void a(String str, String str2, Throwable th) {
        if (TextUtils.isEmpty(str) || th == null) {
            return;
        }
        a.b(str, str2, th);
    }

    public void d(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        a.d(str, str2);
    }

    public void d(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        a.d(str, a(str, jSONObject, (JSONObject) null));
    }

    public void b(String str, Throwable th) {
        if (TextUtils.isEmpty(str) || th == null) {
            return;
        }
        a.a(str, th);
    }

    public void a(int i, StackTraceElement[] stackTraceElementArr) {
        a.a(i, "ttlive_exception", stackTraceElementArr);
    }

    public void a(int i, String str, Throwable th) {
        a.a(i, "ttlive_exception", "", th);
    }

    private JSONObject a(Map<String, ?> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            try {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }

    private String a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        JSONObject a2 = a();
        try {
            jSONObject3.put("tag", str);
            if (a2 != null) {
                jSONObject3.put("params", a());
            }
            if (jSONObject2 != null) {
                jSONObject.put("extra", jSONObject2.toString());
            }
            jSONObject3.put("data", jSONObject.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject3.toString();
    }
}
