package com.bytedance.common.jato.dex;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.b.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: VerifierModeSwitch.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static int a = 0;
    private static int b = 0;
    private static volatile boolean c = false;

    public static synchronized void a(Context context) {
        synchronized (a.class) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (context2 != null && !b.b() && !b.a()) {
                if (c) {
                    return;
                }
                ApplicationInfo applicationInfo = context2.getApplicationInfo();
                a = Build.VERSION.SDK_INT;
                b = applicationInfo.targetSdkVersion;
                c = true;
                return;
            }
            c = false;
        }
    }

    public static void a() {
        if (!c) {
            Jato.getListener().onErrorInfo("none_class_verify fail", new IllegalStateException("not init"));
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            int verifyNone = DexTricksNativeHolder.verifyNone(b, a);
            if (verifyNone != 0) {
                Jato.getListener().onErrorInfo("none_class_verify disable fail", new IllegalStateException("result: " + verifyNone));
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT == 19 && !b.c()) {
            int dvmVerifyNone = DexTricksNativeHolder.dvmVerifyNone();
            if (dvmVerifyNone != 0) {
                Jato.getListener().onErrorInfo("none_class_verify disable fail", new IllegalStateException("result: " + dvmVerifyNone));
                return;
            }
            return;
        }
        Jato.getListener().onDebugInfo("none_class_verify fail because Android OS version not support");
    }

    public static void b() {
        if (!c) {
            Jato.getListener().onErrorInfo("none_class_verify fail", new IllegalStateException("not init"));
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            int verifyEnable = DexTricksNativeHolder.verifyEnable();
            if (verifyEnable != 0) {
                Jato.getListener().onErrorInfo("none_class_verify enable fail", new IllegalStateException("result: " + verifyEnable));
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT == 19 && !b.c()) {
            int dvmVerifyEnable = DexTricksNativeHolder.dvmVerifyEnable();
            if (dvmVerifyEnable != 0) {
                Jato.getListener().onErrorInfo("none_class_verify disable fail", new IllegalStateException("result: " + dvmVerifyEnable));
                return;
            }
            return;
        }
        Jato.getListener().onDebugInfo("none_class_verify fail because Android OS version not support");
    }
}
