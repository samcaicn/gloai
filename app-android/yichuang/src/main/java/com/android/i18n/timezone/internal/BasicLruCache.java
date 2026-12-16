package com.android.i18n.timezone.internal;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class BasicLruCache<K, V> {
    private final CacheMap<K, V> map;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class CacheMap<K, V> extends LinkedHashMap<K, V> {
        private final int maxSize;

        private CacheMap(int maxSize) {
            super(0, 0.75f, true);
            this.maxSize = maxSize;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > this.maxSize;
        }
    }

    public BasicLruCache(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.map = new CacheMap<>(maxSize);
    }

    public final V get(K key) {
        if (key == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            V result = this.map.get(key);
            if (result != null) {
                return result;
            }
            V result2 = create(key);
            synchronized (this) {
                if (result2 != null) {
                    this.map.put(key, result2);
                }
            }
            return result2;
        }
    }

    public final synchronized V put(K k, V v) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        if (v == null) {
            throw new NullPointerException("value == null");
        }
        return (V) this.map.put(k, v);
    }

    protected V create(K key) {
        return null;
    }

    public final synchronized void evictAll() {
        this.map.clear();
    }
}
