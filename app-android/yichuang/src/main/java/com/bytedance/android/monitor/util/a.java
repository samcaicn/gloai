package com.bytedance.android.monitor.util;

import com.bytedance.android.monitor.h.b;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;

/* compiled from: ALogUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static Method a;

    public static void a(String str, String str2) {
        try {
            if (a == null) {
                a = h.a((Class<?>) ZeusTransformUtils.forName("com.ss.android.agilelogger.ALog", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "i", (Class<?>[]) new Class[]{String.class, String.class});
            }
            Method method = a;
            if (method != null) {
                method.invoke(null, str, str2);
            }
            b.b(str, str2);
        } catch (Throwable th) {
            b.b(str, str2);
            c.a(th);
        }
    }
}
