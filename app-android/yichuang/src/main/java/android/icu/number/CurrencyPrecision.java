package android.icu.number;

import android.icu.util.Currency;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class CurrencyPrecision extends Precision {
    public Precision withCurrency(Currency currency) {
        if (currency != null) {
            Precision retval = constructFromCurrency(this, currency);
            retval.trailingZeroDisplay = this.trailingZeroDisplay;
            return retval;
        }
        throw new IllegalArgumentException("Currency must not be null");
    }
}
