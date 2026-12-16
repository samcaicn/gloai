package com.oplus.obpf;

import android.system.ErrnoException;
import com.oplus.obpf.Struct;
import java.io.IOException;
import java.util.NoSuchElementException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IBpfMap<K extends Struct, V extends Struct> extends AutoCloseable {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface ThrowingBiConsumer<T, U> {
        void accept(T t, U u) throws ErrnoException;
    }

    void clear() throws ErrnoException;

    @Override // java.lang.AutoCloseable
    void close() throws IOException;

    boolean containsKey(K k) throws ErrnoException;

    boolean deleteEntry(K k) throws ErrnoException;

    void forEach(ThrowingBiConsumer<K, V> throwingBiConsumer) throws ErrnoException;

    K getFirstKey() throws ErrnoException;

    K getNextKey(K k) throws ErrnoException;

    V getValue(K k) throws ErrnoException;

    void insertEntry(K k, V v) throws ErrnoException, IllegalStateException;

    boolean insertOrReplaceEntry(K k, V v) throws ErrnoException;

    boolean isEmpty() throws ErrnoException;

    void releaseBpfMap();

    void replaceEntry(K k, V v) throws ErrnoException, NoSuchElementException;

    void updateEntry(K k, V v) throws ErrnoException;
}
