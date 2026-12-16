package kotlin.collections;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.sequences.Sequence;

/* compiled from: BrittleContainsOptimization.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u001a#\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0000¢\u0006\u0002\u0010\u0004\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u0000\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u0000\u001a,\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u0000\u001a\u0018\u0010\t\u001a\u00020\n\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001H\u0002¨\u0006\u000b"}, d2 = {"convertToSetForSetOperation", "", "T", "", "([Ljava/lang/Object;)Ljava/util/Collection;", "", "Lkotlin/sequences/Sequence;", "convertToSetForSetOperationWith", "source", "safeToConvertToSet", "", "kotlin-stdlib"}, k = 2, mv = {1, 7, 1}, xi = 48)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class p {
    public static final <T> Collection<T> a(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        Iterable iterable3 = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite");
        Iterable source = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable2, Iterable.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(iterable3, "<this>");
        kotlin.jvm.internal.l.e(source, "source");
        if (ZeusTransformUtils.instanceOf(iterable3, Set.class)) {
            return (Collection) ZeusTransformUtils.preCheckCast(iterable3, Collection.class, "com.byted.broadcast.lite");
        }
        if (!ZeusTransformUtils.instanceOf(iterable3, Collection.class)) {
            return (Collection) ZeusTransformUtils.preCheckCast(CollectionSystemProperties.b ? s.k(iterable3) : s.l(iterable3), Collection.class, "com.byted.broadcast.lite");
        }
        if (ZeusTransformUtils.instanceOf(source, Collection.class) && ((Collection) ZeusTransformUtils.preCheckCast(source, Collection.class, "com.byted.broadcast.lite")).size() < 2) {
            return (Collection) ZeusTransformUtils.preCheckCast(iterable3, Collection.class, "com.byted.broadcast.lite");
        }
        if (a((Collection) ZeusTransformUtils.preCheckCast(iterable3, Collection.class, "com.byted.broadcast.lite"))) {
            iterable3 = s.k(iterable3);
        }
        return (Collection) ZeusTransformUtils.preCheckCast(iterable3, Collection.class, "com.byted.broadcast.lite");
    }

    private static final <T> boolean a(Collection<? extends T> collection) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, "com.byted.broadcast.lite");
        return CollectionSystemProperties.b && collection2.size() > 2 && ZeusTransformUtils.instanceOf(collection2, ArrayList.class);
    }

    public static final <T> Collection<T> a(Sequence<? extends T> sequence) {
        Sequence sequence2 = (Sequence) ZeusTransformUtils.wrapperContextForParams(sequence, Sequence.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(sequence2, "<this>");
        return (Collection) ZeusTransformUtils.preCheckCast(CollectionSystemProperties.b ? kotlin.sequences.h.f(sequence2) : kotlin.sequences.h.g(sequence2), Collection.class, "com.byted.broadcast.lite");
    }

    public static final <T> Collection<T> a(T[] tArr) {
        kotlin.jvm.internal.l.e(tArr, "<this>");
        return (Collection) ZeusTransformUtils.preCheckCast(CollectionSystemProperties.b ? j.i(tArr) : j.a(tArr), Collection.class, "com.byted.broadcast.lite");
    }
}
