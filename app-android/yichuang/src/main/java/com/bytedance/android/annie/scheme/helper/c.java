package com.bytedance.android.annie.scheme.helper;

import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.annie.service.alog.ALogger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: ParsingUriParamHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {
    public static boolean a(Uri uri, String str) {
        if (uri != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return uri.getQueryParameter(str) != null;
                }
            } catch (Throwable th) {
                ALogger.f1693a.a("ParsingUriParamHelper", th);
            }
        }
        return false;
    }

    public static boolean a(Map<String, String> map, String str) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return map2.containsKey(str);
        } catch (Throwable th) {
            ALogger.f1693a.a("ParsingUriParamHelper", th);
            return false;
        }
    }

    public static String b(Uri uri, String str) {
        if (uri != null && !TextUtils.isEmpty(str)) {
            try {
                return uri.getQueryParameter(str);
            } catch (Throwable th) {
                ALogger.f1693a.a("ParsingUriParamHelper", th);
            }
        }
        return null;
    }

    public static String b(Map<String, String> map, String str) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 != null && !TextUtils.isEmpty(str)) {
            try {
                return (String) ZeusTransformUtils.preCheckCast(map2.get(str), String.class, "com.byted.broadcast.lite");
            } catch (Throwable th) {
                ALogger.f1693a.a("ParsingUriParamHelper", th);
            }
        }
        return null;
    }

    public static int a(String str, int i) {
        try {
            return Color.parseColor(str);
        } catch (Throwable th) {
            ALogger.f1693a.a("ParsingUriParamHelper", th);
            return i;
        }
    }

    public static Uri a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Uri.parse(str);
        } catch (Throwable th) {
            ALogger.f1693a.a("ParsingUriParamHelper", th);
            return null;
        }
    }
}
