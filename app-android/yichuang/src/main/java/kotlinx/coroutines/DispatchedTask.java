package kotlinx.coroutines;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.TypeCastException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlinx.coroutines.scheduling.Task;
import kotlinx.coroutines.scheduling.TaskContext;
import org.chromium.wschannel.WsClientConstants;

/* compiled from: DispatchedTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000e\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0010¢\u0006\u0002\b\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0002\b\u0013J\u001f\u0010\u0014\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b\u001aJ\u0006\u0010\u001b\u001a\u00020\fJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u000eH ¢\u0006\u0002\b\u001dR\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX \u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lkotlinx/coroutines/DispatchedTask;", "T", "Lkotlinx/coroutines/scheduling/Task;", "Lkotlinx/coroutines/SchedulerTask;", "resumeMode", "", "(I)V", "delegate", "Lkotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "cancelResult", "", WsClientConstants.KEY_CONNECTION_STATE, "", "cause", "", "cancelResult$kotlinx_coroutines_core", "getExceptionalResult", "getExceptionalResult$kotlinx_coroutines_core", "getSuccessfulResult", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "handleFatalException", "exception", "finallyException", "handleFatalException$kotlinx_coroutines_core", "run", "takeState", "takeState$kotlinx_coroutines_core", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
/* renamed from: kotlinx.coroutines.ai, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class DispatchedTask<T> extends Task {

    /* renamed from: e, reason: collision with root package name */
    public int f1700e;

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T a(Object obj) {
        return obj;
    }

    public void a(Object obj, Throwable th) {
    }

    public abstract Object b();

    public abstract Continuation<T> e();

    public DispatchedTask(int i) {
        this.f1700e = i;
    }

    public final Throwable b(Object obj) {
        if (!ZeusTransformUtils.instanceOf(obj, CompletedExceptionally.class)) {
            obj = null;
        }
        CompletedExceptionally completedExceptionally = (CompletedExceptionally) ZeusTransformUtils.preCheckCast(obj, CompletedExceptionally.class, "com.byted.broadcast.lite");
        if (completedExceptionally != null) {
            return completedExceptionally.a;
        }
        return null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object f2;
        Continuation<T> e2;
        Throwable th;
        TaskContext taskContext = this.f1729g;
        Throwable th2 = (Throwable) ZeusTransformUtils.preCheckCast(null, Throwable.class, "com.byted.broadcast.lite");
        try {
            e2 = e();
        } catch (Throwable th3) {
            th2 = th3;
            try {
                Result.a aVar = Result.a;
                taskContext.a();
                f2 = Result.f(kotlin.ab.a);
            } catch (Throwable th4) {
                th = th4;
                Result.a aVar2 = Result.a;
                f2 = Result.f(kotlin.p.a(th));
                a(th2, Result.c(f2));
            }
        }
        if (e2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.DispatchedContinuation<T>");
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) ZeusTransformUtils.preCheckCast(e2, DispatchedContinuation.class, "com.byted.broadcast.lite");
        Continuation<T> continuation = dispatchedContinuation.f1698d;
        CoroutineContext a = continuation.getA();
        Object b = b();
        Object a2 = kotlinx.coroutines.internal.w.a(a, dispatchedContinuation.b);
        try {
            Throwable b2 = b(b);
            Job job = aj.a(this.f1700e) ? (Job) ZeusTransformUtils.preCheckCast(a.get((CoroutineContext.c) ZeusTransformUtils.preCheckCast(Job.b, CoroutineContext.c.class, "com.byted.broadcast.lite")), Job.class, "com.byted.broadcast.lite") : null;
            if (b2 == null && job != null && !job.b()) {
                CancellationException i = job.i();
                a(b, (Throwable) ZeusTransformUtils.preCheckCast(i, Throwable.class, "com.byted.broadcast.lite"));
                Result.a aVar3 = Result.a;
                if (ac.c() && ZeusTransformUtils.instanceOf(continuation, CoroutineStackFrame.class)) {
                    th = kotlinx.coroutines.internal.r.a((Throwable) ZeusTransformUtils.preCheckCast(i, Throwable.class, "com.byted.broadcast.lite"), (CoroutineStackFrame) ZeusTransformUtils.preCheckCast(continuation, CoroutineStackFrame.class, "com.byted.broadcast.lite"));
                    continuation.resumeWith(Result.f(kotlin.p.a(th)));
                }
                th = (Throwable) ZeusTransformUtils.preCheckCast(i, Throwable.class, "com.byted.broadcast.lite");
                continuation.resumeWith(Result.f(kotlin.p.a(th)));
            } else if (b2 != null) {
                Result.a aVar4 = Result.a;
                continuation.resumeWith(Result.f(kotlin.p.a(b2)));
            } else {
                T a3 = a(b);
                Result.a aVar5 = Result.a;
                continuation.resumeWith(Result.f(a3));
            }
            kotlin.ab abVar = kotlin.ab.a;
            try {
                Result.a aVar6 = Result.a;
                taskContext.a();
                f2 = Result.f(kotlin.ab.a);
            } catch (Throwable th5) {
                th = th5;
                Result.a aVar22 = Result.a;
                f2 = Result.f(kotlin.p.a(th));
                a(th2, Result.c(f2));
            }
            a(th2, Result.c(f2));
        } finally {
            kotlinx.coroutines.internal.w.b(a, a2);
        }
    }

    public final void a(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            kotlin.b_.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        String str = "Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers";
        if (th == null) {
            kotlin.jvm.internal.l.a();
        }
        v.a(e().getA(), (Throwable) ZeusTransformUtils.preCheckCast(new CoroutinesInternalError(str, th), Throwable.class, "com.byted.broadcast.lite"));
    }
}
