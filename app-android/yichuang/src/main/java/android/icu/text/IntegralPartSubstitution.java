package android.icu.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NFSubstitution.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class IntegralPartSubstitution extends NFSubstitution {
    /* JADX INFO: Access modifiers changed from: package-private */
    public IntegralPartSubstitution(int pos, NFRuleSet ruleSet, String description) {
        super(pos, ruleSet, description);
    }

    @Override // android.icu.text.NFSubstitution
    public long transformNumber(long number) {
        return number;
    }

    @Override // android.icu.text.NFSubstitution
    public double transformNumber(double number) {
        return Math.floor(number);
    }

    @Override // android.icu.text.NFSubstitution
    public double composeRuleValue(double newRuleValue, double oldRuleValue) {
        return newRuleValue + oldRuleValue;
    }

    @Override // android.icu.text.NFSubstitution
    public double calcUpperBound(double oldUpperBound) {
        return Double.MAX_VALUE;
    }

    @Override // android.icu.text.NFSubstitution
    char tokenChar() {
        return '<';
    }
}
