package android.icu.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NFSubstitution.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class MultiplierSubstitution extends NFSubstitution {
    long divisor;
    NFRule owningRule;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MultiplierSubstitution(int pos, NFRule rule, NFRuleSet ruleSet, String description) {
        super(pos, ruleSet, description);
        this.divisor = rule.getDivisor();
        this.owningRule = rule;
        if (this.divisor == 0) {
            throw new IllegalStateException("Substitution with divisor 0 " + description.substring(0, pos) + " | " + description.substring(pos));
        }
    }

    @Override // android.icu.text.NFSubstitution
    public void setDivisor(int radix, short exponent) {
        this.divisor = NFRule.power(radix, exponent);
        if (this.divisor == 0) {
            throw new IllegalStateException("Substitution with divisor 0");
        }
    }

    @Override // android.icu.text.NFSubstitution
    public boolean equals(Object that) {
        return super.equals(that) && this.divisor == ((MultiplierSubstitution) that).divisor;
    }

    @Override // android.icu.text.NFSubstitution
    public long transformNumber(long number) {
        return (long) Math.floor(number / this.divisor);
    }

    @Override // android.icu.text.NFSubstitution
    public double transformNumber(double number) {
        if (this.ruleSet != null || this.owningRule.hasModulusSubstitution() || this.owningRule.formatter.getRoundingMode() == 3) {
            return Math.floor(number / this.divisor);
        }
        return number / this.divisor;
    }

    @Override // android.icu.text.NFSubstitution
    public double composeRuleValue(double newRuleValue, double oldRuleValue) {
        return this.divisor * newRuleValue;
    }

    @Override // android.icu.text.NFSubstitution
    public double calcUpperBound(double oldUpperBound) {
        return this.divisor;
    }

    @Override // android.icu.text.NFSubstitution
    char tokenChar() {
        return '<';
    }
}
