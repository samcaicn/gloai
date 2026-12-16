package com.apm.insight.g;

import android.content.Context;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.ICrashFilter;
import com.apm.insight.IOOMCallback;
import com.apm.insight.Npth;
import com.apm.insight.g;
import com.apm.insight.k.l;
import com.apm.insight.l.e;
import com.apm.insight.l.i;
import com.apm.insight.l.k;
import com.apm.insight.l.o;
import com.apm.insight.l.q;
import com.apm.insight.l.r;
import com.apm.insight.l.v;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.a.f;
import com.apm.insight.runtime.p;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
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

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    private static a f629a = null;
    private static volatile boolean i = false;
    private static volatile ThreadLocal<Boolean> j = new ThreadLocal<>();
    private static ArrayList<b> o = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f630b;

    /* renamed from: c, reason: collision with root package name */
    private c f631c;
    private c d;
    private volatile int e = 0;
    private volatile int f = 0;
    private ConcurrentHashMap<String, Object> g = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Object> h = new ConcurrentHashMap<>();
    private Stack<Thread.UncaughtExceptionHandler> k = new Stack<>();
    private HashMap<Thread, Throwable> l = new HashMap<>();
    private volatile int m = 0;
    private Runnable n = new Runnable() { // from class: com.apm.insight.g.a.1
        @Override // java.lang.Runnable
        public void run() {
            q.a((Object) "Recheck uncaught exception handler.");
            if (a.this.m < 3) {
                a.b(a.this);
                a.this.d();
                com.apm.insight.runtime.q.b().a(a.this.n, 30000L);
            }
        }
    };

    private a() {
        d();
        if (Npth.getConfigManager().isRegisterJavaCrashEnable()) {
            a(PushUIConfigWrapper.dismissTime);
        }
    }

    private static int a(Throwable th, Thread thread) {
        int i2 = 0;
        for (int i3 = 0; i3 < o.size(); i3++) {
            try {
                try {
                    i2 |= ((b) ZeusTransformUtils.preCheckCast(o.get(i3), b.class, "com.byted.broadcast.lite")).a(th, thread);
                } catch (Throwable th2) {
                    com.apm.insight.b.a().a("NPTH_CATCH", th2);
                }
            } catch (Throwable unused) {
            }
        }
        return i2;
    }

    public static a a() {
        if (f629a == null) {
            f629a = new a();
        }
        return f629a;
    }

    private String a(File file, boolean z, Throwable th, String str, Thread thread, boolean z2) {
        String absolutePath = file.getAbsolutePath();
        this.h.put(file.getName(), file);
        try {
            file.getParentFile().mkdirs();
            file.createNewFile();
            NativeImpl.c(absolutePath);
        } catch (Throwable unused) {
        }
        String str2 = null;
        if (z2) {
            int h = NativeImpl.h(absolutePath);
            if (h > 0) {
                try {
                    NativeImpl.a(h, com.apm.insight.l.a.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
                    NativeImpl.a(h, "\n");
                    NativeImpl.a(h, th.getMessage());
                    NativeImpl.a(h, "\n");
                    NativeImpl.a(h, th.getClass().getName());
                    if (th.getMessage() != null) {
                        NativeImpl.a(h, ": ");
                        NativeImpl.a(h, th.getMessage());
                    }
                    NativeImpl.a(h, "\n");
                    NativeImpl.a(h, thread.getName());
                    NativeImpl.a(h, "\n");
                } catch (Throwable unused2) {
                }
                try {
                    NativeImpl.a(h, "stack:");
                    NativeImpl.a(h, "\n");
                } catch (Throwable unused3) {
                }
                v.a(th, h);
                NativeImpl.b(h);
            }
        } else {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file, true);
                if (r.a(32768)) {
                    throw new RuntimeException("test exception before write stack");
                }
                fileOutputStream.write((com.apm.insight.l.a.c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) + "\n").getBytes());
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
                        if (r.a(16384)) {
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
                if (r.a(8192)) {
                    throw new RuntimeException("test exception npth write stack");
                }
                str2 = v.a(th, thread, new PrintStream(fileOutputStream), Looper.getMainLooper() == Looper.myLooper() ? new e.a() { // from class: com.apm.insight.g.a.2

                    /* renamed from: a, reason: collision with root package name */
                    boolean f633a = false;

                    @Override // com.apm.insight.l.e.a
                    public boolean a(String str3) {
                        if (!this.f633a && str3.contains("android.os.Looper.loop")) {
                            this.f633a = true;
                        }
                        return !this.f633a;
                    }
                } : new e.a());
                k.a(fileOutputStream);
                k.a(fileOutputStream);
            } catch (Throwable unused6) {
            }
        }
        return str2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(31:11|(1:13)|14|(2:15|16)|(3:166|167|(26:169|19|20|(1:22)(1:162)|23|(21:(1:26)|29|30|31|(1:33)(1:158)|(14:37|38|(3:41|42|43)|91|92|(1:94)|(1:96)(1:150)|97|98|(3:134|135|(6:140|141|142|127|128|(4:(2:106|107)|108|57|58)(3:200|113|114)))|100|(3:119|120|(6:124|125|126|127|128|(0)(0)))|102|(0)(0))|157|156|38|(3:41|42|43)|91|92|(0)|(0)(0)|97|98|(0)|100|(0)|102|(0)(0))|161|30|31|(0)(0)|(14:37|38|(0)|91|92|(0)|(0)(0)|97|98|(0)|100|(0)|102|(0)(0))|157|156|38|(0)|91|92|(0)|(0)(0)|97|98|(0)|100|(0)|102|(0)(0)))|18|19|20|(0)(0)|23|(0)|161|30|31|(0)(0)|(0)|157|156|38|(0)|91|92|(0)|(0)(0)|97|98|(0)|100|(0)|102|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(32:11|(1:13)|14|15|16|(3:166|167|(26:169|19|20|(1:22)(1:162)|23|(21:(1:26)|29|30|31|(1:33)(1:158)|(14:37|38|(3:41|42|43)|91|92|(1:94)|(1:96)(1:150)|97|98|(3:134|135|(6:140|141|142|127|128|(4:(2:106|107)|108|57|58)(3:200|113|114)))|100|(3:119|120|(6:124|125|126|127|128|(0)(0)))|102|(0)(0))|157|156|38|(3:41|42|43)|91|92|(0)|(0)(0)|97|98|(0)|100|(0)|102|(0)(0))|161|30|31|(0)(0)|(14:37|38|(0)|91|92|(0)|(0)(0)|97|98|(0)|100|(0)|102|(0)(0))|157|156|38|(0)|91|92|(0)|(0)(0)|97|98|(0)|100|(0)|102|(0)(0)))|18|19|20|(0)(0)|23|(0)|161|30|31|(0)(0)|(0)|157|156|38|(0)|91|92|(0)|(0)(0)|97|98|(0)|100|(0)|102|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01e1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01e2, code lost:
    
        r9 = r2;
        r3 = r3;
        r4 = r4;
        r5 = r5;
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0214, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0215, code lost:
    
        r5 = r10;
        r4 = r12;
        r7 = r25;
        r9 = r24;
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x00d3, code lost:
    
        r1 = com.apm.insight.CrashType.LAUNCH;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x021d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x021e, code lost:
    
        r5 = r10;
        r4 = r12;
        r7 = r25;
        r9 = r24;
        r3 = 1;
        r17 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0226, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0227, code lost:
    
        r5 = r10;
        r4 = r12;
        r7 = r25;
        r9 = r24;
        r3 = 1;
        r17 = false;
        r21 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b8, code lost:
    
        if (com.apm.insight.g.i().isCrashIgnored(r7) != false) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0166 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x013d A[Catch: all -> 0x0214, TRY_ENTER, TryCatch #10 {all -> 0x0214, blocks: (B:92:0x012d, B:97:0x013f, B:150:0x013d), top: B:91:0x012d }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0069 A[Catch: all -> 0x0226, TryCatch #6 {all -> 0x0226, blocks: (B:22:0x0066, B:23:0x006b, B:26:0x00b0, B:162:0x0069), top: B:20:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0066 A[Catch: all -> 0x0226, TRY_ENTER, TryCatch #6 {all -> 0x0226, blocks: (B:22:0x0066, B:23:0x006b, B:26:0x00b0, B:162:0x0069), top: B:20:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0236 A[Catch: all -> 0x0261, TRY_LEAVE, TryCatch #1 {all -> 0x0261, blocks: (B:47:0x0230, B:49:0x0236), top: B:46:0x0230 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0133 A[Catch: all -> 0x0123, TRY_ENTER, TryCatch #4 {all -> 0x0123, blocks: (B:43:0x011f, B:94:0x0133, B:96:0x013a), top: B:42:0x011f }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013a A[Catch: all -> 0x0123, TRY_LEAVE, TryCatch #4 {all -> 0x0123, blocks: (B:43:0x011f, B:94:0x0133, B:96:0x013a), top: B:42:0x011f }] */
    /* JADX WARN: Type inference failed for: r2v12, types: [com.apm.insight.a.a] */
    /* JADX WARN: Type inference failed for: r2v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r3v12, types: [com.apm.insight.CrashType] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v7, types: [long] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v8, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Throwable a(java.lang.Thread r24, java.lang.Throwable r25) {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.g.a.a(java.lang.Thread, java.lang.Throwable):java.lang.Throwable");
    }

    private void a(Thread thread, Throwable th, boolean z, long j2) {
        List<IOOMCallback> a2 = p.a().a();
        CrashType crashType = z ? CrashType.LAUNCH : CrashType.JAVA;
        Iterator<IOOMCallback> it = a2.iterator();
        while (it.hasNext()) {
            try {
                ((IOOMCallback) ZeusTransformUtils.preCheckCast(it.next(), IOOMCallback.class, "com.byted.broadcast.lite")).onCrash(crashType, th, thread, j2);
            } catch (Throwable th2) {
                q.b(th2);
            }
        }
    }

    public static void a(final Throwable th) {
        if (th == null) {
            return;
        }
        try {
            com.apm.insight.runtime.q.b().a(new Runnable() { // from class: com.apm.insight.g.a.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.apm.insight.entity.a a2 = com.apm.insight.entity.a.a(System.currentTimeMillis(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (Thread) null, th);
                        a2.a("userdefine", (Object) 1);
                        com.apm.insight.entity.a a3 = f.a().a(CrashType.CUSTOM_JAVA, a2);
                        if (a3 != null) {
                            com.apm.insight.k.e.a().b(a3.h());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    static /* synthetic */ int b(a aVar) {
        int i2 = aVar.m;
        aVar.m = i2 + 1;
        return i2;
    }

    private static Throwable b(Throwable th, Thread thread) {
        for (int i2 = 0; i2 < o.size(); i2++) {
            try {
                try {
                    ((b) ZeusTransformUtils.preCheckCast(o.get(i2), b.class, "com.byted.broadcast.lite")).b(th, thread);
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

    public static boolean b() {
        return i;
    }

    public static boolean b(long j2) {
        return e.a(j2);
    }

    private boolean b(Thread thread, Throwable th) {
        ICrashFilter b2 = g.b().b();
        if (b2 == null) {
            return true;
        }
        try {
            return b2.onJavaCrashFilter(th, thread);
        } catch (Throwable unused) {
            return true;
        }
    }

    public static void c(final String str) {
        if (str == null) {
            return;
        }
        try {
            com.apm.insight.runtime.q.b().a(new Runnable() { // from class: com.apm.insight.g.a.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.apm.insight.entity.a aVar = new com.apm.insight.entity.a();
                        aVar.a("data", (Object) str);
                        aVar.a("userdefine", (Object) 1);
                        com.apm.insight.entity.a a2 = f.a().a(CrashType.CUSTOM_JAVA, aVar);
                        if (a2 != null) {
                            com.apm.insight.k.e.a().b(a2.h());
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    private void c(Thread thread, Throwable th) {
        if (r.a(512)) {
            return;
        }
        d(thread, th);
    }

    public static boolean c() {
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(j.get(), Boolean.class, "com.byted.broadcast.lite");
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            if (defaultUncaughtExceptionHandler != null) {
                q.a((Object) ("Put this uncaught exception handler to stack. " + defaultUncaughtExceptionHandler.getClass().getName()));
                this.k.push(defaultUncaughtExceptionHandler);
            }
            this.f630b = defaultUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    private void d(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        try {
            if (!this.k.isEmpty() && (uncaughtExceptionHandler = (Thread.UncaughtExceptionHandler) ZeusTransformUtils.preCheckCast(this.k.pop(), Thread.UncaughtExceptionHandler.class, "com.byted.broadcast.lite")) != null) {
                this.f630b = uncaughtExceptionHandler;
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f630b;
            if (uncaughtExceptionHandler2 != null && uncaughtExceptionHandler2 != this) {
                q.a((Object) "mDefaultHandler != null, call mDefaultHandler.");
                this.f630b.uncaughtException(thread, th);
                return;
            }
        } catch (Throwable unused) {
        }
        q.a((Object) "Uncaught exception handler null, kill process.");
        Process.killProcess(Process.myPid());
    }

    private void e() {
        synchronized (this) {
            this.f--;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        while (this.f != 0 && SystemClock.uptimeMillis() - uptimeMillis < 10000) {
            SystemClock.sleep(50L);
        }
    }

    private void f() {
        File a2 = o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        File a3 = o.a();
        if (i.b(a2) && i.b(a3)) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        while (!l.a() && SystemClock.uptimeMillis() - uptimeMillis < 10000) {
            try {
                SystemClock.sleep(500L);
            } catch (Throwable unused) {
            }
        }
    }

    private boolean g() {
        return com.apm.insight.runtime.a.a("exception_modules", "oom_callback") == 1;
    }

    public void a(long j2) {
        com.apm.insight.runtime.q.b().b(this.n);
        com.apm.insight.runtime.q.b().a(this.n, j2);
    }

    public void a(c cVar) {
        this.f631c = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
    }

    public void a(String str) {
        this.g.put(str, new Object());
    }

    public void a(Thread thread, Throwable th, boolean z, com.apm.insight.entity.a aVar) {
        List<ICrashCallback> c2;
        CrashType crashType;
        if (z) {
            c2 = p.a().b();
            crashType = CrashType.LAUNCH;
        } else {
            c2 = p.a().c();
            crashType = CrashType.JAVA;
        }
        Iterator<ICrashCallback> it = c2.iterator();
        while (it.hasNext()) {
            ICrashCallback iCrashCallback = (ICrashCallback) ZeusTransformUtils.preCheckCast(it.next(), ICrashCallback.class, "com.byted.broadcast.lite");
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                iCrashCallback.onCrash(crashType, v.a(th), thread);
                aVar.b("callback_cost_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            } catch (Throwable th2) {
                q.b(th2);
                aVar.b("callback_err_" + iCrashCallback.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - uptimeMillis));
            }
        }
    }

    public void b(c cVar) {
        this.d = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
    }

    public boolean b(String str) {
        return this.g.containsKey(str);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        do {
            th = a(thread, th);
        } while (th != null);
    }
}
