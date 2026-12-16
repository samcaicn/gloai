package android.net.connectivity.com.android.net.module.util;

import android.net.connectivity.com.android.net.module.util.Struct;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class BpfMap<K extends Struct, V extends Struct> implements IBpfMap<K, V> {
    private static final int BPF_ANY = 0;
    private static final int BPF_EXIST = 2;
    private static final int BPF_F_NO_PREALLOC = 1;
    public static final int BPF_F_RDONLY = 8;
    public static final int BPF_F_RDWR = 0;
    public static final int BPF_F_RDWR_EXCLUSIVE = 24;
    public static final int BPF_F_WRONLY = 16;
    public static final int BPF_MAP_TYPE_HASH = 1;
    private static final int BPF_NOEXIST = 1;
    private static ConcurrentHashMap<Pair<String, Integer>, ParcelFileDescriptor> sFdCache;
    private final Class<K> mKeyClass;
    private final int mKeySize;
    private final ParcelFileDescriptor mMapFd;
    private final Class<V> mValueClass;
    private final int mValueSize;

    private static native int nativeBpfFdGet(String str, int i, int i2, int i3) throws ErrnoException, NullPointerException;

    private native boolean nativeDeleteMapEntry(int i, byte[] bArr) throws ErrnoException;

    private native boolean nativeFindMapEntry(int i, byte[] bArr, byte[] bArr2) throws ErrnoException;

    private native boolean nativeGetNextMapKey(int i, byte[] bArr, byte[] bArr2) throws ErrnoException;

    private static native void nativeSynchronizeKernelRCU() throws ErrnoException;

    private native void nativeWriteToMapEntry(int i, byte[] bArr, byte[] bArr2, int i2) throws ErrnoException;

    static {
        System.loadLibrary(JniUtil.getJniLibraryName(BpfMap.class.getPackage()));
        sFdCache = new ConcurrentHashMap<>();
    }

    private static ParcelFileDescriptor checkModeExclusivity(ParcelFileDescriptor fd, int mode) throws ErrnoException {
        if (mode == 24) {
            throw new ErrnoException("cachedBpfFdGet", OsConstants.EBUSY);
        }
        return fd;
    }

    private static ParcelFileDescriptor cachedBpfFdGet(String path, int mode, int keySize, int valueSize) throws ErrnoException, NullPointerException {
        int keySize2 = keySize & 1023;
        int valueSize2 = valueSize & 65535;
        Pair<String, Integer> key = Pair.create(path, Integer.valueOf(((mode << 26) ^ (keySize2 << 16)) ^ valueSize2));
        ParcelFileDescriptor fd = sFdCache.get(key);
        if (fd != null) {
            return checkModeExclusivity(fd, mode);
        }
        synchronized (BpfMap.class) {
            ParcelFileDescriptor fd2 = sFdCache.get(key);
            if (fd2 != null) {
                return checkModeExclusivity(fd2, mode);
            }
            ParcelFileDescriptor fd3 = ParcelFileDescriptor.adoptFd(nativeBpfFdGet(path, mode, keySize2, valueSize2));
            sFdCache.put(key, fd3);
            return fd3;
        }
    }

    public BpfMap(String path, int flag, Class<K> key, Class<V> value) throws ErrnoException, NullPointerException {
        this.mKeyClass = key;
        this.mValueClass = value;
        this.mKeySize = Struct.getSize(key);
        this.mValueSize = Struct.getSize(value);
        this.mMapFd = cachedBpfFdGet(path, flag, this.mKeySize, this.mValueSize);
    }

    public BpfMap(String path, Class<K> key, Class<V> value) throws ErrnoException, NullPointerException {
        this(path, 0, key, value);
    }

    @Override // android.net.connectivity.com.android.net.module.util.IBpfMap
    public void updateEntry(K key, V value) throws ErrnoException {
        nativeWriteToMapEntry(this.mMapFd.getFd(), key.writeToBytes(), value.writeToBytes(), 0);
    }

    @Override // android.net.connectivity.com.android.net.module.util.IBpfMap
    public void insertEntry(K key, V value) throws ErrnoException, IllegalStateException {
        try {
            nativeWriteToMapEntry(this.mMapFd.getFd(), key.writeToBytes(), value.writeToBytes(), 1);
        } catch (ErrnoException e) {
            if (e.errno != OsConstants.EEXIST) {
                throw e;
            }
            throw new IllegalStateException(key + " already exists");
        }
    }

    @Override // android.net.connectivity.com.android.net.module.util.IBpfMap
    public void replaceEntry(K key, V value) throws ErrnoException, NoSuchElementException {
        try {
            nativeWriteToMapEntry(this.mMapFd.getFd(), key.writeToBytes(), value.writeToBytes(), 2);
        } catch (ErrnoException e) {
            if (e.errno != OsConstants.ENOENT) {
                throw e;
            }
            throw new NoSuchElementException(key + " not found");
        }
    }

    @Override // android.net.connectivity.com.android.net.module.util.IBpfMap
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

    @Override // android.net.connectivity.com.android.net.module.util.IBpfMap
    public boolean deleteEntry(K key) throws ErrnoException {
        return nativeDeleteMapEntry(this.mMapFd.getFd(), key.writeToBytes());
    }

    private K getNextKeyInternal(K key) throws ErrnoException {
        byte[] rawKey = new byte[this.mKeySize];
        if (!nativeGetNextMapKey(this.mMapFd.getFd(), key == null ? null : key.writeToBytes(), rawKey)) {
            return null;
        }
        ByteBuffer buffer = ByteBuffer.wrap(rawKey);
        buffer.order(ByteOrder.nativeOrder());
        return (K) Struct.parse(this.mKeyClass, buffer);
    }

    @Override // android.net.connectivity.com.android.net.module.util.IBpfMap
    public K getNextKey(K key) throws ErrnoException {
        Objects.requireNonNull(key);
        return getNextKeyInternal(key);
    }

    @Override // android.net.connectivity.com.android.net.module.util.IBpfMap
    public K getFirstKey() throws ErrnoException {
        return getNextKeyInternal(null);
    }

    @Override // android.net.connectivity.com.android.net.module.util.IBpfMap
    public boolean containsKey(K key) throws ErrnoException {
        Objects.requireNonNull(key);
        byte[] rawValue = new byte[this.mValueSize];
        return nativeFindMapEntry(this.mMapFd.getFd(), key.writeToBytes(), rawValue);
    }

    @Override // android.net.connectivity.com.android.net.module.util.IBpfMap
    public V getValue(K key) throws ErrnoException {
        Objects.requireNonNull(key);
        byte[] rawValue = new byte[this.mValueSize];
        if (!nativeFindMapEntry(this.mMapFd.getFd(), key.writeToBytes(), rawValue)) {
            return null;
        }
        ByteBuffer buffer = ByteBuffer.wrap(rawValue);
        buffer.order(ByteOrder.nativeOrder());
        return (V) Struct.parse(this.mValueClass, buffer);
    }

    public static void synchronizeKernelRCU() throws ErrnoException {
        nativeSynchronizeKernelRCU();
    }
}
