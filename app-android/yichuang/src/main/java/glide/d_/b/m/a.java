package glide.d_.b.m;

import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.ICrashFilter;
import com.apm.insight.IOOMCallback;
import com.apm.insight.Npth;
import com.apm.insight.nativecrash.NativeImpl;
import glide.d_.b.n;
import glide.d_.b.t.k;
import glide.d_.b.u.e;
import glide.d_.b.u.i;
import glide.d_.b.u.p;
import glide.d_.b.u.q;
import glide.d_.b.u.u;
import glide.d_.b.w.a.f;
import glide.d_.b.w.r;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a implements Thread.UncaughtExceptionHandler {
    public static a l;
    public static volatile boolean m;
    public static volatile ThreadLocal<Boolean> n = new ThreadLocal<>();
    public static ArrayList<glide.d_.b.m.b> o = new ArrayList<>();
    public Thread.UncaughtExceptionHandler a;
    public glide.d_.b.m.c b;

    /* renamed from: c, reason: collision with root package name */
    public glide.d_.b.m.c f921c;

    /* renamed from: d, reason: collision with root package name */
    public volatile int f922d = 0;

    /* renamed from: e, reason: collision with root package name */
    public volatile int f923e = 0;

    /* renamed from: f, reason: collision with root package name */
    public ConcurrentHashMap<String, Object> f924f = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, Object> g = new ConcurrentHashMap<>();
    public Stack<Thread.UncaughtExceptionHandler> h = new Stack<>();
    public HashMap<Thread, Throwable> i = new HashMap<>();
    public volatile int j = 0;
    public Runnable k = new RunnableC0033a();

    /* renamed from: glide.d_.b.m.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class RunnableC0033a implements Runnable {
        public RunnableC0033a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p.a("Recheck uncaught exception handler.");
            if (a.this.j < 3) {
                a.l(a.this);
                a.this.x();
                r.b().f(a.this.k, 30000L);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b extends e.a {
        public boolean a = false;

        public b(a aVar) {
        }

        @Override // glide.d_.b.u.e.a
        public boolean a(String str) {
            if (!this.a && str.contains("android.os.Looper.loop")) {
                this.a = true;
            }
            return !this.a;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class c implements Runnable {
        public final /* synthetic */ Throwable a;

        public c(Throwable th) {
            this.a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                glide.d_.b.k.a d2 = glide.d_.b.k.a.d(System.currentTimeMillis(), n.x(), null, this.a);
                d2.l("userdefine", 1);
                glide.d_.b.k.a a = glide.e().a(CrashType.CUSTOM_JAVA, d2);
                if (a != null) {
                    glide.d_.b.t.e.a().g(a.I());
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class d implements Runnable {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                glide.d_.b.k.a aVar = new glide.d_.b.k.a();
                aVar.l("data", this.a);
                aVar.l("userdefine", 1);
                glide.d_.b.k.a a = glide.e().a(CrashType.CUSTOM_JAVA, aVar);
                if (a != null) {
                    glide.d_.b.t.e.a().g(a.I());
                }
            } catch (Throwable unused) {
            }
        }
    }

    public a() {
        x();
        if (Npth.getConfigManager().isRegisterJavaCrashEnable()) {
            f(5000L);
        }
    }

    public static int b(Throwable th, Thread thread) {
        int i = 0;
        for (int i2 = 0; i2 < o.size(); i2++) {
            try {
                try {
                    i |= o.get(i2).a(th, thread);
                } catch (Throwable th2) {
                    glide.d_.b.d.a().c("NPTH_CATCH", th2);
                }
            } catch (Throwable unused) {
            }
        }
        return i;
    }

    public static a c() {
        if (l == null) {
            l = new a();
        }
        return l;
    }

    public static void k(Throwable th) {
        if (th == null) {
            return;
        }
        try {
            r.b().e(new c(th));
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ int l(a aVar) {
        int i = aVar.j;
        aVar.j = i + 1;
        return i;
    }

    public static Throwable m(Throwable th, Thread thread) {
        for (int i = 0; i < o.size(); i++) {
            try {
                try {
                    o.get(i).b(th, thread);
                } catch (Throwable th2) {
                    return th2;
                }
            } catch (Throwable unused) {
            }
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return null;
        }
        try {
            Looper.loop();
            return null;
        } catch (Throwable th3) {
            return th3;
        }
    }

    public static boolean o() {
        return m;
    }

    public static boolean p(long j) {
        return e.a(j);
    }

    public static void t(String str) {
        if (str == null) {
            return;
        }
        try {
            r.b().e(new d(str));
        } catch (Throwable unused) {
        }
    }

    public static boolean v() {
        Boolean bool = n.get();
        return bool != null && bool.booleanValue();
    }

    public final void A() {
        File b2 = glide.d_.b.u.n.b(n.x());
        File a = glide.d_.b.u.n.a();
        if (i.y(b2) && i.y(a)) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        while (!k.c() && SystemClock.uptimeMillis() - uptimeMillis < 10000) {
            try {
                SystemClock.sleep(500L);
            } catch (Throwable unused) {
            }
        }
    }

    public final boolean B() {
        return glide.d_.b.w.b.b("exception_modules", "oom_callback") == 1;
    }

    public final String d(File file, boolean z, Throwable th, String str, Thread thread, boolean z2) {
        String absolutePath = file.getAbsolutePath();
        this.g.put(file.getName(), file);
        try {
            file.getParentFile().mkdirs();
            file.createNewFile();
            NativeImpl.n(absolutePath);
        } catch (Throwable unused) {
        }
        String str2 = null;
        if (z2) {
            int z3 = NativeImpl.z(absolutePath);
            if (z3 > 0) {
                try {
                    NativeImpl.c(z3, glide.d_.b.u.a.j(n.x()));
                    NativeImpl.c(z3, "\n");
                    NativeImpl.c(z3, th.getMessage());
                    NativeImpl.c(z3, "\n");
                    NativeImpl.c(z3, th.getClass().getName());
                    if (th.getMessage() != null) {
                        NativeImpl.c(z3, ": ");
                        NativeImpl.c(z3, th.getMessage());
                    }
                    NativeImpl.c(z3, "\n");
                    NativeImpl.c(z3, thread.getName());
                    NativeImpl.c(z3, "\n");
                } catch (Throwable unused2) {
                }
                try {
                    NativeImpl.c(z3, "stack:");
                    NativeImpl.c(z3, "\n");
                } catch (Throwable unused3) {
                }
                u.k(th, z3);
                NativeImpl.k(z3);
            }
        } else {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                if (q.e(32768)) {
                    throw new RuntimeException("test exception before write stack");
                }
                fileOutputStream.write((glide.d_.b.u.a.j(n.x()) + "\n").getBytes());
                fileOutputStream.write((th.getMessage() + "\n").getBytes());
                fileOutputStream.write((th + "\n").getBytes());
                fileOutputStream.write((thread.getName() + "\n").getBytes());
                try {
                    fileOutputStream.write("stack:\n".getBytes());
                } catch (Throwable unused4) {
                }
                try {
                } catch (Throwable th2) {
                    try {
                        if (q.e(16384)) {
                            throw new RuntimeException("test exception system write stack");
                        }
                        th.printStackTrace(new PrintStream(fileOutputStream));
                    } catch (Throwable th3) {
                        try {
                            fileOutputStream.write("err:\n".getBytes());
                            fileOutputStream.write((th2 + "\n").getBytes());
                            fileOutputStream.write((th3 + "\n").getBytes());
                        } catch (Throwable unused5) {
                        }
                    }
                }
                if (q.e(8192)) {
                    throw new RuntimeException("test exception npth write stack");
                }
                str2 = u.c(th, thread, new PrintStream(fileOutputStream), Looper.getMainLooper() == Looper.myLooper() ? new b(this) : new e.a());
                glide.d_.b.u.k.a(fileOutputStream);
                glide.d_.b.u.k.a(fileOutputStream);
            } catch (Throwable unused6) {
            }
        }
        return str2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:11|(1:13)|14|(2:15|16)|(3:161|162|(25:164|19|20|(1:22)(1:157)|23|(20:(1:26)|29|30|31|(1:33)(1:153)|(13:37|38|(3:41|42|43)|91|(1:93)|(1:95)(1:147)|96|98|(3:133|134|(6:139|140|141|127|128|(4:(2:106|107)|108|57|58)(3:1d3|113|114)))|100|(3:119|120|(6:124|125|126|127|128|(0)(0)))|102|(0)(0))|152|151|38|(3:41|42|43)|91|(0)|(0)(0)|96|98|(0)|100|(0)|102|(0)(0))|156|30|31|(0)(0)|(13:37|38|(0)|91|(0)|(0)(0)|96|98|(0)|100|(0)|102|(0)(0))|152|151|38|(0)|91|(0)|(0)(0)|96|98|(0)|100|(0)|102|(0)(0)))|18|19|20|(0)(0)|23|(0)|156|30|31|(0)(0)|(0)|152|151|38|(0)|91|(0)|(0)(0)|96|98|(0)|100|(0)|102|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x01b4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01b5, code lost:
    
        r9 = r2;
        r3 = r3;
        r4 = r4;
        r5 = r5;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x00c1, code lost:
    
        r1 = com.apm.insight.CrashType.LAUNCH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01ee, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01ef, code lost:
    
        r5 = r10;
        r4 = r12;
        r7 = r25;
        r9 = r24;
        r3 = 1;
        r20 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x01f7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x01f8, code lost:
    
        r5 = r10;
        r4 = r12;
        r7 = r25;
        r9 = r24;
        r3 = 1;
        r20 = false;
        r21 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a6, code lost:
    
        if (glide.d_.b.n.z().isCrashIgnored(r7) != false) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x017e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0139 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0110 A[Catch: all -> 0x01e7, TryCatch #2 {all -> 0x01e7, blocks: (B:43:0x00fd, B:91:0x0100, B:93:0x0106, B:95:0x010d, B:96:0x0112, B:147:0x0110), top: B:42:0x00fd }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0067 A[Catch: all -> 0x01f7, TryCatch #10 {all -> 0x01f7, blocks: (B:22:0x0064, B:23:0x0069, B:26:0x009e, B:157:0x0067), top: B:20:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064 A[Catch: all -> 0x01f7, TRY_ENTER, TryCatch #10 {all -> 0x01f7, blocks: (B:22:0x0064, B:23:0x0069, B:26:0x009e, B:157:0x0067), top: B:20:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0207 A[Catch: all -> 0x0232, TRY_LEAVE, TryCatch #7 {all -> 0x0232, blocks: (B:47:0x0201, B:49:0x0207), top: B:46:0x0201 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0106 A[Catch: all -> 0x01e7, TryCatch #2 {all -> 0x01e7, blocks: (B:43:0x00fd, B:91:0x0100, B:93:0x0106, B:95:0x010d, B:96:0x0112, B:147:0x0110), top: B:42:0x00fd }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010d A[Catch: all -> 0x01e7, TryCatch #2 {all -> 0x01e7, blocks: (B:43:0x00fd, B:91:0x0100, B:93:0x0106, B:95:0x010d, B:96:0x0112, B:147:0x0110), top: B:42:0x00fd }] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v7, types: [glide.d_.b.a.a] */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.apm.insight.CrashType] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v4, types: [long] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v6, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Throwable e(java.lang.Thread r24, java.lang.Throwable r25) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.d_.b.m.a.e(java.lang.Thread, java.lang.Throwable):java.lang.Throwable");
    }

    public void f(long j) {
        r.b().j(this.k);
        r.b().f(this.k, j);
    }

    public void g(glide.d_.b.m.c cVar) {
        this.b = cVar;
    }

    public void h(String str) {
        this.f924f.put(str, new Object());
    }

    public final void i(Thread thread, Throwable th, boolean z, long j) {
        List<IOOMCallback> a = glide.d_.b.w.q.a().a();
        CrashType crashType = z ? CrashType.LAUNCH : CrashType.JAVA;
        Iterator<IOOMCallback> it = a.iterator();
        while (it.hasNext()) {
            try {
                it.next().onCrash(crashType, th, thread, j);
            } catch (Throwable th2) {
                p.h(th2);
            }
        }
    }

    public void j(Thread thread, Throwable th, boolean z, glide.d_.b.k.a aVar) {
        List<ICrashCallback> h;
        CrashType crashType;
        if (z) {
            h = glide.d_.b.w.q.a().e();
            crashType = CrashType.LAUNCH;
        } else {
            h = glide.d_.b.w.q.a().h();
            crashType = CrashType.JAVA;
        }
        for (ICrashCallback iCrashCallback : h) {
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                iCrashCallback.onCrash(crashType, u.b(th), thread);
                aVar.s("callback_cost_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            } catch (Throwable th2) {
                p.h(th2);
                aVar.s("callback_err_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            }
        }
    }

    public void n(glide.d_.b.m.c cVar) {
        this.f921c = cVar;
    }

    public boolean q(String str) {
        return this.f924f.containsKey(str);
    }

    public final boolean r(Thread thread, Throwable th) {
        ICrashFilter g = n.n().g();
        if (g == null) {
            return true;
        }
        try {
            return g.onJavaCrashFilter(th, thread);
        } catch (Throwable unused) {
            return true;
        }
    }

    public final void u(Thread thread, Throwable th) {
        if (q.e(512)) {
            return;
        }
        y(thread, th);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        do {
            th = e(thread, th);
        } while (th != null);
    }

    public final void x() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            if (defaultUncaughtExceptionHandler != null) {
                p.a("Put this uncaught exception handler to stack. " + defaultUncaughtExceptionHandler.getClass().getName());
                this.h.push(defaultUncaughtExceptionHandler);
            }
            this.a = defaultUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    public final void y(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler pop;
        try {
            if (!this.h.isEmpty() && (pop = this.h.pop()) != null) {
                this.a = pop;
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
            if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != this) {
                p.a("mDefaultHandler != null, call mDefaultHandler.");
                this.a.uncaughtException(thread, th);
                return;
            }
        } catch (Throwable unused) {
        }
        p.a("Uncaught exception handler null, kill process.");
        Process.killProcess(Process.myPid());
    }

    public final void z() {
        synchronized (this) {
            this.f923e--;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        while (this.f923e != 0 && SystemClock.uptimeMillis() - uptimeMillis < 10000) {
            SystemClock.sleep(50L);
        }
    }
}
