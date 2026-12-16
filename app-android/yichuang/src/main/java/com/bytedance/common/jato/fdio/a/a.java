package com.bytedance.common.jato.fdio.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.Trace;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.b.e;
import com.bytedance.common.jato.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* compiled from: FDIOLaunchWrapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static boolean a = false;
    private static boolean b = false;
    private static boolean c = false;

    static /* synthetic */ boolean b() {
        return e();
    }

    public static synchronized void a() {
        synchronized (a.class) {
            if (b) {
                return;
            }
            Jato.getWorkExecutorService().execute(new Runnable() { // from class: com.bytedance.common.jato.fdio.a.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (d.a()) {
                        if (a.b()) {
                            Trace.beginSection("start_collect");
                            Jato.startFDIOCollect("jato_start_up_default_2", a.a);
                            com.bytedance.common.jato.fdio.a.a("collect");
                            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.bytedance.common.jato.fdio.a.a.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    a.a(true);
                                }
                            }, 10000L);
                        } else {
                            Trace.beginSection("start_preload");
                            Jato.startFDIOPreload("jato_start_up_default_2", true);
                            com.bytedance.common.jato.fdio.a.a("preload");
                        }
                        Trace.endSection();
                    }
                }
            });
            b = true;
        }
    }

    public static synchronized void a(final boolean z) {
        synchronized (a.class) {
            if (b) {
                Trace.beginSection("stop_fdio");
                Jato.getWorkExecutorService().execute(new Runnable() { // from class: com.bytedance.common.jato.fdio.a.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (z && a.c) {
                            e.a().edit().putInt("start_up_retry_time", r0.getInt("start_up_retry_time", 0) - 1).apply();
                        }
                        Jato.endFDIOOperator("jato_start_up_default_2", z);
                    }
                });
                b = false;
                Trace.endSection();
            }
        }
    }

    private static boolean e() {
        boolean z;
        int i;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(Jato.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (context == null) {
            return false;
        }
        SharedPreferences a2 = e.a();
        String packageCodePath = context.getPackageCodePath();
        File file = new File(packageCodePath);
        long j = a2.getLong("start_up_base_apk", 0L);
        long lastModified = file.lastModified();
        if (lastModified == j || lastModified == 0) {
            z = false;
        } else {
            a2.edit().putLong("start_up_base_apk", lastModified).apply();
            a2.edit().putInt("start_up_retry_time", 0).apply();
            a = true;
            com.bytedance.common.jato.fdio.a.b("apk");
            z = true;
        }
        File file2 = new File(a(packageCodePath.substring(0, packageCodePath.lastIndexOf("/"))));
        long j2 = a2.getLong("start_up_odex", 0L);
        long lastModified2 = file2.lastModified();
        long j3 = a2.getLong("start_up_odex_size", 0L);
        long length = file2.length();
        if (j2 != lastModified2 && lastModified2 != 0) {
            a2.edit().putLong("start_up_odex", lastModified2).apply();
            com.bytedance.common.jato.fdio.a.b("odex_time");
            z = true;
        }
        if (j3 != length && length != 0) {
            a2.edit().putLong("start_up_odex_size", length).apply();
            com.bytedance.common.jato.fdio.a.b("odex_size");
            z = true;
        }
        if (z || (i = a2.getInt("start_up_retry_time", 0)) >= 2) {
            return z;
        }
        a2.edit().putInt("start_up_retry_time", i + 1).apply();
        c = true;
        com.bytedance.common.jato.fdio.a.b("collect_time");
        return true;
    }

    private static String a(String str) {
        if (!Process.is64Bit()) {
            String str2 = str + "/oat/arm/base.odex";
            if (new File(str2).exists()) {
                return str2;
            }
            String str3 = str + "/oat/x86/base.odex";
            return new File(str3).exists() ? str3 : "";
        }
        String str4 = str + "/oat/arm64/base.odex";
        if (new File(str4).exists()) {
            return str4;
        }
        String str5 = str + "/oat/x86_64/base.odex";
        return new File(str5).exists() ? str5 : "";
    }
}
