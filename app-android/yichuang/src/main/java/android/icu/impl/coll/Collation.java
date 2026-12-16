package android.icu.impl.coll;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class Collation {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int BEFORE_WEIGHT16 = 256;
    static final int BUILDER_DATA_TAG = 7;
    public static final int CASE_AND_QUATERNARY_MASK = 49344;
    static final int CASE_AND_TERTIARY_MASK = 65343;
    public static final int CASE_LEVEL = 3;
    static final int CASE_LEVEL_FLAG = 8;
    public static final int CASE_MASK = 49152;
    static final int COMMON_BYTE = 5;
    static final int COMMON_SECONDARY_CE = 83886080;
    public static final int COMMON_SEC_AND_TER_CE = 83887360;
    static final int COMMON_TERTIARY_CE = 1280;
    public static final int COMMON_WEIGHT16 = 1280;
    static final int CONTRACTION_TAG = 9;
    static final int CONTRACT_NEXT_CCC = 512;
    static final int CONTRACT_SINGLE_CP_NO_MATCH = 256;
    static final int CONTRACT_TRAILING_CCC = 1024;
    static final int DIGIT_TAG = 10;
    public static final int EQUAL = 0;
    static final int EXPANSION32_TAG = 5;
    static final int EXPANSION_TAG = 6;
    static final int FALLBACK_CE32 = 192;
    static final int FALLBACK_TAG = 0;
    static final int FFFD_CE32 = -195323;
    public static final long FFFD_PRIMARY = 4294770688L;
    static final long FIRST_TRAILING_PRIMARY = 4278321664L;
    static final long FIRST_UNASSIGNED_PRIMARY = 4261675520L;
    public static final int GREATER = 1;
    static final int HANGUL_NO_SPECIAL_JAMO = 256;
    static final int HANGUL_TAG = 12;
    public static final int IDENTICAL_LEVEL = 6;
    static final int IDENTICAL_LEVEL_FLAG = 64;
    static final int IMPLICIT_TAG = 15;
    static final int LATIN_EXPANSION_TAG = 4;
    static final int LEAD_ALL_FALLBACK = 256;
    static final int LEAD_ALL_UNASSIGNED = 0;
    static final int LEAD_MIXED = 512;
    static final int LEAD_SURROGATE_TAG = 13;
    static final int LEAD_TYPE_MASK = 768;
    public static final int LESS = -1;
    public static final int LEVEL_SEPARATOR_BYTE = 1;
    static final int LONG_PRIMARY_CE32_LOW_BYTE = 193;
    static final int LONG_PRIMARY_TAG = 1;
    static final int LONG_SECONDARY_TAG = 2;
    static final int MAX_EXPANSION_LENGTH = 31;
    static final int MAX_INDEX = 524287;
    public static final long MAX_PRIMARY = 4294901760L;
    static final int MAX_REGULAR_CE32 = -64251;
    public static final int MERGE_SEPARATOR_BYTE = 2;
    static final int MERGE_SEPARATOR_CE32 = 33555717;
    public static final long MERGE_SEPARATOR_PRIMARY = 33554432;
    public static final long NO_CE = 4311744768L;
    static final int NO_CE32 = 1;
    static final long NO_CE_PRIMARY = 1;
    static final int NO_CE_WEIGHT16 = 256;
    public static final int NO_LEVEL = 0;
    static final int NO_LEVEL_FLAG = 1;
    static final int OFFSET_TAG = 14;
    static final int ONLY_SEC_TER_MASK = -49345;
    public static final int ONLY_TERTIARY_MASK = 16191;
    static final int PREFIX_TAG = 8;
    public static final int PRIMARY_COMPRESSION_HIGH_BYTE = 255;
    public static final int PRIMARY_COMPRESSION_LOW_BYTE = 3;
    public static final int PRIMARY_LEVEL = 1;
    static final int PRIMARY_LEVEL_FLAG = 2;
    public static final int QUATERNARY_LEVEL = 5;
    static final int QUATERNARY_LEVEL_FLAG = 32;
    public static final int QUATERNARY_MASK = 192;
    static final int RESERVED_TAG_3 = 3;
    static final int SECONDARY_AND_CASE_MASK = -16384;
    public static final int SECONDARY_LEVEL = 2;
    static final int SECONDARY_LEVEL_FLAG = 4;
    static final int SECONDARY_MASK = -65536;
    public static final int SENTINEL_CP = -1;
    static final int SPECIAL_CE32_LOW_BYTE = 192;
    public static final int TERMINATOR_BYTE = 0;
    public static final int TERTIARY_LEVEL = 4;
    static final int TERTIARY_LEVEL_FLAG = 16;
    static final int TRAIL_WEIGHT_BYTE = 255;
    static final int U0000_TAG = 11;
    static final int UNASSIGNED_CE32 = -1;
    static final int UNASSIGNED_IMPLICIT_BYTE = 254;
    public static final int ZERO_LEVEL = 7;
    static final int ZERO_LEVEL_FLAG = 128;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isAssignedCE32(int ce32) {
        return (ce32 == 192 || ce32 == -1) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int makeLongPrimaryCE32(long p) {
        return (int) (193 | p);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long primaryFromLongPrimaryCE32(int ce32) {
        return ce32 & CollationRootElements.PRIMARY_SENTINEL;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long ceFromLongPrimaryCE32(int ce32) {
        return ((ce32 & (-256)) << 32) | 83887360;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int makeLongSecondaryCE32(int lower32) {
        return lower32 | 192 | 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long ceFromLongSecondaryCE32(int ce32) {
        return ce32 & CollationRootElements.PRIMARY_SENTINEL;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int makeCE32FromTagIndexAndLength(int tag, int index, int length) {
        return (index << 13) | (length << 8) | 192 | tag;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int makeCE32FromTagAndIndex(int tag, int index) {
        return (index << 13) | 192 | tag;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isSpecialCE32(int ce32) {
        return (ce32 & 255) >= 192;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int tagFromCE32(int ce32) {
        return ce32 & 15;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean hasCE32Tag(int ce32, int tag) {
        return isSpecialCE32(ce32) && tagFromCE32(ce32) == tag;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isLongPrimaryCE32(int ce32) {
        return hasCE32Tag(ce32, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isSimpleOrLongCE32(int ce32) {
        return !isSpecialCE32(ce32) || tagFromCE32(ce32) == 1 || tagFromCE32(ce32) == 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isSelfContainedCE32(int ce32) {
        return !isSpecialCE32(ce32) || tagFromCE32(ce32) == 1 || tagFromCE32(ce32) == 2 || tagFromCE32(ce32) == 4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isPrefixCE32(int ce32) {
        return hasCE32Tag(ce32, 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isContractionCE32(int ce32) {
        return hasCE32Tag(ce32, 9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean ce32HasContext(int ce32) {
        return isSpecialCE32(ce32) && (tagFromCE32(ce32) == 8 || tagFromCE32(ce32) == 9);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long latinCE0FromCE32(int ce32) {
        return (((-16777216) & ce32) << 32) | 83886080 | ((16711680 & ce32) >> 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long latinCE1FromCE32(int ce32) {
        return ((ce32 & 65280) << 16) | 1280;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int indexFromCE32(int ce32) {
        return ce32 >>> 13;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int lengthFromCE32(int ce32) {
        return (ce32 >> 8) & 31;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static char digitFromCE32(int ce32) {
        return (char) ((ce32 >> 8) & 15);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long ceFromSimpleCE32(int ce32) {
        return ((SECONDARY_MASK & ce32) << 32) | ((65280 & ce32) << 16) | ((ce32 & 255) << 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long ceFromCE32(int ce32) {
        int tertiary = ce32 & 255;
        if (tertiary < 192) {
            return ((SECONDARY_MASK & ce32) << 32) | ((65280 & ce32) << 16) | (tertiary << 8);
        }
        int ce322 = ce32 - tertiary;
        if ((tertiary & 15) == 1) {
            return (ce322 << 32) | 83887360;
        }
        return ce322 & 4294967295L;
    }

    public static long makeCE(long p) {
        return (p << 32) | 83887360;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long makeCE(long p, int s, int t, int q) {
        return (p << 32) | (s << 16) | t | (q << 6);
    }

    public static long incTwoBytePrimaryByOffset(long basePrimary, boolean isCompressible, int offset) {
        long primary;
        int offset2;
        if (isCompressible) {
            int offset3 = offset + ((((int) (basePrimary >> 16)) & 255) - 4);
            primary = ((offset3 % 251) + 4) << 16;
            offset2 = offset3 / 251;
        } else {
            int offset4 = offset + ((((int) (basePrimary >> 16)) & 255) - 2);
            primary = ((offset4 % 254) + 2) << 16;
            offset2 = offset4 / 254;
        }
        return ((4278190080L & basePrimary) + (offset2 << 24)) | primary;
    }

    public static long incThreeBytePrimaryByOffset(long basePrimary, boolean isCompressible, int offset) {
        long primary;
        int offset2;
        int offset3 = offset + ((((int) (basePrimary >> 8)) & 255) - 2);
        long primary2 = ((offset3 % 254) + 2) << 8;
        int offset4 = offset3 / 254;
        if (isCompressible) {
            primary = primary2 | (((r10 % 251) + 4) << 16);
            offset2 = (offset4 + ((((int) (basePrimary >> 16)) & 255) - 4)) / 251;
        } else {
            primary = primary2 | (((r10 % 254) + 2) << 16);
            offset2 = (offset4 + ((((int) (basePrimary >> 16)) & 255) - 2)) / 254;
        }
        return ((4278190080L & basePrimary) + (offset2 << 24)) | primary;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long decTwoBytePrimaryByOneStep(long basePrimary, boolean isCompressible, int step) {
        int byte2 = (((int) (basePrimary >> 16)) & 255) - step;
        if (isCompressible) {
            if (byte2 < 4) {
                byte2 += 251;
                basePrimary -= 16777216;
            }
        } else if (byte2 < 2) {
            byte2 += 254;
            basePrimary -= 16777216;
        }
        return (4278190080L & basePrimary) | (byte2 << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long decThreeBytePrimaryByOneStep(long basePrimary, boolean isCompressible, int step) {
        int byte3 = (((int) (basePrimary >> 8)) & 255) - step;
        if (byte3 >= 2) {
            return (MAX_PRIMARY & basePrimary) | (byte3 << 8);
        }
        int byte32 = byte3 + 254;
        int byte2 = (((int) (basePrimary >> 16)) & 255) - 1;
        if (isCompressible) {
            if (byte2 < 4) {
                byte2 = 254;
                basePrimary -= 16777216;
            }
        } else if (byte2 < 2) {
            byte2 = 255;
            basePrimary -= 16777216;
        }
        return (4278190080L & basePrimary) | (byte2 << 16) | (byte32 << 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long getThreeBytePrimaryForOffsetData(int c, long dataCE) {
        long p = dataCE >>> 32;
        int lower32 = (int) dataCE;
        int offset = (c - (lower32 >> 8)) * (lower32 & 127);
        boolean isCompressible = (lower32 & 128) != 0;
        return incThreeBytePrimaryByOffset(p, isCompressible, offset);
    }

    static long unassignedPrimaryFromCodePoint(int c) {
        int c2 = c + 1;
        long primary = ((c2 % 18) * 14) + 2;
        int c3 = c2 / 18;
        return 4261412864L | primary | (((c3 % 254) + 2) << 8) | ((((c3 / 254) % 251) + 4) << 16);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long unassignedCEFromCodePoint(int c) {
        return makeCE(unassignedPrimaryFromCodePoint(c));
    }
}
