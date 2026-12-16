package com.bytedance.android.live.core.utils;

import android.text.TextUtils;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SystemPropertiesUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ar {

    /* renamed from: a, reason: collision with root package name */
    public static String f3614a;

    public static String a(String str) {
        String str2;
        String str3 = "";
        try {
            Class forName = ZeusTransformUtils.forName("android.os.SystemProperties", "com.byted.broadcast.lite");
            str2 = (String) ZeusTransformUtils.preCheckCast(forName.getDeclaredMethod("get", String.class).invoke(forName, str), String.class, "com.byted.broadcast.lite");
        } catch (Exception e) {
            e = e;
        }
        try {
            Logger.d("SystemPropertiesUtil", "key is:" + str + " prop is: " + str2);
            return str2;
        } catch (Exception e2) {
            e = e2;
            str3 = str2;
            Logger.e("SystemPropertiesUtil", "read the content of build.prop exception.", e);
            return str3;
        }
    }

    public static int a(String str, int i) {
        try {
            return Integer.parseInt(a(str).trim());
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public static String b(String str) {
        String a2 = a(str);
        return TextUtils.isEmpty(a2) ? f3614a : a2;
    }
}
