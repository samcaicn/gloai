package kotlinx.coroutines;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.TypeCastException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;

/* compiled from: DispatchedTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\f\u001a\u00020\r\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\u000f2\u0006\u0010\u0010\u001a\u00020\u0001H\u0000\u001a.\u0010\u0011\u001a\u00020\r\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00132\u0006\u0010\u0014\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0015\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\u000fH\u0002\u001a\u0019\u0010\u0016\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0080\b\u001a'\u0010\u0019\u001a\u00020\r*\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u001dH\u0080\b\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u00018\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u0018\u0010\b\u001a\u00020\t*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\n\"\u0018\u0010\u000b\u001a\u00020\t*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\n¨\u0006\u001e"}, d2 = {"MODE_ATOMIC_DEFAULT", "", "MODE_ATOMIC_DEFAULT$annotations", "()V", "MODE_CANCELLABLE", "MODE_CANCELLABLE$annotations", "MODE_UNDISPATCHED", "MODE_UNDISPATCHED$annotations", "isCancellableMode", "", "(I)Z", "isDispatchedMode", "dispatch", "", "T", "Lkotlinx/coroutines/DispatchedTask;", "mode", "resume", "delegate", "Lkotlin/coroutines/Continuation;", "useMode", "resumeUnconfined", "resumeWithStackTrace", "exception", "", "runUnconfinedEventLoop", "eventLoop", "Lkotlinx/coroutines/EventLoop;", "block", "Lkotlin/Function0;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class aj {
    public static final boolean a(int i) {
        return i == 1;
    }

    public static final boolean b(int i) {
        return i == 0 || i == 1;
    }

    public static final <T> void a(DispatchedTask<? super T> dispatchedTask, int i) {
        Continuation<? super T> e2 = dispatchedTask.e();
        if (b(i) && ZeusTransformUtils.instanceOf(e2, DispatchedContinuation.class) && a(i) == a(dispatchedTask.f1700e)) {
            CoroutineDispatcher coroutineDispatcher = ((DispatchedContinuation) ZeusTransformUtils.preCheckCast(e2, DispatchedContinuation.class, "com.byted.broadcast.lite")).c;
            CoroutineContext a = e2.getA();
            if (coroutineDispatcher.a(a)) {
                coroutineDispatcher.a(a, (Runnable) ZeusTransformUtils.preCheckCast(dispatchedTask, Runnable.class, "com.byted.broadcast.lite"));
                return;
            } else {
                a(dispatchedTask);
                return;
            }
        }
        a(dispatchedTask, e2, i);
    }

    public static final <T> void a(DispatchedTask<? super T> dispatchedTask, Continuation<? super T> continuation, int i) {
        Object f2;
        Continuation continuation2 = (Continuation) ZeusTransformUtils.wrapperContextForParams(continuation, Continuation.class, "com.byted.broadcast.lite");
        Object b = dispatchedTask.b();
        Throwable b2 = dispatchedTask.b(b);
        if (b2 == null) {
            b2 = null;
        } else if (ac.c() && ZeusTransformUtils.instanceOf(continuation2, CoroutineStackFrame.class)) {
            b2 = kotlinx.coroutines.internal.r.b(b2, (CoroutineStackFrame) ZeusTransformUtils.wrapperContextForParams((CoroutineStackFrame) ZeusTransformUtils.preCheckCast(continuation2, CoroutineStackFrame.class, "com.byted.broadcast.lite"), CoroutineStackFrame.class, "com.byted.broadcast.lite"));
        }
        if (b2 != null) {
            Result.a aVar = Result.a;
            f2 = Result.f(kotlin.p.a(b2));
        } else {
            Result.a aVar2 = Result.a;
            f2 = Result.f(b);
        }
        if (i == 0) {
            continuation2.resumeWith(f2);
            return;
        }
        if (i == 1) {
            ag.a(continuation2, f2);
            return;
        }
        if (i != 2) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("Invalid mode " + i).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (continuation2 != null) {
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) ZeusTransformUtils.preCheckCast(continuation2, DispatchedContinuation.class, "com.byted.broadcast.lite");
            CoroutineContext a = dispatchedContinuation.getA();
            Object a2 = kotlinx.coroutines.internal.w.a(a, dispatchedContinuation.b);
            try {
                dispatchedContinuation.f1698d.resumeWith(f2);
                kotlin.ab abVar = kotlin.ab.a;
                return;
            } finally {
                kotlinx.coroutines.internal.w.b(a, a2);
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.DispatchedContinuation<T>");
    }

    private static final void a(DispatchedTask<?> dispatchedTask) {
        EventLoop a = ThreadLocalEventLoop.a.a();
        if (a.f()) {
            a.a(dispatchedTask);
            return;
        }
        a.a(true);
        try {
            a(dispatchedTask, dispatchedTask.e(), 2);
            do {
            } while (a.e());
        } finally {
            try {
            } finally {
            }
        }
    }
}
