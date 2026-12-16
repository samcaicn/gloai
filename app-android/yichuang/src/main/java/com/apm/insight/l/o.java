package com.apm.insight.l;

import android.content.Context;
import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private static String f731a;

    /* renamed from: b, reason: collision with root package name */
    private static File f732b;

    /* renamed from: c, reason: collision with root package name */
    private static File f733c;
    private static File d;

    public static File a() {
        File file = f733c;
        return file == null ? d((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) : file;
    }

    public static File a(Context context) {
        return new File(j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), "apminsight/CrashLogJava");
    }

    public static File a(Context context, String str) {
        return new File(j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")) + "/apminsight/CrashCommonLog/" + str);
    }

    public static File a(File file) {
        return new File(file, "flog.txt");
    }

    public static File a(File file, String str) {
        return new File(file, file.getName() + str);
    }

    public static String a(String str) {
        return "dart_" + str;
    }

    public static File b(Context context) {
        return new File(j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), "apminsight/CrashLogSimple");
    }

    public static File b(Context context, String str) {
        return new File(j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")) + "/apminsight/CustomFile/" + str);
    }

    public static File b(File file) {
        return new File(file, "tombstone.txt");
    }

    public static File b(String str) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str), "fds.txt");
    }

    public static String b() {
        return "anr_" + com.apm.insight.g.e();
    }

    public static File c(Context context) {
        return new File(j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), "apminsight/RuntimeContext");
    }

    public static File c(File file) {
        return new File(file, "header.bin");
    }

    public static File c(String str) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str), "threads.txt");
    }

    public static String c() {
        return String.format("alog_%s.npth", com.apm.insight.g.e());
    }

    public static File d(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (f733c == null) {
            if (context2 == null) {
                context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            }
            f733c = new File(j(context2), "apminsight/CrashLogNative");
        }
        return f733c;
    }

    public static File d(File file) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), file.getName()), "maps.txt");
    }

    public static File d(String str) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str), "meminfo.txt");
    }

    public static String d() {
        return String.format("ensure_%s", com.apm.insight.g.e());
    }

    public static File e(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (d == null) {
            d = new File(j(context2) + "/apminsight/CrashCommonLog/" + com.apm.insight.g.f());
        }
        return d;
    }

    public static File e(File file) {
        return new File(file, "callback.json");
    }

    public static File e(String str) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str), "pthreads.txt");
    }

    public static File f(Context context) {
        return new File(j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), "apminsight/CrashCommonLog");
    }

    public static File f(File file) {
        return new File(file, "upload.json");
    }

    public static File f(String str) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str), "rountines.txt");
    }

    public static File g(Context context) {
        return new File(j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), "apminsight/issueCrashTimes");
    }

    public static File g(File file) {
        return new File(file, "javastack.txt");
    }

    public static File g(String str) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str), "leakd_threads.txt");
    }

    public static File h(Context context) {
        return new File(j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")) + "/apminsight/issueCrashTimes/current.times");
    }

    public static File h(File file) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), file.getName()), "logcat.txt");
    }

    public static File i(Context context) {
        return new File(j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), "apminsight/alogCrash");
    }

    public static File i(File file) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), file.getName()), "fds.txt");
    }

    public static File j(File file) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), file.getName()), "threads.txt");
    }

    public static String j(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(f731a)) {
            try {
                f731a = context2.getFilesDir().getAbsolutePath();
            } catch (Exception e) {
                f731a = "/sdcard/";
                e.printStackTrace();
            }
        }
        return f731a;
    }

    public static File k(Context context) {
        return new File(j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")) + "/apminsight/CustomFile/" + com.apm.insight.g.f());
    }

    public static File k(File file) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), file.getName()), "meminfo.txt");
    }

    public static File l(Context context) {
        return new File(j((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), "apminsight/CustomFile");
    }

    public static File l(File file) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), file.getName()), "pthreads.txt");
    }

    public static File m(File file) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), file.getName()), "rountines.txt");
    }

    public static File n(File file) {
        return new File(a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), file.getName()), "leakd_threads.txt");
    }

    public static File o(File file) {
        return new File(file, "abortmsg.txt");
    }
}
