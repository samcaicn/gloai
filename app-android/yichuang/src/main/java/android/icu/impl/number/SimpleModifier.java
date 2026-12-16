package android.icu.impl.number;

import android.icu.impl.FormattedStringBuilder;
import android.icu.impl.SimpleFormatterImpl;
import android.icu.impl.number.Modifier;
import android.icu.impl.number.range.PrefixInfixSuffixLengthHelper;
import android.icu.util.ICUException;
import java.text.Format;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class SimpleModifier implements Modifier {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ARG_NUM_LIMIT = 256;
    private final String compiledPattern;
    private final Format.Field field;
    private final Modifier.Parameters parameters;
    private final boolean strong;

    public SimpleModifier(String compiledPattern, Format.Field field, boolean strong) {
        this(compiledPattern, field, strong, null);
    }

    public SimpleModifier(String compiledPattern, Format.Field field, boolean strong, Modifier.Parameters parameters) {
        this.compiledPattern = compiledPattern;
        this.field = field;
        this.strong = strong;
        this.parameters = parameters;
    }

    @Override // android.icu.impl.number.Modifier
    public int apply(FormattedStringBuilder output, int leftIndex, int rightIndex) {
        return SimpleFormatterImpl.formatPrefixSuffix(this.compiledPattern, this.field, leftIndex, rightIndex, output);
    }

    @Override // android.icu.impl.number.Modifier
    public int getPrefixLength() {
        return SimpleFormatterImpl.getPrefixLength(this.compiledPattern);
    }

    @Override // android.icu.impl.number.Modifier
    public int getCodePointCount() {
        return SimpleFormatterImpl.getLength(this.compiledPattern, true);
    }

    @Override // android.icu.impl.number.Modifier
    public boolean isStrong() {
        return this.strong;
    }

    @Override // android.icu.impl.number.Modifier
    public boolean containsField(Format.Field field) {
        return false;
    }

    @Override // android.icu.impl.number.Modifier
    public Modifier.Parameters getParameters() {
        return this.parameters;
    }

    @Override // android.icu.impl.number.Modifier
    public boolean strictEquals(Modifier other) {
        if (!(other instanceof SimpleModifier)) {
            return false;
        }
        SimpleModifier _other = (SimpleModifier) other;
        return this.compiledPattern.equals(_other.compiledPattern) && this.field == _other.field && this.strong == _other.strong;
    }

    public static void formatTwoArgPattern(String compiledPattern, FormattedStringBuilder result, int index, PrefixInfixSuffixLengthHelper h, Format.Field field) {
        int prefixLength;
        int infixLength;
        int suffixLength;
        int argLimit = SimpleFormatterImpl.getArgumentLimit(compiledPattern);
        if (argLimit != 2) {
            throw new ICUException();
        }
        int length = 0;
        int prefixLength2 = compiledPattern.charAt(1);
        int offset = 1 + 1;
        if (prefixLength2 < 256) {
            prefixLength = 0;
        } else {
            prefixLength = prefixLength2 - 256;
            result.insert(index + 0, compiledPattern, offset, offset + prefixLength, field);
            length = 0 + prefixLength;
            offset = offset + prefixLength + 1;
        }
        int infixLength2 = compiledPattern.charAt(offset);
        int offset2 = offset + 1;
        if (infixLength2 < 256) {
            infixLength = 0;
        } else {
            infixLength = infixLength2 - 256;
            result.insert(index + length, compiledPattern, offset2, offset2 + infixLength, field);
            length += infixLength;
            offset2 = offset2 + infixLength + 1;
        }
        if (offset2 == compiledPattern.length()) {
            suffixLength = 0;
        } else {
            int suffixLength2 = compiledPattern.charAt(offset2) - 256;
            int offset3 = offset2 + 1;
            result.insert(index + length, compiledPattern, offset3, offset3 + suffixLength2, field);
            int i = length + suffixLength2;
            suffixLength = suffixLength2;
        }
        h.lengthPrefix = prefixLength;
        h.lengthInfix = infixLength;
        h.lengthSuffix = suffixLength;
    }
}
