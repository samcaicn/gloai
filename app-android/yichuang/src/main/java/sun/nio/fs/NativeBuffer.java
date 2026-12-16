package sun.nio.fs;

import sun.misc.Cleaner;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class NativeBuffer {
    private static final Unsafe unsafe = Unsafe.getUnsafe();
    private final long address;
    private final Cleaner cleaner;
    private Object owner;
    private final int size;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static class Deallocator implements Runnable {
        private final long address;

        Deallocator(long address) {
            this.address = address;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeBuffer.unsafe.freeMemory(this.address);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public NativeBuffer(int size) {
        this.address = unsafe.allocateMemory(size);
        this.size = size;
        this.cleaner = Cleaner.create(this, new Deallocator(this.address));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void release() {
        NativeBuffers.releaseNativeBuffer(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long address() {
        return this.address;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int size() {
        return this.size;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Cleaner cleaner() {
        return this.cleaner;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOwner(Object owner) {
        this.owner = owner;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object owner() {
        return this.owner;
    }
}
