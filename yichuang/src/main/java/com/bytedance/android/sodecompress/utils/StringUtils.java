package com.bytedance.android.sodecompress.utils;

import com.bytedance.android.sodecompress.constant.MagicNumber;
import java.io.PrintWriter;
import java.io.StringWriter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class StringUtils {
    public static boolean isEmpty(String str) {
        return str == null || "".equals(str);
    }

    public static String getAbi(String str) {
        String[] split = str.split("/");
        for (int i = 0; i < split.length - 2; i++) {
            if ("lib".equals(split[i])) {
                return split[i + 1];
            }
        }
        return MagicNumber.UNKNOWN;
    }

    public static String stacktrace2string(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static String convertToString(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        String str = "[";
        for (byte b : bArr) {
            str = "'" + ((int) b) + "',";
        }
        return str + "]";
    }

    public static String convertToString(Object[] objArr) {
        if (objArr == null) {
            return "";
        }
        String str = "[";
        for (Object obj : objArr) {
            str = "'" + obj.toString() + "',";
        }
        return str + "]";
    }
}
