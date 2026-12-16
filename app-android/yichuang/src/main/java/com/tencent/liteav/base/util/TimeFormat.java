package com.tencent.liteav.base.util;

import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.CalledByNative;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class TimeFormat {
    @CalledByNative
    public static String format(long j, String str) {
        try {
            return new SimpleDateFormat(str).format(new Date(j));
        } catch (Exception e) {
            Log.i("TimeFormat", "toString: Date conversion failed.", e);
            return "";
        }
    }

    @CalledByNative
    public static long fromString(String str, String str2) {
        try {
            Date parse = new SimpleDateFormat(str2).parse(str);
            if (parse == null) {
                return 0L;
            }
            return parse.getTime();
        } catch (Exception e) {
            Log.i("TimeFormat", "formString: Date conversion failed.", e);
            return 0L;
        }
    }
}
