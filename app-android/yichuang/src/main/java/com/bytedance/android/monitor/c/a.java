package com.bytedance.android.monitor.c;

import android.app.Application;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.h.b;
import com.bytedance.android.monitor.util.c;
import com.bytedance.android.monitor.util.d;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* compiled from: MonitorDebugConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static boolean a = false;
    private static boolean b = false;
    private static boolean c = false;

    public static void a(Application application) {
        Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (application2 != null) {
            try {
                File a2 = d.a(application2, "monitor_data_switch");
                File file = new File(a2, "is_debug");
                if (file.isFile() && file.exists()) {
                    a(true);
                }
                File file2 = new File(a2, "is_output_file");
                if (file2.isFile() && file2.exists()) {
                    b(true);
                }
            } catch (Throwable th) {
                c.a(th);
            }
        }
    }

    public static void a(boolean z) {
        a(z, false);
    }

    public static void a(boolean z, boolean z2) {
        b = z;
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(HybridMonitor.getInstance().getApplication(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (z2 && application != null) {
            File file = new File(d.a(application, "monitor_data_switch"), "is_debug");
            if (z) {
                d.b(file);
            } else {
                d.delete(file);
            }
        }
        if (z) {
            b.a(true);
        }
    }

    public static boolean a() {
        return b;
    }

    public static void b(boolean z) {
        b(z, false);
    }

    public static void b(boolean z, boolean z2) {
        c = z;
        Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(HybridMonitor.getInstance().getApplication(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!z2 || application == null) {
            return;
        }
        File file = new File(d.a(application, "monitor_data_switch"), "is_output_file");
        if (z) {
            d.b(file);
        } else {
            d.delete(file);
        }
    }

    public static boolean b() {
        return c;
    }
}
