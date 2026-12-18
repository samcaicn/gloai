package com.ss.avframework.utils;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: SafeHandlerThread.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f extends NativeHandlerThread {
    protected b b;
    private a c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f906d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f907e;

    /* renamed from: f, reason: collision with root package name */
    private AtomicBoolean f908f;

    /* renamed from: g, reason: collision with root package name */
    private final Runnable f909g;
    private Runnable h;
    private volatile boolean i;
    private long j;
    private boolean k;
    private final Object l;

    /* compiled from: SafeHandlerThread.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        boolean a(String str, Throwable th);
    }

    public f(String str) {
        super(str);
        this.f906d = false;
        this.f907e = false;
        this.f908f = new AtomicBoolean(false);
        this.j = 0L;
        this.l = new Object();
        this.f909g = new Runnable() { // from class: com.ss.avframework.utils.f.1
            @Override // java.lang.Runnable
            public void run() {
                if (glide.this.d() || glide.this.i) {
                    return;
                }
                synchronized (glide.this.l) {
                    if (!glide.this.d()) {
                        glide.this.i = true;
                        Runnable runnable = glide.this.h;
                        if (runnable != null) {
                            runnable.run();
                        }
                        glide.this.b();
                    }
                }
            }
        };
    }

    public void a(Handler.Callback callback) {
        Handler.Callback callback2 = (Handler.Callback) ZeusTransformUtils.wrapperContextForParams(callback, Handler.Callback.class, "com.byted.broadcast.lite");
        b f2 = f();
        if (f2 != null) {
            f2.a(callback2);
        }
    }

    public void a(long j) {
        this.j = j;
    }

    @Override // com.ss.avframework.utils.NativeHandlerThread
    public void a(final String str) {
        if (b(new Runnable() { // from class: com.ss.avframework.utils.f.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    glide.super.a(str);
                } catch (Exception unused) {
                    AVLog.b(6, "SafeHandlerThread", "Set name failed.current:" + glide.this.getName() + ",new:" + str, null);
                }
            }
        })) {
            return;
        }
        AVLog.b(6, "SafeHandlerThread", "Set name failed.current:" + getName() + ",new:" + str, null);
    }

    /* compiled from: SafeHandlerThread.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b extends Handler {
        private Handler.Callback a;

        b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Handler.Callback callback = this.a;
            if (callback != null) {
                callback.handleMessage(message);
            }
        }

        void a(Handler.Callback callback) {
            this.a = (Handler.Callback) ZeusTransformUtils.wrapperContextForParams(callback, Handler.Callback.class, "com.byted.broadcast.lite");
        }
    }

    @Override // com.ss.avframework.utils.NativeHandlerThread, java.lang.Thread
    public synchronized void start() {
        synchronized (this) {
            if (!this.k) {
                this.k = true;
                try {
                    super.start();
                } finally {
                }
            }
        }
    }

    public f c() {
        return b((Handler.Callback) null);
    }

    public f b(Handler.Callback callback) {
        Handler.Callback callback2 = (Handler.Callback) ZeusTransformUtils.wrapperContextForParams(callback, Handler.Callback.class, "com.byted.broadcast.lite");
        f().removeCallbacks(this.f909g);
        if (d() || this.i) {
            return null;
        }
        synchronized (this.l) {
            if (this.i) {
                return null;
            }
            f().removeCallbacks(this.f909g);
            this.f908f.set(true);
            a(callback2);
            return this;
        }
    }

    public boolean d() {
        return this.f908f.get();
    }

    public void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        f().removeCallbacks(this.f909g);
        if (this.j > 0) {
            this.h = runnable2;
            f().postDelayed(this.f909g, this.j);
        }
        this.f908f.set(false);
    }

    private b f() {
        if (this.b == null) {
            this.b = new b(getLooper());
        }
        return this.b;
    }

    public synchronized Handler e() {
        return f();
    }

    public synchronized void a(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (!this.f906d || this.c == null) {
            this.f906d = true;
            this.c = aVar2;
            e().post(new Runnable() { // from class: com.ss.avframework.utils.f.3
                @Override // java.lang.Runnable
                public void run() {
                    boolean a2;
                    while (!glide.this.f907e) {
                        try {
                            Looper.loop();
                        } finally {
                            if (!a2) {
                                try {
                                    Thread.sleep(1000L);
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    public boolean b(Runnable runnable) {
        return e().post((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    @Override // android.os.HandlerThread
    public boolean quit() {
        this.f907e = true;
        return super.quit();
    }

    @Override // android.os.HandlerThread
    public boolean quitSafely() {
        this.f907e = true;
        return super.quitSafely();
    }

    @Override // com.ss.avframework.utils.NativeHandlerThread
    public void b() {
        if (this.a) {
            super.b();
            return;
        }
        AVLog.e("SafeHandlerThread", "Release thread:" + getName());
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                quitSafely();
                return;
            } catch (Throwable unused) {
                super.quit();
                return;
            }
        }
        quit();
    }
}
