package libcore.icu;

import android.icu.text.DecimalFormat;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.NumberFormat;
import android.icu.text.NumberingSystem;
import android.icu.util.ULocale;
import com.android.icu.text.ExtendedDecimalFormatSymbols;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_40_039.dex */
public class DecimalFormatData {
    private static final ConcurrentHashMap<String, DecimalFormatData> CACHE = new ConcurrentHashMap<>(3);
    private final String NaN;
    private final String currencyPattern;
    private final char decimalSeparator;
    private final String exponentSeparator;
    private final char groupingSeparator;
    private final String infinity;
    private final String minusSign;
    private final String monetaryDecimalSeparator;
    private final String monetaryGroupSeparator;
    private final String numberPattern;
    private final char patternSeparator;
    private final String perMill;
    private final String percent;
    private final String percentPattern;
    private final char zeroDigit;

    private DecimalFormatData(Locale locale) {
        DecimalFormatSymbols dfs = DecimalFormatSymbols.getInstance(locale);
        this.decimalSeparator = dfs.getDecimalSeparator();
        this.groupingSeparator = dfs.getGroupingSeparator();
        this.percent = dfs.getPercentString();
        this.perMill = dfs.getPerMillString();
        this.monetaryDecimalSeparator = dfs.getMonetaryDecimalSeparatorString();
        this.monetaryGroupSeparator = dfs.getMonetaryGroupingSeparatorString();
        this.minusSign = dfs.getMinusSignString();
        this.exponentSeparator = dfs.getExponentSeparator();
        this.infinity = dfs.getInfinity();
        this.NaN = dfs.getNaN();
        this.zeroDigit = dfs.getZeroDigit();
        this.patternSeparator = loadPatternSeparator(locale);
        DecimalFormat df = (DecimalFormat) NumberFormat.getInstance(locale, 0);
        this.numberPattern = df.toPattern();
        DecimalFormat df2 = (DecimalFormat) NumberFormat.getInstance(locale, 1);
        this.currencyPattern = df2.toPattern();
        DecimalFormat df3 = (DecimalFormat) NumberFormat.getInstance(locale, 2);
        this.percentPattern = df3.toPattern();
    }

    public static DecimalFormatData getInstance(Locale locale) {
        Objects.requireNonNull(locale, "locale can't be null");
        Locale locale2 = LocaleData.getCompatibleLocaleForBug159514442(locale);
        String languageTag = locale2.toLanguageTag();
        DecimalFormatData data = CACHE.get(languageTag);
        if (data != null) {
            return data;
        }
        DecimalFormatData data2 = new DecimalFormatData(locale2);
        DecimalFormatData prev = CACHE.putIfAbsent(languageTag, data2);
        return prev != null ? prev : data2;
    }

    public static void initializeCacheInZygote() {
        getInstance(Locale.ROOT);
        getInstance(Locale.US);
        getInstance(Locale.getDefault());
    }

    public char getZeroDigit() {
        return this.zeroDigit;
    }

    public char getDecimalSeparator() {
        return this.decimalSeparator;
    }

    public char getGroupingSeparator() {
        return this.groupingSeparator;
    }

    public char getPatternSeparator() {
        return this.patternSeparator;
    }

    public String getPercent() {
        return this.percent;
    }

    public String getPerMill() {
        return this.perMill;
    }

    public String getMonetaryDecimalSeparator() {
        return this.monetaryDecimalSeparator;
    }

    public String getMonetaryGroupSeparator() {
        return this.monetaryGroupSeparator;
    }

    public String getMinusSign() {
        return this.minusSign;
    }

    public String getExponentSeparator() {
        return this.exponentSeparator;
    }

    public String getInfinity() {
        return this.infinity;
    }

    public String getNaN() {
        return this.NaN;
    }

    public String getNumberPattern() {
        return this.numberPattern;
    }

    public String getCurrencyPattern() {
        return this.currencyPattern;
    }

    public String getPercentPattern() {
        return this.percentPattern;
    }

    private static char loadPatternSeparator(Locale locale) {
        ULocale uLocale = ULocale.forLocale(locale);
        NumberingSystem ns = NumberingSystem.getInstance(uLocale);
        if (ns == null || ns.getRadix() != 10 || ns.isAlgorithmic()) {
            ns = NumberingSystem.LATIN;
        }
        String patternSeparator = ExtendedDecimalFormatSymbols.getInstance(uLocale, ns).getLocalizedPatternSeparator();
        if (patternSeparator == null || patternSeparator.isEmpty()) {
            patternSeparator = ";";
        }
        return patternSeparator.charAt(0);
    }
}
