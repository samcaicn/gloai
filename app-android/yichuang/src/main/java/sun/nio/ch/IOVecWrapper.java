package sun.nio.ch;

import java.nio.ByteBuffer;
import sun.misc.Cleaner;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class IOVecWrapper {
    private static final int BASE_OFFSET = 0;
    final long address;
    private final ByteBuffer[] buf;
    private final int[] position;
    private final int[] remaining;
    private final ByteBuffer[] shadow;
    private final int size;
    private final AllocatedNativeObject vecArray;
    private static final ThreadLocal<IOVecWrapper> cached = new ThreadLocal<>();
    static int addressSize = Util.unsafe().addressSize();
    private static final int LEN_OFFSET = addressSize;
    private static final int SIZE_IOVEC = (short) (addressSize * 2);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static class Deallocator implements Runnable {
        private final AllocatedNativeObject obj;

        Deallocator(AllocatedNativeObject obj) {
            this.obj = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.obj.free();
        }
    }

    private IOVecWrapper(int size) {
        this.size = size;
        this.buf = new ByteBuffer[size];
        this.position = new int[size];
        this.remaining = new int[size];
        this.shadow = new ByteBuffer[size];
        this.vecArray = new AllocatedNativeObject(SIZE_IOVEC * size, false);
        this.address = this.vecArray.address();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IOVecWrapper get(int size) {
        IOVecWrapper wrapper = cached.get();
        if (wrapper != null && wrapper.size < size) {
            wrapper.vecArray.free();
            wrapper = null;
        }
        if (wrapper == null) {
            IOVecWrapper wrapper2 = new IOVecWrapper(size);
            Cleaner.create(wrapper2, new Deallocator(wrapper2.vecArray));
            cached.set(wrapper2);
            return wrapper2;
        }
        return wrapper;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBuffer(int i, ByteBuffer buf, int pos, int rem) {
        this.buf[i] = buf;
        this.position[i] = pos;
        this.remaining[i] = rem;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setShadow(int i, ByteBuffer buf) {
        this.shadow[i] = buf;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteBuffer getBuffer(int i) {
        return this.buf[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getPosition(int i) {
        return this.position[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getRemaining(int i) {
        return this.remaining[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ByteBuffer getShadow(int i) {
        return this.shadow[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void clearRefs(int i) {
        this.buf[i] = null;
        this.shadow[i] = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void putBase(int i, long base) {
        int offset = (SIZE_IOVEC * i) + 0;
        if (addressSize == 4) {
            this.vecArray.putInt(offset, (int) base);
        } else {
            this.vecArray.putLong(offset, base);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void putLen(int i, long len) {
        int offset = (SIZE_IOVEC * i) + LEN_OFFSET;
        if (addressSize == 4) {
            this.vecArray.putInt(offset, (int) len);
        } else {
            this.vecArray.putLong(offset, len);
        }
    }
}
