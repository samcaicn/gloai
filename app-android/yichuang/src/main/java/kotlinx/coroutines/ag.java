package kotlinx.coroutines;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.Symbol;

/* compiled from: DispatchedContinuation.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\u0006\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0082\b\u001a.\u0010\u0011\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0015H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0016\u001a\u0012\u0010\u0017\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00100\bH\u0000\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"}, d2 = {"REUSABLE_CLAIMED", "Lkotlinx/coroutines/internal/Symbol;", "REUSABLE_CLAIMED$annotations", "()V", "UNDEFINED", "UNDEFINED$annotations", "executeUnconfined", "", "Lkotlinx/coroutines/DispatchedContinuation;", "contState", "", "mode", "", "doYield", "block", "Lkotlin/Function0;", "", "resumeCancellableWith", "T", "Lkotlin/coroutines/Continuation;", "result", "Lkotlin/Result;", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V", "yieldUndispatched", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ag {
    private static final Symbol b = new Symbol("UNDEFINED");
    public static final Symbol a = new Symbol("REUSABLE_CLAIMED");

    public static final /* synthetic */ Symbol a() {
        return b;
    }

    public static final <T> void a(Continuation<? super T> continuation, Object obj) {
        boolean z;
        Continuation continuation2 = (Continuation) ZeusTransformUtils.wrapperContextForParams(continuation, Continuation.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(continuation2, DispatchedContinuation.class)) {
            continuation2.resumeWith(obj);
            return;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) ZeusTransformUtils.preCheckCast(continuation2, DispatchedContinuation.class, "com.byted.broadcast.lite");
        Object a2 = m.a(obj);
        if (dispatchedContinuation.c.a(dispatchedContinuation.getA())) {
            dispatchedContinuation.a = a2;
            dispatchedContinuation.f1700e = 1;
            dispatchedContinuation.c.a(dispatchedContinuation.getA(), (Runnable) ZeusTransformUtils.preCheckCast(dispatchedContinuation, Runnable.class, "com.byted.broadcast.lite"));
            return;
        }
        EventLoop a3 = ThreadLocalEventLoop.a.a();
        if (a3.f()) {
            dispatchedContinuation.a = a2;
            dispatchedContinuation.f1700e = 1;
            a3.a((DispatchedTask<?>) ZeusTransformUtils.preCheckCast(dispatchedContinuation, DispatchedTask.class, "com.byted.broadcast.lite"));
            return;
        }
        DispatchedTask dispatchedTask = (DispatchedTask) ZeusTransformUtils.preCheckCast(dispatchedContinuation, DispatchedTask.class, "com.byted.broadcast.lite");
        a3.a(true);
        try {
            Job job = (Job) ZeusTransformUtils.preCheckCast(dispatchedContinuation.getA().get((CoroutineContext.c) ZeusTransformUtils.preCheckCast(Job.b, CoroutineContext.c.class, "com.byted.broadcast.lite")), Job.class, "com.byted.broadcast.lite");
            if (job == null || job.b()) {
                z = false;
            } else {
                Throwable th = (Throwable) ZeusTransformUtils.preCheckCast(job.i(), Throwable.class, "com.byted.broadcast.lite");
                Result.a aVar = Result.a;
                dispatchedContinuation.resumeWith(Result.f(kotlin.p.a(th)));
                z = true;
            }
            if (!z) {
                CoroutineContext a4 = dispatchedContinuation.getA();
                Object a5 = kotlinx.coroutines.internal.w.a(a4, dispatchedContinuation.b);
                try {
                    dispatchedContinuation.f1698d.resumeWith(obj);
                    kotlin.ab abVar = kotlin.ab.a;
                    kotlinx.coroutines.internal.w.b(a4, a5);
                } catch (Throwable th2) {
                    kotlinx.coroutines.internal.w.b(a4, a5);
                    throw th2;
                }
            }
            do {
            } while (a3.e());
        } finally {
            try {
            } finally {
            }
        }
    }
}
