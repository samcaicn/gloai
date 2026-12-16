package java.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class Dictionary<K, V> {
    public abstract Enumeration<V> elements();

    public abstract V get(Object obj);

    public abstract boolean isEmpty();

    public abstract Enumeration<K> keys();

    public abstract V put(K k, V v);

    public abstract V remove(Object obj);

    public abstract int size();
}
