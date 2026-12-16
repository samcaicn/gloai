package android.media.internal.guava_common.collect;

import android.media.internal.guava_common.collect.AbstractMapBasedMultimap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
abstract class AbstractSetMultimap<K, V> extends AbstractMapBasedMultimap<K, V> implements SetMultimap<K, V> {
    private static final long serialVersionUID = 7431625294878419160L;

    @Override // android.media.internal.guava_common.collect.AbstractMapBasedMultimap
    Collection<V> wrapCollection(K k, Collection<V> collection) {
        return new AbstractMapBasedMultimap.WrappedSet(k, (Set) collection);
    }

    @Override // android.media.internal.guava_common.collect.AbstractMapBasedMultimap, android.media.internal.guava_common.collect.AbstractMultimap
    public Set<Map.Entry<K, V>> entries() {
        return (Set) super.entries();
    }

    @Override // android.media.internal.guava_common.collect.AbstractMultimap, android.media.internal.guava_common.collect.Multimap
    public Map<K, Collection<V>> asMap() {
        return super.asMap();
    }

    @Override // android.media.internal.guava_common.collect.AbstractMultimap
    public boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }
}
