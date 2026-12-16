package android.icu.impl;

import android.icu.text.UTF16;
import android.icu.text.UnicodeSet;
import android.icu.util.OutputInt;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class UnicodeSetStringSpan {
    public static final int ALL = 127;
    static final short ALL_CP_CONTAINED = 255;
    public static final int BACK = 16;
    public static final int BACK_UTF16_CONTAINED = 18;
    public static final int BACK_UTF16_NOT_CONTAINED = 17;
    public static final int CONTAINED = 2;
    public static final int FWD = 32;
    public static final int FWD_UTF16_CONTAINED = 34;
    public static final int FWD_UTF16_NOT_CONTAINED = 33;
    static final short LONG_SPAN = 254;
    public static final int NOT_CONTAINED = 1;
    public static final int WITH_COUNT = 64;
    private boolean all;
    private final int maxLength16;
    private OffsetList offsets;
    private boolean someRelevant;
    private short[] spanLengths;
    private UnicodeSet spanNotSet;
    private UnicodeSet spanSet;
    private ArrayList<String> strings;

    public UnicodeSetStringSpan(UnicodeSet set, ArrayList<String> setStrings, int which) {
        int allocSize;
        int spanBackLengthsOffset;
        this.spanSet = new UnicodeSet(0, 1114111);
        this.strings = setStrings;
        this.all = which == 127;
        this.spanSet.retainAll(set);
        if ((which & 1) != 0) {
            this.spanNotSet = this.spanSet;
        }
        this.offsets = new OffsetList();
        int stringsLength = this.strings.size();
        int maxLength16 = 0;
        this.someRelevant = false;
        int i = 0;
        while (i < stringsLength) {
            String string = this.strings.get(i);
            int length16 = string.length();
            if (length16 == 0) {
                this.strings.remove(i);
                stringsLength--;
            } else {
                if (this.spanSet.span(string, UnicodeSet.SpanCondition.CONTAINED) < length16) {
                    this.someRelevant = true;
                }
                maxLength16 = length16 > maxLength16 ? length16 : maxLength16;
                i++;
            }
        }
        this.maxLength16 = maxLength16;
        if (!this.someRelevant && (which & 64) == 0) {
            return;
        }
        if (this.all) {
            this.spanSet.freeze();
        }
        if (this.all) {
            allocSize = stringsLength * 2;
        } else {
            allocSize = stringsLength;
        }
        this.spanLengths = new short[allocSize];
        if (this.all) {
            spanBackLengthsOffset = stringsLength;
        } else {
            spanBackLengthsOffset = 0;
        }
        for (int i2 = 0; i2 < stringsLength; i2++) {
            String string2 = this.strings.get(i2);
            int length162 = string2.length();
            int spanLength = this.spanSet.span(string2, UnicodeSet.SpanCondition.CONTAINED);
            if (spanLength < length162) {
                if ((which & 2) != 0) {
                    if ((which & 32) != 0) {
                        this.spanLengths[i2] = makeSpanLengthByte(spanLength);
                    }
                    if ((which & 16) != 0) {
                        this.spanLengths[spanBackLengthsOffset + i2] = makeSpanLengthByte(length162 - this.spanSet.spanBack(string2, length162, UnicodeSet.SpanCondition.CONTAINED));
                    }
                } else {
                    short[] sArr = this.spanLengths;
                    this.spanLengths[spanBackLengthsOffset + i2] = 0;
                    sArr[i2] = 0;
                }
                if ((which & 1) != 0) {
                    if ((which & 32) != 0) {
                        int c = string2.codePointAt(0);
                        addToSpanNotSet(c);
                    }
                    int c2 = which & 16;
                    if (c2 != 0) {
                        int c3 = string2.codePointBefore(length162);
                        addToSpanNotSet(c3);
                    }
                }
            } else if (this.all) {
                short[] sArr2 = this.spanLengths;
                this.spanLengths[spanBackLengthsOffset + i2] = ALL_CP_CONTAINED;
                sArr2[i2] = ALL_CP_CONTAINED;
            } else {
                this.spanLengths[i2] = ALL_CP_CONTAINED;
            }
        }
        if (this.all) {
            this.spanNotSet.freeze();
        }
    }

    public UnicodeSetStringSpan(UnicodeSetStringSpan otherStringSpan, ArrayList<String> newParentSetStrings) {
        this.spanSet = otherStringSpan.spanSet;
        this.strings = newParentSetStrings;
        this.maxLength16 = otherStringSpan.maxLength16;
        this.someRelevant = otherStringSpan.someRelevant;
        this.all = true;
        if (Utility.sameObjects(otherStringSpan.spanNotSet, otherStringSpan.spanSet)) {
            this.spanNotSet = this.spanSet;
        } else {
            this.spanNotSet = (UnicodeSet) otherStringSpan.spanNotSet.clone();
        }
        this.offsets = new OffsetList();
        this.spanLengths = (short[]) otherStringSpan.spanLengths.clone();
    }

    public boolean needsStringSpanUTF16() {
        return this.someRelevant;
    }

    public boolean contains(int c) {
        return this.spanSet.contains(c);
    }

    private void addToSpanNotSet(int c) {
        if (Utility.sameObjects(this.spanNotSet, null) || Utility.sameObjects(this.spanNotSet, this.spanSet)) {
            if (this.spanSet.contains(c)) {
                return;
            } else {
                this.spanNotSet = this.spanSet.cloneAsThawed();
            }
        }
        this.spanNotSet.add(c);
    }

    public int span(CharSequence s, int start, UnicodeSet.SpanCondition spanCondition) {
        if (spanCondition == UnicodeSet.SpanCondition.NOT_CONTAINED) {
            return spanNot(s, start, null);
        }
        int spanLimit = this.spanSet.span(s, start, UnicodeSet.SpanCondition.CONTAINED);
        if (spanLimit == s.length()) {
            return spanLimit;
        }
        return spanWithStrings(s, start, spanLimit, spanCondition);
    }

    private synchronized int spanWithStrings(CharSequence charSequence, int i, int i2, UnicodeSet.SpanCondition spanCondition) {
        int i3;
        int span;
        int i4;
        UnicodeSet.SpanCondition spanCondition2 = spanCondition;
        synchronized (this) {
            int i5 = 0;
            if (spanCondition2 == UnicodeSet.SpanCondition.CONTAINED) {
                i5 = this.maxLength16;
            }
            this.offsets.setMaxLength(i5);
            int length = charSequence.length();
            int size = this.strings.size();
            int i6 = i2 - i;
            int i7 = length - i2;
            int i8 = i2;
            while (true) {
                char c = 254;
                if (spanCondition2 == UnicodeSet.SpanCondition.CONTAINED) {
                    int i9 = 0;
                    while (i9 < size) {
                        short s = this.spanLengths[i9];
                        if (s != 255) {
                            String str = this.strings.get(i9);
                            int length2 = str.length();
                            int i10 = s;
                            if (s >= c) {
                                i10 = str.offsetByCodePoints(length2, -1);
                            }
                            if (i10 > i6) {
                                i10 = i6;
                            }
                            int i11 = length2 - i10;
                            int i12 = i10;
                            while (i11 <= i7) {
                                if (!this.offsets.containsOffset(i11) && matches16CPB(charSequence, i8 - i12, length, str, length2)) {
                                    if (i11 == i7) {
                                        return length;
                                    }
                                    this.offsets.addOffset(i11);
                                }
                                if (i12 == 0) {
                                    break;
                                }
                                i11++;
                                i12--;
                            }
                        }
                        i9++;
                        c = 254;
                    }
                    i3 = i5;
                } else {
                    int i13 = 0;
                    int i14 = 0;
                    int i15 = 0;
                    while (i14 < size) {
                        short s2 = this.spanLengths[i14];
                        String str2 = this.strings.get(i14);
                        int length3 = str2.length();
                        int i16 = s2;
                        if (s2 >= 254) {
                            i16 = length3;
                        }
                        if (i16 > i6) {
                            i16 = i6;
                        }
                        int i17 = length3 - i16;
                        int i18 = i16;
                        while (true) {
                            if (i17 > i7) {
                                i4 = i5;
                                break;
                            }
                            if (i18 < i15) {
                                i4 = i5;
                                break;
                            }
                            if (i18 <= i15 && i17 <= i13) {
                                i4 = i5;
                                i17++;
                                i5 = i4;
                                i18--;
                            }
                            i4 = i5;
                            if (matches16CPB(charSequence, i8 - i18, length, str2, length3)) {
                                i15 = i18;
                                i13 = i17;
                                break;
                            }
                            i17++;
                            i5 = i4;
                            i18--;
                        }
                        i14++;
                        i5 = i4;
                    }
                    i3 = i5;
                    if (i13 == 0 && i15 == 0) {
                    }
                    i8 += i13;
                    i7 -= i13;
                    if (i7 == 0) {
                        return length;
                    }
                    i6 = 0;
                    spanCondition2 = spanCondition;
                    i5 = i3;
                }
                if (i6 == 0 && i8 != 0) {
                    if (this.offsets.isEmpty()) {
                        span = this.spanSet.span(charSequence, i8, UnicodeSet.SpanCondition.CONTAINED);
                        i6 = span - i8;
                        if (i6 == i7 || i6 == 0) {
                            break;
                        }
                        i8 += i6;
                        i7 -= i6;
                        spanCondition2 = spanCondition;
                        i5 = i3;
                    } else {
                        int spanOne = spanOne(this.spanSet, charSequence, i8, i7);
                        if (spanOne > 0) {
                            if (spanOne == i7) {
                                return length;
                            }
                            i8 += spanOne;
                            i7 -= spanOne;
                            this.offsets.shift(spanOne);
                            i6 = 0;
                            spanCondition2 = spanCondition;
                            i5 = i3;
                        } else {
                            int popMinimum = this.offsets.popMinimum(null);
                            i8 += popMinimum;
                            i7 -= popMinimum;
                            i6 = 0;
                            spanCondition2 = spanCondition;
                            i5 = i3;
                        }
                    }
                }
                if (this.offsets.isEmpty()) {
                    return i8;
                }
                int popMinimum2 = this.offsets.popMinimum(null);
                i8 += popMinimum2;
                i7 -= popMinimum2;
                i6 = 0;
                spanCondition2 = spanCondition;
                i5 = i3;
            }
            return span;
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public int spanAndCount(java.lang.CharSequence r12, int r13, android.icu.text.UnicodeSet.SpanCondition r14, android.icu.util.OutputInt r15) {
        /*
            r11 = this;
            android.icu.text.UnicodeSet$SpanCondition r0 = android.icu.text.UnicodeSet.SpanCondition.NOT_CONTAINED
            if (r14 != r0) goto L9
            int r0 = r11.spanNot(r12, r13, r15)
            return r0
        L9:
            android.icu.text.UnicodeSet$SpanCondition r0 = android.icu.text.UnicodeSet.SpanCondition.CONTAINED
            if (r14 != r0) goto L12
            int r0 = r11.spanContainedAndCount(r12, r13, r15)
            return r0
        L12:
            java.util.ArrayList<java.lang.String> r0 = r11.strings
            int r0 = r0.size()
            int r1 = r12.length()
            r2 = r13
            int r3 = r1 - r13
            r4 = 0
        L20:
            if (r3 == 0) goto L54
            android.icu.text.UnicodeSet r5 = r11.spanSet
            int r5 = spanOne(r5, r12, r2, r3)
            if (r5 <= 0) goto L2c
            r6 = r5
            goto L2d
        L2c:
            r6 = 0
        L2d:
            r7 = 0
        L2e:
            if (r7 >= r0) goto L4a
            java.util.ArrayList<java.lang.String> r8 = r11.strings
            java.lang.Object r8 = r8.get(r7)
            java.lang.String r8 = (java.lang.String) r8
            int r9 = r8.length()
            if (r6 >= r9) goto L47
            if (r9 > r3) goto L47
            boolean r10 = matches16CPB(r12, r2, r1, r8, r9)
            if (r10 == 0) goto L47
            r6 = r9
        L47:
            int r7 = r7 + 1
            goto L2e
        L4a:
            if (r6 != 0) goto L4f
            r15.value = r4
            return r2
        L4f:
            int r4 = r4 + 1
            int r2 = r2 + r6
            int r3 = r3 - r6
            goto L20
        L54:
            r15.value = r4
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.UnicodeSetStringSpan.spanAndCount(java.lang.CharSequence, int, android.icu.text.UnicodeSet$SpanCondition, android.icu.util.OutputInt):int");
    }

    private synchronized int spanContainedAndCount(CharSequence s, int start, OutputInt outCount) {
        this.offsets.setMaxLength(this.maxLength16);
        int stringsLength = this.strings.size();
        int length = s.length();
        int pos = start;
        int rest = length - start;
        int count = 0;
        while (rest != 0) {
            int cpLength = spanOne(this.spanSet, s, pos, rest);
            if (cpLength > 0) {
                this.offsets.addOffsetAndCount(cpLength, count + 1);
            }
            for (int i = 0; i < stringsLength; i++) {
                String string = this.strings.get(i);
                int length16 = string.length();
                if (length16 <= rest && !this.offsets.hasCountAtOffset(length16, count + 1) && matches16CPB(s, pos, length, string, length16)) {
                    this.offsets.addOffsetAndCount(length16, count + 1);
                }
            }
            if (this.offsets.isEmpty()) {
                outCount.value = count;
                return pos;
            }
            int minOffset = this.offsets.popMinimum(outCount);
            count = outCount.value;
            pos += minOffset;
            rest -= minOffset;
        }
        outCount.value = count;
        return pos;
    }

    public synchronized int spanBack(CharSequence charSequence, int i, UnicodeSet.SpanCondition spanCondition) {
        UnicodeSet.SpanCondition spanCondition2 = spanCondition;
        synchronized (this) {
            if (spanCondition2 == UnicodeSet.SpanCondition.NOT_CONTAINED) {
                return spanNotBack(charSequence, i);
            }
            int spanBack = this.spanSet.spanBack(charSequence, i, UnicodeSet.SpanCondition.CONTAINED);
            int i2 = 0;
            if (spanBack == 0) {
                return 0;
            }
            int i3 = i - spanBack;
            int i4 = 0;
            if (spanCondition2 == UnicodeSet.SpanCondition.CONTAINED) {
                i4 = this.maxLength16;
            }
            this.offsets.setMaxLength(i4);
            int size = this.strings.size();
            int i5 = 0;
            if (this.all) {
                i5 = size;
            }
            while (true) {
                char c = 254;
                if (spanCondition2 == UnicodeSet.SpanCondition.CONTAINED) {
                    int i6 = 0;
                    while (i6 < size) {
                        short s = this.spanLengths[i5 + i6];
                        if (s != 255) {
                            String str = this.strings.get(i6);
                            int length = str.length();
                            int i7 = s;
                            if (s >= c) {
                                i7 = length - str.offsetByCodePoints(i2, 1);
                            }
                            if (i7 > i3) {
                                i7 = i3;
                            }
                            int i8 = length - i7;
                            int i9 = i7;
                            while (i8 <= spanBack) {
                                if (!this.offsets.containsOffset(i8) && matches16CPB(charSequence, spanBack - i8, i, str, length)) {
                                    if (i8 == spanBack) {
                                        return i2;
                                    }
                                    this.offsets.addOffset(i8);
                                }
                                if (i9 == 0) {
                                    break;
                                }
                                i8++;
                                i9--;
                            }
                        }
                        i6++;
                        c = 254;
                    }
                } else {
                    int i10 = 0;
                    int i11 = 0;
                    for (int i12 = 0; i12 < size; i12++) {
                        short s2 = this.spanLengths[i5 + i12];
                        String str2 = this.strings.get(i12);
                        int length2 = str2.length();
                        int i13 = s2;
                        if (s2 >= 254) {
                            i13 = length2;
                        }
                        if (i13 > i3) {
                            i13 = i3;
                        }
                        int i14 = length2 - i13;
                        int i15 = i13;
                        while (true) {
                            if (i14 <= spanBack && i15 >= i11) {
                                if ((i15 > i11 || i14 > i10) && matches16CPB(charSequence, spanBack - i14, i, str2, length2)) {
                                    i11 = i15;
                                    i10 = i14;
                                    break;
                                }
                                i14++;
                                i15--;
                            }
                        }
                    }
                    if (i10 == 0 && i11 == 0) {
                    }
                    spanBack -= i10;
                    if (spanBack == 0) {
                        return 0;
                    }
                    i3 = 0;
                    i2 = 0;
                    spanCondition2 = spanCondition;
                }
                if (i3 == 0 && spanBack != i) {
                    if (this.offsets.isEmpty()) {
                        int i16 = spanBack;
                        spanBack = this.spanSet.spanBack(charSequence, i16, UnicodeSet.SpanCondition.CONTAINED);
                        i3 = i16 - spanBack;
                        if (spanBack == 0 || i3 == 0) {
                            break;
                        }
                        spanCondition2 = spanCondition;
                        i2 = 0;
                    } else {
                        int spanOneBack = spanOneBack(this.spanSet, charSequence, spanBack);
                        if (spanOneBack > 0) {
                            if (spanOneBack == spanBack) {
                                return 0;
                            }
                            spanBack -= spanOneBack;
                            this.offsets.shift(spanOneBack);
                            i3 = 0;
                            spanCondition2 = spanCondition;
                            i2 = 0;
                        } else {
                            spanBack -= this.offsets.popMinimum(null);
                            i3 = 0;
                            spanCondition2 = spanCondition;
                            i2 = 0;
                        }
                    }
                }
                if (this.offsets.isEmpty()) {
                    return spanBack;
                }
                spanBack -= this.offsets.popMinimum(null);
                i3 = 0;
                spanCondition2 = spanCondition;
                i2 = 0;
            }
            return spanBack;
        }
    }

    private int spanNot(CharSequence s, int start, OutputInt outCount) {
        int spanLimit;
        int rest;
        int cpLength;
        String string;
        int length16;
        int length = s.length();
        int pos = start;
        int i = length - start;
        int stringsLength = this.strings.size();
        int count = 0;
        do {
            if (outCount == null) {
                spanLimit = this.spanNotSet.span(s, pos, UnicodeSet.SpanCondition.NOT_CONTAINED);
            } else {
                spanLimit = this.spanNotSet.spanAndCount(s, pos, UnicodeSet.SpanCondition.NOT_CONTAINED, outCount);
                int i2 = outCount.value + count;
                count = i2;
                outCount.value = i2;
            }
            if (spanLimit == length) {
                return length;
            }
            int pos2 = spanLimit;
            rest = length - spanLimit;
            cpLength = spanOne(this.spanSet, s, pos2, rest);
            if (cpLength > 0) {
                return pos2;
            }
            for (int i3 = 0; i3 < stringsLength; i3++) {
                if (this.spanLengths[i3] != 255 && (length16 = (string = this.strings.get(i3)).length()) <= rest && matches16CPB(s, pos2, length, string, length16)) {
                    return pos2;
                }
            }
            pos = pos2 - cpLength;
            count++;
        } while (rest + cpLength != 0);
        if (outCount != null) {
            outCount.value = count;
        }
        return length;
    }

    private int spanNotBack(CharSequence s, int length) {
        String string;
        int length16;
        int pos = length;
        int stringsLength = this.strings.size();
        do {
            int pos2 = this.spanNotSet.spanBack(s, pos, UnicodeSet.SpanCondition.NOT_CONTAINED);
            if (pos2 == 0) {
                return 0;
            }
            int cpLength = spanOneBack(this.spanSet, s, pos2);
            if (cpLength > 0) {
                return pos2;
            }
            for (int i = 0; i < stringsLength; i++) {
                if (this.spanLengths[i] != 255 && (length16 = (string = this.strings.get(i)).length()) <= pos2 && matches16CPB(s, pos2 - length16, length, string, length16)) {
                    return pos2;
                }
            }
            pos = pos2 + cpLength;
        } while (pos != 0);
        return 0;
    }

    static short makeSpanLengthByte(int spanLength) {
        return spanLength < 254 ? (short) spanLength : LONG_SPAN;
    }

    private static boolean matches16(CharSequence s, int start, String t, int length) {
        int end = start + length;
        while (true) {
            int length2 = length - 1;
            if (length > 0) {
                end--;
                if (s.charAt(end) == t.charAt(length2)) {
                    length = length2;
                } else {
                    return false;
                }
            } else {
                return true;
            }
        }
    }

    static boolean matches16CPB(CharSequence s, int start, int limit, String t, int tlength) {
        return matches16(s, start, t, tlength) && !((start > 0 && Character.isHighSurrogate(s.charAt(start + (-1))) && Character.isLowSurrogate(s.charAt(start))) || (start + tlength < limit && Character.isHighSurrogate(s.charAt((start + tlength) - 1)) && Character.isLowSurrogate(s.charAt(start + tlength))));
    }

    static int spanOne(UnicodeSet set, CharSequence s, int start, int length) {
        char c = s.charAt(start);
        if (c >= 55296 && c <= 56319 && length >= 2) {
            char c2 = s.charAt(start + 1);
            if (UTF16.isTrailSurrogate(c2)) {
                int supplementary = Character.toCodePoint(c, c2);
                return set.contains(supplementary) ? 2 : -2;
            }
        }
        return set.contains(c) ? 1 : -1;
    }

    static int spanOneBack(UnicodeSet set, CharSequence s, int length) {
        char c = s.charAt(length - 1);
        if (c >= 56320 && c <= 57343 && length >= 2) {
            char c2 = s.charAt(length - 2);
            if (UTF16.isLeadSurrogate(c2)) {
                int supplementary = Character.toCodePoint(c2, c);
                return set.contains(supplementary) ? 2 : -2;
            }
        }
        return set.contains(c) ? 1 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class OffsetList {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private int length;
        private int[] list = new int[16];
        private int start;

        public void setMaxLength(int maxLength) {
            if (maxLength > this.list.length) {
                this.list = new int[maxLength];
            }
            clear();
        }

        public void clear() {
            int i = this.list.length;
            while (true) {
                int i2 = i - 1;
                if (i > 0) {
                    this.list[i2] = 0;
                    i = i2;
                } else {
                    this.length = 0;
                    this.start = 0;
                    return;
                }
            }
        }

        public boolean isEmpty() {
            return this.length == 0;
        }

        public void shift(int delta) {
            int i = this.start + delta;
            if (i >= this.list.length) {
                i -= this.list.length;
            }
            if (this.list[i] != 0) {
                this.list[i] = 0;
                this.length--;
            }
            this.start = i;
        }

        public void addOffset(int offset) {
            int i = this.start + offset;
            if (i >= this.list.length) {
                i -= this.list.length;
            }
            this.list[i] = 1;
            this.length++;
        }

        public void addOffsetAndCount(int offset, int count) {
            int i = this.start + offset;
            if (i >= this.list.length) {
                i -= this.list.length;
            }
            if (this.list[i] == 0) {
                this.list[i] = count;
                this.length++;
            } else if (count < this.list[i]) {
                this.list[i] = count;
            }
        }

        public boolean containsOffset(int offset) {
            int i = this.start + offset;
            if (i >= this.list.length) {
                i -= this.list.length;
            }
            return this.list[i] != 0;
        }

        public boolean hasCountAtOffset(int offset, int count) {
            int i = this.start + offset;
            if (i >= this.list.length) {
                i -= this.list.length;
            }
            int oldCount = this.list[i];
            return oldCount != 0 && oldCount <= count;
        }

        public int popMinimum(OutputInt outCount) {
            int count;
            int count2;
            int i = this.start;
            do {
                i++;
                if (i < this.list.length) {
                    count2 = this.list[i];
                } else {
                    int result = this.list.length - this.start;
                    int i2 = 0;
                    while (true) {
                        count = this.list[i2];
                        if (count != 0) {
                            break;
                        }
                        i2++;
                    }
                    this.list[i2] = 0;
                    this.length--;
                    this.start = i2;
                    if (outCount != null) {
                        outCount.value = count;
                    }
                    return result + i2;
                }
            } while (count2 == 0);
            this.list[i] = 0;
            this.length--;
            int result2 = i - this.start;
            this.start = i;
            if (outCount != null) {
                outCount.value = count2;
            }
            return result2;
        }
    }
}
