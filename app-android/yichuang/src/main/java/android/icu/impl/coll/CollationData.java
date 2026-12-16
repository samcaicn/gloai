package android.icu.impl.coll;

import android.icu.impl.Normalizer2Impl;
import android.icu.impl.Trie2_32;
import android.icu.text.UnicodeSet;
import android.icu.util.ICUException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class CollationData {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    static final int JAMO_CE32S_LENGTH = 67;
    static final int MAX_NUM_SPECIAL_REORDER_CODES = 8;
    static final int REORDER_RESERVED_AFTER_LATIN = 4111;
    static final int REORDER_RESERVED_BEFORE_LATIN = 4110;
    public CollationData base;
    int[] ce32s;
    long[] ces;
    public boolean[] compressibleBytes;
    String contexts;
    public char[] fastLatinTable;
    char[] fastLatinTableHeader;
    public Normalizer2Impl nfcImpl;
    int numScripts;
    public long[] rootElements;
    char[] scriptStarts;
    char[] scriptsIndex;
    Trie2_32 trie;
    UnicodeSet unsafeBackwardSet;
    int[] jamoCE32s = new int[67];
    long numericPrimary = 301989888;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CollationData(Normalizer2Impl nfc) {
        this.nfcImpl = nfc;
    }

    public int getCE32(int c) {
        return this.trie.get(c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getCE32FromSupplementary(int c) {
        return this.trie.get(c);
    }

    boolean isDigit(int c) {
        if (c < 1632) {
            return c <= 57 && 48 <= c;
        }
        return Collation.hasCE32Tag(getCE32(c), 10);
    }

    public boolean isUnsafeBackward(int c, boolean numeric) {
        return this.unsafeBackwardSet.contains(c) || (numeric && isDigit(c));
    }

    public boolean isCompressibleLeadByte(int b) {
        return this.compressibleBytes[b];
    }

    public boolean isCompressiblePrimary(long p) {
        return isCompressibleLeadByte(((int) p) >>> 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getCE32FromContexts(int index) {
        return (this.contexts.charAt(index) << 16) | this.contexts.charAt(index + 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getIndirectCE32(int ce32) {
        int tag = Collation.tagFromCE32(ce32);
        if (tag == 10) {
            return this.ce32s[Collation.indexFromCE32(ce32)];
        }
        if (tag == 13) {
            return -1;
        }
        if (tag == 11) {
            return this.ce32s[0];
        }
        return ce32;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getFinalCE32(int ce32) {
        if (Collation.isSpecialCE32(ce32)) {
            return getIndirectCE32(ce32);
        }
        return ce32;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getCEFromOffsetCE32(int c, int ce32) {
        long dataCE = this.ces[Collation.indexFromCE32(ce32)];
        return Collation.makeCE(Collation.getThreeBytePrimaryForOffsetData(c, dataCE));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getSingleCE(int c) {
        CollationData d;
        int ce32 = getCE32(c);
        if (ce32 == 192) {
            d = this.base;
            ce32 = this.base.getCE32(c);
        } else {
            d = this;
        }
        while (Collation.isSpecialCE32(ce32)) {
            switch (Collation.tagFromCE32(ce32)) {
                case 0:
                case 3:
                    throw new AssertionError(String.format("unexpected CE32 tag for U+%04X (CE32 0x%08x)", Integer.valueOf(c), Integer.valueOf(ce32)));
                case 1:
                    return Collation.ceFromLongPrimaryCE32(ce32);
                case 2:
                    return Collation.ceFromLongSecondaryCE32(ce32);
                case 4:
                case 7:
                case 8:
                case 9:
                case 12:
                case 13:
                    throw new UnsupportedOperationException(String.format("there is not exactly one collation element for U+%04X (CE32 0x%08x)", Integer.valueOf(c), Integer.valueOf(ce32)));
                case 5:
                    if (Collation.lengthFromCE32(ce32) == 1) {
                        ce32 = d.ce32s[Collation.indexFromCE32(ce32)];
                        break;
                    } else {
                        throw new UnsupportedOperationException(String.format("there is not exactly one collation element for U+%04X (CE32 0x%08x)", Integer.valueOf(c), Integer.valueOf(ce32)));
                    }
                case 6:
                    if (Collation.lengthFromCE32(ce32) == 1) {
                        return d.ces[Collation.indexFromCE32(ce32)];
                    }
                    throw new UnsupportedOperationException(String.format("there is not exactly one collation element for U+%04X (CE32 0x%08x)", Integer.valueOf(c), Integer.valueOf(ce32)));
                case 10:
                    ce32 = d.ce32s[Collation.indexFromCE32(ce32)];
                    break;
                case 11:
                    ce32 = d.ce32s[0];
                    break;
                case 14:
                    return d.getCEFromOffsetCE32(c, ce32);
                case 15:
                    return Collation.unassignedCEFromCodePoint(c);
            }
        }
        return Collation.ceFromSimpleCE32(ce32);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getFCD16(int c) {
        return this.nfcImpl.getFCD16(c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getFirstPrimaryForGroup(int script) {
        int index = getScriptIndex(script);
        if (index == 0) {
            return 0L;
        }
        return this.scriptStarts[index] << 16;
    }

    public long getLastPrimaryForGroup(int script) {
        int index = getScriptIndex(script);
        if (index == 0) {
            return 0L;
        }
        long limit = this.scriptStarts[index + 1];
        return (limit << 16) - 1;
    }

    public int getGroupForPrimary(long p) {
        long p2 = p >> 16;
        if (p2 < this.scriptStarts[1] || this.scriptStarts[this.scriptStarts.length - 1] <= p2) {
            return -1;
        }
        int index = 1;
        while (p2 >= this.scriptStarts[index + 1]) {
            index++;
        }
        for (int i = 0; i < this.numScripts; i++) {
            if (this.scriptsIndex[i] == index) {
                return i;
            }
        }
        for (int i2 = 0; i2 < 8; i2++) {
            if (this.scriptsIndex[this.numScripts + i2] == index) {
                return i2 + 4096;
            }
        }
        return -1;
    }

    private int getScriptIndex(int script) {
        int script2;
        if (script < 0) {
            return 0;
        }
        if (script < this.numScripts) {
            return this.scriptsIndex[script];
        }
        if (script < 4096 || script - 4096 >= 8) {
            return 0;
        }
        return this.scriptsIndex[this.numScripts + script2];
    }

    public int[] getEquivalentScripts(int script) {
        int index = getScriptIndex(script);
        if (index == 0) {
            return EMPTY_INT_ARRAY;
        }
        if (script >= 4096) {
            return new int[]{script};
        }
        int length = 0;
        for (int i = 0; i < this.numScripts; i++) {
            if (this.scriptsIndex[i] == index) {
                length++;
            }
        }
        int[] dest = new int[length];
        if (length == 1) {
            dest[0] = script;
            return dest;
        }
        int length2 = 0;
        for (int i2 = 0; i2 < this.numScripts; i2++) {
            if (this.scriptsIndex[i2] == index) {
                dest[length2] = i2;
                length2++;
            }
        }
        return dest;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void makeReorderRanges(int[] reorder, UVector32 ranges) {
        makeReorderRanges(reorder, false, ranges);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void makeReorderRanges(int[] iArr, boolean z, UVector32 uVector32) {
        boolean z2;
        int i;
        short s;
        uVector32.removeAllElements();
        int length = iArr.length;
        if (length == 0) {
            return;
        }
        int i2 = 103;
        if (length == 1 && iArr[0] == 103) {
            return;
        }
        short[] sArr = new short[this.scriptStarts.length - 1];
        char c = this.scriptsIndex[(this.numScripts + 4110) - 4096];
        if (c != 0) {
            sArr[c] = 255;
        }
        char c2 = this.scriptsIndex[(this.numScripts + 4111) - 4096];
        if (c2 != 0) {
            sArr[c2] = 255;
        }
        char c3 = this.scriptStarts[1];
        char c4 = this.scriptStarts[this.scriptStarts.length - 1];
        int i3 = 0;
        for (int i4 : iArr) {
            int i5 = i4 - 4096;
            if (i5 >= 0 && i5 < 8) {
                i3 |= 1 << i5;
            }
        }
        int i6 = 0;
        int i7 = c3;
        while (i6 < 8) {
            char c5 = this.scriptsIndex[this.numScripts + i6];
            if (c5 != 0 && ((1 << i6) & i3) == 0) {
                i7 = addLowScriptRange(sArr, c5, i7);
            }
            i6++;
            i7 = i7;
        }
        int i8 = 0;
        int i9 = i7;
        if (i3 == 0) {
            i9 = i7;
            i9 = i7;
            if (iArr[0] == 25 && !z) {
                char c6 = this.scriptStarts[this.scriptsIndex[25]];
                i8 = c6 - i7;
                i9 = c6;
            }
        }
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                z2 = false;
                i = c4;
                break;
            }
            int i11 = i10 + 1;
            int i12 = iArr[i10];
            if (i12 == i2) {
                while (i11 < length) {
                    length--;
                    int i13 = iArr[length];
                    if (i13 == i2) {
                        throw new IllegalArgumentException("setReorderCodes(): duplicate UScript.UNKNOWN");
                    }
                    if (i13 == -1) {
                        throw new IllegalArgumentException("setReorderCodes(): UScript.DEFAULT together with other scripts");
                    }
                    int scriptIndex = getScriptIndex(i13);
                    if (scriptIndex == 0) {
                        i2 = 103;
                    } else {
                        if (sArr[scriptIndex] != 0) {
                            throw new IllegalArgumentException("setReorderCodes(): duplicate or equivalent script " + scriptCodeString(i13));
                        }
                        c4 = addHighScriptRange(sArr, scriptIndex, c4);
                        i2 = 103;
                    }
                }
                z2 = true;
                i = c4;
            } else {
                if (i12 == -1) {
                    throw new IllegalArgumentException("setReorderCodes(): UScript.DEFAULT together with other scripts");
                }
                int scriptIndex2 = getScriptIndex(i12);
                if (scriptIndex2 == 0) {
                    i10 = i11;
                    i2 = 103;
                } else {
                    if (sArr[scriptIndex2] != 0) {
                        throw new IllegalArgumentException("setReorderCodes(): duplicate or equivalent script " + scriptCodeString(i12));
                    }
                    i9 = addLowScriptRange(sArr, scriptIndex2, i9);
                    i10 = i11;
                    i2 = 103;
                }
            }
        }
        int i14 = 1;
        int i15 = i9;
        while (i14 < this.scriptStarts.length - 1) {
            if (sArr[i14] == 0) {
                char c7 = this.scriptStarts[i14];
                int i16 = i15;
                i16 = i15;
                if (!z2 && c7 > i15) {
                    i16 = c7;
                }
                i15 = addLowScriptRange(sArr, i14, i16);
            }
            i14++;
            i15 = i15;
        }
        if (i15 > i) {
            if (i15 - (65280 & i8) <= i) {
                makeReorderRanges(iArr, true, uVector32);
                return;
            }
            throw new ICUException("setReorderCodes(): reordering too many partial-primary-lead-byte scripts");
        }
        int i17 = 0;
        int i18 = 1;
        while (true) {
            int i19 = i17;
            while (i18 < this.scriptStarts.length - 1 && ((s = sArr[i18]) == 255 || (i19 = s - (this.scriptStarts[i18] >> '\b')) == i17)) {
                i18++;
            }
            if (i17 != 0 || i18 < this.scriptStarts.length - 1) {
                uVector32.addElement((this.scriptStarts[i18] << 16) | (65535 & i17));
            }
            if (i18 != this.scriptStarts.length - 1) {
                i17 = i19;
                i18++;
            } else {
                return;
            }
        }
    }

    private int addLowScriptRange(short[] table, int index, int lowStart) {
        char c = this.scriptStarts[index];
        if ((c & 255) < (lowStart & 255)) {
            lowStart += 256;
        }
        table[index] = (short) (lowStart >> 8);
        char c2 = this.scriptStarts[index + 1];
        return ((lowStart & 65280) + ((c2 & 65280) - (65280 & c))) | (c2 & 255);
    }

    private int addHighScriptRange(short[] table, int index, int highLimit) {
        char c = this.scriptStarts[index + 1];
        if ((c & 255) > (highLimit & 255)) {
            highLimit -= 256;
        }
        char c2 = this.scriptStarts[index];
        int highLimit2 = ((highLimit & 65280) - ((c & 65280) - (65280 & c2))) | (c2 & 255);
        table[index] = (short) (highLimit2 >> 8);
        return highLimit2;
    }

    private static String scriptCodeString(int script) {
        return script < 4096 ? Integer.toString(script) : "0x" + Integer.toHexString(script);
    }
}
