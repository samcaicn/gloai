package android.net.connectivity.com.android.net.module.util;

import android.net.connectivity.com.android.net.module.util.Struct;
import android.system.ErrnoException;
import java.io.IOException;
import java.util.NoSuchElementException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface IBpfMap<K extends Struct, V extends Struct> extends AutoCloseable {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface ThrowingBiConsumer<T, U> {
        void accept(T t, U u) throws ErrnoException;
    }

    boolean containsKey(K k) throws ErrnoException;

    boolean deleteEntry(K k) throws ErrnoException;

    K getFirstKey() throws ErrnoException;

    K getNextKey(K k) throws ErrnoException;

    V getValue(K k) throws ErrnoException;

    void insertEntry(K k, V v) throws ErrnoException, IllegalStateException;

    boolean insertOrReplaceEntry(K k, V v) throws ErrnoException;

    void replaceEntry(K k, V v) throws ErrnoException, NoSuchElementException;

    void updateEntry(K k, V v) throws ErrnoException;

    default boolean isEmpty() throws ErrnoException {
        return getFirstKey() == null;
    }

    default void forEach(ThrowingBiConsumer<K, V> action) throws ErrnoException {
        K nextKey = getFirstKey();
        while (nextKey != null) {
            K curKey = nextKey;
            V value = getValue(curKey);
            nextKey = getNextKey(curKey);
            action.accept(curKey, value);
        }
    }

    default void clear() throws ErrnoException {
        K firstKey = getFirstKey();
        while (firstKey != null) {
            deleteEntry(firstKey);
            firstKey = getFirstKey();
        }
    }

    @Override // java.lang.AutoCloseable
    default void close() throws IOException {
    }
}
