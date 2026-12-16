package android.icu.message2;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
class StringUtils {
    private static final String RESERVED_ANNOTATION_SIGILS = "!%*+<>?~";

    StringUtils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isContentChar(int cp) {
        if (cp >= 1 && cp <= 8) {
            return true;
        }
        if (cp >= 11 && cp <= 12) {
            return true;
        }
        if (cp >= 14 && cp <= 31) {
            return true;
        }
        if (cp >= 33 && cp <= 45) {
            return true;
        }
        if (cp >= 47 && cp <= 63) {
            return true;
        }
        if (cp >= 65 && cp <= 91) {
            return true;
        }
        if (cp >= 93 && cp <= 122) {
            return true;
        }
        if (cp < 126 || cp > 55295) {
            return cp >= 57344 && cp <= 1114111;
        }
        return true;
    }

    static boolean isTextChar(int cp) {
        return isContentChar(cp) || isWhitespace(cp) || cp == 46 || cp == 64 || cp == 124;
    }

    static boolean isBackslash(int cp) {
        return cp == 92;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isWhitespace(int cp) {
        return cp == 32 || cp == 9 || cp == 13 || cp == 10 || cp == 12288;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isNameStart(int cp) {
        return isAlpha(cp) || cp == 95 || (cp >= 192 && cp <= 214) || ((cp >= 216 && cp <= 246) || ((cp >= 248 && cp <= 767) || ((cp >= 880 && cp <= 893) || ((cp >= 895 && cp <= 8191) || ((cp >= 8204 && cp <= 8205) || ((cp >= 8304 && cp <= 8591) || ((cp >= 11264 && cp <= 12271) || ((cp >= 12289 && cp <= 55295) || ((cp >= 63744 && cp <= 64975) || ((cp >= 65008 && cp <= 65532) || (cp >= 65536 && cp <= 983039)))))))))));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isNameChar(int cp) {
        return isNameStart(cp) || isDigit(cp) || cp == 45 || cp == 46 || cp == 183 || (cp >= 768 && cp <= 879) || (cp >= 8255 && cp <= 8256);
    }

    static boolean isPrivateStart(int cp) {
        return cp == 94 || cp == 38;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isQuotedChar(int cp) {
        return isContentChar(cp) || isWhitespace(cp) || cp == 46 || cp == 64 || cp == 123 || cp == 125;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isReservedChar(int cp) {
        return isContentChar(cp) || cp == 46;
    }

    static boolean isSimpleStartChar(int cp) {
        return isContentChar(cp) || isWhitespace(cp) || cp == 64 || cp == 124;
    }

    static boolean isAlpha(int cp) {
        return (cp >= 97 && cp <= 122) || (cp >= 65 && cp <= 90);
    }

    static boolean isDigit(int cp) {
        return cp >= 48 && cp <= 57;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isFunctionSigil(int cp) {
        return cp == 58;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isPrivateAnnotationSigil(int cp) {
        return cp == 94 || cp == 38;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isReservedAnnotationSigil(int cp) {
        return RESERVED_ANNOTATION_SIGILS.indexOf(cp) != -1;
    }
}
