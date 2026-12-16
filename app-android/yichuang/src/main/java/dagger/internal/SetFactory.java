package dagger.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class SetFactory<T> implements Factory<Set<T>> {
    private static final Factory<Set<Object>> EMPTY_FACTORY = InstanceFactory.create(Collections.emptySet());
    private final List<javax.inject.a<Collection<T>>> collectionProviders;
    private final List<javax.inject.a<T>> individualProviders;

    public static <T> Factory<Set<T>> empty() {
        return (Factory<Set<T>>) EMPTY_FACTORY;
    }

    public static <T> a<T> builder(int i, int i2) {
        return new a<>(i, i2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a<T> {
        static final /* synthetic */ boolean a = true;
        private final List<javax.inject.a<T>> b;
        private final List<javax.inject.a<Collection<T>>> c;

        private a(int i, int i2) {
            this.b = dagger.internal.a.a(i);
            this.c = dagger.internal.a.a(i2);
        }
    }

    private SetFactory(List<javax.inject.a<T>> list, List<javax.inject.a<Collection<T>>> list2) {
        List<javax.inject.a<T>> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<javax.inject.a<Collection<T>>> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        this.individualProviders = list3;
        this.collectionProviders = list4;
    }

    @Override // javax.inject.a
    public Set<T> get() {
        int size = this.individualProviders.size();
        ArrayList arrayList = new ArrayList(this.collectionProviders.size());
        int size2 = this.collectionProviders.size();
        for (int i = 0; i < size2; i++) {
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(((javax.inject.a) ZeusTransformUtils.preCheckCast(this.collectionProviders.get(i), javax.inject.a.class, "com.byted.broadcast.lite")).get(), Collection.class, "com.byted.broadcast.lite");
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet b = dagger.internal.a.b(size);
        int size3 = this.individualProviders.size();
        for (int i2 = 0; i2 < size3; i2++) {
            b.add(d.a(((javax.inject.a) ZeusTransformUtils.preCheckCast(this.individualProviders.get(i2), javax.inject.a.class, "com.byted.broadcast.lite")).get()));
        }
        int size4 = arrayList.size();
        for (int i3 = 0; i3 < size4; i3++) {
            Iterator it = ((Collection) ZeusTransformUtils.preCheckCast(arrayList.get(i3), Collection.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                b.add(d.a(it.next()));
            }
        }
        return Collections.unmodifiableSet(b);
    }
}
