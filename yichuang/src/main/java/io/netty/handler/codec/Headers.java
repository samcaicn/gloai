package io.netty.handler.codec;

import io.netty.handler.codec.Headers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface Headers<K, V, T extends Headers<K, V, T>> extends Iterable<Map.Entry<K, V>> {
    T add(Headers<? extends K, ? extends V, ?> headers);

    T add(K k2, Iterable<? extends V> iterable);

    T add(K k2, V v);

    T add(K k2, V... vArr);

    T addBoolean(K k2, boolean z);

    T addByte(K k2, byte b);

    T addChar(K k2, char c);

    T addDouble(K k2, double d);

    T addFloat(K k2, float f2);

    T addInt(K k2, int i2);

    T addLong(K k2, long j2);

    T addObject(K k2, Iterable<?> iterable);

    T addObject(K k2, Object obj);

    T addObject(K k2, Object... objArr);

    T addShort(K k2, short s2);

    T addTimeMillis(K k2, long j2);

    T clear();

    boolean contains(K k2);

    boolean contains(K k2, V v);

    boolean containsBoolean(K k2, boolean z);

    boolean containsByte(K k2, byte b);

    boolean containsChar(K k2, char c);

    boolean containsDouble(K k2, double d);

    boolean containsFloat(K k2, float f2);

    boolean containsInt(K k2, int i2);

    boolean containsLong(K k2, long j2);

    boolean containsObject(K k2, Object obj);

    boolean containsShort(K k2, short s2);

    boolean containsTimeMillis(K k2, long j2);

    V get(K k2);

    V get(K k2, V v);

    List<V> getAll(K k2);

    List<V> getAllAndRemove(K k2);

    V getAndRemove(K k2);

    V getAndRemove(K k2, V v);

    Boolean getBoolean(K k2);

    boolean getBoolean(K k2, boolean z);

    Boolean getBooleanAndRemove(K k2);

    boolean getBooleanAndRemove(K k2, boolean z);

    byte getByte(K k2, byte b);

    Byte getByte(K k2);

    byte getByteAndRemove(K k2, byte b);

    Byte getByteAndRemove(K k2);

    char getChar(K k2, char c);

    Character getChar(K k2);

    char getCharAndRemove(K k2, char c);

    Character getCharAndRemove(K k2);

    double getDouble(K k2, double d);

    Double getDouble(K k2);

    double getDoubleAndRemove(K k2, double d);

    Double getDoubleAndRemove(K k2);

    float getFloat(K k2, float f2);

    Float getFloat(K k2);

    float getFloatAndRemove(K k2, float f2);

    Float getFloatAndRemove(K k2);

    int getInt(K k2, int i2);

    Integer getInt(K k2);

    int getIntAndRemove(K k2, int i2);

    Integer getIntAndRemove(K k2);

    long getLong(K k2, long j2);

    Long getLong(K k2);

    long getLongAndRemove(K k2, long j2);

    Long getLongAndRemove(K k2);

    Short getShort(K k2);

    short getShort(K k2, short s2);

    Short getShortAndRemove(K k2);

    short getShortAndRemove(K k2, short s2);

    long getTimeMillis(K k2, long j2);

    Long getTimeMillis(K k2);

    long getTimeMillisAndRemove(K k2, long j2);

    Long getTimeMillisAndRemove(K k2);

    boolean isEmpty();

    @Override // java.lang.Iterable
    Iterator<Map.Entry<K, V>> iterator();

    Set<K> names();

    boolean remove(K k2);

    T set(Headers<? extends K, ? extends V, ?> headers);

    T set(K k2, Iterable<? extends V> iterable);

    T set(K k2, V v);

    T set(K k2, V... vArr);

    T setAll(Headers<? extends K, ? extends V, ?> headers);

    T setBoolean(K k2, boolean z);

    T setByte(K k2, byte b);

    T setChar(K k2, char c);

    T setDouble(K k2, double d);

    T setFloat(K k2, float f2);

    T setInt(K k2, int i2);

    T setLong(K k2, long j2);

    T setObject(K k2, Iterable<?> iterable);

    T setObject(K k2, Object obj);

    T setObject(K k2, Object... objArr);

    T setShort(K k2, short s2);

    T setTimeMillis(K k2, long j2);

    int size();
}
