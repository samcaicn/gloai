package android.icu.impl.coll;

import android.icu.impl.Trie2_32;
import android.icu.util.BytesTrie;
import android.icu.util.CharsTrie;
import android.icu.util.ICUException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class CollationIterator {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected static final long NO_CP_AND_CE32 = -4294967104L;
    private CEBuffer ceBuffer;
    private int cesIndex;
    protected final CollationData data;
    private boolean isNumeric;
    private int numCpFwd;
    private SkippedState skipped;
    protected final Trie2_32 trie;

    protected abstract void backwardNumCodePoints(int i);

    protected abstract void forwardNumCodePoints(int i);

    public abstract int getOffset();

    public abstract int nextCodePoint();

    public abstract int previousCodePoint();

    public abstract void resetToOffset(int i);

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class CEBuffer {
        private static final int INITIAL_CAPACITY = 40;
        int length = 0;
        private long[] buffer = new long[40];

        CEBuffer() {
        }

        void append(long ce) {
            if (this.length >= 40) {
                ensureAppendCapacity(1);
            }
            long[] jArr = this.buffer;
            int i = this.length;
            this.length = i + 1;
            jArr[i] = ce;
        }

        void appendUnsafe(long ce) {
            long[] jArr = this.buffer;
            int i = this.length;
            this.length = i + 1;
            jArr[i] = ce;
        }

        void ensureAppendCapacity(int appCap) {
            int capacity = this.buffer.length;
            if (this.length + appCap <= capacity) {
                return;
            }
            do {
                if (capacity < 1000) {
                    capacity *= 4;
                } else {
                    capacity *= 2;
                }
            } while (capacity < this.length + appCap);
            long[] newBuffer = new long[capacity];
            System.arraycopy(this.buffer, 0, newBuffer, 0, this.length);
            this.buffer = newBuffer;
        }

        void incLength() {
            if (this.length >= 40) {
                ensureAppendCapacity(1);
            }
            this.length++;
        }

        long set(int i, long ce) {
            this.buffer[i] = ce;
            return ce;
        }

        long get(int i) {
            return this.buffer[i];
        }

        long[] getCEs() {
            return this.buffer;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class SkippedState {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private int pos;
        private int skipLengthAtMatch;
        private final StringBuilder oldBuffer = new StringBuilder();
        private final StringBuilder newBuffer = new StringBuilder();
        private CharsTrie.State state = new CharsTrie.State();

        SkippedState() {
        }

        void clear() {
            this.oldBuffer.setLength(0);
            this.pos = 0;
        }

        boolean isEmpty() {
            return this.oldBuffer.length() == 0;
        }

        boolean hasNext() {
            return this.pos < this.oldBuffer.length();
        }

        int next() {
            int c = this.oldBuffer.codePointAt(this.pos);
            this.pos += Character.charCount(c);
            return c;
        }

        void incBeyond() {
            this.pos++;
        }

        int backwardNumCodePoints(int n) {
            int length = this.oldBuffer.length();
            int beyond = this.pos - length;
            if (beyond > 0) {
                if (beyond >= n) {
                    this.pos -= n;
                    return n;
                }
                this.pos = this.oldBuffer.offsetByCodePoints(length, beyond - n);
                return beyond;
            }
            this.pos = this.oldBuffer.offsetByCodePoints(this.pos, -n);
            return 0;
        }

        void setFirstSkipped(int c) {
            this.skipLengthAtMatch = 0;
            this.newBuffer.setLength(0);
            this.newBuffer.appendCodePoint(c);
        }

        void skip(int c) {
            this.newBuffer.appendCodePoint(c);
        }

        void recordMatch() {
            this.skipLengthAtMatch = this.newBuffer.length();
        }

        void replaceMatch() {
            int oldLength = this.oldBuffer.length();
            if (this.pos > oldLength) {
                this.pos = oldLength;
            }
            this.oldBuffer.delete(0, this.pos).insert(0, this.newBuffer, 0, this.skipLengthAtMatch);
            this.pos = 0;
        }

        void saveTrieState(CharsTrie trie) {
            trie.saveState(this.state);
        }

        void resetToTrieState(CharsTrie trie) {
            trie.resetToState(this.state);
        }
    }

    public CollationIterator(CollationData d) {
        this.trie = d.trie;
        this.data = d;
        this.numCpFwd = -1;
        this.isNumeric = false;
        this.ceBuffer = null;
    }

    public CollationIterator(CollationData d, boolean numeric) {
        this.trie = d.trie;
        this.data = d;
        this.numCpFwd = -1;
        this.isNumeric = numeric;
        this.ceBuffer = new CEBuffer();
    }

    public boolean equals(Object other) {
        if (other == null || !getClass().equals(other.getClass())) {
            return false;
        }
        CollationIterator o = (CollationIterator) other;
        if (this.ceBuffer.length != o.ceBuffer.length || this.cesIndex != o.cesIndex || this.numCpFwd != o.numCpFwd || this.isNumeric != o.isNumeric) {
            return false;
        }
        for (int i = 0; i < this.ceBuffer.length; i++) {
            if (this.ceBuffer.get(i) != o.ceBuffer.get(i)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return 0;
    }

    public final long nextCE() {
        CollationData d;
        if (this.cesIndex < this.ceBuffer.length) {
            CEBuffer cEBuffer = this.ceBuffer;
            int i = this.cesIndex;
            this.cesIndex = i + 1;
            return cEBuffer.get(i);
        }
        this.ceBuffer.incLength();
        long cAndCE32 = handleNextCE32();
        int c = (int) (cAndCE32 >> 32);
        int ce32 = (int) cAndCE32;
        int t = ce32 & 255;
        if (t < 192) {
            CEBuffer cEBuffer2 = this.ceBuffer;
            int i2 = this.cesIndex;
            this.cesIndex = i2 + 1;
            return cEBuffer2.set(i2, ((ce32 & 65280) << 16) | (((-65536) & ce32) << 32) | (t << 8));
        }
        if (t == 192) {
            if (c < 0) {
                CEBuffer cEBuffer3 = this.ceBuffer;
                int i3 = this.cesIndex;
                this.cesIndex = i3 + 1;
                return cEBuffer3.set(i3, Collation.NO_CE);
            }
            d = this.data.base;
            ce32 = d.getCE32(c);
            t = ce32 & 255;
            if (t < 192) {
                CEBuffer cEBuffer4 = this.ceBuffer;
                int i4 = this.cesIndex;
                this.cesIndex = i4 + 1;
                return cEBuffer4.set(i4, ((ce32 & 65280) << 16) | (((-65536) & ce32) << 32) | (t << 8));
            }
        } else {
            d = this.data;
        }
        if (t == 193) {
            CEBuffer cEBuffer5 = this.ceBuffer;
            int i5 = this.cesIndex;
            this.cesIndex = i5 + 1;
            return cEBuffer5.set(i5, ((ce32 - t) << 32) | 83887360);
        }
        return nextCEFromCE32(d, c, ce32);
    }

    public final int fetchCEs() {
        while (nextCE() != Collation.NO_CE) {
            this.cesIndex = this.ceBuffer.length;
        }
        return this.ceBuffer.length;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void setCurrentCE(long ce) {
        this.ceBuffer.set(this.cesIndex - 1, ce);
    }

    public final long previousCE(UVector32 offsets) {
        CollationData d;
        if (this.ceBuffer.length > 0) {
            CEBuffer cEBuffer = this.ceBuffer;
            CEBuffer cEBuffer2 = this.ceBuffer;
            int i = cEBuffer2.length - 1;
            cEBuffer2.length = i;
            return cEBuffer.get(i);
        }
        offsets.removeAllElements();
        int limitOffset = getOffset();
        int c = previousCodePoint();
        if (c < 0) {
            return Collation.NO_CE;
        }
        if (this.data.isUnsafeBackward(c, this.isNumeric)) {
            return previousCEUnsafe(c, offsets);
        }
        int ce32 = this.data.getCE32(c);
        if (ce32 == 192) {
            d = this.data.base;
            ce32 = d.getCE32(c);
        } else {
            d = this.data;
        }
        if (Collation.isSimpleOrLongCE32(ce32)) {
            return Collation.ceFromCE32(ce32);
        }
        appendCEsFromCE32(d, c, ce32, false);
        if (this.ceBuffer.length > 1) {
            offsets.addElement(getOffset());
            while (offsets.size() <= this.ceBuffer.length) {
                offsets.addElement(limitOffset);
            }
        }
        CEBuffer cEBuffer3 = this.ceBuffer;
        CEBuffer cEBuffer4 = this.ceBuffer;
        int i2 = cEBuffer4.length - 1;
        cEBuffer4.length = i2;
        return cEBuffer3.get(i2);
    }

    public final int getCEsLength() {
        return this.ceBuffer.length;
    }

    public final long getCE(int i) {
        return this.ceBuffer.get(i);
    }

    public final long[] getCEs() {
        return this.ceBuffer.getCEs();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void clearCEs() {
        this.ceBuffer.length = 0;
        this.cesIndex = 0;
    }

    public final void clearCEsIfNoneRemaining() {
        if (this.cesIndex == this.ceBuffer.length) {
            clearCEs();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void reset() {
        this.ceBuffer.length = 0;
        this.cesIndex = 0;
        if (this.skipped != null) {
            this.skipped.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void reset(boolean numeric) {
        if (this.ceBuffer == null) {
            this.ceBuffer = new CEBuffer();
        }
        reset();
        this.isNumeric = numeric;
    }

    protected long handleNextCE32() {
        int c = nextCodePoint();
        return c < 0 ? NO_CP_AND_CE32 : makeCodePointAndCE32Pair(c, this.data.getCE32(c));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long makeCodePointAndCE32Pair(int c, int ce32) {
        return (c << 32) | (ce32 & 4294967295L);
    }

    protected char handleGetTrailSurrogate() {
        return (char) 0;
    }

    protected boolean forbidSurrogateCodePoints() {
        return false;
    }

    protected int getDataCE32(int c) {
        return this.data.getCE32(c);
    }

    protected int getCE32FromBuilderData(int ce32) {
        throw new ICUException("internal program error: should be unreachable");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0001 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0146 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void appendCEsFromCE32(android.icu.impl.coll.CollationData r12, int r13, int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.coll.CollationIterator.appendCEsFromCE32(android.icu.impl.coll.CollationData, int, int, boolean):void");
    }

    private static final boolean isSurrogate(int c) {
        return (c & (-2048)) == 55296;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final boolean isLeadSurrogate(int c) {
        return (c & (-1024)) == 55296;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final boolean isTrailSurrogate(int c) {
        return (c & (-1024)) == 56320;
    }

    private final long nextCEFromCE32(CollationData d, int c, int ce32) {
        this.ceBuffer.length--;
        appendCEsFromCE32(d, c, ce32, true);
        CEBuffer cEBuffer = this.ceBuffer;
        int i = this.cesIndex;
        this.cesIndex = i + 1;
        return cEBuffer.get(i);
    }

    private final int getCE32FromPrefix(CollationData d, int ce32) {
        BytesTrie.Result match;
        int index = Collation.indexFromCE32(ce32);
        int ce322 = d.getCE32FromContexts(index);
        int lookBehind = 0;
        CharsTrie prefixes = new CharsTrie(d.contexts, index + 2);
        do {
            int c = previousCodePoint();
            if (c < 0) {
                break;
            }
            lookBehind++;
            match = prefixes.nextForCodePoint(c);
            if (match.hasValue()) {
                ce322 = prefixes.getValue();
            }
        } while (match.hasNext());
        forwardNumCodePoints(lookBehind);
        return ce322;
    }

    private final int nextSkippedCodePoint() {
        if (this.skipped != null && this.skipped.hasNext()) {
            return this.skipped.next();
        }
        if (this.numCpFwd == 0) {
            return -1;
        }
        int c = nextCodePoint();
        if (this.skipped != null && !this.skipped.isEmpty() && c >= 0) {
            this.skipped.incBeyond();
        }
        if (this.numCpFwd > 0 && c >= 0) {
            this.numCpFwd--;
        }
        return c;
    }

    private final void backwardNumSkipped(int n) {
        if (this.skipped != null && !this.skipped.isEmpty()) {
            n = this.skipped.backwardNumCodePoints(n);
        }
        backwardNumCodePoints(n);
        if (this.numCpFwd >= 0) {
            this.numCpFwd += n;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x006f, code lost:
    
        if ((r18 & 1024) == 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0073, code lost:
    
        if ((r18 & 256) == 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        if (r1 >= r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0078, code lost:
    
        if (r1 <= 1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007a, code lost:
    
        backwardNumSkipped(r1);
        r2 = nextSkippedCodePoint();
        r13 = r0 - (r1 - 1);
        r14 = 1;
        r15 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0094, code lost:
    
        if (r17.getFCD16(r15) <= 255) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a2, code lost:
    
        return nextCE32FromDiscontiguousContraction(r17, r2, r11, r13, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a3, code lost:
    
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0089, code lost:
    
        r13 = r0;
        r14 = r1;
        r15 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
    
        backwardNumSkipped(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a9, code lost:
    
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int nextCE32FromContraction(android.icu.impl.coll.CollationData r17, int r18, java.lang.CharSequence r19, int r20, int r21, int r22) {
        /*
            r16 = this;
            r6 = r16
            r7 = r18
            r0 = 1
            r1 = 1
            android.icu.util.CharsTrie r2 = new android.icu.util.CharsTrie
            r8 = r19
            r9 = r20
            r2.<init>(r8, r9)
            r10 = r2
            android.icu.impl.coll.CollationIterator$SkippedState r2 = r6.skipped
            if (r2 == 0) goto L21
            android.icu.impl.coll.CollationIterator$SkippedState r2 = r6.skipped
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L21
            android.icu.impl.coll.CollationIterator$SkippedState r2 = r6.skipped
            r2.saveTrieState(r10)
        L21:
            r2 = r22
            android.icu.util.BytesTrie$Result r3 = r10.firstForCodePoint(r2)
            r11 = r21
            r12 = r3
        L2a:
            boolean r3 = r12.hasValue()
            if (r3 == 0) goto L57
            int r3 = r10.getValue()
            boolean r4 = r12.hasNext()
            if (r4 == 0) goto L56
            int r4 = r16.nextSkippedCodePoint()
            r2 = r4
            if (r4 >= 0) goto L42
            goto L56
        L42:
            android.icu.impl.coll.CollationIterator$SkippedState r4 = r6.skipped
            if (r4 == 0) goto L53
            android.icu.impl.coll.CollationIterator$SkippedState r4 = r6.skipped
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L53
            android.icu.impl.coll.CollationIterator$SkippedState r4 = r6.skipped
            r4.saveTrieState(r10)
        L53:
            r1 = 1
            r11 = r3
            goto L66
        L56:
            return r3
        L57:
            android.icu.util.BytesTrie$Result r3 = android.icu.util.BytesTrie.Result.NO_MATCH
            if (r12 == r3) goto L6d
            int r3 = r16.nextSkippedCodePoint()
            r4 = r3
            if (r3 >= 0) goto L63
            goto L6d
        L63:
            r2 = r4
            int r1 = r1 + 1
        L66:
            int r0 = r0 + 1
            android.icu.util.BytesTrie$Result r12 = r10.nextForCodePoint(r2)
            goto L2a
        L6d:
            r3 = r7 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto La6
            r3 = r7 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L77
            if (r1 >= r0) goto La6
        L77:
            r3 = 1
            if (r1 <= r3) goto L89
            r6.backwardNumSkipped(r1)
            int r2 = r16.nextSkippedCodePoint()
            int r3 = r1 + (-1)
            int r0 = r0 - r3
            r1 = 1
            r13 = r0
            r14 = r1
            r15 = r2
            goto L8c
        L89:
            r13 = r0
            r14 = r1
            r15 = r2
        L8c:
            r5 = r17
            int r0 = r5.getFCD16(r15)
            r1 = 255(0xff, float:3.57E-43)
            if (r0 <= r1) goto La3
            r0 = r16
            r1 = r17
            r2 = r10
            r3 = r11
            r4 = r13
            r5 = r15
            int r0 = r0.nextCE32FromDiscontiguousContraction(r1, r2, r3, r4, r5)
            return r0
        La3:
            r0 = r13
            r1 = r14
            r2 = r15
        La6:
            r6.backwardNumSkipped(r1)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.coll.CollationIterator.nextCE32FromContraction(android.icu.impl.coll.CollationData, int, java.lang.CharSequence, int, int, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ac A[EDGE_INSN: B:50:0x00ac->B:28:0x00ac BREAK  A[LOOP:0: B:16:0x0069->B:49:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int nextCE32FromDiscontiguousContraction(android.icu.impl.coll.CollationData r9, android.icu.util.CharsTrie r10, int r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.coll.CollationIterator.nextCE32FromDiscontiguousContraction(android.icu.impl.coll.CollationData, android.icu.util.CharsTrie, int, int, int):int");
    }

    private final long previousCEUnsafe(int c, UVector32 offsets) {
        int c2;
        int numBackward = 1;
        do {
            c2 = previousCodePoint();
            if (c2 < 0) {
                break;
            }
            numBackward++;
        } while (this.data.isUnsafeBackward(c2, this.isNumeric));
        this.numCpFwd = numBackward;
        this.cesIndex = 0;
        int offset = getOffset();
        while (this.numCpFwd > 0) {
            this.numCpFwd--;
            nextCE();
            this.cesIndex = this.ceBuffer.length;
            offsets.addElement(offset);
            offset = getOffset();
            while (offsets.size() < this.ceBuffer.length) {
                offsets.addElement(offset);
            }
        }
        offsets.addElement(offset);
        this.numCpFwd = -1;
        backwardNumCodePoints(numBackward);
        this.cesIndex = 0;
        CEBuffer cEBuffer = this.ceBuffer;
        CEBuffer cEBuffer2 = this.ceBuffer;
        int i = cEBuffer2.length - 1;
        cEBuffer2.length = i;
        return cEBuffer.get(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0072 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void appendNumericCEs(int r8, boolean r9) {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 10
            r2 = 192(0xc0, float:2.69E-43)
            r3 = 1
            if (r9 == 0) goto L45
        Lc:
            char r4 = android.icu.impl.coll.Collation.digitFromCE32(r8)
            r0.append(r4)
            int r5 = r7.numCpFwd
            if (r5 != 0) goto L18
            goto L1e
        L18:
            int r5 = r7.nextCodePoint()
            if (r5 >= 0) goto L20
        L1e:
            r6 = r8
            goto L71
        L20:
            android.icu.impl.coll.CollationData r6 = r7.data
            int r8 = r6.getCE32(r5)
            if (r8 != r2) goto L30
            android.icu.impl.coll.CollationData r6 = r7.data
            android.icu.impl.coll.CollationData r6 = r6.base
            int r8 = r6.getCE32(r5)
        L30:
            boolean r6 = android.icu.impl.coll.Collation.hasCE32Tag(r8, r1)
            if (r6 != 0) goto L3b
            r7.backwardNumCodePoints(r3)
            r6 = r8
            goto L71
        L3b:
            int r6 = r7.numCpFwd
            if (r6 <= 0) goto L44
            int r6 = r7.numCpFwd
            int r6 = r6 - r3
            r7.numCpFwd = r6
        L44:
            goto Lc
        L45:
            char r4 = android.icu.impl.coll.Collation.digitFromCE32(r8)
            r0.append(r4)
            int r5 = r7.previousCodePoint()
            if (r5 >= 0) goto L53
            goto L6d
        L53:
            android.icu.impl.coll.CollationData r6 = r7.data
            int r8 = r6.getCE32(r5)
            if (r8 != r2) goto L63
            android.icu.impl.coll.CollationData r6 = r7.data
            android.icu.impl.coll.CollationData r6 = r6.base
            int r8 = r6.getCE32(r5)
        L63:
            boolean r6 = android.icu.impl.coll.Collation.hasCE32Tag(r8, r1)
            if (r6 != 0) goto L9e
            r7.forwardNumCodePoints(r3)
        L6d:
            r0.reverse()
            r6 = r8
        L71:
            r8 = 0
        L72:
            int r1 = r0.length()
            int r1 = r1 - r3
            if (r8 >= r1) goto L82
            char r1 = r0.charAt(r8)
            if (r1 != 0) goto L82
            int r8 = r8 + 1
            goto L72
        L82:
            int r1 = r0.length()
            int r1 = r1 - r8
            r2 = 254(0xfe, float:3.56E-43)
            if (r1 <= r2) goto L8d
            r1 = 254(0xfe, float:3.56E-43)
        L8d:
            int r2 = r8 + r1
            java.lang.CharSequence r2 = r0.subSequence(r8, r2)
            r7.appendNumericSegmentCEs(r2)
            int r8 = r8 + r1
            int r1 = r0.length()
            if (r8 < r1) goto L72
            return
        L9e:
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.coll.CollationIterator.appendNumericCEs(int, boolean):void");
    }

    private final void appendNumericSegmentCEs(CharSequence digits) {
        int pair;
        int pos;
        int length = digits.length();
        long numericPrimary = this.data.numericPrimary;
        if (length <= 7) {
            int value = digits.charAt(0);
            for (int i = 1; i < length; i++) {
                value = (value * 10) + digits.charAt(i);
            }
            if (value < 74) {
                long primary = ((2 + value) << 16) | numericPrimary;
                this.ceBuffer.append(Collation.makeCE(primary));
                return;
            }
            int value2 = value - 74;
            int firstByte = 2 + 74;
            if (value2 < 40 * 254) {
                long primary2 = (((value2 / 254) + firstByte) << 16) | numericPrimary | (((value2 % 254) + 2) << 8);
                this.ceBuffer.append(Collation.makeCE(primary2));
                return;
            }
            int value3 = value2 - (40 * 254);
            int firstByte2 = firstByte + 40;
            if (value3 < 16 * 254 * 254) {
                long primary3 = ((value3 % 254) + 2) | numericPrimary;
                int value4 = value3 / 254;
                this.ceBuffer.append(Collation.makeCE(primary3 | (((value4 % 254) + 2) << 8) | ((((value4 / 254) % 254) + firstByte2) << 16)));
                return;
            }
        }
        int numPairs = (length + 1) / 2;
        long primary4 = ((numPairs + 128) << 16) | numericPrimary;
        while (digits.charAt(length - 1) == 0 && digits.charAt(length - 2) == 0) {
            length -= 2;
        }
        if ((length & 1) != 0) {
            pair = digits.charAt(0);
            pos = 1;
        } else {
            int pair2 = digits.charAt(0);
            pair = (pair2 * 10) + digits.charAt(1);
            pos = 2;
        }
        int pair3 = (pair * 2) + 11;
        int shift = 8;
        while (pos < length) {
            if (shift == 0) {
                this.ceBuffer.append(Collation.makeCE(primary4 | pair3));
                primary4 = numericPrimary;
                shift = 16;
            } else {
                primary4 |= pair3 << shift;
                shift -= 8;
            }
            pair3 = (((digits.charAt(pos) * '\n') + digits.charAt(pos + 1)) * 2) + 11;
            pos += 2;
        }
        this.ceBuffer.append(Collation.makeCE(primary4 | ((pair3 - 1) << shift)));
    }
}
