package com.bytedance.android.live.core.monitor;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.base.a_;
import com.bytedance.android.livehostapi.platform.IHostMonitor;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveSlardarMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f {
    private static void a(String str, String str2, int i, JSONObject jSONObject, JSONObject jSONObject2) {
    }

    public static void a(String str, String str2, float f) {
        if (a() == null) {
            return;
        }
        a().monitorDirectOnTimer(str, str2, f);
    }

    public static void a(String str, String str2, JSONObject jSONObject) {
        if (a() == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(NotificationCompat.CATEGORY_SERVICE, str2);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        a().monitorCommonLog(str, jSONObject);
    }

    public static void a(String str, int i, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (a() == null) {
            return;
        }
        a(str, i, a((Map<String, Object>) map2));
    }

    public static void a(String str, int i, JSONObject jSONObject) {
        if (a() == null) {
            return;
        }
        JSONObject a2 = a(jSONObject);
        a("monitorStatus", str, i, a2);
        a().monitorStatusRate(str, i, a2);
    }

    public static void a(String str, long j, JSONObject jSONObject) {
        JSONObject a2 = a(j);
        JSONObject a3 = a(jSONObject);
        a("monitorDuration", str, 0, a2, a3);
        a(str, a2, a3);
    }

    private static void a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (a() == null) {
            return;
        }
        a().monitorDuration(str, jSONObject, jSONObject2);
    }

    public static void a(String str, int i, long j) {
        a(str, i, a(j), (JSONObject) null);
    }

    public static void b(String str, int i, JSONObject jSONObject) {
        a(str, i, (JSONObject) null, jSONObject);
    }

    public static void a(String str, int i, long j, Map<String, Object> map) {
        a(str, i, a(j), a((Map<String, Object>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite")));
    }

    public static void a(String str, int i, long j, JSONObject jSONObject) {
        a(str, i, a(j), jSONObject);
    }

    public static void a(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        if (a() == null) {
            return;
        }
        JSONObject a2 = a(jSONObject2);
        a("monitorStatusAndDuration", str, i, jSONObject, a2);
        a().monitorStatusAndDuration(str, i, jSONObject, a2);
    }

    public static void a(Throwable th, String str) {
        if (a() == null) {
            return;
        }
        a().ensureNotReachHere(th, str);
    }

    private static IHostMonitor a() {
        return (IHostMonitor) ZeusTransformUtils.preCheckCast(a.a(IHostMonitor.class), IHostMonitor.class, "com.byted.broadcast.lite");
    }

    private static JSONObject a(long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", j);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private static JSONObject a(Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            try {
                jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }

    private static JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("tag", "ttlive_sdk");
            jSONObject2.put("ttlive_sdk_version", String.valueOf(2114));
            if (jSONObject != null) {
                jSONObject2.put("extra", jSONObject);
            }
        } catch (JSONException e) {
            e.printStackTrace();
            Logger.e("LiveSlardarMonitor", e.getMessage());
        }
        return jSONObject2;
    }

    private static void a(String str, String str2, int i, JSONObject jSONObject) {
        a(str, str2, i, null, jSONObject);
    }

    public static void c(String str, int i, JSONObject jSONObject) {
        if (a() == null) {
            return;
        }
        a().monitorStatusRate(str, i, jSONObject);
    }
}
