package android.icu.impl;

import android.icu.impl.ICUBinary;
import android.icu.impl.locale.LanguageTag;
import android.icu.impl.number.Padder;
import android.icu.lang.UCharacterEnums;
import android.icu.text.RuleBasedBreakIterator;
import android.icu.util.CodePointTrie;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class RBBIDataWrapper {
    public static final int ACCEPTING = 0;
    public static final int ACCEPTING_UNCONDITIONAL = 1;
    public static final int DATA_FORMAT = 1114794784;
    public static final int DH_CATCOUNT = 3;
    public static final int DH_FORMATVERSION = 1;
    public static final int DH_FTABLE = 4;
    public static final int DH_FTABLELEN = 5;
    public static final int DH_LENGTH = 2;
    public static final int DH_MAGIC = 0;
    public static final int DH_RTABLE = 6;
    public static final int DH_RTABLELEN = 7;
    public static final int DH_RULESOURCE = 10;
    public static final int DH_RULESOURCELEN = 11;
    public static final int DH_SIZE = 20;
    public static final int DH_STATUSTABLE = 12;
    public static final int DH_STATUSTABLELEN = 13;
    public static final int DH_TRIE = 8;
    public static final int DH_TRIELEN = 9;
    public static final int FORMAT_VERSION = 100663296;
    private static final IsAcceptable IS_ACCEPTABLE = new IsAcceptable();
    public static final int LOOKAHEAD = 1;
    public static final int NEXTSTATES = 3;
    public static final int RBBI_8BITS_ROWS = 4;
    public static final int RBBI_BOF_REQUIRED = 2;
    public static final int RBBI_LOOKAHEAD_HARD_BREAK = 1;
    public static final int TAGSIDX = 2;
    public RBBIStateTable fFTable;
    public RBBIDataHeader fHeader;
    public RBBIStateTable fRTable;
    public String fRuleSource;
    public int[] fStatusTable;
    public CodePointTrie fTrie;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class RBBIDataHeader {
        public int fCatCount;
        int fFTable;
        int fFTableLen;
        int fLength;
        int fRTable;
        int fRTableLen;
        int fRuleSource;
        int fRuleSourceLen;
        int fStatusTable;
        int fStatusTableLen;
        int fTrie;
        int fTrieLen;
        int fMagic = 0;
        byte[] fFormatVersion = new byte[4];
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class RBBIStateTable {
        public static int fHeaderSize = 20;
        public int fDictCategoriesStart;
        public int fFlags;
        public int fLookAheadResultsSize;
        public int fNumStates;
        public int fRowLen;
        public char[] fTable;

        static RBBIStateTable get(ByteBuffer bytes, int length) throws IOException {
            if (length == 0) {
                return null;
            }
            if (length < fHeaderSize) {
                throw new IOException("Invalid RBBI state table length.");
            }
            RBBIStateTable This = new RBBIStateTable();
            This.fNumStates = bytes.getInt();
            This.fRowLen = bytes.getInt();
            This.fDictCategoriesStart = bytes.getInt();
            This.fLookAheadResultsSize = bytes.getInt();
            This.fFlags = bytes.getInt();
            int lengthOfTable = length - fHeaderSize;
            boolean use8Bits = (This.fFlags & 4) == 4;
            if (use8Bits) {
                This.fTable = new char[lengthOfTable];
                for (int i = 0; i < lengthOfTable; i++) {
                    byte b = bytes.get();
                    This.fTable[i] = (char) (b & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED);
                }
                int i2 = lengthOfTable & 1;
                ICUBinary.skipBytes(bytes, i2);
            } else {
                This.fTable = ICUBinary.getChars(bytes, lengthOfTable / 2, lengthOfTable & 1);
            }
            return This;
        }

        public int put(DataOutputStream bytes) throws IOException {
            bytes.writeInt(this.fNumStates);
            bytes.writeInt(this.fRowLen);
            bytes.writeInt(this.fDictCategoriesStart);
            bytes.writeInt(this.fLookAheadResultsSize);
            bytes.writeInt(this.fFlags);
            if ((this.fFlags & 4) == 4) {
                int tableLen = this.fRowLen * this.fNumStates;
                for (int i = 0; i < tableLen; i++) {
                    byte b = (byte) (this.fTable[i] & 255);
                    bytes.writeByte(b);
                }
            } else {
                int tableLen2 = (this.fRowLen * this.fNumStates) / 2;
                for (int i2 = 0; i2 < tableLen2; i2++) {
                    bytes.writeChar(this.fTable[i2]);
                }
            }
            int tableLen3 = fHeaderSize;
            int bytesWritten = tableLen3 + (this.fRowLen * this.fNumStates);
            while (bytesWritten % 8 != 0) {
                bytes.writeByte(0);
                bytesWritten++;
            }
            return bytesWritten;
        }

        public boolean equals(Object other) {
            if (other == this) {
                return true;
            }
            if (!(other instanceof RBBIStateTable)) {
                return false;
            }
            RBBIStateTable otherST = (RBBIStateTable) other;
            if (this.fNumStates == otherST.fNumStates && this.fRowLen == otherST.fRowLen && this.fDictCategoriesStart == otherST.fDictCategoriesStart && this.fLookAheadResultsSize == otherST.fLookAheadResultsSize && this.fFlags == otherST.fFlags) {
                return Arrays.equals(this.fTable, otherST.fTable);
            }
            return false;
        }
    }

    public static boolean equals(RBBIStateTable left, RBBIStateTable right) {
        if (left == right) {
            return true;
        }
        if (left == null || right == null) {
            return false;
        }
        return left.equals(right);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static final class IsAcceptable implements ICUBinary.Authenticate {
        private IsAcceptable() {
        }

        @Override // android.icu.impl.ICUBinary.Authenticate
        public boolean isDataVersionAcceptable(byte[] version) {
            int intVersion = (version[0] << UCharacterEnums.ECharacterCategory.MATH_SYMBOL) + (version[1] << 16) + (version[2] << 8) + version[3];
            return intVersion == 100663296;
        }
    }

    public int getRowIndex(int state) {
        return (this.fHeader.fCatCount + 3) * state;
    }

    RBBIDataWrapper() {
    }

    public static RBBIDataWrapper get(ByteBuffer bytes) throws IOException {
        RBBIDataWrapper This = new RBBIDataWrapper();
        ICUBinary.readHeader(bytes, DATA_FORMAT, IS_ACCEPTABLE);
        This.fHeader = new RBBIDataHeader();
        This.fHeader.fMagic = bytes.getInt();
        This.fHeader.fFormatVersion[0] = bytes.get();
        This.fHeader.fFormatVersion[1] = bytes.get();
        This.fHeader.fFormatVersion[2] = bytes.get();
        This.fHeader.fFormatVersion[3] = bytes.get();
        This.fHeader.fLength = bytes.getInt();
        This.fHeader.fCatCount = bytes.getInt();
        This.fHeader.fFTable = bytes.getInt();
        This.fHeader.fFTableLen = bytes.getInt();
        This.fHeader.fRTable = bytes.getInt();
        This.fHeader.fRTableLen = bytes.getInt();
        This.fHeader.fTrie = bytes.getInt();
        This.fHeader.fTrieLen = bytes.getInt();
        This.fHeader.fRuleSource = bytes.getInt();
        This.fHeader.fRuleSourceLen = bytes.getInt();
        This.fHeader.fStatusTable = bytes.getInt();
        This.fHeader.fStatusTableLen = bytes.getInt();
        ICUBinary.skipBytes(bytes, 24);
        if (This.fHeader.fMagic != 45472 || !IS_ACCEPTABLE.isDataVersionAcceptable(This.fHeader.fFormatVersion)) {
            throw new IOException("Break Iterator Rule Data Magic Number Incorrect, or unsupported data version.");
        }
        if (This.fHeader.fFTable >= 80 && This.fHeader.fFTable <= This.fHeader.fLength) {
            ICUBinary.skipBytes(bytes, This.fHeader.fFTable - 80);
            int pos = This.fHeader.fFTable;
            This.fFTable = RBBIStateTable.get(bytes, This.fHeader.fFTableLen);
            ICUBinary.skipBytes(bytes, This.fHeader.fRTable - (pos + This.fHeader.fFTableLen));
            int pos2 = This.fHeader.fRTable;
            This.fRTable = RBBIStateTable.get(bytes, This.fHeader.fRTableLen);
            ICUBinary.skipBytes(bytes, This.fHeader.fTrie - (pos2 + This.fHeader.fRTableLen));
            int pos3 = This.fHeader.fTrie;
            bytes.mark();
            This.fTrie = CodePointTrie.fromBinary(CodePointTrie.Type.FAST, null, bytes);
            bytes.reset();
            if (pos3 > This.fHeader.fStatusTable) {
                throw new IOException("Break iterator Rule data corrupt");
            }
            ICUBinary.skipBytes(bytes, This.fHeader.fStatusTable - pos3);
            int pos4 = This.fHeader.fStatusTable;
            This.fStatusTable = ICUBinary.getInts(bytes, This.fHeader.fStatusTableLen / 4, 3 & This.fHeader.fStatusTableLen);
            int pos5 = pos4 + This.fHeader.fStatusTableLen;
            if (pos5 > This.fHeader.fRuleSource) {
                throw new IOException("Break iterator Rule data corrupt");
            }
            ICUBinary.skipBytes(bytes, This.fHeader.fRuleSource - pos5);
            int pos6 = This.fHeader.fRuleSource;
            This.fRuleSource = new String(ICUBinary.getBytes(bytes, This.fHeader.fRuleSourceLen, 0), StandardCharsets.UTF_8);
            if (RuleBasedBreakIterator.fDebugEnv != null && RuleBasedBreakIterator.fDebugEnv.indexOf("data") >= 0) {
                This.dump(System.out);
            }
            return This;
        }
        throw new IOException("Break iterator Rule data corrupt");
    }

    public void dump(PrintStream out) {
        if (this.fFTable == null) {
            throw new NullPointerException();
        }
        out.println("RBBI Data Wrapper dump ...");
        out.println();
        out.println("Forward State Table");
        dumpTable(out, this.fFTable);
        out.println("Reverse State Table");
        dumpTable(out, this.fRTable);
        dumpCharCategories(out);
        out.println("Source Rules: " + this.fRuleSource);
    }

    public static String intToString(int n, int width) {
        StringBuilder dest = new StringBuilder(width);
        dest.append(n);
        while (dest.length() < width) {
            dest.insert(0, ' ');
        }
        return dest.toString();
    }

    public static String charToString(char n, int width) {
        StringBuilder dest = new StringBuilder(width);
        dest.append(n);
        while (dest.length() < width) {
            dest.insert(0, ' ');
        }
        return dest.toString();
    }

    public static String intToHexString(int n, int width) {
        StringBuilder dest = new StringBuilder(width);
        dest.append(Integer.toHexString(n));
        while (dest.length() < width) {
            dest.insert(0, ' ');
        }
        return dest.toString();
    }

    private void dumpTable(PrintStream out, RBBIStateTable table) {
        if (table == null || table.fTable.length == 0) {
            out.println("  -- null -- ");
            return;
        }
        StringBuilder header = new StringBuilder(" Row  Acc Look  Tag");
        for (char n = 0; n < this.fHeader.fCatCount; n = (char) (n + 1)) {
            header.append(intToString(n, 5));
        }
        out.println(header.toString());
        for (char n2 = 0; n2 < header.length(); n2 = (char) (n2 + 1)) {
            out.print(LanguageTag.SEP);
        }
        out.println();
        for (char state = 0; state < table.fNumStates; state = (char) (state + 1)) {
            dumpRow(out, table, state);
        }
        out.println();
    }

    private void dumpRow(PrintStream out, RBBIStateTable table, char state) {
        StringBuilder dest = new StringBuilder((this.fHeader.fCatCount * 5) + 20);
        dest.append(intToString(state, 4));
        int row = getRowIndex(state);
        if (table.fTable[row + 0] != 0) {
            dest.append(intToString(table.fTable[row + 0], 5));
        } else {
            dest.append("     ");
        }
        if (table.fTable[row + 1] != 0) {
            dest.append(intToString(table.fTable[row + 1], 5));
        } else {
            dest.append("     ");
        }
        dest.append(intToString(table.fTable[row + 2], 5));
        for (int col = 0; col < this.fHeader.fCatCount; col++) {
            dest.append(intToString(table.fTable[row + 3 + col], 5));
        }
        out.println(dest);
    }

    private void dumpCharCategories(PrintStream out) {
        int n = this.fHeader.fCatCount;
        String[] catStrings = new String[n + 1];
        int rangeStart = 0;
        int rangeEnd = 0;
        int lastCat = -1;
        int[] lastNewline = new int[n + 1];
        for (int category = 0; category <= this.fHeader.fCatCount; category++) {
            catStrings[category] = "";
        }
        out.println("\nCharacter Categories");
        out.println("--------------------");
        for (int char32 = 0; char32 <= 1114111; char32++) {
            int category2 = this.fTrie.get(char32);
            if (category2 < 0 || category2 > this.fHeader.fCatCount) {
                out.println("Error, bad category " + Integer.toHexString(category2) + " for char " + Integer.toHexString(char32));
                break;
            }
            if (category2 == lastCat) {
                rangeEnd = char32;
            } else {
                if (lastCat >= 0) {
                    if (catStrings[lastCat].length() > lastNewline[lastCat] + 70) {
                        lastNewline[lastCat] = catStrings[lastCat].length() + 10;
                        catStrings[lastCat] = catStrings[lastCat] + "\n       ";
                    }
                    catStrings[lastCat] = catStrings[lastCat] + Padder.FALLBACK_PADDING_STRING + Integer.toHexString(rangeStart);
                    if (rangeEnd != rangeStart) {
                        catStrings[lastCat] = catStrings[lastCat] + LanguageTag.SEP + Integer.toHexString(rangeEnd);
                    }
                }
                lastCat = category2;
                rangeEnd = char32;
                rangeStart = char32;
            }
        }
        catStrings[lastCat] = catStrings[lastCat] + Padder.FALLBACK_PADDING_STRING + Integer.toHexString(rangeStart);
        if (rangeEnd != rangeStart) {
            catStrings[lastCat] = catStrings[lastCat] + LanguageTag.SEP + Integer.toHexString(rangeEnd);
        }
        for (int category3 = 0; category3 <= this.fHeader.fCatCount; category3++) {
            out.println(intToString(category3, 5) + "  " + catStrings[category3]);
        }
        out.println();
    }
}
