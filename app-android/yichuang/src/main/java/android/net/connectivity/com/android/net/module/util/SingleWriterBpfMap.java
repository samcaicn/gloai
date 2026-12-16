package android.net.connectivity.com.android.net.module.util;

import android.net.connectivity.com.android.net.module.util.Struct;
import android.system.ErrnoException;
import android.util.Pair;
import java.util.HashMap;
import java.util.NoSuchElementException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class SingleWriterBpfMap<K extends Struct, V extends Struct> extends BpfMap<K, V> {
    private static final HashMap<Pair<String, Pair<Class, Class>>, SingleWriterBpfMap> singletonCache = new HashMap<>();
    private final HashMap<K, V> mCache;

    /* JADX WARN: Multi-variable type inference failed */
    private SingleWriterBpfMap(String str, Class<K> cls, Class<V> cls2) throws ErrnoException, NullPointerException {
        super(str, 24, cls, cls2);
        this.mCache = new HashMap<>();
        synchronized (this) {
            Struct firstKey = super.getFirstKey();
            while (firstKey != null) {
                this.mCache.put(firstKey, super.getValue(firstKey));
                firstKey = super.getNextKey(firstKey);
            }
        }
    }

    public static synchronized <KK extends Struct, VV extends Struct> SingleWriterBpfMap<KK, VV> getSingleton(String path, Class<KK> key, Class<VV> value) throws ErrnoException, NullPointerException {
        SingleWriterBpfMap<KK, VV> singleWriterBpfMap;
        synchronized (SingleWriterBpfMap.class) {
            Pair<String, Pair<Class, Class>> cacheKey = new Pair<>(path, new Pair(key, value));
            if (!singletonCache.containsKey(cacheKey)) {
                singletonCache.put(cacheKey, new SingleWriterBpfMap(path, key, value));
            }
            singleWriterBpfMap = singletonCache.get(cacheKey);
        }
        return singleWriterBpfMap;
    }

    @Override // android.net.connectivity.com.android.net.module.util.BpfMap, android.net.connectivity.com.android.net.module.util.IBpfMap
    public synchronized void updateEntry(K key, V value) throws ErrnoException {
        super.updateEntry(key, value);
        this.mCache.put(key, value);
    }

    @Override // android.net.connectivity.com.android.net.module.util.BpfMap, android.net.connectivity.com.android.net.module.util.IBpfMap
    public synchronized void insertEntry(K key, V value) throws ErrnoException, IllegalStateException {
        super.insertEntry(key, value);
        this.mCache.put(key, value);
    }

    @Override // android.net.connectivity.com.android.net.module.util.BpfMap, android.net.connectivity.com.android.net.module.util.IBpfMap
    public synchronized void replaceEntry(K key, V value) throws ErrnoException, NoSuchElementException {
        super.replaceEntry(key, value);
        this.mCache.put(key, value);
    }

    @Override // android.net.connectivity.com.android.net.module.util.BpfMap, android.net.connectivity.com.android.net.module.util.IBpfMap
    public synchronized boolean insertOrReplaceEntry(K key, V value) throws ErrnoException {
        boolean ret;
        ret = super.insertOrReplaceEntry(key, value);
        this.mCache.put(key, value);
        return ret;
    }

    @Override // android.net.connectivity.com.android.net.module.util.BpfMap, android.net.connectivity.com.android.net.module.util.IBpfMap
    public synchronized boolean deleteEntry(K key) throws ErrnoException {
        boolean ret;
        ret = super.deleteEntry(key);
        this.mCache.remove(key);
        return ret;
    }

    @Override // android.net.connectivity.com.android.net.module.util.BpfMap, android.net.connectivity.com.android.net.module.util.IBpfMap
    public synchronized boolean containsKey(K key) throws ErrnoException {
        return this.mCache.containsKey(key);
    }

    @Override // android.net.connectivity.com.android.net.module.util.BpfMap, android.net.connectivity.com.android.net.module.util.IBpfMap
    public synchronized V getValue(K key) throws ErrnoException {
        return this.mCache.get(key);
    }
}
