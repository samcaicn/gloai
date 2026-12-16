package com.bytedance.android.live.m;

import android.app.Application;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GlobalContext.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    private static Application a;

    public static void a(Application application) {
        a = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, "com.byted.broadcast.lite");
    }

    public static Application a() {
        return a;
    }

    public static boolean b() {
        Application application = a;
        if (application == null) {
            return false;
        }
        String packageName = application.getPackageName();
        return !TextUtils.isEmpty(packageName) && packageName.startsWith("com.bytedance.android.ttlivesdk_");
    }
}
