package android.icu.text;

import android.icu.impl.Assert;
import android.icu.impl.ICUBinary;
import android.icu.impl.ICUData;
import android.icu.impl.ICULocaleService;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.ICUService;
import android.icu.impl.locale.BaseLocale;
import android.icu.text.BreakIterator;
import android.icu.util.ULocale;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.MissingResourceException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
final class BreakIteratorFactory extends BreakIterator.BreakIteratorServiceShim {
    static final ICULocaleService service = new BFService();
    private static final String[] KIND_NAMES = {"grapheme", "word", "line", "sentence", "title"};

    BreakIteratorFactory() {
    }

    @Override // android.icu.text.BreakIterator.BreakIteratorServiceShim
    public Object registerInstance(BreakIterator iter, ULocale locale, int kind) {
        iter.setText(new java.text.StringCharacterIterator(""));
        return service.registerObject(iter, locale, kind);
    }

    @Override // android.icu.text.BreakIterator.BreakIteratorServiceShim
    public boolean unregister(Object key) {
        if (service.isDefault()) {
            return false;
        }
        return service.unregisterFactory((ICUService.Factory) key);
    }

    @Override // android.icu.text.BreakIterator.BreakIteratorServiceShim
    public Locale[] getAvailableLocales() {
        if (service == null) {
            return ICUResourceBundle.getAvailableLocales();
        }
        return service.getAvailableLocales();
    }

    @Override // android.icu.text.BreakIterator.BreakIteratorServiceShim
    public ULocale[] getAvailableULocales() {
        if (service == null) {
            return ICUResourceBundle.getAvailableULocales();
        }
        return service.getAvailableULocales();
    }

    @Override // android.icu.text.BreakIterator.BreakIteratorServiceShim
    public BreakIterator createBreakIterator(ULocale locale, int kind) {
        if (service.isDefault()) {
            return createBreakInstance(locale, kind);
        }
        ULocale[] actualLoc = new ULocale[1];
        BreakIterator iter = (BreakIterator) service.get(locale, kind, actualLoc);
        iter.setLocale(actualLoc[0], actualLoc[0]);
        return iter;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class BFService extends ICULocaleService {
        BFService() {
            super("BreakIterator");
            registerFactory(new ICULocaleService.ICUResourceBundleFactory() { // from class: android.icu.text.BreakIteratorFactory.BFService.1RBBreakIteratorFactory
                @Override // android.icu.impl.ICULocaleService.ICUResourceBundleFactory, android.icu.impl.ICULocaleService.LocaleKeyFactory
                protected Object handleCreate(ULocale loc, int kind, ICUService srvc) {
                    return BreakIteratorFactory.createBreakInstance(loc, kind);
                }
            });
            markDefault();
        }

        @Override // android.icu.impl.ICULocaleService
        public String validateFallbackLocale() {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static BreakIterator createBreakInstance(ULocale locale, int kind) {
        boolean isPhraseBreaking;
        String ssKeyword;
        String keyValue;
        RuleBasedBreakIterator iter = null;
        ICUResourceBundle rb = ICUResourceBundle.getBundleInstance(ICUData.ICU_BRKITR_BASE_NAME, locale, ICUResourceBundle.OpenType.LOCALE_ROOT);
        String typeKeyExt = "";
        if (kind == 2) {
            String keyValue2 = locale.getKeywordValue("lb");
            if (keyValue2 != null && (keyValue2.equals("strict") || keyValue2.equals("normal") || keyValue2.equals("loose"))) {
                typeKeyExt = BaseLocale.SEP + keyValue2;
            }
            String language = locale.getLanguage();
            if (language != null && ((language.equals("ja") || language.equals("ko")) && (keyValue = locale.getKeywordValue("lw")) != null && keyValue.equals("phrase"))) {
                typeKeyExt = typeKeyExt + BaseLocale.SEP + keyValue;
            }
        }
        try {
            String typeKey = typeKeyExt.isEmpty() ? KIND_NAMES[kind] : KIND_NAMES[kind] + typeKeyExt;
            String brkfname = rb.getStringWithFallback("boundaries/" + typeKey);
            String rulesFileName = "brkitr/" + brkfname;
            ByteBuffer bytes = ICUBinary.getData(rulesFileName);
            if (brkfname != null) {
                try {
                } catch (IOException e) {
                    Assert.fail(e);
                }
                if (brkfname.contains("phrase")) {
                    isPhraseBreaking = true;
                    iter = RuleBasedBreakIterator.getInstanceFromCompiledRules(bytes, isPhraseBreaking);
                    ULocale uloc = ULocale.forLocale(rb.getLocale());
                    iter.setLocale(uloc, uloc);
                    if (kind != 3 && (ssKeyword = locale.getKeywordValue("ss")) != null && ssKeyword.equals("standard")) {
                        ULocale base = new ULocale(locale.getBaseName());
                        return FilteredBreakIteratorBuilder.getInstance(base).wrapIteratorWithFilter(iter);
                    }
                    return iter;
                }
            }
            isPhraseBreaking = false;
            iter = RuleBasedBreakIterator.getInstanceFromCompiledRules(bytes, isPhraseBreaking);
            ULocale uloc2 = ULocale.forLocale(rb.getLocale());
            iter.setLocale(uloc2, uloc2);
            if (kind != 3) {
            }
            return iter;
        } catch (Exception e2) {
            throw new MissingResourceException(e2.toString(), "", "");
        }
    }
}
