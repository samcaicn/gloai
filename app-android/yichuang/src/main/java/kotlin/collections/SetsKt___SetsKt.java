package kotlin.collections;

import com.ss.ttm.player.MediaPlayer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.sequences.Sequence;

/* compiled from: _Sets.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0086\u0002¢\u0006\u0002\u0010\u0004\u001a4\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0006H\u0086\u0002¢\u0006\u0002\u0010\u0007\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\bH\u0086\u0002\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0086\u0002\u001a,\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0087\b¢\u0006\u0002\u0010\u0004\u001a,\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0086\u0002¢\u0006\u0002\u0010\u0004\u001a4\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0006H\u0086\u0002¢\u0006\u0002\u0010\u0007\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\bH\u0086\u0002\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0086\u0002\u001a,\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0087\b¢\u0006\u0002\u0010\u0004¨\u0006\r"}, d2 = {"minus", "", "T", "element", "(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;", "elements", "", "(Ljava/util/Set;[Ljava/lang/Object;)Ljava/util/Set;", "", "Lkotlin/sequences/Sequence;", "minusElement", "plus", "plusElement", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xi = MediaPlayer.MEDIA_PLAYER_DEFAULT_RENDER, xs = "kotlin/collections/SetsKt")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class SetsKt___SetsKt extends SetsKt__SetsKt {
    public static final <T> Set<T> minus(Set<? extends T> set, T t) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(set2, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(ak.a(set2.size()));
        boolean z = false;
        for (T t2 : (Iterable) ZeusTransformUtils.preCheckCast(set2, Iterable.class, "com.byted.broadcast.lite")) {
            boolean z2 = true;
            if (!z && kotlin.jvm.internal.l.a(t2, t)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                ((Collection) ZeusTransformUtils.preCheckCast(linkedHashSet, Collection.class, "com.byted.broadcast.lite")).add(t2);
            }
        }
        return (Set) ZeusTransformUtils.preCheckCast((Collection) ZeusTransformUtils.preCheckCast(linkedHashSet, Collection.class, "com.byted.broadcast.lite"), Set.class, "com.byted.broadcast.lite");
    }

    public static final <T> Set<T> minus(Set<? extends T> set, T[] elements) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(set2, "<this>");
        kotlin.jvm.internal.l.e(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) ZeusTransformUtils.preCheckCast(set2, Collection.class, "com.byted.broadcast.lite"));
        s.b((Collection) ZeusTransformUtils.preCheckCast(linkedHashSet, Collection.class, "com.byted.broadcast.lite"), (Object[]) elements);
        return (Set) ZeusTransformUtils.preCheckCast(linkedHashSet, Set.class, "com.byted.broadcast.lite");
    }

    public static final <T> Set<T> minus(Set<? extends T> set, Iterable<? extends T> iterable) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        Iterable elements = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(set2, "<this>");
        kotlin.jvm.internal.l.e(elements, "elements");
        Collection<?> a = p.a(elements, (Iterable) ZeusTransformUtils.preCheckCast(set2, Iterable.class, "com.byted.broadcast.lite"));
        if (a.isEmpty()) {
            return s.n((Iterable) ZeusTransformUtils.preCheckCast(set2, Iterable.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(a, Set.class)) {
            Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(set2, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new LinkedHashSet(), Collection.class, "com.byted.broadcast.lite");
            for (T t : iterable2) {
                if (!a.contains(t)) {
                    collection.add(t);
                }
            }
            return (Set) ZeusTransformUtils.preCheckCast(collection, Set.class, "com.byted.broadcast.lite");
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) ZeusTransformUtils.preCheckCast(set2, Collection.class, "com.byted.broadcast.lite"));
        linkedHashSet.removeAll(a);
        return (Set) ZeusTransformUtils.preCheckCast(linkedHashSet, Set.class, "com.byted.broadcast.lite");
    }

    public static final <T> Set<T> minus(Set<? extends T> set, Sequence<? extends T> sequence) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        Sequence elements = (Sequence) ZeusTransformUtils.wrapperContextForParams(sequence, Sequence.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(set2, "<this>");
        kotlin.jvm.internal.l.e(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) ZeusTransformUtils.preCheckCast(set2, Collection.class, "com.byted.broadcast.lite"));
        s.b((Collection) ZeusTransformUtils.preCheckCast(linkedHashSet, Collection.class, "com.byted.broadcast.lite"), elements);
        return (Set) ZeusTransformUtils.preCheckCast(linkedHashSet, Set.class, "com.byted.broadcast.lite");
    }

    private static final <T> Set<T> minusElement(Set<? extends T> set, T t) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(set2, "<this>");
        return SetsKt.minus(set2, t);
    }

    public static final <T> Set<T> plus(Set<? extends T> set, T t) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(set2, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(ak.a(set2.size() + 1));
        linkedHashSet.addAll((Collection) ZeusTransformUtils.preCheckCast(set2, Collection.class, "com.byted.broadcast.lite"));
        linkedHashSet.add(t);
        return (Set) ZeusTransformUtils.preCheckCast(linkedHashSet, Set.class, "com.byted.broadcast.lite");
    }

    public static final <T> Set<T> plus(Set<? extends T> set, T[] elements) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(set2, "<this>");
        kotlin.jvm.internal.l.e(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(ak.a(set2.size() + elements.length));
        linkedHashSet.addAll((Collection) ZeusTransformUtils.preCheckCast(set2, Collection.class, "com.byted.broadcast.lite"));
        s.a((Collection) ZeusTransformUtils.preCheckCast(linkedHashSet, Collection.class, "com.byted.broadcast.lite"), (Object[]) elements);
        return (Set) ZeusTransformUtils.preCheckCast(linkedHashSet, Set.class, "com.byted.broadcast.lite");
    }

    public static final <T> Set<T> plus(Set<? extends T> set, Iterable<? extends T> iterable) {
        int size;
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        Iterable elements = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(set2, "<this>");
        kotlin.jvm.internal.l.e(elements, "elements");
        Integer a = s.a(elements);
        if (a != null) {
            size = set2.size() + ((Number) ZeusTransformUtils.preCheckCast(a, Number.class, "com.byted.broadcast.lite")).intValue();
        } else {
            size = set2.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(ak.a(size));
        linkedHashSet.addAll((Collection) ZeusTransformUtils.preCheckCast(set2, Collection.class, "com.byted.broadcast.lite"));
        s.a((Collection) ZeusTransformUtils.preCheckCast(linkedHashSet, Collection.class, "com.byted.broadcast.lite"), elements);
        return (Set) ZeusTransformUtils.preCheckCast(linkedHashSet, Set.class, "com.byted.broadcast.lite");
    }

    public static final <T> Set<T> plus(Set<? extends T> set, Sequence<? extends T> sequence) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        Sequence elements = (Sequence) ZeusTransformUtils.wrapperContextForParams(sequence, Sequence.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(set2, "<this>");
        kotlin.jvm.internal.l.e(elements, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(ak.a(set2.size() * 2));
        linkedHashSet.addAll((Collection) ZeusTransformUtils.preCheckCast(set2, Collection.class, "com.byted.broadcast.lite"));
        s.a((Collection) ZeusTransformUtils.preCheckCast(linkedHashSet, Collection.class, "com.byted.broadcast.lite"), elements);
        return (Set) ZeusTransformUtils.preCheckCast(linkedHashSet, Set.class, "com.byted.broadcast.lite");
    }

    private static final <T> Set<T> plusElement(Set<? extends T> set, T t) {
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.e(set2, "<this>");
        return SetsKt.plus(set2, t);
    }
}
