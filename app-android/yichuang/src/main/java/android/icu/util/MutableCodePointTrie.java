package android.icu.util;

import android.icu.impl.breakiter.DictionaryData;
import android.icu.text.DateTimePatternGenerator;
import android.icu.util.CodePointMap;
import android.icu.util.CodePointTrie;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class MutableCodePointTrie extends CodePointMap implements Cloneable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final byte ALL_SAME = 0;
    private static final int ASCII_I_LIMIT = 8;
    private static final int ASCII_LIMIT = 128;
    private static final int BMP_I_LIMIT = 4096;
    private static final int BMP_LIMIT = 65536;
    private static final byte I3_16 = 2;
    private static final byte I3_18 = 3;
    private static final byte I3_BMP = 1;
    private static final byte I3_NULL = 0;
    private static final int INDEX_3_18BIT_BLOCK_LENGTH = 36;
    private static final int INITIAL_DATA_LENGTH = 16384;
    private static final int I_LIMIT = 69632;
    private static final int MAX_DATA_LENGTH = 1114112;
    private static final int MAX_UNICODE = 1114111;
    private static final int MEDIUM_DATA_LENGTH = 131072;
    private static final byte MIXED = 1;
    private static final byte SAME_AS = 2;
    private static final int SMALL_DATA_BLOCKS_PER_BMP_BLOCK = 4;
    private static final int UNICODE_LIMIT = 1114112;
    private int dataLength;
    private int errorValue;
    private int highStart;
    private int highValue;
    private char[] index16;
    private int initialValue;
    private int origInitialValue;
    private byte[] flags = new byte[I_LIMIT];
    private int[] index = new int[4096];
    private int index3NullOffset = -1;
    private int[] data = new int[16384];
    private int dataNullOffset = -1;

    public MutableCodePointTrie(int initialValue, int errorValue) {
        this.origInitialValue = initialValue;
        this.initialValue = initialValue;
        this.errorValue = errorValue;
        this.highValue = initialValue;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public MutableCodePointTrie m474clone() {
        try {
            MutableCodePointTrie builder = (MutableCodePointTrie) super.clone();
            int iCapacity = this.highStart <= 65536 ? 4096 : I_LIMIT;
            builder.index = new int[iCapacity];
            builder.flags = new byte[I_LIMIT];
            int iLimit = this.highStart >> 4;
            for (int i = 0; i < iLimit; i++) {
                builder.index[i] = this.index[i];
                builder.flags[i] = this.flags[i];
            }
            int i2 = this.index3NullOffset;
            builder.index3NullOffset = i2;
            builder.data = (int[]) this.data.clone();
            builder.dataLength = this.dataLength;
            builder.dataNullOffset = this.dataNullOffset;
            builder.origInitialValue = this.origInitialValue;
            builder.initialValue = this.initialValue;
            builder.errorValue = this.errorValue;
            builder.highStart = this.highStart;
            builder.highValue = this.highValue;
            return builder;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    public static MutableCodePointTrie fromCodePointMap(CodePointMap map) {
        int errorValue = map.get(-1);
        int initialValue = map.get(1114111);
        MutableCodePointTrie mutableTrie = new MutableCodePointTrie(initialValue, errorValue);
        CodePointMap.Range range = new CodePointMap.Range();
        int start = 0;
        while (map.getRange(start, null, range)) {
            int end = range.getEnd();
            int value = range.getValue();
            if (value != initialValue) {
                if (start == end) {
                    mutableTrie.set(start, value);
                } else {
                    mutableTrie.setRange(start, end, value);
                }
            }
            start = end + 1;
        }
        return mutableTrie;
    }

    private void clear() {
        this.dataNullOffset = -1;
        this.index3NullOffset = -1;
        this.dataLength = 0;
        int i = this.origInitialValue;
        this.initialValue = i;
        this.highValue = i;
        this.highStart = 0;
        this.index16 = null;
    }

    @Override // android.icu.util.CodePointMap
    public int get(int c) {
        if (c < 0 || 1114111 < c) {
            return this.errorValue;
        }
        if (c >= this.highStart) {
            return this.highValue;
        }
        int i = c >> 4;
        if (this.flags[i] == 0) {
            return this.index[i];
        }
        return this.data[this.index[i] + (c & 15)];
    }

    private static final int maybeFilterValue(int value, int initialValue, int nullValue, CodePointMap.ValueFilter filter) {
        if (value == initialValue) {
            return nullValue;
        }
        if (filter != null) {
            return filter.apply(value);
        }
        return value;
    }

    @Override // android.icu.util.CodePointMap
    public boolean getRange(int start, CodePointMap.ValueFilter filter, CodePointMap.Range range) {
        if (start < 0 || 1114111 < start) {
            return false;
        }
        if (start >= this.highStart) {
            int value = this.highValue;
            if (filter != null) {
                value = filter.apply(value);
            }
            range.set(start, 1114111, value);
            return true;
        }
        int nullValue = this.initialValue;
        if (filter != null) {
            nullValue = filter.apply(nullValue);
        }
        int c = start;
        int trieValue = 0;
        int value2 = 0;
        boolean haveValue = false;
        int i = c >> 4;
        loop0: do {
            if (this.flags[i] == 0) {
                int trieValue2 = this.index[i];
                if (haveValue) {
                    if (trieValue2 != trieValue) {
                        if (filter == null || maybeFilterValue(trieValue2, this.initialValue, nullValue, filter) != value2) {
                            range.set(start, c - 1, value2);
                            return true;
                        }
                        trieValue = trieValue2;
                    }
                } else {
                    trieValue = trieValue2;
                    value2 = maybeFilterValue(trieValue2, this.initialValue, nullValue, filter);
                    haveValue = true;
                }
                c = (c + 16) & (-16);
            } else {
                int di = this.index[i] + (c & 15);
                int trieValue22 = this.data[di];
                if (haveValue) {
                    if (trieValue22 != trieValue) {
                        if (filter == null || maybeFilterValue(trieValue22, this.initialValue, nullValue, filter) != value2) {
                            range.set(start, c - 1, value2);
                            return true;
                        }
                        trieValue = trieValue22;
                    }
                } else {
                    trieValue = trieValue22;
                    value2 = maybeFilterValue(trieValue22, this.initialValue, nullValue, filter);
                    haveValue = true;
                }
                while (true) {
                    c++;
                    if ((c & 15) == 0) {
                        break;
                    }
                    di++;
                    int trieValue23 = this.data[di];
                    if (trieValue23 != trieValue) {
                        if (filter == null || maybeFilterValue(trieValue23, this.initialValue, nullValue, filter) != value2) {
                            break loop0;
                        }
                        trieValue = trieValue23;
                    }
                }
                range.set(start, c - 1, value2);
                return true;
            }
            i++;
        } while (c < this.highStart);
        if (maybeFilterValue(this.highValue, this.initialValue, nullValue, filter) != value2) {
            range.set(start, c - 1, value2);
        } else {
            range.set(start, 1114111, value2);
        }
        return true;
    }

    private void writeBlock(int block, int value) {
        int limit = block + 16;
        Arrays.fill(this.data, block, limit, value);
    }

    public void set(int c, int value) {
        if (c < 0 || 1114111 < c) {
            throw new IllegalArgumentException("invalid code point");
        }
        ensureHighStart(c);
        int block = getDataBlock(c >> 4);
        this.data[(c & 15) + block] = value;
    }

    private void fillBlock(int block, int start, int limit, int value) {
        Arrays.fill(this.data, block + start, block + limit, value);
    }

    public void setRange(int start, int end, int value) {
        if (start < 0 || 1114111 < start || end < 0 || 1114111 < end || start > end) {
            throw new IllegalArgumentException("invalid code point range");
        }
        ensureHighStart(end);
        int limit = end + 1;
        if ((start & 15) != 0) {
            int block = getDataBlock(start >> 4);
            int nextStart = (start + 15) & (-16);
            if (nextStart <= limit) {
                fillBlock(block, start & 15, 16, value);
                start = nextStart;
            } else {
                fillBlock(block, start & 15, limit & 15, value);
                return;
            }
        }
        int block2 = limit & 15;
        int limit2 = limit & (-16);
        while (start < limit2) {
            int i = start >> 4;
            if (this.flags[i] != 0) {
                fillBlock(this.index[i], 0, 16, value);
            } else {
                this.index[i] = value;
            }
            start += 16;
        }
        if (block2 > 0) {
            fillBlock(getDataBlock(start >> 4), 0, block2, value);
        }
    }

    public CodePointTrie buildImmutable(CodePointTrie.Type type, CodePointTrie.ValueWidth valueWidth) {
        if (type == null || valueWidth == null) {
            throw new IllegalArgumentException("The type and valueWidth must be specified.");
        }
        try {
            return build(type, valueWidth);
        } finally {
            clear();
        }
    }

    private void ensureHighStart(int c) {
        if (c >= this.highStart) {
            int c2 = (c + 512) & (-512);
            int i = this.highStart >> 4;
            int iLimit = c2 >> 4;
            if (iLimit > this.index.length) {
                int[] newIndex = new int[I_LIMIT];
                for (int j = 0; j < i; j++) {
                    newIndex[j] = this.index[j];
                }
                this.index = newIndex;
            }
            do {
                this.flags[i] = 0;
                this.index[i] = this.initialValue;
                i++;
            } while (i < iLimit);
            this.highStart = c2;
        }
    }

    private int allocDataBlock(int blockLength) {
        int capacity;
        int newBlock = this.dataLength;
        int newTop = newBlock + blockLength;
        if (newTop > this.data.length) {
            if (this.data.length < 131072) {
                capacity = 131072;
            } else if (this.data.length < 1114112) {
                capacity = 1114112;
            } else {
                throw new AssertionError();
            }
            int[] newData = new int[capacity];
            for (int j = 0; j < this.dataLength; j++) {
                newData[j] = this.data[j];
            }
            this.data = newData;
        }
        this.dataLength = newTop;
        return newBlock;
    }

    private int getDataBlock(int i) {
        if (this.flags[i] == 1) {
            return this.index[i];
        }
        if (i < 4096) {
            int newBlock = allocDataBlock(64);
            int iStart = i & (-4);
            int iLimit = iStart + 4;
            while (true) {
                writeBlock(newBlock, this.index[iStart]);
                this.flags[iStart] = 1;
                int iStart2 = iStart + 1;
                this.index[iStart] = newBlock;
                newBlock += 16;
                if (iStart2 < iLimit) {
                    iStart = iStart2;
                } else {
                    return this.index[i];
                }
            }
        } else {
            int newBlock2 = allocDataBlock(16);
            if (newBlock2 < 0) {
                return newBlock2;
            }
            writeBlock(newBlock2, this.index[i]);
            this.flags[i] = 1;
            this.index[i] = newBlock2;
            return newBlock2;
        }
    }

    private void maskValues(int mask) {
        this.initialValue &= mask;
        this.errorValue &= mask;
        this.highValue &= mask;
        int iLimit = this.highStart >> 4;
        for (int i = 0; i < iLimit; i++) {
            if (this.flags[i] == 0) {
                int[] iArr = this.index;
                iArr[i] = iArr[i] & mask;
            }
        }
        for (int i2 = 0; i2 < this.dataLength; i2++) {
            int[] iArr2 = this.data;
            iArr2[i2] = iArr2[i2] & mask;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean equalBlocks(int[] s, int si, int[] t, int ti, int length) {
        while (length > 0 && s[si] == t[ti]) {
            si++;
            ti++;
            length--;
        }
        return length == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean equalBlocks(char[] s, int si, int[] t, int ti, int length) {
        while (length > 0 && s[si] == t[ti]) {
            si++;
            ti++;
            length--;
        }
        return length == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean equalBlocks(char[] s, int si, char[] t, int ti, int length) {
        while (length > 0 && s[si] == t[ti]) {
            si++;
            ti++;
            length--;
        }
        return length == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean allValuesSameAs(int[] p, int pi, int length, int value) {
        int pLimit = pi + length;
        while (pi < pLimit && p[pi] == value) {
            pi++;
        }
        return pi == pLimit;
    }

    private static int findSameBlock(char[] p, int pStart, int length, char[] q, int qStart, int blockLength) {
        int length2 = length - blockLength;
        while (pStart <= length2) {
            if (equalBlocks(p, pStart, q, qStart, blockLength)) {
                return pStart;
            }
            pStart++;
        }
        return -1;
    }

    private static int findAllSameBlock(int[] p, int start, int limit, int value, int blockLength) {
        int limit2 = limit - blockLength;
        int block = start;
        while (block <= limit2) {
            if (p[block] == value) {
                for (int i = 1; i != blockLength; i++) {
                    if (p[block + i] != value) {
                        block += i;
                    }
                }
                return block;
            }
            block++;
        }
        return -1;
    }

    private static int getOverlap(int[] p, int length, int[] q, int qStart, int blockLength) {
        int overlap = blockLength - 1;
        while (overlap > 0 && !equalBlocks(p, length - overlap, q, qStart, overlap)) {
            overlap--;
        }
        return overlap;
    }

    private static int getOverlap(char[] p, int length, int[] q, int qStart, int blockLength) {
        int overlap = blockLength - 1;
        while (overlap > 0 && !equalBlocks(p, length - overlap, q, qStart, overlap)) {
            overlap--;
        }
        return overlap;
    }

    private static int getOverlap(char[] p, int length, char[] q, int qStart, int blockLength) {
        int overlap = blockLength - 1;
        while (overlap > 0 && !equalBlocks(p, length - overlap, q, qStart, overlap)) {
            overlap--;
        }
        return overlap;
    }

    private static int getAllSameOverlap(int[] p, int length, int value, int blockLength) {
        int min = length - (blockLength - 1);
        int i = length;
        while (min < i && p[i - 1] == value) {
            i--;
        }
        return length - i;
    }

    private static boolean isStartOfSomeFastBlock(int dataOffset, int[] index, int fastILimit) {
        for (int i = 0; i < fastILimit; i += 4) {
            if (index[i] == dataOffset) {
                return true;
            }
        }
        return false;
    }

    private int findHighStart() {
        int j;
        int i = this.highStart >> 4;
        while (true) {
            if (i <= 0) {
                return 0;
            }
            int i2 = i - 1;
            if (this.flags[i2] == 0) {
                j = this.index[i2] == this.highValue ? 1 : 0;
            } else {
                int p = this.index[i2];
                int j2 = 0;
                while (true) {
                    if (j2 == 16) {
                        j = 1;
                        break;
                    }
                    if (this.data[p + j2] == this.highValue) {
                        j2++;
                    } else {
                        j = 0;
                        break;
                    }
                }
            }
            if (j == 0) {
                return (i2 + 1) << 4;
            }
            i = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class AllSameBlocks {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final int CAPACITY = 32;
        static final int NEW_UNIQUE = -1;
        static final int OVERFLOW = -2;
        private int length;
        private int[] indexes = new int[32];
        private int[] values = new int[32];
        private int[] refCounts = new int[32];
        private int mostRecent = -1;

        AllSameBlocks() {
        }

        int findOrAdd(int index, int count, int value) {
            if (this.mostRecent >= 0 && this.values[this.mostRecent] == value) {
                int[] iArr = this.refCounts;
                int i = this.mostRecent;
                iArr[i] = iArr[i] + count;
                return this.indexes[this.mostRecent];
            }
            for (int i2 = 0; i2 < this.length; i2++) {
                if (this.values[i2] == value) {
                    this.mostRecent = i2;
                    int[] iArr2 = this.refCounts;
                    iArr2[i2] = iArr2[i2] + count;
                    return this.indexes[i2];
                }
            }
            int i3 = this.length;
            if (i3 == 32) {
                return -2;
            }
            this.mostRecent = this.length;
            this.indexes[this.length] = index;
            this.values[this.length] = value;
            int[] iArr3 = this.refCounts;
            int i4 = this.length;
            this.length = i4 + 1;
            iArr3[i4] = count;
            return -1;
        }

        void add(int index, int count, int value) {
            int least = -1;
            int leastCount = MutableCodePointTrie.I_LIMIT;
            for (int i = 0; i < this.length; i++) {
                if (this.refCounts[i] < leastCount) {
                    least = i;
                    leastCount = this.refCounts[i];
                }
            }
            this.mostRecent = least;
            this.indexes[least] = index;
            this.values[least] = value;
            this.refCounts[least] = count;
        }

        int findMostUsed() {
            if (this.length == 0) {
                return -1;
            }
            int max = -1;
            int maxCount = 0;
            for (int i = 0; i < this.length; i++) {
                if (this.refCounts[i] > maxCount) {
                    max = i;
                    maxCount = this.refCounts[i];
                }
            }
            return this.indexes[max];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class MixedBlocks {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private int blockLength;
        private int length;
        private int mask;
        private int shift;
        private int[] table;

        private MixedBlocks() {
        }

        void init(int maxLength, int newBlockLength) {
            int newLength;
            int maxDataIndex = (maxLength - newBlockLength) + 1;
            if (maxDataIndex <= 4095) {
                newLength = 6007;
                this.shift = 12;
                this.mask = 4095;
            } else if (maxDataIndex <= 32767) {
                newLength = 50021;
                this.shift = 15;
                this.mask = 32767;
            } else if (maxDataIndex <= 131071) {
                newLength = 200003;
                this.shift = 17;
                this.mask = 131071;
            } else {
                newLength = 1500007;
                this.shift = 21;
                this.mask = DictionaryData.TRANSFORM_OFFSET_MASK;
            }
            if (this.table == null || newLength > this.table.length) {
                this.table = new int[newLength];
            } else {
                Arrays.fill(this.table, 0, newLength, 0);
            }
            this.length = newLength;
            this.blockLength = newBlockLength;
        }

        void extend(int[] data, int minStart, int prevDataLength, int newDataLength) {
            int start;
            int start2 = prevDataLength - this.blockLength;
            if (start2 >= minStart) {
                start = start2 + 1;
            } else {
                start = minStart;
            }
            int end = newDataLength - this.blockLength;
            while (start <= end) {
                int hashCode = makeHashCode(data, start);
                addEntry(data, null, start, hashCode, start);
                start++;
            }
        }

        void extend(char[] data, int minStart, int prevDataLength, int newDataLength) {
            int start;
            int start2 = prevDataLength - this.blockLength;
            if (start2 >= minStart) {
                start = start2 + 1;
            } else {
                start = minStart;
            }
            int end = newDataLength - this.blockLength;
            while (start <= end) {
                int hashCode = makeHashCode(data, start);
                addEntry(null, data, start, hashCode, start);
                start++;
            }
        }

        int findBlock(int[] data, int[] blockData, int blockStart) {
            int hashCode = makeHashCode(blockData, blockStart);
            int entryIndex = findEntry(data, null, blockData, null, blockStart, hashCode);
            if (entryIndex >= 0) {
                return (this.table[entryIndex] & this.mask) - 1;
            }
            return -1;
        }

        int findBlock(char[] data, int[] blockData, int blockStart) {
            int hashCode = makeHashCode(blockData, blockStart);
            int entryIndex = findEntry(null, data, blockData, null, blockStart, hashCode);
            if (entryIndex >= 0) {
                return (this.table[entryIndex] & this.mask) - 1;
            }
            return -1;
        }

        int findBlock(char[] data, char[] blockData, int blockStart) {
            int hashCode = makeHashCode(blockData, blockStart);
            int entryIndex = findEntry(null, data, null, blockData, blockStart, hashCode);
            if (entryIndex >= 0) {
                return (this.table[entryIndex] & this.mask) - 1;
            }
            return -1;
        }

        int findAllSameBlock(int[] data, int blockValue) {
            int hashCode = makeHashCode(blockValue);
            int entryIndex = findEntry(data, blockValue, hashCode);
            if (entryIndex >= 0) {
                return (this.table[entryIndex] & this.mask) - 1;
            }
            return -1;
        }

        private int makeHashCode(int[] blockData, int blockStart) {
            int blockLimit = this.blockLength + blockStart;
            int blockStart2 = blockStart + 1;
            int hashCode = blockData[blockStart];
            while (true) {
                int blockStart3 = blockStart2 + 1;
                hashCode = (hashCode * 37) + blockData[blockStart2];
                if (blockStart3 < blockLimit) {
                    blockStart2 = blockStart3;
                } else {
                    return hashCode;
                }
            }
        }

        private int makeHashCode(char[] cArr, int i) {
            int i2 = this.blockLength + i;
            int i3 = i + 1;
            int i4 = cArr[i];
            while (true) {
                int i5 = i3 + 1;
                int i6 = (i4 * 37) + cArr[i3];
                if (i5 < i2) {
                    i3 = i5;
                    i4 = i6;
                } else {
                    return i6;
                }
            }
        }

        private int makeHashCode(int blockValue) {
            int hashCode = blockValue;
            for (int i = 1; i < this.blockLength; i++) {
                hashCode = (hashCode * 37) + blockValue;
            }
            return hashCode;
        }

        private void addEntry(int[] data32, char[] data16, int blockStart, int hashCode, int dataIndex) {
            int entryIndex = findEntry(data32, data16, data32, data16, blockStart, hashCode);
            if (entryIndex < 0) {
                this.table[~entryIndex] = (hashCode << this.shift) | (dataIndex + 1);
            }
        }

        private int findEntry(int[] data32, char[] data16, int[] blockData32, char[] blockData16, int blockStart, int hashCode) {
            int shiftedHashCode = hashCode << this.shift;
            int initialEntryIndex = modulo(hashCode, this.length - 1) + 1;
            int entryIndex = initialEntryIndex;
            while (true) {
                int entry = this.table[entryIndex];
                if (entry == 0) {
                    return ~entryIndex;
                }
                if (((~this.mask) & entry) == shiftedHashCode) {
                    int dataIndex = (this.mask & entry) - 1;
                    if (data32 != null) {
                        if (MutableCodePointTrie.equalBlocks(data32, dataIndex, blockData32, blockStart, this.blockLength)) {
                            break;
                        }
                    } else if (blockData32 != null) {
                        if (MutableCodePointTrie.equalBlocks(data16, dataIndex, blockData32, blockStart, this.blockLength)) {
                            break;
                        }
                    } else if (MutableCodePointTrie.equalBlocks(data16, dataIndex, blockData16, blockStart, this.blockLength)) {
                        break;
                    }
                }
                entryIndex = nextIndex(initialEntryIndex, entryIndex);
            }
            return entryIndex;
        }

        private int findEntry(int[] data, int blockValue, int hashCode) {
            int shiftedHashCode = hashCode << this.shift;
            int initialEntryIndex = modulo(hashCode, this.length - 1) + 1;
            int entryIndex = initialEntryIndex;
            while (true) {
                int entry = this.table[entryIndex];
                if (entry == 0) {
                    return ~entryIndex;
                }
                if (((~this.mask) & entry) == shiftedHashCode) {
                    int dataIndex = (this.mask & entry) - 1;
                    if (MutableCodePointTrie.allValuesSameAs(data, dataIndex, this.blockLength, blockValue)) {
                        return entryIndex;
                    }
                }
                entryIndex = nextIndex(initialEntryIndex, entryIndex);
            }
        }

        private int nextIndex(int initialEntryIndex, int entryIndex) {
            return (entryIndex + initialEntryIndex) % this.length;
        }

        private int modulo(int n, int m) {
            int i = n % m;
            if (i < 0) {
                return i + m;
            }
            return i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int compactWholeDataBlocks(int r11, android.icu.util.MutableCodePointTrie.AllSameBlocks r12) {
        /*
            r10 = this;
            r0 = 128(0x80, float:1.794E-43)
            int r0 = r0 + 16
            int r0 = r0 + 4
            int r1 = r10.highStart
            int r1 = r1 >> 4
            r2 = 64
            r3 = 4
            r4 = 0
        Le:
            if (r4 >= r1) goto L96
            if (r4 != r11) goto L15
            r2 = 16
            r3 = 1
        L15:
            int[] r5 = r10.index
            r5 = r5[r4]
            byte[] r6 = r10.flags
            r6 = r6[r4]
            r7 = 1
            if (r6 != r7) goto L3d
            r6 = r5
            int[] r7 = r10.data
            r5 = r7[r6]
            int[] r7 = r10.data
            int r8 = r6 + 1
            int r9 = r2 + (-1)
            boolean r7 = allValuesSameAs(r7, r8, r9, r5)
            if (r7 == 0) goto L3b
            byte[] r7 = r10.flags
            r8 = 0
            r7[r4] = r8
            int[] r7 = r10.index
            r7[r4] = r5
            goto L5f
        L3b:
            int r0 = r0 + r2
            goto L93
        L3d:
            if (r3 <= r7) goto L5f
            r6 = 1
            int r7 = r4 + r3
            int r8 = r4 + 1
        L45:
            if (r8 >= r7) goto L53
        L48:
            int[] r9 = r10.index
            r9 = r9[r8]
            if (r9 == r5) goto L50
            r6 = 0
            goto L53
        L50:
            int r8 = r8 + 1
            goto L45
        L53:
            if (r6 != 0) goto L5f
            int r8 = r10.getDataBlock(r4)
            if (r8 >= 0) goto L5d
            r8 = -1
            return r8
        L5d:
            int r0 = r0 + r2
            goto L93
        L5f:
            int r6 = r12.findOrAdd(r4, r3, r5)
            r7 = -2
            if (r6 != r7) goto L86
            r7 = 4
            r8 = 0
        L68:
            if (r8 != r4) goto L6e
            r12.add(r4, r3, r5)
            goto L86
        L6e:
            if (r8 != r11) goto L71
            r7 = 1
        L71:
            byte[] r9 = r10.flags
            r9 = r9[r8]
            if (r9 != 0) goto L84
            int[] r9 = r10.index
            r9 = r9[r8]
            if (r9 != r5) goto L84
            int r9 = r7 + r3
            r12.add(r8, r9, r5)
            r6 = r8
            goto L86
        L84:
            int r8 = r8 + r7
            goto L68
        L86:
            if (r6 < 0) goto L92
            byte[] r7 = r10.flags
            r8 = 2
            r7[r4] = r8
            int[] r7 = r10.index
            r7[r4] = r6
            goto L93
        L92:
            int r0 = r0 + r2
        L93:
            int r4 = r4 + r3
            goto Le
        L96:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.util.MutableCodePointTrie.compactWholeDataBlocks(int, android.icu.util.MutableCodePointTrie$AllSameBlocks):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        r17.index[r10] = r12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int compactData(int r18, int[] r19, int r20, android.icu.util.MutableCodePointTrie.MixedBlocks r21) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.util.MutableCodePointTrie.compactData(int, int[], int, android.icu.util.MutableCodePointTrie$MixedBlocks):int");
    }

    private int compactIndex(int fastILimit, MixedBlocks mixedBlocks) {
        char[] index2;
        int n;
        int n2;
        int i2;
        byte f;
        int index3Capacity;
        int index16Capacity;
        int iStart;
        int iLimit;
        int fastIndexLength;
        int i;
        char[] index22;
        int n3;
        int i3;
        int index3Capacity2;
        int index16Capacity2;
        int n4;
        int oredI3;
        int j;
        int i2Length = fastILimit >> 2;
        if ((this.highStart >> 6) <= i2Length) {
            this.index3NullOffset = 32767;
            return i2Length;
        }
        char[] fastIndex = new char[i2Length];
        int i3FirstNull = -1;
        int i4 = 0;
        int j2 = 0;
        while (i4 < fastILimit) {
            int i32 = this.index[i4];
            fastIndex[j2] = (char) i32;
            if (i32 == this.dataNullOffset) {
                if (i3FirstNull < 0) {
                    i3FirstNull = j2;
                } else if (this.index3NullOffset < 0 && (j2 - i3FirstNull) + 1 == 32) {
                    this.index3NullOffset = i3FirstNull;
                }
            } else {
                i3FirstNull = -1;
            }
            int iNext = i4 + 4;
            while (true) {
                i4++;
                if (i4 < iNext) {
                    i32 += 16;
                    this.index[i4] = i32;
                }
            }
            j2++;
        }
        mixedBlocks.init(i2Length, 32);
        byte b = 0;
        mixedBlocks.extend(fastIndex, 0, 0, i2Length);
        int index3Capacity3 = 0;
        int i3FirstNull2 = this.index3NullOffset;
        boolean hasLongI3Blocks = false;
        int iStart2 = 4096;
        if (fastILimit < 4096) {
            iStart2 = 0;
        }
        int iLimit2 = this.highStart >> 4;
        int i5 = iStart2;
        while (i5 < iLimit2) {
            int j3 = i5;
            int jLimit = i5 + 32;
            int oredI32 = 0;
            boolean isNull = true;
            while (true) {
                int i33 = this.index[j3];
                oredI3 = oredI32 | i33;
                if (i33 != this.dataNullOffset) {
                    isNull = false;
                }
                j = j3 + 1;
                if (j >= jLimit) {
                    break;
                }
                j3 = j;
                oredI32 = oredI3;
                b = 0;
            }
            if (isNull) {
                this.flags[i5] = b;
                if (i3FirstNull2 < 0) {
                    if (oredI3 <= 65535) {
                        index3Capacity3 += 32;
                    } else {
                        index3Capacity3 += 36;
                        hasLongI3Blocks = true;
                    }
                    i3FirstNull2 = 0;
                }
            } else if (oredI3 <= 65535) {
                int n5 = mixedBlocks.findBlock(fastIndex, this.index, i5);
                if (n5 >= 0) {
                    this.flags[i5] = 1;
                    this.index[i5] = n5;
                } else {
                    this.flags[i5] = 2;
                    index3Capacity3 += 32;
                }
            } else {
                this.flags[i5] = 3;
                index3Capacity3 += 36;
                hasLongI3Blocks = true;
            }
            i5 = j;
            b = 0;
        }
        int index2Capacity = (iLimit2 - iStart2) >> 5;
        int index1Length = (index2Capacity + 31) >> 5;
        int index16Capacity3 = i2Length + index1Length + index3Capacity3 + index2Capacity + 1;
        this.index16 = Arrays.copyOf(fastIndex, index16Capacity3);
        mixedBlocks.init(index16Capacity3, 32);
        MixedBlocks longI3Blocks = null;
        if (hasLongI3Blocks) {
            longI3Blocks = new MixedBlocks();
            longI3Blocks.init(index16Capacity3, 36);
        }
        char[] index23 = new char[index2Capacity];
        int i2Length2 = 0;
        int i3FirstNull3 = this.index3NullOffset;
        int index3Start = i2Length + index1Length;
        int index2Capacity2 = iStart2;
        int indexLength = index3Start;
        while (index2Capacity2 < iLimit2) {
            int index1Length2 = index1Length;
            byte f2 = this.flags[index2Capacity2];
            if (f2 == 0 && i3FirstNull3 < 0) {
                int i3FirstNull4 = this.dataNullOffset;
                f = i3FirstNull4 <= 65535 ? (byte) 2 : (byte) 3;
                i3FirstNull3 = 0;
            } else {
                f = f2;
                i3FirstNull3 = i3FirstNull3;
            }
            if (f == 0) {
                index3Capacity = index3Capacity3;
                index3Capacity2 = this.index3NullOffset;
                fastIndexLength = i2Length;
                i = index2Capacity2;
                index22 = index23;
                index16Capacity = index16Capacity3;
                iStart = iStart2;
                iLimit = iLimit2;
            } else {
                index3Capacity = index3Capacity3;
                if (f == 1) {
                    index3Capacity2 = this.index[index2Capacity2];
                    fastIndexLength = i2Length;
                    i = index2Capacity2;
                    index22 = index23;
                    index16Capacity = index16Capacity3;
                    iStart = iStart2;
                    iLimit = iLimit2;
                } else if (f == 2) {
                    int n6 = mixedBlocks.findBlock(this.index16, this.index, index2Capacity2);
                    if (n6 >= 0) {
                        index3Capacity2 = n6;
                        index16Capacity = index16Capacity3;
                    } else {
                        if (indexLength != index3Start) {
                            index16Capacity = index16Capacity3;
                            index16Capacity2 = 32;
                            n4 = getOverlap(this.index16, indexLength, this.index, index2Capacity2, 32);
                        } else {
                            n4 = 0;
                            index16Capacity = index16Capacity3;
                            index16Capacity2 = 32;
                        }
                        int i34 = indexLength - n4;
                        int prevIndexLength = indexLength;
                        while (n4 < index16Capacity2) {
                            this.index16[indexLength] = (char) this.index[n4 + index2Capacity2];
                            indexLength++;
                            i34 = i34;
                            n4++;
                            index16Capacity2 = 32;
                        }
                        int i35 = i34;
                        mixedBlocks.extend(this.index16, index3Start, prevIndexLength, indexLength);
                        if (hasLongI3Blocks) {
                            longI3Blocks.extend(this.index16, index3Start, prevIndexLength, indexLength);
                        }
                        index3Capacity2 = i35;
                    }
                    fastIndexLength = i2Length;
                    i = index2Capacity2;
                    index22 = index23;
                    iStart = iStart2;
                    iLimit = iLimit2;
                } else {
                    index16Capacity = index16Capacity3;
                    int j4 = index2Capacity2;
                    int jLimit2 = index2Capacity2 + 32;
                    int k = indexLength;
                    while (true) {
                        int k2 = k + 1;
                        iStart = iStart2;
                        int j5 = j4 + 1;
                        int v = this.index[j4];
                        int upperBits = (v & 196608) >> 2;
                        int k3 = k2 + 1;
                        iLimit = iLimit2;
                        this.index16[k2] = (char) v;
                        int j6 = j5 + 1;
                        int v2 = this.index[j5];
                        int k4 = k3 + 1;
                        fastIndexLength = i2Length;
                        this.index16[k3] = (char) v2;
                        int j7 = j6 + 1;
                        int v3 = this.index[j6];
                        int upperBits2 = ((v3 & 196608) >> 6) | upperBits | ((v2 & 196608) >> 4);
                        int k5 = k4 + 1;
                        i = index2Capacity2;
                        this.index16[k4] = (char) v3;
                        int j8 = j7 + 1;
                        int v4 = this.index[j7];
                        int upperBits3 = ((v4 & 196608) >> 8) | upperBits2;
                        int k6 = k5 + 1;
                        index22 = index23;
                        this.index16[k5] = (char) v4;
                        int j9 = j8 + 1;
                        int v5 = this.index[j8];
                        int upperBits4 = upperBits3 | ((v5 & 196608) >> 10);
                        int k7 = k6 + 1;
                        this.index16[k6] = (char) v5;
                        int j10 = j9 + 1;
                        int v6 = this.index[j9];
                        int upperBits5 = upperBits4 | ((v6 & 196608) >> 12);
                        int k8 = k7 + 1;
                        this.index16[k7] = (char) v6;
                        int j11 = j10 + 1;
                        int v7 = this.index[j10];
                        int upperBits6 = upperBits5 | ((v7 & 196608) >> 14);
                        int k9 = k8 + 1;
                        this.index16[k8] = (char) v7;
                        int j12 = j11 + 1;
                        int v8 = this.index[j11];
                        k = k9 + 1;
                        this.index16[k9] = (char) v8;
                        this.index16[k - 9] = (char) (upperBits6 | ((196608 & v8) >> 16));
                        if (j12 >= jLimit2) {
                            break;
                        }
                        j4 = j12;
                        iStart2 = iStart;
                        index2Capacity2 = i;
                        iLimit2 = iLimit;
                        i2Length = fastIndexLength;
                        index23 = index22;
                    }
                    int n7 = longI3Blocks.findBlock(this.index16, this.index16, indexLength);
                    if (n7 >= 0) {
                        index3Capacity2 = 32768 | n7;
                    } else {
                        if (indexLength != index3Start) {
                            n3 = getOverlap(this.index16, indexLength, this.index16, indexLength, 36);
                        } else {
                            n3 = 0;
                        }
                        int i36 = 32768 | (indexLength - n3);
                        int prevIndexLength2 = indexLength;
                        if (n3 > 0) {
                            int start = indexLength;
                            while (n3 < 36) {
                                this.index16[indexLength] = this.index16[n3 + start];
                                indexLength++;
                                i36 = i36;
                                n3++;
                            }
                            i3 = i36;
                        } else {
                            i3 = i36;
                            indexLength += 36;
                        }
                        mixedBlocks.extend(this.index16, index3Start, prevIndexLength2, indexLength);
                        if (hasLongI3Blocks) {
                            longI3Blocks.extend(this.index16, index3Start, prevIndexLength2, indexLength);
                        }
                        index3Capacity2 = i3;
                    }
                }
            }
            if (this.index3NullOffset < 0 && i3FirstNull3 >= 0) {
                this.index3NullOffset = index3Capacity2;
            }
            index22[i2Length2] = (char) index3Capacity2;
            index2Capacity2 = i + 32;
            i2Length2++;
            iStart2 = iStart;
            index1Length = index1Length2;
            index3Capacity3 = index3Capacity;
            index16Capacity3 = index16Capacity;
            iLimit2 = iLimit;
            i2Length = fastIndexLength;
            index23 = index22;
        }
        int fastIndexLength2 = i2Length;
        char[] index24 = index23;
        if (this.index3NullOffset < 0) {
            this.index3NullOffset = 32767;
        }
        if (indexLength >= 32799) {
            throw new IndexOutOfBoundsException("The trie data exceeds limitations of the data structure.");
        }
        int blockLength = 32;
        int i1 = fastIndexLength2;
        int i6 = 0;
        while (i6 < i2Length2) {
            if (i2Length2 - i6 >= blockLength) {
                index2 = index24;
                n = mixedBlocks.findBlock(this.index16, index2, i6);
            } else {
                index2 = index24;
                blockLength = i2Length2 - i6;
                n = findSameBlock(this.index16, index3Start, indexLength, index2, i6, blockLength);
            }
            if (n >= 0) {
                i2 = n;
            } else {
                if (indexLength == index3Start) {
                    n2 = 0;
                } else {
                    n2 = getOverlap(this.index16, indexLength, index2, i6, blockLength);
                }
                i2 = indexLength - n2;
                int prevIndexLength3 = indexLength;
                while (n2 < blockLength) {
                    this.index16[indexLength] = index2[n2 + i6];
                    indexLength++;
                    n2++;
                }
                mixedBlocks.extend(this.index16, index3Start, prevIndexLength3, indexLength);
            }
            this.index16[i1] = (char) i2;
            i6 += blockLength;
            index24 = index2;
            i1++;
        }
        return indexLength;
    }

    private int compactTrie(int fastILimit) {
        this.highValue = get(1114111);
        int realHighStart = (findHighStart() + 511) & (-512);
        if (realHighStart == 1114112) {
            this.highValue = this.initialValue;
        }
        int fastLimit = fastILimit << 4;
        if (realHighStart < fastLimit) {
            for (int i = realHighStart >> 4; i < fastILimit; i++) {
                this.flags[i] = 0;
                this.index[i] = this.highValue;
            }
            this.highStart = fastLimit;
        } else {
            this.highStart = realHighStart;
        }
        int[] asciiData = new int[128];
        for (int i2 = 0; i2 < 128; i2++) {
            asciiData[i2] = get(i2);
        }
        AllSameBlocks allSameBlocks = new AllSameBlocks();
        int newDataCapacity = compactWholeDataBlocks(fastILimit, allSameBlocks);
        int[] newData = Arrays.copyOf(asciiData, newDataCapacity);
        int dataNullIndex = allSameBlocks.findMostUsed();
        MixedBlocks mixedBlocks = new MixedBlocks();
        int newDataLength = compactData(fastILimit, newData, dataNullIndex, mixedBlocks);
        this.data = newData;
        this.dataLength = newDataLength;
        if (this.dataLength > 262159) {
            throw new IndexOutOfBoundsException("The trie data exceeds limitations of the data structure.");
        }
        if (dataNullIndex >= 0) {
            this.dataNullOffset = this.index[dataNullIndex];
            this.initialValue = this.data[this.dataNullOffset];
        } else {
            this.dataNullOffset = 1048575;
        }
        int indexLength = compactIndex(fastILimit, mixedBlocks);
        this.highStart = realHighStart;
        return indexLength;
    }

    private CodePointTrie build(CodePointTrie.Type type, CodePointTrie.ValueWidth valueWidth) {
        char[] trieIndex;
        switch (valueWidth) {
            case BITS_32:
                break;
            case BITS_16:
                maskValues(DateTimePatternGenerator.MATCH_ALL_FIELDS_LENGTH);
                break;
            case BITS_8:
                maskValues(255);
                break;
            default:
                throw new IllegalArgumentException();
        }
        int fastLimit = type == CodePointTrie.Type.FAST ? 65536 : 4096;
        int indexLength = compactTrie(fastLimit >> 4);
        if (valueWidth == CodePointTrie.ValueWidth.BITS_32 && (indexLength & 1) != 0) {
            this.index16[indexLength] = 65518;
            indexLength++;
        }
        int length = indexLength * 2;
        if (valueWidth == CodePointTrie.ValueWidth.BITS_16) {
            if (((this.dataLength ^ indexLength) & 1) != 0) {
                int[] iArr = this.data;
                int i = this.dataLength;
                this.dataLength = i + 1;
                iArr[i] = this.errorValue;
            }
            if (this.data[this.dataLength - 1] != this.errorValue || this.data[this.dataLength - 2] != this.highValue) {
                int[] iArr2 = this.data;
                int i2 = this.dataLength;
                this.dataLength = i2 + 1;
                iArr2[i2] = this.highValue;
                int[] iArr3 = this.data;
                int i3 = this.dataLength;
                this.dataLength = i3 + 1;
                iArr3[i3] = this.errorValue;
            }
            int i4 = length + (this.dataLength * 2);
        } else if (valueWidth == CodePointTrie.ValueWidth.BITS_32) {
            if (this.data[this.dataLength - 1] != this.errorValue || this.data[this.dataLength - 2] != this.highValue) {
                if (this.data[this.dataLength - 1] != this.highValue) {
                    int[] iArr4 = this.data;
                    int i5 = this.dataLength;
                    this.dataLength = i5 + 1;
                    iArr4[i5] = this.highValue;
                }
                int[] iArr5 = this.data;
                int i6 = this.dataLength;
                this.dataLength = i6 + 1;
                iArr5[i6] = this.errorValue;
            }
            int i7 = length + (this.dataLength * 4);
        } else {
            int and3 = (this.dataLength + length) & 3;
            if (and3 != 0 || this.data[this.dataLength - 1] != this.errorValue || this.data[this.dataLength - 2] != this.highValue) {
                if (and3 == 3 && this.data[this.dataLength - 1] == this.highValue) {
                    int[] iArr6 = this.data;
                    int i8 = this.dataLength;
                    this.dataLength = i8 + 1;
                    iArr6[i8] = this.errorValue;
                } else {
                    while (and3 != 2) {
                        int[] iArr7 = this.data;
                        int i9 = this.dataLength;
                        this.dataLength = i9 + 1;
                        iArr7[i9] = this.highValue;
                        and3 = (and3 + 1) & 3;
                    }
                    int[] iArr8 = this.data;
                    int i10 = this.dataLength;
                    this.dataLength = i10 + 1;
                    iArr8[i10] = this.highValue;
                    int[] iArr9 = this.data;
                    int i11 = this.dataLength;
                    this.dataLength = i11 + 1;
                    iArr9[i11] = this.errorValue;
                }
            }
            int i12 = length + this.dataLength;
        }
        if (this.highStart <= fastLimit) {
            trieIndex = new char[indexLength];
            int i13 = 0;
            for (int j = 0; j < indexLength; j++) {
                trieIndex[j] = (char) this.index[i13];
                i13 += 4;
            }
        } else {
            char[] trieIndex2 = this.index16;
            if (indexLength == trieIndex2.length) {
                trieIndex = this.index16;
                this.index16 = null;
            } else {
                char[] trieIndex3 = this.index16;
                trieIndex = Arrays.copyOf(trieIndex3, indexLength);
            }
        }
        switch (valueWidth) {
            case BITS_32:
                int[] data32 = Arrays.copyOf(this.data, this.dataLength);
                if (type == CodePointTrie.Type.FAST) {
                    return new CodePointTrie.Fast32(trieIndex, data32, this.highStart, this.index3NullOffset, this.dataNullOffset);
                }
                return new CodePointTrie.Small32(trieIndex, data32, this.highStart, this.index3NullOffset, this.dataNullOffset);
            case BITS_16:
                char[] data16 = new char[this.dataLength];
                for (int i14 = 0; i14 < this.dataLength; i14++) {
                    data16[i14] = (char) this.data[i14];
                }
                if (type == CodePointTrie.Type.FAST) {
                    return new CodePointTrie.Fast16(trieIndex, data16, this.highStart, this.index3NullOffset, this.dataNullOffset);
                }
                return new CodePointTrie.Small16(trieIndex, data16, this.highStart, this.index3NullOffset, this.dataNullOffset);
            case BITS_8:
                byte[] data8 = new byte[this.dataLength];
                for (int i15 = 0; i15 < this.dataLength; i15++) {
                    data8[i15] = (byte) this.data[i15];
                }
                if (type == CodePointTrie.Type.FAST) {
                    return new CodePointTrie.Fast8(trieIndex, data8, this.highStart, this.index3NullOffset, this.dataNullOffset);
                }
                return new CodePointTrie.Small8(trieIndex, data8, this.highStart, this.index3NullOffset, this.dataNullOffset);
            default:
                throw new IllegalArgumentException();
        }
    }
}
