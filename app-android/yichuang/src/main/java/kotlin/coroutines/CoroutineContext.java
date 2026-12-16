package kotlin.coroutines;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;

/* compiled from: CoroutineContext.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001:\u0002\u0011\u0012J5\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u00032\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H\u00030\u0006H&¢\u0006\u0002\u0010\bJ(\u0010\t\u001a\u0004\u0018\u0001H\n\"\b\b\u0000\u0010\n*\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\fH¦\u0002¢\u0006\u0002\u0010\rJ\u0014\u0010\u000e\u001a\u00020\u00002\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH&J\u0011\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0002¨\u0006\u0013"}, d2 = {"Lkotlin/coroutines/CoroutineContext;", "", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext$Element;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", MonitorConstants.CONNECT_TYPE_GET, "E", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "minusKey", "plus", "context", "Element", "Key", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* renamed from: kotlin.coroutines.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface CoroutineContext {

    /* compiled from: CoroutineContext.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/coroutines/CoroutineContext$Key;", "E", "Lkotlin/coroutines/CoroutineContext$Element;", "", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* renamed from: kotlin.coroutines.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface c<E extends b> {
    }

    <R> R fold(R initial, Function2<? super R, ? super b, ? extends R> operation);

    <E extends b> E get(c<E> cVar);

    CoroutineContext minusKey(c<?> cVar);

    CoroutineContext plus(CoroutineContext coroutineContext);

    /* compiled from: CoroutineContext.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: kotlin.coroutines.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CoroutineContext.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lkotlin/coroutines/CoroutineContext;", "acc", "element", "Lkotlin/coroutines/CoroutineContext$Element;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
        /* renamed from: kotlin.coroutines.g$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        public static final class C0074a extends Lambda implements Function2<CoroutineContext, b, CoroutineContext> {
            public static final C0074a a = new C0074a();

            C0074a() {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* synthetic */ CoroutineContext invoke(CoroutineContext coroutineContext, b bVar) {
                return a((CoroutineContext) ZeusTransformUtils.preCheckCast(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite"), (b) ZeusTransformUtils.preCheckCast(bVar, b.class, "com.byted.broadcast.lite"));
            }

            public final CoroutineContext a(CoroutineContext coroutineContext, b bVar) {
                CombinedContext combinedContext;
                CoroutineContext acc = (CoroutineContext) ZeusTransformUtils.wrapperContextForParams(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite");
                b element = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
                l.e(acc, "acc");
                l.e(element, "element");
                CoroutineContext minusKey = acc.minusKey(element.getKey());
                if (minusKey == EmptyCoroutineContext.a) {
                    return (CoroutineContext) ZeusTransformUtils.preCheckCast(element, CoroutineContext.class, "com.byted.broadcast.lite");
                }
                ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) ZeusTransformUtils.preCheckCast(minusKey.get((c) ZeusTransformUtils.preCheckCast(ContinuationInterceptor.a, c.class, "com.byted.broadcast.lite")), ContinuationInterceptor.class, "com.byted.broadcast.lite");
                if (continuationInterceptor == null) {
                    combinedContext = new CombinedContext(minusKey, element);
                } else {
                    CoroutineContext minusKey2 = minusKey.minusKey((c) ZeusTransformUtils.preCheckCast(ContinuationInterceptor.a, c.class, "com.byted.broadcast.lite"));
                    combinedContext = minusKey2 == EmptyCoroutineContext.a ? new CombinedContext((CoroutineContext) ZeusTransformUtils.preCheckCast(element, CoroutineContext.class, "com.byted.broadcast.lite"), (b) ZeusTransformUtils.preCheckCast(continuationInterceptor, b.class, "com.byted.broadcast.lite")) : new CombinedContext((CoroutineContext) ZeusTransformUtils.preCheckCast(new CombinedContext(minusKey2, element), CoroutineContext.class, "com.byted.broadcast.lite"), (b) ZeusTransformUtils.preCheckCast(continuationInterceptor, b.class, "com.byted.broadcast.lite"));
                }
                return (CoroutineContext) ZeusTransformUtils.preCheckCast(combinedContext, CoroutineContext.class, "com.byted.broadcast.lite");
            }
        }

        public static CoroutineContext a(CoroutineContext coroutineContext, CoroutineContext coroutineContext2) {
            CoroutineContext coroutineContext3 = (CoroutineContext) ZeusTransformUtils.wrapperContextForParams(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite");
            CoroutineContext context = (CoroutineContext) ZeusTransformUtils.wrapperContextForParams(coroutineContext2, CoroutineContext.class, "com.byted.broadcast.lite");
            l.e(context, "context");
            return context == EmptyCoroutineContext.a ? coroutineContext3 : (CoroutineContext) ZeusTransformUtils.preCheckCast(context.fold(coroutineContext3, (Function2) ZeusTransformUtils.preCheckCast(C0074a.a, Function2.class, "com.byted.broadcast.lite")), CoroutineContext.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: CoroutineContext.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J5\u0010\u0006\u001a\u0002H\u0007\"\u0004\b\u0000\u0010\u00072\u0006\u0010\b\u001a\u0002H\u00072\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u0002H\u0007\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u0002H\u00070\nH\u0016¢\u0006\u0002\u0010\u000bJ(\u0010\f\u001a\u0004\u0018\u0001H\r\"\b\b\u0000\u0010\r*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\r0\u0003H\u0096\u0002¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016R\u0016\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0010"}, d2 = {"Lkotlin/coroutines/CoroutineContext$Element;", "Lkotlin/coroutines/CoroutineContext;", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", MonitorConstants.CONNECT_TYPE_GET, "E", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "minusKey", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* renamed from: kotlin.coroutines.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface b extends CoroutineContext {
        @Override // kotlin.coroutines.CoroutineContext
        <E extends b> E get(c<E> cVar);

        c<?> getKey();

        /* compiled from: CoroutineContext.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        /* renamed from: kotlin.coroutines.g$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        public static final class a {
            public static CoroutineContext a(b bVar, CoroutineContext coroutineContext) {
                b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
                CoroutineContext context = (CoroutineContext) ZeusTransformUtils.wrapperContextForParams(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite");
                l.e(context, "context");
                return a.a((CoroutineContext) ZeusTransformUtils.preCheckCast(bVar2, CoroutineContext.class, "com.byted.broadcast.lite"), context);
            }

            public static <E extends b> E a(b bVar, c<E> cVar) {
                E e2 = (E) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
                c key = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
                l.e(key, "key");
                if (!l.a(e2.getKey(), key)) {
                    return null;
                }
                l.a((Object) e2, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return e2;
            }

            public static <R> R a(b bVar, R r, Function2<? super R, ? super b, ? extends R> function2) {
                b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
                Function2 operation = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
                l.e(operation, "operation");
                return (R) operation.invoke(r, bVar2);
            }

            public static CoroutineContext b(b bVar, c<?> cVar) {
                b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
                c key = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
                l.e(key, "key");
                boolean a = l.a(bVar2.getKey(), key);
                CoroutineContext coroutineContext = bVar2;
                if (a) {
                    coroutineContext = EmptyCoroutineContext.a;
                }
                return (CoroutineContext) ZeusTransformUtils.preCheckCast(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite");
            }
        }
    }
}
