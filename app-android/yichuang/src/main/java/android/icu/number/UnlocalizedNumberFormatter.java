package android.icu.number;

import android.icu.util.ULocale;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class UnlocalizedNumberFormatter extends NumberFormatterSettings<UnlocalizedNumberFormatter> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public UnlocalizedNumberFormatter() {
        super(null, 14, 3L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UnlocalizedNumberFormatter(NumberFormatterSettings<?> parent, int key, Object value) {
        super(parent, key, value);
    }

    public LocalizedNumberFormatter locale(Locale locale) {
        return new LocalizedNumberFormatter(this, 1, ULocale.forLocale(locale));
    }

    public LocalizedNumberFormatter locale(ULocale locale) {
        return new LocalizedNumberFormatter(this, 1, locale);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // android.icu.number.NumberFormatterSettings
    public UnlocalizedNumberFormatter create(int key, Object value) {
        return new UnlocalizedNumberFormatter(this, key, value);
    }
}
