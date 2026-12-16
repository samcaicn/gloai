package android.icu.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: NFSubstitution.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class SameValueSubstitution extends NFSubstitution {
    /* JADX INFO: Access modifiers changed from: package-private */
    public SameValueSubstitution(int pos, NFRuleSet ruleSet, String description) {
        super(pos, ruleSet, description);
        if (description.equals("==")) {
            throw new IllegalArgumentException("== is not a legal token");
        }
    }

    @Override // android.icu.text.NFSubstitution
    public long transformNumber(long number) {
        return number;
    }

    @Override // android.icu.text.NFSubstitution
    public double transformNumber(double number) {
        return number;
    }

    @Override // android.icu.text.NFSubstitution
    public double composeRuleValue(double newRuleValue, double oldRuleValue) {
        return newRuleValue;
    }

    @Override // android.icu.text.NFSubstitution
    public double calcUpperBound(double oldUpperBound) {
        return oldUpperBound;
    }

    @Override // android.icu.text.NFSubstitution
    char tokenChar() {
        return '=';
    }
}
