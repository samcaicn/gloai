package com.oplus.obpf;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import android.util.Slog;
import com.oplus.obpf.IBpfMap;
import com.oplus.obpf.Struct;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BpfMap<K extends Struct, V extends Struct> implements IBpfMap<K, V> {
    private static final int BPF_ANY = 0;
    private static final int BPF_EXIST = 2;
    private static final int BPF_F_NO_PREALLOC = 1;
    public static final int BPF_F_RDONLY = 8;
    public static final int BPF_F_RDWR = 0;
    public static final int BPF_F_WRONLY = 16;
    public static final int BPF_MAP_TYPE_HASH = 1;
    private static final int BPF_NOEXIST = 1;
    private static final String OPLUS_BPF_JNI = "oplus_bpf_jni";
    private static final String TAG = "OMap";
    private static ConcurrentHashMap<Pair<String, Integer>, BpfMapFileDescriptor> sFdCache = new ConcurrentHashMap<>();
    private static boolean sJniLibFound;
    private boolean mIsCachedFd;
    private final Pair<String, Integer> mKey;
    private final Class<K> mKeyClass;
    private final int mKeySize;
    private final ParcelFileDescriptor mMapFd;
    private final Class<V> mValueClass;
    private final int mValueSize;

    private static native int nativeBpfFdGet(String str, int i, int i2, int i3) throws ErrnoException, NullPointerException;

    private native boolean nativeDeleteMapEntry(int i, byte[] bArr) throws ErrnoException;

    private native boolean nativeFindMapEntry(int i, byte[] bArr, byte[] bArr2) throws ErrnoException;

    private native boolean nativeGetNextMapKey(int i, byte[] bArr, byte[] bArr2) throws ErrnoException;

    private native void nativeWriteToMapEntry(int i, byte[] bArr, byte[] bArr2, int i2) throws ErrnoException;

    static {
        try {
            System.loadLibrary(OPLUS_BPF_JNI);
            sJniLibFound = true;
        } catch (UnsatisfiedLinkError e) {
            sJniLibFound = false;
            Slog.w(TAG, "jni lib not found");
        }
    }

    public BpfMap(String path, int flag, Class<K> key, Class<V> value, boolean newBpfMapFd) throws ErrnoException, NullPointerException {
        if (!sJniLibFound) {
            throw new ErrnoException("jni lib not found", OsConstants.ENOENT);
        }
        this.mKeyClass = key;
        this.mValueClass = value;
        this.mKeySize = Struct.getSize(key);
        this.mValueSize = Struct.getSize(value);
        this.mKey = Pair.create(path, Integer.valueOf(flag));
        if (newBpfMapFd) {
            this.mMapFd = ParcelFileDescriptor.adoptFd(nativeBpfFdGet(path, flag, this.mKeySize, this.mValueSize));
        } else {
            this.mMapFd = cachedBpfFdGet(this.mKey, this.mKeySize, this.mValueSize);
            this.mIsCachedFd = true;
        }
    }

    private static ParcelFileDescriptor cachedBpfFdGet(Pair<String, Integer> key, int keySize, int valueSize) throws ErrnoException, NullPointerException {
        BpfMapFileDescriptor fd = sFdCache.get(key);
        if (fd != null) {
            fd.mNum.incrementAndGet();
            return fd.mMapFd;
        }
        synchronized (BpfMap.class) {
            BpfMapFileDescriptor fd2 = sFdCache.get(key);
            if (fd2 != null) {
                fd2.mNum.incrementAndGet();
                return fd2.mMapFd;
            }
            ParcelFileDescriptor bpfFd = ParcelFileDescriptor.adoptFd(nativeBpfFdGet((String) key.first, ((Integer) key.second).intValue(), keySize, valueSize));
            sFdCache.put(key, new BpfMapFileDescriptor(bpfFd));
            return bpfFd;
        }
    }

    @Override // com.oplus.obpf.IBpfMap
    public void updateEntry(K key, V value) throws ErrnoException {
        nativeWriteToMapEntry(this.mMapFd.getFd(), key.writeToBytes(), value.writeToBytes(), 0);
    }

    @Override // com.oplus.obpf.IBpfMap
    public void insertEntry(K key, V value) throws ErrnoException, IllegalStateException {
        try {
            nativeWriteToMapEntry(this.mMapFd.getFd(), key.writeToBytes(), value.writeToBytes(), 1);
        } catch (ErrnoException e) {
            if (e.errno == OsConstants.EEXIST) {
                throw new IllegalStateException(key + " already exists");
            }
            throw e;
        }
    }

    @Override // com.oplus.obpf.IBpfMap
    public void replaceEntry(K key, V value) throws ErrnoException, NoSuchElementException {
        try {
            nativeWriteToMapEntry(this.mMapFd.getFd(), key.writeToBytes(), value.writeToBytes(), 2);
        } catch (ErrnoException e) {
            if (e.errno == OsConstants.ENOENT) {
                throw new NoSuchElementException(key + " not found");
            }
            throw e;
        }
    }

    @Override // com.oplus.obpf.IBpfMap
    public void releaseBpfMap() {
        synchronized (BpfMap.class) {
            if (this.mIsCachedFd) {
                this.mIsCachedFd = false;
                BpfMapFileDescriptor fd = sFdCache.get(this.mKey);
                if (fd != null) {
                    int fdCacheNum = fd.mNum.decrementAndGet();
                    if (fdCacheNum <= 0) {
                        sFdCache.remove(this.mKey);
                    }
                }
            }
        }
    }

    protected void finalize() throws Throwable {
        try {
            releaseBpfMap();
        } finally {
            super.finalize();
        }
    }

    @Override // com.oplus.obpf.IBpfMap
    public boolean insertOrReplaceEntry(K key, V value) throws ErrnoException {
        try {
            nativeWriteToMapEntry(this.mMapFd.getFd(), key.writeToBytes(), value.writeToBytes(), 1);
            return true;
        } catch (ErrnoException e) {
            if (e.errno != OsConstants.EEXIST) {
                throw e;
            }
            try {
                nativeWriteToMapEntry(this.mMapFd.getFd(), key.writeToBytes(), value.writeToBytes(), 2);
                return false;
            } catch (ErrnoException e2) {
                if (e2.errno == OsConstants.ENOENT) {
                    return false;
                }
                throw e2;
            }
        }
    }

    @Override // com.oplus.obpf.IBpfMap
    public boolean deleteEntry(K key) throws ErrnoException {
        return nativeDeleteMapEntry(this.mMapFd.getFd(), key.writeToBytes());
    }

    @Override // com.oplus.obpf.IBpfMap
    public boolean isEmpty() throws ErrnoException {
        return getFirstKey() == null;
    }

    private K getNextKeyInternal(K key) throws ErrnoException {
        byte[] rawKey;
        if (key == null) {
            rawKey = getNextRawKey(null);
        } else {
            byte[] rawKey2 = key.writeToBytes();
            rawKey = getNextRawKey(rawKey2);
        }
        if (rawKey == null) {
            return null;
        }
        ByteBuffer buffer = ByteBuffer.wrap(rawKey);
        buffer.order(ByteOrder.nativeOrder());
        return (K) Struct.parse(this.mKeyClass, buffer);
    }

    @Override // com.oplus.obpf.IBpfMap
    public K getNextKey(K key) throws ErrnoException {
        Objects.requireNonNull(key);
        return getNextKeyInternal(key);
    }

    private byte[] getNextRawKey(byte[] key) throws ErrnoException {
        byte[] nextKey = new byte[this.mKeySize];
        if (nativeGetNextMapKey(this.mMapFd.getFd(), key, nextKey)) {
            return nextKey;
        }
        return null;
    }

    @Override // com.oplus.obpf.IBpfMap
    public K getFirstKey() throws ErrnoException {
        return getNextKeyInternal(null);
    }

    @Override // com.oplus.obpf.IBpfMap
    public boolean containsKey(K key) throws ErrnoException {
        Objects.requireNonNull(key);
        byte[] rawValue = getRawValue(key.writeToBytes());
        return rawValue != null;
    }

    @Override // com.oplus.obpf.IBpfMap
    public V getValue(K key) throws ErrnoException {
        Objects.requireNonNull(key);
        byte[] rawValue = getRawValue(key.writeToBytes());
        if (rawValue == null) {
            return null;
        }
        ByteBuffer buffer = ByteBuffer.wrap(rawValue);
        buffer.order(ByteOrder.nativeOrder());
        return (V) Struct.parse(this.mValueClass, buffer);
    }

    private byte[] getRawValue(byte[] key) throws ErrnoException {
        byte[] value = new byte[this.mValueSize];
        if (nativeFindMapEntry(this.mMapFd.getFd(), key, value)) {
            return value;
        }
        return null;
    }

    @Override // com.oplus.obpf.IBpfMap
    public void forEach(IBpfMap.ThrowingBiConsumer<K, V> action) throws ErrnoException {
        K nextKey = getFirstKey();
        while (nextKey != null) {
            K curKey = nextKey;
            V value = getValue(curKey);
            nextKey = getNextKey(curKey);
            action.accept(curKey, value);
        }
    }

    @Override // com.oplus.obpf.IBpfMap, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // com.oplus.obpf.IBpfMap
    public void clear() throws ErrnoException {
        K firstKey = getFirstKey();
        while (firstKey != null) {
            deleteEntry(firstKey);
            firstKey = getFirstKey();
        }
    }
}
