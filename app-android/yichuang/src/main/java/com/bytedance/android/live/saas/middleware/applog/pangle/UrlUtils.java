package com.bytedance.android.live.saas.middleware.applog.pangle;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class UrlUtils {
    public static String addParamsToURL(String str, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (!TextUtils.isDigitsOnly(str) && map2 != null && !map2.isEmpty()) {
            if (str.indexOf("?") < 0) {
                str = str + "?";
            }
            if (str.endsWith("?")) {
                str = str + encode("sdk_version", "UTF-8") + "=" + encode(String.valueOf(400), "UTF-8");
            } else {
                str = str + "&" + encode("sdk_version", "UTF-8") + "=" + encode(String.valueOf(400), "UTF-8");
            }
            if (map2 != null && map2.size() > 0) {
                Iterator it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    if (map2.get(entry.getKey()) != null) {
                        if (str.endsWith("?")) {
                            str = str + encode(entry.getKey().toString(), "UTF-8") + "=" + encode(((String) ZeusTransformUtils.preCheckCast(map2.get(entry.getKey()), String.class, "com.byted.broadcast.lite")).toString(), "UTF-8");
                        } else {
                            str = str + "&" + encode(entry.getKey().toString(), "UTF-8") + "=" + encode(((String) ZeusTransformUtils.preCheckCast(map2.get(entry.getKey()), String.class, "com.byted.broadcast.lite")).toString(), "UTF-8");
                        }
                    }
                }
            }
        }
        return str;
    }

    private static String encode(String str, String str2) {
        if (str2 == null) {
            str2 = "UTF-8";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static String sanitizeUrl(String str) {
        if (str == null) {
            return null;
        }
        try {
            URL url = new URL(str);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(url.getProtocol());
            stringBuffer.append("://");
            stringBuffer.append(url.getHost());
            if (url.getPort() != -1) {
                stringBuffer.append(":");
                stringBuffer.append(url.getPort());
            }
            stringBuffer.append(url.getPath());
            return stringBuffer.toString();
        } catch (MalformedURLException unused) {
            return null;
        }
    }
}
