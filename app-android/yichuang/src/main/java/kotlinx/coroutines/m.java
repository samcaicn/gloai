package kotlinx.coroutines;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import org.chromium.wschannel.WsClientConstants;

/* compiled from: CompletedExceptionally.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a\"\u0010\b\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\t\u001a.\u0010\b\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0000ø\u0001\u0000¢\u0006\u0002\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"recoverResult", "Lkotlin/Result;", "T", WsClientConstants.KEY_CONNECTION_STATE, "", "uCont", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toState", "(Ljava/lang/Object;)Ljava/lang/Object;", "caller", "Lkotlinx/coroutines/CancellableContinuation;", "(Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class m {
    public static final <T> Object a(Object obj) {
        Throwable c = Result.c(obj);
        return c == null ? obj : new CompletedExceptionally(c, false, 2, null);
    }

    public static final <T> Object a(Object obj, CancellableContinuation<?> cancellableContinuation) {
        CancellableContinuation cancellableContinuation2 = (CancellableContinuation) ZeusTransformUtils.wrapperContextForParams(cancellableContinuation, CancellableContinuation.class, "com.byted.broadcast.lite");
        Throwable c = Result.c(obj);
        if (c == null) {
            return obj;
        }
        Continuation continuation = (Continuation) ZeusTransformUtils.preCheckCast(cancellableContinuation2, Continuation.class, "com.byted.broadcast.lite");
        if (ac.c() && ZeusTransformUtils.instanceOf(continuation, CoroutineStackFrame.class)) {
            c = kotlinx.coroutines.internal.r.a(c, (CoroutineStackFrame) ZeusTransformUtils.preCheckCast(continuation, CoroutineStackFrame.class, "com.byted.broadcast.lite"));
        }
        return new CompletedExceptionally(c, false, 2, null);
    }

    public static final <T> Object a(Object obj, Continuation<? super T> continuation) {
        Continuation continuation2 = (Continuation) ZeusTransformUtils.wrapperContextForParams(continuation, Continuation.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(obj, CompletedExceptionally.class)) {
            Result.a aVar = Result.a;
            Throwable th = ((CompletedExceptionally) ZeusTransformUtils.preCheckCast(obj, CompletedExceptionally.class, "com.byted.broadcast.lite")).a;
            if (ac.c() && ZeusTransformUtils.instanceOf(continuation2, CoroutineStackFrame.class)) {
                th = kotlinx.coroutines.internal.r.a(th, (CoroutineStackFrame) ZeusTransformUtils.preCheckCast(continuation2, CoroutineStackFrame.class, "com.byted.broadcast.lite"));
            }
            return Result.f(kotlin.p.a(th));
        }
        Result.a aVar2 = Result.a;
        return Result.f(obj);
    }
}
