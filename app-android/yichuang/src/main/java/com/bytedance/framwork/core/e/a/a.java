package com.bytedance.framwork.core.e.a;

import android.content.Context;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import com.ss.android.common.util.ToolUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* compiled from: DiskEnvironmentHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static File a;
    private static File b;
    private static File c;
    private static File d;
    private static File e;
    private static File f;

    public static synchronized File a() {
        File file;
        synchronized (a.class) {
            if (d == null) {
                File file2 = new File(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(k.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFilesDir(), "apm6_sdk");
                d = file2;
                if (!file2.exists()) {
                    d.mkdirs();
                }
            }
            file = d;
        }
        return file;
    }

    public static synchronized File b() {
        File file;
        synchronized (a.class) {
            if (c == null) {
                File file2 = new File(a(), "persistent");
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                c = file2;
                if (k.d()) {
                    com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "prepare PersistentDirectory success. name=" + c);
                }
            }
            file = c;
        }
        return file;
    }

    public static synchronized File c() {
        File file;
        synchronized (a.class) {
            if (a == null) {
                try {
                    File file2 = new File(b(), ToolUtils.getCurProcessName((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(k.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).replace(".", "_").replace(":", Constants.KEY_SEPARATOR) + ".bin");
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    a = file2;
                    if (k.d()) {
                        com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "prepare PersistentFile success. fileName=" + a);
                    }
                } catch (Exception e2) {
                    com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "prepare PersistentFile fail.", e2);
                }
            }
            file = a;
        }
        return file;
    }

    public static synchronized File d() {
        File file;
        synchronized (a.class) {
            if (b == null) {
                File file2 = new File(a(), "flush");
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                b = file2;
                if (k.d()) {
                    com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "prepare FlushDirectory success. name=" + b);
                }
            }
            file = b;
        }
        return file;
    }

    public static synchronized File e() {
        File file;
        synchronized (a.class) {
            if (e == null) {
                File file2 = new File(a(), AppConstants.API_HOST_LOG_PREFIX);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                e = file2;
            }
            file = e;
        }
        return file;
    }

    public static synchronized File f() {
        File file;
        synchronized (a.class) {
            try {
                if (f == null) {
                    File file2 = new File(a(), Api.KEY_HEADER);
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    f = file2;
                }
            } catch (Exception e2) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", Api.KEY_HEADER, e2);
            }
            file = f;
        }
        return file;
    }

    public static File g() {
        return new File(a(), "file.lock");
    }
}
