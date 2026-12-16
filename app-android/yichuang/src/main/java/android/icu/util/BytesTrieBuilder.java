package android.icu.util;

import android.icu.lang.UCharacterEnums;
import android.icu.text.Bidi;
import android.icu.util.StringTrieBuilder;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class BytesTrieBuilder extends StringTrieBuilder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private byte[] bytes;
    private int bytesLength;
    private final byte[] intBytes = new byte[5];

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static final class BytesAsCharSequence implements CharSequence {
        private int len;
        private byte[] s;

        public BytesAsCharSequence(byte[] sequence, int length) {
            this.s = sequence;
            this.len = length;
        }

        @Override // java.lang.CharSequence
        public char charAt(int i) {
            return (char) (this.s[i] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED);
        }

        @Override // java.lang.CharSequence
        public int length() {
            return this.len;
        }

        @Override // java.lang.CharSequence
        public CharSequence subSequence(int start, int end) {
            return null;
        }
    }

    public BytesTrieBuilder add(byte[] sequence, int length, int value) {
        addImpl(new BytesAsCharSequence(sequence, length), value);
        return this;
    }

    public BytesTrie build(StringTrieBuilder.Option buildOption) {
        buildBytes(buildOption);
        return new BytesTrie(this.bytes, this.bytes.length - this.bytesLength);
    }

    public ByteBuffer buildByteBuffer(StringTrieBuilder.Option buildOption) {
        buildBytes(buildOption);
        return ByteBuffer.wrap(this.bytes, this.bytes.length - this.bytesLength, this.bytesLength);
    }

    private void buildBytes(StringTrieBuilder.Option buildOption) {
        if (this.bytes == null) {
            this.bytes = new byte[1024];
        }
        buildImpl(buildOption);
    }

    public BytesTrieBuilder clear() {
        clearImpl();
        this.bytes = null;
        this.bytesLength = 0;
        return this;
    }

    @Override // android.icu.util.StringTrieBuilder
    @Deprecated
    protected boolean matchNodesCanHaveValues() {
        return false;
    }

    @Override // android.icu.util.StringTrieBuilder
    @Deprecated
    protected int getMaxBranchLinearSubNodeLength() {
        return 5;
    }

    @Override // android.icu.util.StringTrieBuilder
    @Deprecated
    protected int getMinLinearMatch() {
        return 16;
    }

    @Override // android.icu.util.StringTrieBuilder
    @Deprecated
    protected int getMaxLinearMatchLength() {
        return 16;
    }

    private void ensureCapacity(int length) {
        if (length > this.bytes.length) {
            int newCapacity = this.bytes.length;
            do {
                newCapacity *= 2;
            } while (newCapacity <= length);
            byte[] newBytes = new byte[newCapacity];
            System.arraycopy(this.bytes, this.bytes.length - this.bytesLength, newBytes, newBytes.length - this.bytesLength, this.bytesLength);
            this.bytes = newBytes;
        }
    }

    @Override // android.icu.util.StringTrieBuilder
    @Deprecated
    protected int write(int b) {
        int newLength = this.bytesLength + 1;
        ensureCapacity(newLength);
        this.bytesLength = newLength;
        this.bytes[this.bytes.length - this.bytesLength] = (byte) b;
        return this.bytesLength;
    }

    @Override // android.icu.util.StringTrieBuilder
    @Deprecated
    protected int write(int offset, int length) {
        int newLength = this.bytesLength + length;
        ensureCapacity(newLength);
        this.bytesLength = newLength;
        int bytesOffset = this.bytes.length - this.bytesLength;
        while (length > 0) {
            this.bytes[bytesOffset] = (byte) this.strings.charAt(offset);
            length--;
            bytesOffset++;
            offset++;
        }
        return this.bytesLength;
    }

    private int write(byte[] b, int length) {
        int newLength = this.bytesLength + length;
        ensureCapacity(newLength);
        this.bytesLength = newLength;
        System.arraycopy(b, 0, this.bytes, this.bytes.length - this.bytesLength, length);
        return this.bytesLength;
    }

    @Override // android.icu.util.StringTrieBuilder
    @Deprecated
    protected int writeValueAndFinal(int i, boolean z) {
        int i2;
        if (i >= 0 && i <= 64) {
            return write(((i + 16) << 1) | (z ? 1 : 0));
        }
        int i3 = 1;
        if (i < 0 || i > 16777215) {
            this.intBytes[0] = Bidi.LEVEL_DEFAULT_RTL;
            this.intBytes[1] = (byte) (i >> 24);
            this.intBytes[2] = (byte) (i >> 16);
            this.intBytes[3] = (byte) (i >> 8);
            this.intBytes[4] = (byte) i;
            i2 = 5;
        } else {
            if (i <= 6911) {
                this.intBytes[0] = (byte) ((i >> 8) + 81);
            } else {
                if (i <= 1179647) {
                    this.intBytes[0] = (byte) ((i >> 16) + 108);
                } else {
                    this.intBytes[0] = Bidi.LEVEL_DEFAULT_LTR;
                    this.intBytes[1] = (byte) (i >> 16);
                    i3 = 2;
                }
                this.intBytes[i3] = (byte) (i >> 8);
                i3++;
            }
            i2 = i3 + 1;
            this.intBytes[i3] = (byte) i;
        }
        this.intBytes[0] = (byte) ((this.intBytes[0] << 1) | (z ? 1 : 0));
        return write(this.intBytes, i2);
    }

    @Override // android.icu.util.StringTrieBuilder
    @Deprecated
    protected int writeValueAndType(boolean hasValue, int value, int node) {
        int offset = write(node);
        if (hasValue) {
            int offset2 = writeValueAndFinal(value, false);
            return offset2;
        }
        return offset;
    }

    @Override // android.icu.util.StringTrieBuilder
    @Deprecated
    protected int writeDeltaTo(int jumpTarget) {
        int i = this.bytesLength - jumpTarget;
        if (i <= 191) {
            return write(i);
        }
        return write(this.intBytes, internalEncodeDelta(i, this.intBytes));
    }

    @Deprecated
    public static final int internalEncodeDelta(int i, byte[] intBytes) {
        if (i <= 191) {
            intBytes[0] = (byte) i;
            return 1;
        }
        int length = 1;
        if (i <= 12287) {
            intBytes[0] = (byte) ((i >> 8) + 192);
        } else {
            if (i <= 917503) {
                intBytes[0] = (byte) ((i >> 16) + 240);
            } else {
                if (i <= 16777215) {
                    intBytes[0] = -2;
                } else {
                    intBytes[0] = -1;
                    intBytes[1] = (byte) (i >> 24);
                    length = 2;
                }
                intBytes[length] = (byte) (i >> 16);
                length++;
            }
            intBytes[length] = (byte) (i >> 8);
            length++;
        }
        int length2 = length + 1;
        intBytes[length] = (byte) i;
        return length2;
    }
}
