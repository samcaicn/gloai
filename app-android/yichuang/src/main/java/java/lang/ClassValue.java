package java.lang;

import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import jdk.internal.misc.Unsafe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class ClassValue<T> {
    private static final int HASH_INCREMENT = 1640531527;
    static final int HASH_MASK = 1073741823;
    final int hashCodeForCache = nextHashCode.getAndAdd(HASH_INCREMENT) & HASH_MASK;
    final Identity identity = new Identity();
    private volatile Version<T> version = new Version<>(this);
    private static final Entry<?>[] EMPTY_CACHE = {null};
    private static final AtomicInteger nextHashCode = new AtomicInteger();
    private static final Object CRITICAL_SECTION = new Object();
    private static final Unsafe UNSAFE = Unsafe.getUnsafe();

    protected abstract T computeValue(Class<?> cls);

    protected ClassValue() {
    }

    public T get(Class<?> cls) {
        Entry<?>[] cacheCarefully = getCacheCarefully(cls);
        Entry<?> probeHomeLocation = ClassValueMap.probeHomeLocation(cacheCarefully, this);
        if (match(probeHomeLocation)) {
            return (T) probeHomeLocation.value();
        }
        return getFromBackup(cacheCarefully, cls);
    }

    public void remove(Class<?> type) {
        ClassValueMap map = getMap(type);
        map.removeEntry(this);
    }

    void put(Class<?> type, T value) {
        ClassValueMap map = getMap(type);
        map.changeEntry(this, value);
    }

    private static Entry<?>[] getCacheCarefully(Class<?> type) {
        ClassValueMap map = (ClassValueMap) type.ensureExtDataPresent().classValueMap;
        if (map == null) {
            return EMPTY_CACHE;
        }
        Entry<?>[] cache = map.getCache();
        return cache;
    }

    private T getFromBackup(Entry<?>[] cache, Class<?> type) {
        Entry<T> e = ClassValueMap.probeBackupLocations(cache, this);
        if (e != null) {
            return e.value();
        }
        return getFromHashMap(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    Entry<T> castEntry(Entry<?> entry) {
        return entry;
    }

    private T getFromHashMap(Class<?> type) {
        Entry<T> e;
        ClassValueMap map = getMap(type);
        do {
            Entry<T> e2 = map.startEntry(this);
            if (!e2.isPromise()) {
                return e2.value();
            }
            try {
                e2 = makeEntry(e2.version(), computeValue(type));
            } finally {
                map.finishEntry(this, e2);
            }
        } while (e == null);
        return e.value();
    }

    boolean match(Entry<?> e) {
        return e != null && e.get() == this.version;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Identity {
        Identity() {
        }
    }

    Version<T> version() {
        return this.version;
    }

    void bumpVersion() {
        this.version = new Version<>(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Version<T> {
        private final ClassValue<T> classValue;
        private final Entry<T> promise = new Entry<>(this);

        Version(ClassValue<T> classValue) {
            this.classValue = classValue;
        }

        ClassValue<T> classValue() {
            return this.classValue;
        }

        Entry<T> promise() {
            return this.promise;
        }

        boolean isLive() {
            return this.classValue.version() == this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Entry<T> extends WeakReference<Version<T>> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static final Entry<?> DEAD_ENTRY = new Entry<>(null, null);
        final Object value;

        Entry(Version<T> version, T value) {
            super(version);
            this.value = value;
        }

        private void assertNotPromise() {
        }

        Entry(Version<T> version) {
            super(version);
            this.value = this;
        }

        T value() {
            assertNotPromise();
            return (T) this.value;
        }

        boolean isPromise() {
            return this.value == this;
        }

        Version<T> version() {
            return (Version) get();
        }

        ClassValue<T> classValueOrNull() {
            Version<T> v = version();
            if (v == null) {
                return null;
            }
            return v.classValue();
        }

        boolean isLive() {
            Version<T> v = version();
            if (v == null) {
                return false;
            }
            if (v.isLive()) {
                return true;
            }
            clear();
            return false;
        }

        Entry<T> refreshVersion(Version<T> v2) {
            assertNotPromise();
            Entry<T> e2 = new Entry<>(v2, this.value);
            clear();
            return e2;
        }
    }

    private static ClassValueMap getMap(Class<?> type) {
        ClassValueMap map = (ClassValueMap) type.ensureExtDataPresent().classValueMap;
        return map != null ? map : initializeMap(type);
    }

    private static ClassValueMap initializeMap(Class<?> type) {
        ClassValueMap map;
        synchronized (CRITICAL_SECTION) {
            ClassValueMap classValueMap = (ClassValueMap) type.ensureExtDataPresent().classValueMap;
            map = classValueMap;
            if (classValueMap == null) {
                map = new ClassValueMap();
                UNSAFE.storeFence();
                type.ensureExtDataPresent().classValueMap = map;
            }
        }
        return map;
    }

    static <T> Entry<T> makeEntry(Version<T> explicitVersion, T value) {
        return new Entry<>(explicitVersion, value);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class ClassValueMap extends WeakHashMap<Identity, Entry<?>> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final int CACHE_LOAD_LIMIT = 67;
        private static final int INITIAL_ENTRIES = 32;
        private static final int PROBE_LIMIT = 6;
        private Entry<?>[] cacheArray;
        private int cacheLoad;
        private int cacheLoadLimit;

        ClassValueMap() {
            sizeCache(32);
        }

        Entry<?>[] getCache() {
            return this.cacheArray;
        }

        synchronized <T> Entry<T> startEntry(ClassValue<T> classValue) {
            Entry<T> e = (Entry) get(classValue.identity);
            Version<T> v = classValue.version();
            if (e == null) {
                Entry<T> e2 = v.promise();
                put(classValue.identity, e2);
                return e2;
            }
            if (e.isPromise()) {
                if (e.version() != v) {
                    e = v.promise();
                    put(classValue.identity, e);
                }
                return e;
            }
            if (e.version() != v) {
                e = e.refreshVersion(v);
                put(classValue.identity, e);
            }
            checkCacheLoad();
            addToCache(classValue, e);
            return e;
        }

        synchronized <T> Entry<T> finishEntry(ClassValue<T> classValue, Entry<T> e) {
            Entry<T> e0 = (Entry) get(classValue.identity);
            if (e == e0) {
                remove(classValue.identity);
                return null;
            }
            if (e0 == null || !e0.isPromise() || e0.version() != e.version()) {
                return null;
            }
            Version<T> v = classValue.version();
            if (e.version() != v) {
                e = e.refreshVersion(v);
            }
            put(classValue.identity, e);
            checkCacheLoad();
            addToCache(classValue, e);
            return e;
        }

        synchronized void removeEntry(ClassValue<?> classValue) {
            Entry<?> e = remove(classValue.identity);
            if (e != null) {
                if (e.isPromise()) {
                    put(classValue.identity, e);
                } else {
                    classValue.bumpVersion();
                    removeStaleEntries(classValue);
                }
            }
        }

        synchronized <T> void changeEntry(ClassValue<T> classValue, T value) {
            Entry<?> entry = get(classValue.identity);
            Version<T> version = classValue.version();
            if (entry != null) {
                if (entry.version() == version && entry.value() == value) {
                    return;
                }
                classValue.bumpVersion();
                removeStaleEntries(classValue);
            }
            Entry<T> e = ClassValue.makeEntry(version, value);
            put(classValue.identity, e);
            checkCacheLoad();
            addToCache(classValue, e);
        }

        static Entry<?> loadFromCache(Entry<?>[] cache, int i) {
            return cache[(cache.length - 1) & i];
        }

        static <T> Entry<T> probeHomeLocation(Entry<?>[] cache, ClassValue<T> classValue) {
            return classValue.castEntry(loadFromCache(cache, classValue.hashCodeForCache));
        }

        static <T> Entry<T> probeBackupLocations(Entry<?>[] cache, ClassValue<T> classValue) {
            Entry<?> e;
            Entry<?> entry;
            int mask = cache.length - 1;
            int home = classValue.hashCodeForCache & mask;
            Entry<?> e2 = cache[home];
            if (e2 == null) {
                return null;
            }
            int pos2 = -1;
            for (int i = home + 1; i < home + 6 && (e = cache[i & mask]) != null; i++) {
                if (classValue.match(e)) {
                    cache[home] = e;
                    if (pos2 >= 0) {
                        cache[i & mask] = Entry.DEAD_ENTRY;
                    } else {
                        pos2 = i;
                    }
                    int i2 = pos2 & mask;
                    if (entryDislocation(cache, pos2, e2) < 6) {
                        entry = e2;
                    } else {
                        entry = Entry.DEAD_ENTRY;
                    }
                    cache[i2] = entry;
                    return classValue.castEntry(e);
                }
                if (!e.isLive() && pos2 < 0) {
                    pos2 = i;
                }
            }
            return null;
        }

        private static int entryDislocation(Entry<?>[] cache, int pos, Entry<?> e) {
            ClassValue<?> cv = e.classValueOrNull();
            if (cv == null) {
                return 0;
            }
            int mask = cache.length - 1;
            return (pos - cv.hashCodeForCache) & mask;
        }

        private void sizeCache(int length) {
            this.cacheLoad = 0;
            this.cacheLoadLimit = (int) ((length * 67.0d) / 100.0d);
            this.cacheArray = new Entry[length];
        }

        private void checkCacheLoad() {
            if (this.cacheLoad >= this.cacheLoadLimit) {
                reduceCacheLoad();
            }
        }

        private void reduceCacheLoad() {
            removeStaleEntries();
            if (this.cacheLoad < this.cacheLoadLimit) {
                return;
            }
            Entry<?>[] oldCache = getCache();
            if (oldCache.length > ClassValue.HASH_MASK) {
                return;
            }
            sizeCache(oldCache.length * 2);
            for (Entry<?> e : oldCache) {
                if (e != null && e.isLive()) {
                    addToCache(e);
                }
            }
        }

        private void removeStaleEntries(Entry<?>[] cache, int begin, int count) {
            int mask = cache.length - 1;
            int removed = 0;
            for (int i = begin; i < begin + count; i++) {
                Entry<?> e = cache[i & mask];
                if (e != null && !e.isLive()) {
                    Entry<?> replacement = findReplacement(cache, i);
                    cache[i & mask] = replacement;
                    if (replacement == null) {
                        removed++;
                    }
                }
            }
            int i2 = this.cacheLoad;
            this.cacheLoad = Math.max(0, i2 - removed);
        }

        private Entry<?> findReplacement(Entry<?>[] cache, int home1) {
            Entry<?> e2;
            int dis2;
            int home2;
            Entry<?> replacement = null;
            int haveReplacement = -1;
            int replacementPos = 0;
            int mask = cache.length - 1;
            for (int i2 = home1 + 1; i2 < home1 + 6 && (e2 = cache[i2 & mask]) != null; i2++) {
                if (e2.isLive() && (dis2 = entryDislocation(cache, i2, e2)) != 0 && (home2 = i2 - dis2) <= home1) {
                    if (home2 == home1) {
                        haveReplacement = 1;
                        replacementPos = i2;
                        replacement = e2;
                    } else if (haveReplacement <= 0) {
                        haveReplacement = 0;
                        replacementPos = i2;
                        replacement = e2;
                    }
                }
            }
            if (haveReplacement >= 0) {
                if (cache[(replacementPos + 1) & mask] != null) {
                    cache[replacementPos & mask] = Entry.DEAD_ENTRY;
                } else {
                    cache[replacementPos & mask] = null;
                    this.cacheLoad--;
                }
            }
            return replacement;
        }

        private void removeStaleEntries(ClassValue<?> classValue) {
            removeStaleEntries(getCache(), classValue.hashCodeForCache, 6);
        }

        private void removeStaleEntries() {
            Entry<?>[] cache = getCache();
            removeStaleEntries(cache, 0, (cache.length + 6) - 1);
        }

        private <T> void addToCache(Entry<T> e) {
            ClassValue<T> classValue = e.classValueOrNull();
            if (classValue != null) {
                addToCache(classValue, e);
            }
        }

        private <T> void addToCache(ClassValue<T> classValue, Entry<T> e) {
            Entry<?>[] cache = getCache();
            int mask = cache.length - 1;
            int home = classValue.hashCodeForCache & mask;
            Entry<?> e2 = placeInCache(cache, home, e, $assertionsDisabled);
            if (e2 == null) {
                return;
            }
            int dis2 = entryDislocation(cache, home, e2);
            int home2 = home - dis2;
            for (int i2 = home2; i2 < home2 + 6 && placeInCache(cache, i2 & mask, e2, true) != null; i2++) {
            }
        }

        private Entry<?> placeInCache(Entry<?>[] cache, int pos, Entry<?> e, boolean gently) {
            Entry<?> e2 = overwrittenEntry(cache[pos]);
            if (gently && e2 != null) {
                return e;
            }
            cache[pos] = e;
            return e2;
        }

        private <T> Entry<T> overwrittenEntry(Entry<T> e2) {
            if (e2 != null) {
                if (e2.isLive()) {
                    return e2;
                }
                return null;
            }
            this.cacheLoad++;
            return null;
        }
    }
}
