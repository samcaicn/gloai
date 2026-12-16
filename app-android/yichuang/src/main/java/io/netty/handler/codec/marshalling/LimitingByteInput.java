package io.netty.handler.codec.marshalling;

import java.io.IOException;
import org.jboss.marshalling.ByteInput;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class LimitingByteInput implements ByteInput {
    private static final TooBigObjectException EXCEPTION = new TooBigObjectException();
    private final ByteInput input;
    private final long limit;
    private long read;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class TooBigObjectException extends IOException {
        private static final long serialVersionUID = 1;
    }

    public LimitingByteInput(ByteInput byteInput, long j2) {
        if (j2 <= 0) {
            throw new IllegalArgumentException("The limit MUST be > 0");
        }
        this.input = byteInput;
        this.limit = j2;
    }

    private int readable(int i2) {
        return (int) Math.min(i2, this.limit - this.read);
    }

    public int available() {
        return readable(this.input.available());
    }

    public void close() {
    }

    public int read() {
        if (readable(1) <= 0) {
            throw EXCEPTION;
        }
        int read = this.input.read();
        this.read++;
        return read;
    }

    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i2, int i3) {
        int readable = readable(i3);
        if (readable <= 0) {
            throw EXCEPTION;
        }
        int read = this.input.read(bArr, i2, readable);
        this.read += read;
        return read;
    }

    public long skip(long j2) {
        int readable = readable((int) j2);
        if (readable <= 0) {
            throw EXCEPTION;
        }
        long skip = this.input.skip(readable);
        this.read += skip;
        return skip;
    }
}
