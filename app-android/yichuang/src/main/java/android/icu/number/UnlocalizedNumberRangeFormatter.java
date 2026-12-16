package android.icu.number;

import android.icu.util.ULocale;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class UnlocalizedNumberRangeFormatter extends NumberRangeFormatterSettings<UnlocalizedNumberRangeFormatter> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public UnlocalizedNumberRangeFormatter() {
        super(null, 0, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UnlocalizedNumberRangeFormatter(NumberRangeFormatterSettings<?> parent, int key, Object value) {
        super(parent, key, value);
    }

    public LocalizedNumberRangeFormatter locale(Locale locale) {
        return new LocalizedNumberRangeFormatter(this, 1, ULocale.forLocale(locale));
    }

    public LocalizedNumberRangeFormatter locale(ULocale locale) {
        return new LocalizedNumberRangeFormatter(this, 1, locale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.icu.number.NumberRangeFormatterSettings
    public UnlocalizedNumberRangeFormatter create(int key, Object value) {
        return new UnlocalizedNumberRangeFormatter(this, key, value);
    }
}
