package android.icu.text;

import android.icu.impl.BMPSet;
import android.icu.impl.CharacterPropertiesImpl;
import android.icu.impl.PatternProps;
import android.icu.impl.PatternTokenizer;
import android.icu.impl.RuleCharacterIterator;
import android.icu.impl.SortedSetRelation;
import android.icu.impl.UCaseProps;
import android.icu.impl.UCharacterProperty;
import android.icu.impl.UPropertyAliases;
import android.icu.impl.UnicodeSetStringSpan;
import android.icu.impl.Utility;
import android.icu.lang.CharSequences;
import android.icu.lang.CharacterProperties;
import android.icu.lang.UCharacter;
import android.icu.lang.UProperty;
import android.icu.lang.UScript;
import android.icu.util.Freezable;
import android.icu.util.ICUUncheckedIOException;
import android.icu.util.OutputInt;
import android.icu.util.ULocale;
import android.icu.util.VersionInfo;
import java.io.IOException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import java.util.TreeSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class UnicodeSet extends UnicodeFilter implements Iterable<String>, Comparable<UnicodeSet>, Freezable<UnicodeSet> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int ADD_CASE_MAPPINGS = 4;
    private static final String ANY_ID = "ANY";
    private static final String ASCII_ID = "ASCII";
    private static final String ASSIGNED = "Assigned";

    @Deprecated
    public static final int CASE = 2;
    public static final int CASE_INSENSITIVE = 2;
    private static final int CASE_MASK = 6;
    private static final int HIGH = 1114112;
    public static final int IGNORE_SPACE = 1;
    private static final int INITIAL_CAPACITY = 25;
    private static final int LAST0_START = 0;
    private static final int LAST1_RANGE = 1;
    private static final int LAST2_SET = 2;
    private static final int LOW = 0;
    private static final int MAX_DEPTH = 100;
    private static final int MAX_LENGTH = 1114113;
    public static final int MAX_VALUE = 1114111;
    public static final int MIN_VALUE = 0;
    private static final int MODE0_NONE = 0;
    private static final int MODE1_INBRACKET = 1;
    private static final int MODE2_OUTBRACKET = 2;
    private static final int SETMODE0_NONE = 0;
    private static final int SETMODE1_UNICODESET = 1;
    private static final int SETMODE2_PROPERTYPAT = 2;
    private static final int SETMODE3_PREPARSED = 3;
    public static final int SIMPLE_CASE_INSENSITIVE = 6;
    private volatile BMPSet bmpSet;
    private int[] buffer;
    private int len;
    private int[] list;
    private String pat;
    private int[] rangeList;
    private volatile UnicodeSetStringSpan stringSpan;
    SortedSet<String> strings;
    private static final SortedSet<String> EMPTY_STRINGS = Collections.unmodifiableSortedSet(new TreeSet());
    public static final UnicodeSet EMPTY = new UnicodeSet().freeze();
    public static final UnicodeSet ALL_CODE_POINTS = new UnicodeSet(0, 1114111).freeze();
    private static XSymbolTable XSYMBOL_TABLE = null;
    private static final VersionInfo NO_VERSION = VersionInfo.getInstance(0, 0, 0, 0);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum ComparisonStyle {
        SHORTER_FIRST,
        LEXICOGRAPHIC,
        LONGER_FIRST
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public interface Filter {
        boolean contains(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum SpanCondition {
        NOT_CONTAINED,
        CONTAINED,
        SIMPLE,
        CONDITION_COUNT
    }

    public UnicodeSet() {
        this.strings = EMPTY_STRINGS;
        this.pat = null;
        this.list = new int[25];
        this.list[0] = 1114112;
        this.len = 1;
    }

    public UnicodeSet(UnicodeSet other) {
        this.strings = EMPTY_STRINGS;
        this.pat = null;
        set(other);
    }

    public UnicodeSet(int start, int end) {
        this();
        add(start, end);
    }

    public UnicodeSet(int... pairs) {
        this.strings = EMPTY_STRINGS;
        this.pat = null;
        if ((pairs.length & 1) != 0) {
            throw new IllegalArgumentException("Must have even number of integers");
        }
        this.list = new int[pairs.length + 1];
        this.len = this.list.length;
        int last = -1;
        int limit = 0;
        while (limit < pairs.length) {
            int start = pairs[limit];
            if (last >= start) {
                throw new IllegalArgumentException("Must be monotonically increasing.");
            }
            int i = limit + 1;
            this.list[limit] = start;
            int limit2 = pairs[i] + 1;
            if (start >= limit2) {
                throw new IllegalArgumentException("Must be monotonically increasing.");
            }
            last = limit2;
            this.list[i] = limit2;
            limit = i + 1;
        }
        this.list[limit] = 1114112;
    }

    public UnicodeSet(String pattern) {
        this();
        applyPattern(pattern, null, null, 1);
    }

    public UnicodeSet(String str, boolean z) {
        this();
        applyPattern(str, null, null, z ? 1 : 0);
    }

    public UnicodeSet(String pattern, int options) {
        this();
        applyPattern(pattern, null, null, options);
    }

    public UnicodeSet(String pattern, ParsePosition pos, SymbolTable symbols) {
        this();
        applyPattern(pattern, pos, symbols, 1);
    }

    public UnicodeSet(String pattern, ParsePosition pos, SymbolTable symbols, int options) {
        this();
        applyPattern(pattern, pos, symbols, options);
    }

    public Object clone() {
        if (isFrozen()) {
            return this;
        }
        return new UnicodeSet(this);
    }

    public UnicodeSet set(int start, int end) {
        checkFrozen();
        clear();
        complement(start, end);
        return this;
    }

    public UnicodeSet set(UnicodeSet other) {
        checkFrozen();
        this.list = Arrays.copyOf(other.list, other.len);
        this.len = other.len;
        this.pat = other.pat;
        if (other.hasStrings()) {
            this.strings = new TreeSet((SortedSet) other.strings);
        } else {
            this.strings = EMPTY_STRINGS;
        }
        return this;
    }

    public final UnicodeSet applyPattern(String pattern) {
        checkFrozen();
        return applyPattern(pattern, null, null, 1);
    }

    public UnicodeSet applyPattern(String str, boolean z) {
        checkFrozen();
        return applyPattern(str, null, null, z ? 1 : 0);
    }

    public UnicodeSet applyPattern(String pattern, int options) {
        checkFrozen();
        return applyPattern(pattern, null, null, options);
    }

    public static boolean resemblesPattern(String pattern, int pos) {
        return (pos + 1 < pattern.length() && pattern.charAt(pos) == '[') || resemblesPropertyPattern(pattern, pos);
    }

    private static void appendCodePoint(Appendable app, int c) {
        try {
            if (c <= 65535) {
                app.append((char) c);
            } else {
                app.append(UTF16.getLeadSurrogate(c)).append(UTF16.getTrailSurrogate(c));
            }
        } catch (IOException e) {
            throw new ICUUncheckedIOException(e);
        }
    }

    private static void append(Appendable app, CharSequence s) {
        try {
            app.append(s);
        } catch (IOException e) {
            throw new ICUUncheckedIOException(e);
        }
    }

    private static <T extends Appendable> T _appendToPat(T buf, String s, boolean escapeUnprintable) {
        int i = 0;
        while (i < s.length()) {
            int cp = s.codePointAt(i);
            _appendToPat(buf, cp, escapeUnprintable);
            i += Character.charCount(cp);
        }
        return buf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x000d, code lost:
    
        if (android.icu.impl.Utility.shouldAlwaysBeEscaped(r3) != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T extends java.lang.Appendable> T _appendToPat(T r2, int r3, boolean r4) {
        /*
            if (r4 == 0) goto L9
            boolean r0 = android.icu.impl.Utility.isUnprintable(r3)     // Catch: java.io.IOException -> L2b
            if (r0 == 0) goto L14
            goto Lf
        L9:
            boolean r0 = android.icu.impl.Utility.shouldAlwaysBeEscaped(r3)     // Catch: java.io.IOException -> L2b
            if (r0 == 0) goto L14
        Lf:
            java.lang.Appendable r0 = android.icu.impl.Utility.escape(r2, r3)     // Catch: java.io.IOException -> L2b
            return r0
        L14:
            r0 = 92
            switch(r3) {
                case 36: goto L1e;
                case 38: goto L1e;
                case 45: goto L1e;
                case 58: goto L1e;
                case 91: goto L1e;
                case 92: goto L1e;
                case 93: goto L1e;
                case 94: goto L1e;
                case 123: goto L1e;
                case 125: goto L1e;
                default: goto L19;
            }     // Catch: java.io.IOException -> L2b
        L19:
            boolean r1 = android.icu.impl.PatternProps.isWhiteSpace(r3)     // Catch: java.io.IOException -> L2b
            goto L22
        L1e:
            r2.append(r0)     // Catch: java.io.IOException -> L2b
            goto L27
        L22:
            if (r1 == 0) goto L27
            r2.append(r0)     // Catch: java.io.IOException -> L2b
        L27:
            appendCodePoint(r2, r3)     // Catch: java.io.IOException -> L2b
            return r2
        L2b:
            r0 = move-exception
            android.icu.util.ICUUncheckedIOException r1 = new android.icu.util.ICUUncheckedIOException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.text.UnicodeSet._appendToPat(java.lang.Appendable, int, boolean):java.lang.Appendable");
    }

    private static <T extends Appendable> T _appendToPat(T result, int start, int end, boolean escapeUnprintable) {
        _appendToPat(result, start, escapeUnprintable);
        if (start != end) {
            if (start + 1 != end || start == 56319) {
                try {
                    result.append('-');
                } catch (IOException e) {
                    throw new ICUUncheckedIOException(e);
                }
            }
            _appendToPat(result, end, escapeUnprintable);
        }
        return result;
    }

    @Override // android.icu.text.UnicodeMatcher
    public String toPattern(boolean escapeUnprintable) {
        if (this.pat != null && !escapeUnprintable) {
            return this.pat;
        }
        StringBuilder result = new StringBuilder();
        return ((StringBuilder) _toPattern(result, escapeUnprintable)).toString();
    }

    private <T extends Appendable> T _toPattern(T t, boolean z) {
        if (this.pat == null) {
            return (T) appendNewPattern(t, z, true);
        }
        try {
            if (!z) {
                t.append(this.pat);
                return t;
            }
            boolean z2 = false;
            int i = 0;
            while (i < this.pat.length()) {
                int codePointAt = this.pat.codePointAt(i);
                i += Character.charCount(codePointAt);
                if (Utility.isUnprintable(codePointAt)) {
                    Utility.escape(t, codePointAt);
                    z2 = false;
                } else if (!z2 && codePointAt == 92) {
                    z2 = true;
                } else {
                    if (z2) {
                        t.append(PatternTokenizer.BACK_SLASH);
                    }
                    appendCodePoint(t, codePointAt);
                    z2 = false;
                }
            }
            if (z2) {
                t.append(PatternTokenizer.BACK_SLASH);
            }
            return t;
        } catch (IOException e) {
            throw new ICUUncheckedIOException(e);
        }
    }

    public StringBuffer _generatePattern(StringBuffer result, boolean escapeUnprintable) {
        return _generatePattern(result, escapeUnprintable, true);
    }

    public StringBuffer _generatePattern(StringBuffer result, boolean escapeUnprintable, boolean includeStrings) {
        return (StringBuffer) appendNewPattern(result, escapeUnprintable, includeStrings);
    }

    private <T extends Appendable> T appendNewPattern(T result, boolean escapeUnprintable, boolean includeStrings) {
        try {
            result.append('[');
            int i = 0;
            int limit = this.len & (-2);
            if (this.len >= 4 && this.list[0] == 0 && limit == this.len && !hasStrings()) {
                result.append('^');
                i = 1;
                limit--;
            }
            while (i < limit) {
                int start = this.list[i];
                int end = this.list[i + 1] - 1;
                if (55296 <= end && end <= 56319) {
                    int firstLead = i;
                    do {
                        i += 2;
                        if (i >= limit) {
                            break;
                        }
                    } while (this.list[i] <= 56319);
                    while (i < limit) {
                        int start2 = this.list[i];
                        if (start2 > 57343) {
                            break;
                        }
                        _appendToPat(result, start2, this.list[i + 1] - 1, escapeUnprintable);
                        i += 2;
                    }
                    for (int j = firstLead; j < i; j += 2) {
                        _appendToPat(result, this.list[j], this.list[j + 1] - 1, escapeUnprintable);
                    }
                }
                _appendToPat(result, start, end, escapeUnprintable);
                i += 2;
            }
            if (includeStrings && hasStrings()) {
                for (String s : this.strings) {
                    result.append('{');
                    _appendToPat(result, s, escapeUnprintable);
                    result.append('}');
                }
            }
            result.append(']');
            return result;
        } catch (IOException e) {
            throw new ICUUncheckedIOException(e);
        }
    }

    public int size() {
        int n = 0;
        int count = getRangeCount();
        for (int i = 0; i < count; i++) {
            n += (getRangeEnd(i) - getRangeStart(i)) + 1;
        }
        return this.strings.size() + n;
    }

    public boolean isEmpty() {
        return this.len == 1 && !hasStrings();
    }

    public boolean hasStrings() {
        return !this.strings.isEmpty();
    }

    @Override // android.icu.text.UnicodeMatcher
    public boolean matchesIndexValue(int v) {
        for (int i = 0; i < getRangeCount(); i++) {
            int low = getRangeStart(i);
            int high = getRangeEnd(i);
            if ((low & (-256)) == (high & (-256))) {
                if ((low & 255) <= v && v <= (high & 255)) {
                    return true;
                }
            } else if ((low & 255) <= v || v <= (high & 255)) {
                return true;
            }
        }
        if (hasStrings()) {
            for (String s : this.strings) {
                if (!s.isEmpty()) {
                    int c = UTF16.charAt(s, 0);
                    if ((c & 255) == v) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // android.icu.text.UnicodeFilter, android.icu.text.UnicodeMatcher
    public int matches(Replaceable text, int[] offset, int limit, boolean incremental) {
        if (offset[0] == limit) {
            if (contains(DateTimePatternGenerator.MATCH_ALL_FIELDS_LENGTH)) {
                return incremental ? 1 : 2;
            }
            return 0;
        }
        if (hasStrings()) {
            boolean forward = offset[0] < limit;
            char firstChar = text.charAt(offset[0]);
            int highWaterLength = 0;
            for (String trial : this.strings) {
                if (!trial.isEmpty()) {
                    char c = trial.charAt(forward ? 0 : trial.length() - 1);
                    if (forward && c > firstChar) {
                        break;
                    }
                    if (c == firstChar) {
                        int length = matchRest(text, offset[0], limit, trial);
                        if (incremental) {
                            int maxLen = forward ? limit - offset[0] : offset[0] - limit;
                            if (length == maxLen) {
                                return 1;
                            }
                        }
                        int maxLen2 = trial.length();
                        if (length == maxLen2) {
                            if (length > highWaterLength) {
                                highWaterLength = length;
                            }
                            if (forward && length < highWaterLength) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            }
            if (highWaterLength != 0) {
                offset[0] = offset[0] + (forward ? highWaterLength : -highWaterLength);
                return 2;
            }
        }
        return super.matches(text, offset, limit, incremental);
    }

    private static int matchRest(Replaceable text, int start, int limit, String s) {
        int maxLen;
        int slen = s.length();
        if (start < limit) {
            maxLen = limit - start;
            if (maxLen > slen) {
                maxLen = slen;
            }
            for (int i = 1; i < maxLen; i++) {
                if (text.charAt(start + i) != s.charAt(i)) {
                    return 0;
                }
            }
        } else {
            maxLen = start - limit;
            if (maxLen > slen) {
                maxLen = slen;
            }
            int slen2 = slen - 1;
            for (int i2 = 1; i2 < maxLen; i2++) {
                if (text.charAt(start - i2) != s.charAt(slen2 - i2)) {
                    return 0;
                }
            }
        }
        return maxLen;
    }

    @Deprecated
    public int matchesAt(CharSequence text, int offset) {
        int lastLen = -1;
        if (hasStrings()) {
            char firstChar = text.charAt(offset);
            String trial = null;
            Iterator<String> it = this.strings.iterator();
            while (true) {
                if (it.hasNext()) {
                    String trial2 = it.next();
                    trial = trial2;
                    char firstStringChar = trial.charAt(0);
                    if (firstStringChar >= firstChar && firstStringChar > firstChar) {
                        break;
                    }
                } else {
                    while (true) {
                        int tempLen = matchesAt(text, offset, trial);
                        if (lastLen > tempLen) {
                            break;
                        }
                        lastLen = tempLen;
                        if (!it.hasNext()) {
                            break;
                        }
                        String trial3 = it.next();
                        trial = trial3;
                    }
                }
            }
        }
        if (lastLen < 2) {
            int cp = UTF16.charAt(text, offset);
            if (contains(cp)) {
                lastLen = UTF16.getCharCount(cp);
            }
        }
        return offset + lastLen;
    }

    private static int matchesAt(CharSequence text, int offsetInText, CharSequence substring) {
        int len = substring.length();
        int textLength = text.length();
        if (textLength + offsetInText > len) {
            return -1;
        }
        int i = 0;
        int j = offsetInText;
        while (i < len) {
            char pc = substring.charAt(i);
            char tc = text.charAt(j);
            if (pc != tc) {
                return -1;
            }
            i++;
            j++;
        }
        return i;
    }

    @Override // android.icu.text.UnicodeMatcher
    public void addMatchSetTo(UnicodeSet toUnionTo) {
        toUnionTo.addAll(this);
    }

    public int indexOf(int c) {
        if (c < 0 || c > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(c, 6));
        }
        int start = 0;
        int n = 0;
        while (true) {
            int i = start + 1;
            int start2 = this.list[start];
            if (c < start2) {
                return -1;
            }
            int i2 = i + 1;
            int limit = this.list[i];
            if (c < limit) {
                return (n + c) - start2;
            }
            n += limit - start2;
            start = i2;
        }
    }

    public int charAt(int index) {
        if (index >= 0) {
            int len2 = this.len & (-2);
            int start = 0;
            while (start < len2) {
                int i = start + 1;
                int start2 = this.list[start];
                int i2 = i + 1;
                int count = this.list[i] - start2;
                if (index < count) {
                    return start2 + index;
                }
                index -= count;
                start = i2;
            }
            return -1;
        }
        return -1;
    }

    public UnicodeSet add(int start, int end) {
        checkFrozen();
        return add_unchecked(start, end);
    }

    public UnicodeSet addAll(int start, int end) {
        checkFrozen();
        return add_unchecked(start, end);
    }

    private UnicodeSet add_unchecked(int start, int end) {
        if (start < 0 || start > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(start, 6));
        }
        if (end < 0 || end > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(end, 6));
        }
        if (start < end) {
            int limit = end + 1;
            if ((this.len & 1) != 0) {
                int lastLimit = this.len == 1 ? -2 : this.list[this.len - 2];
                if (lastLimit <= start) {
                    checkFrozen();
                    if (lastLimit == start) {
                        this.list[this.len - 2] = limit;
                        if (limit == 1114112) {
                            this.len--;
                        }
                    } else {
                        this.list[this.len - 1] = start;
                        if (limit < 1114112) {
                            ensureCapacity(this.len + 2);
                            int[] iArr = this.list;
                            int i = this.len;
                            this.len = i + 1;
                            iArr[i] = limit;
                            int[] iArr2 = this.list;
                            int i2 = this.len;
                            this.len = i2 + 1;
                            iArr2[i2] = 1114112;
                        } else {
                            ensureCapacity(this.len + 1);
                            int[] iArr3 = this.list;
                            int i3 = this.len;
                            this.len = i3 + 1;
                            iArr3[i3] = 1114112;
                        }
                    }
                    this.pat = null;
                    return this;
                }
            }
            add(range(start, end), 2, 0);
        } else if (start == end) {
            add(start);
        }
        return this;
    }

    public final UnicodeSet add(int c) {
        checkFrozen();
        return add_unchecked(c);
    }

    private final UnicodeSet add_unchecked(int c) {
        if (c < 0 || c > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(c, 6));
        }
        int i = findCodePoint(c);
        if ((i & 1) != 0) {
            return this;
        }
        if (c == this.list[i] - 1) {
            this.list[i] = c;
            if (c == 1114111) {
                ensureCapacity(this.len + 1);
                int[] iArr = this.list;
                int i2 = this.len;
                this.len = i2 + 1;
                iArr[i2] = 1114112;
            }
            if (i > 0 && c == this.list[i - 1]) {
                System.arraycopy(this.list, i + 1, this.list, i - 1, (this.len - i) - 1);
                this.len -= 2;
            }
        } else if (i > 0 && c == this.list[i - 1]) {
            int[] iArr2 = this.list;
            int i3 = i - 1;
            iArr2[i3] = iArr2[i3] + 1;
        } else {
            if (this.len + 2 > this.list.length) {
                int[] temp = new int[nextCapacity(this.len + 2)];
                if (i != 0) {
                    System.arraycopy(this.list, 0, temp, 0, i);
                }
                System.arraycopy(this.list, i, temp, i + 2, this.len - i);
                this.list = temp;
            } else {
                System.arraycopy(this.list, i, this.list, i + 2, this.len - i);
            }
            this.list[i] = c;
            this.list[i + 1] = c + 1;
            this.len += 2;
        }
        this.pat = null;
        return this;
    }

    public final UnicodeSet add(CharSequence s) {
        checkFrozen();
        int cp = getSingleCP(s);
        if (cp < 0) {
            String str = s.toString();
            if (!this.strings.contains(str)) {
                addString(str);
                this.pat = null;
            }
        } else {
            add_unchecked(cp, cp);
        }
        return this;
    }

    private void addString(CharSequence s) {
        if (this.strings == EMPTY_STRINGS) {
            this.strings = new TreeSet();
        }
        this.strings.add(s.toString());
    }

    private static int getSingleCP(CharSequence s) {
        int cp;
        if (s.length() == 1) {
            return s.charAt(0);
        }
        if (s.length() == 2 && (cp = Character.codePointAt(s, 0)) > 65535) {
            return cp;
        }
        return -1;
    }

    public final UnicodeSet addAll(CharSequence s) {
        checkFrozen();
        int i = 0;
        while (i < s.length()) {
            int cp = UTF16.charAt(s, i);
            add_unchecked(cp, cp);
            i += UTF16.getCharCount(cp);
        }
        return this;
    }

    public final UnicodeSet retainAll(CharSequence s) {
        return retainAll(fromAll(s));
    }

    public final UnicodeSet complementAll(CharSequence s) {
        return complementAll(fromAll(s));
    }

    public final UnicodeSet removeAll(CharSequence s) {
        return removeAll(fromAll(s));
    }

    public final UnicodeSet removeAllStrings() {
        checkFrozen();
        if (hasStrings()) {
            this.strings.clear();
            this.pat = null;
        }
        return this;
    }

    public static UnicodeSet from(CharSequence s) {
        return new UnicodeSet().add(s);
    }

    public static UnicodeSet fromAll(CharSequence s) {
        return new UnicodeSet().addAll(s);
    }

    public UnicodeSet retain(int start, int end) {
        checkFrozen();
        if (start < 0 || start > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(start, 6));
        }
        if (end < 0 || end > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(end, 6));
        }
        if (start <= end) {
            retain(range(start, end), 2, 0);
        } else {
            clear();
        }
        return this;
    }

    public final UnicodeSet retain(int c) {
        return retain(c, c);
    }

    public final UnicodeSet retain(CharSequence cs) {
        int cp = getSingleCP(cs);
        if (cp < 0) {
            checkFrozen();
            String s = cs.toString();
            boolean isIn = this.strings.contains(s);
            if (isIn && getRangeCount() == 0 && size() == 1) {
                return this;
            }
            clear();
            if (isIn) {
                addString(s);
            }
            this.pat = null;
        } else {
            retain(cp, cp);
        }
        return this;
    }

    public UnicodeSet remove(int start, int end) {
        checkFrozen();
        if (start < 0 || start > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(start, 6));
        }
        if (end < 0 || end > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(end, 6));
        }
        if (start <= end) {
            retain(range(start, end), 2, 2);
        }
        return this;
    }

    public final UnicodeSet remove(int c) {
        return remove(c, c);
    }

    public final UnicodeSet remove(CharSequence s) {
        int cp = getSingleCP(s);
        if (cp < 0) {
            checkFrozen();
            String str = s.toString();
            if (this.strings.contains(str)) {
                this.strings.remove(str);
                this.pat = null;
            }
        } else {
            remove(cp, cp);
        }
        return this;
    }

    public UnicodeSet complement(int start, int end) {
        checkFrozen();
        if (start < 0 || start > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(start, 6));
        }
        if (end < 0 || end > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(end, 6));
        }
        if (start <= end) {
            xor(range(start, end), 2, 0);
        }
        this.pat = null;
        return this;
    }

    public final UnicodeSet complement(int c) {
        return complement(c, c);
    }

    public UnicodeSet complement() {
        checkFrozen();
        if (this.list[0] == 0) {
            System.arraycopy(this.list, 1, this.list, 0, this.len - 1);
            this.len--;
        } else {
            ensureCapacity(this.len + 1);
            System.arraycopy(this.list, 0, this.list, 1, this.len);
            this.list[0] = 0;
            this.len++;
        }
        this.pat = null;
        return this;
    }

    public final UnicodeSet complement(CharSequence s) {
        checkFrozen();
        int cp = getSingleCP(s);
        if (cp < 0) {
            String s2 = s.toString();
            if (this.strings.contains(s2)) {
                this.strings.remove(s2);
            } else {
                addString(s2);
            }
            this.pat = null;
        } else {
            complement(cp, cp);
        }
        return this;
    }

    @Override // android.icu.text.UnicodeFilter
    public boolean contains(int c) {
        if (c < 0 || c > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(c, 6));
        }
        if (this.bmpSet != null) {
            return this.bmpSet.contains(c);
        }
        if (this.stringSpan != null) {
            return this.stringSpan.contains(c);
        }
        int i = findCodePoint(c);
        return (i & 1) != 0;
    }

    private final int findCodePoint(int c) {
        if (c < this.list[0]) {
            return 0;
        }
        if (this.len >= 2 && c >= this.list[this.len - 2]) {
            return this.len - 1;
        }
        int lo = 0;
        int hi = this.len - 1;
        while (true) {
            int i = (lo + hi) >>> 1;
            if (i == lo) {
                return hi;
            }
            if (c < this.list[i]) {
                hi = i;
            } else {
                lo = i;
            }
        }
    }

    public boolean contains(int start, int end) {
        if (start < 0 || start > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(start, 6));
        }
        if (end < 0 || end > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(end, 6));
        }
        int i = findCodePoint(start);
        return (i & 1) != 0 && end < this.list[i];
    }

    public final boolean contains(CharSequence s) {
        int cp = getSingleCP(s);
        if (cp < 0) {
            return this.strings.contains(s.toString());
        }
        return contains(cp);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003c, code lost:
    
        if (r18.strings.containsAll(r19.strings) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean containsAll(android.icu.text.UnicodeSet r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            int[] r2 = r1.list
            r3 = 1
            r4 = 1
            r5 = 0
            r6 = 0
            int r7 = r0.len
            r8 = 1
            int r7 = r7 - r8
            int r9 = r1.len
            int r9 = r9 - r8
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
        L15:
            r14 = 0
            if (r3 == 0) goto L2f
            if (r5 < r7) goto L20
            if (r4 == 0) goto L1f
            if (r6 < r9) goto L1f
            goto L34
        L1f:
            return r14
        L20:
            int[] r15 = r0.list
            int r16 = r5 + 1
            r5 = r15[r5]
            int[] r10 = r0.list
            int r15 = r16 + 1
            r10 = r10[r16]
            r12 = r10
            r10 = r5
            r5 = r15
        L2f:
            if (r4 == 0) goto L4e
            if (r6 < r9) goto L41
        L34:
            java.util.SortedSet<java.lang.String> r15 = r0.strings
            java.util.SortedSet<java.lang.String> r8 = r1.strings
            boolean r8 = r15.containsAll(r8)
            if (r8 != 0) goto L3f
            return r14
        L3f:
            r8 = 1
            return r8
        L41:
            int r15 = r6 + 1
            r6 = r2[r6]
            int r11 = r15 + 1
            r13 = r2[r15]
            r17 = r11
            r11 = r6
            r6 = r17
        L4e:
            if (r11 < r12) goto L53
            r3 = 1
            r4 = 0
            goto L15
        L53:
            if (r11 < r10) goto L5a
            if (r13 > r12) goto L5a
            r3 = 0
            r4 = 1
            goto L15
        L5a:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.text.UnicodeSet.containsAll(android.icu.text.UnicodeSet):boolean");
    }

    public boolean containsAll(String s) {
        int i = 0;
        while (i < s.length()) {
            int cp = UTF16.charAt(s, i);
            if (contains(cp)) {
                i += UTF16.getCharCount(cp);
            } else {
                if (hasStrings()) {
                    return containsAll(s, 0);
                }
                return false;
            }
        }
        return true;
    }

    private boolean containsAll(String s, int i) {
        if (i >= s.length()) {
            return true;
        }
        int cp = UTF16.charAt(s, i);
        if (contains(cp) && containsAll(s, UTF16.getCharCount(cp) + i)) {
            return true;
        }
        for (String setStr : this.strings) {
            if (!setStr.isEmpty() && s.startsWith(setStr, i) && containsAll(s, setStr.length() + i)) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public String getRegexEquivalent() {
        if (!hasStrings()) {
            return toString();
        }
        StringBuilder result = new StringBuilder("(?:");
        appendNewPattern(result, true, false);
        for (String s : this.strings) {
            result.append('|');
            _appendToPat(result, s, true);
        }
        return result.append(")").toString();
    }

    public boolean containsNone(int start, int end) {
        if (start < 0 || start > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(start, 6));
        }
        if (end < 0 || end > 1114111) {
            throw new IllegalArgumentException("Invalid code point U+" + Utility.hex(end, 6));
        }
        int i = -1;
        do {
            i++;
        } while (start >= this.list[i]);
        return (i & 1) == 0 && end < this.list[i];
    }

    public boolean containsNone(UnicodeSet b) {
        int[] listB = b.list;
        boolean needA = true;
        boolean needB = true;
        int startA = 0;
        int startB = 0;
        int aLen = this.len - 1;
        int bLen = b.len - 1;
        int startA2 = 0;
        int bPtr = 0;
        int limitA = 0;
        int limitB = 0;
        while (true) {
            if (needA) {
                if (startA >= aLen) {
                    break;
                }
                int aPtr = startA + 1;
                int startA3 = this.list[startA];
                limitA = this.list[aPtr];
                startA2 = startA3;
                startA = aPtr + 1;
            }
            if (needB) {
                if (startB >= bLen) {
                    break;
                }
                int bPtr2 = startB + 1;
                int startB2 = listB[startB];
                int startB3 = bPtr2 + 1;
                limitB = listB[bPtr2];
                bPtr = startB2;
                startB = startB3;
            }
            if (bPtr >= limitA) {
                needA = true;
                needB = false;
            } else if (startA2 >= limitB) {
                needA = false;
                needB = true;
            } else {
                return false;
            }
        }
        return SortedSetRelation.hasRelation(this.strings, 5, b.strings);
    }

    public boolean containsNone(CharSequence s) {
        return span(s, SpanCondition.NOT_CONTAINED) == s.length();
    }

    public final boolean containsSome(int start, int end) {
        return !containsNone(start, end);
    }

    public final boolean containsSome(UnicodeSet s) {
        return !containsNone(s);
    }

    public final boolean containsSome(CharSequence s) {
        return !containsNone(s);
    }

    public UnicodeSet addAll(UnicodeSet c) {
        checkFrozen();
        add(c.list, c.len, 0);
        if (c.hasStrings()) {
            if (this.strings == EMPTY_STRINGS) {
                this.strings = new TreeSet((SortedSet) c.strings);
            } else {
                this.strings.addAll(c.strings);
            }
        }
        return this;
    }

    public UnicodeSet retainAll(UnicodeSet c) {
        checkFrozen();
        retain(c.list, c.len, 0);
        if (hasStrings()) {
            if (!c.hasStrings()) {
                this.strings.clear();
            } else {
                this.strings.retainAll(c.strings);
            }
        }
        return this;
    }

    public UnicodeSet removeAll(UnicodeSet c) {
        checkFrozen();
        retain(c.list, c.len, 2);
        if (hasStrings() && c.hasStrings()) {
            this.strings.removeAll(c.strings);
        }
        return this;
    }

    public UnicodeSet complementAll(UnicodeSet c) {
        checkFrozen();
        xor(c.list, c.len, 0);
        if (c.hasStrings()) {
            if (this.strings == EMPTY_STRINGS) {
                this.strings = new TreeSet((SortedSet) c.strings);
            } else {
                SortedSetRelation.doOperation(this.strings, 5, c.strings);
            }
        }
        return this;
    }

    public UnicodeSet clear() {
        checkFrozen();
        this.list[0] = 1114112;
        this.len = 1;
        this.pat = null;
        if (hasStrings()) {
            this.strings.clear();
        }
        return this;
    }

    public int getRangeCount() {
        return this.len / 2;
    }

    public int getRangeStart(int index) {
        return this.list[index * 2];
    }

    public int getRangeEnd(int index) {
        return this.list[(index * 2) + 1] - 1;
    }

    public UnicodeSet compact() {
        checkFrozen();
        if (this.len + 7 < this.list.length) {
            this.list = Arrays.copyOf(this.list, this.len);
        }
        this.rangeList = null;
        this.buffer = null;
        if (this.strings != EMPTY_STRINGS && this.strings.isEmpty()) {
            this.strings = EMPTY_STRINGS;
        }
        return this;
    }

    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        if (this == o) {
            return true;
        }
        try {
            UnicodeSet that = (UnicodeSet) o;
            if (this.len != that.len) {
                return false;
            }
            for (int i = 0; i < this.len; i++) {
                if (this.list[i] != that.list[i]) {
                    return false;
                }
            }
            if (!this.strings.equals(that.strings)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public int hashCode() {
        int result = this.len;
        for (int i = 0; i < this.len; i++) {
            result = (result * 1000003) + this.list[i];
        }
        return result;
    }

    public String toString() {
        return toPattern(true);
    }

    @Deprecated
    public UnicodeSet applyPattern(String pattern, ParsePosition pos, SymbolTable symbols, int options) {
        boolean parsePositionWasNull = pos == null;
        if (parsePositionWasNull) {
            pos = new ParsePosition(0);
        }
        StringBuilder rebuiltPat = new StringBuilder();
        RuleCharacterIterator chars = new RuleCharacterIterator(pattern, symbols, pos);
        applyPattern(chars, symbols, rebuiltPat, options, 0);
        if (chars.inVariable()) {
            syntaxError(chars, "Extra chars in variable value");
        }
        this.pat = rebuiltPat.toString();
        if (parsePositionWasNull) {
            int i = pos.getIndex();
            if ((options & 1) != 0) {
                i = PatternProps.skipWhiteSpace(pattern, i);
            }
            if (i != pattern.length()) {
                throw new IllegalArgumentException("Parse of \"" + pattern + "\" failed at " + i);
            }
        }
        return this;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0169, code lost:
    
        r6 = 0;
        r5 = 2;
        r12 = r32;
        r7 = r9;
        r2 = r10;
        r4 = r11;
        r10 = r18;
        r3 = r20;
        r9 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x03c7, code lost:
    
        r3 = r18;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:39:0x0186. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void applyPattern(android.icu.impl.RuleCharacterIterator r28, android.icu.text.SymbolTable r29, java.lang.Appendable r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 1086
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.text.UnicodeSet.applyPattern(android.icu.impl.RuleCharacterIterator, android.icu.text.SymbolTable, java.lang.Appendable, int, int):void");
    }

    private static void syntaxError(RuleCharacterIterator chars, String msg) {
        throw new IllegalArgumentException("Error: " + msg + " at \"" + Utility.escape(chars.toString()) + '\"');
    }

    public <T extends Collection<String>> T addAllTo(T t) {
        return (T) addAllTo(this, t);
    }

    public String[] addAllTo(String[] target) {
        return (String[]) addAllTo(this, target);
    }

    public static String[] toArray(UnicodeSet set) {
        return (String[]) addAllTo(set, new String[set.size()]);
    }

    public UnicodeSet add(Iterable<?> source) {
        return addAll(source);
    }

    public UnicodeSet addAll(Iterable<?> source) {
        checkFrozen();
        for (Object o : source) {
            add(o.toString());
        }
        return this;
    }

    private int nextCapacity(int minCapacity) {
        if (minCapacity < 25) {
            return minCapacity + 25;
        }
        if (minCapacity <= 2500) {
            return minCapacity * 5;
        }
        int newCapacity = minCapacity * 2;
        if (newCapacity > 1114113) {
            return 1114113;
        }
        return newCapacity;
    }

    private void ensureCapacity(int newLen) {
        if (newLen > 1114113) {
            newLen = 1114113;
        }
        if (newLen <= this.list.length) {
            return;
        }
        int newCapacity = nextCapacity(newLen);
        int[] temp = new int[newCapacity];
        System.arraycopy(this.list, 0, temp, 0, this.len);
        this.list = temp;
    }

    private void ensureBufferCapacity(int newLen) {
        if (newLen > 1114113) {
            newLen = 1114113;
        }
        if (this.buffer == null || newLen > this.buffer.length) {
            int newCapacity = nextCapacity(newLen);
            this.buffer = new int[newCapacity];
        }
    }

    private int[] range(int start, int end) {
        if (this.rangeList == null) {
            this.rangeList = new int[]{start, end + 1, 1114112};
        } else {
            this.rangeList[0] = start;
            this.rangeList[1] = end + 1;
        }
        return this.rangeList;
    }

    private UnicodeSet xor(int[] other, int otherLen, int polarity) {
        int b;
        int j;
        ensureBufferCapacity(this.len + otherLen);
        int j2 = 0;
        int j3 = 0 + 1;
        int a = this.list[0];
        if (polarity == 1 || polarity == 2) {
            if (other[0] != 0) {
                b = 0;
                j = 0;
            } else {
                int j4 = 0 + 1;
                int b2 = other[j4];
                b = j4;
                j = b2;
            }
        } else {
            b = 0 + 1;
            j = other[0];
        }
        while (true) {
            if (a < j) {
                int k = j2 + 1;
                this.buffer[j2] = a;
                int i = j3 + 1;
                a = this.list[j3];
                j3 = i;
                j2 = k;
            } else if (j < a) {
                int k2 = j2 + 1;
                this.buffer[j2] = j;
                int j5 = b + 1;
                j = other[b];
                b = j5;
                j2 = k2;
            } else {
                if (a == 1114112) {
                    int k3 = j2 + 1;
                    this.buffer[j2] = 1114112;
                    this.len = k3;
                    int[] temp = this.list;
                    this.list = this.buffer;
                    this.buffer = temp;
                    this.pat = null;
                    return this;
                }
                int i2 = j3 + 1;
                a = this.list[j3];
                int j6 = b + 1;
                j = other[b];
                b = j6;
                j3 = i2;
            }
        }
    }

    private UnicodeSet add(int[] other, int otherLen, int polarity) {
        int k;
        ensureBufferCapacity(this.len + otherLen);
        int j = 0;
        int i = 0 + 1;
        int a = this.list[0];
        int j2 = 0 + 1;
        int b = other[0];
        while (true) {
            switch (polarity) {
                case 0:
                    if (a < b) {
                        if (j > 0 && a <= this.buffer[j - 1]) {
                            j--;
                            a = max(this.list[i], this.buffer[j]);
                        } else {
                            int k2 = j + 1;
                            this.buffer[j] = a;
                            a = this.list[i];
                            j = k2;
                        }
                        i++;
                        polarity ^= 1;
                        break;
                    } else if (b < a) {
                        if (j > 0 && b <= this.buffer[j - 1]) {
                            j--;
                            b = max(other[j2], this.buffer[j]);
                        } else {
                            int k3 = j + 1;
                            this.buffer[j] = b;
                            b = other[j2];
                            j = k3;
                        }
                        j2++;
                        polarity ^= 2;
                        break;
                    } else if (a != 1114112) {
                        if (j > 0 && a <= this.buffer[j - 1]) {
                            j--;
                            a = max(this.list[i], this.buffer[j]);
                        } else {
                            int k4 = j + 1;
                            this.buffer[j] = a;
                            a = this.list[i];
                            j = k4;
                        }
                        i++;
                        b = other[j2];
                        polarity = (polarity ^ 1) ^ 2;
                        j2++;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (a < b) {
                        int k5 = j + 1;
                        this.buffer[j] = a;
                        a = this.list[i];
                        polarity ^= 1;
                        i++;
                        j = k5;
                        break;
                    } else if (b < a) {
                        b = other[j2];
                        polarity ^= 2;
                        j2++;
                        break;
                    } else if (a != 1114112) {
                        a = this.list[i];
                        b = other[j2];
                        polarity = (polarity ^ 1) ^ 2;
                        j2++;
                        i++;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (b < a) {
                        int k6 = j + 1;
                        this.buffer[j] = b;
                        b = other[j2];
                        polarity ^= 2;
                        j2++;
                        j = k6;
                        break;
                    } else if (a < b) {
                        a = this.list[i];
                        polarity ^= 1;
                        i++;
                        break;
                    } else if (a != 1114112) {
                        a = this.list[i];
                        b = other[j2];
                        polarity = (polarity ^ 1) ^ 2;
                        j2++;
                        i++;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (b <= a) {
                        if (a != 1114112) {
                            k = j + 1;
                            this.buffer[j] = a;
                            a = this.list[i];
                            b = other[j2];
                            polarity = (polarity ^ 1) ^ 2;
                            j2++;
                            i++;
                            j = k;
                            break;
                        } else {
                            break;
                        }
                    } else if (b == 1114112) {
                        break;
                    } else {
                        k = j + 1;
                        this.buffer[j] = b;
                        a = this.list[i];
                        b = other[j2];
                        polarity = (polarity ^ 1) ^ 2;
                        j2++;
                        i++;
                        j = k;
                    }
            }
        }
        int k7 = j + 1;
        this.buffer[j] = 1114112;
        this.len = k7;
        int[] temp = this.list;
        this.list = this.buffer;
        this.buffer = temp;
        this.pat = null;
        return this;
    }

    private UnicodeSet retain(int[] other, int otherLen, int polarity) {
        ensureBufferCapacity(this.len + otherLen);
        int j = 0;
        int i = 0 + 1;
        int a = this.list[0];
        int j2 = 0 + 1;
        int b = other[0];
        while (true) {
            switch (polarity) {
                case 0:
                    if (a < b) {
                        a = this.list[i];
                        polarity ^= 1;
                        i++;
                        break;
                    } else if (b < a) {
                        b = other[j2];
                        polarity ^= 2;
                        j2++;
                        break;
                    } else if (a != 1114112) {
                        int k = j + 1;
                        this.buffer[j] = a;
                        a = this.list[i];
                        b = other[j2];
                        polarity = (polarity ^ 1) ^ 2;
                        j2++;
                        i++;
                        j = k;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (a < b) {
                        a = this.list[i];
                        polarity ^= 1;
                        i++;
                        break;
                    } else if (b < a) {
                        int k2 = j + 1;
                        this.buffer[j] = b;
                        b = other[j2];
                        polarity ^= 2;
                        j2++;
                        j = k2;
                        break;
                    } else if (a != 1114112) {
                        a = this.list[i];
                        b = other[j2];
                        polarity = (polarity ^ 1) ^ 2;
                        j2++;
                        i++;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (b < a) {
                        b = other[j2];
                        polarity ^= 2;
                        j2++;
                        break;
                    } else if (a < b) {
                        int k3 = j + 1;
                        this.buffer[j] = a;
                        a = this.list[i];
                        polarity ^= 1;
                        i++;
                        j = k3;
                        break;
                    } else if (a != 1114112) {
                        a = this.list[i];
                        b = other[j2];
                        polarity = (polarity ^ 1) ^ 2;
                        j2++;
                        i++;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (a < b) {
                        int k4 = j + 1;
                        this.buffer[j] = a;
                        a = this.list[i];
                        polarity ^= 1;
                        i++;
                        j = k4;
                        break;
                    } else if (b < a) {
                        int k5 = j + 1;
                        this.buffer[j] = b;
                        b = other[j2];
                        polarity ^= 2;
                        j2++;
                        j = k5;
                        break;
                    } else if (a != 1114112) {
                        int k6 = j + 1;
                        this.buffer[j] = a;
                        a = this.list[i];
                        b = other[j2];
                        polarity = (polarity ^ 1) ^ 2;
                        j2++;
                        i++;
                        j = k6;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int k7 = j + 1;
        this.buffer[j] = 1114112;
        this.len = k7;
        int[] temp = this.list;
        this.list = this.buffer;
        this.buffer = temp;
        this.pat = null;
        return this;
    }

    private static final int max(int a, int b) {
        return a > b ? a : b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class NumericValueFilter implements Filter {
        double value;

        NumericValueFilter(double value) {
            this.value = value;
        }

        @Override // android.icu.text.UnicodeSet.Filter
        public boolean contains(int ch) {
            return UCharacter.getUnicodeNumericValue(ch) == this.value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class GeneralCategoryMaskFilter implements Filter {
        int mask;

        GeneralCategoryMaskFilter(int mask) {
            this.mask = mask;
        }

        @Override // android.icu.text.UnicodeSet.Filter
        public boolean contains(int ch) {
            return ((1 << UCharacter.getType(ch)) & this.mask) != 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class IntPropertyFilter implements Filter {
        int prop;
        int value;

        IntPropertyFilter(int prop, int value) {
            this.prop = prop;
            this.value = value;
        }

        @Override // android.icu.text.UnicodeSet.Filter
        public boolean contains(int ch) {
            return UCharacter.getIntPropertyValue(ch, this.prop) == this.value;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class ScriptExtensionsFilter implements Filter {
        int script;

        ScriptExtensionsFilter(int script) {
            this.script = script;
        }

        @Override // android.icu.text.UnicodeSet.Filter
        public boolean contains(int c) {
            return UScript.hasScript(c, this.script);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class IdentifierTypeFilter implements Filter {
        int idType;

        IdentifierTypeFilter(int idType) {
            this.idType = idType;
        }

        @Override // android.icu.text.UnicodeSet.Filter
        public boolean contains(int c) {
            return UCharacterProperty.INSTANCE.hasIDType(c, this.idType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class VersionFilter implements Filter {
        VersionInfo version;

        VersionFilter(VersionInfo version) {
            this.version = version;
        }

        @Override // android.icu.text.UnicodeSet.Filter
        public boolean contains(int ch) {
            VersionInfo v = UCharacter.getAge(ch);
            return !Utility.sameObjects(v, UnicodeSet.NO_VERSION) && v.compareTo(this.version) <= 0;
        }
    }

    private void applyFilter(Filter filter, UnicodeSet inclusions) {
        clear();
        int startHasProperty = -1;
        int limitRange = inclusions.getRangeCount();
        for (int j = 0; j < limitRange; j++) {
            int start = inclusions.getRangeStart(j);
            int end = inclusions.getRangeEnd(j);
            for (int ch = start; ch <= end; ch++) {
                if (filter.contains(ch)) {
                    if (startHasProperty < 0) {
                        startHasProperty = ch;
                    }
                } else if (startHasProperty >= 0) {
                    add_unchecked(startHasProperty, ch - 1);
                    startHasProperty = -1;
                }
            }
        }
        if (startHasProperty >= 0) {
            add_unchecked(startHasProperty, 1114111);
        }
    }

    private static String mungeCharName(String source) {
        int i;
        String source2 = PatternProps.trimWhiteSpace(source);
        StringBuilder buf = null;
        while (i < source2.length()) {
            char ch = source2.charAt(i);
            if (PatternProps.isWhiteSpace(ch)) {
                if (buf != null) {
                    i = buf.charAt(buf.length() + (-1)) == ' ' ? i + 1 : 0;
                } else {
                    buf = new StringBuilder().append((CharSequence) source2, 0, i);
                }
                ch = ' ';
            }
            if (buf != null) {
                buf.append(ch);
            }
        }
        return buf == null ? source2 : buf.toString();
    }

    public UnicodeSet applyIntPropertyValue(int prop, int value) {
        if (prop == 8192) {
            UnicodeSet inclusions = CharacterPropertiesImpl.getInclusionsForProperty(prop);
            applyFilter(new GeneralCategoryMaskFilter(value), inclusions);
        } else if (prop == 28672) {
            UnicodeSet inclusions2 = CharacterPropertiesImpl.getInclusionsForProperty(prop);
            applyFilter(new ScriptExtensionsFilter(value), inclusions2);
        } else if (prop == 28673) {
            UnicodeSet inclusions3 = CharacterPropertiesImpl.getInclusionsForProperty(prop);
            applyFilter(new IdentifierTypeFilter(value), inclusions3);
        } else if (prop >= 0 && prop < 75) {
            if (value == 0 || value == 1) {
                set(CharacterProperties.getBinaryPropertySet(prop));
                if (value == 0) {
                    complement().removeAllStrings();
                }
            } else {
                clear();
            }
        } else if (4096 <= prop && prop < 4122) {
            UnicodeSet inclusions4 = CharacterPropertiesImpl.getInclusionsForProperty(prop);
            applyFilter(new IntPropertyFilter(prop, value), inclusions4);
        } else {
            throw new IllegalArgumentException("unsupported property " + prop);
        }
        return this;
    }

    public UnicodeSet applyPropertyAlias(String propertyAlias, String valueAlias) {
        return applyPropertyAlias(propertyAlias, valueAlias, null);
    }

    public UnicodeSet applyPropertyAlias(String propertyAlias, String valueAlias, SymbolTable symbols) {
        int p;
        int v;
        checkFrozen();
        boolean invert = false;
        if (symbols != null && (symbols instanceof XSymbolTable) && ((XSymbolTable) symbols).applyPropertyAlias(propertyAlias, valueAlias, this)) {
            return this;
        }
        if (XSYMBOL_TABLE != null && XSYMBOL_TABLE.applyPropertyAlias(propertyAlias, valueAlias, this)) {
            return this;
        }
        if (valueAlias.length() > 0) {
            p = UCharacter.getPropertyEnum(propertyAlias);
            if (p == 4101) {
                p = 8192;
            }
            if ((p >= 0 && p < 75) || ((p >= 4096 && p < 4122) || (p >= 8192 && p < 8193))) {
                try {
                    v = UCharacter.getPropertyValueEnum(p, valueAlias);
                } catch (IllegalArgumentException e) {
                    if (p == 4098 || p == 4112 || p == 4113) {
                        int v2 = Integer.parseInt(PatternProps.trimWhiteSpace(valueAlias));
                        if (v2 < 0 || v2 > 255) {
                            throw e;
                        }
                        v = v2;
                    } else {
                        throw e;
                    }
                }
            } else {
                switch (p) {
                    case 12288:
                        double value = Double.parseDouble(PatternProps.trimWhiteSpace(valueAlias));
                        applyFilter(new NumericValueFilter(value), CharacterPropertiesImpl.getInclusionsForProperty(p));
                        return this;
                    case 16384:
                        String buf = mungeCharName(valueAlias);
                        VersionInfo version = VersionInfo.getInstance(buf);
                        applyFilter(new VersionFilter(version), CharacterPropertiesImpl.getInclusionsForProperty(p));
                        return this;
                    case UProperty.NAME /* 16389 */:
                        String buf2 = mungeCharName(valueAlias);
                        int ch = UCharacter.getCharFromExtendedName(buf2);
                        if (ch == -1) {
                            throw new IllegalArgumentException("Invalid character name");
                        }
                        clear();
                        add_unchecked(ch);
                        return this;
                    case UProperty.UNICODE_1_NAME /* 16395 */:
                        throw new IllegalArgumentException("Unicode_1_Name (na1) not supported");
                    case 28672:
                        v = UCharacter.getPropertyValueEnum(UProperty.SCRIPT, valueAlias);
                        break;
                    case UProperty.IDENTIFIER_TYPE /* 28673 */:
                        v = UCharacter.getPropertyValueEnum(p, valueAlias);
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported property");
                }
            }
        } else {
            UPropertyAliases pnames = UPropertyAliases.INSTANCE;
            int v3 = pnames.getPropertyValueEnum(8192, propertyAlias);
            if (v3 != -1) {
                p = 8192;
                v = v3;
            } else {
                int v4 = pnames.getPropertyValueEnum(UProperty.SCRIPT, propertyAlias);
                if (v4 != -1) {
                    p = 4106;
                    v = v4;
                } else {
                    int p2 = pnames.getPropertyEnum(propertyAlias);
                    if (p2 == -1) {
                        p2 = -1;
                    }
                    if (p2 >= 0 && p2 < 75) {
                        v = 1;
                        p = p2;
                    } else if (p2 == -1) {
                        if (UPropertyAliases.compare(ANY_ID, propertyAlias) == 0) {
                            set(0, 1114111);
                            return this;
                        }
                        if (UPropertyAliases.compare(ASCII_ID, propertyAlias) == 0) {
                            set(0, 127);
                            return this;
                        }
                        if (UPropertyAliases.compare(ASSIGNED, propertyAlias) == 0) {
                            invert = true;
                            p = 8192;
                            v = 1;
                        } else {
                            throw new IllegalArgumentException("Invalid property alias: " + propertyAlias + "=" + valueAlias);
                        }
                    } else {
                        throw new IllegalArgumentException("Missing property value");
                    }
                }
            }
        }
        applyIntPropertyValue(p, v);
        if (invert) {
            complement().removeAllStrings();
        }
        return this;
    }

    private static boolean resemblesPropertyPattern(String pattern, int pos) {
        if (pos + 5 > pattern.length()) {
            return false;
        }
        return pattern.regionMatches(pos, "[:", 0, 2) || pattern.regionMatches(true, pos, "\\p", 0, 2) || pattern.regionMatches(pos, "\\N", 0, 2);
    }

    private static boolean resemblesPropertyPattern(RuleCharacterIterator chars, int iterOpts) {
        boolean result = false;
        int iterOpts2 = iterOpts & (-3);
        RuleCharacterIterator.Position pos = chars.getPos(null);
        int c = chars.next(iterOpts2);
        if (c == 91 || c == 92) {
            int d = chars.next(iterOpts2 & (-5));
            boolean z = false;
            if (c == 91) {
                if (d == 58) {
                    z = true;
                }
            } else if (d == 78 || d == 112 || d == 80) {
                z = true;
            }
            result = z;
        }
        chars.setPos(pos);
        return result;
    }

    private UnicodeSet applyPropertyPattern(String pattern, ParsePosition ppos, SymbolTable symbols) {
        int pos;
        String propName;
        String valueName;
        int pos2 = ppos.getIndex();
        if (pos2 + 5 > pattern.length()) {
            return null;
        }
        boolean posix = false;
        boolean isName = false;
        boolean invert = false;
        if (pattern.regionMatches(pos2, "[:", 0, 2)) {
            posix = true;
            pos = PatternProps.skipWhiteSpace(pattern, pos2 + 2);
            if (pos < pattern.length() && pattern.charAt(pos) == '^') {
                pos++;
                invert = true;
            }
        } else {
            if (!pattern.regionMatches(true, pos2, "\\p", 0, 2) && !pattern.regionMatches(pos2, "\\N", 0, 2)) {
                return null;
            }
            char c = pattern.charAt(pos2 + 1);
            invert = c == 'P';
            isName = c == 'N';
            int pos3 = PatternProps.skipWhiteSpace(pattern, pos2 + 2);
            if (pos3 != pattern.length()) {
                int pos4 = pos3 + 1;
                if (pattern.charAt(pos3) == 123) {
                    pos = pos4;
                }
            }
            return null;
        }
        int close = pattern.indexOf(posix ? ":]" : "}", pos);
        if (close < 0) {
            return null;
        }
        int equals = pattern.indexOf(61, pos);
        if (equals >= 0 && equals < close && !isName) {
            propName = pattern.substring(pos, equals);
            valueName = pattern.substring(equals + 1, close);
        } else {
            propName = pattern.substring(pos, close);
            valueName = "";
            if (isName) {
                valueName = propName;
                propName = "na";
            }
        }
        applyPropertyAlias(propName, valueName, symbols);
        if (invert) {
            complement().removeAllStrings();
        }
        ppos.setIndex((posix ? 2 : 1) + close);
        return this;
    }

    private void applyPropertyPattern(RuleCharacterIterator chars, Appendable rebuiltPat, SymbolTable symbols) {
        String patStr = chars.getCurrentBuffer();
        int start = chars.getCurrentBufferPos();
        ParsePosition pos = new ParsePosition(start);
        applyPropertyPattern(patStr, pos, symbols);
        int length = pos.getIndex() - start;
        if (length == 0) {
            syntaxError(chars, "Invalid property pattern");
        }
        chars.jumpahead(length);
        append(rebuiltPat, patStr.substring(start, pos.getIndex()));
    }

    private static final void addCaseMapping(UnicodeSet set, int result, StringBuilder full) {
        if (result >= 0) {
            if (result > 31) {
                set.add(result);
            } else {
                set.add(full.toString());
                full.setLength(0);
            }
        }
    }

    UnicodeSet maybeOnlyCaseSensitive(UnicodeSet src) {
        if (src.size() < 30) {
            return src;
        }
        UnicodeSet sensitive = CharacterProperties.getBinaryPropertySet(34);
        if (src.hasStrings() || src.getRangeCount() > sensitive.getRangeCount()) {
            return sensitive.cloneAsThawed().retainAll(src);
        }
        return ((UnicodeSet) src.clone()).retainAll(sensitive);
    }

    private static final boolean scfString(CharSequence s, StringBuilder scf) {
        int length = s.length();
        int i = 0;
        while (i < length) {
            int c = Character.codePointAt(s, i);
            int scfChar = UCharacter.foldCase(c, 0);
            if (scfChar != c) {
                scf.setLength(0);
                scf.append(s, 0, i);
                while (true) {
                    scf.appendCodePoint(scfChar);
                    i += Character.charCount(c);
                    if (i == length) {
                        return true;
                    }
                    c = Character.codePointAt(s, i);
                    scfChar = UCharacter.foldCase(c, 0);
                }
            } else {
                i += Character.charCount(c);
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.icu.text.UnicodeSet closeOver(int r2) {
        /*
            r1 = this;
            r1.checkFrozen()
            r0 = r2 & 6
            switch(r0) {
                case 0: goto L17;
                case 1: goto L8;
                case 2: goto L12;
                case 3: goto L8;
                case 4: goto Le;
                case 5: goto L8;
                case 6: goto L9;
                default: goto L8;
            }
        L8:
            goto L18
        L9:
            r0 = 1
            r1.closeOverCaseInsensitive(r0)
            goto L18
        Le:
            r1.closeOverAddCaseMappings()
            goto L18
        L12:
            r0 = 0
            r1.closeOverCaseInsensitive(r0)
            goto L18
        L17:
        L18:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.text.UnicodeSet.closeOver(int):android.icu.text.UnicodeSet");
    }

    private void closeOverCaseInsensitive(boolean simple) {
        UCaseProps csp = UCaseProps.INSTANCE;
        UnicodeSet foldSet = new UnicodeSet(this);
        if (!simple && foldSet.hasStrings()) {
            foldSet.strings.clear();
        }
        UnicodeSet codePoints = maybeOnlyCaseSensitive(this);
        int n = codePoints.getRangeCount();
        for (int i = 0; i < n; i++) {
            int start = codePoints.getRangeStart(i);
            int end = codePoints.getRangeEnd(i);
            if (simple) {
                for (int cp = start; cp <= end; cp++) {
                    csp.addSimpleCaseClosure(cp, foldSet);
                }
            } else {
                for (int cp2 = start; cp2 <= end; cp2++) {
                    csp.addCaseClosure(cp2, foldSet);
                }
            }
        }
        if (hasStrings()) {
            StringBuilder sb = simple ? new StringBuilder() : null;
            for (String s : this.strings) {
                if (simple) {
                    if (scfString(s, sb)) {
                        foldSet.remove(s).add(sb);
                    }
                } else {
                    String str = UCharacter.foldCase(s, 0);
                    if (!csp.addStringCaseClosure(str, foldSet)) {
                        foldSet.add(str);
                    }
                }
            }
        }
        set(foldSet);
    }

    private void closeOverAddCaseMappings() {
        UCaseProps csp = UCaseProps.INSTANCE;
        UnicodeSet foldSet = new UnicodeSet(this);
        UnicodeSet codePoints = maybeOnlyCaseSensitive(this);
        int n = codePoints.getRangeCount();
        StringBuilder full = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int start = codePoints.getRangeStart(i);
            int end = codePoints.getRangeEnd(i);
            for (int cp = start; cp <= end; cp++) {
                int result = csp.toFullLower(cp, null, full, 1);
                addCaseMapping(foldSet, result, full);
                int result2 = csp.toFullTitle(cp, null, full, 1);
                addCaseMapping(foldSet, result2, full);
                int result3 = csp.toFullUpper(cp, null, full, 1);
                addCaseMapping(foldSet, result3, full);
                int result4 = csp.toFullFolding(cp, full, 0);
                addCaseMapping(foldSet, result4, full);
            }
        }
        if (hasStrings()) {
            ULocale root = ULocale.ROOT;
            BreakIterator bi = BreakIterator.getWordInstance(root);
            for (String str : this.strings) {
                foldSet.add(UCharacter.toLowerCase(root, str));
                foldSet.add(UCharacter.toTitleCase(root, str, bi));
                foldSet.add(UCharacter.toUpperCase(root, str));
                foldSet.add(UCharacter.foldCase(str, 0));
            }
        }
        set(foldSet);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static abstract class XSymbolTable implements SymbolTable {
        @Override // android.icu.text.SymbolTable
        public UnicodeMatcher lookupMatcher(int i) {
            return null;
        }

        public boolean applyPropertyAlias(String propertyName, String propertyValue, UnicodeSet result) {
            return false;
        }

        @Override // android.icu.text.SymbolTable
        public char[] lookup(String s) {
            return null;
        }

        @Override // android.icu.text.SymbolTable
        public String parseReference(String text, ParsePosition pos, int limit) {
            return null;
        }
    }

    @Override // android.icu.util.Freezable
    public boolean isFrozen() {
        return (this.bmpSet == null && this.stringSpan == null) ? false : true;
    }

    @Override // android.icu.util.Freezable
    public UnicodeSet freeze() {
        if (!isFrozen()) {
            compact();
            if (hasStrings()) {
                this.stringSpan = new UnicodeSetStringSpan(this, new ArrayList(this.strings), 127);
            }
            if (this.stringSpan == null || !this.stringSpan.needsStringSpanUTF16()) {
                this.bmpSet = new BMPSet(this.list, this.len);
            }
        }
        return this;
    }

    public int span(CharSequence s, SpanCondition spanCondition) {
        return span(s, 0, spanCondition);
    }

    public int span(CharSequence s, int start, SpanCondition spanCondition) {
        int end = s.length();
        if (start < 0) {
            start = 0;
        } else if (start >= end) {
            return end;
        }
        if (this.bmpSet != null) {
            return this.bmpSet.span(s, start, spanCondition, null);
        }
        if (this.stringSpan != null) {
            return this.stringSpan.span(s, start, spanCondition);
        }
        if (hasStrings()) {
            int which = spanCondition == SpanCondition.NOT_CONTAINED ? 33 : 34;
            UnicodeSetStringSpan strSpan = new UnicodeSetStringSpan(this, new ArrayList(this.strings), which);
            if (strSpan.needsStringSpanUTF16()) {
                return strSpan.span(s, start, spanCondition);
            }
        }
        int which2 = spanCodePointsAndCount(s, start, spanCondition, null);
        return which2;
    }

    @Deprecated
    public int spanAndCount(CharSequence s, int start, SpanCondition spanCondition, OutputInt outCount) {
        if (outCount == null) {
            throw new IllegalArgumentException("outCount must not be null");
        }
        int end = s.length();
        if (start < 0) {
            start = 0;
        } else if (start >= end) {
            return end;
        }
        if (this.stringSpan != null) {
            return this.stringSpan.spanAndCount(s, start, spanCondition, outCount);
        }
        if (this.bmpSet != null) {
            return this.bmpSet.span(s, start, spanCondition, outCount);
        }
        if (hasStrings()) {
            int which = spanCondition == SpanCondition.NOT_CONTAINED ? 33 : 34;
            UnicodeSetStringSpan strSpan = new UnicodeSetStringSpan(this, new ArrayList(this.strings), which | 64);
            return strSpan.spanAndCount(s, start, spanCondition, outCount);
        }
        int which2 = spanCodePointsAndCount(s, start, spanCondition, outCount);
        return which2;
    }

    private int spanCodePointsAndCount(CharSequence s, int start, SpanCondition spanCondition, OutputInt outCount) {
        boolean spanContained = spanCondition != SpanCondition.NOT_CONTAINED;
        int next = start;
        int length = s.length();
        int count = 0;
        do {
            int c = Character.codePointAt(s, next);
            if (spanContained != contains(c)) {
                break;
            }
            count++;
            next += Character.charCount(c);
        } while (next < length);
        if (outCount != null) {
            outCount.value = count;
        }
        return next;
    }

    public int spanBack(CharSequence s, SpanCondition spanCondition) {
        return spanBack(s, s.length(), spanCondition);
    }

    public int spanBack(CharSequence s, int fromIndex, SpanCondition spanCondition) {
        int which;
        if (fromIndex <= 0) {
            return 0;
        }
        if (fromIndex > s.length()) {
            fromIndex = s.length();
        }
        if (this.bmpSet != null) {
            return this.bmpSet.spanBack(s, fromIndex, spanCondition);
        }
        if (this.stringSpan != null) {
            return this.stringSpan.spanBack(s, fromIndex, spanCondition);
        }
        if (hasStrings()) {
            if (spanCondition == SpanCondition.NOT_CONTAINED) {
                which = 17;
            } else {
                which = 18;
            }
            UnicodeSetStringSpan strSpan = new UnicodeSetStringSpan(this, new ArrayList(this.strings), which);
            if (strSpan.needsStringSpanUTF16()) {
                return strSpan.spanBack(s, fromIndex, spanCondition);
            }
        }
        boolean spanContained = spanCondition != SpanCondition.NOT_CONTAINED;
        int prev = fromIndex;
        do {
            int c = Character.codePointBefore(s, prev);
            if (spanContained != contains(c)) {
                break;
            }
            prev -= Character.charCount(c);
        } while (prev > 0);
        return prev;
    }

    @Override // android.icu.util.Freezable
    public UnicodeSet cloneAsThawed() {
        UnicodeSet result = new UnicodeSet(this);
        return result;
    }

    private void checkFrozen() {
        if (isFrozen()) {
            throw new UnsupportedOperationException("Attempt to modify frozen object");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class EntryRange {
        public int codepoint;
        public int codepointEnd;

        EntryRange() {
        }

        public String toString() {
            StringBuilder b = new StringBuilder();
            return (this.codepoint == this.codepointEnd ? (StringBuilder) UnicodeSet._appendToPat(b, this.codepoint, false) : (StringBuilder) UnicodeSet._appendToPat(((StringBuilder) UnicodeSet._appendToPat(b, this.codepoint, false)).append('-'), this.codepointEnd, false)).toString();
        }
    }

    public Iterable<EntryRange> ranges() {
        return new EntryRangeIterable();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private class EntryRangeIterable implements Iterable<EntryRange> {
        private EntryRangeIterable() {
        }

        @Override // java.lang.Iterable
        public Iterator<EntryRange> iterator() {
            return new EntryRangeIterator();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private class EntryRangeIterator implements Iterator<EntryRange> {
        int pos;
        EntryRange result;

        private EntryRangeIterator() {
            this.result = new EntryRange();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.pos < UnicodeSet.this.len - 1;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public EntryRange next() {
            if (this.pos < UnicodeSet.this.len - 1) {
                EntryRange entryRange = this.result;
                int[] iArr = UnicodeSet.this.list;
                int i = this.pos;
                this.pos = i + 1;
                entryRange.codepoint = iArr[i];
                EntryRange entryRange2 = this.result;
                int[] iArr2 = UnicodeSet.this.list;
                this.pos = this.pos + 1;
                entryRange2.codepointEnd = iArr2[r2] - 1;
                return this.result;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.lang.Iterable
    public Iterator<String> iterator() {
        return new UnicodeSetIterator2(this);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class UnicodeSetIterator2 implements Iterator<String> {
        private char[] buffer;
        private int current;
        private int item;
        private int len;
        private int limit;
        private int[] sourceList;
        private SortedSet<String> sourceStrings;
        private Iterator<String> stringIterator;

        UnicodeSetIterator2(UnicodeSet source) {
            this.len = source.len - 1;
            if (this.len > 0) {
                this.sourceStrings = source.strings;
                this.sourceList = source.list;
                int[] iArr = this.sourceList;
                int i = this.item;
                this.item = i + 1;
                this.current = iArr[i];
                int[] iArr2 = this.sourceList;
                int i2 = this.item;
                this.item = i2 + 1;
                this.limit = iArr2[i2];
                return;
            }
            this.stringIterator = source.strings.iterator();
            this.sourceList = null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.sourceList != null || this.stringIterator.hasNext();
        }

        @Override // java.util.Iterator
        public String next() {
            if (this.sourceList == null) {
                return this.stringIterator.next();
            }
            int codepoint = this.current;
            this.current = codepoint + 1;
            if (this.current >= this.limit) {
                if (this.item >= this.len) {
                    this.stringIterator = this.sourceStrings.iterator();
                    this.sourceList = null;
                } else {
                    int[] iArr = this.sourceList;
                    int i = this.item;
                    this.item = i + 1;
                    this.current = iArr[i];
                    int[] iArr2 = this.sourceList;
                    int i2 = this.item;
                    this.item = i2 + 1;
                    this.limit = iArr2[i2];
                }
            }
            if (codepoint <= 65535) {
                return String.valueOf((char) codepoint);
            }
            if (this.buffer == null) {
                this.buffer = new char[2];
            }
            int offset = codepoint - 65536;
            this.buffer[0] = (char) ((offset >>> 10) + 55296);
            this.buffer[1] = (char) ((offset & UCharacterProperty.MAX_SCRIPT) + UTF16.TRAIL_SURROGATE_MIN_VALUE);
            return String.valueOf(this.buffer);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public <T extends CharSequence> boolean containsAll(Iterable<T> collection) {
        for (T o : collection) {
            if (!contains(o)) {
                return false;
            }
        }
        return true;
    }

    public <T extends CharSequence> boolean containsNone(Iterable<T> collection) {
        for (T o : collection) {
            if (contains(o)) {
                return false;
            }
        }
        return true;
    }

    public final <T extends CharSequence> boolean containsSome(Iterable<T> collection) {
        return !containsNone(collection);
    }

    public <T extends CharSequence> UnicodeSet addAll(T... collection) {
        checkFrozen();
        for (T str : collection) {
            add(str);
        }
        return this;
    }

    public <T extends CharSequence> UnicodeSet removeAll(Iterable<T> collection) {
        checkFrozen();
        for (T o : collection) {
            remove(o);
        }
        return this;
    }

    public <T extends CharSequence> UnicodeSet retainAll(Iterable<T> collection) {
        checkFrozen();
        UnicodeSet toRetain = new UnicodeSet();
        toRetain.addAll((Iterable<?>) collection);
        retainAll(toRetain);
        return this;
    }

    @Override // java.lang.Comparable
    public int compareTo(UnicodeSet o) {
        return compareTo(o, ComparisonStyle.SHORTER_FIRST);
    }

    public int compareTo(UnicodeSet o, ComparisonStyle style) {
        int diff;
        if (style != ComparisonStyle.LEXICOGRAPHIC && (diff = size() - o.size()) != 0) {
            return (diff < 0) == (style == ComparisonStyle.SHORTER_FIRST) ? -1 : 1;
        }
        int i = 0;
        while (true) {
            int result = this.list[i] - o.list[i];
            if (result != 0) {
                if (this.list[i] == 1114112) {
                    if (!hasStrings()) {
                        return 1;
                    }
                    String item = this.strings.first();
                    return compare(item, o.list[i]);
                }
                if (o.list[i] != 1114112) {
                    return (i & 1) == 0 ? result : -result;
                }
                if (!o.hasStrings()) {
                    return -1;
                }
                String item2 = o.strings.first();
                int compareResult = compare(item2, this.list[i]);
                if (compareResult > 0) {
                    return -1;
                }
                return compareResult < 0 ? 1 : 0;
            }
            if (this.list[i] != 1114112) {
                i++;
            } else {
                return compare(this.strings, o.strings);
            }
        }
    }

    public int compareTo(Iterable<String> other) {
        return compare(this, other);
    }

    public static int compare(CharSequence string, int codePoint) {
        return CharSequences.compare(string, codePoint);
    }

    public static int compare(int codePoint, CharSequence string) {
        return -CharSequences.compare(string, codePoint);
    }

    public static <T extends Comparable<T>> int compare(Iterable<T> collection1, Iterable<T> collection2) {
        return compare(collection1.iterator(), collection2.iterator());
    }

    @Deprecated
    public static <T extends Comparable<T>> int compare(Iterator<T> first, Iterator<T> other) {
        while (first.hasNext()) {
            if (!other.hasNext()) {
                return 1;
            }
            T item1 = first.next();
            T item2 = other.next();
            int result = item1.compareTo(item2);
            if (result != 0) {
                return result;
            }
        }
        return other.hasNext() ? -1 : 0;
    }

    public static <T extends Comparable<T>> int compare(Collection<T> collection1, Collection<T> collection2, ComparisonStyle style) {
        int diff;
        if (style == ComparisonStyle.LEXICOGRAPHIC || (diff = collection1.size() - collection2.size()) == 0) {
            return compare(collection1, collection2);
        }
        return (diff < 0) == (style == ComparisonStyle.SHORTER_FIRST) ? -1 : 1;
    }

    public static <T, U extends Collection<T>> U addAllTo(Iterable<T> source, U target) {
        for (T item : source) {
            target.add(item);
        }
        return target;
    }

    public static <T> T[] addAllTo(Iterable<T> source, T[] target) {
        int i = 0;
        for (T item : source) {
            target[i] = item;
            i++;
        }
        return target;
    }

    public Collection<String> strings() {
        if (hasStrings()) {
            return Collections.unmodifiableSortedSet(this.strings);
        }
        return EMPTY_STRINGS;
    }

    @Deprecated
    public static int getSingleCodePoint(CharSequence s) {
        return CharSequences.getSingleCodePoint(s);
    }

    @Deprecated
    public UnicodeSet addBridges(UnicodeSet dontCare) {
        UnicodeSet notInInput = new UnicodeSet(this).complement().removeAllStrings();
        UnicodeSetIterator it = new UnicodeSetIterator(notInInput);
        while (it.nextRange()) {
            if (it.codepoint != 0 && it.codepointEnd != 1114111 && dontCare.contains(it.codepoint, it.codepointEnd)) {
                add(it.codepoint, it.codepointEnd);
            }
        }
        return this;
    }

    @Deprecated
    public int findIn(CharSequence value, int fromIndex, boolean findNot) {
        while (fromIndex < value.length()) {
            int cp = UTF16.charAt(value, fromIndex);
            if (contains(cp) != findNot) {
                break;
            }
            fromIndex += UTF16.getCharCount(cp);
        }
        return fromIndex;
    }

    @Deprecated
    public int findLastIn(CharSequence value, int fromIndex, boolean findNot) {
        int fromIndex2 = fromIndex - 1;
        while (fromIndex2 >= 0) {
            int cp = UTF16.charAt(value, fromIndex2);
            if (contains(cp) != findNot) {
                break;
            }
            fromIndex2 -= UTF16.getCharCount(cp);
        }
        if (fromIndex2 < 0) {
            return -1;
        }
        return fromIndex2;
    }

    @Deprecated
    public String stripFrom(CharSequence source, boolean matches) {
        StringBuilder result = new StringBuilder();
        int pos = 0;
        while (pos < source.length()) {
            int inside = findIn(source, pos, !matches);
            result.append(source.subSequence(pos, inside));
            pos = findIn(source, inside, matches);
        }
        return result.toString();
    }

    @Deprecated
    public static XSymbolTable getDefaultXSymbolTable() {
        return XSYMBOL_TABLE;
    }

    @Deprecated
    public static void setDefaultXSymbolTable(XSymbolTable xSymbolTable) {
        CharacterPropertiesImpl.clear();
        XSYMBOL_TABLE = xSymbolTable;
    }
}
