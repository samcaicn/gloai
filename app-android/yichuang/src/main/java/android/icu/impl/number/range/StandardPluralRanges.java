package android.icu.impl.number.range;

import android.icu.impl.ICUData;
import android.icu.impl.ICUResourceBundle;
import android.icu.impl.StandardPlural;
import android.icu.impl.UResource;
import android.icu.util.ULocale;
import android.icu.util.UResourceBundle;
import android.icu.util.UResourceTypeMismatchException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class StandardPluralRanges {
    public static final StandardPluralRanges DEFAULT = new StandardPluralRanges();
    private static volatile Map<String, String> languageToSet;
    StandardPlural[] flatTriples;
    int numTriples = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class PluralRangeSetsDataSink extends UResource.Sink {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        Map<String, String> output;

        PluralRangeSetsDataSink(Map<String, String> output) {
            this.output = output;
        }

        @Override // android.icu.impl.UResource.Sink
        public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
            UResource.Table table = value.getTable();
            for (int i = 0; table.getKeyAndValue(i, key, value); i++) {
                this.output.put(key.toString(), value.toString());
            }
        }
    }

    private static Map<String, String> getLanguageToSet() {
        Map<String, String> candidate = languageToSet;
        if (candidate == null) {
            Map<String, String> map = new HashMap<>();
            PluralRangeSetsDataSink sink = new PluralRangeSetsDataSink(map);
            ICUResourceBundle resource = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "pluralRanges");
            resource.getAllItemsWithFallback("locales", sink);
            candidate = Collections.unmodifiableMap(map);
        }
        if (languageToSet == null) {
            languageToSet = candidate;
        }
        return languageToSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class PluralRangesDataSink extends UResource.Sink {
        StandardPluralRanges output;

        PluralRangesDataSink(StandardPluralRanges output) {
            this.output = output;
        }

        @Override // android.icu.impl.UResource.Sink
        public void put(UResource.Key key, UResource.Value value, boolean noFallback) {
            UResource.Array entriesArray = value.getArray();
            this.output.setCapacity(entriesArray.getSize());
            for (int i = 0; entriesArray.getValue(i, value); i++) {
                UResource.Array pluralFormsArray = value.getArray();
                if (pluralFormsArray.getSize() != 3) {
                    throw new UResourceTypeMismatchException("Expected 3 elements in pluralRanges.txt array");
                }
                pluralFormsArray.getValue(0, value);
                StandardPlural first = StandardPlural.fromString(value.getString());
                pluralFormsArray.getValue(1, value);
                StandardPlural second = StandardPlural.fromString(value.getString());
                pluralFormsArray.getValue(2, value);
                StandardPlural result = StandardPlural.fromString(value.getString());
                this.output.addPluralRange(first, second, result);
            }
        }
    }

    private static void getPluralRangesData(String set, StandardPluralRanges out) {
        StringBuilder sb = new StringBuilder();
        ICUResourceBundle resource = (ICUResourceBundle) UResourceBundle.getBundleInstance(ICUData.ICU_BASE_NAME, "pluralRanges");
        sb.setLength(0);
        sb.append("rules/");
        sb.append(set);
        String key = sb.toString();
        PluralRangesDataSink sink = new PluralRangesDataSink(out);
        resource.getAllItemsWithFallback(key, sink);
    }

    public static StandardPluralRanges forLocale(ULocale locale) {
        return forSet(getSetForLocale(locale));
    }

    public static StandardPluralRanges forSet(String set) {
        StandardPluralRanges result = new StandardPluralRanges();
        if (set == null) {
            return DEFAULT;
        }
        getPluralRangesData(set, result);
        return result;
    }

    public static String getSetForLocale(ULocale locale) {
        return getLanguageToSet().get(locale.getLanguage());
    }

    private StandardPluralRanges() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPluralRange(StandardPlural first, StandardPlural second, StandardPlural result) {
        this.flatTriples[this.numTriples * 3] = first;
        this.flatTriples[(this.numTriples * 3) + 1] = second;
        this.flatTriples[(this.numTriples * 3) + 2] = result;
        this.numTriples++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCapacity(int length) {
        this.flatTriples = new StandardPlural[length * 3];
    }

    public StandardPlural resolve(StandardPlural first, StandardPlural second) {
        for (int i = 0; i < this.numTriples; i++) {
            if (first == this.flatTriples[i * 3] && second == this.flatTriples[(i * 3) + 1]) {
                return this.flatTriples[(i * 3) + 2];
            }
        }
        return StandardPlural.OTHER;
    }
}
