package android.icu.util;

import android.icu.impl.ICUBinary;
import android.icu.impl.Normalizer2Impl;
import android.icu.lang.UCharacterEnums;
import android.icu.util.CodePointMap;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class CodePointTrie extends CodePointMap {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ASCII_LIMIT = 128;
    private static final int BMP_INDEX_LENGTH = 1024;
    static final int CP_PER_INDEX_2_ENTRY = 512;
    private static final int ERROR_VALUE_NEG_DATA_OFFSET = 1;
    static final int FAST_DATA_BLOCK_LENGTH = 64;
    private static final int FAST_DATA_MASK = 63;
    static final int FAST_SHIFT = 6;
    private static final int HIGH_VALUE_NEG_DATA_OFFSET = 2;
    static final int INDEX_2_BLOCK_LENGTH = 32;
    static final int INDEX_2_MASK = 31;
    static final int INDEX_3_BLOCK_LENGTH = 32;
    private static final int INDEX_3_MASK = 31;
    private static final int MAX_UNICODE = 1114111;
    static final int NO_DATA_NULL_OFFSET = 1048575;
    static final int NO_INDEX3_NULL_OFFSET = 32767;
    private static final int OMITTED_BMP_INDEX_1_LENGTH = 4;
    private static final int OPTIONS_DATA_LENGTH_MASK = 61440;
    private static final int OPTIONS_DATA_NULL_OFFSET_MASK = 3840;
    private static final int OPTIONS_RESERVED_MASK = 56;
    private static final int OPTIONS_VALUE_BITS_MASK = 7;
    private static final int SHIFT_1 = 14;
    static final int SHIFT_1_2 = 5;
    private static final int SHIFT_2 = 9;
    static final int SHIFT_2_3 = 5;
    static final int SHIFT_3 = 4;
    static final int SMALL_DATA_BLOCK_LENGTH = 16;
    static final int SMALL_DATA_MASK = 15;
    private static final int SMALL_INDEX_LENGTH = 64;
    static final int SMALL_LIMIT = 4096;
    private static final int SMALL_MAX = 4095;
    private final int[] ascii;

    @Deprecated
    protected final Data data;

    @Deprecated
    protected final int dataLength;
    private final int dataNullOffset;

    @Deprecated
    protected final int highStart;
    private final char[] index;
    private final int index3NullOffset;
    private final int nullValue;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum Type {
        FAST,
        SMALL
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum ValueWidth {
        BITS_16,
        BITS_32,
        BITS_8
    }

    @Deprecated
    protected abstract int cpIndex(int i);

    public abstract Type getType();

    private CodePointTrie(char[] index, Data data, int highStart, int index3NullOffset, int dataNullOffset) {
        this.ascii = new int[128];
        this.index = index;
        this.data = data;
        this.dataLength = data.getDataLength();
        this.highStart = highStart;
        this.index3NullOffset = index3NullOffset;
        this.dataNullOffset = dataNullOffset;
        for (int c = 0; c < 128; c++) {
            this.ascii[c] = data.getFromIndex(c);
        }
        int nullValueOffset = dataNullOffset;
        this.nullValue = data.getFromIndex(nullValueOffset >= this.dataLength ? this.dataLength - 2 : nullValueOffset);
    }

    public static CodePointTrie fromBinary(Type type, ValueWidth valueWidth, ByteBuffer bytes) {
        Type actualType;
        ValueWidth actualValueWidth;
        Type type2;
        CodePointTrie small8;
        ByteOrder outerByteOrder = bytes.order();
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (bytes.remaining() < 16) {
            throw new ICUUncheckedIOException("Buffer too short for a CodePointTrie header");
        }
        int signature = bytes.getInt();
        switch (signature) {
            case 862548564:
                boolean isBigEndian = outerByteOrder == ByteOrder.BIG_ENDIAN;
                bytes.order(isBigEndian ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN);
                break;
            case 1416784179:
                break;
            default:
                throw new ICUUncheckedIOException("Buffer does not contain a serialized CodePointTrie");
        }
        int options = bytes.getChar();
        int indexLength = bytes.getChar();
        int dataLength = bytes.getChar();
        int index3NullOffset = bytes.getChar();
        int dataNullOffset = bytes.getChar();
        int shiftedHighStart = bytes.getChar();
        int typeInt = (options >> 6) & 3;
        switch (typeInt) {
            case 0:
                Type actualType2 = Type.FAST;
                actualType = actualType2;
                break;
            case 1:
                actualType = Type.SMALL;
                break;
            default:
                throw new ICUUncheckedIOException("CodePointTrie data header has an unsupported type");
        }
        int valueWidthInt = options & 7;
        switch (valueWidthInt) {
            case 0:
                ValueWidth actualValueWidth2 = ValueWidth.BITS_16;
                actualValueWidth = actualValueWidth2;
                break;
            case 1:
                ValueWidth actualValueWidth3 = ValueWidth.BITS_32;
                actualValueWidth = actualValueWidth3;
                break;
            case 2:
                actualValueWidth = ValueWidth.BITS_8;
                break;
            default:
                throw new ICUUncheckedIOException("CodePointTrie data header has an unsupported value width");
        }
        if ((options & 56) != 0) {
            throw new ICUUncheckedIOException("CodePointTrie data header has unsupported options");
        }
        Type type3 = type == null ? actualType : type;
        ValueWidth valueWidth2 = valueWidth == null ? actualValueWidth : valueWidth;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        if (type3 != actualType || valueWidth2 != actualValueWidth) {
            throw new ICUUncheckedIOException("CodePointTrie data header has a different type or value width than required");
        }
        int dataLength2 = dataLength | ((OPTIONS_DATA_LENGTH_MASK & options) << 4);
        int dataNullOffset2 = dataNullOffset | ((options & OPTIONS_DATA_NULL_OFFSET_MASK) << 8);
        int highStart = shiftedHighStart << 9;
        int actualLength = indexLength * 2;
        try {
        } catch (Throwable th3) {
            th = th3;
        }
        if (bytes.remaining() < (valueWidth2 == ValueWidth.BITS_16 ? actualLength + (dataLength2 * 2) : valueWidth2 == ValueWidth.BITS_32 ? actualLength + (dataLength2 * 4) : actualLength + dataLength2)) {
            throw new ICUUncheckedIOException("Buffer too short for the CodePointTrie data");
        }
        char[] index = ICUBinary.getChars(bytes, indexLength, 0);
        switch (valueWidth2) {
            case BITS_16:
                Type type4 = type3;
                char[] data16 = ICUBinary.getChars(bytes, dataLength2, 0);
                CodePointTrie fast16 = type4 == Type.FAST ? new Fast16(index, data16, highStart, index3NullOffset, dataNullOffset2) : new Small16(index, data16, highStart, index3NullOffset, dataNullOffset2);
                bytes.order(outerByteOrder);
                return fast16;
            case BITS_32:
                Type type5 = type3;
                try {
                    int[] data32 = ICUBinary.getInts(bytes, dataLength2, 0);
                    CodePointTrie fast32 = type5 == Type.FAST ? new Fast32(index, data32, highStart, index3NullOffset, dataNullOffset2) : new Small32(index, data32, highStart, index3NullOffset, dataNullOffset2);
                    bytes.order(outerByteOrder);
                    return fast32;
                } catch (Throwable th4) {
                    th = th4;
                    break;
                }
            case BITS_8:
                try {
                    byte[] data8 = ICUBinary.getBytes(bytes, dataLength2, 0);
                    try {
                        try {
                            if (type3 == Type.FAST) {
                                type2 = type3;
                                small8 = new Fast8(index, data8, highStart, index3NullOffset, dataNullOffset2);
                            } else {
                                type2 = type3;
                                small8 = new Small8(index, data8, highStart, index3NullOffset, dataNullOffset2);
                            }
                            bytes.order(outerByteOrder);
                            return small8;
                        } catch (Throwable th5) {
                            th = th5;
                            break;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        break;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    break;
                }
            default:
                throw new AssertionError("should be unreachable");
        }
        bytes.order(outerByteOrder);
        throw th;
    }

    public final ValueWidth getValueWidth() {
        return this.data.getValueWidth();
    }

    @Override // android.icu.util.CodePointMap
    public int get(int c) {
        return this.data.getFromIndex(cpIndex(c));
    }

    public final int asciiGet(int c) {
        return this.ascii[c];
    }

    private static final int maybeFilterValue(int value, int trieNullValue, int nullValue, CodePointMap.ValueFilter filter) {
        if (value == trieNullValue) {
            return nullValue;
        }
        if (filter != null) {
            return filter.apply(value);
        }
        return value;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0167, code lost:
    
        r25.set(r23, r9 - 1, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x016d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0136, code lost:
    
        r25.set(r23, r9 - 1, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x013c, code lost:
    
        return true;
     */
    @Override // android.icu.util.CodePointMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean getRange(int r23, android.icu.util.CodePointMap.ValueFilter r24, android.icu.util.CodePointMap.Range r25) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.util.CodePointTrie.getRange(int, android.icu.util.CodePointMap$ValueFilter, android.icu.util.CodePointMap$Range):boolean");
    }

    public final int toBinary(OutputStream os) {
        try {
            DataOutputStream dos = new DataOutputStream(os);
            dos.writeInt(1416784179);
            dos.writeChar(((this.dataLength & 983040) >> 4) | ((983040 & this.dataNullOffset) >> 8) | (getType().ordinal() << 6) | getValueWidth().ordinal());
            dos.writeChar(this.index.length);
            dos.writeChar(this.dataLength);
            dos.writeChar(this.index3NullOffset);
            dos.writeChar(this.dataNullOffset);
            dos.writeChar(this.highStart >> 9);
            for (char i : this.index) {
                dos.writeChar(i);
            }
            int length = 16 + (this.index.length * 2);
            return length + this.data.write(dos);
        } catch (IOException e) {
            throw new ICUUncheckedIOException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static abstract class Data {
        abstract int getDataLength();

        abstract int getFromIndex(int i);

        abstract ValueWidth getValueWidth();

        abstract int write(DataOutputStream dataOutputStream) throws IOException;

        private Data() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static final class Data16 extends Data {
        char[] array;

        Data16(char[] a) {
            super();
            this.array = a;
        }

        @Override // android.icu.util.CodePointTrie.Data
        ValueWidth getValueWidth() {
            return ValueWidth.BITS_16;
        }

        @Override // android.icu.util.CodePointTrie.Data
        int getDataLength() {
            return this.array.length;
        }

        @Override // android.icu.util.CodePointTrie.Data
        int getFromIndex(int index) {
            return this.array[index];
        }

        @Override // android.icu.util.CodePointTrie.Data
        int write(DataOutputStream dos) throws IOException {
            for (char v : this.array) {
                dos.writeChar(v);
            }
            return this.array.length * 2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static final class Data32 extends Data {
        int[] array;

        Data32(int[] a) {
            super();
            this.array = a;
        }

        @Override // android.icu.util.CodePointTrie.Data
        ValueWidth getValueWidth() {
            return ValueWidth.BITS_32;
        }

        @Override // android.icu.util.CodePointTrie.Data
        int getDataLength() {
            return this.array.length;
        }

        @Override // android.icu.util.CodePointTrie.Data
        int getFromIndex(int index) {
            return this.array[index];
        }

        @Override // android.icu.util.CodePointTrie.Data
        int write(DataOutputStream dos) throws IOException {
            for (int v : this.array) {
                dos.writeInt(v);
            }
            return this.array.length * 4;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static final class Data8 extends Data {
        byte[] array;

        Data8(byte[] a) {
            super();
            this.array = a;
        }

        @Override // android.icu.util.CodePointTrie.Data
        ValueWidth getValueWidth() {
            return ValueWidth.BITS_8;
        }

        @Override // android.icu.util.CodePointTrie.Data
        int getDataLength() {
            return this.array.length;
        }

        @Override // android.icu.util.CodePointTrie.Data
        int getFromIndex(int index) {
            return this.array[index] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED;
        }

        @Override // android.icu.util.CodePointTrie.Data
        int write(DataOutputStream dos) throws IOException {
            for (byte v : this.array) {
                dos.writeByte(v);
            }
            return this.array.length;
        }
    }

    @Deprecated
    protected final int fastIndex(int c) {
        return this.index[c >> 6] + (c & 63);
    }

    @Deprecated
    protected final int smallIndex(Type type, int c) {
        if (c >= this.highStart) {
            return this.dataLength - 2;
        }
        return internalSmallIndex(type, c);
    }

    private final int internalSmallIndex(Type type, int i) {
        int i2;
        int i3;
        int i4 = i >> 14;
        if (type == Type.FAST) {
            i2 = i4 + 1020;
        } else {
            i2 = i4 + 64;
        }
        char c = this.index[this.index[i2] + ((i >> 9) & 31)];
        int i5 = (i >> 4) & 31;
        if ((32768 & c) == 0) {
            i3 = this.index[c + i5];
        } else {
            int i6 = (c & 32767) + (i5 & (-8)) + (i5 >> 3);
            int i7 = i5 & 7;
            int i8 = (this.index[i6] << ((i7 * 2) + 2)) & 196608;
            i3 = this.index[i6 + 1 + i7] | i8;
        }
        return (i & 15) + i3;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static abstract class Fast extends CodePointTrie {
        public abstract int bmpGet(int i);

        public abstract int suppGet(int i);

        private Fast(char[] index, Data data, int highStart, int index3NullOffset, int dataNullOffset) {
            super(index, data, highStart, index3NullOffset, dataNullOffset);
        }

        public static Fast fromBinary(ValueWidth valueWidth, ByteBuffer bytes) {
            return (Fast) CodePointTrie.fromBinary(Type.FAST, valueWidth, bytes);
        }

        @Override // android.icu.util.CodePointTrie
        public final Type getType() {
            return Type.FAST;
        }

        @Override // android.icu.util.CodePointTrie
        @Deprecated
        protected final int cpIndex(int c) {
            if (c >= 0) {
                if (c <= 65535) {
                    return fastIndex(c);
                }
                if (c <= 1114111) {
                    return smallIndex(Type.FAST, c);
                }
            }
            return this.dataLength - 1;
        }

        @Override // android.icu.util.CodePointMap
        public final CodePointMap.StringIterator stringIterator(CharSequence s, int sIndex) {
            return new FastStringIterator(s, sIndex);
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        private final class FastStringIterator extends CodePointMap.StringIterator {
            private FastStringIterator(CharSequence s, int sIndex) {
                super(s, sIndex);
            }

            @Override // android.icu.util.CodePointMap.StringIterator
            public boolean next() {
                int dataIndex;
                if (this.sIndex >= this.s.length()) {
                    return false;
                }
                CharSequence charSequence = this.s;
                int i = this.sIndex;
                this.sIndex = i + 1;
                char lead = charSequence.charAt(i);
                this.c = lead;
                if (!Character.isSurrogate(lead)) {
                    dataIndex = Fast.this.fastIndex(this.c);
                } else {
                    if (Normalizer2Impl.UTF16Plus.isSurrogateLead(lead) && this.sIndex < this.s.length()) {
                        char trail = this.s.charAt(this.sIndex);
                        if (Character.isLowSurrogate(trail)) {
                            this.sIndex++;
                            this.c = Character.toCodePoint(lead, trail);
                            dataIndex = Fast.this.smallIndex(Type.FAST, this.c);
                        }
                    }
                    dataIndex = Fast.this.dataLength - 1;
                }
                this.value = Fast.this.data.getFromIndex(dataIndex);
                return true;
            }

            @Override // android.icu.util.CodePointMap.StringIterator
            public boolean previous() {
                int dataIndex;
                if (this.sIndex <= 0) {
                    return false;
                }
                CharSequence charSequence = this.s;
                int i = this.sIndex - 1;
                this.sIndex = i;
                char trail = charSequence.charAt(i);
                this.c = trail;
                if (!Character.isSurrogate(trail)) {
                    dataIndex = Fast.this.fastIndex(this.c);
                } else {
                    if (!Normalizer2Impl.UTF16Plus.isSurrogateLead(trail) && this.sIndex > 0) {
                        char lead = this.s.charAt(this.sIndex - 1);
                        if (Character.isHighSurrogate(lead)) {
                            this.sIndex--;
                            this.c = Character.toCodePoint(lead, trail);
                            dataIndex = Fast.this.smallIndex(Type.FAST, this.c);
                        }
                    }
                    dataIndex = Fast.this.dataLength - 1;
                }
                this.value = Fast.this.data.getFromIndex(dataIndex);
                return true;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static abstract class Small extends CodePointTrie {
        private Small(char[] index, Data data, int highStart, int index3NullOffset, int dataNullOffset) {
            super(index, data, highStart, index3NullOffset, dataNullOffset);
        }

        public static Small fromBinary(ValueWidth valueWidth, ByteBuffer bytes) {
            return (Small) CodePointTrie.fromBinary(Type.SMALL, valueWidth, bytes);
        }

        @Override // android.icu.util.CodePointTrie
        public final Type getType() {
            return Type.SMALL;
        }

        @Override // android.icu.util.CodePointTrie
        @Deprecated
        protected final int cpIndex(int c) {
            if (c >= 0) {
                if (c <= CodePointTrie.SMALL_MAX) {
                    return fastIndex(c);
                }
                if (c <= 1114111) {
                    return smallIndex(Type.SMALL, c);
                }
            }
            return this.dataLength - 1;
        }

        @Override // android.icu.util.CodePointMap
        public final CodePointMap.StringIterator stringIterator(CharSequence s, int sIndex) {
            return new SmallStringIterator(s, sIndex);
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        private final class SmallStringIterator extends CodePointMap.StringIterator {
            private SmallStringIterator(CharSequence s, int sIndex) {
                super(s, sIndex);
            }

            @Override // android.icu.util.CodePointMap.StringIterator
            public boolean next() {
                int dataIndex;
                if (this.sIndex >= this.s.length()) {
                    return false;
                }
                CharSequence charSequence = this.s;
                int i = this.sIndex;
                this.sIndex = i + 1;
                char lead = charSequence.charAt(i);
                this.c = lead;
                if (!Character.isSurrogate(lead)) {
                    dataIndex = Small.this.cpIndex(this.c);
                } else {
                    if (Normalizer2Impl.UTF16Plus.isSurrogateLead(lead) && this.sIndex < this.s.length()) {
                        char trail = this.s.charAt(this.sIndex);
                        if (Character.isLowSurrogate(trail)) {
                            this.sIndex++;
                            this.c = Character.toCodePoint(lead, trail);
                            dataIndex = Small.this.smallIndex(Type.SMALL, this.c);
                        }
                    }
                    dataIndex = Small.this.dataLength - 1;
                }
                this.value = Small.this.data.getFromIndex(dataIndex);
                return true;
            }

            @Override // android.icu.util.CodePointMap.StringIterator
            public boolean previous() {
                int dataIndex;
                if (this.sIndex <= 0) {
                    return false;
                }
                CharSequence charSequence = this.s;
                int i = this.sIndex - 1;
                this.sIndex = i;
                char trail = charSequence.charAt(i);
                this.c = trail;
                if (!Character.isSurrogate(trail)) {
                    dataIndex = Small.this.cpIndex(this.c);
                } else {
                    if (!Normalizer2Impl.UTF16Plus.isSurrogateLead(trail) && this.sIndex > 0) {
                        char lead = this.s.charAt(this.sIndex - 1);
                        if (Character.isHighSurrogate(lead)) {
                            this.sIndex--;
                            this.c = Character.toCodePoint(lead, trail);
                            dataIndex = Small.this.smallIndex(Type.SMALL, this.c);
                        }
                    }
                    dataIndex = Small.this.dataLength - 1;
                }
                this.value = Small.this.data.getFromIndex(dataIndex);
                return true;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Fast16 extends Fast {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final char[] dataArray;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Fast16(char[] index, char[] data16, int highStart, int index3NullOffset, int dataNullOffset) {
            super(index, new Data16(data16), highStart, index3NullOffset, dataNullOffset);
            this.dataArray = data16;
        }

        public static Fast16 fromBinary(ByteBuffer bytes) {
            return (Fast16) CodePointTrie.fromBinary(Type.FAST, ValueWidth.BITS_16, bytes);
        }

        @Override // android.icu.util.CodePointTrie, android.icu.util.CodePointMap
        public final int get(int c) {
            return this.dataArray[cpIndex(c)];
        }

        @Override // android.icu.util.CodePointTrie.Fast
        public final int bmpGet(int c) {
            return this.dataArray[fastIndex(c)];
        }

        @Override // android.icu.util.CodePointTrie.Fast
        public final int suppGet(int c) {
            return this.dataArray[smallIndex(Type.FAST, c)];
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Fast32 extends Fast {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final int[] dataArray;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Fast32(char[] index, int[] data32, int highStart, int index3NullOffset, int dataNullOffset) {
            super(index, new Data32(data32), highStart, index3NullOffset, dataNullOffset);
            this.dataArray = data32;
        }

        public static Fast32 fromBinary(ByteBuffer bytes) {
            return (Fast32) CodePointTrie.fromBinary(Type.FAST, ValueWidth.BITS_32, bytes);
        }

        @Override // android.icu.util.CodePointTrie, android.icu.util.CodePointMap
        public final int get(int c) {
            return this.dataArray[cpIndex(c)];
        }

        @Override // android.icu.util.CodePointTrie.Fast
        public final int bmpGet(int c) {
            return this.dataArray[fastIndex(c)];
        }

        @Override // android.icu.util.CodePointTrie.Fast
        public final int suppGet(int c) {
            return this.dataArray[smallIndex(Type.FAST, c)];
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Fast8 extends Fast {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final byte[] dataArray;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Fast8(char[] index, byte[] data8, int highStart, int index3NullOffset, int dataNullOffset) {
            super(index, new Data8(data8), highStart, index3NullOffset, dataNullOffset);
            this.dataArray = data8;
        }

        public static Fast8 fromBinary(ByteBuffer bytes) {
            return (Fast8) CodePointTrie.fromBinary(Type.FAST, ValueWidth.BITS_8, bytes);
        }

        @Override // android.icu.util.CodePointTrie, android.icu.util.CodePointMap
        public final int get(int c) {
            return this.dataArray[cpIndex(c)] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED;
        }

        @Override // android.icu.util.CodePointTrie.Fast
        public final int bmpGet(int c) {
            return this.dataArray[fastIndex(c)] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED;
        }

        @Override // android.icu.util.CodePointTrie.Fast
        public final int suppGet(int c) {
            return this.dataArray[smallIndex(Type.FAST, c)] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Small16 extends Small {
        /* JADX INFO: Access modifiers changed from: package-private */
        public Small16(char[] index, char[] data16, int highStart, int index3NullOffset, int dataNullOffset) {
            super(index, new Data16(data16), highStart, index3NullOffset, dataNullOffset);
        }

        public static Small16 fromBinary(ByteBuffer bytes) {
            return (Small16) CodePointTrie.fromBinary(Type.SMALL, ValueWidth.BITS_16, bytes);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Small32 extends Small {
        /* JADX INFO: Access modifiers changed from: package-private */
        public Small32(char[] index, int[] data32, int highStart, int index3NullOffset, int dataNullOffset) {
            super(index, new Data32(data32), highStart, index3NullOffset, dataNullOffset);
        }

        public static Small32 fromBinary(ByteBuffer bytes) {
            return (Small32) CodePointTrie.fromBinary(Type.SMALL, ValueWidth.BITS_32, bytes);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Small8 extends Small {
        /* JADX INFO: Access modifiers changed from: package-private */
        public Small8(char[] index, byte[] data8, int highStart, int index3NullOffset, int dataNullOffset) {
            super(index, new Data8(data8), highStart, index3NullOffset, dataNullOffset);
        }

        public static Small8 fromBinary(ByteBuffer bytes) {
            return (Small8) CodePointTrie.fromBinary(Type.SMALL, ValueWidth.BITS_8, bytes);
        }
    }
}
