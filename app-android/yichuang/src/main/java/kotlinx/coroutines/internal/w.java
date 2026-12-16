package kotlinx.coroutines.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.ThreadContextElement;
import org.chromium.wschannel.WsClientConstants;

/* compiled from: ThreadContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0000\u001a\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0000\u001a\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"$\u0010\u0002\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\",\u0010\u0006\u001a \u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"ZERO", "Lkotlinx/coroutines/internal/Symbol;", "countAll", "Lkotlin/Function2;", "", "Lkotlin/coroutines/CoroutineContext$Element;", "findOne", "Lkotlinx/coroutines/ThreadContextElement;", "restoreState", "Lkotlinx/coroutines/internal/ThreadState;", "updateState", "restoreThreadContext", "", "context", "Lkotlin/coroutines/CoroutineContext;", "oldState", "threadContextElements", "updateThreadContext", "countOrElement", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class w {
    private static final Symbol a = new Symbol("ZERO");
    private static final Function2<Object, CoroutineContext.b, Object> b = (Function2) ZeusTransformUtils.preCheckCast(a.a, Function2.class, "com.byted.broadcast.lite");
    private static final Function2<ThreadContextElement<?>, CoroutineContext.b, ThreadContextElement<?>> c = (Function2) ZeusTransformUtils.preCheckCast(b.a, Function2.class, "com.byted.broadcast.lite");

    /* renamed from: d, reason: collision with root package name */
    private static final Function2<ThreadState, CoroutineContext.b, ThreadState> f1751d = (Function2) ZeusTransformUtils.preCheckCast(d.a, Function2.class, "com.byted.broadcast.lite");

    /* renamed from: e, reason: collision with root package name */
    private static final Function2<ThreadState, CoroutineContext.b, ThreadState> f1752e = (Function2) ZeusTransformUtils.preCheckCast(c.a, Function2.class, "com.byted.broadcast.lite");

    /* compiled from: ThreadContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<no name provided>", "", "countOrElement", "element", "Lkotlin/coroutines/CoroutineContext$Element;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class a extends Lambda implements Function2<Object, CoroutineContext.b, Object> {
        public static final a a = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* synthetic */ Object invoke(Object obj, CoroutineContext.b bVar) {
            return a(obj, (CoroutineContext.b) ZeusTransformUtils.preCheckCast(bVar, CoroutineContext.b.class, "com.byted.broadcast.lite"));
        }

        public final Object a(Object obj, CoroutineContext.b bVar) {
            CoroutineContext.b bVar2 = (CoroutineContext.b) ZeusTransformUtils.wrapperContextForParams(bVar, CoroutineContext.b.class, "com.byted.broadcast.lite");
            if (!ZeusTransformUtils.instanceOf(bVar2, ThreadContextElement.class)) {
                return obj;
            }
            if (!ZeusTransformUtils.instanceOf(obj, Integer.class)) {
                obj = null;
            }
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite");
            int intValue = num != null ? num.intValue() : 1;
            return intValue == 0 ? bVar2 : Integer.valueOf(intValue + 1);
        }
    }

    /* compiled from: ThreadContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<no name provided>", "Lkotlinx/coroutines/ThreadContextElement;", "found", "element", "Lkotlin/coroutines/CoroutineContext$Element;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class b extends Lambda implements Function2<ThreadContextElement<?>, CoroutineContext.b, ThreadContextElement<?>> {
        public static final b a = new b();

        b() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* synthetic */ ThreadContextElement<?> invoke(ThreadContextElement<?> threadContextElement, CoroutineContext.b bVar) {
            return a((ThreadContextElement) ZeusTransformUtils.preCheckCast(threadContextElement, ThreadContextElement.class, "com.byted.broadcast.lite"), (CoroutineContext.b) ZeusTransformUtils.preCheckCast(bVar, CoroutineContext.b.class, "com.byted.broadcast.lite"));
        }

        public final ThreadContextElement<?> a(ThreadContextElement<?> threadContextElement, CoroutineContext.b bVar) {
            ThreadContextElement<?> threadContextElement2 = (ThreadContextElement) ZeusTransformUtils.wrapperContextForParams(threadContextElement, ThreadContextElement.class, "com.byted.broadcast.lite");
            CoroutineContext.b bVar2 = (CoroutineContext.b) ZeusTransformUtils.wrapperContextForParams(bVar, CoroutineContext.b.class, "com.byted.broadcast.lite");
            if (threadContextElement2 != null) {
                return threadContextElement2;
            }
            if (!ZeusTransformUtils.instanceOf(bVar2, ThreadContextElement.class)) {
                bVar2 = null;
            }
            return (ThreadContextElement) ZeusTransformUtils.preCheckCast(bVar2, ThreadContextElement.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: ThreadContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<no name provided>", "Lkotlinx/coroutines/internal/ThreadState;", WsClientConstants.KEY_CONNECTION_STATE, "element", "Lkotlin/coroutines/CoroutineContext$Element;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class d extends Lambda implements Function2<ThreadState, CoroutineContext.b, ThreadState> {
        public static final d a = new d();

        d() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* synthetic */ ThreadState invoke(ThreadState threadState, CoroutineContext.b bVar) {
            return a((ThreadState) ZeusTransformUtils.preCheckCast(threadState, ThreadState.class, "com.byted.broadcast.lite"), (CoroutineContext.b) ZeusTransformUtils.preCheckCast(bVar, CoroutineContext.b.class, "com.byted.broadcast.lite"));
        }

        public final ThreadState a(ThreadState threadState, CoroutineContext.b bVar) {
            CoroutineContext.b bVar2 = (CoroutineContext.b) ZeusTransformUtils.wrapperContextForParams(bVar, CoroutineContext.b.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(bVar2, ThreadContextElement.class)) {
                threadState.a(((ThreadContextElement) ZeusTransformUtils.preCheckCast(bVar2, ThreadContextElement.class, "com.byted.broadcast.lite")).b(threadState.getC()));
            }
            return threadState;
        }
    }

    /* compiled from: ThreadContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<no name provided>", "Lkotlinx/coroutines/internal/ThreadState;", WsClientConstants.KEY_CONNECTION_STATE, "element", "Lkotlin/coroutines/CoroutineContext$Element;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class c extends Lambda implements Function2<ThreadState, CoroutineContext.b, ThreadState> {
        public static final c a = new c();

        c() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* synthetic */ ThreadState invoke(ThreadState threadState, CoroutineContext.b bVar) {
            return a((ThreadState) ZeusTransformUtils.preCheckCast(threadState, ThreadState.class, "com.byted.broadcast.lite"), (CoroutineContext.b) ZeusTransformUtils.preCheckCast(bVar, CoroutineContext.b.class, "com.byted.broadcast.lite"));
        }

        public final ThreadState a(ThreadState threadState, CoroutineContext.b bVar) {
            CoroutineContext.b bVar2 = (CoroutineContext.b) ZeusTransformUtils.wrapperContextForParams(bVar, CoroutineContext.b.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(bVar2, ThreadContextElement.class)) {
                ((ThreadContextElement) ZeusTransformUtils.preCheckCast(bVar2, ThreadContextElement.class, "com.byted.broadcast.lite")).a(threadState.getC(), threadState.a());
            }
            return threadState;
        }
    }

    public static final Object a(CoroutineContext coroutineContext) {
        Object fold = ((CoroutineContext) ZeusTransformUtils.wrapperContextForParams(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite")).fold(0, b);
        if (fold == null) {
            kotlin.jvm.internal.l.a();
        }
        return fold;
    }

    public static final Object a(CoroutineContext coroutineContext, Object obj) {
        CoroutineContext coroutineContext2 = (CoroutineContext) ZeusTransformUtils.wrapperContextForParams(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite");
        if (obj == null) {
            obj = a(coroutineContext2);
        }
        if (obj == 0) {
            return a;
        }
        if (ZeusTransformUtils.instanceOf(obj, Integer.class)) {
            return coroutineContext2.fold(new ThreadState(coroutineContext2, ((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue()), f1751d);
        }
        if (obj == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        }
        return ((ThreadContextElement) ZeusTransformUtils.preCheckCast(obj, ThreadContextElement.class, "com.byted.broadcast.lite")).b(coroutineContext2);
    }

    public static final void b(CoroutineContext coroutineContext, Object obj) {
        CoroutineContext coroutineContext2 = (CoroutineContext) ZeusTransformUtils.wrapperContextForParams(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite");
        if (obj == a) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(obj, ThreadState.class)) {
            ((ThreadState) ZeusTransformUtils.preCheckCast(obj, ThreadState.class, "com.byted.broadcast.lite")).b();
            coroutineContext2.fold(obj, f1752e);
        } else {
            Object fold = coroutineContext2.fold(null, c);
            if (fold == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            }
            ((ThreadContextElement) ZeusTransformUtils.preCheckCast(fold, ThreadContextElement.class, "com.byted.broadcast.lite")).a(coroutineContext2, obj);
        }
    }
}
