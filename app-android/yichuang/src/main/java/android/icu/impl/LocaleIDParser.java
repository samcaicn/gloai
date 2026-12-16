package android.icu.impl;

import android.icu.impl.locale.AsciiUtil;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class LocaleIDParser {
    private static final char COMMA = ',';
    private static final char DONE = 65535;
    private static final char DOT = '.';
    private static final char HYPHEN = '-';
    private static final char ITEM_SEPARATOR = ';';
    private static final char KEYWORD_ASSIGN = '=';
    private static final char KEYWORD_SEPARATOR = '@';
    private static final int MAX_VARIANTS_LENGTH = 179;
    private static final char UNDERSCORE = '_';
    String baseName;
    private StringBuilder buffer;
    private boolean canonicalize;
    private boolean hadCountry;
    private char[] id;
    private int index;
    Map<String, String> keywords;

    public LocaleIDParser(String localeID) {
        this(localeID, false);
    }

    public LocaleIDParser(String localeID, boolean canonicalize) {
        this.id = localeID.toCharArray();
        this.index = 0;
        this.buffer = new StringBuilder(this.id.length + 5);
        this.canonicalize = canonicalize;
    }

    private void reset() {
        this.index = 0;
        this.buffer = new StringBuilder(this.id.length + 5);
    }

    private void append(char c) {
        this.buffer.append(c);
    }

    private void addSeparator() {
        append(UNDERSCORE);
    }

    private String getString(int start) {
        return this.buffer.substring(start);
    }

    private void set(int pos, String s) {
        this.buffer.delete(pos, this.buffer.length());
        this.buffer.insert(pos, s);
    }

    private void append(String s) {
        this.buffer.append(s);
    }

    private char next() {
        if (this.index == this.id.length) {
            this.index++;
            return (char) 65535;
        }
        char[] cArr = this.id;
        int i = this.index;
        this.index = i + 1;
        return cArr[i];
    }

    private void skipUntilTerminatorOrIDSeparator() {
        do {
        } while (!isTerminatorOrIDSeparator(next()));
        this.index--;
    }

    private boolean atTerminator() {
        return this.index >= this.id.length || isTerminator(this.id[this.index]);
    }

    private boolean isTerminator(char c) {
        return c == '@' || c == 65535 || c == '.';
    }

    private boolean isTerminatorOrIDSeparator(char c) {
        return c == '_' || c == '-' || isTerminator(c);
    }

    private boolean haveExperimentalLanguagePrefix() {
        char c;
        if (this.id.length <= 2 || !((c = this.id[1]) == '-' || c == '_')) {
            return false;
        }
        char c2 = this.id[0];
        return c2 == 'x' || c2 == 'X' || c2 == 'i' || c2 == 'I';
    }

    private boolean haveKeywordAssign() {
        for (int i = this.index; i < this.id.length; i++) {
            if (this.id[i] == '=') {
                return true;
            }
        }
        return false;
    }

    private int parseLanguage() {
        String lang;
        int startLength = this.buffer.length();
        if (haveExperimentalLanguagePrefix()) {
            append(AsciiUtil.toLower(this.id[0]));
            append(HYPHEN);
            this.index = 2;
        }
        while (true) {
            char c = next();
            if (isTerminatorOrIDSeparator(c)) {
                break;
            }
            append(AsciiUtil.toLower(c));
        }
        this.index--;
        if (this.buffer.length() - startLength == 3 && (lang = LocaleIDs.threeToTwoLetterLanguage(getString(0))) != null) {
            set(0, lang);
        }
        return 0;
    }

    private void skipLanguage() {
        if (haveExperimentalLanguagePrefix()) {
            this.index = 2;
        }
        skipUntilTerminatorOrIDSeparator();
    }

    private int parseScript() {
        if (!atTerminator()) {
            int oldIndex = this.index;
            this.index++;
            int oldBlen = this.buffer.length();
            boolean firstPass = true;
            while (true) {
                char c = next();
                if (isTerminatorOrIDSeparator(c) || !AsciiUtil.isAlpha(c)) {
                    break;
                }
                if (firstPass) {
                    addSeparator();
                    append(AsciiUtil.toUpper(c));
                    firstPass = false;
                } else {
                    append(AsciiUtil.toLower(c));
                }
            }
            this.index--;
            if (this.index - oldIndex != 5) {
                this.index = oldIndex;
                this.buffer.delete(oldBlen, this.buffer.length());
                return oldBlen;
            }
            return oldBlen + 1;
        }
        return this.buffer.length();
    }

    private void skipScript() {
        char c;
        if (!atTerminator()) {
            int oldIndex = this.index;
            this.index++;
            do {
                c = next();
                if (isTerminatorOrIDSeparator(c)) {
                    break;
                }
            } while (AsciiUtil.isAlpha(c));
            this.index--;
            if (this.index - oldIndex != 5) {
                this.index = oldIndex;
            }
        }
    }

    private int parseCountry() {
        String region;
        if (!atTerminator()) {
            int oldIndex = this.index;
            this.index++;
            int oldBlen = this.buffer.length();
            boolean firstPass = true;
            while (true) {
                char c = next();
                if (isTerminatorOrIDSeparator(c)) {
                    break;
                }
                if (firstPass) {
                    this.hadCountry = true;
                    addSeparator();
                    oldBlen++;
                    firstPass = false;
                }
                append(AsciiUtil.toUpper(c));
            }
            this.index--;
            int charsAppended = this.buffer.length() - oldBlen;
            if (charsAppended != 0) {
                if (charsAppended < 2 || charsAppended > 3) {
                    this.index = oldIndex;
                    int oldBlen2 = oldBlen - 1;
                    this.buffer.delete(oldBlen2, this.buffer.length());
                    this.hadCountry = false;
                    return oldBlen2;
                }
                if (charsAppended == 3 && (region = LocaleIDs.threeToTwoLetterRegion(getString(oldBlen))) != null) {
                    set(oldBlen, region);
                    return oldBlen;
                }
                return oldBlen;
            }
            return oldBlen;
        }
        return this.buffer.length();
    }

    private void skipCountry() {
        if (!atTerminator()) {
            if (this.id[this.index] == '_' || this.id[this.index] == '-') {
                this.index++;
            }
            int oldIndex = this.index;
            skipUntilTerminatorOrIDSeparator();
            int charsSkipped = this.index - oldIndex;
            if (charsSkipped < 2 || charsSkipped > 3) {
                this.index = oldIndex;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0077, code lost:
    
        r8.index--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x007d, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int parseVariant() {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = r8.buffer
            int r0 = r0.length()
            r1 = 1
            r2 = 1
            r3 = 0
            r4 = 1
        La:
            char r5 = r8.next()
            r6 = r5
            r7 = 65535(0xffff, float:9.1834E-41)
            if (r5 == r7) goto L77
            r5 = 46
            if (r6 != r5) goto L1b
            r1 = 0
            r3 = 1
            goto La
        L1b:
            r5 = 64
            if (r6 != r5) goto L2a
            boolean r5 = r8.haveKeywordAssign()
            if (r5 == 0) goto L26
            goto L77
        L26:
            r3 = 0
            r1 = 0
            r2 = 1
            goto La
        L2a:
            r5 = 45
            if (r1 == 0) goto L3c
            r1 = 0
            r7 = 95
            if (r6 == r7) goto La
            if (r6 == r5) goto La
            int r5 = r8.index
            int r5 = r5 + (-1)
            r8.index = r5
            goto La
        L3c:
            if (r3 != 0) goto La
            if (r2 == 0) goto L54
            r2 = 0
            if (r4 == 0) goto L4c
            boolean r7 = r8.hadCountry
            if (r7 != 0) goto L4c
            r8.addSeparator()
            int r0 = r0 + 1
        L4c:
            r8.addSeparator()
            if (r4 == 0) goto L54
            int r0 = r0 + 1
            r4 = 0
        L54:
            char r6 = android.icu.impl.locale.AsciiUtil.toUpper(r6)
            if (r6 == r5) goto L5e
            r5 = 44
            if (r6 != r5) goto L60
        L5e:
            r6 = 95
        L60:
            r8.append(r6)
            java.lang.StringBuilder r5 = r8.buffer
            int r5 = r5.length()
            int r5 = r5 - r0
            r7 = 179(0xb3, float:2.51E-43)
            if (r5 > r7) goto L6f
            goto La
        L6f:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "variants is too long"
            r5.<init>(r7)
            throw r5
        L77:
            int r5 = r8.index
            int r5 = r5 + (-1)
            r8.index = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.LocaleIDParser.parseVariant():int");
    }

    public String getLanguage() {
        reset();
        return getString(parseLanguage());
    }

    public String getScript() {
        reset();
        skipLanguage();
        return getString(parseScript());
    }

    public String getCountry() {
        reset();
        skipLanguage();
        skipScript();
        return getString(parseCountry());
    }

    public String getVariant() {
        reset();
        skipLanguage();
        skipScript();
        skipCountry();
        return getString(parseVariant());
    }

    public String[] getLanguageScriptCountryVariant() {
        reset();
        return new String[]{getString(parseLanguage()), getString(parseScript()), getString(parseCountry()), getString(parseVariant())};
    }

    public void setBaseName(String baseName) {
        this.baseName = baseName;
    }

    public void parseBaseName() {
        if (this.baseName != null) {
            set(0, this.baseName);
            return;
        }
        reset();
        parseLanguage();
        parseScript();
        parseCountry();
        parseVariant();
        int len = this.buffer.length();
        if (len > 0 && this.buffer.charAt(len - 1) == '_') {
            this.buffer.deleteCharAt(len - 1);
        }
    }

    public String getBaseName() {
        if (this.baseName != null) {
            return this.baseName;
        }
        parseBaseName();
        return getString(0);
    }

    public String getName() {
        parseBaseName();
        parseKeywords();
        return getString(0);
    }

    private boolean setToKeywordStart() {
        for (int i = this.index; i < this.id.length; i++) {
            if (this.id[i] == '@') {
                if (this.canonicalize) {
                    int i2 = i + 1;
                    for (int j = i2; j < this.id.length; j++) {
                        if (this.id[j] == '=') {
                            this.index = i2;
                            return true;
                        }
                    }
                    return false;
                }
                int i3 = i + 1;
                if (i3 < this.id.length) {
                    this.index = i3;
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    private static boolean isDoneOrKeywordAssign(char c) {
        return c == 65535 || c == '=';
    }

    private static boolean isDoneOrItemSeparator(char c) {
        return c == 65535 || c == ';';
    }

    private String getKeyword() {
        int start = this.index;
        do {
        } while (!isDoneOrKeywordAssign(next()));
        this.index--;
        return AsciiUtil.toLowerString(new String(this.id, start, this.index - start).trim());
    }

    private String getValue() {
        int start = this.index;
        do {
        } while (!isDoneOrItemSeparator(next()));
        this.index--;
        return new String(this.id, start, this.index - start).trim();
    }

    private Comparator<String> getKeyComparator() {
        Comparator<String> comp = new Comparator<String>() { // from class: android.icu.impl.LocaleIDParser.1
            @Override // java.util.Comparator
            public int compare(String lhs, String rhs) {
                return lhs.compareTo(rhs);
            }
        };
        return comp;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
    
        if (r2 != 65535) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004c, code lost:
    
        if (next() == ';') goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0024, code lost:
    
        r3 = getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (r3.length() != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002f, code lost:
    
        if (r0 != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0031, code lost:
    
        r0 = new java.util.TreeMap<>(getKeyComparator());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        r0.put(r1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        if (r0.containsKey(r1) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
    
        if (r0 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0050, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        r6.keywords = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        r1 = java.util.Collections.emptyMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0009, code lost:
    
        if (setToKeywordStart() != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r1 = getKeyword();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r1.length() != 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        r2 = next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r2 == '=') goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.String> getKeywordMap() {
        /*
            r6 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.keywords
            if (r0 != 0) goto L58
            r0 = 0
            boolean r1 = r6.setToKeywordStart()
            if (r1 == 0) goto L4e
        Lb:
            java.lang.String r1 = r6.getKeyword()
            int r2 = r1.length()
            if (r2 != 0) goto L16
            goto L4e
        L16:
            char r2 = r6.next()
            r3 = 61
            if (r2 == r3) goto L24
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r2 != r3) goto L46
            goto L4e
        L24:
            java.lang.String r3 = r6.getValue()
            int r4 = r3.length()
            if (r4 != 0) goto L2f
            goto L46
        L2f:
            if (r0 != 0) goto L3c
            java.util.TreeMap r4 = new java.util.TreeMap
            java.util.Comparator r5 = r6.getKeyComparator()
            r4.<init>(r5)
            r0 = r4
            goto L43
        L3c:
            boolean r4 = r0.containsKey(r1)
            if (r4 == 0) goto L43
            goto L46
        L43:
            r0.put(r1, r3)
        L46:
            char r1 = r6.next()
            r2 = 59
            if (r1 == r2) goto Lb
        L4e:
            if (r0 == 0) goto L52
            r1 = r0
            goto L56
        L52:
            java.util.Map r1 = java.util.Collections.emptyMap()
        L56:
            r6.keywords = r1
        L58:
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.keywords
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.LocaleIDParser.getKeywordMap():java.util.Map");
    }

    private int parseKeywords() {
        int oldBlen = this.buffer.length();
        Map<String, String> m = getKeywordMap();
        if (!m.isEmpty()) {
            boolean first = true;
            for (Map.Entry<String, String> e : m.entrySet()) {
                append(first ? KEYWORD_SEPARATOR : ITEM_SEPARATOR);
                first = false;
                append(e.getKey());
                append(KEYWORD_ASSIGN);
                append(e.getValue());
            }
            if (!first) {
                return oldBlen + 1;
            }
            return oldBlen;
        }
        return oldBlen;
    }

    public Iterator<String> getKeywords() {
        Map<String, String> m = getKeywordMap();
        if (m.isEmpty()) {
            return null;
        }
        return m.keySet().iterator();
    }

    public String getKeywordValue(String keywordName) {
        Map<String, String> m = getKeywordMap();
        if (m.isEmpty()) {
            return null;
        }
        return m.get(AsciiUtil.toLowerString(keywordName.trim()));
    }

    public void defaultKeywordValue(String keywordName, String value) {
        setKeywordValue(keywordName, value, false);
    }

    public void setKeywordValue(String keywordName, String value) {
        setKeywordValue(keywordName, value, true);
    }

    private void setKeywordValue(String keywordName, String value, boolean reset) {
        if (keywordName == null) {
            if (reset) {
                this.keywords = Collections.emptyMap();
                return;
            }
            return;
        }
        String keywordName2 = AsciiUtil.toLowerString(keywordName.trim());
        if (keywordName2.length() == 0) {
            throw new IllegalArgumentException("keyword must not be empty");
        }
        if (value != null) {
            value = value.trim();
            if (value.length() == 0) {
                throw new IllegalArgumentException("value must not be empty");
            }
        }
        Map<String, String> m = getKeywordMap();
        if (m.isEmpty()) {
            if (value != null) {
                this.keywords = new TreeMap(getKeyComparator());
                this.keywords.put(keywordName2, value.trim());
                return;
            }
            return;
        }
        if (reset || !m.containsKey(keywordName2)) {
            if (value != null) {
                m.put(keywordName2, value);
                return;
            }
            m.remove(keywordName2);
            if (m.isEmpty()) {
                this.keywords = Collections.emptyMap();
            }
        }
    }
}
