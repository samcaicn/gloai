package android.icu.impl;

import android.icu.lang.UCharacterEnums;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class UCharacterUtility {
    private static final int NON_CHARACTER_MAX_3_1_ = 65007;
    private static final int NON_CHARACTER_MIN_3_1_ = 64976;
    private static final int NON_CHARACTER_SUFFIX_MIN_3_0_ = 65534;

    public static boolean isNonCharacter(int ch) {
        if ((ch & NON_CHARACTER_SUFFIX_MIN_3_0_) == NON_CHARACTER_SUFFIX_MIN_3_0_) {
            return true;
        }
        return ch >= NON_CHARACTER_MIN_3_1_ && ch <= NON_CHARACTER_MAX_3_1_;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int toInt(char msc, char lsc) {
        return (msc << 16) | lsc;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getNullTermByteSubString(StringBuffer str, byte[] array, int index) {
        byte b = 1;
        while (b != 0) {
            b = array[index];
            if (b != 0) {
                str.append((char) (b & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED));
            }
            index++;
        }
        return index;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int compareNullTermByteSubString(String str, byte[] array, int strindex, int aindex) {
        byte b = 1;
        int length = str.length();
        while (b != 0) {
            b = array[aindex];
            aindex++;
            if (b == 0) {
                break;
            }
            if (strindex == length || str.charAt(strindex) != ((char) (b & UCharacterEnums.ECharacterDirection.DIRECTIONALITY_UNDEFINED))) {
                return -1;
            }
            strindex++;
        }
        return strindex;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int skipNullTermByteSubString(byte[] array, int index, int skipcount) {
        for (int i = 0; i < skipcount; i++) {
            byte b = 1;
            while (b != 0) {
                b = array[index];
                index++;
            }
        }
        return index;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int skipByteSubString(byte[] array, int index, int length, byte skipend) {
        int result = 0;
        while (result < length) {
            byte b = array[index + result];
            if (b != skipend) {
                result++;
            } else {
                return result + 1;
            }
        }
        return result;
    }

    private UCharacterUtility() {
    }
}
