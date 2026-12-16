package org.webrtc;

import android.os.Handler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* compiled from: ThreadUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class m {

    /* compiled from: ThreadUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface c {
        void a() throws InterruptedException;
    }

    /* compiled from: ThreadUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class d {
        private Thread a;

        public void a() {
            if (this.a == null) {
                this.a = Thread.currentThread();
            }
            if (Thread.currentThread() != this.a) {
                throw new IllegalStateException("Wrong thread");
            }
        }

        public void b() {
            this.a = null;
        }
    }

    public static void a(c cVar) {
        boolean z = false;
        while (true) {
            try {
                ((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite")).a();
                break;
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static void a(final CountDownLatch countDownLatch) {
        a(new c() { // from class: org.webrtc.m.1
            @Override // org.webrtc.m.c
            public void a() throws InterruptedException {
                countDownLatch.await();
            }
        });
    }

    public static <V> V a(Handler handler, Callable<V> callable) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite");
        if (handler.getLooper().getThread() == Thread.currentThread()) {
            try {
                return (V) callable2.call();
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
        b bVar = new b();
        a aVar = new a();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        if (!handler.post(new Runnable(callable2, aVar, countDownLatch) { // from class: org.webrtc.m.2
            final /* synthetic */ Callable b;
            final /* synthetic */ a c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ CountDownLatch f1825d;

            {
                this.b = (Callable) ZeusTransformUtils.wrapperContextForParams(callable2, Callable.class, "com.byted.broadcast.lite");
                this.c = aVar;
                this.f1825d = countDownLatch;
            }

            /* JADX WARN: Type inference failed for: r1v2, types: [V, java.lang.Object] */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    b.this.a = this.b.call();
                } catch (Exception e3) {
                    this.c.a = e3;
                }
                this.f1825d.countDown();
            }
        })) {
            return null;
        }
        a(countDownLatch);
        if (aVar.a != null) {
            RuntimeException runtimeException = new RuntimeException(aVar.a);
            runtimeException.setStackTrace(a(aVar.a.getStackTrace(), runtimeException.getStackTrace()));
            throw runtimeException;
        }
        return bVar.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a {
        Exception a;

        a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThreadUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class b {
        public V a;

        b() {
        }
    }

    public static void a(Handler handler, Runnable runnable) {
        a(handler, new Callable<Void>((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite")) { // from class: org.webrtc.m.3
            final /* synthetic */ Runnable a;

            {
                this.a = (Runnable) ZeusTransformUtils.wrapperContextForParams(r3, Runnable.class, "com.byted.broadcast.lite");
            }

            @Override // java.util.concurrent.Callable
            public Void call() {
                this.a.run();
                return null;
            }
        });
    }

    static StackTraceElement[] a(StackTraceElement[] stackTraceElementArr, StackTraceElement[] stackTraceElementArr2) {
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[stackTraceElementArr.length + stackTraceElementArr2.length];
        System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr3, 0, stackTraceElementArr.length);
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, stackTraceElementArr.length, stackTraceElementArr2.length);
        return stackTraceElementArr3;
    }
}
