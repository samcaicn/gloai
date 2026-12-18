package com.apm.insight.log;

import android.content.Context;
import com.apm.insight.log.VLogConfig;
import com.apm.insight.log.a_.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class VLog {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f742a = false;

    /* renamed from: b, reason: collision with root package name */
    private static Object f743b = new Object();

    public static void init(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        synchronized (f743b) {
            if (f742a) {
                return;
            }
            f742a = true;
            a.a(new VLogConfig.Builder(context2).setMaxDirSize((i << 10) << 10).setOffloadMainThreadWrite(true).build());
        }
    }

    public static void v(String str, String str2) {
        a.a(str, str2);
    }

    public static void d(String str, String str2) {
        a.b(str, str2);
    }

    public static void i(String str, String str2) {
        a.c(str, str2);
    }

    public static void w(String str, String str2) {
        a.d(str, str2);
    }

    public static void e(String str, String str2) {
        a.e(str, str2);
    }

    public static void changeLevel(int i) {
        a.a(i);
    }

    public static void flush() {
        a.a();
    }

    public static List<String> getLogFiles(long j, long j2) {
        ArrayList arrayList = new ArrayList();
        try {
            File[] a2 = glide.a((String) null, (String) null, j * 1000, j2 * 1000);
            for (File file : a2) {
                arrayList.add(file.getAbsolutePath());
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static List<String> getLogFiles(boolean z, long j, long j2, int i) {
        ArrayList arrayList = new ArrayList();
        try {
            for (File file : glide.a(z, j * 1000, j2 * 1000, i)) {
                arrayList.add(file.getAbsolutePath());
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public static HashMap<String, String> getLastFetchErrorInfo() {
        return a.b();
    }

    public static void destroy() {
        a.c();
    }

    public static void release() {
        a.d();
    }

    public static ILog createInstance(VLogConfig vLogConfig, String str) {
        ILog vLog = getInstance(str);
        return vLog != null ? vLog : a.a(str, vLogConfig);
    }

    public static ILog getInstance(String str) {
        return a.a(str);
    }
}
