package kotlinx.coroutines;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.coroutines.CoroutineContext;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.ThreadSafeHeap;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;

/* compiled from: EventLoop.common.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b \u0018\u00002\u0002092\u00020::\u00044567B\u0007¢\u0006\u0004\b\u0001\u0010\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0002J\u0017\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\n\u0010\u000b\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00032\n\u0010\u000e\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0002J\u000f\u0010\u0018\u001a\u00020\u0003H\u0004¢\u0006\u0004\b\u0018\u0010\u0002J\u001d\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u00142\n\u0010\u000b\u001a\u00060\u0005j\u0002`\u0006H\u0004¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00142\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0003H\u0014¢\u0006\u0004\b+\u0010\u0002R$\u0010-\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00118B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00118T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b1\u0010.R\u0016\u00103\u001a\u00020\u00148T@\u0014X\u0094\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0016¨\u00068"}, d2 = {"Lkotlinx/coroutines/EventLoopImplBase;", "<init>", "()V", "", "closeQueue", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "dequeue", "()Ljava/lang/Runnable;", "Lkotlin/coroutines/CoroutineContext;", "context", "block", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "task", "enqueue", "(Ljava/lang/Runnable;)V", "", "enqueueImpl", "(Ljava/lang/Runnable;)Z", "", "processNextEvent", "()J", "rescheduleAllDelayed", "resetAll", "now", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "delayedTask", "schedule", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V", "", "scheduleImpl", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)I", "timeMillis", "Lkotlinx/coroutines/DisposableHandle;", "scheduleInvokeOnTimeout", "(JLjava/lang/Runnable;)Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/CancellableContinuation;", "continuation", "scheduleResumeAfterDelay", "(JLkotlinx/coroutines/CancellableContinuation;)V", "shouldUnpark", "(Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;)Z", "shutdown", "value", "isCompleted", "()Z", "setCompleted", "(Z)V", "isEmpty", "getNextTime", "nextTime", "DelayedResumeTask", "DelayedRunnableTask", "DelayedTask", "DelayedTaskQueue", "kotlinx-coroutines-core", "Lkotlinx/coroutines/EventLoopImplPlatform;", "Lkotlinx/coroutines/Delay;"}, k = 1, mv = {1, 1, 16})
/* renamed from: kotlinx.coroutines.ao, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class EventLoopImplBase extends EventLoopImplPlatform {
    private static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_queue");

    /* renamed from: d, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f1707d = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_delayed");
    private volatile Object _queue = null;
    private volatile Object _delayed = null;
    private volatile int _isCompleted = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean k() {
        return this._isCompleted;
    }

    private final void c(boolean z) {
        this._isCompleted = z ? 1 : 0;
    }

    @Override // kotlinx.coroutines.EventLoop
    public boolean c() {
        Symbol symbol;
        if (!g()) {
            return false;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(this._delayed, b.class, "com.byted.broadcast.lite");
        if (bVar != null && !bVar.b()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (ZeusTransformUtils.instanceOf(obj, LockFreeTaskQueueCore.class)) {
                return ((LockFreeTaskQueueCore) ZeusTransformUtils.preCheckCast(obj, LockFreeTaskQueueCore.class, "com.byted.broadcast.lite")).a();
            }
            symbol = ar.b;
            if (obj != symbol) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlinx.coroutines.EventLoop
    public long d() {
        a aVar;
        Symbol symbol;
        if (super.d() == 0) {
            return 0L;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (!ZeusTransformUtils.instanceOf(obj, LockFreeTaskQueueCore.class)) {
                symbol = ar.b;
                return obj == symbol ? Long.MAX_VALUE : 0L;
            }
            if (!((LockFreeTaskQueueCore) ZeusTransformUtils.preCheckCast(obj, LockFreeTaskQueueCore.class, "com.byted.broadcast.lite")).a()) {
                return 0L;
            }
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(this._delayed, b.class, "com.byted.broadcast.lite");
        if (bVar == null || (aVar = (a) ZeusTransformUtils.preCheckCast(bVar.c(), a.class, "com.byted.broadcast.lite")) == null) {
            return Long.MAX_VALUE;
        }
        long j = aVar.a;
        TimeSource a2 = bp.a();
        return RangesKt.coerceAtLeast(j - (a2 != null ? a2.a() : System.nanoTime()), 0L);
    }

    @Override // kotlinx.coroutines.EventLoop
    public void h() {
        ThreadLocalEventLoop.a.b();
        c(true);
        m();
        do {
        } while (b() <= 0);
        n();
    }

    @Override // kotlinx.coroutines.EventLoop
    public long b() {
        ThreadSafeHeapNode threadSafeHeapNode;
        if (e()) {
            return d();
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(this._delayed, b.class, "com.byted.broadcast.lite");
        if (bVar != null && !bVar.b()) {
            TimeSource a2 = bp.a();
            long a3 = a2 != null ? a2.a() : System.nanoTime();
            do {
                ThreadSafeHeap threadSafeHeap = (ThreadSafeHeap) ZeusTransformUtils.preCheckCast(bVar, ThreadSafeHeap.class, "com.byted.broadcast.lite");
                synchronized (threadSafeHeap) {
                    ThreadSafeHeapNode e2 = threadSafeHeap.e();
                    if (e2 != null) {
                        a aVar = (a) ZeusTransformUtils.preCheckCast(e2, a.class, "com.byted.broadcast.lite");
                        threadSafeHeapNode = aVar.a(a3) ? b((Runnable) ZeusTransformUtils.preCheckCast(aVar, Runnable.class, "com.byted.broadcast.lite")) : false ? threadSafeHeap.a(0) : null;
                    }
                }
            } while (((a) ZeusTransformUtils.preCheckCast(threadSafeHeapNode, a.class, "com.byted.broadcast.lite")) != null);
        }
        Runnable l = l();
        if (l != null) {
            l.run();
        }
        return d();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void a(CoroutineContext coroutineContext, Runnable runnable) {
        a((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    public final void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (b(runnable2)) {
            j();
        } else {
            DefaultExecutor.b.a(runnable2);
        }
    }

    private final void m() {
        Symbol symbol;
        Symbol symbol2;
        if (ac.a() && !k()) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new AssertionError(), Throwable.class, "com.byted.broadcast.lite"));
        }
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
                symbol = ar.b;
                if (atomicReferenceFieldUpdater.compareAndSet(this, null, symbol)) {
                    return;
                }
            } else if (!ZeusTransformUtils.instanceOf(obj, LockFreeTaskQueueCore.class)) {
                symbol2 = ar.b;
                if (obj == symbol2) {
                    return;
                }
                LockFreeTaskQueueCore lockFreeTaskQueueCore = new LockFreeTaskQueueCore(8, true);
                if (obj != null) {
                    lockFreeTaskQueueCore.a((LockFreeTaskQueueCore) ZeusTransformUtils.preCheckCast(obj, Runnable.class, "com.byted.broadcast.lite"));
                    if (b.compareAndSet(this, obj, lockFreeTaskQueueCore)) {
                        return;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
            } else {
                ((LockFreeTaskQueueCore) ZeusTransformUtils.preCheckCast(obj, LockFreeTaskQueueCore.class, "com.byted.broadcast.lite")).c();
                return;
            }
        }
    }

    public final void a(long j, a aVar) {
        int c = c(j, aVar);
        if (c == 0) {
            if (a(aVar)) {
                j();
            }
        } else if (c == 1) {
            b(j, aVar);
        } else if (c != 2) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("unexpected result".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    private final boolean a(a aVar) {
        b bVar = (b) ZeusTransformUtils.preCheckCast(this._delayed, b.class, "com.byted.broadcast.lite");
        return (bVar != null ? (a) ZeusTransformUtils.preCheckCast(bVar.c(), a.class, "com.byted.broadcast.lite") : null) == aVar;
    }

    private final int c(long j, a aVar) {
        if (k()) {
            return 1;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(this._delayed, b.class, "com.byted.broadcast.lite");
        if (bVar == null) {
            EventLoopImplBase eventLoopImplBase = (EventLoopImplBase) ZeusTransformUtils.preCheckCast(this, EventLoopImplBase.class, "com.byted.broadcast.lite");
            f1707d.compareAndSet(eventLoopImplBase, null, new b(j));
            Object obj = eventLoopImplBase._delayed;
            if (obj == null) {
                kotlin.jvm.internal.l.a();
            }
            bVar = (b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite");
        }
        return aVar.a(j, bVar, this);
    }

    public final void i() {
        this._queue = null;
        this._delayed = null;
    }

    private final void n() {
        a aVar;
        TimeSource a2 = bp.a();
        long a3 = a2 != null ? a2.a() : System.nanoTime();
        while (true) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(this._delayed, b.class, "com.byted.broadcast.lite");
            if (bVar == null || (aVar = (a) ZeusTransformUtils.preCheckCast(bVar.d(), a.class, "com.byted.broadcast.lite")) == null) {
                return;
            } else {
                b(a3, aVar);
            }
        }
    }

    /* compiled from: EventLoop.common.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0000H\u0096\u0002J\u0006\u0010\u001a\u001a\u00020\u001bJ\u001e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u0007J\b\u0010$\u001a\u00020%H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "nanoTime", "", "(J)V", "_heap", "", "value", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "heap", "getHeap", "()Lkotlinx/coroutines/internal/ThreadSafeHeap;", "setHeap", "(Lkotlinx/coroutines/internal/ThreadSafeHeap;)V", "index", "", "getIndex", "()I", "setIndex", "(I)V", "compareTo", "other", "dispose", "", "scheduleTask", "now", "delayed", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "eventLoop", "Lkotlinx/coroutines/EventLoopImplBase;", "timeToExecute", "", "toString", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
    /* renamed from: kotlinx.coroutines.ao$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static abstract class a implements Comparable<a>, Runnable, DisposableHandle, ThreadSafeHeapNode {
        public long a;
        private Object b;
        private int c;

        @Override // java.lang.Comparable
        public /* synthetic */ int compareTo(a aVar) {
            return a((a) ZeusTransformUtils.preCheckCast(aVar, a.class, "com.byted.broadcast.lite"));
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        public ThreadSafeHeap<?> b() {
            Object obj = this.b;
            if (!ZeusTransformUtils.instanceOf(obj, ThreadSafeHeap.class)) {
                obj = null;
            }
            return (ThreadSafeHeap) ZeusTransformUtils.preCheckCast(obj, ThreadSafeHeap.class, "com.byted.broadcast.lite");
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        public void a(ThreadSafeHeap<?> threadSafeHeap) {
            Symbol symbol;
            Object obj = this.b;
            symbol = ar.a;
            if (!(obj != symbol)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Failed requirement.".toString()), Throwable.class, "com.byted.broadcast.lite"));
            }
            this.b = threadSafeHeap;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        public void a(int i) {
            this.c = i;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        /* renamed from: c, reason: from getter */
        public int getC() {
            return this.c;
        }

        public int a(a aVar) {
            long j = this.a - aVar.a;
            if (j > 0) {
                return 1;
            }
            return j < 0 ? -1 : 0;
        }

        public final boolean a(long j) {
            return j - this.a >= 0;
        }

        public final synchronized int a(long j, b bVar, EventLoopImplBase eventLoopImplBase) {
            Symbol symbol;
            Object obj = this.b;
            symbol = ar.a;
            if (obj == symbol) {
                return 2;
            }
            ThreadSafeHeap threadSafeHeap = (ThreadSafeHeap) ZeusTransformUtils.preCheckCast(bVar, ThreadSafeHeap.class, "com.byted.broadcast.lite");
            ThreadSafeHeapNode threadSafeHeapNode = (ThreadSafeHeapNode) ZeusTransformUtils.preCheckCast(this, ThreadSafeHeapNode.class, "com.byted.broadcast.lite");
            synchronized (threadSafeHeap) {
                a aVar = (a) ZeusTransformUtils.preCheckCast(threadSafeHeap.e(), a.class, "com.byted.broadcast.lite");
                if (eventLoopImplBase.k()) {
                    return 1;
                }
                if (aVar == null) {
                    bVar.a = j;
                } else {
                    long j2 = aVar.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    if (j - bVar.a > 0) {
                        bVar.a = j;
                    }
                }
                if (this.a - bVar.a < 0) {
                    this.a = bVar.a;
                }
                threadSafeHeap.b((ThreadSafeHeap) threadSafeHeapNode);
                return 0;
            }
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public final synchronized void a() {
            Symbol symbol;
            Symbol symbol2;
            Object obj = this.b;
            symbol = ar.a;
            if (obj == symbol) {
                return;
            }
            if (!ZeusTransformUtils.instanceOf(obj, b.class)) {
                obj = null;
            }
            b bVar = (b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.a((b) ZeusTransformUtils.preCheckCast(this, ThreadSafeHeapNode.class, "com.byted.broadcast.lite"));
            }
            symbol2 = ar.a;
            this.b = symbol2;
        }

        public String toString() {
            return "Delayed[nanos=" + this.a + ']';
        }
    }

    /* compiled from: EventLoop.common.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "timeNow", "", "(J)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
    /* renamed from: kotlinx.coroutines.ao$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b extends ThreadSafeHeap<a> {
        public long a;

        public b(long j) {
            this.a = j;
        }
    }

    private final boolean b(Runnable runnable) {
        Symbol symbol;
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        while (true) {
            Object obj = this._queue;
            if (k()) {
                return false;
            }
            if (obj == null) {
                if (b.compareAndSet(this, null, runnable2)) {
                    return true;
                }
            } else if (!ZeusTransformUtils.instanceOf(obj, LockFreeTaskQueueCore.class)) {
                symbol = ar.b;
                if (obj == symbol) {
                    return false;
                }
                LockFreeTaskQueueCore lockFreeTaskQueueCore = new LockFreeTaskQueueCore(8, true);
                if (obj != null) {
                    lockFreeTaskQueueCore.a((LockFreeTaskQueueCore) ZeusTransformUtils.preCheckCast(obj, Runnable.class, "com.byted.broadcast.lite"));
                    lockFreeTaskQueueCore.a((LockFreeTaskQueueCore) runnable2);
                    if (b.compareAndSet(this, obj, lockFreeTaskQueueCore)) {
                        return true;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
            } else if (obj != null) {
                int a2 = ((LockFreeTaskQueueCore) ZeusTransformUtils.preCheckCast(obj, LockFreeTaskQueueCore.class, "com.byted.broadcast.lite")).a((LockFreeTaskQueueCore) runnable2);
                if (a2 == 0) {
                    return true;
                }
                if (a2 == 1) {
                    b.compareAndSet(this, obj, ((LockFreeTaskQueueCore) ZeusTransformUtils.preCheckCast(obj, LockFreeTaskQueueCore.class, "com.byted.broadcast.lite")).e());
                } else if (a2 == 2) {
                    return false;
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
            }
        }
    }

    private final Runnable l() {
        Symbol symbol;
        while (true) {
            Object obj = this._queue;
            if (obj == null) {
                return null;
            }
            if (!ZeusTransformUtils.instanceOf(obj, LockFreeTaskQueueCore.class)) {
                symbol = ar.b;
                if (obj == symbol) {
                    return null;
                }
                if (b.compareAndSet(this, obj, null)) {
                    if (obj != null) {
                        return (Runnable) ZeusTransformUtils.preCheckCast(obj, Runnable.class, "com.byted.broadcast.lite");
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Runnable /* = java.lang.Runnable */");
                }
            } else if (obj != null) {
                Object d2 = ((LockFreeTaskQueueCore) ZeusTransformUtils.preCheckCast(obj, LockFreeTaskQueueCore.class, "com.byted.broadcast.lite")).d();
                if (d2 != LockFreeTaskQueueCore.a) {
                    return (Runnable) ZeusTransformUtils.preCheckCast(d2, Runnable.class, "com.byted.broadcast.lite");
                }
                b.compareAndSet(this, obj, ((LockFreeTaskQueueCore) ZeusTransformUtils.preCheckCast(obj, LockFreeTaskQueueCore.class, "com.byted.broadcast.lite")).e());
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.Queue<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> /* = kotlinx.coroutines.internal.LockFreeTaskQueueCore<kotlinx.coroutines.Runnable /* = java.lang.Runnable */> */");
            }
        }
    }
}
