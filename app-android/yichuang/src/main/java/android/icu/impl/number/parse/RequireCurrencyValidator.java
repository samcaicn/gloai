package android.icu.impl.number.parse;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class RequireCurrencyValidator extends ValidationMatcher {
    @Override // android.icu.impl.number.parse.NumberParseMatcher
    public void postProcess(ParsedNumber result) {
        if (result.currencyCode == null) {
            result.flags |= 256;
        }
    }

    public String toString() {
        return "<RequireCurrency>";
    }
}
