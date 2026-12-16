package android.icu.impl;

import android.icu.text.PluralRules;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public enum StandardPlural {
    ZERO(PluralRules.KEYWORD_ZERO),
    ONE(PluralRules.KEYWORD_ONE),
    TWO(PluralRules.KEYWORD_TWO),
    FEW(PluralRules.KEYWORD_FEW),
    MANY(PluralRules.KEYWORD_MANY),
    OTHER(PluralRules.KEYWORD_OTHER),
    EQ_0("=0"),
    EQ_1("=1");

    private final String keyword;
    public static final int OTHER_INDEX = OTHER.ordinal();
    public static final List<StandardPlural> VALUES = Collections.unmodifiableList(Arrays.asList(values()));
    public static final int COUNT = VALUES.size();

    StandardPlural(String kw) {
        this.keyword = kw;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public static final StandardPlural orNullFromString(CharSequence keyword) {
        switch (keyword.length()) {
            case 1:
                if (keyword.charAt(0) == '0') {
                    return EQ_0;
                }
                if (keyword.charAt(0) == '1') {
                    return EQ_1;
                }
                return null;
            case 2:
                if ("=0".contentEquals(keyword)) {
                    return EQ_0;
                }
                if ("=1".contentEquals(keyword)) {
                    return EQ_1;
                }
                return null;
            case 3:
                if (PluralRules.KEYWORD_ONE.contentEquals(keyword)) {
                    return ONE;
                }
                if (PluralRules.KEYWORD_TWO.contentEquals(keyword)) {
                    return TWO;
                }
                if (PluralRules.KEYWORD_FEW.contentEquals(keyword)) {
                    return FEW;
                }
                return null;
            case 4:
                if (PluralRules.KEYWORD_MANY.contentEquals(keyword)) {
                    return MANY;
                }
                if (PluralRules.KEYWORD_ZERO.contentEquals(keyword)) {
                    return ZERO;
                }
                return null;
            case 5:
                if (PluralRules.KEYWORD_OTHER.contentEquals(keyword)) {
                    return OTHER;
                }
                return null;
            default:
                return null;
        }
    }

    public static final StandardPlural orOtherFromString(CharSequence keyword) {
        StandardPlural p = orNullFromString(keyword);
        return p != null ? p : OTHER;
    }

    public static final StandardPlural fromString(CharSequence keyword) {
        StandardPlural p = orNullFromString(keyword);
        if (p != null) {
            return p;
        }
        throw new IllegalArgumentException(keyword.toString());
    }

    public static final int indexOrNegativeFromString(CharSequence keyword) {
        StandardPlural p = orNullFromString(keyword);
        if (p != null) {
            return p.ordinal();
        }
        return -1;
    }

    public static final int indexOrOtherIndexFromString(CharSequence keyword) {
        StandardPlural p = orNullFromString(keyword);
        return p != null ? p.ordinal() : OTHER.ordinal();
    }

    public static final int indexFromString(CharSequence keyword) {
        StandardPlural p = orNullFromString(keyword);
        if (p != null) {
            return p.ordinal();
        }
        throw new IllegalArgumentException(keyword.toString());
    }
}
