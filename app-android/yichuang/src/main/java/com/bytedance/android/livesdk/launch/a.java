package com.bytedance.android.livesdk.launch;

import com.bytedance.android.live.core.c.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: LaunchMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static void a(long j, List<String> list, boolean z, Map<String, Long> map, String str, String str2) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("duration", j);
            jSONObject.put("task_exe_thread", z ? "MainThread" : "WorkThread");
            if (list2 != null) {
                Iterator it = list2.iterator();
                String str3 = "";
                while (it.hasNext()) {
                    String str4 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    if (str4 != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str3);
                        sb.append(str3.length() == 0 ? "" : ", ");
                        sb.append(str4);
                        str3 = sb.toString();
                    }
                }
                jSONObject.put("exe_tasks", str3);
            }
            if (map2 != null) {
                Set keySet = map2.keySet();
                JSONObject jSONObject2 = new JSONObject();
                Iterator it2 = keySet.iterator();
                while (it2.hasNext()) {
                    String str5 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite");
                    jSONObject2.put(str5, map2.get(str5));
                }
                jSONObject.put("task_duration", jSONObject2);
            }
            jSONObject.put("exception_task", str);
            jSONObject.put("exception_msg", str2);
            jSONObject.put("duration", j);
        } catch (Exception unused) {
        }
        f.a("ttlive_sdk_launch", j, jSONObject);
    }
}
