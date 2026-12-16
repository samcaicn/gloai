package kotlin.coroutines;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.l;

/* compiled from: ContinuationInterceptor.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bg\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fJ(\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0005H\u0096\u0002¢\u0006\u0002\u0010\u0006J\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\t0\b\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\bH&J\u0014\u0010\u000b\u001a\u00020\f2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016J\u0014\u0010\r\u001a\u00020\u000e2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\bH\u0016¨\u0006\u0010"}, d2 = {"Lkotlin/coroutines/ContinuationInterceptor;", "Lkotlin/coroutines/CoroutineContext$Element;", MonitorConstants.CONNECT_TYPE_GET, "E", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "interceptContinuation", "Lkotlin/coroutines/Continuation;", "T", "continuation", "minusKey", "Lkotlin/coroutines/CoroutineContext;", "releaseInterceptedContinuation", "", "Key", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* renamed from: kotlin.coroutines.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface ContinuationInterceptor extends CoroutineContext.b {
    public static final b a = b.a;

    <T> Continuation<T> a(Continuation<? super T> continuation);

    void b(Continuation<?> continuation);

    /* compiled from: ContinuationInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/coroutines/ContinuationInterceptor$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lkotlin/coroutines/ContinuationInterceptor;", "()V", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* renamed from: kotlin.coroutines.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements CoroutineContext.c<ContinuationInterceptor> {
        static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    /* compiled from: ContinuationInterceptor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: kotlin.coroutines.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        public static <E extends CoroutineContext.b> E a(ContinuationInterceptor continuationInterceptor, CoroutineContext.c<E> cVar) {
            ContinuationInterceptor continuationInterceptor2 = (ContinuationInterceptor) ZeusTransformUtils.wrapperContextForParams(continuationInterceptor, ContinuationInterceptor.class, "com.byted.broadcast.lite");
            CoroutineContext.c key = (CoroutineContext.c) ZeusTransformUtils.wrapperContextForParams(cVar, CoroutineContext.c.class, "com.byted.broadcast.lite");
            l.e(key, "key");
            if (ZeusTransformUtils.instanceOf(key, AbstractCoroutineContextKey.class)) {
                if (!((AbstractCoroutineContextKey) ZeusTransformUtils.preCheckCast(key, AbstractCoroutineContextKey.class, "com.byted.broadcast.lite")).a(continuationInterceptor2.getKey())) {
                    return null;
                }
                E e2 = (E) ((AbstractCoroutineContextKey) ZeusTransformUtils.preCheckCast(key, AbstractCoroutineContextKey.class, "com.byted.broadcast.lite")).a((CoroutineContext.b) ZeusTransformUtils.preCheckCast(continuationInterceptor2, CoroutineContext.b.class, "com.byted.broadcast.lite"));
                if (ZeusTransformUtils.instanceOf(e2, CoroutineContext.b.class)) {
                    return e2;
                }
                return null;
            }
            if (ContinuationInterceptor.a != key) {
                return null;
            }
            l.a((Object) continuationInterceptor2, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
            return (E) ZeusTransformUtils.preCheckCast(continuationInterceptor2, CoroutineContext.b.class, "com.byted.broadcast.lite");
        }

        public static CoroutineContext b(ContinuationInterceptor continuationInterceptor, CoroutineContext.c<?> cVar) {
            ContinuationInterceptor continuationInterceptor2 = (ContinuationInterceptor) ZeusTransformUtils.wrapperContextForParams(continuationInterceptor, ContinuationInterceptor.class, "com.byted.broadcast.lite");
            CoroutineContext.c key = (CoroutineContext.c) ZeusTransformUtils.wrapperContextForParams(cVar, CoroutineContext.c.class, "com.byted.broadcast.lite");
            l.e(key, "key");
            if (ZeusTransformUtils.instanceOf(key, AbstractCoroutineContextKey.class)) {
                boolean a = ((AbstractCoroutineContextKey) ZeusTransformUtils.preCheckCast(key, AbstractCoroutineContextKey.class, "com.byted.broadcast.lite")).a(continuationInterceptor2.getKey());
                CoroutineContext coroutineContext = continuationInterceptor2;
                if (a) {
                    CoroutineContext.b a2 = ((AbstractCoroutineContextKey) ZeusTransformUtils.preCheckCast(key, AbstractCoroutineContextKey.class, "com.byted.broadcast.lite")).a((CoroutineContext.b) ZeusTransformUtils.preCheckCast(continuationInterceptor2, CoroutineContext.b.class, "com.byted.broadcast.lite"));
                    coroutineContext = continuationInterceptor2;
                    if (a2 != null) {
                        coroutineContext = EmptyCoroutineContext.a;
                    }
                }
                return (CoroutineContext) ZeusTransformUtils.preCheckCast(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite");
            }
            CoroutineContext coroutineContext2 = continuationInterceptor2;
            if (ContinuationInterceptor.a == key) {
                coroutineContext2 = EmptyCoroutineContext.a;
            }
            return (CoroutineContext) ZeusTransformUtils.preCheckCast(coroutineContext2, CoroutineContext.class, "com.byted.broadcast.lite");
        }
    }
}
