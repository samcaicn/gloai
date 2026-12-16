package kotlinx.coroutines;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* compiled from: ThreadContextElement.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00028\u0000H&¢\u0006\u0002\u0010\bJ\u0015\u0010\t\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/ThreadContextElement;", "S", "Lkotlin/coroutines/CoroutineContext$Element;", "restoreThreadContext", "", "context", "Lkotlin/coroutines/CoroutineContext;", "oldState", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "updateThreadContext", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
/* renamed from: kotlinx.coroutines.bm, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface ThreadContextElement<S> extends CoroutineContext.b {

    /* compiled from: ThreadContextElement.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: kotlinx.coroutines.bm$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        public static <S, R> R a(ThreadContextElement<S> threadContextElement, R r, Function2<? super R, ? super CoroutineContext.b, ? extends R> function2) {
            ThreadContextElement threadContextElement2 = (ThreadContextElement) ZeusTransformUtils.wrapperContextForParams(threadContextElement, ThreadContextElement.class, "com.byted.broadcast.lite");
            return (R) CoroutineContext.b.a.a((CoroutineContext.b) ZeusTransformUtils.preCheckCast(threadContextElement2, CoroutineContext.b.class, "com.byted.broadcast.lite"), r, (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite"));
        }

        public static <S, E extends CoroutineContext.b> E a(ThreadContextElement<S> threadContextElement, CoroutineContext.c<E> cVar) {
            ThreadContextElement threadContextElement2 = (ThreadContextElement) ZeusTransformUtils.wrapperContextForParams(threadContextElement, ThreadContextElement.class, "com.byted.broadcast.lite");
            return (E) CoroutineContext.b.a.a((CoroutineContext.b) ZeusTransformUtils.preCheckCast(threadContextElement2, CoroutineContext.b.class, "com.byted.broadcast.lite"), (CoroutineContext.c) ZeusTransformUtils.wrapperContextForParams(cVar, CoroutineContext.c.class, "com.byted.broadcast.lite"));
        }

        public static <S> CoroutineContext a(ThreadContextElement<S> threadContextElement, CoroutineContext coroutineContext) {
            ThreadContextElement threadContextElement2 = (ThreadContextElement) ZeusTransformUtils.wrapperContextForParams(threadContextElement, ThreadContextElement.class, "com.byted.broadcast.lite");
            return CoroutineContext.b.a.a((CoroutineContext.b) ZeusTransformUtils.preCheckCast(threadContextElement2, CoroutineContext.b.class, "com.byted.broadcast.lite"), (CoroutineContext) ZeusTransformUtils.wrapperContextForParams(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite"));
        }

        public static <S> CoroutineContext b(ThreadContextElement<S> threadContextElement, CoroutineContext.c<?> cVar) {
            ThreadContextElement threadContextElement2 = (ThreadContextElement) ZeusTransformUtils.wrapperContextForParams(threadContextElement, ThreadContextElement.class, "com.byted.broadcast.lite");
            return CoroutineContext.b.a.b((CoroutineContext.b) ZeusTransformUtils.preCheckCast(threadContextElement2, CoroutineContext.b.class, "com.byted.broadcast.lite"), (CoroutineContext.c) ZeusTransformUtils.wrapperContextForParams(cVar, CoroutineContext.c.class, "com.byted.broadcast.lite"));
        }
    }

    void a(CoroutineContext coroutineContext, S s);

    S b(CoroutineContext coroutineContext);
}
