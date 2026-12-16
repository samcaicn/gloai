package com.apm.insight.h;

import android.content.Context;
import com.apm.insight.g;
import com.apm.insight.l.i;
import com.apm.insight.runtime.q;
import com.apm.insight.runtime.s;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static HashMap<String, String> f644a;

    public static String a() {
        return ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getFilesDir() + "/apminsight/selflib/";
    }

    public static String a(String str) {
        return ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getFilesDir() + "/apminsight/selflib/lib" + str + ".so";
    }

    public static void b(final String str) {
        q.b().a(new Runnable() { // from class: com.apm.insight.h.b.1

            /* renamed from: a, reason: collision with root package name */
            boolean f645a = false;

            @Override // java.lang.Runnable
            public void run() {
                String str2;
                String str3;
                b.d();
                if (b.f(str)) {
                    return;
                }
                s.a("updateSo", str);
                File file = new File(b.a(str));
                file.getParentFile().mkdirs();
                if (file.exists()) {
                    file.delete();
                }
                com.apm.insight.l.q.a("doUnpackLibrary: " + str);
                String str4 = null;
                try {
                    str4 = c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str, file);
                } catch (Throwable th) {
                    s.a("updateSoError", str);
                    com.apm.insight.b.a().a("NPTH_CATCH", th);
                }
                if (str4 == null) {
                    b.f644a.put(file.getName(), "1.4.7");
                    try {
                        i.a(new File(b.e(str)), "1.4.7", false);
                    } catch (Throwable unused) {
                    }
                    str2 = str;
                    str3 = "updateSoSuccess";
                } else {
                    if (!this.f645a) {
                        this.f645a = true;
                        s.a("updateSoPostRetry", str);
                        q.b().a(this, 3000L);
                        return;
                    }
                    str2 = str;
                    str3 = "updateSoFailed";
                }
                s.a(str3, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d() {
        if (f644a != null) {
            return;
        }
        f644a = new HashMap<>();
        File file = new File(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getFilesDir(), "/apminsight/selflib/");
        String[] list = file.list();
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (str.endsWith(".ver")) {
                try {
                    f644a.put(str.substring(0, str.length() - 4), i.c(file.getAbsolutePath() + "/" + str));
                } catch (Throwable th) {
                    com.apm.insight.b.a().a("NPTH_CATCH", th);
                }
            } else if (!str.endsWith(".so")) {
                i.a(new File(file, str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String e(String str) {
        return ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getFilesDir() + "/apminsight/selflib/" + str + ".ver";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f(String str) {
        return "1.4.7".equals((String) ZeusTransformUtils.preCheckCast(f644a.get(str), String.class, "com.byted.broadcast.lite")) && new File(a(str)).exists();
    }
}
