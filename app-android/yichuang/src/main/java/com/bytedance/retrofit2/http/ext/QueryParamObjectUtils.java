package com.bytedance.retrofit2.http.ext;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class QueryParamObjectUtils {
    private QueryParamObjectUtils() {
    }

    public static void addQuery(StringBuilder sb, String str, String str2) {
        try {
            if (str == null) {
                throw new IllegalArgumentException("Query param name must not be null.");
            }
            sb.append(sb.length() > 0 ? '&' : '?');
            String encode = URLEncoder.encode(str, "UTF-8");
            String encode2 = URLEncoder.encode(str2, "UTF-8");
            if (encode2 != null && !encode2.isEmpty()) {
                sb.append(encode);
                sb.append('=');
                sb.append(encode2);
                return;
            }
            sb.append(encode);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Unable to convert query parameter \"" + str + "\" value to UTF-8: " + str2, e);
        }
    }
}
