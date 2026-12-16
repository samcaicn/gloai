package com.bytedance.a.a;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;

/* compiled from: UrlUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    static int f939a = 1;

    public static String a(String str, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (!TextUtils.isDigitsOnly(str) && map2 != null && !map2.isEmpty()) {
            if (str.indexOf("?") < 0) {
                str = str + "?";
            }
            if (str.endsWith("?")) {
                str = str + a("sdk_version", "UTF-8") + "=" + a(String.valueOf(f939a), "UTF-8");
            } else {
                str = str + "&" + a("sdk_version", "UTF-8") + "=" + a(String.valueOf(f939a), "UTF-8");
            }
            if (map2 != null && map2.size() > 0) {
                Iterator it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    if (map2.get(entry.getKey()) != null) {
                        if (str.endsWith("?")) {
                            str = str + a(entry.getKey().toString(), "UTF-8") + "=" + a(((String) ZeusTransformUtils.preCheckCast(map2.get(entry.getKey()), String.class, "com.byted.broadcast.lite")).toString(), "UTF-8");
                        } else {
                            str = str + "&" + a(entry.getKey().toString(), "UTF-8") + "=" + a(((String) ZeusTransformUtils.preCheckCast(map2.get(entry.getKey()), String.class, "com.byted.broadcast.lite")).toString(), "UTF-8");
                        }
                    }
                }
            }
        }
        return str;
    }

    private static String a(String str, String str2) {
        if (str2 == null) {
            str2 = "UTF-8";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
