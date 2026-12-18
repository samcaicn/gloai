package com.apm.insight.nativecrash;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.Npth;
import glide.d_.b.c.g;
import glide.d_.b.c.k;
import glide.d_.b.d;
import glide.d_.b.n;
import glide.d_.b.u.p;
import glide.d_.b.u.u;
import glide.d_.b.w.a.c;
import glide.d_.b.w.a.f;
import glide.d_.b.w.b;
import glide.d_.b.w.i;
import glide.d_.b.w.q;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NativeCrashCollector {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements c.a {
        public final /* synthetic */ File a;
        public final /* synthetic */ String b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ File f242c;

        public a(File file, String str, File file2) {
            this.a = file;
            this.b = str;
            this.f242c = file2;
        }

        @Override // glide.d_.b.w.a.c.a
        public glide.d_.b.k.a a(int i, glide.d_.b.k.a aVar) {
            String str;
            String str2;
            str = "true";
            if (i != 1) {
                if (i == 2) {
                    JSONArray e2 = g.e();
                    long uptimeMillis = SystemClock.uptimeMillis();
                    JSONObject b = g.b(uptimeMillis);
                    JSONArray d2 = k.d(100, uptimeMillis);
                    aVar.l("history_message", e2);
                    aVar.l("current_message", b);
                    aVar.l("pending_messages", d2);
                    aVar.g("disable_looper_monitor", String.valueOf(b.n()));
                    aVar.g("npth_force_apm_crash", String.valueOf(glide.d_.b.e.b.a()));
                } else if (i != 3) {
                    if (i == 4) {
                        glide.d_.b.u.a.c(n.x(), aVar.I());
                        i.a(glide.d_.b.u.n.I(n.x()), CrashType.NATIVE, BuildConfig.FLAVOR);
                    }
                } else if (b.q()) {
                    aVar.l("all_thread_stacks", u.r(this.b));
                    str2 = "has_all_thread_stack";
                }
                return aVar;
            }
            glide.d_.b.k.b.i(this.a, CrashType.NATIVE);
            String str3 = this.b;
            if (str3 != null && str3.length() != 0) {
                aVar.l("java_data", NativeCrashCollector.d(this.b));
            }
            str = Npth.hasCrashWhenNativeCrash() ? "true" : "false";
            str2 = "crash_after_crash";
            aVar.g(str2, str);
            return aVar;
        }

        @Override // glide.d_.b.w.a.c.a
        public void a(Throwable th) {
        }

        @Override // glide.d_.b.w.a.c.a
        public glide.d_.b.k.a b(int i, glide.d_.b.k.a aVar, boolean z) {
            try {
                JSONObject I = aVar.I();
                if (I.length() > 0) {
                    glide.d_.b.u.i.n(new File(this.f242c.getAbsolutePath() + '.' + i), I, false);
                }
            } catch (IOException e2) {
                d.a().c("NPTH_CATCH", e2);
            }
            if (i == 0) {
                glide.d_.b.a.a.a().h();
            }
            return aVar;
        }
    }

    public static int a() {
        return 6;
    }

    public static void c(String str, Thread thread) {
        Iterator<ICrashCallback> it = q.a().i().iterator();
        while (it.hasNext()) {
            try {
                it.next().onCrash(CrashType.NATIVE, str, thread);
            } catch (Throwable th) {
                d.a().c("NPTH_CATCH", th);
            }
        }
    }

    @NonNull
    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return BuildConfig.FLAVOR;
        }
        if ("main".equalsIgnoreCase(str)) {
            return u.e(Looper.getMainLooper().getThread().getStackTrace());
        }
        ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
        int activeCount = threadGroup.activeCount();
        Thread[] threadArr = new Thread[activeCount + (activeCount / 2)];
        int enumerate = threadGroup.enumerate(threadArr);
        for (int i = 0; i < enumerate; i++) {
            String name = threadArr[i].getName();
            if (!TextUtils.isEmpty(name) && (name.equals(str) || name.startsWith(str) || name.endsWith(str))) {
                return u.e(threadArr[i].getStackTrace());
            }
        }
        try {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                String name2 = entry.getKey().getName();
                if (name2.equals(str) || name2.startsWith(str) || name2.endsWith(str)) {
                    return u.e(entry.getValue());
                }
            }
        } catch (Throwable th) {
            d.a().c("NPTH_CATCH", th);
        }
        return BuildConfig.FLAVOR;
    }

    @Keep
    public static void onNativeCrash(String str) {
        glide.d_.b.v.d dVar;
        glide.d_.b.v.d dVar2;
        String e2;
        glide.d_.b.v.d dVar3;
        long currentTimeMillis = System.currentTimeMillis();
        p.a("[onNativeCrash] enter");
        try {
            try {
                glide.d_.b.t.c.b().m();
                File file = new File(glide.d_.b.u.n.a(), n.w());
                File u = glide.d_.b.u.n.u(file);
                glide.d_.b.k.a b = glide.e().b(CrashType.NATIVE, null, new a(file, str, u), true);
                JSONObject I = b.I();
                if (I != null && I.length() != 0) {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    long j = currentTimeMillis2 - currentTimeMillis;
                    try {
                        I.put("java_end", currentTimeMillis2);
                        b.s("crash_cost", String.valueOf(j));
                        b.g("crash_cost", String.valueOf(j / 1000));
                    } catch (Throwable unused) {
                    }
                    File file2 = new File(u.getAbsolutePath() + ".tmp");
                    glide.d_.b.u.i.n(file2, I, false);
                    file2.renameTo(u);
                }
                try {
                    dVar3 = new glide.d_.b.v.d(new File(glide.d_.b.u.n.a(), n.w()));
                    try {
                        glide.d_.b.a.a.a().c(CrashType.NATIVE, currentTimeMillis, n.w(), glide.d_.b.k.b.m(dVar3.a()));
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    dVar3 = null;
                }
            } catch (Throwable unused4) {
                c(BuildConfig.FLAVOR, null);
                return;
            }
        } catch (Throwable th) {
            try {
                d.a().c("NPTH_CATCH", th);
                try {
                    dVar2 = new glide.d_.b.v.d(new File(glide.d_.b.u.n.a(), n.w()));
                    try {
                        glide.d_.b.a.a.a().c(CrashType.NATIVE, currentTimeMillis, n.w(), glide.d_.b.k.b.m(dVar2.a()));
                    } catch (Throwable unused5) {
                    }
                } catch (Throwable unused6) {
                    dVar2 = null;
                }
                if (q.a().i().isEmpty()) {
                    return;
                }
                if (dVar2 == null) {
                    dVar2 = new glide.d_.b.v.d(new File(glide.d_.b.u.n.a(), n.w()));
                }
                e2 = dVar2.e();
            } catch (Throwable th2) {
                try {
                    dVar = new glide.d_.b.v.d(new File(glide.d_.b.u.n.a(), n.w()));
                    try {
                        glide.d_.b.a.a.a().c(CrashType.NATIVE, currentTimeMillis, n.w(), glide.d_.b.k.b.m(dVar.a()));
                    } catch (Throwable unused7) {
                    }
                } catch (Throwable unused8) {
                    dVar = null;
                }
                try {
                    if (q.a().i().isEmpty()) {
                        throw th2;
                    }
                    if (dVar == null) {
                        dVar = new glide.d_.b.v.d(new File(glide.d_.b.u.n.a(), n.w()));
                    }
                    c(dVar.e(), null);
                    throw th2;
                } catch (Throwable unused9) {
                    c(BuildConfig.FLAVOR, null);
                    throw th2;
                }
            }
        }
        if (q.a().i().isEmpty()) {
            return;
        }
        if (dVar3 == null) {
            dVar3 = new glide.d_.b.v.d(new File(glide.d_.b.u.n.a(), n.w()));
        }
        e2 = dVar3.e();
        c(e2, null);
    }
}
