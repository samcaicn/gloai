package io.netty.channel.kqueue;

import io.netty.channel.unix.Buffer;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class KQueueEventArray {
    private int capacity;
    private ByteBuffer memory;
    private long memoryAddress;
    private int size;
    private static final int KQUEUE_EVENT_SIZE = Native.sizeofKEvent();
    private static final int KQUEUE_IDENT_OFFSET = Native.offsetofKEventIdent();
    private static final int KQUEUE_FILTER_OFFSET = Native.offsetofKEventFilter();
    private static final int KQUEUE_FFLAGS_OFFSET = Native.offsetofKEventFFlags();
    private static final int KQUEUE_FLAGS_OFFSET = Native.offsetofKEventFlags();
    private static final int KQUEUE_DATA_OFFSET = Native.offsetofKeventData();

    public KQueueEventArray(int i2) {
        if (i2 >= 1) {
            ByteBuffer allocateDirectWithNativeOrder = Buffer.allocateDirectWithNativeOrder(calculateBufferCapacity(i2));
            this.memory = allocateDirectWithNativeOrder;
            this.memoryAddress = Buffer.memoryAddress(allocateDirectWithNativeOrder);
            this.capacity = i2;
            return;
        }
        throw new IllegalArgumentException("capacity must be >= 1 but was " + i2);
    }

    private static int calculateBufferCapacity(int i2) {
        return i2 * KQUEUE_EVENT_SIZE;
    }

    public static native void deleteGlobalRefs(long j2, long j3);

    private static native void evSet(long j2, AbstractKQueueChannel abstractKQueueChannel, int i2, short s2, short s3, int i3);

    private static native AbstractKQueueChannel getChannel(long j2);

    private static int getKEventOffset(int i2) {
        return i2 * KQUEUE_EVENT_SIZE;
    }

    private long getKEventOffsetAddress(int i2) {
        return getKEventOffset(i2) + this.memoryAddress;
    }

    private short getShort(int i2, int i3) {
        if (PlatformDependent.hasUnsafe()) {
            return PlatformDependent.getShort(getKEventOffsetAddress(i2) + i3);
        }
        return this.memory.getShort(getKEventOffset(i2) + i3);
    }

    private void reallocIfNeeded() {
        if (this.size == this.capacity) {
            realloc(true);
        }
    }

    public int capacity() {
        return this.capacity;
    }

    public AbstractKQueueChannel channel(int i2) {
        return getChannel(getKEventOffsetAddress(i2));
    }

    public void clear() {
        this.size = 0;
    }

    public long data(int i2) {
        if (PlatformDependent.hasUnsafe()) {
            return PlatformDependent.getLong(getKEventOffsetAddress(i2) + KQUEUE_DATA_OFFSET);
        }
        return this.memory.getLong(getKEventOffset(i2) + KQUEUE_DATA_OFFSET);
    }

    public void evSet(AbstractKQueueChannel abstractKQueueChannel, short s2, short s3, int i2) {
        reallocIfNeeded();
        this.size = this.size + 1;
        evSet(getKEventOffset(r0) + this.memoryAddress, abstractKQueueChannel, abstractKQueueChannel.socket.intValue(), s2, s3, i2);
    }

    public int fd(int i2) {
        if (PlatformDependent.hasUnsafe()) {
            return PlatformDependent.getInt(getKEventOffsetAddress(i2) + KQUEUE_IDENT_OFFSET);
        }
        return this.memory.getInt(getKEventOffset(i2) + KQUEUE_IDENT_OFFSET);
    }

    public short fflags(int i2) {
        return getShort(i2, KQUEUE_FFLAGS_OFFSET);
    }

    public short filter(int i2) {
        return getShort(i2, KQUEUE_FILTER_OFFSET);
    }

    public short flags(int i2) {
        return getShort(i2, KQUEUE_FLAGS_OFFSET);
    }

    public void free() {
        Buffer.free(this.memory);
        this.capacity = 0;
        this.size = 0;
        this.memoryAddress = 0;
    }

    public long memoryAddress() {
        return this.memoryAddress;
    }

    public void realloc(boolean z) {
        int i2 = this.capacity;
        int i3 = i2 <= 65536 ? i2 << 1 : (i2 + i2) >> 1;
        try {
            ByteBuffer allocateDirectWithNativeOrder = Buffer.allocateDirectWithNativeOrder(calculateBufferCapacity(i3));
            this.memory.position(0).limit(this.size);
            allocateDirectWithNativeOrder.put(this.memory);
            allocateDirectWithNativeOrder.position(0);
            Buffer.free(this.memory);
            this.memory = allocateDirectWithNativeOrder;
            this.memoryAddress = Buffer.memoryAddress(allocateDirectWithNativeOrder);
        } catch (OutOfMemoryError e) {
            if (z) {
                OutOfMemoryError outOfMemoryError = new OutOfMemoryError("unable to allocate " + i3 + " new bytes! Existing capacity is: " + this.capacity);
                outOfMemoryError.initCause(e);
                throw outOfMemoryError;
            }
        }
    }

    public int size() {
        return this.size;
    }
}
