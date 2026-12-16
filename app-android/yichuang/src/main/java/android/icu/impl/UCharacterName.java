package android.icu.impl;

import android.icu.lang.UCharacter;
import android.icu.lang.UCharacterEnums;
import android.icu.text.UnicodeSet;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.MissingResourceException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class UCharacterName {
    static final int EXTENDED_CATEGORY_ = 33;
    private static final String FILE_NAME_ = "unames.icu";
    private static final int GROUP_MASK_ = 31;
    private static final int GROUP_SHIFT_ = 5;
    public static final UCharacterName INSTANCE;
    private static final int LEAD_SURROGATE_ = 31;
    public static final int LINES_PER_GROUP_ = 32;
    private static final int NON_CHARACTER_ = 30;
    private static final int OFFSET_HIGH_OFFSET_ = 1;
    private static final int OFFSET_LOW_OFFSET_ = 2;
    private static final int SINGLE_NIBBLE_MAX_ = 11;
    private static final int TRAIL_SURROGATE_ = 32;
    private static final String[] TYPE_NAMES_;
    private static final String UNKNOWN_TYPE_NAME_ = "unknown";
    private AlgorithmName[] m_algorithm_;
    private char[] m_groupinfo_;
    private byte[] m_groupstring_;
    private int m_maxISOCommentLength_;
    private int m_maxNameLength_;
    private byte[] m_tokenstring_;
    private char[] m_tokentable_;
    public int m_groupcount_ = 0;
    int m_groupsize_ = 0;
    private char[] m_groupoffsets_ = new char[33];
    private char[] m_grouplengths_ = new char[33];
    private int[] m_nameSet_ = new int[8];
    private int[] m_ISOCommentSet_ = new int[8];
    private StringBuffer m_utilStringBuffer_ = new StringBuffer();
    private int[] m_utilIntBuffer_ = new int[2];

    static {
        try {
            INSTANCE = new UCharacterName();
            TYPE_NAMES_ = new String[]{"unassigned", "uppercase letter", "lowercase letter", "titlecase letter", "modifier letter", "other letter", "non spacing mark", "enclosing mark", "combining spacing mark", "decimal digit number", "letter number", "other number", "space separator", "line separator", "paragraph separator", "control", "format", "private use area", "surrogate", "dash punctuation", "start punctuation", "end punctuation", "connector punctuation", "other punctuation", "math symbol", "currency symbol", "modifier symbol", "other symbol", "initial punctuation", "final punctuation", "noncharacter", "lead surrogate", "trail surrogate"};
        } catch (IOException e) {
            throw new MissingResourceException("Could not construct UCharacterName. Missing unames.icu", "", "");
        }
    }

    public String getName(int ch, int choice) {
        if (ch < 0 || ch > 1114111 || choice > 4) {
            return null;
        }
        String result = getAlgName(ch, choice);
        if (result == null || result.length() == 0) {
            if (choice == 2) {
                return getExtendedName(ch);
            }
            return getGroupName(ch, choice);
        }
        return result;
    }

    public int getCharFromName(int choice, String name) {
        if (choice >= 4 || name == null || name.length() == 0) {
            return -1;
        }
        int result = getExtendedChar(name.toLowerCase(Locale.ENGLISH), choice);
        if (result >= -1) {
            return result;
        }
        String upperCaseName = name.toUpperCase(Locale.ENGLISH);
        if (choice == 0 || choice == 2) {
            int count = 0;
            if (this.m_algorithm_ != null) {
                count = this.m_algorithm_.length;
            }
            for (int count2 = count - 1; count2 >= 0; count2--) {
                int result2 = this.m_algorithm_[count2].getChar(upperCaseName);
                if (result2 >= 0) {
                    return result2;
                }
            }
        }
        if (choice == 2) {
            int result3 = getGroupChar(upperCaseName, 0);
            if (result3 == -1) {
                return getGroupChar(upperCaseName, 3);
            }
            return result3;
        }
        return getGroupChar(upperCaseName, choice);
    }

    public int getGroupLengths(int index, char[] offsets, char[] lengths) {
        char length = 65535;
        int index2 = index * this.m_groupsize_;
        int stringoffset = UCharacterUtility.toInt(this.m_groupinfo_[index2 + 1], this.m_groupinfo_[index2 + 2]);
        offsets[0] = 0;
        int i = 0;
        while (i < 32) {
            byte b = this.m_groupstring_[stringoffset];
            for (int shift = 4; shift >= 0; shift -= 4) {
                byte n = (byte) ((b >> shift) & 15);
                if (length == 65535 && n > 11) {
                    length = (char) ((n - 12) << 4);
                } else {
                    if (length != 65535) {
                        lengths[i] = (char) ((length | n) + 12);
                    } else {
                        lengths[i] = (char) n;
                    }
                    if (i < 32) {
                        offsets[i + 1] = (char) (offsets[i] + lengths[i]);
                    }
                    length = 65535;
                    i++;
                }
            }
            stringoffset++;
        }
        return stringoffset;
    }

    public String getGroupName(int index, int length, int choice) {
        if (choice != 0 && choice != 2) {
            if (59 >= this.m_tokentable_.length || this.m_tokentable_[59] == 65535) {
                int fieldIndex = choice == 4 ? 2 : choice;
                do {
                    int oldindex = index;
                    index += UCharacterUtility.skipByteSubString(this.m_groupstring_, index, length, (byte) 59);
                    length -= index - oldindex;
                    fieldIndex--;
                } while (fieldIndex > 0);
            } else {
                length = 0;
            }
        }
        synchronized (this.m_utilStringBuffer_) {
            this.m_utilStringBuffer_.setLength(0);
            int i = 0;
            while (i < length) {
                byte b = this.m_groupstring_[index + i];
                i++;
                if (b >= this.m_tokentable_.length) {
                    if (b == 59) {
                        break;
                    }
                    this.m_utilStringBuffer_.append((int) b);
                } else {
                    char token = this.m_tokentable_[b & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED];
                    if (token == 65534) {
                        token = this.m_tokentable_[(b << 8) | (this.m_groupstring_[index + i] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED)];
                        i++;
                    }
                    if (token == 65535) {
                        if (b == 59) {
                            if (this.m_utilStringBuffer_.length() != 0 || choice != 2) {
                                break;
                            }
                        } else {
                            this.m_utilStringBuffer_.append((char) (b & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED));
                        }
                    } else {
                        UCharacterUtility.getNullTermByteSubString(this.m_utilStringBuffer_, this.m_tokenstring_, token);
                    }
                }
            }
            if (this.m_utilStringBuffer_.length() > 0) {
                return this.m_utilStringBuffer_.toString();
            }
            return null;
        }
    }

    public String getExtendedName(int ch) {
        String result = getName(ch, 0);
        if (result == null) {
            return getExtendedOr10Name(ch);
        }
        return result;
    }

    public int getGroup(int codepoint) {
        int endGroup = this.m_groupcount_;
        int msb = getCodepointMSB(codepoint);
        int result = 0;
        while (result < endGroup - 1) {
            int gindex = (result + endGroup) >> 1;
            if (msb < getGroupMSB(gindex)) {
                endGroup = gindex;
            } else {
                result = gindex;
            }
        }
        return result;
    }

    public String getExtendedOr10Name(int ch) {
        String result;
        String result2 = null;
        if (0 == 0) {
            int type = getType(ch);
            if (type >= TYPE_NAMES_.length) {
                result = UNKNOWN_TYPE_NAME_;
            } else {
                result = TYPE_NAMES_[type];
            }
            synchronized (this.m_utilStringBuffer_) {
                this.m_utilStringBuffer_.setLength(0);
                this.m_utilStringBuffer_.append('<');
                this.m_utilStringBuffer_.append(result);
                this.m_utilStringBuffer_.append('-');
                String chStr = Integer.toHexString(ch).toUpperCase(Locale.ENGLISH);
                for (int zeros = 4 - chStr.length(); zeros > 0; zeros--) {
                    this.m_utilStringBuffer_.append('0');
                }
                this.m_utilStringBuffer_.append(chStr);
                this.m_utilStringBuffer_.append('>');
                result2 = this.m_utilStringBuffer_.toString();
            }
        }
        return result2;
    }

    public int getGroupMSB(int gindex) {
        if (gindex >= this.m_groupcount_) {
            return -1;
        }
        return this.m_groupinfo_[this.m_groupsize_ * gindex];
    }

    public static int getCodepointMSB(int codepoint) {
        return codepoint >> 5;
    }

    public static int getGroupLimit(int msb) {
        return (msb << 5) + 32;
    }

    public static int getGroupMin(int msb) {
        return msb << 5;
    }

    public static int getGroupOffset(int codepoint) {
        return codepoint & 31;
    }

    public static int getGroupMinFromCodepoint(int codepoint) {
        return codepoint & (-32);
    }

    public int getAlgorithmLength() {
        return this.m_algorithm_.length;
    }

    public int getAlgorithmStart(int index) {
        return this.m_algorithm_[index].m_rangestart_;
    }

    public int getAlgorithmEnd(int index) {
        return this.m_algorithm_[index].m_rangeend_;
    }

    public String getAlgorithmName(int index, int codepoint) {
        String result;
        synchronized (this.m_utilStringBuffer_) {
            this.m_utilStringBuffer_.setLength(0);
            this.m_algorithm_[index].appendName(codepoint, this.m_utilStringBuffer_);
            result = this.m_utilStringBuffer_.toString();
        }
        return result;
    }

    public synchronized String getGroupName(int ch, int choice) {
        int msb = getCodepointMSB(ch);
        int group = getGroup(ch);
        if (msb != this.m_groupinfo_[this.m_groupsize_ * group]) {
            return null;
        }
        int index = getGroupLengths(group, this.m_groupoffsets_, this.m_grouplengths_);
        int offset = ch & 31;
        return getGroupName(this.m_groupoffsets_[offset] + index, this.m_grouplengths_[offset], choice);
    }

    public int getMaxCharNameLength() {
        if (initNameSetsLengths()) {
            return this.m_maxNameLength_;
        }
        return 0;
    }

    public int getMaxISOCommentLength() {
        if (initNameSetsLengths()) {
            return this.m_maxISOCommentLength_;
        }
        return 0;
    }

    public void getCharNameCharacters(UnicodeSet set) {
        convert(this.m_nameSet_, set);
    }

    public void getISOCommentCharacters(UnicodeSet set) {
        convert(this.m_ISOCommentSet_, set);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class AlgorithmName {
        static final int TYPE_0_ = 0;
        static final int TYPE_1_ = 1;
        private char[] m_factor_;
        private byte[] m_factorstring_;
        private String m_prefix_;
        private int m_rangeend_;
        private int m_rangestart_;
        private byte m_type_;
        private byte m_variant_;
        private StringBuffer m_utilStringBuffer_ = new StringBuffer();
        private int[] m_utilIntBuffer_ = new int[256];

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean setInfo(int rangestart, int rangeend, byte type, byte variant) {
            if (rangestart < 0 || rangestart > rangeend || rangeend > 1114111) {
                return false;
            }
            if (type == 0 || type == 1) {
                this.m_rangestart_ = rangestart;
                this.m_rangeend_ = rangeend;
                this.m_type_ = type;
                this.m_variant_ = variant;
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean setFactor(char[] factor) {
            if (factor.length == this.m_variant_) {
                this.m_factor_ = factor;
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean setPrefix(String prefix) {
            if (prefix != null && prefix.length() > 0) {
                this.m_prefix_ = prefix;
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean setFactorString(byte[] string) {
            this.m_factorstring_ = string;
            return true;
        }

        boolean contains(int ch) {
            return this.m_rangestart_ <= ch && ch <= this.m_rangeend_;
        }

        void appendName(int ch, StringBuffer str) {
            str.append(this.m_prefix_);
            switch (this.m_type_) {
                case 0:
                    str.append(Utility.hex(ch, this.m_variant_));
                    return;
                case 1:
                    int offset = ch - this.m_rangestart_;
                    int[] indexes = this.m_utilIntBuffer_;
                    synchronized (this.m_utilIntBuffer_) {
                        for (int i = this.m_variant_ - 1; i > 0; i--) {
                            int factor = this.m_factor_[i] & 255;
                            indexes[i] = offset % factor;
                            offset /= factor;
                        }
                        indexes[0] = offset;
                        str.append(getFactorString(indexes, this.m_variant_));
                    }
                    return;
                default:
                    return;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        int getChar(String name) {
            int prefixlen = this.m_prefix_.length();
            if (name.length() < prefixlen || !this.m_prefix_.equals(name.substring(0, prefixlen))) {
                return -1;
            }
            switch (this.m_type_) {
                case 0:
                    try {
                        int result = Integer.parseInt(name.substring(prefixlen), 16);
                        if (this.m_rangestart_ <= result) {
                            if (result <= this.m_rangeend_) {
                                return result;
                            }
                        }
                        return -1;
                    } catch (NumberFormatException e) {
                        return -1;
                    }
                case 1:
                    for (int ch = this.m_rangestart_; ch <= this.m_rangeend_; ch++) {
                        int offset = ch - this.m_rangestart_;
                        int[] indexes = this.m_utilIntBuffer_;
                        synchronized (this.m_utilIntBuffer_) {
                            for (int i = this.m_variant_ - 1; i > 0; i--) {
                                int factor = this.m_factor_[i] & 255;
                                indexes[i] = offset % factor;
                                offset /= factor;
                            }
                            indexes[0] = offset;
                            if (compareFactorString(indexes, this.m_variant_, name, prefixlen)) {
                                return ch;
                            }
                        }
                    }
                    return -1;
                default:
                    return -1;
            }
        }

        int add(int[] iArr, int i) {
            int add = UCharacterName.add(iArr, this.m_prefix_);
            switch (this.m_type_) {
                case 0:
                    add += this.m_variant_;
                    break;
                case 1:
                    for (int i2 = this.m_variant_ - 1; i2 > 0; i2--) {
                        int i3 = 0;
                        int i4 = 0;
                        for (int i5 = this.m_factor_[i2]; i5 > 0; i5--) {
                            synchronized (this.m_utilStringBuffer_) {
                                this.m_utilStringBuffer_.setLength(0);
                                i4 = UCharacterUtility.getNullTermByteSubString(this.m_utilStringBuffer_, this.m_factorstring_, i4);
                                UCharacterName.add(iArr, this.m_utilStringBuffer_);
                                if (this.m_utilStringBuffer_.length() > i3) {
                                    i3 = this.m_utilStringBuffer_.length();
                                }
                            }
                        }
                        add += i3;
                    }
                    break;
            }
            if (add > i) {
                return add;
            }
            return i;
        }

        private String getFactorString(int[] index, int length) {
            String stringBuffer;
            int size = this.m_factor_.length;
            if (index == null || length != size) {
                return null;
            }
            synchronized (this.m_utilStringBuffer_) {
                this.m_utilStringBuffer_.setLength(0);
                int count = 0;
                int size2 = size - 1;
                for (int i = 0; i <= size2; i++) {
                    char c = this.m_factor_[i];
                    count = UCharacterUtility.getNullTermByteSubString(this.m_utilStringBuffer_, this.m_factorstring_, UCharacterUtility.skipNullTermByteSubString(this.m_factorstring_, count, index[i]));
                    if (i != size2) {
                        count = UCharacterUtility.skipNullTermByteSubString(this.m_factorstring_, count, (c - index[i]) - 1);
                    }
                }
                stringBuffer = this.m_utilStringBuffer_.toString();
            }
            return stringBuffer;
        }

        private boolean compareFactorString(int[] index, int length, String str, int offset) {
            int size = this.m_factor_.length;
            if (index == null || length != size) {
                return false;
            }
            int count = 0;
            int strcount = offset;
            int size2 = size - 1;
            for (int i = 0; i <= size2; i++) {
                char c = this.m_factor_[i];
                count = UCharacterUtility.skipNullTermByteSubString(this.m_factorstring_, count, index[i]);
                strcount = UCharacterUtility.compareNullTermByteSubString(str, this.m_factorstring_, strcount, count);
                if (strcount < 0) {
                    return false;
                }
                if (i != size2) {
                    count = UCharacterUtility.skipNullTermByteSubString(this.m_factorstring_, count, c - index[i]);
                }
            }
            int i2 = str.length();
            if (strcount != i2) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean setToken(char[] token, byte[] tokenstring) {
        if (token != null && tokenstring != null && token.length > 0 && tokenstring.length > 0) {
            this.m_tokentable_ = token;
            this.m_tokenstring_ = tokenstring;
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean setAlgorithm(AlgorithmName[] alg) {
        if (alg != null && alg.length != 0) {
            this.m_algorithm_ = alg;
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean setGroupCountSize(int count, int size) {
        if (count <= 0 || size <= 0) {
            return false;
        }
        this.m_groupcount_ = count;
        this.m_groupsize_ = size;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean setGroup(char[] group, byte[] groupstring) {
        if (group != null && groupstring != null && group.length > 0 && groupstring.length > 0) {
            this.m_groupinfo_ = group;
            this.m_groupstring_ = groupstring;
            return true;
        }
        return false;
    }

    private UCharacterName() throws IOException {
        ByteBuffer b = ICUBinary.getRequiredData(FILE_NAME_);
        UCharacterNameReader reader = new UCharacterNameReader(b);
        reader.read(this);
    }

    private String getAlgName(int ch, int choice) {
        if (choice == 0 || choice == 2) {
            synchronized (this.m_utilStringBuffer_) {
                this.m_utilStringBuffer_.setLength(0);
                for (int index = this.m_algorithm_.length - 1; index >= 0; index--) {
                    if (this.m_algorithm_[index].contains(ch)) {
                        this.m_algorithm_[index].appendName(ch, this.m_utilStringBuffer_);
                        return this.m_utilStringBuffer_.toString();
                    }
                }
                return null;
            }
        }
        return null;
    }

    private synchronized int getGroupChar(String name, int choice) {
        for (int i = 0; i < this.m_groupcount_; i++) {
            int startgpstrindex = getGroupLengths(i, this.m_groupoffsets_, this.m_grouplengths_);
            int result = getGroupChar(startgpstrindex, this.m_grouplengths_, name, choice);
            if (result != -1) {
                return (this.m_groupinfo_[this.m_groupsize_ * i] << 5) | result;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x008c, code lost:
    
        if (r11 == r9) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0094, code lost:
    
        if (r17.m_groupstring_[r3 + r11] != 59) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0096, code lost:
    
        return r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [char] */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getGroupChar(int r18, char[] r19, java.lang.String r20, int r21) {
        /*
            r17 = this;
            r0 = r17
            r1 = r20
            r2 = r21
            r3 = 0
            int r4 = r20.length()
            r5 = 0
            r6 = r5
            r5 = r3
            r3 = r18
        L10:
            r7 = 32
            r8 = -1
            if (r6 > r7) goto L9c
            r7 = 0
            char r9 = r19[r6]
            r10 = 59
            if (r2 == 0) goto L32
            r11 = 2
            if (r2 == r11) goto L32
            r12 = 4
            if (r2 != r12) goto L23
            goto L24
        L23:
            r11 = r2
        L24:
            r12 = r3
            byte[] r13 = r0.m_groupstring_
            int r13 = android.icu.impl.UCharacterUtility.skipByteSubString(r13, r3, r9, r10)
            int r3 = r3 + r13
            int r13 = r3 - r12
            int r9 = r9 - r13
            int r11 = r11 + r8
            if (r11 > 0) goto L24
        L32:
            r11 = 0
        L33:
            if (r11 >= r9) goto L8a
            if (r7 == r8) goto L8a
            if (r7 >= r4) goto L8a
            byte[] r12 = r0.m_groupstring_
            int r13 = r3 + r11
            r5 = r12[r13]
            int r11 = r11 + 1
            char[] r12 = r0.m_tokentable_
            int r12 = r12.length
            if (r5 < r12) goto L54
            int r12 = r7 + 1
            char r7 = r1.charAt(r7)
            r13 = r5 & 255(0xff, float:3.57E-43)
            if (r7 == r13) goto L52
            r7 = -1
            goto L33
        L52:
            r7 = r12
            goto L33
        L54:
            char[] r12 = r0.m_tokentable_
            r13 = r5 & 255(0xff, float:3.57E-43)
            char r12 = r12[r13]
            r13 = 65534(0xfffe, float:9.1833E-41)
            if (r12 != r13) goto L70
            char[] r13 = r0.m_tokentable_
            int r14 = r5 << 8
            byte[] r15 = r0.m_groupstring_
            int r16 = r3 + r11
            r15 = r15[r16]
            r15 = r15 & 255(0xff, float:3.57E-43)
            r14 = r14 | r15
            char r12 = r13[r14]
            int r11 = r11 + 1
        L70:
            r13 = 65535(0xffff, float:9.1834E-41)
            if (r12 != r13) goto L83
            int r13 = r7 + 1
            char r7 = r1.charAt(r7)
            r14 = r5 & 255(0xff, float:3.57E-43)
            if (r7 == r14) goto L81
            r7 = -1
            goto L33
        L81:
            r7 = r13
            goto L33
        L83:
            byte[] r13 = r0.m_tokenstring_
            int r7 = android.icu.impl.UCharacterUtility.compareNullTermByteSubString(r1, r13, r7, r12)
            goto L33
        L8a:
            if (r4 != r7) goto L97
            if (r11 == r9) goto L96
            byte[] r8 = r0.m_groupstring_
            int r12 = r3 + r11
            r8 = r8[r12]
            if (r8 != r10) goto L97
        L96:
            return r6
        L97:
            int r3 = r3 + r9
            int r6 = r6 + 1
            goto L10
        L9c:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.UCharacterName.getGroupChar(int, char[], java.lang.String, int):int");
    }

    private static int getType(int ch) {
        if (UCharacterUtility.isNonCharacter(ch)) {
            return 30;
        }
        int result = UCharacter.getType(ch);
        if (result == 18) {
            if (ch <= 56319) {
                return 31;
            }
            return 32;
        }
        return result;
    }

    private static int getExtendedChar(String name, int choice) {
        int startIndex;
        int startIndex2;
        int hexLength;
        if (name.charAt(0) == '<') {
            if (choice == 2) {
                int endIndex = name.length() - 1;
                if (name.charAt(endIndex) != '>' || (startIndex = name.lastIndexOf(45)) < 0 || (hexLength = endIndex - (startIndex2 = startIndex + 1)) < 1 || 8 < hexLength) {
                    return -1;
                }
                try {
                    int result = Integer.parseInt(name.substring(startIndex2, endIndex), 16);
                    if (result < 0 || 1114111 < result) {
                        return -1;
                    }
                    int charType = getType(result);
                    String type = name.substring(1, startIndex2 - 1);
                    int length = TYPE_NAMES_.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        if (type.compareTo(TYPE_NAMES_[i]) != 0) {
                            i++;
                        } else if (charType == i) {
                            return result;
                        }
                    }
                } catch (NumberFormatException e) {
                    return -1;
                }
            }
            return -1;
        }
        return -2;
    }

    private static void add(int[] set, char ch) {
        int i = ch >>> 5;
        set[i] = set[i] | (1 << (ch & 31));
    }

    private static boolean contains(int[] set, char ch) {
        return (set[ch >>> 5] & (1 << (ch & 31))) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int add(int[] set, String str) {
        int result = str.length();
        for (int i = result - 1; i >= 0; i--) {
            add(set, str.charAt(i));
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int add(int[] set, StringBuffer str) {
        int result = str.length();
        for (int i = result - 1; i >= 0; i--) {
            add(set, str.charAt(i));
        }
        return result;
    }

    private int addAlgorithmName(int maxlength) {
        for (int i = this.m_algorithm_.length - 1; i >= 0; i--) {
            int result = this.m_algorithm_[i].add(this.m_nameSet_, maxlength);
            if (result > maxlength) {
                maxlength = result;
            }
        }
        return maxlength;
    }

    private int addExtendedName(int maxlength) {
        for (int i = TYPE_NAMES_.length - 1; i >= 0; i--) {
            int length = add(this.m_nameSet_, TYPE_NAMES_[i]) + 9;
            if (length > maxlength) {
                maxlength = length;
            }
        }
        return maxlength;
    }

    private int[] addGroupName(int offset, int length, byte[] tokenlength, int[] set) {
        int resultnlength = 0;
        int resultplength = 0;
        while (resultplength < length) {
            char b = (char) (this.m_groupstring_[offset + resultplength] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED);
            resultplength++;
            if (b == ';') {
                break;
            }
            if (b >= this.m_tokentable_.length) {
                add(set, b);
                resultnlength++;
            } else {
                char token = this.m_tokentable_[b & 255];
                if (token == 65534) {
                    b = (char) ((b << '\b') | (this.m_groupstring_[offset + resultplength] & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED));
                    token = this.m_tokentable_[b];
                    resultplength++;
                }
                if (token == 65535) {
                    add(set, b);
                    resultnlength++;
                } else {
                    byte tlength = tokenlength[b];
                    if (tlength == 0) {
                        synchronized (this.m_utilStringBuffer_) {
                            this.m_utilStringBuffer_.setLength(0);
                            UCharacterUtility.getNullTermByteSubString(this.m_utilStringBuffer_, this.m_tokenstring_, token);
                            tlength = (byte) add(set, this.m_utilStringBuffer_);
                        }
                        tokenlength[b] = tlength;
                    }
                    resultnlength += tlength;
                }
            }
        }
        this.m_utilIntBuffer_[0] = resultnlength;
        this.m_utilIntBuffer_[1] = resultplength;
        return this.m_utilIntBuffer_;
    }

    private void addGroupName(int maxlength) {
        int maxisolength = 0;
        char[] offsets = new char[34];
        char[] lengths = new char[34];
        byte[] tokenlengths = new byte[this.m_tokentable_.length];
        for (int i = 0; i < this.m_groupcount_; i++) {
            int offset = getGroupLengths(i, offsets, lengths);
            for (int linenumber = 0; linenumber < 32; linenumber++) {
                int lineoffset = offsets[linenumber] + offset;
                char c = lengths[linenumber];
                if (c != 0) {
                    int[] parsed = addGroupName(lineoffset, c, tokenlengths, this.m_nameSet_);
                    if (parsed[0] > maxlength) {
                        maxlength = parsed[0];
                    }
                    int lineoffset2 = lineoffset + parsed[1];
                    if (parsed[1] < c) {
                        int length = c - parsed[1];
                        int[] parsed2 = addGroupName(lineoffset2, length, tokenlengths, this.m_nameSet_);
                        if (parsed2[0] > maxlength) {
                            maxlength = parsed2[0];
                        }
                        int lineoffset3 = lineoffset2 + parsed2[1];
                        if (parsed2[1] < length) {
                            int length2 = length - parsed2[1];
                            if (addGroupName(lineoffset3, length2, tokenlengths, this.m_ISOCommentSet_)[1] > maxisolength) {
                                maxisolength = length2;
                            }
                        }
                    }
                }
            }
        }
        this.m_maxISOCommentLength_ = maxisolength;
        this.m_maxNameLength_ = maxlength;
    }

    private boolean initNameSetsLengths() {
        if (this.m_maxNameLength_ > 0) {
            return true;
        }
        for (int i = "0123456789ABCDEF<>-".length() - 1; i >= 0; i--) {
            add(this.m_nameSet_, "0123456789ABCDEF<>-".charAt(i));
        }
        this.m_maxNameLength_ = addAlgorithmName(0);
        this.m_maxNameLength_ = addExtendedName(this.m_maxNameLength_);
        addGroupName(this.m_maxNameLength_);
        return true;
    }

    private void convert(int[] set, UnicodeSet uset) {
        uset.clear();
        if (!initNameSetsLengths()) {
            return;
        }
        for (char c = 255; c > 0; c = (char) (c - 1)) {
            if (contains(set, c)) {
                uset.add(c);
            }
        }
    }
}
