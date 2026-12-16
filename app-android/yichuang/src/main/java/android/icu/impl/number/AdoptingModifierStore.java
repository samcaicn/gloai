package android.icu.impl.number;

import android.icu.impl.StandardPlural;
import android.icu.impl.number.Modifier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class AdoptingModifierStore implements ModifierStore {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    boolean frozen;
    final Modifier[] mods;
    private final Modifier negZero;
    private final Modifier negative;
    private final Modifier posZero;
    private final Modifier positive;

    public AdoptingModifierStore(Modifier positive, Modifier posZero, Modifier negZero, Modifier negative) {
        this.positive = positive;
        this.posZero = posZero;
        this.negZero = negZero;
        this.negative = negative;
        this.mods = null;
        this.frozen = true;
    }

    public AdoptingModifierStore() {
        this.positive = null;
        this.posZero = null;
        this.negZero = null;
        this.negative = null;
        this.mods = new Modifier[StandardPlural.COUNT * 4];
        this.frozen = false;
    }

    public void setModifier(Modifier.Signum signum, StandardPlural plural, Modifier mod) {
        this.mods[getModIndex(signum, plural)] = mod;
    }

    public void freeze() {
        this.frozen = true;
    }

    public Modifier getModifierWithoutPlural(Modifier.Signum signum) {
        switch (signum) {
            case POS:
                return this.positive;
            case POS_ZERO:
                return this.posZero;
            case NEG_ZERO:
                return this.negZero;
            case NEG:
                return this.negative;
            default:
                throw new AssertionError("Unreachable");
        }
    }

    @Override // android.icu.impl.number.ModifierStore
    public Modifier getModifier(Modifier.Signum signum, StandardPlural plural) {
        return this.mods[getModIndex(signum, plural)];
    }

    private static int getModIndex(Modifier.Signum signum, StandardPlural plural) {
        return (plural.ordinal() * Modifier.Signum.COUNT) + signum.ordinal();
    }
}
