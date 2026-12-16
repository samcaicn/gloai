package kotlin.coroutines.jvm.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.l;

/* compiled from: ContinuationImpl.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005B!\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003J\b\u0010\r\u001a\u00020\u000eH\u0014R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "Lkotlin/coroutines/jvm/internal/BaseContinuationImpl;", "completion", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/coroutines/Continuation;)V", "_context", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/CoroutineContext;)V", "context", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "intercepted", "releaseIntercepted", "", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* renamed from: kotlin.coroutines.jvm.internal.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class ContinuationImpl extends BaseContinuationImpl {
    private final CoroutineContext _context;
    private transient Continuation<Object> intercepted;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ContinuationImpl(kotlin.coroutines.Continuation<java.lang.Object> r3, kotlin.coroutines.CoroutineContext r4) {
        /*
            r2 = this;
            java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.Continuation.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            kotlin.coroutines.d r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Class<kotlin.coroutines.g> r0 = kotlin.coroutines.CoroutineContext.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            kotlin.coroutines.g r4 = (kotlin.coroutines.CoroutineContext) r4
            r2.<init>(r3)
            r2._context = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.coroutines.jvm.internal.ContinuationImpl.<init>(kotlin.coroutines.d, kotlin.coroutines.g):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ContinuationImpl(kotlin.coroutines.Continuation<java.lang.Object> r3) {
        /*
            r2 = this;
            java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.Continuation.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            kotlin.coroutines.d r3 = (kotlin.coroutines.Continuation) r3
            if (r3 == 0) goto L11
            kotlin.coroutines.g r0 = r3.getA()
            goto L12
        L11:
            r0 = 0
        L12:
            r2.<init>(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.coroutines.jvm.internal.ContinuationImpl.<init>(kotlin.coroutines.d):void");
    }

    @Override // kotlin.coroutines.Continuation
    /* renamed from: getContext */
    public CoroutineContext getA() {
        CoroutineContext coroutineContext = this._context;
        l.a(coroutineContext);
        return coroutineContext;
    }

    public final Continuation<Object> intercepted() {
        Continuation<Object> continuation = this.intercepted;
        if (continuation == null) {
            ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) ZeusTransformUtils.preCheckCast(getA().get((CoroutineContext.c) ZeusTransformUtils.preCheckCast(ContinuationInterceptor.a, CoroutineContext.c.class, "com.byted.broadcast.lite")), ContinuationInterceptor.class, "com.byted.broadcast.lite");
            if (continuationInterceptor == null || (continuation = continuationInterceptor.a((Continuation) ZeusTransformUtils.preCheckCast(this, Continuation.class, "com.byted.broadcast.lite"))) == null) {
                continuation = (Continuation) ZeusTransformUtils.preCheckCast(this, Continuation.class, "com.byted.broadcast.lite");
            }
            this.intercepted = continuation;
        }
        return continuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        Continuation<?> continuation = this.intercepted;
        if (continuation != null && continuation != this) {
            CoroutineContext.b bVar = getA().get((CoroutineContext.c) ZeusTransformUtils.preCheckCast(ContinuationInterceptor.a, CoroutineContext.c.class, "com.byted.broadcast.lite"));
            l.a(bVar);
            ((ContinuationInterceptor) ZeusTransformUtils.preCheckCast(bVar, ContinuationInterceptor.class, "com.byted.broadcast.lite")).b(continuation);
        }
        this.intercepted = (Continuation) ZeusTransformUtils.preCheckCast(CompletedContinuation.a, Continuation.class, "com.byted.broadcast.lite");
    }
}
