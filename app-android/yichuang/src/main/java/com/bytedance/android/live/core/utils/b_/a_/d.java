package com.bytedance.android.live.core.utils.b_.a_;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.List;

/* compiled from: Huawei.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d implements com.bytedance.android.live.core.utils.b_.c, com.bytedance.android.live.core.utils.b_.d {

    /* renamed from: a, reason: collision with root package name */
    private static final List<String> f3641a = Arrays.asList("RLI-AN00", "TAH-AN00m", "TAH-AN00", "TAH-N29", "TAH-N29m", "RLI-N29", "RHA-AN00m", "RHA-N29m");

    @Override // com.bytedance.android.live.core.utils.b_.c
    public boolean a(Context context) {
        try {
            try {
                try {
                    Class<?> loadClass = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
                    return ((Boolean) ZeusTransformUtils.preCheckCast(loadClass.getMethod("hasNotchInScreen", new Class[0]).invoke(loadClass, new Object[0]), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
                } catch (Exception unused) {
                    Logger.d("Huawei", "hasNotchInScreen Exception");
                    return false;
                }
            } catch (ClassNotFoundException unused2) {
                Logger.d("Huawei", "hasNotchInScreen ClassNotFoundException");
                return false;
            } catch (NoSuchMethodException unused3) {
                Logger.d("Huawei", "hasNotchInScreen NoSuchMethodException");
                return false;
            }
        } catch (Throwable unused4) {
            return false;
        }
    }

    @Override // com.bytedance.android.live.core.utils.b_.d
    public int a(Context context, Configuration configuration) {
        Logger.d(d.class.getSimpleName(), "screenHeightDp:" + configuration.screenHeightDp + " screenWidthDp:" + configuration.screenWidthDp);
        if (!a()) {
            return -1;
        }
        float f = (configuration.screenHeightDp * 1.0f) / configuration.screenWidthDp;
        com.bytedance.android.live.core.b_.a.b("ttlive_ratio", "huawei height " + configuration.screenHeightDp + " width: " + configuration.screenWidthDp);
        return (f < 0.75f || f > 1.5f) ? 1 : 0;
    }

    @Override // com.bytedance.android.live.core.utils.b_.d
    public boolean a() {
        Logger.d(Build.MODEL);
        return f3641a.contains(Build.MODEL) || b();
    }

    private boolean b() {
        return "HUAWEI".equalsIgnoreCase(Build.MANUFACTURER) && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getPackageManager().hasSystemFeature("com.huawei.hardware.sensor.posture");
    }
}
