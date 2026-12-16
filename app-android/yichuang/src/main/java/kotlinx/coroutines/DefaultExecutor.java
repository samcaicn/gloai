package kotlinx.coroutines;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* compiled from: DefaultExecutor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0002J\r\u0010\u001c\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001dJ\u001c\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\b2\n\u0010!\u001a\u00060\u0002j\u0002`\u0003H\u0016J\b\u0010\"\u001a\u00020\u0014H\u0002J\b\u0010#\u001a\u00020\u001aH\u0016J\u000e\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0004R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00108TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lkotlinx/coroutines/DefaultExecutor;", "Lkotlinx/coroutines/EventLoopImplBase;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "()V", "ACTIVE", "", "DEFAULT_KEEP_ALIVE", "", "FRESH", "KEEP_ALIVE_NANOS", "SHUTDOWN_ACK", "SHUTDOWN_REQ", "THREAD_NAME", "", "_thread", "Ljava/lang/Thread;", "_thread$annotations", "debugStatus", "isShutdownRequested", "", "()Z", "thread", "getThread", "()Ljava/lang/Thread;", "acknowledgeShutdownIfNeeded", "", "createThreadSync", "ensureStarted", "ensureStarted$kotlinx_coroutines_core", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "block", "notifyStartup", "run", "shutdown", "timeout", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
/* renamed from: kotlinx.coroutines.ae, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class DefaultExecutor extends EventLoopImplBase implements Runnable {
    private static volatile Thread _thread;
    public static final DefaultExecutor b;

    /* renamed from: d, reason: collision with root package name */
    private static final long f1697d;
    private static volatile int debugStatus;

    static {
        Long l;
        DefaultExecutor defaultExecutor = new DefaultExecutor();
        b = defaultExecutor;
        EventLoop.a(defaultExecutor, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        f1697d = timeUnit.toNanos(l.longValue());
    }

    private DefaultExecutor() {
    }

    @Override // kotlinx.coroutines.EventLoopImplPlatform
    /* renamed from: a */
    public Thread getB() {
        Thread thread = _thread;
        return thread != null ? thread : l();
    }

    private final boolean k() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean c;
        ThreadLocalEventLoop.a.a((EventLoop) ZeusTransformUtils.preCheckCast(this, EventLoop.class, "com.byted.broadcast.lite"));
        TimeSource a = bp.a();
        if (a != null) {
            a.d();
        }
        try {
            if (!m()) {
                if (c) {
                    return;
                } else {
                    return;
                }
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long b2 = b();
                if (b2 == Long.MAX_VALUE) {
                    if (j == Long.MAX_VALUE) {
                        TimeSource a2 = bp.a();
                        long a3 = a2 != null ? a2.a() : System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = f1697d + a3;
                        }
                        long j2 = j - a3;
                        if (j2 <= 0) {
                            _thread = (Thread) ZeusTransformUtils.preCheckCast(null, Thread.class, "com.byted.broadcast.lite");
                            n();
                            TimeSource a4 = bp.a();
                            if (a4 != null) {
                                a4.e();
                            }
                            if (c()) {
                                return;
                            }
                            getB();
                            return;
                        }
                        b2 = RangesKt.coerceAtMost(b2, j2);
                    } else {
                        b2 = RangesKt.coerceAtMost(b2, f1697d);
                    }
                }
                if (b2 > 0) {
                    if (k()) {
                        _thread = (Thread) ZeusTransformUtils.preCheckCast(null, Thread.class, "com.byted.broadcast.lite");
                        n();
                        TimeSource a5 = bp.a();
                        if (a5 != null) {
                            a5.e();
                        }
                        if (c()) {
                            return;
                        }
                        getB();
                        return;
                    }
                    TimeSource a6 = bp.a();
                    if (a6 != null) {
                        a6.a(this, b2);
                    } else {
                        LockSupport.parkNanos(this, b2);
                    }
                }
            }
        } finally {
            _thread = (Thread) ZeusTransformUtils.preCheckCast(null, Thread.class, "com.byted.broadcast.lite");
            n();
            TimeSource a7 = bp.a();
            if (a7 != null) {
                a7.e();
            }
            if (!c()) {
                getB();
            }
        }
    }

    private final synchronized Thread l() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread((Runnable) ZeusTransformUtils.preCheckCast(this, Runnable.class, "com.byted.broadcast.lite"), "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final synchronized boolean m() {
        if (k()) {
            return false;
        }
        debugStatus = 1;
        ZeusTransformUtils.preCheckCast(this, Object.class, "com.byted.broadcast.lite").notifyAll();
        return true;
    }

    private final synchronized void n() {
        if (k()) {
            debugStatus = 3;
            i();
            ZeusTransformUtils.preCheckCast(this, Object.class, "com.byted.broadcast.lite").notifyAll();
        }
    }
}
