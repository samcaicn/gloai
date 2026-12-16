package com.bytedance.android.livesdk.ad;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.collection.SimpleArrayMap;
import androidx.core.app.ActivityCompat;
import androidx.core.content.PermissionChecker;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PermissionUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
final class c {
    private static final SimpleArrayMap<String, Integer> a;

    static {
        SimpleArrayMap<String, Integer> simpleArrayMap = new SimpleArrayMap<>(8);
        a = simpleArrayMap;
        simpleArrayMap.put("com.android.voicemail.permission.ADD_VOICEMAIL", 14);
        simpleArrayMap.put("android.permission.BODY_SENSORS", 20);
        simpleArrayMap.put("android.permission.READ_CALL_LOG", 16);
        simpleArrayMap.put("android.permission.READ_EXTERNAL_STORAGE", 16);
        simpleArrayMap.put("android.permission.USE_SIP", 9);
        simpleArrayMap.put("android.permission.WRITE_CALL_LOG", 16);
        simpleArrayMap.put("android.permission.SYSTEM_ALERT_WINDOW", 23);
        simpleArrayMap.put("android.permission.WRITE_SETTINGS", 23);
    }

    private static boolean a(String str) {
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(a.get(str), Integer.class, "com.byted.broadcast.lite");
        return num == null || Build.VERSION.SDK_INT >= num.intValue();
    }

    public static boolean a(Context context, String... strArr) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        for (String str : strArr) {
            if (a(str) && !a(context2, str)) {
                return false;
            }
        }
        return true;
    }

    private static boolean a(Context context, String str) {
        try {
            return PermissionChecker.checkSelfPermission((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str) == 0;
        } catch (RuntimeException unused) {
            return false;
        }
    }

    public static boolean a(Activity activity, String... strArr) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        for (String str : strArr) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(activity2, str)) {
                return true;
            }
        }
        return false;
    }
}
