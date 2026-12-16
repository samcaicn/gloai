package com.android.i18n.timezone.internal;

import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ByteBufferIterator extends BufferIterator {
    private final ByteBuffer buffer;

    public ByteBufferIterator(ByteBuffer buffer) {
        this.buffer = buffer;
    }

    @Override // com.android.i18n.timezone.internal.BufferIterator
    public void seek(int offset) {
        this.buffer.position(offset);
    }

    @Override // com.android.i18n.timezone.internal.BufferIterator
    public void skip(int byteCount) {
        this.buffer.position(this.buffer.position() + byteCount);
    }

    @Override // com.android.i18n.timezone.internal.BufferIterator
    public int pos() {
        return this.buffer.position();
    }

    @Override // com.android.i18n.timezone.internal.BufferIterator
    public void readByteArray(byte[] bytes, int arrayOffset, int byteCount) {
        this.buffer.get(bytes, arrayOffset, byteCount);
    }

    @Override // com.android.i18n.timezone.internal.BufferIterator
    public byte readByte() {
        return this.buffer.get();
    }

    @Override // com.android.i18n.timezone.internal.BufferIterator
    public int readInt() {
        int value = this.buffer.asIntBuffer().get();
        skip(4);
        return value;
    }

    @Override // com.android.i18n.timezone.internal.BufferIterator
    public void readIntArray(int[] ints, int arrayOffset, int intCount) {
        this.buffer.asIntBuffer().get(ints, arrayOffset, intCount);
        skip(intCount * 4);
    }

    @Override // com.android.i18n.timezone.internal.BufferIterator
    public void readLongArray(long[] longs, int arrayOffset, int longCount) {
        this.buffer.asLongBuffer().get(longs, arrayOffset, longCount);
        skip(longCount * 8);
    }

    @Override // com.android.i18n.timezone.internal.BufferIterator
    public short readShort() {
        short value = this.buffer.asShortBuffer().get();
        skip(2);
        return value;
    }
}
