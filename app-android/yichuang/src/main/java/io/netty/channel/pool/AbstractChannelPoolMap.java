package io.netty.channel.pool;

import io.netty.channel.pool.ChannelPool;
import io.netty.handler.ssl.SslContext;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ReadOnlyIterator;
import java.io.Closeable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class AbstractChannelPoolMap<K, P extends ChannelPool> implements ChannelPoolMap<K, P>, Iterable<Map.Entry<K, P>>, Closeable {
    private final ConcurrentMap<K, P> map = PlatformDependent.newConcurrentHashMap();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Iterator<K> it = this.map.keySet().iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // io.netty.channel.pool.ChannelPoolMap
    public final boolean contains(K k2) {
        return this.map.containsKey(ObjectUtil.checkNotNull(k2, SslContext.ALIAS));
    }

    @Override // io.netty.channel.pool.ChannelPoolMap
    public final P get(K k2) {
        P p2 = this.map.get(ObjectUtil.checkNotNull(k2, SslContext.ALIAS));
        if (p2 != null) {
            return p2;
        }
        P newPool = newPool(k2);
        P putIfAbsent = this.map.putIfAbsent(k2, newPool);
        if (putIfAbsent == null) {
            return newPool;
        }
        newPool.close();
        return putIfAbsent;
    }

    public final boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator<Map.Entry<K, P>> iterator() {
        return new ReadOnlyIterator(this.map.entrySet().iterator());
    }

    public abstract P newPool(K k2);

    public final boolean remove(K k2) {
        P remove = this.map.remove(ObjectUtil.checkNotNull(k2, SslContext.ALIAS));
        if (remove == null) {
            return false;
        }
        remove.close();
        return true;
    }

    public final int size() {
        return this.map.size();
    }
}
