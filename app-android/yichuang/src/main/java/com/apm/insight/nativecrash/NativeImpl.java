package com.apm.insight.nativecrash;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import cn.sharesdk.onekeyshare.BuildConfig;
import glide.d_.b.c.f;
import glide.d_.b.c.g;
import glide.d_.b.d;
import glide.d_.b.o.b;
import glide.d_.b.u.n;
import glide.d_.b.u.t;
import glide.d_.b.u.w;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NativeImpl {
    public static volatile boolean a = false;
    public static volatile boolean b = false;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f243c = true;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                NativeImpl.F();
            } catch (Throwable th) {
                try {
                    d.b(th, "NPTH_ANR_MONITOR_ERROR");
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void A() {
        if (a) {
            doSignalMainThread();
        }
    }

    public static void B() {
        if (a) {
            doSetUploadEnd();
        }
    }

    public static void C(String str) {
        if (a) {
            doDump(str);
        }
    }

    public static void D() {
        if (a) {
            doInitThreadDump();
        }
    }

    public static void F() {
        if (a) {
            try {
                doStartAnrMonitor(Build.VERSION.SDK_INT);
            } catch (Throwable unused) {
            }
        }
    }

    public static int a(int i) {
        if (a && i >= 0) {
            try {
                return doLock(BuildConfig.FLAVOR, i);
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    public static String b(String str) {
        if (a) {
            return doGetCrashHeader(str);
        }
        return null;
    }

    public static void c(int i, String str) {
        if (a && !TextUtils.isEmpty(str)) {
            try {
                doWriteFile(i, str, str.length());
            } catch (Throwable unused) {
            }
        }
    }

    public static void d(long j) {
    }

    @Keep
    private static native boolean doCheckNativeCrash();

    @Keep
    private static native void doCloseFile(int i);

    @Keep
    private static native int doCreateCallbackThread();

    @Keep
    private static native void doDump(String str);

    @Keep
    private static native void doDumpFds(String str);

    @Keep
    private static native void doDumpHprof(String str);

    @Keep
    private static native void doDumpLogcat(String str, String str2, String str3);

    @Keep
    private static native void doDumpMaps(String str);

    @Keep
    private static native void doDumpMemInfo(String str);

    @Keep
    private static native void doDumpThreads(String str);

    @Keep
    private static native long doGetAppCpuTime();

    @Keep
    private static native long doGetChildCpuTime();

    @Keep
    private static native String doGetCrashHeader(String str);

    @Keep
    private static native long doGetDeviceCpuTime();

    @Keep
    private static native int doGetFDCount();

    @Keep
    private static native String[] doGetFdDump(int i, int i2, int[] iArr, String[] strArr);

    @Keep
    private static native long doGetFreeMemory();

    @Keep
    private static native long doGetThreadCpuTime(int i);

    @Keep
    private static native int doGetThreadsCount();

    @Keep
    private static native long doGetTotalMemory();

    @Keep
    private static native long doGetVMSize();

    @Keep
    private static native void doInitThreadDump();

    @Keep
    private static native int doLock(String str, int i);

    @Keep
    private static native int doOpenFile(String str);

    @Keep
    private static native void doRebuildTombstone(String str, String str2, String str3);

    @Keep
    private static native void doSetAlogConfigPath(String str);

    @Keep
    private static native void doSetAlogFlushAddr(long j);

    @Keep
    private static native void doSetAlogLogDirAddr(long j);

    @Keep
    private static native void doSetResendSigQuit(int i);

    @Keep
    private static native void doSetUploadEnd();

    @Keep
    private static native void doSignalMainThread();

    @Keep
    private static native int doStart(int i, String str, String str2, String str3, int i2);

    @Keep
    private static native void doStartAnrMonitor(int i);

    @Keep
    private static native void doWriteFile(int i, String str, int i2);

    public static void e(File file) {
        if (a) {
            doRebuildTombstone(n.m(file).getAbsolutePath(), n.i(file).getAbsolutePath(), n.q(file).getAbsolutePath());
        }
    }

    public static void f(String str, String str2, String str3) {
        if (a) {
            try {
                doDumpLogcat(str, str2, str3);
            } catch (Throwable unused) {
            }
        }
    }

    public static void g(boolean z) {
        f243c = z;
        if (a) {
            doSetResendSigQuit(z ? 1 : 0);
        }
    }

    public static boolean h() {
        if (b) {
            return a;
        }
        b = true;
        if (!a) {
            a = t.a("apminsighta");
        }
        return a;
    }

    @Keep
    private static void handleNativeCrash(String str) {
        NativeCrashCollector.onNativeCrash(str);
    }

    public static boolean i(@NonNull Context context) {
        String a2;
        boolean h = h();
        if (h) {
            String str = n.H(context) + "/apminsight";
            new File(str).mkdirs();
            if (new File(context.getApplicationInfo().nativeLibraryDir, "libapminsightb.so").exists()) {
                a2 = context.getApplicationInfo().nativeLibraryDir;
            } else {
                a2 = b.a();
                b.d("apminsightb");
            }
            doStart(Build.VERSION.SDK_INT, a2, str, glide.d_.b.n.w(), glide.d_.b.n.C());
        }
        return h;
    }

    @Keep
    private static native boolean is64Bit();

    public static int j() {
        if (a) {
            return doCreateCallbackThread();
        }
        return -1;
    }

    public static void k(int i) {
        if (a) {
            try {
                doCloseFile(i);
            } catch (Throwable unused) {
            }
        }
    }

    public static void l(long j) {
        if (a) {
            try {
                doSetAlogFlushAddr(j);
            } catch (Throwable unused) {
            }
        }
    }

    public static void m(String str) {
        if (a) {
            doDumpHprof(str);
        }
    }

    public static int n(String str) {
        if (a && !TextUtils.isEmpty(str)) {
            try {
                return doLock(str, -1);
            } catch (Throwable unused) {
            }
        }
        return -1;
    }

    public static long o(int i) {
        if (a) {
            return doGetThreadCpuTime(i);
        }
        return 0L;
    }

    public static void p() {
        if (a) {
            try {
                String w = glide.d_.b.n.w();
                File E = n.E(glide.d_.b.n.x());
                E.mkdirs();
                doSetAlogConfigPath(E.getPath() + "/native_" + w + ".atmp");
            } catch (Throwable unused) {
            }
        }
    }

    public static void q(long j) {
        if (a) {
            try {
                doSetAlogLogDirAddr(j);
            } catch (Throwable unused) {
            }
        }
    }

    public static void r(String str) {
        if (a) {
            try {
                doDumpMemInfo(str);
            } catch (Throwable unused) {
            }
        }
    }

    @Keep
    private static void reportEventForAnrMonitor() {
        try {
            System.currentTimeMillis();
            glide.d_.b.n.A();
            glide.c(true);
            glide.d_.b.c.d.f();
            g.h();
        } catch (Throwable unused) {
        }
    }

    public static boolean s() {
        if (!a) {
            return false;
        }
        try {
            return doCheckNativeCrash();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void t(String str) {
        if (a) {
            try {
                doDumpFds(str);
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean u() {
        if (!a) {
            return false;
        }
        try {
            return is64Bit();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void v() {
        w.a(new a(), "NPTH-AnrMonitor");
    }

    public static void w(String str) {
        if (a) {
            try {
                doDumpMaps(str);
            } catch (Throwable unused) {
            }
        }
    }

    public static void x(String str) {
        if (a) {
            try {
                doDumpThreads(str);
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean y() {
        return f243c;
    }

    public static int z(String str) {
        if (!a) {
            return -1;
        }
        try {
            return doOpenFile(str);
        } catch (Throwable unused) {
            return -1;
        }
    }
}
