package c.a.concurrent.scheduler;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: ExpirationPool.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0001\u0013B\u0019\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\r\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u0005J\u001b\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/ExpirationPool;", "T", "", "onItemExpired", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function1;)V", "daemon", "Lbytekn/foundation/concurrent/scheduler/ExpirationPool$Daemon;", "queue", "Lbytekn/foundation/concurrent/scheduler/EnhancedDelayQueue;", "acquire", "()Ljava/lang/Object;", "destroy", "release", "item", "timeoutMillis", "", "(Ljava/lang/Object;J)V", "Daemon", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.b.d.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ExpirationPool<T> {

    /* renamed from: a, reason: collision with root package name */
    private final EnhancedDelayQueue<T> f213a;

    /* renamed from: b, reason: collision with root package name */
    private final a<T> f214b;

    public ExpirationPool(Function1<? super T, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(function12, "onItemExpired");
        EnhancedDelayQueue<T> enhancedDelayQueue = new EnhancedDelayQueue<>();
        this.f213a = enhancedDelayQueue;
        a<T> aVar = new a<>(enhancedDelayQueue, function12);
        this.f214b = aVar;
        aVar.start();
    }

    public final T a() {
        return this.f213a.a();
    }

    /* compiled from: ExpirationPool.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\u00020\u0003B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\bH\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/ExpirationPool$Daemon;", "T", "", "Ljava/lang/Thread;", "queue", "Lbytekn/foundation/concurrent/scheduler/EnhancedDelayQueue;", "onItemExpired", "Lkotlin/Function1;", "", "(Lbytekn/foundation/concurrent/scheduler/EnhancedDelayQueue;Lkotlin/jvm/functions/Function1;)V", "run", "kn_common_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: c.a.b.d.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static final class a<T> extends Thread {

        /* renamed from: a, reason: collision with root package name */
        private final EnhancedDelayQueue<T> f215a;

        /* renamed from: b, reason: collision with root package name */
        private final Function1<T, ab> f216b;

        public a(EnhancedDelayQueue<T> enhancedDelayQueue, Function1<? super T, ab> function1) {
            Function1<T, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            l.d(enhancedDelayQueue, "queue");
            l.d(function12, "onItemExpired");
            this.f215a = enhancedDelayQueue;
            this.f216b = function12;
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (!isInterrupted()) {
                try {
                    this.f216b.invoke(this.f215a.b());
                } catch (InterruptedException unused) {
                    interrupt();
                    return;
                }
            }
        }
    }
}
