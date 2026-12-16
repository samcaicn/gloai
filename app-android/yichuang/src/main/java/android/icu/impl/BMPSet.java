package android.icu.impl;

import android.icu.lang.UCharacter;
import android.icu.text.UnicodeSet;
import android.icu.util.OutputInt;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class BMPSet {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static int U16_SURROGATE_OFFSET = 56613888;
    private int[] bmpBlockBits;
    private boolean[] latin1Contains;
    private final int[] list;
    private int[] list4kStarts;
    private final int listLength;
    private int[] table7FF;

    public BMPSet(int[] parentList, int parentListLength) {
        this.list = parentList;
        this.listLength = parentListLength;
        this.latin1Contains = new boolean[256];
        this.table7FF = new int[64];
        this.bmpBlockBits = new int[64];
        this.list4kStarts = new int[18];
        this.list4kStarts[0] = findCodePoint(2048, 0, this.listLength - 1);
        for (int i = 1; i <= 16; i++) {
            this.list4kStarts[i] = findCodePoint(i << 12, this.list4kStarts[i - 1], this.listLength - 1);
        }
        this.list4kStarts[17] = this.listLength - 1;
        initBits();
    }

    public BMPSet(BMPSet otherBMPSet, int[] newParentList, int newParentListLength) {
        this.list = newParentList;
        this.listLength = newParentListLength;
        this.latin1Contains = (boolean[]) otherBMPSet.latin1Contains.clone();
        this.table7FF = (int[]) otherBMPSet.table7FF.clone();
        this.bmpBlockBits = (int[]) otherBMPSet.bmpBlockBits.clone();
        this.list4kStarts = (int[]) otherBMPSet.list4kStarts.clone();
    }

    public boolean contains(int c) {
        if (c <= 255) {
            return this.latin1Contains[c];
        }
        if (c <= 2047) {
            return (this.table7FF[c & 63] & (1 << (c >> 6))) != 0;
        }
        if (c < 55296 || (c >= 57344 && c <= 65535)) {
            int lead = c >> 12;
            int twoBits = (this.bmpBlockBits[(c >> 6) & 63] >> lead) & 65537;
            if (twoBits <= 1) {
                return twoBits != 0;
            }
            return containsSlow(c, this.list4kStarts[lead], this.list4kStarts[lead + 1]);
        }
        if (c <= 1114111) {
            return containsSlow(c, this.list4kStarts[13], this.list4kStarts[17]);
        }
        return false;
    }

    public final int span(CharSequence s, int start, UnicodeSet.SpanCondition spanCondition, OutputInt outCount) {
        char c2;
        int i = start;
        int limit = s.length();
        int numSupplementary = 0;
        UnicodeSet.SpanCondition spanCondition2 = UnicodeSet.SpanCondition.NOT_CONTAINED;
        char c = 17;
        char c3 = 16;
        char c4 = 57344;
        char c5 = 55296;
        char c6 = 255;
        char c7 = UCharacter.MIN_LOW_SURROGATE;
        if (spanCondition2 != spanCondition) {
            while (i < limit) {
                char c8 = s.charAt(i);
                if (c8 <= c6) {
                    if (!this.latin1Contains[c8]) {
                        break;
                    }
                    i++;
                    c3 = 16;
                    c4 = 57344;
                    c6 = 255;
                    c7 = UCharacter.MIN_LOW_SURROGATE;
                } else if (c8 <= 2047) {
                    if ((this.table7FF[c8 & '?'] & (1 << (c8 >> 6))) == 0) {
                        break;
                    }
                    i++;
                    c3 = 16;
                    c4 = 57344;
                    c6 = 255;
                    c7 = UCharacter.MIN_LOW_SURROGATE;
                } else {
                    if (c8 >= 55296 && c8 < c7 && i + 1 != limit && (c2 = s.charAt(i + 1)) >= c7 && c2 < c4) {
                        int supplementary = Character.toCodePoint(c8, c2);
                        if (!containsSlow(supplementary, this.list4kStarts[c3], this.list4kStarts[17])) {
                            break;
                        }
                        numSupplementary++;
                        i++;
                        i++;
                        c3 = 16;
                        c4 = 57344;
                        c6 = 255;
                        c7 = UCharacter.MIN_LOW_SURROGATE;
                    }
                    int lead = c8 >> '\f';
                    int twoBits = (this.bmpBlockBits[(c8 >> 6) & 63] >> lead) & 65537;
                    if (twoBits > 1) {
                        if (!containsSlow(c8, this.list4kStarts[lead], this.list4kStarts[lead + 1])) {
                            break;
                        }
                        i++;
                        c3 = 16;
                        c4 = 57344;
                        c6 = 255;
                        c7 = UCharacter.MIN_LOW_SURROGATE;
                    } else {
                        if (twoBits == 0) {
                            break;
                        }
                        i++;
                        c3 = 16;
                        c4 = 57344;
                        c6 = 255;
                        c7 = UCharacter.MIN_LOW_SURROGATE;
                    }
                }
            }
        } else {
            while (i < limit) {
                char c9 = s.charAt(i);
                if (c9 <= 255) {
                    if (this.latin1Contains[c9]) {
                        break;
                    }
                    i++;
                    c = 17;
                    c5 = 55296;
                } else if (c9 <= 2047) {
                    if ((this.table7FF[c9 & '?'] & (1 << (c9 >> 6))) != 0) {
                        break;
                    }
                    i++;
                    c = 17;
                    c5 = 55296;
                } else {
                    if (c9 >= c5 && c9 < 56320 && i + 1 != limit) {
                        char c22 = s.charAt(i + 1);
                        if (c22 >= 56320 && c22 < 57344) {
                            int supplementary2 = Character.toCodePoint(c9, c22);
                            if (containsSlow(supplementary2, this.list4kStarts[16], this.list4kStarts[c])) {
                                break;
                            }
                            numSupplementary++;
                            i++;
                            i++;
                            c = 17;
                            c5 = 55296;
                        }
                    }
                    int lead2 = c9 >> '\f';
                    int twoBits2 = (this.bmpBlockBits[(c9 >> 6) & 63] >> lead2) & 65537;
                    if (twoBits2 > 1) {
                        if (containsSlow(c9, this.list4kStarts[lead2], this.list4kStarts[lead2 + 1])) {
                            break;
                        }
                        i++;
                        c = 17;
                        c5 = 55296;
                    } else {
                        if (twoBits2 != 0) {
                            break;
                        }
                        i++;
                        c = 17;
                        c5 = 55296;
                    }
                }
            }
        }
        if (outCount != null) {
            int spanLength = i - start;
            outCount.value = spanLength - numSupplementary;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0091 A[LOOP:0: B:4:0x001f->B:9:0x0091, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int spanBack(java.lang.CharSequence r19, int r20, android.icu.text.UnicodeSet.SpanCondition r21) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.BMPSet.spanBack(java.lang.CharSequence, int, android.icu.text.UnicodeSet$SpanCondition):int");
    }

    private static void set32x64Bits(int[] table, int start, int limit) {
        int lead = start >> 6;
        int trail = start & 63;
        int bits = 1 << lead;
        if (start + 1 == limit) {
            table[trail] = table[trail] | bits;
            return;
        }
        int limitLead = limit >> 6;
        int limitTrail = limit & 63;
        if (lead == limitLead) {
            while (trail < limitTrail) {
                table[trail] = table[trail] | bits;
                trail++;
            }
            return;
        }
        if (trail > 0) {
            while (true) {
                int trail2 = trail + 1;
                table[trail] = table[trail] | bits;
                if (trail2 >= 64) {
                    break;
                } else {
                    trail = trail2;
                }
            }
            lead++;
        }
        if (lead < limitLead) {
            int bits2 = ~((1 << lead) - 1);
            if (limitLead < 32) {
                bits2 &= (1 << limitLead) - 1;
            }
            for (int trail3 = 0; trail3 < 64; trail3++) {
                table[trail3] = table[trail3] | bits2;
            }
        }
        int bits3 = 1 << limitLead;
        for (int trail4 = 0; trail4 < limitTrail; trail4++) {
            table[trail4] = table[trail4] | bits3;
        }
    }

    private void initBits() {
        int listIndex;
        int start;
        int limit;
        int start2;
        int start3 = 0;
        while (true) {
            listIndex = start3 + 1;
            start = this.list[start3];
            if (listIndex < this.listLength) {
                limit = this.list[listIndex];
                listIndex++;
            } else {
                limit = 1114112;
            }
            if (start >= 256) {
                break;
            }
            while (true) {
                start2 = start + 1;
                this.latin1Contains[start] = true;
                if (start2 >= limit || start2 >= 256) {
                    break;
                } else {
                    start = start2;
                }
            }
            if (limit > 256) {
                start = start2;
                break;
            }
            start3 = listIndex;
        }
        while (true) {
            if (start >= 2048) {
                break;
            }
            set32x64Bits(this.table7FF, start, limit <= 2048 ? limit : 2048);
            if (limit > 2048) {
                start = 2048;
                break;
            }
            int listIndex2 = listIndex + 1;
            start = this.list[listIndex];
            if (listIndex2 < this.listLength) {
                limit = this.list[listIndex2];
                listIndex = listIndex2 + 1;
            } else {
                limit = 1114112;
                listIndex = listIndex2;
            }
        }
        int minStart = 2048;
        while (start < 65536) {
            if (limit > 65536) {
                limit = 65536;
            }
            if (start < minStart) {
                start = minStart;
            }
            if (start < limit) {
                if ((start & 63) != 0) {
                    int start4 = start >> 6;
                    int[] iArr = this.bmpBlockBits;
                    int i = start4 & 63;
                    iArr[i] = iArr[i] | (65537 << (start4 >> 6));
                    start = (start4 + 1) << 6;
                    minStart = start;
                }
                if (start < limit) {
                    if (start < (limit & (-64))) {
                        set32x64Bits(this.bmpBlockBits, start >> 6, limit >> 6);
                    }
                    if ((limit & 63) != 0) {
                        int limit2 = limit >> 6;
                        int[] iArr2 = this.bmpBlockBits;
                        int i2 = limit2 & 63;
                        iArr2[i2] = (65537 << (limit2 >> 6)) | iArr2[i2];
                        limit = (limit2 + 1) << 6;
                        minStart = limit;
                    }
                }
            }
            if (limit != 65536) {
                int listIndex3 = listIndex + 1;
                start = this.list[listIndex];
                if (listIndex3 < this.listLength) {
                    limit = this.list[listIndex3];
                    listIndex = listIndex3 + 1;
                } else {
                    limit = 1114112;
                    listIndex = listIndex3;
                }
            } else {
                return;
            }
        }
    }

    private int findCodePoint(int c, int lo, int hi) {
        if (c < this.list[lo]) {
            return lo;
        }
        if (lo >= hi || c >= this.list[hi - 1]) {
            return hi;
        }
        while (true) {
            int i = (lo + hi) >>> 1;
            if (i != lo) {
                if (c < this.list[i]) {
                    hi = i;
                } else {
                    lo = i;
                }
            } else {
                return hi;
            }
        }
    }

    private final boolean containsSlow(int c, int lo, int hi) {
        return (findCodePoint(c, lo, hi) & 1) != 0;
    }
}
