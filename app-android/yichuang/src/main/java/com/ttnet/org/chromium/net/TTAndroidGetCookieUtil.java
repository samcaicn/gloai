package com.ttnet.org.chromium.net;

import com.ttnet.org.chromium.base.annotations.JNINamespace;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.CookieHandler;
import java.net.URI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@JNINamespace("net")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TTAndroidGetCookieUtil {
    public static String getCookieHeader(String str) {
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder();
        try {
            CookieHandler cookieHandler = CookieHandler.getDefault();
            Map<String, List<String>> map = cookieHandler != null ? cookieHandler.get(new URI(str), hashMap) : null;
            if (map != null && map.size() > 0) {
                Iterator<Map.Entry<String, List<String>>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    if ("Cookie".equalsIgnoreCase((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")) && !((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, "com.byted.broadcast.lite")).isEmpty()) {
                        int i = 0;
                        Iterator it2 = ((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, "com.byted.broadcast.lite")).iterator();
                        while (it2.hasNext()) {
                            String str2 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite");
                            if (i > 0) {
                                sb.append("; ");
                            }
                            sb.append(str2);
                            i++;
                        }
                    }
                }
            }
            return sb.toString();
        } catch (Exception unused) {
            return sb.toString();
        }
    }
}
