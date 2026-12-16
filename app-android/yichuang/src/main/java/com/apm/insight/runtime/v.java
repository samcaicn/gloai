package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    static final b<d, Runnable> f886a = new b<d, Runnable>() { // from class: com.apm.insight.runtime.v.1
        /* renamed from: a, reason: avoid collision after fix types in other method */
        public boolean a2(d dVar, Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            return runnable2 == null ? dVar == null || dVar.f893a == null || dVar.f893a.getCallback() == null : (dVar == null || dVar.f893a == null || !runnable2.equals(dVar.f893a.getCallback())) ? false : true;
        }

        @Override // com.apm.insight.runtime.v.b
        public /* synthetic */ boolean a(d dVar, Runnable runnable) {
            return a2((d) ZeusTransformUtils.preCheckCast(dVar, d.class, "com.byted.broadcast.lite"), (Runnable) ZeusTransformUtils.preCheckCast(runnable, Runnable.class, "com.byted.broadcast.lite"));
        }
    };

    /* renamed from: b, reason: collision with root package name */
    static final b<Message, Runnable> f887b = new b<Message, Runnable>() { // from class: com.apm.insight.runtime.v.2
        /* renamed from: a, reason: avoid collision after fix types in other method */
        public boolean a2(Message message, Runnable runnable) {
            Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
            return runnable2 == null ? message == null || message.getCallback() == null : message != null && runnable2.equals(message.getCallback());
        }

        @Override // com.apm.insight.runtime.v.b
        public /* synthetic */ boolean a(Message message, Runnable runnable) {
            return a2((Message) ZeusTransformUtils.preCheckCast(message, Message.class, "com.byted.broadcast.lite"), (Runnable) ZeusTransformUtils.preCheckCast(runnable, Runnable.class, "com.byted.broadcast.lite"));
        }
    };

    /* renamed from: c, reason: collision with root package name */
    private final HandlerThread f888c;
    private volatile Handler f;
    private final Queue<d> d = new ConcurrentLinkedQueue();
    private final Queue<Message> e = new ConcurrentLinkedQueue();
    private final Object g = new Object();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    class a implements Runnable {
        a() {
        }

        void a() {
            while (!v.this.d.isEmpty()) {
                d dVar = (d) ZeusTransformUtils.preCheckCast(v.this.d.poll(), d.class, "com.byted.broadcast.lite");
                if (v.this.f != null) {
                    try {
                        v.this.f.sendMessageAtTime(dVar.f893a, dVar.f894b);
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        void b() {
            while (!v.this.e.isEmpty()) {
                if (v.this.f != null) {
                    try {
                        v.this.f.sendMessageAtFrontOfQueue((Message) ZeusTransformUtils.preCheckCast(v.this.e.poll(), Message.class, "com.byted.broadcast.lite"));
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            b();
            a();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b<A, B> {
        boolean a(A a2, B b2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    class c extends HandlerThread {

        /* renamed from: a, reason: collision with root package name */
        volatile int f890a;

        /* renamed from: b, reason: collision with root package name */
        volatile boolean f891b;

        c(String str) {
            super(str);
            this.f890a = 0;
            this.f891b = false;
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
            synchronized (v.this.g) {
                v.this.f = new Handler();
            }
            v.this.f.post(new a());
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable th) {
                    try {
                        com.apm.insight.b.g.d();
                        if (this.f890a < 5) {
                            com.apm.insight.b.a().a("NPTH_CATCH", th);
                        } else if (!this.f891b) {
                            this.f891b = true;
                            com.apm.insight.b.a().a("NPTH_ERR_MAX", new RuntimeException());
                        }
                        this.f890a++;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        Message f893a;

        /* renamed from: b, reason: collision with root package name */
        long f894b;

        d(Message message, long j) {
            this.f893a = message;
            this.f894b = j;
        }
    }

    public v(String str) {
        this.f888c = new c(str);
    }

    public static <L, O> boolean a(Collection<L> collection, O o, b<? super L, O> bVar) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, "com.byted.broadcast.lite");
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        boolean z = false;
        if (collection2 != null && !collection2.isEmpty() && bVar2 != null) {
            try {
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    if (bVar2.a(it.next(), o)) {
                        it.remove();
                        z = true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return z;
    }

    private Message c(Runnable runnable) {
        return Message.obtain(this.f, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    public Handler a() {
        return this.f;
    }

    public final boolean a(Message message, long j) {
        if (j < 0) {
            j = 0;
        }
        return b(message, SystemClock.uptimeMillis() + j);
    }

    public final boolean a(Runnable runnable) {
        return a(c((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite")), 0L);
    }

    public final boolean a(Runnable runnable, long j) {
        return a(c((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite")), j);
    }

    public void b() {
        this.f888c.start();
    }

    public final void b(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (!this.d.isEmpty() || !this.e.isEmpty()) {
            a(this.d, runnable2, f886a);
            a(this.e, runnable2, f887b);
        }
        if (this.f != null) {
            this.f.removeCallbacks(runnable2);
        }
    }

    public final boolean b(Message message, long j) {
        if (this.f == null) {
            synchronized (this.g) {
                if (this.f == null) {
                    this.d.add(new d(message, j));
                    return true;
                }
            }
        }
        try {
            return this.f.sendMessageAtTime(message, j);
        } catch (Throwable unused) {
            return true;
        }
    }

    public HandlerThread c() {
        return this.f888c;
    }
}
