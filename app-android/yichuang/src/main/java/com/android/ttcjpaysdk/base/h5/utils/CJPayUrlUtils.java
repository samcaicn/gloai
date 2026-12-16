package com.android.ttcjpaysdk.base.h5.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: CJPayUrlUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/utils/CJPayUrlUtils;", "", "()V", "appendUrlParamsToScheme", "", "schemeUrl", "params", "", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayUrlUtils {
    public static final CJPayUrlUtils INSTANCE = new CJPayUrlUtils();

    private CJPayUrlUtils() {
    }

    @JvmStatic
    public static final String appendUrlParamsToScheme(String schemeUrl, Map<String, String> params) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        l.d(map, "params");
        StringBuilder sb = new StringBuilder(schemeUrl);
        if (schemeUrl != null && n.c((CharSequence) ZeusTransformUtils.preCheckCast(schemeUrl, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("?", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
            sb.append("&");
        } else {
            sb.append("?");
        }
        try {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite");
                sb.append(str);
                sb.append("=");
                sb.append(URLEncoder.encode(str2, "UTF-8"));
                sb.append("&");
            }
            String substring = sb.substring(0, sb.length() - 1);
            l.b(substring, "urlStringBuilder.substri…StringBuilder.length - 1)");
            return substring;
        } catch (Exception unused) {
            return schemeUrl != null ? schemeUrl : "";
        }
    }
}
