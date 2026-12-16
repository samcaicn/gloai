package kotlin.coroutines;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;

/* compiled from: CoroutineContextImpl.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001!B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0000H\u0002J\u0013\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J5\u0010\u000f\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u0002H\u00102\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00100\u0013H\u0016¢\u0006\u0002\u0010\u0014J(\u0010\u0015\u001a\u0004\u0018\u0001H\u0016\"\b\b\u0000\u0010\u0016*\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0018H\u0096\u0002¢\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0014\u0010\u001c\u001a\u00020\u00012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0018H\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u000eH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lkotlin/coroutines/CombinedContext;", "Lkotlin/coroutines/CoroutineContext;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "left", "element", "Lkotlin/coroutines/CoroutineContext$Element;", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext$Element;)V", "contains", "", "containsAll", "context", "equals", "other", "", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", MonitorConstants.CONNECT_TYPE_GET, "E", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "hashCode", "", "minusKey", "size", "toString", "", "writeReplace", "Serialized", "kotlin-stdlib"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* renamed from: kotlin.coroutines.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class CombinedContext implements Serializable, CoroutineContext {
    private final CoroutineContext a;
    private final CoroutineContext.b b;

    public CombinedContext(CoroutineContext coroutineContext, CoroutineContext.b bVar) {
        CoroutineContext left = (CoroutineContext) ZeusTransformUtils.wrapperContextForParams(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite");
        CoroutineContext.b element = (CoroutineContext.b) ZeusTransformUtils.wrapperContextForParams(bVar, CoroutineContext.b.class, "com.byted.broadcast.lite");
        l.e(left, "left");
        l.e(element, "element");
        this.a = left;
        this.b = element;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineContext.a.a(this, (CoroutineContext) ZeusTransformUtils.wrapperContextForParams(coroutineContext, CoroutineContext.class, "com.byted.broadcast.lite"));
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.b> E get(CoroutineContext.c<E> cVar) {
        CoroutineContext.c<E> key = (CoroutineContext.c) ZeusTransformUtils.wrapperContextForParams(cVar, CoroutineContext.c.class, "com.byted.broadcast.lite");
        l.e(key, "key");
        CombinedContext combinedContext = this;
        while (true) {
            E e2 = (E) combinedContext.b.get(key);
            if (e2 != null) {
                return e2;
            }
            CoroutineContext coroutineContext = combinedContext.a;
            if (ZeusTransformUtils.instanceOf(coroutineContext, CombinedContext.class)) {
                combinedContext = (CombinedContext) ZeusTransformUtils.preCheckCast(coroutineContext, CombinedContext.class, "com.byted.broadcast.lite");
            } else {
                return (E) coroutineContext.get(key);
            }
        }
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R initial, Function2<? super R, ? super CoroutineContext.b, ? extends R> operation) {
        Function2<? super R, ? super CoroutineContext.b, ? extends R> operation2 = (Function2) ZeusTransformUtils.wrapperContextForParams(operation, Function2.class, "com.byted.broadcast.lite");
        l.e(operation2, "operation");
        return operation2.invoke((Object) this.a.fold(initial, operation2), this.b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.c<?> cVar) {
        CoroutineContext.c<?> key = (CoroutineContext.c) ZeusTransformUtils.wrapperContextForParams(cVar, CoroutineContext.c.class, "com.byted.broadcast.lite");
        l.e(key, "key");
        if (this.b.get(key) != null) {
            return this.a;
        }
        CoroutineContext minusKey = this.a.minusKey(key);
        return minusKey == this.a ? (CoroutineContext) ZeusTransformUtils.preCheckCast(this, CoroutineContext.class, "com.byted.broadcast.lite") : minusKey == EmptyCoroutineContext.a ? (CoroutineContext) ZeusTransformUtils.preCheckCast(this.b, CoroutineContext.class, "com.byted.broadcast.lite") : (CoroutineContext) ZeusTransformUtils.preCheckCast(new CombinedContext(minusKey, this.b), CoroutineContext.class, "com.byted.broadcast.lite");
    }

    private final int a() {
        int i = 2;
        CombinedContext combinedContext = this;
        while (true) {
            CoroutineContext coroutineContext = combinedContext.a;
            combinedContext = ZeusTransformUtils.instanceOf(coroutineContext, CombinedContext.class) ? (CombinedContext) ZeusTransformUtils.preCheckCast(coroutineContext, CombinedContext.class, "com.byted.broadcast.lite") : null;
            if (combinedContext == null) {
                return i;
            }
            i++;
        }
    }

    private final boolean a(CoroutineContext.b bVar) {
        CoroutineContext.b bVar2 = (CoroutineContext.b) ZeusTransformUtils.wrapperContextForParams(bVar, CoroutineContext.b.class, "com.byted.broadcast.lite");
        return l.a(get(bVar2.getKey()), bVar2);
    }

    private final boolean a(CombinedContext combinedContext) {
        while (a(combinedContext.b)) {
            CoroutineContext coroutineContext = combinedContext.a;
            if (ZeusTransformUtils.instanceOf(coroutineContext, CombinedContext.class)) {
                combinedContext = (CombinedContext) ZeusTransformUtils.preCheckCast(coroutineContext, CombinedContext.class, "com.byted.broadcast.lite");
            } else {
                l.a((Object) coroutineContext, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return a((CoroutineContext.b) ZeusTransformUtils.preCheckCast(coroutineContext, CoroutineContext.b.class, "com.byted.broadcast.lite"));
            }
        }
        return false;
    }

    public boolean equals(Object other) {
        return this == other || (ZeusTransformUtils.instanceOf(other, CombinedContext.class) && ((CombinedContext) ZeusTransformUtils.preCheckCast(other, CombinedContext.class, "com.byted.broadcast.lite")).a() == a() && ((CombinedContext) ZeusTransformUtils.preCheckCast(other, CombinedContext.class, "com.byted.broadcast.lite")).a(this));
    }

    public int hashCode() {
        return this.a.hashCode() + this.b.hashCode();
    }

    /* compiled from: CoroutineContextImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "acc", "element", "Lkotlin/coroutines/CoroutineContext$Element;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: kotlin.coroutines.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class a extends Lambda implements Function2<String, CoroutineContext.b, String> {
        public static final a a = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* synthetic */ String invoke(String str, CoroutineContext.b bVar) {
            return a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"), (CoroutineContext.b) ZeusTransformUtils.preCheckCast(bVar, CoroutineContext.b.class, "com.byted.broadcast.lite"));
        }

        public final String a(String acc, CoroutineContext.b bVar) {
            CoroutineContext.b element = (CoroutineContext.b) ZeusTransformUtils.wrapperContextForParams(bVar, CoroutineContext.b.class, "com.byted.broadcast.lite");
            l.e(acc, "acc");
            l.e(element, "element");
            if (((CharSequence) ZeusTransformUtils.preCheckCast(acc, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
                return element.toString();
            }
            return acc + ", " + element;
        }
    }

    public String toString() {
        return '[' + ((String) ZeusTransformUtils.preCheckCast(fold("", (Function2) ZeusTransformUtils.preCheckCast(a.a, Function2.class, "com.byted.broadcast.lite")), String.class, "com.byted.broadcast.lite")) + ']';
    }
}
