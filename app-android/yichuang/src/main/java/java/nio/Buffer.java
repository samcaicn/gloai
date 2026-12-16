package java.nio;

import jdk.internal.misc.Unsafe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class Buffer {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int SPLITERATOR_CHARACTERISTICS = 16464;
    static final Unsafe UNSAFE = Unsafe.getUnsafe();
    final int _elementSizeShift;
    long address;
    private int capacity;
    private int limit;
    private int mark;
    int position = 0;

    public abstract Object array();

    public abstract int arrayOffset();

    abstract Object base();

    public abstract Buffer duplicate();

    public abstract boolean hasArray();

    public abstract boolean isDirect();

    public abstract boolean isReadOnly();

    public abstract Buffer slice();

    public abstract Buffer slice(int i, int i2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public Buffer(int mark, int pos, int lim, int cap, int elementSizeShift) {
        this.mark = -1;
        if (cap < 0) {
            throw createCapacityException(cap);
        }
        this.capacity = cap;
        limit(lim);
        position(pos);
        if (mark >= 0) {
            if (mark > pos) {
                throw new IllegalArgumentException("mark > position: (" + mark + " > " + pos + ")");
            }
            this.mark = mark;
        }
        this._elementSizeShift = elementSizeShift;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IllegalArgumentException createSameBufferException() {
        return new IllegalArgumentException("The source buffer is this buffer");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IllegalArgumentException createCapacityException(int capacity) {
        return new IllegalArgumentException("capacity < 0: (" + capacity + " < 0)");
    }

    public final int capacity() {
        return this.capacity;
    }

    public final int position() {
        return this.position;
    }

    public Buffer position(int newPosition) {
        if ((newPosition > this.limit) | (newPosition < 0)) {
            throw createPositionException(newPosition);
        }
        if (this.mark > newPosition) {
            this.mark = -1;
        }
        this.position = newPosition;
        return this;
    }

    private IllegalArgumentException createPositionException(int newPosition) {
        String msg;
        if (newPosition > this.limit) {
            msg = "newPosition > limit: (" + newPosition + " > " + this.limit + ")";
        } else {
            msg = "newPosition < 0: (" + newPosition + " < 0)";
        }
        return new IllegalArgumentException(msg);
    }

    public final int limit() {
        return this.limit;
    }

    public Buffer limit(int newLimit) {
        if ((newLimit > this.capacity) | (newLimit < 0)) {
            throw createLimitException(newLimit);
        }
        this.limit = newLimit;
        if (this.position > newLimit) {
            this.position = newLimit;
        }
        if (this.mark > newLimit) {
            this.mark = -1;
        }
        return this;
    }

    private IllegalArgumentException createLimitException(int newLimit) {
        String msg;
        if (newLimit > this.capacity) {
            msg = "newLimit > capacity: (" + newLimit + " > " + this.capacity + ")";
        } else {
            msg = "newLimit < 0: (" + newLimit + " < 0)";
        }
        return new IllegalArgumentException(msg);
    }

    public Buffer mark() {
        this.mark = this.position;
        return this;
    }

    public Buffer reset() {
        int m = this.mark;
        if (m < 0) {
            throw new InvalidMarkException();
        }
        this.position = m;
        return this;
    }

    public Buffer clear() {
        this.position = 0;
        this.limit = this.capacity;
        this.mark = -1;
        return this;
    }

    public Buffer flip() {
        this.limit = this.position;
        this.position = 0;
        this.mark = -1;
        return this;
    }

    public Buffer rewind() {
        this.position = 0;
        this.mark = -1;
        return this;
    }

    public final int remaining() {
        int rem = this.limit - this.position;
        if (rem > 0) {
            return rem;
        }
        return 0;
    }

    public final boolean hasRemaining() {
        if (this.position < this.limit) {
            return true;
        }
        return $assertionsDisabled;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int nextGetIndex() {
        int p = this.position;
        if (p >= this.limit) {
            throw new BufferUnderflowException();
        }
        this.position = p + 1;
        return p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int nextGetIndex(int nb) {
        int p = this.position;
        if (this.limit - p < nb) {
            throw new BufferUnderflowException();
        }
        this.position = p + nb;
        return p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int nextPutIndex() {
        int p = this.position;
        if (p >= this.limit) {
            throw new BufferOverflowException();
        }
        this.position = p + 1;
        return p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int nextPutIndex(int nb) {
        int p = this.position;
        if (this.limit - p < nb) {
            throw new BufferOverflowException();
        }
        this.position = p + nb;
        return p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int checkIndex(int i) {
        if (i < 0 || i >= this.limit) {
            throw new IndexOutOfBoundsException("index=" + i + " out of bounds (limit=" + this.limit + ")");
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int checkIndex(int i, int nb) {
        if (i < 0 || nb > this.limit - i) {
            throw new IndexOutOfBoundsException("index=" + i + " out of bounds (limit=" + this.limit + ", nb=" + nb + ")");
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int markValue() {
        return this.mark;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void discardMark() {
        this.mark = -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void checkBounds(int off, int len, int size) {
        if ((off | len | (off + len) | (size - (off + len))) < 0) {
            throw new IndexOutOfBoundsException("off=" + off + ", len=" + len + " out of bounds (size=" + size + ")");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void checkScope() {
    }

    public int getElementSizeShift() {
        return this._elementSizeShift;
    }
}
