package android.service.autofill;

import com.android.internal.util.Preconditions;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class Validators {
    private Validators() {
        throw new UnsupportedOperationException("contains static methods only");
    }

    public static Validator and(Validator... validators) {
        return new RequiredValidators(getInternalValidators(validators));
    }

    public static Validator or(Validator... validators) {
        return new OptionalValidators(getInternalValidators(validators));
    }

    public static Validator not(Validator validator) {
        Preconditions.checkArgument(validator instanceof InternalValidator, "validator not provided by Android System: %s", new Object[]{validator});
        return new NegationValidator((InternalValidator) validator);
    }

    private static InternalValidator[] getInternalValidators(Validator[] validators) {
        Preconditions.checkArrayElementsNotNull(validators, "validators");
        InternalValidator[] internals = new InternalValidator[validators.length];
        for (int i = 0; i < validators.length; i++) {
            Preconditions.checkArgument(validators[i] instanceof InternalValidator, "element %d not provided by Android System: %s", new Object[]{Integer.valueOf(i), validators[i]});
            internals[i] = (InternalValidator) validators[i];
        }
        return internals;
    }
}
