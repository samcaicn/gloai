package kotlinx.coroutines;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* compiled from: CoroutineExceptionHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a%\u0010\u0000\u001a\u00020\u00012\u001a\b\u0004\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\u0086\b\u001a\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0005H\u0007\u001a\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005H\u0000¨\u0006\r"}, d2 = {"CoroutineExceptionHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handler", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext;", "", "", "handleCoroutineException", "context", "exception", "handlerException", "originalException", "thrownException", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class v {
    public static final void a(CoroutineContext coroutineContext, Throwable th) {
        CoroutineContext coroutineContext2 = (CoroutineContext) ZeusTransformUtils.wrapperContextForParams(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite");
        try {
            CoroutineExceptionHandler coroutineExceptionHandler = (CoroutineExceptionHandler) ZeusTransformUtils.preCheckCast(coroutineContext2.get((CoroutineContext.c) ZeusTransformUtils.preCheckCast(CoroutineExceptionHandler.a, CoroutineContext.c.class, "com.byted.broadcast.lite")), CoroutineExceptionHandler.class, "com.byted.broadcast.lite");
            if (coroutineExceptionHandler != null) {
                coroutineExceptionHandler.handleException(coroutineContext2, th);
            } else {
                u.a(coroutineContext2, th);
            }
        } catch (Throwable th2) {
            u.a(coroutineContext2, a(th, th2));
        }
    }

    public static final Throwable a(Throwable th, Throwable th2) {
        if (th == th2) {
            return th;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
        kotlin.b.a((Throwable) ZeusTransformUtils.preCheckCast(runtimeException, Throwable.class, "com.byted.broadcast.lite"), th);
        return (Throwable) ZeusTransformUtils.preCheckCast(runtimeException, Throwable.class, "com.byted.broadcast.lite");
    }
}
