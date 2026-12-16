package android.icu.impl.number;

import android.icu.impl.FormattedStringBuilder;
import android.icu.impl.StandardPlural;
import android.icu.impl.number.AffixUtils;
import android.icu.impl.number.Modifier;
import android.icu.number.NumberFormatter;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.NumberFormat;
import android.icu.text.PluralRules;
import android.icu.util.Currency;
import java.text.Format;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class MutablePatternModifier implements Modifier, AffixUtils.SymbolProvider, MicroPropsGenerator {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    boolean approximately;
    Currency currency;
    StringBuilder currentAffix;
    NumberFormat.Field field;
    final boolean isStrong;
    MicroPropsGenerator parent;
    AffixPatternProvider patternInfo;
    boolean perMilleReplacesPercent;
    StandardPlural plural;
    PluralRules rules;
    NumberFormatter.SignDisplay signDisplay;
    Modifier.Signum signum;
    DecimalFormatSymbols symbols;
    NumberFormatter.UnitWidth unitWidth;

    public MutablePatternModifier(boolean isStrong) {
        this.isStrong = isStrong;
    }

    public void setPatternInfo(AffixPatternProvider patternInfo, NumberFormat.Field field) {
        this.patternInfo = patternInfo;
        this.field = field;
    }

    public void setPatternAttributes(NumberFormatter.SignDisplay signDisplay, boolean perMille, boolean approximately) {
        this.signDisplay = signDisplay;
        this.perMilleReplacesPercent = perMille;
        this.approximately = approximately;
    }

    public void setSymbols(DecimalFormatSymbols symbols, Currency currency, NumberFormatter.UnitWidth unitWidth, PluralRules rules) {
        this.symbols = symbols;
        this.currency = currency;
        this.unitWidth = unitWidth;
        this.rules = rules;
    }

    public void setNumberProperties(Modifier.Signum signum, StandardPlural plural) {
        this.signum = signum;
        this.plural = plural;
    }

    public boolean needsPlurals() {
        return this.patternInfo.containsSymbolType(-8);
    }

    public ImmutablePatternModifier createImmutable() {
        FormattedStringBuilder a = new FormattedStringBuilder();
        FormattedStringBuilder b = new FormattedStringBuilder();
        if (needsPlurals()) {
            AdoptingModifierStore pm = new AdoptingModifierStore();
            for (StandardPlural plural : StandardPlural.VALUES) {
                setNumberProperties(Modifier.Signum.POS, plural);
                pm.setModifier(Modifier.Signum.POS, plural, createConstantModifier(a, b));
                setNumberProperties(Modifier.Signum.POS_ZERO, plural);
                pm.setModifier(Modifier.Signum.POS_ZERO, plural, createConstantModifier(a, b));
                setNumberProperties(Modifier.Signum.NEG_ZERO, plural);
                pm.setModifier(Modifier.Signum.NEG_ZERO, plural, createConstantModifier(a, b));
                setNumberProperties(Modifier.Signum.NEG, plural);
                pm.setModifier(Modifier.Signum.NEG, plural, createConstantModifier(a, b));
            }
            pm.freeze();
            return new ImmutablePatternModifier(pm, this.rules);
        }
        setNumberProperties(Modifier.Signum.POS, null);
        Modifier positive = createConstantModifier(a, b);
        setNumberProperties(Modifier.Signum.POS_ZERO, null);
        Modifier posZero = createConstantModifier(a, b);
        setNumberProperties(Modifier.Signum.NEG_ZERO, null);
        Modifier negZero = createConstantModifier(a, b);
        setNumberProperties(Modifier.Signum.NEG, null);
        Modifier negative = createConstantModifier(a, b);
        return new ImmutablePatternModifier(new AdoptingModifierStore(positive, posZero, negZero, negative), null);
    }

    private ConstantMultiFieldModifier createConstantModifier(FormattedStringBuilder a, FormattedStringBuilder b) {
        insertPrefix(a.clear(), 0);
        insertSuffix(b.clear(), 0);
        if (this.patternInfo.hasCurrencySign()) {
            return new CurrencySpacingEnabledModifier(a, b, !this.patternInfo.hasBody(), this.isStrong, this.symbols);
        }
        return new ConstantMultiFieldModifier(a, b, !this.patternInfo.hasBody(), this.isStrong);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class ImmutablePatternModifier implements MicroPropsGenerator {
        MicroPropsGenerator parent = null;
        final AdoptingModifierStore pm;
        final PluralRules rules;

        ImmutablePatternModifier(AdoptingModifierStore pm, PluralRules rules) {
            this.pm = pm;
            this.rules = rules;
        }

        public ImmutablePatternModifier addToChain(MicroPropsGenerator parent) {
            this.parent = parent;
            return this;
        }

        @Override // android.icu.impl.number.MicroPropsGenerator
        public MicroProps processQuantity(DecimalQuantity quantity) {
            MicroProps micros = this.parent.processQuantity(quantity);
            if (micros.rounder != null) {
                micros.rounder.apply(quantity);
            }
            if (micros.modMiddle != null) {
                return micros;
            }
            applyToMicros(micros, quantity);
            return micros;
        }

        public void applyToMicros(MicroProps micros, DecimalQuantity quantity) {
            if (this.rules == null) {
                micros.modMiddle = this.pm.getModifierWithoutPlural(quantity.signum());
            } else {
                StandardPlural pluralForm = RoundingUtils.getPluralSafe(micros.rounder, this.rules, quantity);
                micros.modMiddle = this.pm.getModifier(quantity.signum(), pluralForm);
            }
        }
    }

    public MicroPropsGenerator addToChain(MicroPropsGenerator parent) {
        this.parent = parent;
        return this;
    }

    @Override // android.icu.impl.number.MicroPropsGenerator
    public MicroProps processQuantity(DecimalQuantity fq) {
        MicroProps micros = this.parent.processQuantity(fq);
        if (micros.rounder != null) {
            micros.rounder.apply(fq);
        }
        if (micros.modMiddle != null) {
            return micros;
        }
        if (needsPlurals()) {
            StandardPlural pluralForm = RoundingUtils.getPluralSafe(micros.rounder, this.rules, fq);
            setNumberProperties(fq.signum(), pluralForm);
        } else {
            setNumberProperties(fq.signum(), null);
        }
        micros.modMiddle = this;
        return micros;
    }

    @Override // android.icu.impl.number.Modifier
    public int apply(FormattedStringBuilder output, int leftIndex, int rightIndex) {
        int overwriteLen;
        int prefixLen = insertPrefix(output, leftIndex);
        int suffixLen = insertSuffix(output, rightIndex + prefixLen);
        if (this.patternInfo.hasBody()) {
            overwriteLen = 0;
        } else {
            int overwriteLen2 = output.splice(leftIndex + prefixLen, rightIndex + prefixLen, "", 0, 0, null);
            overwriteLen = overwriteLen2;
        }
        int overwriteLen3 = rightIndex + prefixLen;
        CurrencySpacingEnabledModifier.applyCurrencySpacing(output, leftIndex, prefixLen, overwriteLen3 + overwriteLen, suffixLen, this.symbols);
        return prefixLen + overwriteLen + suffixLen;
    }

    @Override // android.icu.impl.number.Modifier
    public int getPrefixLength() {
        prepareAffix(true);
        int result = AffixUtils.unescapedCount(this.currentAffix, true, this);
        return result;
    }

    @Override // android.icu.impl.number.Modifier
    public int getCodePointCount() {
        prepareAffix(true);
        int result = AffixUtils.unescapedCount(this.currentAffix, false, this);
        prepareAffix(false);
        return result + AffixUtils.unescapedCount(this.currentAffix, false, this);
    }

    @Override // android.icu.impl.number.Modifier
    public boolean isStrong() {
        return this.isStrong;
    }

    @Override // android.icu.impl.number.Modifier
    public boolean containsField(Format.Field field) {
        return false;
    }

    @Override // android.icu.impl.number.Modifier
    public Modifier.Parameters getParameters() {
        return null;
    }

    @Override // android.icu.impl.number.Modifier
    public boolean strictEquals(Modifier other) {
        return false;
    }

    private int insertPrefix(FormattedStringBuilder sb, int position) {
        prepareAffix(true);
        int length = AffixUtils.unescape(this.currentAffix, sb, position, this, this.field);
        return length;
    }

    private int insertSuffix(FormattedStringBuilder sb, int position) {
        prepareAffix(false);
        int length = AffixUtils.unescape(this.currentAffix, sb, position, this, this.field);
        return length;
    }

    private void prepareAffix(boolean isPrefix) {
        if (this.currentAffix == null) {
            this.currentAffix = new StringBuilder();
        }
        PatternStringUtils.patternInfoToStringBuilder(this.patternInfo, isPrefix, PatternStringUtils.resolveSignDisplay(this.signDisplay, this.signum), this.approximately, this.plural, this.perMilleReplacesPercent, this.currentAffix);
    }

    @Override // android.icu.impl.number.AffixUtils.SymbolProvider
    public CharSequence getSymbol(int type) {
        switch (type) {
            case AffixUtils.TYPE_CURRENCY_QUINT /* -10 */:
                return this.currency.getName(this.symbols.getULocale(), 3, (boolean[]) null);
            case AffixUtils.TYPE_CURRENCY_QUAD /* -9 */:
                return "�";
            case AffixUtils.TYPE_CURRENCY_TRIPLE /* -8 */:
                return this.currency.getName(this.symbols.getULocale(), 2, this.plural.getKeyword(), (boolean[]) null);
            case AffixUtils.TYPE_CURRENCY_DOUBLE /* -7 */:
                return this.currency.getCurrencyCode();
            case AffixUtils.TYPE_CURRENCY_SINGLE /* -6 */:
                return getCurrencySymbolForUnitWidth();
            case AffixUtils.TYPE_PERMILLE /* -5 */:
                return this.symbols.getPerMillString();
            case AffixUtils.TYPE_PERCENT /* -4 */:
                return this.symbols.getPercentString();
            case -3:
                return this.symbols.getApproximatelySignString();
            case -2:
                return this.symbols.getPlusSignString();
            case -1:
                return this.symbols.getMinusSignString();
            default:
                throw new AssertionError();
        }
    }

    public String getCurrencySymbolForUnitWidth() {
        int selector;
        if (this.unitWidth == NumberFormatter.UnitWidth.ISO_CODE) {
            return this.currency.getCurrencyCode();
        }
        if (this.unitWidth == NumberFormatter.UnitWidth.HIDDEN) {
            return "";
        }
        switch (this.unitWidth) {
            case SHORT:
                selector = 0;
                break;
            case NARROW:
                selector = 3;
                break;
            case FORMAL:
                selector = 4;
                break;
            case VARIANT:
                selector = 5;
                break;
            default:
                throw new AssertionError();
        }
        return this.currency.getName(this.symbols.getULocale(), selector, (boolean[]) null);
    }
}
