package sun.nio.fs;

import sun.misc.Unsafe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class NativeBuffers {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int TEMP_BUF_POOL_SIZE = 3;
    private static final Unsafe unsafe = Unsafe.getUnsafe();
    private static ThreadLocal<NativeBuffer[]> threadLocal = new ThreadLocal<>();

    private NativeBuffers() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static NativeBuffer allocNativeBuffer(int size) {
        if (size < 2048) {
            size = 2048;
        }
        return new NativeBuffer(size);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static NativeBuffer getNativeBufferFromCache(int size) {
        NativeBuffer[] buffers = threadLocal.get();
        if (buffers != null) {
            for (int i = 0; i < 3; i++) {
                NativeBuffer buffer = buffers[i];
                if (buffer != null && buffer.size() >= size) {
                    buffers[i] = null;
                    return buffer;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static NativeBuffer getNativeBuffer(int size) {
        NativeBuffer buffer = getNativeBufferFromCache(size);
        if (buffer != null) {
            buffer.setOwner(null);
            return buffer;
        }
        return allocNativeBuffer(size);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void releaseNativeBuffer(NativeBuffer buffer) {
        NativeBuffer[] buffers = threadLocal.get();
        if (buffers == null) {
            NativeBuffer[] buffers2 = new NativeBuffer[3];
            buffers2[0] = buffer;
            threadLocal.set(buffers2);
            return;
        }
        for (int i = 0; i < 3; i++) {
            if (buffers[i] == null) {
                buffers[i] = buffer;
                return;
            }
        }
        for (int i2 = 0; i2 < 3; i2++) {
            NativeBuffer existing = buffers[i2];
            if (existing.size() < buffer.size()) {
                existing.cleaner().clean();
                buffers[i2] = buffer;
                return;
            }
        }
        buffer.cleaner().clean();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void copyCStringToNativeBuffer(byte[] cstr, NativeBuffer buffer) {
        long len = cstr.length;
        for (int i = 0; i < len; i++) {
            unsafe.putByte(buffer.address() + i, cstr[i]);
        }
        unsafe.putByte(buffer.address() + len, (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static NativeBuffer asNativeBuffer(byte[] cstr) {
        NativeBuffer buffer = getNativeBuffer(cstr.length + 1);
        copyCStringToNativeBuffer(cstr, buffer);
        return buffer;
    }
}
