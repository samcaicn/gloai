package java.util;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamField;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.LongBuffer;
import java.util.Spliterator;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;
import java.util.stream.StreamSupport;
import jdk.internal.util.ArraysSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class BitSet implements Cloneable, Serializable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ADDRESS_BITS_PER_WORD = 6;
    private static final int BITS_PER_WORD = 64;
    private static final int BIT_INDEX_MASK = 63;
    private static final long WORD_MASK = -1;
    private static final ObjectStreamField[] serialPersistentFields = {new ObjectStreamField("bits", long[].class)};
    private static final long serialVersionUID = 7997698588986878753L;
    private transient boolean sizeIsSticky;
    private long[] words;
    private transient int wordsInUse;

    /* JADX INFO: Access modifiers changed from: private */
    public static int wordIndex(int bitIndex) {
        return bitIndex >> 6;
    }

    private void checkInvariants() {
    }

    private void recalculateWordsInUse() {
        int i = this.wordsInUse - 1;
        while (i >= 0 && this.words[i] == 0) {
            i--;
        }
        this.wordsInUse = i + 1;
    }

    public BitSet() {
        this.wordsInUse = 0;
        this.sizeIsSticky = $assertionsDisabled;
        initWords(64);
        this.sizeIsSticky = $assertionsDisabled;
    }

    public BitSet(int nbits) {
        this.wordsInUse = 0;
        this.sizeIsSticky = $assertionsDisabled;
        if (nbits < 0) {
            throw new NegativeArraySizeException("nbits < 0: " + nbits);
        }
        initWords(nbits);
        this.sizeIsSticky = true;
    }

    private void initWords(int nbits) {
        this.words = new long[wordIndex(nbits - 1) + 1];
    }

    private BitSet(long[] words) {
        this.wordsInUse = 0;
        this.sizeIsSticky = $assertionsDisabled;
        this.words = words;
        this.wordsInUse = words.length;
        checkInvariants();
    }

    public static BitSet valueOf(long[] longs) {
        int n = longs.length;
        while (n > 0 && longs[n - 1] == 0) {
            n--;
        }
        return new BitSet(Arrays.copyOf(longs, n));
    }

    public static BitSet valueOf(LongBuffer lb) {
        LongBuffer lb2 = lb.slice();
        int n = lb2.remaining();
        while (n > 0 && lb2.get(n - 1) == 0) {
            n--;
        }
        long[] words = new long[n];
        lb2.get(words);
        return new BitSet(words);
    }

    public static BitSet valueOf(byte[] bytes) {
        return valueOf(ByteBuffer.wrap(bytes));
    }

    public static BitSet valueOf(ByteBuffer bb) {
        ByteBuffer bb2 = bb.slice().order(ByteOrder.LITTLE_ENDIAN);
        int n = bb2.remaining();
        while (n > 0 && bb2.get(n - 1) == 0) {
            n--;
        }
        long[] words = new long[(n + 7) / 8];
        bb2.limit(n);
        int i = 0;
        while (bb2.remaining() >= 8) {
            words[i] = bb2.getLong();
            i++;
        }
        int remaining = bb2.remaining();
        for (int j = 0; j < remaining; j++) {
            words[i] = words[i] | ((bb2.get() & 255) << (j * 8));
        }
        return new BitSet(words);
    }

    public byte[] toByteArray() {
        int n = this.wordsInUse;
        if (n == 0) {
            return new byte[0];
        }
        int len = (n - 1) * 8;
        for (long x = this.words[n - 1]; x != 0; x >>>= 8) {
            len++;
        }
        byte[] bytes = new byte[len];
        ByteBuffer bb = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN);
        for (int i = 0; i < n - 1; i++) {
            bb.putLong(this.words[i]);
        }
        for (long x2 = this.words[n - 1]; x2 != 0; x2 >>>= 8) {
            bb.put((byte) (255 & x2));
        }
        return bytes;
    }

    public long[] toLongArray() {
        return Arrays.copyOf(this.words, this.wordsInUse);
    }

    private void ensureCapacity(int wordsRequired) {
        if (this.words.length < wordsRequired) {
            int request = Math.max(this.words.length * 2, wordsRequired);
            this.words = Arrays.copyOf(this.words, request);
            this.sizeIsSticky = $assertionsDisabled;
        }
    }

    private void expandTo(int wordIndex) {
        int wordsRequired = wordIndex + 1;
        if (this.wordsInUse < wordsRequired) {
            ensureCapacity(wordsRequired);
            this.wordsInUse = wordsRequired;
        }
    }

    private static void checkRange(int fromIndex, int toIndex) {
        if (fromIndex < 0) {
            throw new IndexOutOfBoundsException("fromIndex < 0: " + fromIndex);
        }
        if (toIndex < 0) {
            throw new IndexOutOfBoundsException("toIndex < 0: " + toIndex);
        }
        if (fromIndex > toIndex) {
            throw new IndexOutOfBoundsException("fromIndex: " + fromIndex + " > toIndex: " + toIndex);
        }
    }

    public void flip(int bitIndex) {
        if (bitIndex < 0) {
            throw new IndexOutOfBoundsException("bitIndex < 0: " + bitIndex);
        }
        int wordIndex = wordIndex(bitIndex);
        expandTo(wordIndex);
        long[] jArr = this.words;
        jArr[wordIndex] = jArr[wordIndex] ^ (1 << bitIndex);
        recalculateWordsInUse();
        checkInvariants();
    }

    public void flip(int fromIndex, int toIndex) {
        checkRange(fromIndex, toIndex);
        if (fromIndex == toIndex) {
            return;
        }
        int startWordIndex = wordIndex(fromIndex);
        int endWordIndex = wordIndex(toIndex - 1);
        expandTo(endWordIndex);
        long firstWordMask = (-1) << fromIndex;
        long lastWordMask = (-1) >>> (-toIndex);
        if (startWordIndex == endWordIndex) {
            long[] jArr = this.words;
            jArr[startWordIndex] = jArr[startWordIndex] ^ (firstWordMask & lastWordMask);
        } else {
            long[] jArr2 = this.words;
            jArr2[startWordIndex] = jArr2[startWordIndex] ^ firstWordMask;
            for (int i = startWordIndex + 1; i < endWordIndex; i++) {
                long[] jArr3 = this.words;
                jArr3[i] = ~jArr3[i];
            }
            long[] jArr4 = this.words;
            jArr4[endWordIndex] = jArr4[endWordIndex] ^ lastWordMask;
        }
        recalculateWordsInUse();
        checkInvariants();
    }

    public void set(int bitIndex) {
        if (bitIndex < 0) {
            throw new IndexOutOfBoundsException("bitIndex < 0: " + bitIndex);
        }
        int wordIndex = wordIndex(bitIndex);
        expandTo(wordIndex);
        long[] jArr = this.words;
        jArr[wordIndex] = jArr[wordIndex] | (1 << bitIndex);
        checkInvariants();
    }

    public void set(int bitIndex, boolean value) {
        if (value) {
            set(bitIndex);
        } else {
            clear(bitIndex);
        }
    }

    public void set(int fromIndex, int toIndex) {
        checkRange(fromIndex, toIndex);
        if (fromIndex == toIndex) {
            return;
        }
        int startWordIndex = wordIndex(fromIndex);
        int endWordIndex = wordIndex(toIndex - 1);
        expandTo(endWordIndex);
        long firstWordMask = (-1) << fromIndex;
        long lastWordMask = (-1) >>> (-toIndex);
        if (startWordIndex == endWordIndex) {
            long[] jArr = this.words;
            jArr[startWordIndex] = jArr[startWordIndex] | (firstWordMask & lastWordMask);
        } else {
            long[] jArr2 = this.words;
            jArr2[startWordIndex] = jArr2[startWordIndex] | firstWordMask;
            for (int i = startWordIndex + 1; i < endWordIndex; i++) {
                this.words[i] = -1;
            }
            long[] jArr3 = this.words;
            jArr3[endWordIndex] = jArr3[endWordIndex] | lastWordMask;
        }
        checkInvariants();
    }

    public void set(int fromIndex, int toIndex, boolean value) {
        if (value) {
            set(fromIndex, toIndex);
        } else {
            clear(fromIndex, toIndex);
        }
    }

    public void clear(int bitIndex) {
        if (bitIndex < 0) {
            throw new IndexOutOfBoundsException("bitIndex < 0: " + bitIndex);
        }
        int wordIndex = wordIndex(bitIndex);
        if (wordIndex >= this.wordsInUse) {
            return;
        }
        long[] jArr = this.words;
        jArr[wordIndex] = jArr[wordIndex] & (~(1 << bitIndex));
        recalculateWordsInUse();
        checkInvariants();
    }

    public void clear(int fromIndex, int toIndex) {
        int startWordIndex;
        checkRange(fromIndex, toIndex);
        if (fromIndex == toIndex || (startWordIndex = wordIndex(fromIndex)) >= this.wordsInUse) {
            return;
        }
        int endWordIndex = wordIndex(toIndex - 1);
        if (endWordIndex >= this.wordsInUse) {
            toIndex = length();
            endWordIndex = this.wordsInUse - 1;
        }
        long firstWordMask = (-1) << fromIndex;
        long lastWordMask = (-1) >>> (-toIndex);
        if (startWordIndex == endWordIndex) {
            long[] jArr = this.words;
            jArr[startWordIndex] = jArr[startWordIndex] & (~(firstWordMask & lastWordMask));
        } else {
            long[] jArr2 = this.words;
            jArr2[startWordIndex] = jArr2[startWordIndex] & (~firstWordMask);
            for (int i = startWordIndex + 1; i < endWordIndex; i++) {
                this.words[i] = 0;
            }
            long[] jArr3 = this.words;
            jArr3[endWordIndex] = jArr3[endWordIndex] & (~lastWordMask);
        }
        recalculateWordsInUse();
        checkInvariants();
    }

    public void clear() {
        while (this.wordsInUse > 0) {
            long[] jArr = this.words;
            int i = this.wordsInUse - 1;
            this.wordsInUse = i;
            jArr[i] = 0;
        }
    }

    public boolean get(int bitIndex) {
        if (bitIndex < 0) {
            throw new IndexOutOfBoundsException("bitIndex < 0: " + bitIndex);
        }
        checkInvariants();
        int wordIndex = wordIndex(bitIndex);
        if (wordIndex >= this.wordsInUse || (this.words[wordIndex] & (1 << bitIndex)) == 0) {
            return $assertionsDisabled;
        }
        return true;
    }

    public BitSet get(int fromIndex, int toIndex) {
        int toIndex2 = toIndex;
        checkRange(fromIndex, toIndex);
        checkInvariants();
        int len = length();
        boolean wordAligned = $assertionsDisabled;
        if (len <= fromIndex || fromIndex == toIndex2) {
            return new BitSet(0);
        }
        if (toIndex2 > len) {
            toIndex2 = len;
        }
        BitSet result = new BitSet(toIndex2 - fromIndex);
        int targetWords = wordIndex((toIndex2 - fromIndex) - 1) + 1;
        int sourceIndex = wordIndex(fromIndex);
        if ((fromIndex & BIT_INDEX_MASK) == 0) {
            wordAligned = true;
        }
        int i = 0;
        while (i < targetWords - 1) {
            result.words[i] = wordAligned ? this.words[sourceIndex] : (this.words[sourceIndex] >>> fromIndex) | (this.words[sourceIndex + 1] << (-fromIndex));
            i++;
            sourceIndex++;
        }
        long lastWordMask = (-1) >>> (-toIndex2);
        result.words[targetWords - 1] = ((toIndex2 + (-1)) & BIT_INDEX_MASK) < (fromIndex & BIT_INDEX_MASK) ? (this.words[sourceIndex] >>> fromIndex) | ((this.words[sourceIndex + 1] & lastWordMask) << (-fromIndex)) : (this.words[sourceIndex] & lastWordMask) >>> fromIndex;
        result.wordsInUse = targetWords;
        result.recalculateWordsInUse();
        result.checkInvariants();
        return result;
    }

    public int nextSetBit(int fromIndex) {
        if (fromIndex < 0) {
            throw new IndexOutOfBoundsException("fromIndex < 0: " + fromIndex);
        }
        checkInvariants();
        int u = wordIndex(fromIndex);
        if (u >= this.wordsInUse) {
            return -1;
        }
        long word = this.words[u] & ((-1) << fromIndex);
        while (word == 0) {
            u++;
            if (u == this.wordsInUse) {
                return -1;
            }
            word = this.words[u];
        }
        return (u * 64) + Long.numberOfTrailingZeros(word);
    }

    public int nextClearBit(int fromIndex) {
        if (fromIndex < 0) {
            throw new IndexOutOfBoundsException("fromIndex < 0: " + fromIndex);
        }
        checkInvariants();
        int u = wordIndex(fromIndex);
        if (u >= this.wordsInUse) {
            return fromIndex;
        }
        long word = (~this.words[u]) & ((-1) << fromIndex);
        while (word == 0) {
            u++;
            if (u == this.wordsInUse) {
                return this.wordsInUse * 64;
            }
            word = ~this.words[u];
        }
        return (u * 64) + Long.numberOfTrailingZeros(word);
    }

    public int previousSetBit(int fromIndex) {
        if (fromIndex < 0) {
            if (fromIndex == -1) {
                return -1;
            }
            throw new IndexOutOfBoundsException("fromIndex < -1: " + fromIndex);
        }
        checkInvariants();
        int u = wordIndex(fromIndex);
        if (u >= this.wordsInUse) {
            return length() - 1;
        }
        long word = this.words[u] & ((-1) >>> (-(fromIndex + 1)));
        while (word == 0) {
            int u2 = u - 1;
            if (u == 0) {
                return -1;
            }
            word = this.words[u2];
            u = u2;
        }
        return (((u + 1) * 64) - 1) - Long.numberOfLeadingZeros(word);
    }

    public int previousClearBit(int fromIndex) {
        if (fromIndex < 0) {
            if (fromIndex == -1) {
                return -1;
            }
            throw new IndexOutOfBoundsException("fromIndex < -1: " + fromIndex);
        }
        checkInvariants();
        int u = wordIndex(fromIndex);
        if (u >= this.wordsInUse) {
            return fromIndex;
        }
        long word = (~this.words[u]) & ((-1) >>> (-(fromIndex + 1)));
        while (word == 0) {
            int u2 = u - 1;
            if (u == 0) {
                return -1;
            }
            word = ~this.words[u2];
            u = u2;
        }
        return (((u + 1) * 64) - 1) - Long.numberOfLeadingZeros(word);
    }

    public int length() {
        if (this.wordsInUse == 0) {
            return 0;
        }
        return ((this.wordsInUse - 1) * 64) + (64 - Long.numberOfLeadingZeros(this.words[this.wordsInUse - 1]));
    }

    public boolean isEmpty() {
        if (this.wordsInUse == 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    public boolean intersects(BitSet set) {
        for (int i = Math.min(this.wordsInUse, set.wordsInUse) - 1; i >= 0; i--) {
            if ((this.words[i] & set.words[i]) != 0) {
                return true;
            }
        }
        return $assertionsDisabled;
    }

    public int cardinality() {
        int sum = 0;
        for (int i = 0; i < this.wordsInUse; i++) {
            sum += Long.bitCount(this.words[i]);
        }
        return sum;
    }

    public void and(BitSet set) {
        if (this == set) {
            return;
        }
        while (this.wordsInUse > set.wordsInUse) {
            long[] jArr = this.words;
            int i = this.wordsInUse - 1;
            this.wordsInUse = i;
            jArr[i] = 0;
        }
        for (int i2 = 0; i2 < this.wordsInUse; i2++) {
            long[] jArr2 = this.words;
            jArr2[i2] = jArr2[i2] & set.words[i2];
        }
        recalculateWordsInUse();
        checkInvariants();
    }

    public void or(BitSet set) {
        if (this == set) {
            return;
        }
        int wordsInCommon = Math.min(this.wordsInUse, set.wordsInUse);
        if (this.wordsInUse < set.wordsInUse) {
            ensureCapacity(set.wordsInUse);
            this.wordsInUse = set.wordsInUse;
        }
        for (int i = 0; i < wordsInCommon; i++) {
            long[] jArr = this.words;
            jArr[i] = jArr[i] | set.words[i];
        }
        int i2 = set.wordsInUse;
        if (wordsInCommon < i2) {
            System.arraycopy((Object) set.words, wordsInCommon, (Object) this.words, wordsInCommon, this.wordsInUse - wordsInCommon);
        }
        checkInvariants();
    }

    public void xor(BitSet set) {
        int wordsInCommon = Math.min(this.wordsInUse, set.wordsInUse);
        if (this.wordsInUse < set.wordsInUse) {
            ensureCapacity(set.wordsInUse);
            this.wordsInUse = set.wordsInUse;
        }
        for (int i = 0; i < wordsInCommon; i++) {
            long[] jArr = this.words;
            jArr[i] = jArr[i] ^ set.words[i];
        }
        int i2 = set.wordsInUse;
        if (wordsInCommon < i2) {
            System.arraycopy((Object) set.words, wordsInCommon, (Object) this.words, wordsInCommon, set.wordsInUse - wordsInCommon);
        }
        recalculateWordsInUse();
        checkInvariants();
    }

    public void andNot(BitSet set) {
        for (int i = Math.min(this.wordsInUse, set.wordsInUse) - 1; i >= 0; i--) {
            long[] jArr = this.words;
            jArr[i] = jArr[i] & (~set.words[i]);
        }
        recalculateWordsInUse();
        checkInvariants();
    }

    public int hashCode() {
        long h = 1234;
        int i = this.wordsInUse;
        while (true) {
            i--;
            if (i >= 0) {
                h ^= this.words[i] * (i + 1);
            } else {
                return (int) ((h >> 32) ^ h);
            }
        }
    }

    public int size() {
        return this.words.length * 64;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitSet)) {
            return $assertionsDisabled;
        }
        BitSet set = (BitSet) obj;
        if (this == obj) {
            return true;
        }
        checkInvariants();
        set.checkInvariants();
        if (this.wordsInUse != set.wordsInUse) {
            return $assertionsDisabled;
        }
        for (int i = 0; i < this.wordsInUse; i++) {
            if (this.words[i] != set.words[i]) {
                return $assertionsDisabled;
            }
        }
        return true;
    }

    public Object clone() {
        if (!this.sizeIsSticky) {
            trimToSize();
        }
        try {
            BitSet result = (BitSet) super.clone();
            result.words = (long[]) this.words.clone();
            result.checkInvariants();
            return result;
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    private void trimToSize() {
        if (this.wordsInUse != this.words.length) {
            this.words = Arrays.copyOf(this.words, this.wordsInUse);
            checkInvariants();
        }
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        checkInvariants();
        if (!this.sizeIsSticky) {
            trimToSize();
        }
        ObjectOutputStream.PutField fields = s.putFields();
        fields.put("bits", this.words);
        s.writeFields();
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0029, code lost:
    
        if (r6.words[r6.words.length - 1] == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void readObject(java.io.ObjectInputStream r7) throws java.io.IOException, java.lang.ClassNotFoundException {
        /*
            r6 = this;
            java.io.ObjectInputStream$GetField r0 = r7.readFields()
            java.lang.String r1 = "bits"
            r2 = 0
            java.lang.Object r1 = r0.get(r1, r2)
            long[] r1 = (long[]) r1
            r6.words = r1
            long[] r1 = r6.words
            int r1 = r1.length
            r6.wordsInUse = r1
            r6.recalculateWordsInUse()
            long[] r1 = r6.words
            int r1 = r1.length
            if (r1 <= 0) goto L2c
            long[] r1 = r6.words
            long[] r2 = r6.words
            int r2 = r2.length
            r3 = 1
            int r2 = r2 - r3
            r1 = r1[r2]
            r4 = 0
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto L2c
            goto L2d
        L2c:
            r3 = 0
        L2d:
            r6.sizeIsSticky = r3
            r6.checkInvariants()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.BitSet.readObject(java.io.ObjectInputStream):void");
    }

    public String toString() {
        checkInvariants();
        int numBits = this.wordsInUse > 128 ? cardinality() : this.wordsInUse * 64;
        int initialCapacity = numBits <= 357913939 ? (numBits * 6) + 2 : ArraysSupport.SOFT_MAX_ARRAY_LENGTH;
        StringBuilder b = new StringBuilder(initialCapacity);
        b.append('{');
        int i = nextSetBit(0);
        if (i != -1) {
            b.append(i);
            while (true) {
                int i2 = i + 1;
                if (i2 < 0) {
                    break;
                }
                int nextSetBit = nextSetBit(i2);
                i = nextSetBit;
                if (nextSetBit < 0) {
                    break;
                }
                int endOfRun = nextClearBit(i);
                do {
                    b.append(", ").append(i);
                    i++;
                } while (i != endOfRun);
            }
        }
        b.append('}');
        return b.toString();
    }

    /* renamed from: java.util.BitSet$1BitSetSpliterator, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    class C1BitSetSpliterator implements Spliterator.OfInt {
        private int est;
        private int fence;
        private int index;
        private boolean root;

        C1BitSetSpliterator(int origin, int fence, int est, boolean root) {
            this.index = origin;
            this.fence = fence;
            this.est = est;
            this.root = root;
        }

        private int getFence() {
            int hi = this.fence;
            if (hi >= 0) {
                return hi;
            }
            int i = BitSet.this.wordsInUse < BitSet.wordIndex(Integer.MAX_VALUE) ? BitSet.this.wordsInUse << 6 : Integer.MAX_VALUE;
            this.fence = i;
            int hi2 = i;
            this.est = BitSet.this.cardinality();
            this.index = BitSet.this.nextSetBit(0);
            return hi2;
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive
        public boolean tryAdvance(IntConsumer action) {
            Objects.requireNonNull(action);
            int hi = getFence();
            int i = this.index;
            if (i < 0 || i >= hi) {
                if (i == Integer.MAX_VALUE && hi == Integer.MAX_VALUE) {
                    this.index = -1;
                    action.accept(Integer.MAX_VALUE);
                    return true;
                }
                return BitSet.$assertionsDisabled;
            }
            this.index = BitSet.this.nextSetBit(i + 1, BitSet.wordIndex(hi - 1));
            action.accept(i);
            return true;
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive
        public void forEachRemaining(IntConsumer action) {
            Objects.requireNonNull(action);
            int hi = getFence();
            int u = this.index;
            this.index = -1;
            if (u >= 0 && u < hi) {
                int i = u + 1;
                action.accept(u);
                int u2 = BitSet.wordIndex(i);
                int v = BitSet.wordIndex(hi - 1);
                loop0: while (u2 <= v && i <= hi) {
                    long word = BitSet.this.words[u2] & ((-1) << i);
                    while (word != 0) {
                        int i2 = (u2 << 6) + Long.numberOfTrailingZeros(word);
                        if (i2 >= hi) {
                            u = i2;
                            break loop0;
                        } else {
                            word &= ~(1 << i2);
                            action.accept(i2);
                        }
                    }
                    u2++;
                    i = u2 << 6;
                }
                u = i;
            }
            if (u == Integer.MAX_VALUE && hi == Integer.MAX_VALUE) {
                action.accept(Integer.MAX_VALUE);
            }
        }

        @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
        public Spliterator.OfInt trySplit() {
            int hi = getFence();
            int lo = this.index;
            if (lo < 0) {
                return null;
            }
            int i = Integer.MAX_VALUE;
            if (hi < Integer.MAX_VALUE || !BitSet.this.get(Integer.MAX_VALUE)) {
                i = BitSet.this.previousSetBit(hi - 1) + 1;
            }
            this.fence = i;
            int hi2 = i;
            int mid = (lo + hi2) >>> 1;
            if (lo >= mid) {
                return null;
            }
            this.index = BitSet.this.nextSetBit(mid, BitSet.wordIndex(hi2 - 1));
            this.root = BitSet.$assertionsDisabled;
            BitSet bitSet = BitSet.this;
            int i2 = this.est >>> 1;
            this.est = i2;
            return new C1BitSetSpliterator(lo, mid, i2, BitSet.$assertionsDisabled);
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            getFence();
            return this.est;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return (this.root ? 64 : 0) | 16 | 1 | 4;
        }

        @Override // java.util.Spliterator
        public Comparator<? super Integer> getComparator() {
            return null;
        }
    }

    public IntStream stream() {
        return StreamSupport.intStream(new C1BitSetSpliterator(0, -1, 0, true), $assertionsDisabled);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int nextSetBit(int fromIndex, int toWordIndex) {
        int u = wordIndex(fromIndex);
        if (u > toWordIndex) {
            return -1;
        }
        long word = this.words[u] & ((-1) << fromIndex);
        while (word == 0) {
            u++;
            if (u > toWordIndex) {
                return -1;
            }
            word = this.words[u];
        }
        return (u * 64) + Long.numberOfTrailingZeros(word);
    }
}
