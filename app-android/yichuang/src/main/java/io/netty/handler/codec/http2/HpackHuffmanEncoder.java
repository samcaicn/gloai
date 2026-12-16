package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class HpackHuffmanEncoder {
    private final int[] codes;
    private final EncodeProcessor encodeProcessor;
    private final EncodedLengthProcessor encodedLengthProcessor;
    private final byte[] lengths;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class EncodeProcessor implements ByteProcessor {
        private long current;

        /* renamed from: n, reason: collision with root package name */
        private int f74n;
        public ByteBuf out;

        private EncodeProcessor() {
        }

        public void end() {
            try {
                int i2 = this.f74n;
                if (i2 > 0) {
                    long j2 = this.current << (8 - i2);
                    this.current = j2;
                    long j3 = j2 | (255 >>> i2);
                    this.current = j3;
                    this.out.writeByte((int) j3);
                }
            } finally {
                this.out = null;
                this.current = 0L;
                this.f74n = 0;
            }
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b) {
            byte b2 = HpackHuffmanEncoder.this.lengths[b & 255];
            long j2 = this.current << b2;
            this.current = j2;
            this.current = j2 | HpackHuffmanEncoder.this.codes[r6];
            this.f74n += b2;
            while (true) {
                int i2 = this.f74n;
                if (i2 < 8) {
                    return true;
                }
                int i3 = i2 - 8;
                this.f74n = i3;
                this.out.writeByte((int) (this.current >> i3));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class EncodedLengthProcessor implements ByteProcessor {
        private long len;

        private EncodedLengthProcessor() {
        }

        public int length() {
            return (int) ((this.len + 7) >> 3);
        }

        @Override // io.netty.util.ByteProcessor
        public boolean process(byte b) {
            this.len += HpackHuffmanEncoder.this.lengths[b & 255];
            return true;
        }

        public void reset() {
            this.len = 0L;
        }
    }

    public HpackHuffmanEncoder() {
        this(HpackUtil.HUFFMAN_CODES, HpackUtil.HUFFMAN_CODE_LENGTHS);
    }

    private void encodeSlowPath(ByteBuf byteBuf, CharSequence charSequence) {
        long j2 = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < charSequence.length(); i3++) {
            int charAt = charSequence.charAt(i3) & 255;
            int i4 = this.codes[charAt];
            byte b = this.lengths[charAt];
            j2 = (j2 << b) | i4;
            i2 += b;
            while (i2 >= 8) {
                i2 -= 8;
                byteBuf.writeByte((int) (j2 >> i2));
            }
        }
        if (i2 > 0) {
            byteBuf.writeByte((int) ((255 >>> i2) | (j2 << (8 - i2))));
        }
    }

    private int getEncodedLengthSlowPath(CharSequence charSequence) {
        long j2 = 0;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            j2 += this.lengths[charSequence.charAt(i2) & 255];
        }
        return (int) ((j2 + 7) >> 3);
    }

    public void encode(ByteBuf byteBuf, CharSequence charSequence) {
        ObjectUtil.checkNotNull(byteBuf, "out");
        if (charSequence instanceof AsciiString) {
            AsciiString asciiString = (AsciiString) charSequence;
            try {
                try {
                    EncodeProcessor encodeProcessor = this.encodeProcessor;
                    encodeProcessor.out = byteBuf;
                    asciiString.forEachByte(encodeProcessor);
                } catch (Exception e) {
                    PlatformDependent.throwException(e);
                }
                return;
            } finally {
                this.encodeProcessor.end();
            }
        }
        encodeSlowPath(byteBuf, charSequence);
    }

    public int getEncodedLength(CharSequence charSequence) {
        if (charSequence instanceof AsciiString) {
            AsciiString asciiString = (AsciiString) charSequence;
            try {
                this.encodedLengthProcessor.reset();
                asciiString.forEachByte(this.encodedLengthProcessor);
                return this.encodedLengthProcessor.length();
            } catch (Exception e) {
                PlatformDependent.throwException(e);
                return -1;
            }
        }
        return getEncodedLengthSlowPath(charSequence);
    }

    private HpackHuffmanEncoder(int[] iArr, byte[] bArr) {
        this.encodedLengthProcessor = new EncodedLengthProcessor();
        this.encodeProcessor = new EncodeProcessor();
        this.codes = iArr;
        this.lengths = bArr;
    }
}
