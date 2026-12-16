package android.icu.number;

import android.icu.impl.CacheBase;
import android.icu.impl.PatternProps;
import android.icu.impl.SoftCache;
import android.icu.impl.StringSegment;
import android.icu.impl.number.MacroProps;
import android.icu.impl.number.Padder;
import android.icu.impl.number.RoundingUtils;
import android.icu.number.NumberFormatter;
import android.icu.number.Precision;
import android.icu.text.NumberingSystem;
import android.icu.util.BytesTrie;
import android.icu.util.CharsTrie;
import android.icu.util.CharsTrieBuilder;
import android.icu.util.Currency;
import android.icu.util.MeasureUnit;
import android.icu.util.NoUnit;
import android.icu.util.StringTrieBuilder;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class NumberSkeletonImpl {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final char ALT_WILDCARD_CHAR = '+';
    static final char WILDCARD_CHAR = '*';
    static final StemEnum[] STEM_ENUM_VALUES = StemEnum.values();
    static final String SERIALIZED_STEM_TRIE = buildStemTrie();
    private static final CacheBase<String, UnlocalizedNumberFormatter, Void> cache = new SoftCache<String, UnlocalizedNumberFormatter, Void>() { // from class: android.icu.number.NumberSkeletonImpl.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.icu.impl.CacheBase
        public UnlocalizedNumberFormatter createInstance(String skeletonString, Void unused) {
            return NumberSkeletonImpl.create(skeletonString);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum ParseState {
        STATE_NULL,
        STATE_SCIENTIFIC,
        STATE_FRACTION_PRECISION,
        STATE_PRECISION,
        STATE_INCREMENT_PRECISION,
        STATE_MEASURE_UNIT,
        STATE_PER_MEASURE_UNIT,
        STATE_IDENTIFIER_UNIT,
        STATE_UNIT_USAGE,
        STATE_CURRENCY_UNIT,
        STATE_INTEGER_WIDTH,
        STATE_NUMBERING_SYSTEM,
        STATE_SCALE
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum StemEnum {
        STEM_COMPACT_SHORT,
        STEM_COMPACT_LONG,
        STEM_SCIENTIFIC,
        STEM_ENGINEERING,
        STEM_NOTATION_SIMPLE,
        STEM_BASE_UNIT,
        STEM_PERCENT,
        STEM_PERMILLE,
        STEM_PERCENT_100,
        STEM_PRECISION_INTEGER,
        STEM_PRECISION_UNLIMITED,
        STEM_PRECISION_CURRENCY_STANDARD,
        STEM_PRECISION_CURRENCY_CASH,
        STEM_ROUNDING_MODE_CEILING,
        STEM_ROUNDING_MODE_FLOOR,
        STEM_ROUNDING_MODE_DOWN,
        STEM_ROUNDING_MODE_UP,
        STEM_ROUNDING_MODE_HALF_EVEN,
        STEM_ROUNDING_MODE_HALF_DOWN,
        STEM_ROUNDING_MODE_HALF_UP,
        STEM_ROUNDING_MODE_UNNECESSARY,
        STEM_INTEGER_WIDTH_TRUNC,
        STEM_GROUP_OFF,
        STEM_GROUP_MIN2,
        STEM_GROUP_AUTO,
        STEM_GROUP_ON_ALIGNED,
        STEM_GROUP_THOUSANDS,
        STEM_LATIN,
        STEM_UNIT_WIDTH_NARROW,
        STEM_UNIT_WIDTH_SHORT,
        STEM_UNIT_WIDTH_FULL_NAME,
        STEM_UNIT_WIDTH_ISO_CODE,
        STEM_UNIT_WIDTH_FORMAL,
        STEM_UNIT_WIDTH_VARIANT,
        STEM_UNIT_WIDTH_HIDDEN,
        STEM_SIGN_AUTO,
        STEM_SIGN_ALWAYS,
        STEM_SIGN_NEVER,
        STEM_SIGN_ACCOUNTING,
        STEM_SIGN_ACCOUNTING_ALWAYS,
        STEM_SIGN_EXCEPT_ZERO,
        STEM_SIGN_ACCOUNTING_EXCEPT_ZERO,
        STEM_SIGN_NEGATIVE,
        STEM_SIGN_ACCOUNTING_NEGATIVE,
        STEM_DECIMAL_AUTO,
        STEM_DECIMAL_ALWAYS,
        STEM_PRECISION_INCREMENT,
        STEM_MEASURE_UNIT,
        STEM_PER_MEASURE_UNIT,
        STEM_UNIT,
        STEM_UNIT_USAGE,
        STEM_CURRENCY,
        STEM_INTEGER_WIDTH,
        STEM_NUMBERING_SYSTEM,
        STEM_SCALE
    }

    NumberSkeletonImpl() {
    }

    static boolean isWildcardChar(char c) {
        return c == '*' || c == '+';
    }

    static String buildStemTrie() {
        CharsTrieBuilder b = new CharsTrieBuilder();
        b.add("compact-short", StemEnum.STEM_COMPACT_SHORT.ordinal());
        b.add("compact-long", StemEnum.STEM_COMPACT_LONG.ordinal());
        b.add("scientific", StemEnum.STEM_SCIENTIFIC.ordinal());
        b.add("engineering", StemEnum.STEM_ENGINEERING.ordinal());
        b.add("notation-simple", StemEnum.STEM_NOTATION_SIMPLE.ordinal());
        b.add("base-unit", StemEnum.STEM_BASE_UNIT.ordinal());
        b.add("percent", StemEnum.STEM_PERCENT.ordinal());
        b.add("permille", StemEnum.STEM_PERMILLE.ordinal());
        b.add("precision-integer", StemEnum.STEM_PRECISION_INTEGER.ordinal());
        b.add("precision-unlimited", StemEnum.STEM_PRECISION_UNLIMITED.ordinal());
        b.add("precision-currency-standard", StemEnum.STEM_PRECISION_CURRENCY_STANDARD.ordinal());
        b.add("precision-currency-cash", StemEnum.STEM_PRECISION_CURRENCY_CASH.ordinal());
        b.add("rounding-mode-ceiling", StemEnum.STEM_ROUNDING_MODE_CEILING.ordinal());
        b.add("rounding-mode-floor", StemEnum.STEM_ROUNDING_MODE_FLOOR.ordinal());
        b.add("rounding-mode-down", StemEnum.STEM_ROUNDING_MODE_DOWN.ordinal());
        b.add("rounding-mode-up", StemEnum.STEM_ROUNDING_MODE_UP.ordinal());
        b.add("rounding-mode-half-even", StemEnum.STEM_ROUNDING_MODE_HALF_EVEN.ordinal());
        b.add("rounding-mode-half-down", StemEnum.STEM_ROUNDING_MODE_HALF_DOWN.ordinal());
        b.add("rounding-mode-half-up", StemEnum.STEM_ROUNDING_MODE_HALF_UP.ordinal());
        b.add("rounding-mode-unnecessary", StemEnum.STEM_ROUNDING_MODE_UNNECESSARY.ordinal());
        b.add("integer-width-trunc", StemEnum.STEM_INTEGER_WIDTH_TRUNC.ordinal());
        b.add("group-off", StemEnum.STEM_GROUP_OFF.ordinal());
        b.add("group-min2", StemEnum.STEM_GROUP_MIN2.ordinal());
        b.add("group-auto", StemEnum.STEM_GROUP_AUTO.ordinal());
        b.add("group-on-aligned", StemEnum.STEM_GROUP_ON_ALIGNED.ordinal());
        b.add("group-thousands", StemEnum.STEM_GROUP_THOUSANDS.ordinal());
        b.add("latin", StemEnum.STEM_LATIN.ordinal());
        b.add("unit-width-narrow", StemEnum.STEM_UNIT_WIDTH_NARROW.ordinal());
        b.add("unit-width-short", StemEnum.STEM_UNIT_WIDTH_SHORT.ordinal());
        b.add("unit-width-full-name", StemEnum.STEM_UNIT_WIDTH_FULL_NAME.ordinal());
        b.add("unit-width-iso-code", StemEnum.STEM_UNIT_WIDTH_ISO_CODE.ordinal());
        b.add("unit-width-formal", StemEnum.STEM_UNIT_WIDTH_FORMAL.ordinal());
        b.add("unit-width-variant", StemEnum.STEM_UNIT_WIDTH_VARIANT.ordinal());
        b.add("unit-width-hidden", StemEnum.STEM_UNIT_WIDTH_HIDDEN.ordinal());
        b.add("sign-auto", StemEnum.STEM_SIGN_AUTO.ordinal());
        b.add("sign-always", StemEnum.STEM_SIGN_ALWAYS.ordinal());
        b.add("sign-never", StemEnum.STEM_SIGN_NEVER.ordinal());
        b.add("sign-accounting", StemEnum.STEM_SIGN_ACCOUNTING.ordinal());
        b.add("sign-accounting-always", StemEnum.STEM_SIGN_ACCOUNTING_ALWAYS.ordinal());
        b.add("sign-except-zero", StemEnum.STEM_SIGN_EXCEPT_ZERO.ordinal());
        b.add("sign-accounting-except-zero", StemEnum.STEM_SIGN_ACCOUNTING_EXCEPT_ZERO.ordinal());
        b.add("sign-negative", StemEnum.STEM_SIGN_NEGATIVE.ordinal());
        b.add("sign-accounting-negative", StemEnum.STEM_SIGN_ACCOUNTING_NEGATIVE.ordinal());
        b.add("decimal-auto", StemEnum.STEM_DECIMAL_AUTO.ordinal());
        b.add("decimal-always", StemEnum.STEM_DECIMAL_ALWAYS.ordinal());
        b.add("precision-increment", StemEnum.STEM_PRECISION_INCREMENT.ordinal());
        b.add("measure-unit", StemEnum.STEM_MEASURE_UNIT.ordinal());
        b.add("per-measure-unit", StemEnum.STEM_PER_MEASURE_UNIT.ordinal());
        b.add("unit", StemEnum.STEM_UNIT.ordinal());
        b.add("usage", StemEnum.STEM_UNIT_USAGE.ordinal());
        b.add("currency", StemEnum.STEM_CURRENCY.ordinal());
        b.add("integer-width", StemEnum.STEM_INTEGER_WIDTH.ordinal());
        b.add("numbering-system", StemEnum.STEM_NUMBERING_SYSTEM.ordinal());
        b.add("scale", StemEnum.STEM_SCALE.ordinal());
        b.add("K", StemEnum.STEM_COMPACT_SHORT.ordinal());
        b.add("KK", StemEnum.STEM_COMPACT_LONG.ordinal());
        b.add("%", StemEnum.STEM_PERCENT.ordinal());
        b.add("%x100", StemEnum.STEM_PERCENT_100.ordinal());
        b.add(",_", StemEnum.STEM_GROUP_OFF.ordinal());
        b.add(",?", StemEnum.STEM_GROUP_MIN2.ordinal());
        b.add(",!", StemEnum.STEM_GROUP_ON_ALIGNED.ordinal());
        b.add("+!", StemEnum.STEM_SIGN_ALWAYS.ordinal());
        b.add("+_", StemEnum.STEM_SIGN_NEVER.ordinal());
        b.add("()", StemEnum.STEM_SIGN_ACCOUNTING.ordinal());
        b.add("()!", StemEnum.STEM_SIGN_ACCOUNTING_ALWAYS.ordinal());
        b.add("+?", StemEnum.STEM_SIGN_EXCEPT_ZERO.ordinal());
        b.add("()?", StemEnum.STEM_SIGN_ACCOUNTING_EXCEPT_ZERO.ordinal());
        b.add("+-", StemEnum.STEM_SIGN_NEGATIVE.ordinal());
        b.add("()-", StemEnum.STEM_SIGN_ACCOUNTING_NEGATIVE.ordinal());
        return b.buildCharSequence(StringTrieBuilder.Option.FAST).toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class StemToObject {
        StemToObject() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Notation notation(StemEnum stem) {
            switch (stem) {
                case STEM_COMPACT_SHORT:
                    return Notation.compactShort();
                case STEM_COMPACT_LONG:
                    return Notation.compactLong();
                case STEM_SCIENTIFIC:
                    return Notation.scientific();
                case STEM_ENGINEERING:
                    return Notation.engineering();
                case STEM_NOTATION_SIMPLE:
                    return Notation.simple();
                default:
                    throw new AssertionError();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static MeasureUnit unit(StemEnum stem) {
            switch (stem.ordinal()) {
                case 5:
                    return NoUnit.BASE;
                case 6:
                    return NoUnit.PERCENT;
                case 7:
                    return NoUnit.PERMILLE;
                default:
                    throw new AssertionError();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Precision precision(StemEnum stem) {
            switch (stem.ordinal()) {
                case 9:
                    return Precision.integer();
                case 10:
                    return Precision.unlimited();
                case 11:
                    return Precision.currency(Currency.CurrencyUsage.STANDARD);
                case 12:
                    return Precision.currency(Currency.CurrencyUsage.CASH);
                default:
                    throw new AssertionError();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static RoundingMode roundingMode(StemEnum stem) {
            switch (stem.ordinal()) {
                case 13:
                    return RoundingMode.CEILING;
                case 14:
                    return RoundingMode.FLOOR;
                case 15:
                    return RoundingMode.DOWN;
                case 16:
                    return RoundingMode.UP;
                case 17:
                    return RoundingMode.HALF_EVEN;
                case 18:
                    return RoundingMode.HALF_DOWN;
                case 19:
                    return RoundingMode.HALF_UP;
                case 20:
                    return RoundingMode.UNNECESSARY;
                default:
                    throw new AssertionError();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static NumberFormatter.GroupingStrategy groupingStrategy(StemEnum stem) {
            switch (stem.ordinal()) {
                case 22:
                    return NumberFormatter.GroupingStrategy.OFF;
                case 23:
                    return NumberFormatter.GroupingStrategy.MIN2;
                case 24:
                    return NumberFormatter.GroupingStrategy.AUTO;
                case 25:
                    return NumberFormatter.GroupingStrategy.ON_ALIGNED;
                case 26:
                    return NumberFormatter.GroupingStrategy.THOUSANDS;
                default:
                    return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static NumberFormatter.UnitWidth unitWidth(StemEnum stem) {
            switch (stem.ordinal()) {
                case 28:
                    return NumberFormatter.UnitWidth.NARROW;
                case 29:
                    return NumberFormatter.UnitWidth.SHORT;
                case 30:
                    return NumberFormatter.UnitWidth.FULL_NAME;
                case 31:
                    return NumberFormatter.UnitWidth.ISO_CODE;
                case 32:
                    return NumberFormatter.UnitWidth.FORMAL;
                case 33:
                    return NumberFormatter.UnitWidth.VARIANT;
                case 34:
                    return NumberFormatter.UnitWidth.HIDDEN;
                default:
                    return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static NumberFormatter.SignDisplay signDisplay(StemEnum stem) {
            switch (stem.ordinal()) {
                case 35:
                    return NumberFormatter.SignDisplay.AUTO;
                case 36:
                    return NumberFormatter.SignDisplay.ALWAYS;
                case 37:
                    return NumberFormatter.SignDisplay.NEVER;
                case 38:
                    return NumberFormatter.SignDisplay.ACCOUNTING;
                case 39:
                    return NumberFormatter.SignDisplay.ACCOUNTING_ALWAYS;
                case 40:
                    return NumberFormatter.SignDisplay.EXCEPT_ZERO;
                case 41:
                    return NumberFormatter.SignDisplay.ACCOUNTING_EXCEPT_ZERO;
                case 42:
                    return NumberFormatter.SignDisplay.NEGATIVE;
                case 43:
                    return NumberFormatter.SignDisplay.ACCOUNTING_NEGATIVE;
                default:
                    return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static NumberFormatter.DecimalSeparatorDisplay decimalSeparatorDisplay(StemEnum stem) {
            switch (stem.ordinal()) {
                case 44:
                    return NumberFormatter.DecimalSeparatorDisplay.AUTO;
                case 45:
                    return NumberFormatter.DecimalSeparatorDisplay.ALWAYS;
                default:
                    return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class EnumToStemString {
        EnumToStemString() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void roundingMode(RoundingMode value, StringBuilder sb) {
            switch (AnonymousClass2.$SwitchMap$java$math$RoundingMode[value.ordinal()]) {
                case 1:
                    sb.append("rounding-mode-ceiling");
                    return;
                case 2:
                    sb.append("rounding-mode-floor");
                    return;
                case 3:
                    sb.append("rounding-mode-down");
                    return;
                case 4:
                    sb.append("rounding-mode-up");
                    return;
                case 5:
                    sb.append("rounding-mode-half-even");
                    return;
                case 6:
                    sb.append("rounding-mode-half-down");
                    return;
                case 7:
                    sb.append("rounding-mode-half-up");
                    return;
                case 8:
                    sb.append("rounding-mode-unnecessary");
                    return;
                default:
                    throw new AssertionError();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void groupingStrategy(NumberFormatter.GroupingStrategy value, StringBuilder sb) {
            switch (value) {
                case OFF:
                    sb.append("group-off");
                    return;
                case MIN2:
                    sb.append("group-min2");
                    return;
                case AUTO:
                    sb.append("group-auto");
                    return;
                case ON_ALIGNED:
                    sb.append("group-on-aligned");
                    return;
                case THOUSANDS:
                    sb.append("group-thousands");
                    return;
                default:
                    throw new AssertionError();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void unitWidth(NumberFormatter.UnitWidth value, StringBuilder sb) {
            switch (value) {
                case NARROW:
                    sb.append("unit-width-narrow");
                    return;
                case SHORT:
                    sb.append("unit-width-short");
                    return;
                case FULL_NAME:
                    sb.append("unit-width-full-name");
                    return;
                case ISO_CODE:
                    sb.append("unit-width-iso-code");
                    return;
                case FORMAL:
                    sb.append("unit-width-formal");
                    return;
                case VARIANT:
                    sb.append("unit-width-variant");
                    return;
                case HIDDEN:
                    sb.append("unit-width-hidden");
                    return;
                default:
                    throw new AssertionError();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void signDisplay(NumberFormatter.SignDisplay value, StringBuilder sb) {
            switch (value) {
                case AUTO:
                    sb.append("sign-auto");
                    return;
                case ALWAYS:
                    sb.append("sign-always");
                    return;
                case NEVER:
                    sb.append("sign-never");
                    return;
                case ACCOUNTING:
                    sb.append("sign-accounting");
                    return;
                case ACCOUNTING_ALWAYS:
                    sb.append("sign-accounting-always");
                    return;
                case EXCEPT_ZERO:
                    sb.append("sign-except-zero");
                    return;
                case ACCOUNTING_EXCEPT_ZERO:
                    sb.append("sign-accounting-except-zero");
                    return;
                case NEGATIVE:
                    sb.append("sign-negative");
                    return;
                case ACCOUNTING_NEGATIVE:
                    sb.append("sign-accounting-negative");
                    return;
                default:
                    throw new AssertionError();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void decimalSeparatorDisplay(NumberFormatter.DecimalSeparatorDisplay value, StringBuilder sb) {
            switch (value) {
                case AUTO:
                    sb.append("decimal-auto");
                    return;
                case ALWAYS:
                    sb.append("decimal-always");
                    return;
                default:
                    throw new AssertionError();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.icu.number.NumberSkeletonImpl$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$java$math$RoundingMode;

        static {
            try {
                $SwitchMap$android$icu$number$NumberFormatter$DecimalSeparatorDisplay[NumberFormatter.DecimalSeparatorDisplay.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$DecimalSeparatorDisplay[NumberFormatter.DecimalSeparatorDisplay.ALWAYS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $SwitchMap$android$icu$number$NumberFormatter$SignDisplay = new int[NumberFormatter.SignDisplay.values().length];
            try {
                $SwitchMap$android$icu$number$NumberFormatter$SignDisplay[NumberFormatter.SignDisplay.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$SignDisplay[NumberFormatter.SignDisplay.ALWAYS.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$SignDisplay[NumberFormatter.SignDisplay.NEVER.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$SignDisplay[NumberFormatter.SignDisplay.ACCOUNTING.ordinal()] = 4;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$SignDisplay[NumberFormatter.SignDisplay.ACCOUNTING_ALWAYS.ordinal()] = 5;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$SignDisplay[NumberFormatter.SignDisplay.EXCEPT_ZERO.ordinal()] = 6;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$SignDisplay[NumberFormatter.SignDisplay.ACCOUNTING_EXCEPT_ZERO.ordinal()] = 7;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$SignDisplay[NumberFormatter.SignDisplay.NEGATIVE.ordinal()] = 8;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$SignDisplay[NumberFormatter.SignDisplay.ACCOUNTING_NEGATIVE.ordinal()] = 9;
            } catch (NoSuchFieldError e11) {
            }
            $SwitchMap$android$icu$number$NumberFormatter$UnitWidth = new int[NumberFormatter.UnitWidth.values().length];
            try {
                $SwitchMap$android$icu$number$NumberFormatter$UnitWidth[NumberFormatter.UnitWidth.NARROW.ordinal()] = 1;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$UnitWidth[NumberFormatter.UnitWidth.SHORT.ordinal()] = 2;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$UnitWidth[NumberFormatter.UnitWidth.FULL_NAME.ordinal()] = 3;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$UnitWidth[NumberFormatter.UnitWidth.ISO_CODE.ordinal()] = 4;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$UnitWidth[NumberFormatter.UnitWidth.FORMAL.ordinal()] = 5;
            } catch (NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$UnitWidth[NumberFormatter.UnitWidth.VARIANT.ordinal()] = 6;
            } catch (NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$UnitWidth[NumberFormatter.UnitWidth.HIDDEN.ordinal()] = 7;
            } catch (NoSuchFieldError e18) {
            }
            $SwitchMap$android$icu$number$NumberFormatter$GroupingStrategy = new int[NumberFormatter.GroupingStrategy.values().length];
            try {
                $SwitchMap$android$icu$number$NumberFormatter$GroupingStrategy[NumberFormatter.GroupingStrategy.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError e19) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$GroupingStrategy[NumberFormatter.GroupingStrategy.MIN2.ordinal()] = 2;
            } catch (NoSuchFieldError e20) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$GroupingStrategy[NumberFormatter.GroupingStrategy.AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError e21) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$GroupingStrategy[NumberFormatter.GroupingStrategy.ON_ALIGNED.ordinal()] = 4;
            } catch (NoSuchFieldError e22) {
            }
            try {
                $SwitchMap$android$icu$number$NumberFormatter$GroupingStrategy[NumberFormatter.GroupingStrategy.THOUSANDS.ordinal()] = 5;
            } catch (NoSuchFieldError e23) {
            }
            $SwitchMap$java$math$RoundingMode = new int[RoundingMode.values().length];
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.CEILING.ordinal()] = 1;
            } catch (NoSuchFieldError e24) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError e25) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.DOWN.ordinal()] = 3;
            } catch (NoSuchFieldError e26) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError e27) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_EVEN.ordinal()] = 5;
            } catch (NoSuchFieldError e28) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError e29) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError e30) {
            }
            try {
                $SwitchMap$java$math$RoundingMode[RoundingMode.UNNECESSARY.ordinal()] = 8;
            } catch (NoSuchFieldError e31) {
            }
        }
    }

    public static UnlocalizedNumberFormatter getOrCreate(String skeletonString) {
        return cache.getInstance(skeletonString, null);
    }

    public static UnlocalizedNumberFormatter create(String skeletonString) {
        MacroProps macros = parseSkeleton(skeletonString);
        return NumberFormatter.with().macros(macros);
    }

    public static String generate(MacroProps macros) {
        StringBuilder sb = new StringBuilder();
        generateSkeleton(macros, sb);
        return sb.toString();
    }

    private static MacroProps parseSkeleton(String skeletonString) {
        String skeletonString2 = skeletonString + Padder.FALLBACK_PADDING_STRING;
        MacroProps macros = new MacroProps();
        StringSegment segment = new StringSegment(skeletonString2, false);
        CharsTrie stemTrie = new CharsTrie(SERIALIZED_STEM_TRIE, 0);
        ParseState stem = ParseState.STATE_NULL;
        int offset = 0;
        while (offset < segment.length()) {
            int cp = segment.codePointAt(offset);
            boolean isTokenSeparator = PatternProps.isWhiteSpace(cp);
            boolean isOptionSeparator = cp == 47;
            if (!isTokenSeparator && !isOptionSeparator) {
                offset += Character.charCount(cp);
                if (stem == ParseState.STATE_NULL) {
                    stemTrie.nextForCodePoint(cp);
                }
            } else {
                if (offset != 0) {
                    segment.setLength(offset);
                    if (stem == ParseState.STATE_NULL) {
                        stem = parseStem(segment, stemTrie, macros);
                        stemTrie.reset();
                    } else {
                        stem = parseOption(stem, segment, macros);
                    }
                    segment.resetLength();
                    segment.adjustOffset(offset);
                    offset = 0;
                } else if (stem != ParseState.STATE_NULL) {
                    segment.setLength(Character.charCount(cp));
                    throw new SkeletonSyntaxException("Unexpected separator character", segment);
                }
                if (isOptionSeparator && stem == ParseState.STATE_NULL) {
                    segment.setLength(Character.charCount(cp));
                    throw new SkeletonSyntaxException("Unexpected option separator", segment);
                }
                if (isTokenSeparator && stem != ParseState.STATE_NULL) {
                    switch (stem.ordinal()) {
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            segment.setLength(Character.charCount(cp));
                            throw new SkeletonSyntaxException("Stem requires an option", segment);
                        default:
                            stem = ParseState.STATE_NULL;
                            break;
                    }
                }
                segment.adjustOffset(Character.charCount(cp));
            }
        }
        return macros;
    }

    private static ParseState parseStem(StringSegment segment, CharsTrie stemTrie, MacroProps macros) {
        switch (segment.charAt(0)) {
            case '.':
                checkNull(macros.precision, segment);
                BlueprintHelpers.parseFractionStem(segment, macros);
                return ParseState.STATE_FRACTION_PRECISION;
            case '0':
                checkNull(macros.integerWidth, segment);
                BlueprintHelpers.parseIntegerStem(segment, macros);
                return ParseState.STATE_NULL;
            case '@':
                checkNull(macros.precision, segment);
                BlueprintHelpers.parseDigitsStem(segment, macros);
                return ParseState.STATE_PRECISION;
            case 'E':
                checkNull(macros.notation, segment);
                BlueprintHelpers.parseScientificStem(segment, macros);
                return ParseState.STATE_NULL;
            default:
                BytesTrie.Result stemResult = stemTrie.current();
                if (stemResult != BytesTrie.Result.INTERMEDIATE_VALUE && stemResult != BytesTrie.Result.FINAL_VALUE) {
                    throw new SkeletonSyntaxException("Unknown stem", segment);
                }
                StemEnum stem = STEM_ENUM_VALUES[stemTrie.getValue()];
                switch (stem) {
                    case STEM_COMPACT_SHORT:
                    case STEM_COMPACT_LONG:
                    case STEM_SCIENTIFIC:
                    case STEM_ENGINEERING:
                    case STEM_NOTATION_SIMPLE:
                        checkNull(macros.notation, segment);
                        macros.notation = StemToObject.notation(stem);
                        switch (stem.ordinal()) {
                            case 2:
                            case 3:
                                return ParseState.STATE_SCIENTIFIC;
                            default:
                                return ParseState.STATE_NULL;
                        }
                    case STEM_BASE_UNIT:
                    case STEM_PERCENT:
                    case STEM_PERMILLE:
                        checkNull(macros.unit, segment);
                        macros.unit = StemToObject.unit(stem);
                        return ParseState.STATE_NULL;
                    case STEM_PERCENT_100:
                        checkNull(macros.scale, segment);
                        checkNull(macros.unit, segment);
                        macros.scale = Scale.powerOfTen(2);
                        macros.unit = NoUnit.PERCENT;
                        return ParseState.STATE_NULL;
                    case STEM_PRECISION_INTEGER:
                    case STEM_PRECISION_UNLIMITED:
                    case STEM_PRECISION_CURRENCY_STANDARD:
                    case STEM_PRECISION_CURRENCY_CASH:
                        checkNull(macros.precision, segment);
                        macros.precision = StemToObject.precision(stem);
                        switch (stem.ordinal()) {
                            case 9:
                                return ParseState.STATE_FRACTION_PRECISION;
                            default:
                                return ParseState.STATE_PRECISION;
                        }
                    case STEM_ROUNDING_MODE_CEILING:
                    case STEM_ROUNDING_MODE_FLOOR:
                    case STEM_ROUNDING_MODE_DOWN:
                    case STEM_ROUNDING_MODE_UP:
                    case STEM_ROUNDING_MODE_HALF_EVEN:
                    case STEM_ROUNDING_MODE_HALF_DOWN:
                    case STEM_ROUNDING_MODE_HALF_UP:
                    case STEM_ROUNDING_MODE_UNNECESSARY:
                        checkNull(macros.roundingMode, segment);
                        macros.roundingMode = StemToObject.roundingMode(stem);
                        return ParseState.STATE_NULL;
                    case STEM_INTEGER_WIDTH_TRUNC:
                        checkNull(macros.integerWidth, segment);
                        macros.integerWidth = IntegerWidth.zeroFillTo(0).truncateAt(0);
                        return ParseState.STATE_NULL;
                    case STEM_GROUP_OFF:
                    case STEM_GROUP_MIN2:
                    case STEM_GROUP_AUTO:
                    case STEM_GROUP_ON_ALIGNED:
                    case STEM_GROUP_THOUSANDS:
                        checkNull(macros.grouping, segment);
                        macros.grouping = StemToObject.groupingStrategy(stem);
                        return ParseState.STATE_NULL;
                    case STEM_LATIN:
                        checkNull(macros.symbols, segment);
                        macros.symbols = NumberingSystem.LATIN;
                        return ParseState.STATE_NULL;
                    case STEM_UNIT_WIDTH_NARROW:
                    case STEM_UNIT_WIDTH_SHORT:
                    case STEM_UNIT_WIDTH_FULL_NAME:
                    case STEM_UNIT_WIDTH_ISO_CODE:
                    case STEM_UNIT_WIDTH_FORMAL:
                    case STEM_UNIT_WIDTH_VARIANT:
                    case STEM_UNIT_WIDTH_HIDDEN:
                        checkNull(macros.unitWidth, segment);
                        macros.unitWidth = StemToObject.unitWidth(stem);
                        return ParseState.STATE_NULL;
                    case STEM_SIGN_AUTO:
                    case STEM_SIGN_ALWAYS:
                    case STEM_SIGN_NEVER:
                    case STEM_SIGN_ACCOUNTING:
                    case STEM_SIGN_ACCOUNTING_ALWAYS:
                    case STEM_SIGN_EXCEPT_ZERO:
                    case STEM_SIGN_ACCOUNTING_EXCEPT_ZERO:
                    case STEM_SIGN_NEGATIVE:
                    case STEM_SIGN_ACCOUNTING_NEGATIVE:
                        checkNull(macros.sign, segment);
                        macros.sign = StemToObject.signDisplay(stem);
                        return ParseState.STATE_NULL;
                    case STEM_DECIMAL_AUTO:
                    case STEM_DECIMAL_ALWAYS:
                        checkNull(macros.decimal, segment);
                        macros.decimal = StemToObject.decimalSeparatorDisplay(stem);
                        return ParseState.STATE_NULL;
                    case STEM_PRECISION_INCREMENT:
                        checkNull(macros.precision, segment);
                        return ParseState.STATE_INCREMENT_PRECISION;
                    case STEM_MEASURE_UNIT:
                        checkNull(macros.unit, segment);
                        return ParseState.STATE_MEASURE_UNIT;
                    case STEM_PER_MEASURE_UNIT:
                        if (macros.unit instanceof Currency) {
                            throw new SkeletonSyntaxException("Duplicated setting", segment);
                        }
                        checkNull(macros.perUnit, segment);
                        return ParseState.STATE_PER_MEASURE_UNIT;
                    case STEM_UNIT:
                        checkNull(macros.unit, segment);
                        checkNull(macros.perUnit, segment);
                        return ParseState.STATE_IDENTIFIER_UNIT;
                    case STEM_UNIT_USAGE:
                        checkNull(macros.usage, segment);
                        return ParseState.STATE_UNIT_USAGE;
                    case STEM_CURRENCY:
                        checkNull(macros.unit, segment);
                        checkNull(macros.perUnit, segment);
                        return ParseState.STATE_CURRENCY_UNIT;
                    case STEM_INTEGER_WIDTH:
                        checkNull(macros.integerWidth, segment);
                        return ParseState.STATE_INTEGER_WIDTH;
                    case STEM_NUMBERING_SYSTEM:
                        checkNull(macros.symbols, segment);
                        return ParseState.STATE_NUMBERING_SYSTEM;
                    case STEM_SCALE:
                        checkNull(macros.scale, segment);
                        return ParseState.STATE_SCALE;
                    default:
                        throw new AssertionError();
                }
        }
    }

    private static ParseState parseOption(ParseState stem, StringSegment segment, MacroProps macros) {
        switch (stem.ordinal()) {
            case 4:
                BlueprintHelpers.parseIncrementOption(segment, macros);
                return ParseState.STATE_PRECISION;
            case 5:
                BlueprintHelpers.parseMeasureUnitOption(segment, macros);
                return ParseState.STATE_NULL;
            case 6:
                BlueprintHelpers.parseMeasurePerUnitOption(segment, macros);
                return ParseState.STATE_NULL;
            case 7:
                BlueprintHelpers.parseIdentifierUnitOption(segment, macros);
                return ParseState.STATE_NULL;
            case 8:
                BlueprintHelpers.parseUnitUsageOption(segment, macros);
                return ParseState.STATE_NULL;
            case 9:
                BlueprintHelpers.parseCurrencyOption(segment, macros);
                return ParseState.STATE_NULL;
            case 10:
                BlueprintHelpers.parseIntegerWidthOption(segment, macros);
                return ParseState.STATE_NULL;
            case 11:
                BlueprintHelpers.parseNumberingSystemOption(segment, macros);
                return ParseState.STATE_NULL;
            case 12:
                BlueprintHelpers.parseScaleOption(segment, macros);
                return ParseState.STATE_NULL;
            default:
                switch (stem.ordinal()) {
                    case 1:
                        if (BlueprintHelpers.parseExponentWidthOption(segment, macros)) {
                            return ParseState.STATE_SCIENTIFIC;
                        }
                        if (BlueprintHelpers.parseExponentSignOption(segment, macros)) {
                            return ParseState.STATE_SCIENTIFIC;
                        }
                        break;
                }
                switch (stem.ordinal()) {
                    case 2:
                        if (BlueprintHelpers.parseFracSigOption(segment, macros)) {
                            return ParseState.STATE_PRECISION;
                        }
                        stem = ParseState.STATE_PRECISION;
                        break;
                }
                switch (stem.ordinal()) {
                    case 3:
                        if (BlueprintHelpers.parseTrailingZeroOption(segment, macros)) {
                            return ParseState.STATE_NULL;
                        }
                        break;
                }
                throw new SkeletonSyntaxException("Invalid option", segment);
        }
    }

    private static void generateSkeleton(MacroProps macros, StringBuilder sb) {
        if (macros.notation != null && GeneratorHelpers.notation(macros, sb)) {
            sb.append(' ');
        }
        if (macros.unit != null && GeneratorHelpers.unit(macros, sb)) {
            sb.append(' ');
        }
        if (macros.usage != null && GeneratorHelpers.usage(macros, sb)) {
            sb.append(' ');
        }
        if (macros.precision != null && GeneratorHelpers.precision(macros, sb)) {
            sb.append(' ');
        }
        if (macros.roundingMode != null && GeneratorHelpers.roundingMode(macros, sb)) {
            sb.append(' ');
        }
        if (macros.grouping != null && GeneratorHelpers.grouping(macros, sb)) {
            sb.append(' ');
        }
        if (macros.integerWidth != null && GeneratorHelpers.integerWidth(macros, sb)) {
            sb.append(' ');
        }
        if (macros.symbols != null && GeneratorHelpers.symbols(macros, sb)) {
            sb.append(' ');
        }
        if (macros.unitWidth != null && GeneratorHelpers.unitWidth(macros, sb)) {
            sb.append(' ');
        }
        if (macros.sign != null && GeneratorHelpers.sign(macros, sb)) {
            sb.append(' ');
        }
        if (macros.decimal != null && GeneratorHelpers.decimal(macros, sb)) {
            sb.append(' ');
        }
        if (macros.scale != null && GeneratorHelpers.scale(macros, sb)) {
            sb.append(' ');
        }
        if (macros.padder != null) {
            throw new UnsupportedOperationException("Cannot generate number skeleton with custom padder");
        }
        if (macros.unitDisplayCase != null && !macros.unitDisplayCase.isEmpty()) {
            throw new UnsupportedOperationException("Cannot generate number skeleton with custom unit display case");
        }
        if (macros.affixProvider != null) {
            throw new UnsupportedOperationException("Cannot generate number skeleton with custom affix provider");
        }
        if (macros.rules != null) {
            throw new UnsupportedOperationException("Cannot generate number skeleton with custom plural rules");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class BlueprintHelpers {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        BlueprintHelpers() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean parseExponentWidthOption(StringSegment segment, MacroProps macros) {
            if (!NumberSkeletonImpl.isWildcardChar(segment.charAt(0))) {
                return false;
            }
            int offset = 1;
            int minExp = 0;
            while (offset < segment.length() && segment.charAt(offset) == 'e') {
                minExp++;
                offset++;
            }
            if (offset < segment.length()) {
                return false;
            }
            macros.notation = ((ScientificNotation) macros.notation).withMinExponentDigits(minExp);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void generateExponentWidthOption(int minExponentDigits, StringBuilder sb) {
            sb.append(NumberSkeletonImpl.WILDCARD_CHAR);
            NumberSkeletonImpl.appendMultiple(sb, 101, minExponentDigits);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean parseExponentSignOption(StringSegment segment, MacroProps macros) {
            NumberFormatter.SignDisplay sign;
            CharsTrie tempStemTrie = new CharsTrie(NumberSkeletonImpl.SERIALIZED_STEM_TRIE, 0);
            BytesTrie.Result result = tempStemTrie.next(segment, 0, segment.length());
            if ((result != BytesTrie.Result.INTERMEDIATE_VALUE && result != BytesTrie.Result.FINAL_VALUE) || (sign = StemToObject.signDisplay(NumberSkeletonImpl.STEM_ENUM_VALUES[tempStemTrie.getValue()])) == null) {
                return false;
            }
            macros.notation = ((ScientificNotation) macros.notation).withExponentSignDisplay(sign);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void parseCurrencyOption(StringSegment segment, MacroProps macros) {
            String currencyCode = segment.subSequence(0, segment.length()).toString();
            try {
                Currency currency = Currency.getInstance(currencyCode);
                macros.unit = currency;
            } catch (IllegalArgumentException e) {
                throw new SkeletonSyntaxException("Invalid currency", segment, e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void generateCurrencyOption(Currency currency, StringBuilder sb) {
            sb.append(currency.getCurrencyCode());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void parseMeasureUnitOption(StringSegment segment, MacroProps macros) {
            int firstHyphen = 0;
            while (firstHyphen < segment.length() && segment.charAt(firstHyphen) != '-') {
                firstHyphen++;
            }
            if (firstHyphen == segment.length()) {
                throw new SkeletonSyntaxException("Invalid measure unit option", segment);
            }
            String type = segment.subSequence(0, firstHyphen).toString();
            String subType = segment.subSequence(firstHyphen + 1, segment.length()).toString();
            Set<MeasureUnit> units = MeasureUnit.getAvailable(type);
            for (MeasureUnit unit : units) {
                if (subType.equals(unit.getSubtype())) {
                    macros.unit = unit;
                    return;
                }
            }
            throw new SkeletonSyntaxException("Unknown measure unit", segment);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void parseMeasurePerUnitOption(StringSegment segment, MacroProps macros) {
            MeasureUnit numerator = macros.unit;
            parseMeasureUnitOption(segment, macros);
            macros.perUnit = macros.unit;
            macros.unit = numerator;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void parseIdentifierUnitOption(StringSegment segment, MacroProps macros) {
            try {
                macros.unit = MeasureUnit.forIdentifier(segment.asString());
            } catch (IllegalArgumentException e) {
                throw new SkeletonSyntaxException("Invalid unit stem", segment);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void parseUnitUsageOption(StringSegment segment, MacroProps macros) {
            macros.usage = segment.asString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void parseFractionStem(StringSegment segment, MacroProps macros) {
            int maxFrac;
            int offset = 1;
            int minFrac = 0;
            while (offset < segment.length() && segment.charAt(offset) == '0') {
                minFrac++;
                offset++;
            }
            if (offset < segment.length()) {
                if (NumberSkeletonImpl.isWildcardChar(segment.charAt(offset))) {
                    maxFrac = -1;
                    offset++;
                } else {
                    maxFrac = minFrac;
                    while (offset < segment.length() && segment.charAt(offset) == '#') {
                        maxFrac++;
                        offset++;
                    }
                }
            } else {
                maxFrac = minFrac;
            }
            if (offset < segment.length()) {
                throw new SkeletonSyntaxException("Invalid fraction stem", segment);
            }
            if (maxFrac == -1) {
                if (minFrac == 0) {
                    macros.precision = Precision.unlimited();
                    return;
                } else {
                    macros.precision = Precision.minFraction(minFrac);
                    return;
                }
            }
            macros.precision = Precision.minMaxFraction(minFrac, maxFrac);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void generateFractionStem(int minFrac, int maxFrac, StringBuilder sb) {
            if (minFrac == 0 && maxFrac == 0) {
                sb.append("precision-integer");
                return;
            }
            sb.append('.');
            NumberSkeletonImpl.appendMultiple(sb, 48, minFrac);
            if (maxFrac == -1) {
                sb.append(NumberSkeletonImpl.WILDCARD_CHAR);
            } else {
                NumberSkeletonImpl.appendMultiple(sb, 35, maxFrac - minFrac);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void parseDigitsStem(StringSegment segment, MacroProps macros) {
            int maxSig;
            int offset = 0;
            int minSig = 0;
            while (offset < segment.length() && segment.charAt(offset) == '@') {
                minSig++;
                offset++;
            }
            if (offset < segment.length()) {
                if (NumberSkeletonImpl.isWildcardChar(segment.charAt(offset))) {
                    maxSig = -1;
                    offset++;
                } else {
                    maxSig = minSig;
                    while (offset < segment.length() && segment.charAt(offset) == '#') {
                        maxSig++;
                        offset++;
                    }
                }
            } else {
                maxSig = minSig;
            }
            if (offset < segment.length()) {
                throw new SkeletonSyntaxException("Invalid significant digits stem", segment);
            }
            if (maxSig == -1) {
                macros.precision = Precision.minSignificantDigits(minSig);
            } else {
                macros.precision = Precision.minMaxSignificantDigits(minSig, maxSig);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void generateDigitsStem(int minSig, int maxSig, StringBuilder sb) {
            NumberSkeletonImpl.appendMultiple(sb, 64, minSig);
            if (maxSig == -1) {
                sb.append(NumberSkeletonImpl.WILDCARD_CHAR);
            } else {
                NumberSkeletonImpl.appendMultiple(sb, 35, maxSig - minSig);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
        
            if (r6.length() != r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
        
            if (r6.length() != r0) goto L10;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void parseScientificStem(android.icu.impl.StringSegment r6, android.icu.impl.number.MacroProps r7) {
            /*
                r0 = 1
                int r1 = r6.length()
                if (r1 == r0) goto L79
                r1 = 0
                char r2 = r6.charAt(r0)
                r3 = 69
                if (r2 != r3) goto L1c
                r1 = 1
                int r0 = r0 + 1
                int r2 = r6.length()
                if (r2 == r0) goto L1b
                goto L1c
            L1b:
                goto L7a
            L1c:
                android.icu.number.NumberFormatter$SignDisplay r2 = android.icu.number.NumberFormatter.SignDisplay.AUTO
                char r3 = r6.charAt(r0)
                r4 = 43
                if (r3 != r4) goto L4e
                int r0 = r0 + 1
                int r3 = r6.length()
                if (r3 == r0) goto L4d
                char r3 = r6.charAt(r0)
                r4 = 33
                if (r3 != r4) goto L39
                android.icu.number.NumberFormatter$SignDisplay r2 = android.icu.number.NumberFormatter.SignDisplay.ALWAYS
                goto L43
            L39:
                char r3 = r6.charAt(r0)
                r4 = 63
                if (r3 != r4) goto L7a
                android.icu.number.NumberFormatter$SignDisplay r2 = android.icu.number.NumberFormatter.SignDisplay.EXCEPT_ZERO
            L43:
                int r0 = r0 + 1
                int r3 = r6.length()
                if (r3 == r0) goto L4c
                goto L4e
            L4c:
                goto L7a
            L4d:
                goto L7a
            L4e:
                r3 = 0
            L4f:
                int r4 = r6.length()
                if (r0 >= r4) goto L63
                char r4 = r6.charAt(r0)
                r5 = 48
                if (r4 != r5) goto L62
                int r3 = r3 + 1
                int r0 = r0 + 1
                goto L4f
            L62:
                goto L7a
            L63:
                if (r1 == 0) goto L6a
                android.icu.number.ScientificNotation r4 = android.icu.number.Notation.engineering()
                goto L6e
            L6a:
                android.icu.number.ScientificNotation r4 = android.icu.number.Notation.scientific()
            L6e:
                android.icu.number.ScientificNotation r4 = r4.withExponentSignDisplay(r2)
                android.icu.number.ScientificNotation r4 = r4.withMinExponentDigits(r3)
                r7.notation = r4
                return
            L79:
            L7a:
                android.icu.number.SkeletonSyntaxException r0 = new android.icu.number.SkeletonSyntaxException
                java.lang.String r1 = "Invalid scientific stem"
                r0.<init>(r1, r6)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: android.icu.number.NumberSkeletonImpl.BlueprintHelpers.parseScientificStem(android.icu.impl.StringSegment, android.icu.impl.number.MacroProps):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void parseIntegerStem(StringSegment segment, MacroProps macros) {
            int offset = 1;
            while (true) {
                if (offset >= segment.length()) {
                    break;
                }
                if (segment.charAt(offset) == '0') {
                    offset++;
                } else {
                    offset--;
                    break;
                }
            }
            if (offset < segment.length()) {
                throw new SkeletonSyntaxException("Invalid integer stem", segment);
            }
            macros.integerWidth = IntegerWidth.zeroFillTo(offset);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean parseFracSigOption(StringSegment segment, MacroProps macros) {
            int maxSig;
            NumberFormatter.RoundingPriority priority;
            if (segment.charAt(0) != '@') {
                return false;
            }
            int offset = 0;
            int minSig = 0;
            while (offset < segment.length() && segment.charAt(offset) == '@') {
                minSig++;
                offset++;
            }
            if (offset < segment.length()) {
                if (NumberSkeletonImpl.isWildcardChar(segment.charAt(offset))) {
                    maxSig = -1;
                    offset++;
                } else {
                    maxSig = minSig;
                    while (offset < segment.length() && segment.charAt(offset) == '#') {
                        maxSig++;
                        offset++;
                    }
                }
            } else {
                maxSig = minSig;
            }
            FractionPrecision oldRounder = (FractionPrecision) macros.precision;
            if (offset < segment.length()) {
                if (maxSig == -1) {
                    throw new SkeletonSyntaxException("Invalid digits option: Wildcard character not allowed with the priority annotation", segment);
                }
                if (segment.codePointAt(offset) == 114) {
                    priority = NumberFormatter.RoundingPriority.RELAXED;
                    offset++;
                } else if (segment.codePointAt(offset) == 115) {
                    priority = NumberFormatter.RoundingPriority.STRICT;
                    offset++;
                } else {
                    priority = NumberFormatter.RoundingPriority.RELAXED;
                }
                if (offset < segment.length()) {
                    throw new SkeletonSyntaxException("Invalid digits option for fraction rounder", segment);
                }
                macros.precision = oldRounder.withSignificantDigits(minSig, maxSig, priority);
            } else if (maxSig == -1) {
                macros.precision = oldRounder.withMinDigits(minSig);
            } else if (minSig == 1) {
                macros.precision = oldRounder.withMaxDigits(maxSig);
            } else {
                throw new SkeletonSyntaxException("Invalid digits option: Priority annotation required", segment);
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean parseTrailingZeroOption(StringSegment segment, MacroProps macros) {
            if (segment.contentEquals("w")) {
                macros.precision = macros.precision.trailingZeroDisplay(NumberFormatter.TrailingZeroDisplay.HIDE_IF_WHOLE);
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void parseIncrementOption(StringSegment segment, MacroProps macros) {
            String str = segment.subSequence(0, segment.length()).toString();
            try {
                BigDecimal increment = new BigDecimal(str);
                macros.precision = Precision.increment(increment);
            } catch (NumberFormatException e) {
                throw new SkeletonSyntaxException("Invalid rounding increment", segment, e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void generateIncrementOption(BigDecimal increment, StringBuilder sb) {
            sb.append(increment.toPlainString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void parseIntegerWidthOption(StringSegment segment, MacroProps macros) {
            int maxInt;
            int offset = 0;
            int minInt = 0;
            if (NumberSkeletonImpl.isWildcardChar(segment.charAt(0))) {
                maxInt = -1;
                offset = 0 + 1;
            } else {
                maxInt = 0;
            }
            while (offset < segment.length() && maxInt != -1 && segment.charAt(offset) == '#') {
                maxInt++;
                offset++;
            }
            if (offset < segment.length()) {
                while (offset < segment.length() && segment.charAt(offset) == '0') {
                    minInt++;
                    offset++;
                }
            }
            if (maxInt != -1) {
                maxInt += minInt;
            }
            if (offset < segment.length()) {
                throw new SkeletonSyntaxException("Invalid integer width stem", segment);
            }
            if (maxInt == -1) {
                macros.integerWidth = IntegerWidth.zeroFillTo(minInt);
            } else {
                macros.integerWidth = IntegerWidth.zeroFillTo(minInt).truncateAt(maxInt);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void generateIntegerWidthOption(int minInt, int maxInt, StringBuilder sb) {
            if (maxInt == -1) {
                sb.append(NumberSkeletonImpl.WILDCARD_CHAR);
            } else {
                NumberSkeletonImpl.appendMultiple(sb, 35, maxInt - minInt);
            }
            NumberSkeletonImpl.appendMultiple(sb, 48, minInt);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void parseNumberingSystemOption(StringSegment segment, MacroProps macros) {
            String nsName = segment.subSequence(0, segment.length()).toString();
            NumberingSystem ns = NumberingSystem.getInstanceByName(nsName);
            if (ns == null) {
                throw new SkeletonSyntaxException("Unknown numbering system", segment);
            }
            macros.symbols = ns;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void generateNumberingSystemOption(NumberingSystem ns, StringBuilder sb) {
            sb.append(ns.getName());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void parseScaleOption(StringSegment segment, MacroProps macros) {
            String str = segment.subSequence(0, segment.length()).toString();
            try {
                BigDecimal bd = new BigDecimal(str);
                macros.scale = Scale.byBigDecimal(bd);
            } catch (NumberFormatException e) {
                throw new SkeletonSyntaxException("Invalid scale", segment, e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void generateScaleOption(Scale scale, StringBuilder sb) {
            BigDecimal bd = scale.arbitrary;
            if (bd == null) {
                bd = BigDecimal.ONE;
            }
            sb.append(bd.scaleByPowerOfTen(scale.magnitude).toPlainString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static final class GeneratorHelpers {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        GeneratorHelpers() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean notation(MacroProps macros, StringBuilder sb) {
            if (macros.notation instanceof CompactNotation) {
                if (macros.notation == Notation.compactLong()) {
                    sb.append("compact-long");
                    return true;
                }
                if (macros.notation == Notation.compactShort()) {
                    sb.append("compact-short");
                    return true;
                }
                throw new UnsupportedOperationException("Cannot generate number skeleton with custom compact data");
            }
            if (macros.notation instanceof ScientificNotation) {
                ScientificNotation impl = (ScientificNotation) macros.notation;
                if (impl.engineeringInterval == 3) {
                    sb.append("engineering");
                } else {
                    sb.append("scientific");
                }
                if (impl.minExponentDigits > 1) {
                    sb.append('/');
                    BlueprintHelpers.generateExponentWidthOption(impl.minExponentDigits, sb);
                }
                if (impl.exponentSignDisplay != NumberFormatter.SignDisplay.AUTO) {
                    sb.append('/');
                    EnumToStemString.signDisplay(impl.exponentSignDisplay, sb);
                }
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean unit(MacroProps macros, StringBuilder sb) {
            MeasureUnit unit = macros.unit;
            if (macros.perUnit != null) {
                if ((macros.unit instanceof Currency) || (macros.perUnit instanceof Currency)) {
                    throw new UnsupportedOperationException("Cannot generate number skeleton with currency unit and per-unit");
                }
                unit = unit.product(macros.perUnit.reciprocal());
            }
            if (unit instanceof Currency) {
                sb.append("currency/");
                BlueprintHelpers.generateCurrencyOption((Currency) unit, sb);
                return true;
            }
            if (unit.equals(MeasureUnit.PERCENT)) {
                sb.append("percent");
                return true;
            }
            if (unit.equals(MeasureUnit.PERMILLE)) {
                sb.append("permille");
                return true;
            }
            sb.append("unit/");
            sb.append(unit.getIdentifier());
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean usage(MacroProps macros, StringBuilder sb) {
            if (macros.usage != null && macros.usage.length() > 0) {
                sb.append("usage/");
                sb.append(macros.usage);
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean precision(MacroProps macros, StringBuilder sb) {
            if (macros.precision instanceof Precision.InfiniteRounderImpl) {
                sb.append("precision-unlimited");
            } else if (macros.precision instanceof Precision.FractionRounderImpl) {
                Precision.FractionRounderImpl impl = (Precision.FractionRounderImpl) macros.precision;
                BlueprintHelpers.generateFractionStem(impl.minFrac, impl.maxFrac, sb);
            } else if (macros.precision instanceof Precision.SignificantRounderImpl) {
                Precision.SignificantRounderImpl impl2 = (Precision.SignificantRounderImpl) macros.precision;
                BlueprintHelpers.generateDigitsStem(impl2.minSig, impl2.maxSig, sb);
            } else if (macros.precision instanceof Precision.FracSigRounderImpl) {
                Precision.FracSigRounderImpl impl3 = (Precision.FracSigRounderImpl) macros.precision;
                BlueprintHelpers.generateFractionStem(impl3.minFrac, impl3.maxFrac, sb);
                sb.append('/');
                if (impl3.retain) {
                    if (impl3.priority == NumberFormatter.RoundingPriority.RELAXED) {
                        BlueprintHelpers.generateDigitsStem(impl3.maxSig, -1, sb);
                    } else {
                        BlueprintHelpers.generateDigitsStem(1, impl3.maxSig, sb);
                    }
                } else {
                    BlueprintHelpers.generateDigitsStem(impl3.minSig, impl3.maxSig, sb);
                    if (impl3.priority == NumberFormatter.RoundingPriority.RELAXED) {
                        sb.append('r');
                    } else {
                        sb.append('s');
                    }
                }
            } else if (macros.precision instanceof Precision.IncrementRounderImpl) {
                Precision.IncrementRounderImpl impl4 = (Precision.IncrementRounderImpl) macros.precision;
                sb.append("precision-increment/");
                BlueprintHelpers.generateIncrementOption(impl4.increment, sb);
            } else {
                Precision.CurrencyRounderImpl impl5 = (Precision.CurrencyRounderImpl) macros.precision;
                if (impl5.usage == Currency.CurrencyUsage.STANDARD) {
                    sb.append("precision-currency-standard");
                } else {
                    sb.append("precision-currency-cash");
                }
            }
            if (macros.precision.trailingZeroDisplay == NumberFormatter.TrailingZeroDisplay.HIDE_IF_WHOLE) {
                sb.append("/w");
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean roundingMode(MacroProps macros, StringBuilder sb) {
            if (macros.roundingMode == RoundingUtils.DEFAULT_ROUNDING_MODE) {
                return false;
            }
            EnumToStemString.roundingMode(macros.roundingMode, sb);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean grouping(MacroProps macros, StringBuilder sb) {
            if (macros.grouping instanceof NumberFormatter.GroupingStrategy) {
                if (macros.grouping == NumberFormatter.GroupingStrategy.AUTO) {
                    return false;
                }
                EnumToStemString.groupingStrategy((NumberFormatter.GroupingStrategy) macros.grouping, sb);
                return true;
            }
            throw new UnsupportedOperationException("Cannot generate number skeleton with custom Grouper");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean integerWidth(MacroProps macros, StringBuilder sb) {
            if (macros.integerWidth.equals(IntegerWidth.DEFAULT)) {
                return false;
            }
            if (macros.integerWidth.minInt == 0 && macros.integerWidth.maxInt == 0) {
                sb.append("integer-width-trunc");
                return true;
            }
            sb.append("integer-width/");
            BlueprintHelpers.generateIntegerWidthOption(macros.integerWidth.minInt, macros.integerWidth.maxInt, sb);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean symbols(MacroProps macros, StringBuilder sb) {
            if (macros.symbols instanceof NumberingSystem) {
                NumberingSystem ns = (NumberingSystem) macros.symbols;
                if (ns.getName().equals("latn")) {
                    sb.append("latin");
                    return true;
                }
                sb.append("numbering-system/");
                BlueprintHelpers.generateNumberingSystemOption(ns, sb);
                return true;
            }
            throw new UnsupportedOperationException("Cannot generate number skeleton with custom DecimalFormatSymbols");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean unitWidth(MacroProps macros, StringBuilder sb) {
            if (macros.unitWidth == NumberFormatter.UnitWidth.SHORT) {
                return false;
            }
            EnumToStemString.unitWidth(macros.unitWidth, sb);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean sign(MacroProps macros, StringBuilder sb) {
            if (macros.sign == NumberFormatter.SignDisplay.AUTO) {
                return false;
            }
            EnumToStemString.signDisplay(macros.sign, sb);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean decimal(MacroProps macros, StringBuilder sb) {
            if (macros.decimal == NumberFormatter.DecimalSeparatorDisplay.AUTO) {
                return false;
            }
            EnumToStemString.decimalSeparatorDisplay(macros.decimal, sb);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean scale(MacroProps macros, StringBuilder sb) {
            if (!macros.scale.isValid()) {
                return false;
            }
            sb.append("scale/");
            BlueprintHelpers.generateScaleOption(macros.scale, sb);
            return true;
        }
    }

    private static void checkNull(Object value, CharSequence content) {
        if (value != null) {
            throw new SkeletonSyntaxException("Duplicated setting", content);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void appendMultiple(StringBuilder sb, int cp, int count) {
        for (int i = 0; i < count; i++) {
            sb.appendCodePoint(cp);
        }
    }
}
