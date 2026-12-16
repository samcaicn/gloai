package android.icu.impl;

import android.icu.impl.ICUBinary;
import android.icu.impl.Normalizer2Impl;
import android.icu.impl.Trie2;
import android.icu.lang.UCharacter;
import android.icu.lang.UProperty;
import android.icu.lang.UScript;
import android.icu.text.ArabicShaping;
import android.icu.text.Normalizer;
import android.icu.text.Normalizer2;
import android.icu.text.UTF16;
import android.icu.text.UnicodeSet;
import android.icu.util.CodePointMap;
import android.icu.util.CodePointTrie;
import android.icu.util.ICUException;
import android.icu.util.ICUUncheckedIOException;
import android.icu.util.VersionInfo;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.MissingResourceException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class UCharacterProperty {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int AGE_SHIFT_ = 24;
    private static final int ALPHABETIC_PROPERTY_ = 8;
    private static final int ASCII_HEX_DIGIT_PROPERTY_ = 7;
    private static final int BLOCK_MASK_ = 130816;
    private static final int BLOCK_SHIFT_ = 8;
    private static final int CGJ = 847;
    private static final int CR = 13;
    private static final int DASH_PROPERTY_ = 1;
    private static final String DATA_FILE_NAME_ = "uprops.icu";
    private static final int DATA_FORMAT = 1431335535;
    private static final int DECOMPOSITION_TYPE_MASK_ = 31;
    private static final int DEFAULT_IGNORABLE_CODE_POINT_PROPERTY_ = 19;
    private static final int DEL = 127;
    private static final int DEPRECATED_PROPERTY_ = 20;
    private static final int DIACRITIC_PROPERTY_ = 10;
    private static final int EAST_ASIAN_MASK_ = 917504;
    private static final int EAST_ASIAN_SHIFT_ = 17;
    private static final int EXTENDER_PROPERTY_ = 11;
    private static final int FIGURESP = 8199;
    private static final int FIRST_NIBBLE_SHIFT_ = 4;
    private static final int GCB_MASK = 992;
    private static final int GCB_SHIFT = 5;
    private static final int GRAPHEME_BASE_PROPERTY_ = 26;
    private static final int GRAPHEME_EXTEND_PROPERTY_ = 13;
    private static final int GRAPHEME_LINK_PROPERTY_ = 14;
    private static final int HAIRSP = 8202;
    private static final int HEX_DIGIT_PROPERTY_ = 6;
    private static final int HYPHEN_PROPERTY_ = 2;
    private static final int IDEOGRAPHIC_PROPERTY_ = 9;
    private static final int IDS_BINARY_OPERATOR_PROPERTY_ = 15;
    private static final int IDS_TRINARY_OPERATOR_PROPERTY_ = 16;
    private static final int ID_CONTINUE_PROPERTY_ = 25;
    private static final int ID_START_PROPERTY_ = 24;
    private static final int ID_TYPE_ALLOWED_MIN = 60;
    private static final int ID_TYPE_BIT = 128;
    private static final int ID_TYPE_DEFAULT_IGNORABLE = 49;
    private static final int ID_TYPE_DEPRECATED = 48;
    private static final int ID_TYPE_EXCLUSION = 32;
    private static final int ID_TYPE_FORBIDDEN = 48;
    private static final int ID_TYPE_INCLUSION = 62;
    private static final int ID_TYPE_LIMITED_USE = 16;
    private static final int ID_TYPE_NOT_CHARACTER = 0;
    private static final int ID_TYPE_NOT_NFKC = 50;
    private static final int ID_TYPE_NOT_XID = 1;
    private static final int ID_TYPE_OBSOLETE = 2;
    private static final int ID_TYPE_RECOMMENDED = 63;
    private static final int ID_TYPE_SHIFT = 26;
    private static final int ID_TYPE_TECHNICAL = 4;
    private static final int ID_TYPE_UNCOMMON_USE = 8;
    private static final int INHSWAP = 8298;
    public static final UCharacterProperty INSTANCE;
    private static final int LAST_NIBBLE_MASK_ = 15;
    public static final char LATIN_CAPITAL_LETTER_I_WITH_DOT_ABOVE_ = 304;
    public static final char LATIN_SMALL_LETTER_DOTLESS_I_ = 305;
    public static final char LATIN_SMALL_LETTER_I_ = 'i';
    private static final int LB_MASK = 66060288;
    private static final int LB_SHIFT = 20;
    private static final int LOGICAL_ORDER_EXCEPTION_PROPERTY_ = 21;
    private static final int MATH_PROPERTY_ = 5;
    public static final int MAX_SCRIPT = 1023;
    static final int MY_MASK = 30;
    private static final int NBSP = 160;
    private static final int NL = 133;
    private static final int NNBSP = 8239;
    private static final int NOMDIG = 8303;
    private static final int NONCHARACTER_CODE_POINT_PROPERTY_ = 12;
    private static final int NTV_BASE60_START_ = 768;
    private static final int NTV_DECIMAL_START_ = 1;
    private static final int NTV_DIGIT_START_ = 11;
    private static final int NTV_FRACTION20_START_ = 804;
    private static final int NTV_FRACTION32_START_ = 828;
    private static final int NTV_FRACTION_START_ = 176;
    private static final int NTV_LARGE_START_ = 480;
    private static final int NTV_NONE_ = 0;
    private static final int NTV_NUMERIC_START_ = 21;
    private static final int NTV_RESERVED_START_ = 844;
    private static final int NUMERIC_TYPE_VALUE_SHIFT_ = 6;
    private static final int PATTERN_SYNTAX = 29;
    private static final int PATTERN_WHITE_SPACE = 30;
    private static final int PREPENDED_CONCATENATION_MARK = 31;
    private static final int QUOTATION_MARK_PROPERTY_ = 3;
    private static final int RADICAL_PROPERTY_ = 17;
    private static final int RLM = 8207;
    private static final int SB_MASK = 1015808;
    private static final int SB_SHIFT = 15;
    public static final int SCRIPT_HIGH_MASK = 3145728;
    public static final int SCRIPT_HIGH_SHIFT = 12;
    public static final int SCRIPT_LOW_MASK = 255;
    public static final int SCRIPT_X_MASK = 15728895;
    public static final int SCRIPT_X_WITH_COMMON = 4194304;
    public static final int SCRIPT_X_WITH_INHERITED = 8388608;
    public static final int SCRIPT_X_WITH_OTHER = 12582912;
    public static final int SRC_BIDI = 5;
    public static final int SRC_CASE = 4;
    public static final int SRC_CASE_AND_NORM = 7;
    public static final int SRC_CHAR = 1;
    public static final int SRC_CHAR_AND_PROPSVEC = 6;
    public static final int SRC_COUNT = 18;
    public static final int SRC_EMOJI = 15;
    public static final int SRC_IDSU = 16;
    public static final int SRC_ID_COMPAT_MATH = 17;
    public static final int SRC_INPC = 12;
    public static final int SRC_INSC = 13;
    public static final int SRC_NAMES = 3;
    public static final int SRC_NFC = 8;
    public static final int SRC_NFC_CANON_ITER = 11;
    public static final int SRC_NFKC = 9;
    public static final int SRC_NFKC_CF = 10;
    public static final int SRC_NONE = 0;
    public static final int SRC_PROPSVEC = 2;
    public static final int SRC_VO = 14;
    private static final int S_TERM_PROPERTY_ = 27;
    private static final int TAB = 9;
    private static final int TERMINAL_PUNCTUATION_PROPERTY_ = 4;
    public static final int TYPE_MASK = 31;
    private static final int UNIFIED_IDEOGRAPH_PROPERTY_ = 18;
    private static final int U_A = 65;
    private static final int U_F = 70;
    private static final int U_FW_A = 65313;
    private static final int U_FW_F = 65318;
    private static final int U_FW_Z = 65338;
    private static final int U_FW_a = 65345;
    private static final int U_FW_f = 65350;
    private static final int U_FW_z = 65370;
    private static final int U_Z = 90;
    private static final int U_a = 97;
    private static final int U_f = 102;
    private static final int U_z = 122;
    private static final int VARIATION_SELECTOR_PROPERTY_ = 28;
    private static final int WB_MASK = 31744;
    private static final int WB_SHIFT = 10;
    private static final int WHITE_SPACE_PROPERTY_ = 0;
    private static final int WJ = 8288;
    private static final int XID_CONTINUE_PROPERTY_ = 23;
    private static final int XID_START_PROPERTY_ = 22;
    private static final int ZWNBSP = 65279;
    BinaryProperty[] binProps;
    IntProperty[] intProps;
    int m_additionalColumnsCount_;
    Trie2_16 m_additionalTrie_;
    int[] m_additionalVectors_;
    int m_maxBlockScriptValue_;
    int m_maxJTGValue_;
    public char[] m_scriptExtensions_;
    public Trie2_16 m_trie_;
    public VersionInfo m_unicodeVersion_;
    private static final int GC_CN_MASK = getMask(0);
    private static final int GC_CC_MASK = getMask(15);
    private static final int GC_CS_MASK = getMask(18);
    private static final int GC_ZS_MASK = getMask(12);
    private static final int GC_ZL_MASK = getMask(13);
    private static final int GC_ZP_MASK = getMask(14);
    private static final int GC_Z_MASK = (GC_ZS_MASK | GC_ZL_MASK) | GC_ZP_MASK;
    private static final int[] ID_COMPAT_MATH_CONTINUE = {178, 180, 185, 186, 8304, 8305, 8308, 8319, 8320, 8335};
    private static final int[] ID_COMPAT_MATH_START = {8706, 8711, 8734, 120513, 120539, 120571, 120597, 120629, 120655, 120687, 120713, 120745, 120771};
    private static final int[] gcbToHst = {0, 0, 0, 0, 1, 0, 4, 5, 3, 2};
    private static final int[] idTypeToEncoded = {0, 48, 49, 50, 129, 160, 130, 132, 136, 144, 62, 63};

    static {
        try {
            INSTANCE = new UCharacterProperty();
        } catch (IOException e) {
            throw new MissingResourceException(e.getMessage(), "", "");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static final class LayoutProps {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final int DATA_FORMAT = 1281456495;
        private static final int IX_INPC_TRIE_TOP = 1;
        private static final int IX_INSC_TRIE_TOP = 2;
        private static final int IX_MAX_VALUES = 9;
        private static final int IX_VO_TRIE_TOP = 3;
        private static final int MAX_INPC_SHIFT = 24;
        private static final int MAX_INSC_SHIFT = 16;
        private static final int MAX_VO_SHIFT = 8;
        CodePointTrie inpcTrie;
        CodePointTrie inscTrie;
        int maxInpcValue;
        int maxInscValue;
        int maxVoValue;
        CodePointTrie voTrie;
        private static final IsAcceptable IS_ACCEPTABLE = new IsAcceptable();
        static final LayoutProps INSTANCE = new LayoutProps();

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
        private static final class IsAcceptable implements ICUBinary.Authenticate {
            private IsAcceptable() {
            }

            @Override // android.icu.impl.ICUBinary.Authenticate
            public boolean isDataVersionAcceptable(byte[] version) {
                return version[0] == 1;
            }
        }

        LayoutProps() {
            this.inpcTrie = null;
            this.inscTrie = null;
            this.voTrie = null;
            this.maxInpcValue = 0;
            this.maxInscValue = 0;
            this.maxVoValue = 0;
            ByteBuffer bytes = ICUBinary.getRequiredData("ulayout.icu");
            try {
                ICUBinary.readHeaderAndDataVersion(bytes, DATA_FORMAT, IS_ACCEPTABLE);
                int startPos = bytes.position();
                int indexesLength = bytes.getInt();
                if (indexesLength < 12) {
                    throw new ICUUncheckedIOException("Text layout properties data: not enough indexes");
                }
                int[] inIndexes = new int[indexesLength];
                inIndexes[0] = indexesLength;
                for (int i = 1; i < indexesLength; i++) {
                    inIndexes[i] = bytes.getInt();
                }
                int i2 = indexesLength * 4;
                int top = inIndexes[1];
                int trieSize = top - i2;
                if (trieSize >= 16) {
                    this.inpcTrie = CodePointTrie.fromBinary(null, null, bytes);
                }
                int pos = bytes.position() - startPos;
                ICUBinary.skipBytes(bytes, top - pos);
                int top2 = inIndexes[2];
                int trieSize2 = top2 - top;
                if (trieSize2 >= 16) {
                    this.inscTrie = CodePointTrie.fromBinary(null, null, bytes);
                }
                int pos2 = bytes.position() - startPos;
                ICUBinary.skipBytes(bytes, top2 - pos2);
                int top3 = inIndexes[3];
                int trieSize3 = top3 - top2;
                if (trieSize3 >= 16) {
                    this.voTrie = CodePointTrie.fromBinary(null, null, bytes);
                }
                int pos3 = bytes.position() - startPos;
                ICUBinary.skipBytes(bytes, top3 - pos3);
                int maxValues = inIndexes[9];
                this.maxInpcValue = maxValues >>> 24;
                this.maxInscValue = (maxValues >> 16) & 255;
                this.maxVoValue = (maxValues >> 8) & 255;
            } catch (IOException e) {
                throw new ICUUncheckedIOException(e);
            }
        }

        public UnicodeSet addPropertyStarts(int src, UnicodeSet set) {
            CodePointTrie trie;
            switch (src) {
                case 12:
                    trie = this.inpcTrie;
                    break;
                case 13:
                    trie = this.inscTrie;
                    break;
                case 14:
                    trie = this.voTrie;
                    break;
                default:
                    throw new IllegalStateException();
            }
            if (trie == null) {
                throw new MissingResourceException("no data for one of the text layout properties; src=" + src, "LayoutProps", "");
            }
            CodePointMap.Range range = new CodePointMap.Range();
            for (int start = 0; trie.getRange(start, null, range); start = range.getEnd() + 1) {
                set.add(start);
            }
            return set;
        }
    }

    public final int getProperty(int ch) {
        return this.m_trie_.get(ch);
    }

    public int getAdditional(int codepoint, int column) {
        if (column >= this.m_additionalColumnsCount_) {
            return 0;
        }
        return this.m_additionalVectors_[this.m_additionalTrie_.get(codepoint) + column];
    }

    public VersionInfo getAge(int codepoint) {
        int version = getAdditional(codepoint, 0) >> 24;
        return VersionInfo.getInstance((version >> 4) & 15, version & 15, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isgraphPOSIX(int c) {
        return (getMask(UCharacter.getType(c)) & (((GC_CC_MASK | GC_CS_MASK) | GC_CN_MASK) | GC_Z_MASK)) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public class BinaryProperty {
        int column;
        int mask;

        BinaryProperty(int column, int mask) {
            this.column = column;
            this.mask = mask;
        }

        BinaryProperty(int source) {
            this.column = source;
            this.mask = 0;
        }

        final int getSource() {
            if (this.mask == 0) {
                return this.column;
            }
            return 2;
        }

        boolean contains(int c) {
            return (UCharacterProperty.this.getAdditional(c, this.column) & this.mask) != 0;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private class CaseBinaryProperty extends BinaryProperty {
        int which;

        CaseBinaryProperty(int which) {
            super(4);
            this.which = which;
        }

        @Override // android.icu.impl.UCharacterProperty.BinaryProperty
        boolean contains(int c) {
            return UCaseProps.INSTANCE.hasBinaryProperty(c, this.which);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private class EmojiBinaryProperty extends BinaryProperty {
        int which;

        EmojiBinaryProperty(int which) {
            super(15);
            this.which = which;
        }

        @Override // android.icu.impl.UCharacterProperty.BinaryProperty
        boolean contains(int c) {
            return EmojiProps.INSTANCE.hasBinaryProperty(c, this.which);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private class NormInertBinaryProperty extends BinaryProperty {
        int which;

        NormInertBinaryProperty(int source, int which) {
            super(source);
            this.which = which;
        }

        @Override // android.icu.impl.UCharacterProperty.BinaryProperty
        boolean contains(int c) {
            return Norm2AllModes.getN2WithImpl(this.which - 37).isInert(c);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private class MathCompatBinaryProperty extends BinaryProperty {
        int which;

        MathCompatBinaryProperty(int which) {
            super(17);
            this.which = which;
        }

        @Override // android.icu.impl.UCharacterProperty.BinaryProperty
        boolean contains(int c) {
            if (this.which == 74) {
                for (int i = 0; i < UCharacterProperty.ID_COMPAT_MATH_CONTINUE.length; i += 2) {
                    if (c < UCharacterProperty.ID_COMPAT_MATH_CONTINUE[i]) {
                        return false;
                    }
                    if (c < UCharacterProperty.ID_COMPAT_MATH_CONTINUE[i + 1]) {
                        return true;
                    }
                }
            }
            if (c < UCharacterProperty.ID_COMPAT_MATH_START[0]) {
                return false;
            }
            for (int startChar : UCharacterProperty.ID_COMPAT_MATH_START) {
                if (c == startChar) {
                    return true;
                }
            }
            return false;
        }
    }

    public boolean hasBinaryProperty(int c, int which) {
        if (which < 0 || 75 <= which) {
            return false;
        }
        return this.binProps[which].contains(c);
    }

    public int getType(int c) {
        return getProperty(c) & 31;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public class IntProperty {
        int column;
        int mask;
        int shift;

        IntProperty(int column, int mask, int shift) {
            this.column = column;
            this.mask = mask;
            this.shift = shift;
        }

        IntProperty(int source) {
            this.column = source;
            this.mask = 0;
        }

        final int getSource() {
            if (this.mask == 0) {
                return this.column;
            }
            return 2;
        }

        int getValue(int c) {
            return (UCharacterProperty.this.getAdditional(c, this.column) & this.mask) >>> this.shift;
        }

        int getMaxValue(int which) {
            return (UCharacterProperty.this.getMaxValues(this.column) & this.mask) >>> this.shift;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private class BiDiIntProperty extends IntProperty {
        BiDiIntProperty() {
            super(5);
        }

        @Override // android.icu.impl.UCharacterProperty.IntProperty
        int getMaxValue(int which) {
            return UBiDiProps.INSTANCE.getMaxValue(which);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private class CombiningClassIntProperty extends IntProperty {
        CombiningClassIntProperty(int source) {
            super(source);
        }

        @Override // android.icu.impl.UCharacterProperty.IntProperty
        int getMaxValue(int which) {
            return 255;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private class NormQuickCheckIntProperty extends IntProperty {
        int max;
        int which;

        NormQuickCheckIntProperty(int source, int which, int max) {
            super(source);
            this.which = which;
            this.max = max;
        }

        @Override // android.icu.impl.UCharacterProperty.IntProperty
        int getValue(int c) {
            return Norm2AllModes.getN2WithImpl(this.which - 4108).getQuickCheck(c);
        }

        @Override // android.icu.impl.UCharacterProperty.IntProperty
        int getMaxValue(int which) {
            return this.max;
        }
    }

    public int getIntPropertyValue(int i, int i2) {
        if (i2 < 4096) {
            if (i2 < 0 || i2 >= 75) {
                return 0;
            }
            return this.binProps[i2].contains(i) ? 1 : 0;
        }
        if (i2 < 4122) {
            return this.intProps[i2 - 4096].getValue(i);
        }
        if (i2 == 8192) {
            return getMask(getType(i));
        }
        return 0;
    }

    public int getIntPropertyMaxValue(int which) {
        if (which < 4096) {
            if (which >= 0 && which < 75) {
                return 1;
            }
            return -1;
        }
        if (which < 4122) {
            return this.intProps[which - 4096].getMaxValue(which);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int getSource(int which) {
        if (which < 0) {
            return 0;
        }
        if (which < 75) {
            return this.binProps[which].getSource();
        }
        if (which < 4096) {
            return 0;
        }
        if (which < 4122) {
            return this.intProps[which - 4096].getSource();
        }
        if (which < 16384) {
            switch (which) {
                case 8192:
                case 12288:
                    return 1;
                default:
                    return 0;
            }
        }
        if (which >= 16398) {
            switch (which) {
                case 28672:
                case UProperty.IDENTIFIER_TYPE /* 28673 */:
                    return 2;
                default:
                    return 0;
            }
        }
        switch (which) {
            case 16384:
                return 2;
            case UProperty.BIDI_MIRRORING_GLYPH /* 16385 */:
                return 5;
            case UProperty.CASE_FOLDING /* 16386 */:
            case UProperty.LOWERCASE_MAPPING /* 16388 */:
            case UProperty.SIMPLE_CASE_FOLDING /* 16390 */:
            case UProperty.SIMPLE_LOWERCASE_MAPPING /* 16391 */:
            case UProperty.SIMPLE_TITLECASE_MAPPING /* 16392 */:
            case UProperty.SIMPLE_UPPERCASE_MAPPING /* 16393 */:
            case UProperty.TITLECASE_MAPPING /* 16394 */:
            case UProperty.UPPERCASE_MAPPING /* 16396 */:
                return 4;
            case UProperty.ISO_COMMENT /* 16387 */:
            case UProperty.NAME /* 16389 */:
            case UProperty.UNICODE_1_NAME /* 16395 */:
                return 3;
            default:
                return 0;
        }
    }

    public int getMaxValues(int column) {
        switch (column) {
            case 0:
                return this.m_maxBlockScriptValue_;
            case 1:
            default:
                return 0;
            case 2:
                return this.m_maxJTGValue_;
        }
    }

    public static final int getMask(int type) {
        return 1 << type;
    }

    public static int getEuropeanDigit(int ch) {
        if (ch > 122 && ch < U_FW_A) {
            return -1;
        }
        if (ch < 65) {
            return -1;
        }
        if ((ch > 90 && ch < 97) || ch > U_FW_z) {
            return -1;
        }
        if (ch > U_FW_Z && ch < U_FW_a) {
            return -1;
        }
        if (ch <= 122) {
            return (ch + 10) - (ch > 90 ? 97 : 65);
        }
        if (ch <= U_FW_Z) {
            return (ch + 10) - U_FW_A;
        }
        return (ch + 10) - U_FW_a;
    }

    public int digit(int c) {
        int value = getNumericTypeValue(getProperty(c)) - 1;
        if (value <= 9) {
            return value;
        }
        return -1;
    }

    public int getNumericValue(int c) {
        int ntv = getNumericTypeValue(getProperty(c));
        if (ntv == 0) {
            return getEuropeanDigit(c);
        }
        if (ntv < 11) {
            return ntv - 1;
        }
        if (ntv < 21) {
            return ntv - 11;
        }
        if (ntv < 176) {
            return ntv - 21;
        }
        if (ntv < NTV_LARGE_START_) {
            return -2;
        }
        if (ntv < 768) {
            int mant = (ntv >> 5) - 14;
            int exp = (ntv & 31) + 2;
            if (exp >= 9 && (exp != 9 || mant > 2)) {
                return -2;
            }
            int numValue = mant;
            do {
                numValue *= 10;
                exp--;
            } while (exp > 0);
            return numValue;
        }
        if (ntv >= NTV_FRACTION20_START_) {
            return -2;
        }
        int numValue2 = (ntv >> 2) - 191;
        switch ((ntv & 3) + 1) {
            case 1:
                return numValue2 * 60;
            case 2:
                return numValue2 * 3600;
            case 3:
                return numValue2 * 216000;
            case 4:
                return numValue2 * 12960000;
            default:
                return numValue2;
        }
    }

    public double getUnicodeNumericValue(int c) {
        int ntv = getNumericTypeValue(getProperty(c));
        if (ntv == 0) {
            return -1.23456789E8d;
        }
        if (ntv < 11) {
            return ntv - 1;
        }
        if (ntv < 21) {
            return ntv - 11;
        }
        if (ntv < 176) {
            return ntv - 21;
        }
        if (ntv < NTV_LARGE_START_) {
            int numerator = (ntv >> 4) - 12;
            int denominator = (ntv & 15) + 1;
            return numerator / denominator;
        }
        if (ntv < 768) {
            int mant = (ntv >> 5) - 14;
            int exp = (ntv & 31) + 2;
            double numValue = mant;
            while (exp >= 4) {
                numValue *= 10000.0d;
                exp -= 4;
            }
            switch (exp) {
                case 1:
                    return numValue * 10.0d;
                case 2:
                    return numValue * 100.0d;
                case 3:
                    return numValue * 1000.0d;
                default:
                    return numValue;
            }
        }
        if (ntv < NTV_FRACTION20_START_) {
            int numValue2 = (ntv >> 2) - 191;
            int exp2 = (ntv & 3) + 1;
            switch (exp2) {
                case 1:
                    numValue2 *= 60;
                    break;
                case 2:
                    numValue2 *= 3600;
                    break;
                case 3:
                    numValue2 *= 216000;
                    break;
                case 4:
                    numValue2 *= 12960000;
                    break;
            }
            return numValue2;
        }
        if (ntv < NTV_FRACTION32_START_) {
            int frac20 = ntv - 804;
            int numerator2 = ((frac20 & 3) * 2) + 1;
            int denominator2 = 20 << (frac20 >> 2);
            return numerator2 / denominator2;
        }
        if (ntv >= NTV_RESERVED_START_) {
            return -1.23456789E8d;
        }
        int frac32 = ntv - 828;
        int numerator3 = ((frac32 & 3) * 2) + 1;
        int denominator3 = 32 << (frac32 >> 2);
        return numerator3 / denominator3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int getNumericTypeValue(int props) {
        return props >> 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ntvGetType(int ntv) {
        if (ntv == 0) {
            return 0;
        }
        if (ntv < 11) {
            return 1;
        }
        return ntv < 21 ? 2 : 3;
    }

    public static final int mergeScriptCodeOrIndex(int scriptX) {
        return ((3145728 & scriptX) >> 12) | (scriptX & 255);
    }

    private UCharacterProperty() throws IOException {
        int i = 1;
        int i2 = 5;
        int i3 = 2;
        int i4 = 8;
        this.binProps = new BinaryProperty[]{new BinaryProperty(1, 256), new BinaryProperty(1, 128), new BinaryProperty(i2) { // from class: android.icu.impl.UCharacterProperty.1
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                return UBiDiProps.INSTANCE.isBidiControl(c);
            }
        }, new BinaryProperty(i2) { // from class: android.icu.impl.UCharacterProperty.2
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                return UBiDiProps.INSTANCE.isMirrored(c);
            }
        }, new BinaryProperty(1, 2), new BinaryProperty(1, ArabicShaping.TASHKEEL_RESIZE), new BinaryProperty(1, 1048576), new BinaryProperty(1, 1024), new BinaryProperty(1, 2048), new BinaryProperty(i4) { // from class: android.icu.impl.UCharacterProperty.3
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                Normalizer2Impl impl = Norm2AllModes.getNFCInstance().impl;
                return impl.isCompNo(impl.getNorm16(c));
            }
        }, new BinaryProperty(1, 67108864), new BinaryProperty(1, 8192), new BinaryProperty(1, 16384), new BinaryProperty(1, 64), new BinaryProperty(1, 4), new BinaryProperty(1, 33554432), new BinaryProperty(1, 16777216), new BinaryProperty(1, 512), new BinaryProperty(1, 32768), new BinaryProperty(1, 65536), new BinaryProperty(i2) { // from class: android.icu.impl.UCharacterProperty.4
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                return UBiDiProps.INSTANCE.isJoinControl(c);
            }
        }, new BinaryProperty(1, ArabicShaping.SEEN_TWOCELL_NEAR), new CaseBinaryProperty(22), new BinaryProperty(1, 32), new BinaryProperty(1, 4096), new BinaryProperty(1, 8), new BinaryProperty(1, Normalizer.INPUT_IS_FCD), new CaseBinaryProperty(27), new BinaryProperty(1, 16), new BinaryProperty(1, ArabicShaping.TASHKEEL_BEGIN), new CaseBinaryProperty(30), new BinaryProperty(1, 1), new BinaryProperty(1, SCRIPT_X_WITH_INHERITED), new BinaryProperty(1, SCRIPT_X_WITH_COMMON), new CaseBinaryProperty(34), new BinaryProperty(1, 134217728), new BinaryProperty(1, 268435456), new NormInertBinaryProperty(8, 37), new NormInertBinaryProperty(9, 38), new NormInertBinaryProperty(8, 39), new NormInertBinaryProperty(9, 40), new BinaryProperty(11) { // from class: android.icu.impl.UCharacterProperty.5
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                return Norm2AllModes.getNFCInstance().impl.ensureCanonIterData().isCanonSegmentStarter(c);
            }
        }, new BinaryProperty(1, 536870912), new BinaryProperty(1, 1073741824), new BinaryProperty(6) { // from class: android.icu.impl.UCharacterProperty.6
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                return UCharacter.isUAlphabetic(c) || UCharacter.isDigit(c);
            }
        }, new BinaryProperty(i) { // from class: android.icu.impl.UCharacterProperty.7
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                return c <= 159 ? c == 9 || c == 32 : UCharacter.getType(c) == 12;
            }
        }, new BinaryProperty(i) { // from class: android.icu.impl.UCharacterProperty.8
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                return UCharacterProperty.isgraphPOSIX(c);
            }
        }, new BinaryProperty(i) { // from class: android.icu.impl.UCharacterProperty.9
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                return UCharacter.getType(c) == 12 || UCharacterProperty.isgraphPOSIX(c);
            }
        }, new BinaryProperty(i) { // from class: android.icu.impl.UCharacterProperty.10
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                return (c <= 102 && c >= 65 && (c <= 70 || c >= 97)) || (c >= UCharacterProperty.U_FW_A && c <= UCharacterProperty.U_FW_f && (c <= UCharacterProperty.U_FW_F || c >= UCharacterProperty.U_FW_a)) || UCharacter.getType(c) == 9;
            }
        }, new CaseBinaryProperty(49), new CaseBinaryProperty(50), new CaseBinaryProperty(51), new CaseBinaryProperty(52), new CaseBinaryProperty(53), new BinaryProperty(7) { // from class: android.icu.impl.UCharacterProperty.11
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                String nfd = Norm2AllModes.getNFCInstance().impl.getDecomposition(c);
                if (nfd != null) {
                    c = nfd.codePointAt(0);
                    if (Character.charCount(c) != nfd.length()) {
                        c = -1;
                    }
                } else if (c < 0) {
                    return false;
                }
                if (c >= 0) {
                    UCaseProps csp = UCaseProps.INSTANCE;
                    UCaseProps.dummyStringBuilder.setLength(0);
                    if (csp.toFullFolding(c, UCaseProps.dummyStringBuilder, 0) < 0) {
                        return false;
                    }
                    return true;
                }
                String folded = UCharacter.foldCase(nfd, true);
                return true ^ folded.equals(nfd);
            }
        }, new CaseBinaryProperty(55), new BinaryProperty(10) { // from class: android.icu.impl.UCharacterProperty.12
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                Normalizer2Impl kcf = Norm2AllModes.getNFKC_CFInstance().impl;
                String src = UTF16.valueOf(c);
                StringBuilder dest = new StringBuilder();
                Normalizer2Impl.ReorderingBuffer buffer = new Normalizer2Impl.ReorderingBuffer(kcf, dest, 5);
                kcf.compose(src, 0, src.length(), false, true, buffer);
                return !Normalizer2Impl.UTF16Plus.equal(dest, src);
            }
        }, new EmojiBinaryProperty(57), new EmojiBinaryProperty(58), new EmojiBinaryProperty(59), new EmojiBinaryProperty(60), new EmojiBinaryProperty(61), new BinaryProperty(i3) { // from class: android.icu.impl.UCharacterProperty.13
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                return 127462 <= c && c <= 127487;
            }
        }, new BinaryProperty(1, Integer.MIN_VALUE), new EmojiBinaryProperty(64), new EmojiBinaryProperty(65), new EmojiBinaryProperty(66), new EmojiBinaryProperty(67), new EmojiBinaryProperty(68), new EmojiBinaryProperty(69), new EmojiBinaryProperty(70), new EmojiBinaryProperty(71), new BinaryProperty(16) { // from class: android.icu.impl.UCharacterProperty.14
            @Override // android.icu.impl.UCharacterProperty.BinaryProperty
            boolean contains(int c) {
                return 12286 <= c && c <= 12287;
            }
        }, new MathCompatBinaryProperty(73), new MathCompatBinaryProperty(74)};
        this.intProps = new IntProperty[]{new BiDiIntProperty() { // from class: android.icu.impl.UCharacterProperty.15
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                return UBiDiProps.INSTANCE.getClass(c);
            }
        }, new IntProperty(0, BLOCK_MASK_, 8), new CombiningClassIntProperty(i4) { // from class: android.icu.impl.UCharacterProperty.16
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                return Normalizer2.getNFDInstance().getCombiningClass(c);
            }
        }, new IntProperty(2, 31, 0), new IntProperty(0, 917504, 17), new IntProperty(i) { // from class: android.icu.impl.UCharacterProperty.17
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                return UCharacterProperty.this.getType(c);
            }

            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getMaxValue(int which) {
                return 29;
            }
        }, new BiDiIntProperty() { // from class: android.icu.impl.UCharacterProperty.18
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                return UBiDiProps.INSTANCE.getJoiningGroup(c);
            }
        }, new BiDiIntProperty() { // from class: android.icu.impl.UCharacterProperty.19
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                return UBiDiProps.INSTANCE.getJoiningType(c);
            }
        }, new IntProperty(2, LB_MASK, 20), new IntProperty(i) { // from class: android.icu.impl.UCharacterProperty.20
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                return UCharacterProperty.ntvGetType(UCharacterProperty.getNumericTypeValue(UCharacterProperty.this.getProperty(c)));
            }

            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getMaxValue(int which) {
                return 3;
            }
        }, new IntProperty(i3) { // from class: android.icu.impl.UCharacterProperty.21
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                return UScript.getScript(c);
            }

            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getMaxValue(int which) {
                int scriptX = UCharacterProperty.this.getMaxValues(0) & UCharacterProperty.SCRIPT_X_MASK;
                return UCharacterProperty.mergeScriptCodeOrIndex(scriptX);
            }
        }, new IntProperty(i3) { // from class: android.icu.impl.UCharacterProperty.22
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                int gcb = (UCharacterProperty.this.getAdditional(c, 2) & UCharacterProperty.GCB_MASK) >>> 5;
                if (gcb < UCharacterProperty.gcbToHst.length) {
                    return UCharacterProperty.gcbToHst[gcb];
                }
                return 0;
            }

            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getMaxValue(int which) {
                return 5;
            }
        }, new NormQuickCheckIntProperty(8, UProperty.NFD_QUICK_CHECK, 1), new NormQuickCheckIntProperty(9, UProperty.NFKD_QUICK_CHECK, 1), new NormQuickCheckIntProperty(8, UProperty.NFC_QUICK_CHECK, 2), new NormQuickCheckIntProperty(9, UProperty.NFKC_QUICK_CHECK, 2), new CombiningClassIntProperty(i4) { // from class: android.icu.impl.UCharacterProperty.23
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                return Norm2AllModes.getNFCInstance().impl.getFCD16(c) >> 8;
            }
        }, new CombiningClassIntProperty(i4) { // from class: android.icu.impl.UCharacterProperty.24
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                return Norm2AllModes.getNFCInstance().impl.getFCD16(c) & 255;
            }
        }, new IntProperty(2, GCB_MASK, 5), new IntProperty(2, SB_MASK, 15), new IntProperty(2, WB_MASK, 10), new BiDiIntProperty() { // from class: android.icu.impl.UCharacterProperty.25
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                return UBiDiProps.INSTANCE.getPairedBracketType(c);
            }
        }, new IntProperty(12) { // from class: android.icu.impl.UCharacterProperty.26
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                CodePointTrie trie = LayoutProps.INSTANCE.inpcTrie;
                if (trie != null) {
                    return trie.get(c);
                }
                return 0;
            }

            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getMaxValue(int which) {
                return LayoutProps.INSTANCE.maxInpcValue;
            }
        }, new IntProperty(13) { // from class: android.icu.impl.UCharacterProperty.27
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                CodePointTrie trie = LayoutProps.INSTANCE.inscTrie;
                if (trie != null) {
                    return trie.get(c);
                }
                return 0;
            }

            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getMaxValue(int which) {
                return LayoutProps.INSTANCE.maxInscValue;
            }
        }, new IntProperty(14) { // from class: android.icu.impl.UCharacterProperty.28
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                CodePointTrie trie = LayoutProps.INSTANCE.voTrie;
                if (trie != null) {
                    return trie.get(c);
                }
                return 0;
            }

            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getMaxValue(int which) {
                return LayoutProps.INSTANCE.maxVoValue;
            }
        }, new IntProperty(i3) { // from class: android.icu.impl.UCharacterProperty.29
            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getValue(int c) {
                int value = UCharacterProperty.this.getAdditional(c, 2) >>> 26;
                return (value >= 60 ? UCharacter.IdentifierStatus.ALLOWED : UCharacter.IdentifierStatus.RESTRICTED).ordinal();
            }

            @Override // android.icu.impl.UCharacterProperty.IntProperty
            int getMaxValue(int which) {
                return UCharacter.IdentifierStatus.ALLOWED.ordinal();
            }
        }};
        if (this.binProps.length != 75) {
            throw new ICUException("binProps.length!=UProperty.BINARY_LIMIT");
        }
        if (this.intProps.length != 26) {
            throw new ICUException("intProps.length!=(UProperty.INT_LIMIT-UProperty.INT_START)");
        }
        ByteBuffer bytes = ICUBinary.getRequiredData(DATA_FILE_NAME_);
        this.m_unicodeVersion_ = ICUBinary.readHeaderAndDataVersion(bytes, DATA_FORMAT, new IsAcceptable());
        int propertyOffset = bytes.getInt();
        bytes.getInt();
        bytes.getInt();
        int additionalOffset = bytes.getInt();
        int additionalVectorsOffset = bytes.getInt();
        this.m_additionalColumnsCount_ = bytes.getInt();
        int scriptExtensionsOffset = bytes.getInt();
        int reservedOffset7 = bytes.getInt();
        bytes.getInt();
        bytes.getInt();
        this.m_maxBlockScriptValue_ = bytes.getInt();
        this.m_maxJTGValue_ = bytes.getInt();
        ICUBinary.skipBytes(bytes, 16);
        this.m_trie_ = Trie2_16.createFromSerialized(bytes);
        int expectedTrieLength = (propertyOffset - 16) * 4;
        int trieLength = this.m_trie_.getSerializedLength();
        if (trieLength > expectedTrieLength) {
            throw new IOException("uprops.icu: not enough bytes for main trie");
        }
        ICUBinary.skipBytes(bytes, expectedTrieLength - trieLength);
        ICUBinary.skipBytes(bytes, (additionalOffset - propertyOffset) * 4);
        if (this.m_additionalColumnsCount_ > 0) {
            this.m_additionalTrie_ = Trie2_16.createFromSerialized(bytes);
            int expectedTrieLength2 = (additionalVectorsOffset - additionalOffset) * 4;
            int trieLength2 = this.m_additionalTrie_.getSerializedLength();
            if (trieLength2 > expectedTrieLength2) {
                throw new IOException("uprops.icu: not enough bytes for additional-properties trie");
            }
            ICUBinary.skipBytes(bytes, expectedTrieLength2 - trieLength2);
            int size = scriptExtensionsOffset - additionalVectorsOffset;
            this.m_additionalVectors_ = ICUBinary.getInts(bytes, size, 0);
        }
        int numChars = (reservedOffset7 - scriptExtensionsOffset) * 2;
        if (numChars > 0) {
            this.m_scriptExtensions_ = ICUBinary.getChars(bytes, numChars, 0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static final class IsAcceptable implements ICUBinary.Authenticate {
        private IsAcceptable() {
        }

        @Override // android.icu.impl.ICUBinary.Authenticate
        public boolean isDataVersionAcceptable(byte[] version) {
            return version[0] == 8;
        }
    }

    public UnicodeSet addPropertyStarts(UnicodeSet set) {
        Iterator<Trie2.Range> trieIterator = this.m_trie_.iterator();
        while (trieIterator.hasNext()) {
            Trie2.Range range = trieIterator.next();
            if (range.leadSurrogate) {
                break;
            }
            set.add(range.startCodePoint);
        }
        set.add(9);
        set.add(10);
        set.add(14);
        set.add(28);
        set.add(32);
        set.add(133);
        set.add(134);
        set.add(127);
        set.add(HAIRSP);
        set.add(8208);
        set.add(INHSWAP);
        set.add(8304);
        set.add(ZWNBSP);
        set.add(65280);
        set.add(160);
        set.add(161);
        set.add(FIGURESP);
        set.add(8200);
        set.add(NNBSP);
        set.add(8240);
        set.add(12295);
        set.add(12296);
        set.add(19968);
        set.add(19969);
        set.add(20108);
        set.add(20109);
        set.add(19977);
        set.add(19978);
        set.add(22235);
        set.add(22236);
        set.add(20116);
        set.add(20117);
        set.add(20845);
        set.add(20846);
        set.add(19971);
        set.add(19972);
        set.add(20843);
        set.add(20844);
        set.add(20061);
        set.add(20062);
        set.add(97);
        set.add(123);
        set.add(65);
        set.add(91);
        set.add(U_FW_a);
        set.add(65371);
        set.add(U_FW_A);
        set.add(65339);
        set.add(103);
        set.add(71);
        set.add(65351);
        set.add(65319);
        set.add(WJ);
        set.add(65520);
        set.add(65532);
        set.add(917504);
        set.add(921600);
        set.add(CGJ);
        set.add(848);
        return set;
    }

    public void upropsvec_addPropertyStarts(UnicodeSet set) {
        if (this.m_additionalColumnsCount_ > 0) {
            Iterator<Trie2.Range> trieIterator = this.m_additionalTrie_.iterator();
            while (trieIterator.hasNext()) {
                Trie2.Range range = trieIterator.next();
                if (!range.leadSurrogate) {
                    set.add(range.startCodePoint);
                } else {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static UnicodeSet ulayout_addPropertyStarts(int src, UnicodeSet set) {
        return LayoutProps.INSTANCE.addPropertyStarts(src, set);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void mathCompat_addPropertyStarts(UnicodeSet set) {
        for (int i : ID_COMPAT_MATH_CONTINUE) {
            set.add(i);
        }
        for (int c : ID_COMPAT_MATH_START) {
            set.add(c);
            set.add(c + 1);
        }
    }

    public boolean hasIDType(int c, int typeIndex) {
        if (typeIndex < 0 || typeIndex >= idTypeToEncoded.length) {
            return false;
        }
        int encodedType = idTypeToEncoded[typeIndex];
        int value = getAdditional(c, 2) >>> 26;
        return (encodedType & 128) != 0 ? value < 48 && (value & encodedType) != 0 : value == encodedType;
    }

    public boolean hasIDType(int c, UCharacter.IdentifierType type) {
        return hasIDType(c, type.ordinal());
    }

    private static void maybeAddType(int value, int bit, UCharacter.IdentifierType t, EnumSet<UCharacter.IdentifierType> types) {
        if ((value & bit) != 0) {
            types.add(t);
        }
    }

    public int getIDTypes(int c, EnumSet<UCharacter.IdentifierType> types) {
        UCharacter.IdentifierType t;
        types.clear();
        int value = getAdditional(c, 2) >>> 26;
        if ((value & 48) == 48 || value == 0) {
            switch (value) {
                case 0:
                    t = UCharacter.IdentifierType.NOT_CHARACTER;
                    break;
                case 48:
                    t = UCharacter.IdentifierType.DEPRECATED;
                    break;
                case 49:
                    t = UCharacter.IdentifierType.DEFAULT_IGNORABLE;
                    break;
                case 50:
                    t = UCharacter.IdentifierType.NOT_NFKC;
                    break;
                case 62:
                    t = UCharacter.IdentifierType.INCLUSION;
                    break;
                case 63:
                    t = UCharacter.IdentifierType.RECOMMENDED;
                    break;
                default:
                    throw new IllegalStateException(String.format("unknown IdentifierType data value 0x%02x", Integer.valueOf(value)));
            }
            types.add(t);
            return 1;
        }
        maybeAddType(value, 1, UCharacter.IdentifierType.NOT_XID, types);
        maybeAddType(value, 32, UCharacter.IdentifierType.EXCLUSION, types);
        maybeAddType(value, 2, UCharacter.IdentifierType.OBSOLETE, types);
        maybeAddType(value, 4, UCharacter.IdentifierType.TECHNICAL, types);
        maybeAddType(value, 8, UCharacter.IdentifierType.UNCOMMON_USE, types);
        maybeAddType(value, 16, UCharacter.IdentifierType.LIMITED_USE, types);
        return types.size();
    }
}
