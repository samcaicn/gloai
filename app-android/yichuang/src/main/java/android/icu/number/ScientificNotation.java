package android.icu.number;

import android.icu.impl.FormattedStringBuilder;
import android.icu.impl.number.ConstantAffixModifier;
import android.icu.impl.number.DecimalQuantity;
import android.icu.impl.number.MicroProps;
import android.icu.impl.number.MicroPropsGenerator;
import android.icu.impl.number.Modifier;
import android.icu.impl.number.MultiplierProducer;
import android.icu.impl.number.RoundingUtils;
import android.icu.number.NumberFormatter;
import android.icu.number.Precision;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.NumberFormat;
import java.text.Format;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class ScientificNotation extends Notation {
    int engineeringInterval;
    NumberFormatter.SignDisplay exponentSignDisplay;
    int minExponentDigits;
    boolean requireMinInt;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ScientificNotation(int engineeringInterval, boolean requireMinInt, int minExponentDigits, NumberFormatter.SignDisplay exponentSignDisplay) {
        this.engineeringInterval = engineeringInterval;
        this.requireMinInt = requireMinInt;
        this.minExponentDigits = minExponentDigits;
        this.exponentSignDisplay = exponentSignDisplay;
    }

    public ScientificNotation withMinExponentDigits(int minExponentDigits) {
        if (minExponentDigits >= 1 && minExponentDigits <= 999) {
            ScientificNotation other = createCopy();
            other.minExponentDigits = minExponentDigits;
            return other;
        }
        throw new IllegalArgumentException("Integer digits must be between 1 and 999 (inclusive)");
    }

    public ScientificNotation withExponentSignDisplay(NumberFormatter.SignDisplay exponentSignDisplay) {
        ScientificNotation other = createCopy();
        other.exponentSignDisplay = exponentSignDisplay;
        return other;
    }

    ScientificNotation createCopy() {
        return new ScientificNotation(this.engineeringInterval, this.requireMinInt, this.minExponentDigits, this.exponentSignDisplay);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MicroPropsGenerator withLocaleData(DecimalFormatSymbols symbols, boolean build, MicroPropsGenerator parent) {
        return new ScientificHandler(symbols, build, parent);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class ScientificHandler implements MicroPropsGenerator, MultiplierProducer, Modifier {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        int exponent;
        final ScientificNotation notation;
        final MicroPropsGenerator parent;
        final ScientificModifier[] precomputedMods;
        final DecimalFormatSymbols symbols;

        private ScientificHandler(ScientificNotation notation, DecimalFormatSymbols symbols, boolean safe, MicroPropsGenerator parent) {
            this.notation = notation;
            this.symbols = symbols;
            this.parent = parent;
            if (safe) {
                this.precomputedMods = new ScientificModifier[25];
                for (int i = -12; i <= 12; i++) {
                    this.precomputedMods[i + 12] = new ScientificModifier(i, this);
                }
                return;
            }
            this.precomputedMods = null;
        }

        @Override // android.icu.impl.number.MicroPropsGenerator
        public MicroProps processQuantity(DecimalQuantity quantity) {
            int exponent;
            MicroProps micros = this.parent.processQuantity(quantity);
            if (quantity.isInfinite() || quantity.isNaN()) {
                micros.modInner = ConstantAffixModifier.EMPTY;
                return micros;
            }
            if (quantity.isZeroish()) {
                if (this.notation.requireMinInt && (micros.rounder instanceof Precision.SignificantRounderImpl)) {
                    ((Precision.SignificantRounderImpl) micros.rounder).apply(quantity, this.notation.engineeringInterval);
                    exponent = 0;
                } else {
                    micros.rounder.apply(quantity);
                    exponent = 0;
                }
            } else {
                exponent = -micros.rounder.chooseMultiplierAndApply(quantity, this);
            }
            if (this.precomputedMods != null && exponent >= -12 && exponent <= 12) {
                micros.modInner = this.precomputedMods[exponent + 12];
            } else if (this.precomputedMods != null) {
                micros.modInner = new ScientificModifier(exponent, this);
            } else {
                this.exponent = exponent;
                micros.modInner = this;
            }
            quantity.adjustExponent(exponent);
            micros.rounder = null;
            return micros;
        }

        @Override // android.icu.impl.number.MultiplierProducer
        public int getMultiplier(int magnitude) {
            int digitsShown;
            int interval = this.notation.engineeringInterval;
            if (this.notation.requireMinInt) {
                digitsShown = interval;
            } else if (interval <= 1) {
                digitsShown = 1;
            } else {
                int digitsShown2 = magnitude % interval;
                digitsShown = ((digitsShown2 + interval) % interval) + 1;
            }
            return (digitsShown - magnitude) - 1;
        }

        @Override // android.icu.impl.number.Modifier
        public int getPrefixLength() {
            return 0;
        }

        @Override // android.icu.impl.number.Modifier
        public int getCodePointCount() {
            return RoundingUtils.MAX_INT_FRAC_SIG;
        }

        @Override // android.icu.impl.number.Modifier
        public boolean isStrong() {
            return true;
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

        @Override // android.icu.impl.number.Modifier
        public int apply(FormattedStringBuilder output, int leftIndex, int rightIndex) {
            return doApply(this.exponent, output, rightIndex);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int doApply(int exponent, FormattedStringBuilder output, int rightIndex) {
            int i = rightIndex + output.insert(rightIndex, this.symbols.getExponentSeparator(), NumberFormat.Field.EXPONENT_SYMBOL);
            if (exponent < 0 && this.notation.exponentSignDisplay != NumberFormatter.SignDisplay.NEVER) {
                i += output.insert(i, this.symbols.getMinusSignString(), NumberFormat.Field.EXPONENT_SIGN);
            } else if (exponent >= 0 && this.notation.exponentSignDisplay == NumberFormatter.SignDisplay.ALWAYS) {
                i += output.insert(i, this.symbols.getPlusSignString(), NumberFormat.Field.EXPONENT_SIGN);
            }
            int disp = Math.abs(exponent);
            int j = 0;
            while (true) {
                if (j < this.notation.minExponentDigits || disp > 0) {
                    int d = disp % 10;
                    String digitString = this.symbols.getDigitStringsLocal()[d];
                    i += output.insert(i - j, digitString, NumberFormat.Field.EXPONENT);
                    j++;
                    disp /= 10;
                } else {
                    int j2 = i - rightIndex;
                    return j2;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    private static class ScientificModifier implements Modifier {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        final int exponent;
        final ScientificHandler handler;

        ScientificModifier(int exponent, ScientificHandler handler) {
            this.exponent = exponent;
            this.handler = handler;
        }

        @Override // android.icu.impl.number.Modifier
        public int apply(FormattedStringBuilder output, int leftIndex, int rightIndex) {
            return this.handler.doApply(this.exponent, output, rightIndex);
        }

        @Override // android.icu.impl.number.Modifier
        public int getPrefixLength() {
            return 0;
        }

        @Override // android.icu.impl.number.Modifier
        public int getCodePointCount() {
            return RoundingUtils.MAX_INT_FRAC_SIG;
        }

        @Override // android.icu.impl.number.Modifier
        public boolean isStrong() {
            return true;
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
            if (!(other instanceof ScientificModifier)) {
                return false;
            }
            ScientificModifier _other = (ScientificModifier) other;
            return this.exponent == _other.exponent;
        }
    }
}
