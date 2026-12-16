package android.icu.impl;

import android.icu.text.StringPrep;
import android.icu.text.StringPrepParseException;
import android.icu.text.UCharacterIterator;
import android.icu.util.ULocale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class IDNA2003 {
    private static final int CAPITAL_A = 65;
    private static final int CAPITAL_Z = 90;
    private static final int FULL_STOP = 46;
    private static final int HYPHEN = 45;
    private static final int LOWER_CASE_DELTA = 32;
    private static final int MAX_DOMAIN_NAME_LENGTH = 255;
    private static final int MAX_LABEL_LENGTH = 63;
    private static char[] ACE_PREFIX = {ULocale.PRIVATE_USE_EXTENSION, 'n', '-', '-'};
    private static final StringPrep namePrep = StringPrep.getInstance(0);

    private static boolean startsWithPrefix(StringBuffer src) {
        if (src.length() < ACE_PREFIX.length) {
            return false;
        }
        for (int i = 0; i < ACE_PREFIX.length; i++) {
            if (toASCIILower(src.charAt(i)) != ACE_PREFIX[i]) {
                return false;
            }
        }
        return true;
    }

    private static char toASCIILower(char ch) {
        if ('A' <= ch && ch <= 'Z') {
            return (char) (ch + ' ');
        }
        return ch;
    }

    private static StringBuffer toASCIILower(CharSequence src) {
        StringBuffer dest = new StringBuffer();
        for (int i = 0; i < src.length(); i++) {
            dest.append(toASCIILower(src.charAt(i)));
        }
        return dest;
    }

    private static int compareCaseInsensitiveASCII(StringBuffer s1, StringBuffer s2) {
        int rc;
        for (int i = 0; i != s1.length(); i++) {
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);
            if (c1 != c2 && (rc = toASCIILower(c1) - toASCIILower(c2)) != 0) {
                return rc;
            }
        }
        return 0;
    }

    private static int getSeparatorIndex(char[] src, int start, int limit) {
        while (start < limit) {
            if (!isLabelSeparator(src[start])) {
                start++;
            } else {
                return start;
            }
        }
        return start;
    }

    private static boolean isLDHChar(int ch) {
        if (ch > 122) {
            return false;
        }
        if (ch == 45) {
            return true;
        }
        if (48 <= ch && ch <= 57) {
            return true;
        }
        if (65 <= ch && ch <= 90) {
            return true;
        }
        if (97 > ch || ch > 122) {
            return false;
        }
        return true;
    }

    private static boolean isLabelSeparator(int ch) {
        switch (ch) {
            case 46:
            case 12290:
            case 65294:
            case 65377:
                return true;
            default:
                return false;
        }
    }

    public static StringBuffer convertToASCII(UCharacterIterator src, int options) throws StringPrepParseException {
        StringBuffer processOut;
        boolean srcIsASCII = true;
        boolean srcIsLDH = true;
        boolean useSTD3ASCIIRules = (options & 2) != 0;
        while (true) {
            int ch = src.next();
            if (ch == -1) {
                break;
            }
            if (ch > 127) {
                srcIsASCII = false;
                break;
            }
        }
        int failPos = -1;
        src.setToStart();
        if (!srcIsASCII) {
            processOut = namePrep.prepare(src, options);
        } else {
            processOut = new StringBuffer(src.getText());
        }
        int poLen = processOut.length();
        if (poLen == 0) {
            throw new StringPrepParseException("Found zero length label after NamePrep.", 10);
        }
        StringBuffer dest = new StringBuffer();
        boolean srcIsASCII2 = true;
        for (int j = 0; j < poLen; j++) {
            int ch2 = processOut.charAt(j);
            if (ch2 > 127) {
                srcIsASCII2 = false;
            } else if (!isLDHChar(ch2)) {
                srcIsLDH = false;
                failPos = j;
            }
        }
        if (useSTD3ASCIIRules && (!srcIsLDH || processOut.charAt(0) == '-' || processOut.charAt(processOut.length() - 1) == '-')) {
            if (srcIsLDH) {
                if (processOut.charAt(0) == '-') {
                    throw new StringPrepParseException("The input does not conform to the STD 3 ASCII rules", 5, processOut.toString(), 0);
                }
                throw new StringPrepParseException("The input does not conform to the STD 3 ASCII rules", 5, processOut.toString(), poLen > 0 ? poLen - 1 : poLen);
            }
            throw new StringPrepParseException("The input does not conform to the STD 3 ASCII rules", 5, processOut.toString(), failPos > 0 ? failPos - 1 : failPos);
        }
        if (srcIsASCII2) {
            dest = processOut;
        } else if (!startsWithPrefix(processOut)) {
            boolean[] caseFlags = new boolean[poLen];
            StringBuilder punyout = Punycode.encode(processOut, caseFlags);
            StringBuffer lowerOut = toASCIILower(punyout);
            dest.append(ACE_PREFIX, 0, ACE_PREFIX.length);
            dest.append(lowerOut);
        } else {
            throw new StringPrepParseException("The input does not start with the ACE Prefix.", 6, processOut.toString(), 0);
        }
        if (dest.length() > 63) {
            throw new StringPrepParseException("The labels in the input are too long. Length > 63.", 8, dest.toString(), 0);
        }
        return dest;
    }

    public static StringBuffer convertIDNToASCII(String src, int options) throws StringPrepParseException {
        char[] srcArr = src.toCharArray();
        StringBuffer result = new StringBuffer();
        int sepIndex = 0;
        int oldSepIndex = 0;
        while (true) {
            int sepIndex2 = getSeparatorIndex(srcArr, sepIndex, srcArr.length);
            String label = new String(srcArr, oldSepIndex, sepIndex2 - oldSepIndex);
            if (label.length() != 0 || sepIndex2 != srcArr.length) {
                UCharacterIterator iter = UCharacterIterator.getInstance(label);
                result.append(convertToASCII(iter, options));
            }
            if (sepIndex2 == srcArr.length) {
                break;
            }
            sepIndex = sepIndex2 + 1;
            oldSepIndex = sepIndex;
            result.append('.');
        }
        if (result.length() > 255) {
            throw new StringPrepParseException("The output exceed the max allowed length.", 11);
        }
        return result;
    }

    public static StringBuffer convertToUnicode(UCharacterIterator src, int options) throws StringPrepParseException {
        StringBuffer processOut;
        StringBuffer decodeOut;
        boolean srcIsASCII = true;
        int saveIndex = src.getIndex();
        while (true) {
            int ch = src.next();
            if (ch == -1) {
                break;
            }
            if (ch > 127) {
                srcIsASCII = false;
            }
        }
        if (!srcIsASCII) {
            try {
                src.setIndex(saveIndex);
                processOut = namePrep.prepare(src, options);
            } catch (StringPrepParseException e) {
                return new StringBuffer(src.getText());
            }
        } else {
            processOut = new StringBuffer(src.getText());
        }
        if (startsWithPrefix(processOut)) {
            String temp = processOut.substring(ACE_PREFIX.length, processOut.length());
            try {
                decodeOut = new StringBuffer(Punycode.decode(temp, null));
            } catch (StringPrepParseException e2) {
                decodeOut = null;
            }
            if (decodeOut != null) {
                StringBuffer toASCIIOut = convertToASCII(UCharacterIterator.getInstance(decodeOut), options);
                if (compareCaseInsensitiveASCII(processOut, toASCIIOut) != 0) {
                    decodeOut = null;
                }
            }
            if (decodeOut != null) {
                return decodeOut;
            }
        }
        return new StringBuffer(src.getText());
    }

    public static StringBuffer convertIDNToUnicode(String src, int options) throws StringPrepParseException {
        char[] srcArr = src.toCharArray();
        StringBuffer result = new StringBuffer();
        int sepIndex = 0;
        int oldSepIndex = 0;
        while (true) {
            int sepIndex2 = getSeparatorIndex(srcArr, sepIndex, srcArr.length);
            String label = new String(srcArr, oldSepIndex, sepIndex2 - oldSepIndex);
            if (label.length() == 0 && sepIndex2 != srcArr.length) {
                throw new StringPrepParseException("Found zero length label after NamePrep.", 10);
            }
            UCharacterIterator iter = UCharacterIterator.getInstance(label);
            result.append(convertToUnicode(iter, options));
            if (sepIndex2 != srcArr.length) {
                result.append(srcArr[sepIndex2]);
                sepIndex = sepIndex2 + 1;
                oldSepIndex = sepIndex;
            } else {
                if (result.length() > 255) {
                    throw new StringPrepParseException("The output exceed the max allowed length.", 11);
                }
                return result;
            }
        }
    }

    public static int compare(String s1, String s2, int options) throws StringPrepParseException {
        StringBuffer s1Out = convertIDNToASCII(s1, options);
        StringBuffer s2Out = convertIDNToASCII(s2, options);
        return compareCaseInsensitiveASCII(s1Out, s2Out);
    }
}
