package com.bytedance.android.live.core.utils;

import android.os.Build;
import androidx.core.os.EnvironmentCompat;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* compiled from: LiveRomUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ah {

    /* renamed from: a, reason: collision with root package name */
    private static Boolean f3603a;

    public static Boolean a() {
        Boolean bool = f3603a;
        if (bool != null) {
            return bool;
        }
        boolean z = false;
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, "ro.vivo.os.version");
            if (ZeusTransformUtils.instanceOf(invoke, String.class) && !StringUtils.isEmpty((String) ZeusTransformUtils.preCheckCast(invoke, String.class, "com.byted.broadcast.lite"))) {
                if (!EnvironmentCompat.MEDIA_UNKNOWN.equals((String) ZeusTransformUtils.preCheckCast(invoke, String.class, "com.byted.broadcast.lite"))) {
                    z = true;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        f3603a = Boolean.valueOf(z);
        return Boolean.valueOf(z);
    }
}
