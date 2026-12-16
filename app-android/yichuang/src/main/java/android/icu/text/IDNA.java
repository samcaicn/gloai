package android.icu.text;

import android.icu.impl.IDNA2003;
import android.icu.impl.UTS46;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class IDNA {

    @Deprecated
    public static final int ALLOW_UNASSIGNED = 1;
    public static final int CHECK_BIDI = 4;
    public static final int CHECK_CONTEXTJ = 8;
    public static final int CHECK_CONTEXTO = 64;
    public static final int DEFAULT = 0;
    public static final int NONTRANSITIONAL_TO_ASCII = 16;
    public static final int NONTRANSITIONAL_TO_UNICODE = 32;
    public static final int USE_STD3_RULES = 2;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum Error {
        EMPTY_LABEL,
        LABEL_TOO_LONG,
        DOMAIN_NAME_TOO_LONG,
        LEADING_HYPHEN,
        TRAILING_HYPHEN,
        HYPHEN_3_4,
        LEADING_COMBINING_MARK,
        DISALLOWED,
        PUNYCODE,
        LABEL_HAS_DOT,
        INVALID_ACE_LABEL,
        BIDI,
        CONTEXTJ,
        CONTEXTO_PUNCTUATION,
        CONTEXTO_DIGITS
    }

    public abstract StringBuilder labelToASCII(CharSequence charSequence, StringBuilder sb, Info info);

    public abstract StringBuilder labelToUnicode(CharSequence charSequence, StringBuilder sb, Info info);

    public abstract StringBuilder nameToASCII(CharSequence charSequence, StringBuilder sb, Info info);

    public abstract StringBuilder nameToUnicode(CharSequence charSequence, StringBuilder sb, Info info);

    public static IDNA getUTS46Instance(int options) {
        return new UTS46(options);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class Info {
        private EnumSet<Error> errors = EnumSet.noneOf(Error.class);
        private EnumSet<Error> labelErrors = EnumSet.noneOf(Error.class);
        private boolean isTransDiff = false;
        private boolean isBiDi = false;
        private boolean isOkBiDi = true;

        public boolean hasErrors() {
            return !this.errors.isEmpty();
        }

        public Set<Error> getErrors() {
            return this.errors;
        }

        public boolean isTransitionalDifferent() {
            return this.isTransDiff;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void reset() {
            this.errors.clear();
            this.labelErrors.clear();
            this.isTransDiff = false;
            this.isBiDi = false;
            this.isOkBiDi = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public static void resetInfo(Info info) {
        info.reset();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public static boolean hasCertainErrors(Info info, EnumSet<Error> errors) {
        return (info.errors.isEmpty() || Collections.disjoint(info.errors, errors)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public static boolean hasCertainLabelErrors(Info info, EnumSet<Error> errors) {
        return (info.labelErrors.isEmpty() || Collections.disjoint(info.labelErrors, errors)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public static void addLabelError(Info info, Error error) {
        info.labelErrors.add(error);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public static void promoteAndResetLabelErrors(Info info) {
        if (!info.labelErrors.isEmpty()) {
            info.errors.addAll(info.labelErrors);
            info.labelErrors.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public static void addError(Info info, Error error) {
        info.errors.add(error);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public static void setTransitionalDifferent(Info info) {
        info.isTransDiff = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public static void setBiDi(Info info) {
        info.isBiDi = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public static boolean isBiDi(Info info) {
        return info.isBiDi;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public static void setNotOkBiDi(Info info) {
        info.isOkBiDi = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public static boolean isOkBiDi(Info info) {
        return info.isOkBiDi;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public IDNA() {
    }

    @Deprecated
    public static StringBuffer convertToASCII(String src, int options) throws StringPrepParseException {
        UCharacterIterator iter = UCharacterIterator.getInstance(src);
        return convertToASCII(iter, options);
    }

    @Deprecated
    public static StringBuffer convertToASCII(StringBuffer src, int options) throws StringPrepParseException {
        UCharacterIterator iter = UCharacterIterator.getInstance(src);
        return convertToASCII(iter, options);
    }

    @Deprecated
    public static StringBuffer convertToASCII(UCharacterIterator src, int options) throws StringPrepParseException {
        return IDNA2003.convertToASCII(src, options);
    }

    @Deprecated
    public static StringBuffer convertIDNToASCII(UCharacterIterator src, int options) throws StringPrepParseException {
        return convertIDNToASCII(src.getText(), options);
    }

    @Deprecated
    public static StringBuffer convertIDNToASCII(StringBuffer src, int options) throws StringPrepParseException {
        return convertIDNToASCII(src.toString(), options);
    }

    @Deprecated
    public static StringBuffer convertIDNToASCII(String src, int options) throws StringPrepParseException {
        return IDNA2003.convertIDNToASCII(src, options);
    }

    @Deprecated
    public static StringBuffer convertToUnicode(String src, int options) throws StringPrepParseException {
        UCharacterIterator iter = UCharacterIterator.getInstance(src);
        return convertToUnicode(iter, options);
    }

    @Deprecated
    public static StringBuffer convertToUnicode(StringBuffer src, int options) throws StringPrepParseException {
        UCharacterIterator iter = UCharacterIterator.getInstance(src);
        return convertToUnicode(iter, options);
    }

    @Deprecated
    public static StringBuffer convertToUnicode(UCharacterIterator src, int options) throws StringPrepParseException {
        return IDNA2003.convertToUnicode(src, options);
    }

    @Deprecated
    public static StringBuffer convertIDNToUnicode(UCharacterIterator src, int options) throws StringPrepParseException {
        return convertIDNToUnicode(src.getText(), options);
    }

    @Deprecated
    public static StringBuffer convertIDNToUnicode(StringBuffer src, int options) throws StringPrepParseException {
        return convertIDNToUnicode(src.toString(), options);
    }

    @Deprecated
    public static StringBuffer convertIDNToUnicode(String src, int options) throws StringPrepParseException {
        return IDNA2003.convertIDNToUnicode(src, options);
    }

    @Deprecated
    public static int compare(StringBuffer s1, StringBuffer s2, int options) throws StringPrepParseException {
        if (s1 == null || s2 == null) {
            throw new IllegalArgumentException("One of the source buffers is null");
        }
        return IDNA2003.compare(s1.toString(), s2.toString(), options);
    }

    @Deprecated
    public static int compare(String s1, String s2, int options) throws StringPrepParseException {
        if (s1 == null || s2 == null) {
            throw new IllegalArgumentException("One of the source buffers is null");
        }
        return IDNA2003.compare(s1, s2, options);
    }

    @Deprecated
    public static int compare(UCharacterIterator s1, UCharacterIterator s2, int options) throws StringPrepParseException {
        if (s1 == null || s2 == null) {
            throw new IllegalArgumentException("One of the source buffers is null");
        }
        return IDNA2003.compare(s1.getText(), s2.getText(), options);
    }
}
