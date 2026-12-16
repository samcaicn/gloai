package io.netty.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface Attribute<T> {
    boolean compareAndSet(T t2, T t3);

    T get();

    @Deprecated
    T getAndRemove();

    T getAndSet(T t2);

    AttributeKey<T> key();

    @Deprecated
    void remove();

    void set(T t2);

    T setIfAbsent(T t2);
}
