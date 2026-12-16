package io.netty.channel.unix;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class IovArray implements ChannelOutboundBuffer.MessageProcessor {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ADDRESS_SIZE;
    private static final int CAPACITY;
    private static final int IOV_SIZE;
    private int count;
    private long maxBytes = Limits.SSIZE_MAX;
    private final ByteBuffer memory;
    private final long memoryAddress;
    private long size;

    static {
        int addressSize = Buffer.addressSize();
        ADDRESS_SIZE = addressSize;
        int i2 = addressSize * 2;
        IOV_SIZE = i2;
        CAPACITY = Limits.IOV_MAX * i2;
    }

    public IovArray() {
        ByteBuffer allocateDirectWithNativeOrder = Buffer.allocateDirectWithNativeOrder(CAPACITY);
        this.memory = allocateDirectWithNativeOrder;
        this.memoryAddress = Buffer.memoryAddress(allocateDirectWithNativeOrder);
    }

    private static int idx(int i2) {
        return IOV_SIZE * i2;
    }

    public boolean add(ByteBuf byteBuf) {
        if (this.count == Limits.IOV_MAX) {
            return false;
        }
        if (byteBuf.nioBufferCount() == 1) {
            int readableBytes = byteBuf.readableBytes();
            if (readableBytes == 0) {
                return true;
            }
            if (byteBuf.hasMemoryAddress()) {
                return add(byteBuf.memoryAddress(), byteBuf.readerIndex(), readableBytes);
            }
            ByteBuffer internalNioBuffer = byteBuf.internalNioBuffer(byteBuf.readerIndex(), readableBytes);
            return add(Buffer.memoryAddress(internalNioBuffer), internalNioBuffer.position(), readableBytes);
        }
        for (ByteBuffer byteBuffer : byteBuf.nioBuffers()) {
            int remaining = byteBuffer.remaining();
            if (remaining != 0 && (!add(Buffer.memoryAddress(byteBuffer), byteBuffer.position(), remaining) || this.count == Limits.IOV_MAX)) {
                return false;
            }
        }
        return true;
    }

    public void clear() {
        this.count = 0;
        this.size = 0L;
    }

    public int count() {
        return this.count;
    }

    public void maxBytes(long j2) {
        this.maxBytes = Math.min(Limits.SSIZE_MAX, ObjectUtil.checkPositive(j2, "maxBytes"));
    }

    public long memoryAddress(int i2) {
        return this.memoryAddress + idx(i2);
    }

    @Override // io.netty.channel.ChannelOutboundBuffer.MessageProcessor
    public boolean processMessage(Object obj) {
        return (obj instanceof ByteBuf) && add((ByteBuf) obj);
    }

    public void release() {
        Buffer.free(this.memory);
    }

    public long size() {
        return this.size;
    }

    public long maxBytes() {
        return this.maxBytes;
    }

    private boolean add(long j2, int i2, int i3) {
        long j3 = i3;
        if (this.maxBytes - j3 < this.size && this.count > 0) {
            return false;
        }
        int idx = idx(this.count);
        int i4 = ADDRESS_SIZE;
        int i5 = idx + i4;
        this.size += j3;
        this.count++;
        if (i4 == 8) {
            if (PlatformDependent.hasUnsafe()) {
                PlatformDependent.putLong(idx + this.memoryAddress, j2 + i2);
                PlatformDependent.putLong(i5 + this.memoryAddress, j3);
            } else {
                this.memory.putLong(idx, j2 + i2);
                this.memory.putLong(i5, j3);
            }
        } else if (PlatformDependent.hasUnsafe()) {
            PlatformDependent.putInt(idx + this.memoryAddress, ((int) j2) + i2);
            PlatformDependent.putInt(i5 + this.memoryAddress, i3);
        } else {
            this.memory.putInt(idx, ((int) j2) + i2);
            this.memory.putInt(i5, i3);
        }
        return true;
    }
}
