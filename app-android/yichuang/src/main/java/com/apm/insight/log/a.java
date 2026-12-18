package com.apm.insight.log;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import com.apm.insight.log.a_.a;
import com.apm.insight.log.a_.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static int f744a = 3;

    /* renamed from: b, reason: collision with root package name */
    private static volatile boolean f745b = false;

    /* renamed from: c, reason: collision with root package name */
    private static volatile Set<String> f746c = null;
    private static volatile boolean d = false;
    private static com.apm.insight.log.a_.a e;
    private static HandlerThread g;
    private static Handler h;
    private static HashMap<String, com.apm.insight.log.a_.a> f = new HashMap<>();
    private static long i = -1;
    private static boolean j = false;
    private static Object k = new Object();

    public static boolean a(VLogConfig vLogConfig) {
        boolean z = false;
        if (vLogConfig == null) {
            return false;
        }
        try {
            com.apm.insight.log.a_.a.a(new c());
            synchronized (k) {
                if (j) {
                    return false;
                }
                j = true;
                f744a = vLogConfig.getLevel();
                boolean a2 = c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(vLogConfig.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                boolean isOffloadMainThreadWrite = vLogConfig.isOffloadMainThreadWrite();
                if (!isOffloadMainThreadWrite && vLogConfig.isMainThreadSpeedUp() && a2) {
                    z = true;
                }
                if (!a2) {
                    vLogConfig.setMaxDirSize((int) (vLogConfig.getMaxDirSize() * vLogConfig.getSubProcessMaxDirSizeRatio()));
                }
                glide.a(new a.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(vLogConfig.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a("default").a(vLogConfig.getLevel() - 2).a(f745b).b(vLogConfig.getLogDirPath()).b(vLogConfig.getPerSize()).c(z ? (vLogConfig.getMaxDirSize() / 3) << 1 : vLogConfig.getMaxDirSize()).d(vLogConfig.getLogFileExpDays()).c(vLogConfig.getBufferDirPath()).e(a2 ? 65536 : 32768).f(a2 ? 196608 : 65536).a(a.d.f762a).a(a.g.f771a).a(a.e.f766b).a(vLogConfig.isCompress() ? a.c.f760b : a.c.f759a).a(vLogConfig.isEncrypt() ? a.f.f769b : a.f.f768a).a(vLogConfig.isEncrypt() ? a.EnumC0047a.f754b : a.EnumC0047a.f753a).d(vLogConfig.getPubKey()).a());
                if (isOffloadMainThreadWrite && a2) {
                    HandlerThread handlerThread = new HandlerThread("volc_log_delegate");
                    g = handlerThread;
                    handlerThread.start();
                    h = new com.apm.insight.log.b(g.getLooper());
                }
                if (z) {
                    e = new a.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(vLogConfig.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a("main").a(vLogConfig.getLevel() - 2).a(f745b).b(vLogConfig.getLogDirPath()).b(vLogConfig.getPerSize() / 2).c(vLogConfig.getMaxDirSize() / 3).d(vLogConfig.getLogFileExpDays()).c(vLogConfig.getBufferDirPath()).e(32768).f(98304).a(a.d.f762a).a(a.g.f771a).a(a.e.f766b).a(vLogConfig.isCompress() ? a.c.f760b : a.c.f759a).a(vLogConfig.isEncrypt() ? a.f.f769b : a.f.f768a).a(vLogConfig.isEncrypt() ? a.EnumC0047a.f754b : a.EnumC0047a.f753a).d(vLogConfig.getPubKey()).a();
                }
                vLogConfig.getBufferDirPath();
                vLogConfig.getLogDirPath();
                d = true;
                return true;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(int i2, String str) {
        return i2 >= f744a;
    }

    public static void a(String str, String str2) {
        if (b(2, str)) {
            boolean a2 = c.a();
            if (a2 && h != null) {
                a(2, str, str2);
                return;
            }
            com.apm.insight.log.a_.a aVar = e;
            if (aVar != null && a2) {
                aVar.a(str, str2);
            } else {
                glide.a(str, str2);
            }
        }
    }

    public static void b(String str, String str2) {
        if (b(3, str)) {
            boolean a2 = c.a();
            if (a2 && h != null) {
                a(3, str, str2);
                return;
            }
            com.apm.insight.log.a_.a aVar = e;
            if (aVar != null && a2) {
                aVar.b(str, str2);
            } else {
                glide.b(str, str2);
            }
        }
    }

    public static void c(String str, String str2) {
        if (b(4, str)) {
            boolean a2 = c.a();
            if (a2 && h != null) {
                a(4, str, str2);
                return;
            }
            com.apm.insight.log.a_.a aVar = e;
            if (aVar != null && a2) {
                aVar.c(str, str2);
            } else {
                glide.c(str, str2);
            }
        }
    }

    public static void d(String str, String str2) {
        if (b(5, str)) {
            boolean a2 = c.a();
            if (a2 && h != null) {
                a(5, str, str2);
                return;
            }
            com.apm.insight.log.a_.a aVar = e;
            if (aVar != null && a2) {
                aVar.d(str, str2);
            } else {
                glide.d(str, str2);
            }
        }
    }

    public static void e(String str, String str2) {
        if (b(6, str)) {
            boolean a2 = c.a();
            if (a2 && h != null) {
                a(6, str, str2);
                return;
            }
            com.apm.insight.log.a_.a aVar = e;
            if (aVar != null && a2) {
                aVar.e(str, str2);
            } else {
                glide.e(str, str2);
            }
        }
    }

    public static void a() {
        Handler handler = h;
        if (handler != null) {
            handler.sendEmptyMessage(2);
        }
        glide.b();
        com.apm.insight.log.a_.a aVar = e;
        if (aVar != null) {
            aVar.b();
        }
        Iterator<com.apm.insight.log.a_.a> it = glide.values().iterator();
        while (it.hasNext()) {
            ((com.apm.insight.log.a_.a) ZeusTransformUtils.preCheckCast(it.next(), com.apm.insight.log.a_.a.class, "com.byted.broadcast.lite")).b();
        }
    }

    public static void a(int i2) {
        f744a = i2;
        int i3 = i2 - 2;
        glide.a(i3);
        com.apm.insight.log.a_.a aVar = e;
        if (aVar != null) {
            aVar.b(i3);
        }
    }

    public static HashMap<String, String> b() {
        return glide.c();
    }

    public static void c() {
        glide.a();
        com.apm.insight.log.a_.a aVar = e;
        if (aVar != null) {
            aVar.a();
        }
        if (h != null) {
            g.quit();
            g = null;
            h = null;
        }
    }

    public static void d() {
        glide.a();
        com.apm.insight.log.a_.a aVar = e;
        if (aVar != null) {
            aVar.a();
        }
        if (h != null) {
            g.quit();
            g = null;
            h = null;
        }
    }

    private static void a(int i2, String str, String str2) {
        a(i2, str, str2, null, 0, null);
    }

    private static void a(int i2, String str, String str2, Throwable th, int i3, Object obj) {
        e();
        C0046a a2 = C0046a.a();
        a2.f747a = i2;
        a2.f748b = str;
        a2.f749c = str2;
        a2.d = null;
        a2.e = 0;
        a2.f = null;
        a2.g = i;
        a2.h = System.currentTimeMillis();
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = a2;
        h.sendMessage(obtain);
    }

    private static void e() {
        if (i == -1) {
            i = Process.myTid();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.apm.insight.log.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class C0046a {
        private static final Object i = new Object();
        private static C0046a j;
        private static int k;

        /* renamed from: a, reason: collision with root package name */
        public int f747a;

        /* renamed from: b, reason: collision with root package name */
        public String f748b;

        /* renamed from: c, reason: collision with root package name */
        public String f749c;
        public Throwable d;
        public int e = 0;
        public Object f;
        public long g;
        public long h;
        private C0046a l;

        private C0046a() {
        }

        public static C0046a a() {
            synchronized (i) {
                C0046a c0046a = j;
                if (c0046a != null) {
                    j = c0046a.l;
                    c0046a.l = null;
                    k--;
                    return c0046a;
                }
                return new C0046a();
            }
        }

        public final void b() {
            this.f748b = null;
            this.f749c = null;
            this.d = null;
            this.e = 0;
            this.f = null;
            this.g = -1L;
            this.h = 0L;
            this.l = null;
            synchronized (i) {
                int i2 = k;
                if (i2 < 50) {
                    this.l = j;
                    j = this;
                    k = i2 + 1;
                }
            }
        }
    }

    public static b a(String str) {
        com.apm.insight.log.a_.a aVar = (com.apm.insight.log.a_.a) ZeusTransformUtils.preCheckCast(glide.get(str), com.apm.insight.log.a_.a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            return null;
        }
        return new b(aVar);
    }

    public static b a(String str, VLogConfig vLogConfig) {
        if (vLogConfig == null) {
            return null;
        }
        if (!d) {
            try {
                com.apm.insight.log.a_.a.a(new c());
            } catch (Throwable unused) {
                return null;
            }
        }
        if (!c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(vLogConfig.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            vLogConfig.setMaxDirSize((int) (vLogConfig.getMaxDirSize() * vLogConfig.getSubProcessMaxDirSizeRatio()));
        }
        com.apm.insight.log.a_.a a2 = new a.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(vLogConfig.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(str).a(vLogConfig.getLevel() - 2).a(f745b).b(vLogConfig.getLogDirPath()).b(vLogConfig.getPerSize()).c(vLogConfig.getMaxDirSize()).d(vLogConfig.getLogFileExpDays()).c(vLogConfig.getBufferDirPath()).e(65536).f(196608).a(a.d.f762a).a(a.g.f771a).a(a.e.f766b).a(vLogConfig.isCompress() ? a.c.f760b : a.c.f759a).a(vLogConfig.isEncrypt() ? a.f.f769b : a.f.f768a).a(vLogConfig.isEncrypt() ? a.EnumC0047a.f754b : a.EnumC0047a.f753a).d(vLogConfig.getPubKey()).a();
        if (a2 == null) {
            return null;
        }
        glide.put(str, a2);
        return new b(a2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class b implements ILog {

        /* renamed from: a, reason: collision with root package name */
        private final com.apm.insight.log.a_.a f774a;

        b(com.apm.insight.log.a_.a aVar) {
            this.f774a = aVar;
        }

        @Override // com.apm.insight.log.ILog
        public final void v(String str, String str2) {
            if (a.b(2, str)) {
                this.f774a.a(str, str2);
            }
        }

        @Override // com.apm.insight.log.ILog
        public final void d(String str, String str2) {
            if (a.b(3, str)) {
                this.f774a.b(str, str2);
            }
        }

        @Override // com.apm.insight.log.ILog
        public final void i(String str, String str2) {
            if (a.b(4, str)) {
                this.f774a.c(str, str2);
            }
        }

        @Override // com.apm.insight.log.ILog
        public final void w(String str, String str2) {
            if (a.b(5, str)) {
                this.f774a.d(str, str2);
            }
        }

        @Override // com.apm.insight.log.ILog
        public final void e(String str, String str2) {
            if (a.b(6, str)) {
                this.f774a.e(str, str2);
            }
        }

        @Override // com.apm.insight.log.ILog
        public final long getNativeRef() {
            return this.f774a.e();
        }

        @Override // com.apm.insight.log.ILog
        public final List<String> getFiles(long j, long j2) {
            ArrayList arrayList = new ArrayList();
            try {
                File[] a2 = this.f774a.a(j * 1000, j2 * 1000);
                for (File file : a2) {
                    arrayList.add(file.getAbsolutePath());
                }
            } catch (Exception unused) {
            }
            return arrayList;
        }

        @Override // com.apm.insight.log.ILog
        public final List<String> getFilesOfAllProcesses(long j, long j2) {
            ArrayList arrayList = new ArrayList();
            try {
                File[] a2 = this.f774a.a((String) null, j * 1000, j2 * 1000);
                for (File file : a2) {
                    arrayList.add(file.getAbsolutePath());
                }
            } catch (Exception unused) {
            }
            return arrayList;
        }

        @Override // com.apm.insight.log.ILog
        public final void asyncFlush() {
            this.f774a.b();
        }

        @Override // com.apm.insight.log.ILog
        public final void syncFlush() {
            this.f774a.c();
        }

        @Override // com.apm.insight.log.ILog
        public final void timedSyncFlush(int i) {
            this.f774a.a(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void a(C0046a c0046a) {
        String str;
        String str2;
        int i2 = c0046a.f747a - 2;
        String str3 = "";
        if (c0046a.e == 0) {
            if (c0046a.d == null) {
                str2 = c0046a.f749c;
            } else {
                if (c0046a.f749c != null) {
                    str3 = c0046a.f749c + "\n";
                }
                str2 = str3 + c.a(c0046a.d);
            }
            str = str2;
        } else {
            str = "";
        }
        glide.a(i2, c0046a.f748b, str, c0046a.g, c0046a.h);
        c0046a.b();
    }
}
