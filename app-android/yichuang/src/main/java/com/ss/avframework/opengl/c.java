package com.ss.avframework.opengl;

import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.JNINamespace;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.annotations.SchedulerSupport;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* compiled from: GLTracer.java */
@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c {
    private static volatile c b = null;
    private static boolean c = false;
    private List<a> a = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GLTracer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a {
        public Thread a;
        public String b;
        public String c;

        public a(Thread thread, StackTraceElement[] stackTraceElementArr) {
            this.a = thread;
            if (stackTraceElementArr != null) {
                StringBuilder sb = new StringBuilder();
                for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                    sb.append("    at " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + " :" + stackTraceElement.getLineNumber() + ")");
                    sb.append("\n");
                }
                this.b = "\n" + sb.toString();
            } else {
                this.b = SchedulerSupport.NONE;
            }
            this.c = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").format(new Date());
        }

        public String toString() {
            return "StackInfo{thread=" + this.a + ", time='" + this.c + ", createStack=" + this.b + "'}";
        }
    }

    private c() {
    }

    public static void a(boolean z) {
        c = z;
    }

    private static c f() {
        if (b == null) {
            b = new c();
        }
        return b;
    }

    public static void a(Thread thread) {
        if (c) {
            synchronized (c.class) {
                f().a.add(new a(thread, Thread.currentThread().getStackTrace()));
                AVLog.g("GLTracer", "AddTrackStack with threadName[" + thread.getName() + "] current size " + f().a.size());
                int e2 = e();
                if (e2 > 12) {
                    AVLog.h("GLTracer", "Too more GL thread with " + e2 + " VS 12");
                    d();
                }
            }
        }
    }

    public static void a() {
        a(Thread.currentThread());
    }

    public static void b() {
        if (c) {
            synchronized (c.class) {
                synchronized (c.class) {
                    Iterator<a> it = f().a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
                        if (aVar.a == Thread.currentThread()) {
                            f().a.remove(aVar);
                            AVLog.g("GLTracer", "RemoveTrackStack remain " + f().a.size());
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void c() {
        if (c) {
            synchronized (c.class) {
                Iterator<a> it = f().a.iterator();
                while (it.hasNext()) {
                    AVLog.h("GLTracer", ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).toString());
                }
            }
        }
    }

    public static void d() {
        c();
    }

    public static int e() {
        int size;
        if (!c) {
            return 0;
        }
        synchronized (c.class) {
            size = f().a.size();
        }
        return size;
    }
}
